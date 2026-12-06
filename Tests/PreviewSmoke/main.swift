import AppKit
import WebKit
import NotepadCore
let app = NSApplication.shared
let host = AppDelegate()
host.makeWindow()
host.newDocument(nil)
host.window.orderFrontRegardless()
let web = host.previewPane.web
func expect(_ label:String, _ expression:String) {
    let deadline = Date().addingTimeInterval(8)
    while Date() < deadline {
        var done = false
        var passed = false
        web.evaluateJavaScript(expression) { value, _ in
            passed = value as? Bool == true
            done = true
        }
        while !done && Date() < deadline { RunLoop.main.run(until: Date().addingTimeInterval(0.03)) }
        if passed { print("PASS", label, web.bounds.size); return }
        RunLoop.main.run(until: Date().addingTimeInterval(0.1))
    }
    print("FAIL",label,web.bounds.size); exit(1)
}
host.previewButton.performClick(nil)
host.current!.textView.insertText("# Первая запись",replacementRange:NSRange(location:0,length:0))
expect("new tab and preview button","document.querySelector('h1')?.innerText === 'Первая запись' && innerWidth > 200")
host.current!.textView.insertText("!",replacementRange:NSRange(location:(host.current!.textView.string as NSString).length,length:0))
expect("live edit","document.querySelector('h1')?.innerText.includes('!')")
for (file,expr) in [("examples/preview-layout.html","document.querySelector('body.page h1')?.innerText === 'Предпросмотр HTML' && getComputedStyle(document.querySelector('.cards')).display === 'grid' && !document.body.dataset.unwantedScript"),("examples/preview.md","!!document.querySelector('table') && !!document.querySelector('pre code') && document.querySelector('h1')?.innerText === 'Notepad Mac'")] {
    host.openURL(URL(fileURLWithPath:file))
    expect(file,expr)
}
host.addTab(SessionTab(text:"<b>Заметка</b>",title:"draft.HTML"))
expect("project note without disk path","document.querySelector('body > b')?.innerText === 'Заметка'")
exit(0)
