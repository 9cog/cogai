package androidx.webkit.internal;

import android.webkit.WebView;
import org.chromium.support_lib_boundary.ProxyControllerBoundaryInterface;
import org.chromium.support_lib_boundary.ServiceWorkerControllerBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.TracingControllerBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
/* loaded from: classes.dex */
public class k1 implements j1 {

    /* renamed from: a  reason: collision with root package name */
    final WebViewProviderFactoryBoundaryInterface f5396a;

    public k1(WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface) {
        this.f5396a = webViewProviderFactoryBoundaryInterface;
    }

    @Override // androidx.webkit.internal.j1
    public String[] a() {
        return this.f5396a.getSupportedFeatures();
    }

    @Override // androidx.webkit.internal.j1
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) q9.a.a(WebViewProviderBoundaryInterface.class, this.f5396a.createWebView(webView));
    }

    @Override // androidx.webkit.internal.j1
    public ProxyControllerBoundaryInterface getProxyController() {
        return (ProxyControllerBoundaryInterface) q9.a.a(ProxyControllerBoundaryInterface.class, this.f5396a.getProxyController());
    }

    @Override // androidx.webkit.internal.j1
    public ServiceWorkerControllerBoundaryInterface getServiceWorkerController() {
        return (ServiceWorkerControllerBoundaryInterface) q9.a.a(ServiceWorkerControllerBoundaryInterface.class, this.f5396a.getServiceWorkerController());
    }

    @Override // androidx.webkit.internal.j1
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) q9.a.a(StaticsBoundaryInterface.class, this.f5396a.getStatics());
    }

    @Override // androidx.webkit.internal.j1
    public TracingControllerBoundaryInterface getTracingController() {
        return (TracingControllerBoundaryInterface) q9.a.a(TracingControllerBoundaryInterface.class, this.f5396a.getTracingController());
    }

    @Override // androidx.webkit.internal.j1
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) q9.a.a(WebkitToCompatConverterBoundaryInterface.class, this.f5396a.getWebkitToCompatConverter());
    }
}
