package androidx.webkit.internal;

import android.webkit.ServiceWorkerController;
import androidx.webkit.internal.a;
import org.chromium.support_lib_boundary.ServiceWorkerControllerBoundaryInterface;
/* loaded from: classes.dex */
public class u0 extends b2.i {

    /* renamed from: a  reason: collision with root package name */
    private ServiceWorkerController f5424a;

    /* renamed from: b  reason: collision with root package name */
    private ServiceWorkerControllerBoundaryInterface f5425b;

    /* renamed from: c  reason: collision with root package name */
    private final b2.j f5426c;

    public u0() {
        a.c cVar = g1.f5372k;
        if (cVar.c()) {
            this.f5424a = m.g();
            this.f5425b = null;
            this.f5426c = m.i(e());
        } else if (!cVar.d()) {
            throw g1.a();
        } else {
            this.f5424a = null;
            ServiceWorkerControllerBoundaryInterface serviceWorkerController = h1.d().getServiceWorkerController();
            this.f5425b = serviceWorkerController;
            this.f5426c = new v0(serviceWorkerController.getServiceWorkerWebSettings());
        }
    }

    private ServiceWorkerControllerBoundaryInterface d() {
        if (this.f5425b == null) {
            this.f5425b = h1.d().getServiceWorkerController();
        }
        return this.f5425b;
    }

    private ServiceWorkerController e() {
        if (this.f5424a == null) {
            this.f5424a = m.g();
        }
        return this.f5424a;
    }

    @Override // b2.i
    public b2.j b() {
        return this.f5426c;
    }

    @Override // b2.i
    public void c(b2.h hVar) {
        a.c cVar = g1.f5372k;
        if (cVar.c()) {
            if (hVar == null) {
                m.p(e(), null);
            } else {
                m.q(e(), hVar);
            }
        } else if (!cVar.d()) {
            throw g1.a();
        } else {
            if (hVar == null) {
                d().setServiceWorkerClient(null);
            } else {
                d().setServiceWorkerClient(q9.a.c(new t0(hVar)));
            }
        }
    }
}
