package io.github.starscream001.notepad.mobile;

import android.app.Instrumentation;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.InputDevice;
import android.view.WindowInsets;
import android.webkit.WebView;
import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.json.JSONObject;
import java.io.File;
import java.io.FileOutputStream;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import static org.junit.Assert.*;

@RunWith(AndroidJUnit4.class)
public class NotepadSmokeTest {
    private final Instrumentation instrumentation=InstrumentationRegistry.getInstrumentation();
    private MainActivity activity;
    private WebView web;
    private String js(String script) throws Exception {
        CountDownLatch latch=new CountDownLatch(1);AtomicReference<String> value=new AtomicReference<>();
        instrumentation.runOnMainSync(()->web.evaluateJavascript(script,result->{value.set(result);latch.countDown();}));
        assertTrue("JavaScript callback timed out",latch.await(10,TimeUnit.SECONDS));return value.get();
    }
    private void waitFor(String expression) throws Exception {
        long until=SystemClock.uptimeMillis()+20000;
        while(SystemClock.uptimeMillis()<until){if("true".equals(js(expression)))return;SystemClock.sleep(100);}
        fail("Condition failed: "+expression);
    }
    private void tap(String selector) throws Exception {
        String target = "document.querySelector(" + JSONObject.quote(selector) + ")";
        // A scrollable native-sized dialog can place its last choices below the fold.
        js(target + ".scrollIntoView({block:'nearest',inline:'nearest'})");
        waitFor("document.hasFocus() && document.visibilityState === 'visible'");

        CountDownLatch drawn = new CountDownLatch(1);
        instrumentation.runOnMainSync(() -> web.postVisualStateCallback(0, new WebView.VisualStateCallback() {
            @Override public void onComplete(long id) { drawn.countDown(); }
        }));
        assertTrue("WebView did not draw " + selector, drawn.await(10, TimeUnit.SECONDS));

        JSONObject point = new JSONObject(js("(() => { const e = " + target + ", r = e.getBoundingClientRect();" +
            "const x = r.left + Math.min(r.width / 2, 24), y = r.top + Math.min(r.height / 2, 22);" +
            "const hit = document.elementFromPoint(x, y), v = visualViewport;" +
            "return {x:x-v.offsetLeft, y:y-v.offsetTop, width:v.width, hittable:e.contains(hit)," +
            "hit:hit?.id || hit?.tagName, disabled:!!e.disabled}; })()"));
        assertTrue("Cannot tap " + selector + ": " + point, point.getBoolean("hittable") && !point.getBoolean("disabled"));

        Rect bounds = new Rect();
        int[] origin = new int[2], width = new int[1];
        instrumentation.runOnMainSync(() -> {
            web.getLocationOnScreen(origin);
            web.getWindowVisibleDisplayFrame(bounds);
            width[0] = web.getWidth();
        });
        float scale = width[0] / (float) point.getDouble("width");
        float x = origin[0] + (float) point.getDouble("x") * scale;
        float y = origin[1] + (float) point.getDouble("y") * scale;
        assertTrue("Target outside visible window: " + selector + " (" + x + ", " + y + ") " + bounds,
            bounds.contains((int) x, (int) y));

        long start = SystemClock.uptimeMillis();
        sendTouch(start, MotionEvent.ACTION_DOWN, x, y);
        SystemClock.sleep(80);
        sendTouch(start, MotionEvent.ACTION_UP, x, y);
    }

    private void sendTouch(long start, int action, float x, float y) {
        MotionEvent event = MotionEvent.obtain(start, SystemClock.uptimeMillis(), action, x, y, 0);
        event.setSource(InputDevice.SOURCE_TOUCHSCREEN);
        try {
            assertTrue("Android rejected touch at " + x + ", " + y,
                instrumentation.getUiAutomation().injectInputEvent(event, true));
        } finally {
            event.recycle();
        }
    }

    @Test public void android14TabletControlsPreviewCredentialsAndKeyboard() throws Exception {
        try (ActivityScenario<MainActivity> scenario = ActivityScenario.launch(MainActivity.class)) {
            scenario.onActivity(a -> { activity = a; web = a.getBridge().getWebView(); });
            try {
                verifyTabletControls();
            } catch (AssertionError | Exception failure) {
                try { saveScreen("android14-tablet-failure.png"); }
                catch (Exception error) { failure.addSuppressed(error); }
                throw failure;
            }
        }
    }

