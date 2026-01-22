package androidx.webkit.internal;

import android.webkit.ServiceWorkerClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
/* loaded from: classes.dex */
public class m0 extends ServiceWorkerClient {

    /* renamed from: a  reason: collision with root package name */
    private final b2.h f5409a;

    public m0(b2.h hVar) {
        this.f5409a = hVar;
    }

    public WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest) {
        return this.f5409a.shouldInterceptRequest(webResourceRequest);
    }
}
