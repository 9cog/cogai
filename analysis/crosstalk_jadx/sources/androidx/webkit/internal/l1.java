package androidx.webkit.internal;

import android.annotation.SuppressLint;
import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface;
/* loaded from: classes.dex */
public class l1 implements WebViewRendererClientBoundaryInterface {

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f5398c = {"WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE"};

    /* renamed from: a  reason: collision with root package name */
    private final Executor f5399a;

    /* renamed from: b  reason: collision with root package name */
    private final b2.v f5400b;

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ b2.v f5401e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ WebView f5402f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ b2.u f5403g;

        a(b2.v vVar, WebView webView, b2.u uVar) {
            this.f5401e = vVar;
            this.f5402f = webView;
            this.f5403g = uVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5401e.onRenderProcessUnresponsive(this.f5402f, this.f5403g);
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ b2.v f5405e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ WebView f5406f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ b2.u f5407g;

        b(b2.v vVar, WebView webView, b2.u uVar) {
            this.f5405e = vVar;
            this.f5406f = webView;
            this.f5407g = uVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5405e.onRenderProcessResponsive(this.f5406f, this.f5407g);
        }
    }

    @SuppressLint({"LambdaLast"})
    public l1(Executor executor, b2.v vVar) {
        this.f5399a = executor;
        this.f5400b = vVar;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return f5398c;
    }

    @Override // org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface
    public final void onRendererResponsive(WebView webView, InvocationHandler invocationHandler) {
        n1 c10 = n1.c(invocationHandler);
        b2.v vVar = this.f5400b;
        Executor executor = this.f5399a;
        if (executor == null) {
            vVar.onRenderProcessResponsive(webView, c10);
        } else {
            executor.execute(new b(vVar, webView, c10));
        }
    }

    @Override // org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface
    public final void onRendererUnresponsive(WebView webView, InvocationHandler invocationHandler) {
        n1 c10 = n1.c(invocationHandler);
        b2.v vVar = this.f5400b;
        Executor executor = this.f5399a;
        if (executor == null) {
            vVar.onRenderProcessUnresponsive(webView, c10);
        } else {
            executor.execute(new a(vVar, webView, c10));
        }
    }
}
