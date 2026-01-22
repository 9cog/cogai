package androidx.webkit.internal;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
/* loaded from: classes.dex */
public class m1 extends WebViewRenderProcessClient {

    /* renamed from: a  reason: collision with root package name */
    private b2.v f5410a;

    public m1(b2.v vVar) {
        this.f5410a = vVar;
    }

    public void onRenderProcessResponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        this.f5410a.onRenderProcessResponsive(webView, n1.b(webViewRenderProcess));
    }

    public void onRenderProcessUnresponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        this.f5410a.onRenderProcessUnresponsive(webView, n1.b(webViewRenderProcess));
    }
}
