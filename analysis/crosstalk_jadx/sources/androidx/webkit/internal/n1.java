package androidx.webkit.internal;

import android.webkit.WebViewRenderProcess;
import androidx.webkit.internal.a;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.WebViewRendererBoundaryInterface;
/* loaded from: classes.dex */
public class n1 extends b2.u {

    /* renamed from: c  reason: collision with root package name */
    private static final WeakHashMap<WebViewRenderProcess, n1> f5412c = new WeakHashMap<>();

    /* renamed from: a  reason: collision with root package name */
    private WebViewRendererBoundaryInterface f5413a;

    /* renamed from: b  reason: collision with root package name */
    private WeakReference<WebViewRenderProcess> f5414b;

    /* loaded from: classes.dex */
    class a implements Callable<Object> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WebViewRendererBoundaryInterface f5415a;

        a(WebViewRendererBoundaryInterface webViewRendererBoundaryInterface) {
            this.f5415a = webViewRendererBoundaryInterface;
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return new n1(this.f5415a);
        }
    }

    public n1(WebViewRenderProcess webViewRenderProcess) {
        this.f5414b = new WeakReference<>(webViewRenderProcess);
    }

    public n1(WebViewRendererBoundaryInterface webViewRendererBoundaryInterface) {
        this.f5413a = webViewRendererBoundaryInterface;
    }

    public static n1 b(WebViewRenderProcess webViewRenderProcess) {
        WeakHashMap<WebViewRenderProcess, n1> weakHashMap = f5412c;
        n1 n1Var = weakHashMap.get(webViewRenderProcess);
        if (n1Var != null) {
            return n1Var;
        }
        n1 n1Var2 = new n1(webViewRenderProcess);
        weakHashMap.put(webViewRenderProcess, n1Var2);
        return n1Var2;
    }

    public static n1 c(InvocationHandler invocationHandler) {
        WebViewRendererBoundaryInterface webViewRendererBoundaryInterface = (WebViewRendererBoundaryInterface) q9.a.a(WebViewRendererBoundaryInterface.class, invocationHandler);
        return (n1) webViewRendererBoundaryInterface.getOrCreatePeer(new a(webViewRendererBoundaryInterface));
    }

    @Override // b2.u
    public boolean a() {
        a.h hVar = g1.K;
        if (hVar.c()) {
            WebViewRenderProcess webViewRenderProcess = this.f5414b.get();
            return webViewRenderProcess != null && h0.g(webViewRenderProcess);
        } else if (hVar.d()) {
            return this.f5413a.terminate();
        } else {
            throw g1.a();
        }
    }
}
