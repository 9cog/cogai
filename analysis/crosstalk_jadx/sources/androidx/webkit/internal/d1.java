package androidx.webkit.internal;

import android.webkit.WebResourceError;
import androidx.webkit.internal.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;
/* loaded from: classes.dex */
public class d1 extends b2.o {

    /* renamed from: a  reason: collision with root package name */
    private WebResourceError f5356a;

    /* renamed from: b  reason: collision with root package name */
    private WebResourceErrorBoundaryInterface f5357b;

    public d1(WebResourceError webResourceError) {
        this.f5356a = webResourceError;
    }

    public d1(InvocationHandler invocationHandler) {
        this.f5357b = (WebResourceErrorBoundaryInterface) q9.a.a(WebResourceErrorBoundaryInterface.class, invocationHandler);
    }

    private WebResourceErrorBoundaryInterface c() {
        if (this.f5357b == null) {
            this.f5357b = (WebResourceErrorBoundaryInterface) q9.a.a(WebResourceErrorBoundaryInterface.class, h1.c().j(this.f5356a));
        }
        return this.f5357b;
    }

    private WebResourceError d() {
        if (this.f5356a == null) {
            this.f5356a = h1.c().i(Proxy.getInvocationHandler(this.f5357b));
        }
        return this.f5356a;
    }

    @Override // b2.o
    public CharSequence a() {
        a.b bVar = g1.f5383v;
        if (bVar.c()) {
            return h.e(d());
        }
        if (bVar.d()) {
            return c().getDescription();
        }
        throw g1.a();
    }

    @Override // b2.o
    public int b() {
        a.b bVar = g1.f5384w;
        if (bVar.c()) {
            return h.f(d());
        }
        if (bVar.d()) {
            return c().getErrorCode();
        }
        throw g1.a();
    }
}
