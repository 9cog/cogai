package androidx.webkit.internal;

import android.webkit.SafeBrowsingResponse;
import androidx.webkit.internal.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.SafeBrowsingResponseBoundaryInterface;
/* loaded from: classes.dex */
public class r0 extends b2.f {

    /* renamed from: a  reason: collision with root package name */
    private SafeBrowsingResponse f5420a;

    /* renamed from: b  reason: collision with root package name */
    private SafeBrowsingResponseBoundaryInterface f5421b;

    public r0(SafeBrowsingResponse safeBrowsingResponse) {
        this.f5420a = safeBrowsingResponse;
    }

    public r0(InvocationHandler invocationHandler) {
        this.f5421b = (SafeBrowsingResponseBoundaryInterface) q9.a.a(SafeBrowsingResponseBoundaryInterface.class, invocationHandler);
    }

    private SafeBrowsingResponseBoundaryInterface d() {
        if (this.f5421b == null) {
            this.f5421b = (SafeBrowsingResponseBoundaryInterface) q9.a.a(SafeBrowsingResponseBoundaryInterface.class, h1.c().c(this.f5420a));
        }
        return this.f5421b;
    }

    private SafeBrowsingResponse e() {
        if (this.f5420a == null) {
            this.f5420a = h1.c().b(Proxy.getInvocationHandler(this.f5421b));
        }
        return this.f5420a;
    }

    @Override // b2.f
    public void a(boolean z9) {
        a.f fVar = g1.f5385x;
        if (fVar.c()) {
            w.a(e(), z9);
        } else if (!fVar.d()) {
            throw g1.a();
        } else {
            d().backToSafety(z9);
        }
    }

    @Override // b2.f
    public void b(boolean z9) {
        a.f fVar = g1.f5386y;
        if (fVar.c()) {
            w.c(e(), z9);
        } else if (!fVar.d()) {
            throw g1.a();
        } else {
            d().proceed(z9);
        }
    }

    @Override // b2.f
    public void c(boolean z9) {
        a.f fVar = g1.f5387z;
        if (fVar.c()) {
            w.e(e(), z9);
        } else if (!fVar.d()) {
            throw g1.a();
        } else {
            d().showInterstitial(z9);
        }
    }
}