    private void verifyTabletControls() throws Exception {
        waitFor("document.querySelector('#save-state')?.textContent.includes('На устройстве') && !!document.querySelector('.cm-content')");
        assertEquals("true",js("matchMedia('(min-width:840px)').matches"));
        tap("#syntax");waitFor("document.querySelector('#format-dialog').open");
        tap("#format-choices button:nth-child(3)");waitFor("!document.querySelector('#format-dialog').open && document.querySelector('#syntax').textContent.includes('Markdown')");
        tap("#preview-toggle");waitFor("document.querySelector('#format-dialog').open");tap("#format-choices button:first-child");
        waitFor("!document.querySelector('#preview').hidden && document.querySelector('#rendered').srcdoc.includes('<html')");
        tap("#preview-toggle");waitFor("document.querySelector('#preview').hidden");
        tap("#more");waitFor("document.querySelector('#menu-dialog').open");
        assertEquals("true",js("['undo','redo','find','format-open','preview-open','tabs-open','export-backup','github-open'].every(id=>!document.getElementById(id).disabled)"));
        tap("#github-open");waitFor("document.querySelector('#github-dialog').open && !document.querySelector('#github-start').disabled");
        js("document.querySelector('#github-dialog').close()");
        // Synthetic disposable credentials exercise the real Android Keystore bridge, never an account token.
        js("window.__credentialQA='pending';Capacitor.Plugins.NotepadCredentials.set({value:'FAKE_CREDENTIAL_QA'}).then(()=>Capacitor.Plugins.NotepadCredentials.get()).then(r=>window.__credentialQA=r.value==='FAKE_CREDENTIAL_QA'?'pass':'fail').catch(()=>window.__credentialQA='fail')");
        waitFor("window.__credentialQA==='pass'");
        String disk=activity.getSharedPreferences("notepad-secure",0).getString("github","");assertFalse("Plaintext credential leaked to disk",disk.contains("FAKE_CREDENTIAL_QA"));assertTrue(disk.contains(":"));
        js("Capacitor.Plugins.NotepadCredentials.remove()");
        tap(".cm-content");
        long until=SystemClock.uptimeMillis()+15000;boolean shown=false;
        while(SystemClock.uptimeMillis()<until){AtomicReference<Boolean> result=new AtomicReference<>(false);instrumentation.runOnMainSync(()->{WindowInsets insets=activity.getWindow().getDecorView().getRootWindowInsets();result.set(insets!=null&&insets.isVisible(WindowInsets.Type.ime()));});if(result.get()){shown=true;break;}SystemClock.sleep(100);}
        assertTrue("Software keyboard did not open",shown);SystemClock.sleep(700);
        JSONObject footer=new JSONObject(js("(()=>{const r=document.querySelector('footer').getBoundingClientRect();return {bottom:r.bottom,w:innerWidth,editor:document.querySelector('#editor').getBoundingClientRect().height};})()"));
        Rect visible=new Rect();int[] origin=new int[2];instrumentation.runOnMainSync(()->{activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(visible);web.getLocationOnScreen(origin);});
        float footerBottom=origin[1]+(float)footer.getDouble("bottom")*web.getWidth()/(float)footer.getDouble("w");
        assertTrue("Keyboard overlaps footer: "+footerBottom+" > "+visible.bottom,footerBottom<=visible.bottom+4);assertTrue("Editor collapsed",footer.getDouble("editor")>=80);
        saveScreen("android14-tablet-keyboard.png");
    }

    private void saveScreen(String name) throws Exception {
        Bitmap shot = instrumentation.getUiAutomation().takeScreenshot();
        if (shot == null) throw new IllegalStateException("Android screenshot unavailable");
        File output = new File(activity.getExternalFilesDir(null), name);
        try (FileOutputStream stream = new FileOutputStream(output)) {
            shot.compress(Bitmap.CompressFormat.PNG, 100, stream);
        } finally {
            shot.recycle();
        }
    }
}
