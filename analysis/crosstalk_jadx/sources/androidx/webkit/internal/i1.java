package androidx.webkit.internal;

import android.annotation.SuppressLint;
import android.net.Uri;
import b2.s;
import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
/* loaded from: classes.dex */
public class i1 {

    /* renamed from: a  reason: collision with root package name */
    WebViewProviderBoundaryInterface f5394a;

    public i1(WebViewProviderBoundaryInterface webViewProviderBoundaryInterface) {
        this.f5394a = webViewProviderBoundaryInterface;
    }

    public s0 a(String str, String[] strArr) {
        return s0.b(this.f5394a.addDocumentStartJavaScript(str, strArr));
    }

    public void b(String str, String[] strArr, s.b bVar) {
        this.f5394a.addWebMessageListener(str, strArr, q9.a.c(new a1(bVar)));
    }

    public b2.n[] c() {
        InvocationHandler[] createWebMessageChannel = this.f5394a.createWebMessageChannel();
        b2.n[] nVarArr = new b2.n[createWebMessageChannel.length];
        for (int i10 = 0; i10 < createWebMessageChannel.length; i10++) {
            nVarArr[i10] = new c1(createWebMessageChannel[i10]);
        }
        return nVarArr;
    }

    public void d(b2.m mVar, Uri uri) {
        this.f5394a.postMessageToMainFrame(q9.a.c(new y0(mVar)), uri);
    }

    @SuppressLint({"LambdaLast"})
    public void e(Executor executor, b2.v vVar) {
        this.f5394a.setWebViewRendererClient(vVar != null ? q9.a.c(new l1(executor, vVar)) : null);
    }
}
