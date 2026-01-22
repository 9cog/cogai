package androidx.webkit.internal;

import android.webkit.ServiceWorkerWebSettings;
import androidx.webkit.internal.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.ServiceWorkerWebSettingsBoundaryInterface;
/* loaded from: classes.dex */
public class v0 extends b2.j {

    /* renamed from: a  reason: collision with root package name */
    private ServiceWorkerWebSettings f5427a;

    /* renamed from: b  reason: collision with root package name */
    private ServiceWorkerWebSettingsBoundaryInterface f5428b;

    public v0(ServiceWorkerWebSettings serviceWorkerWebSettings) {
        this.f5427a = serviceWorkerWebSettings;
    }

    public v0(InvocationHandler invocationHandler) {
        this.f5428b = (ServiceWorkerWebSettingsBoundaryInterface) q9.a.a(ServiceWorkerWebSettingsBoundaryInterface.class, invocationHandler);
    }

    private ServiceWorkerWebSettingsBoundaryInterface i() {
        if (this.f5428b == null) {
            this.f5428b = (ServiceWorkerWebSettingsBoundaryInterface) q9.a.a(ServiceWorkerWebSettingsBoundaryInterface.class, h1.c().e(this.f5427a));
        }
        return this.f5428b;
    }

    private ServiceWorkerWebSettings j() {
        if (this.f5427a == null) {
            this.f5427a = h1.c().d(Proxy.getInvocationHandler(this.f5428b));
        }
        return this.f5427a;
    }

    @Override // b2.j
    public boolean a() {
        a.c cVar = g1.f5374m;
        if (cVar.c()) {
            return m.a(j());
        }
        if (cVar.d()) {
            return i().getAllowContentAccess();
        }
        throw g1.a();
    }

    @Override // b2.j
    public boolean b() {
        a.c cVar = g1.f5375n;
        if (cVar.c()) {
            return m.b(j());
        }
        if (cVar.d()) {
            return i().getAllowFileAccess();
        }
        throw g1.a();
    }

    @Override // b2.j
    public boolean c() {
        a.c cVar = g1.f5376o;
        if (cVar.c()) {
            return m.c(j());
        }
        if (cVar.d()) {
            return i().getBlockNetworkLoads();
        }
        throw g1.a();
    }

    @Override // b2.j
    public int d() {
        a.c cVar = g1.f5373l;
        if (cVar.c()) {
            return m.d(j());
        }
        if (cVar.d()) {
            return i().getCacheMode();
        }
        throw g1.a();
    }

    @Override // b2.j
    public void e(boolean z9) {
        a.c cVar = g1.f5374m;
        if (cVar.c()) {
            m.k(j(), z9);
        } else if (!cVar.d()) {
            throw g1.a();
        } else {
            i().setAllowContentAccess(z9);
        }
    }

    @Override // b2.j
    public void f(boolean z9) {
        a.c cVar = g1.f5375n;
        if (cVar.c()) {
            m.l(j(), z9);
        } else if (!cVar.d()) {
            throw g1.a();
        } else {
            i().setAllowFileAccess(z9);
        }
    }

    @Override // b2.j
    public void g(boolean z9) {
        a.c cVar = g1.f5376o;
        if (cVar.c()) {
            m.m(j(), z9);
        } else if (!cVar.d()) {
            throw g1.a();
        } else {
            i().setBlockNetworkLoads(z9);
        }
    }

    @Override // b2.j
    public void h(int i10) {
        a.c cVar = g1.f5373l;
        if (cVar.c()) {
            m.n(j(), i10);
        } else if (!cVar.d()) {
            throw g1.a();
        } else {
            i().setCacheMode(i10);
        }
    }
}
