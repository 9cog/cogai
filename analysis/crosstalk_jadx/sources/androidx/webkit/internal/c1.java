package androidx.webkit.internal;

import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import androidx.webkit.internal.a;
import b2.n;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
/* loaded from: classes.dex */
public class c1 extends b2.n {

    /* renamed from: a  reason: collision with root package name */
    private WebMessagePort f5354a;

    /* renamed from: b  reason: collision with root package name */
    private WebMessagePortBoundaryInterface f5355b;

    public c1(WebMessagePort webMessagePort) {
        this.f5354a = webMessagePort;
    }

    public c1(InvocationHandler invocationHandler) {
        this.f5355b = (WebMessagePortBoundaryInterface) q9.a.a(WebMessagePortBoundaryInterface.class, invocationHandler);
    }

    public static WebMessage f(b2.m mVar) {
        return h.b(mVar);
    }

    public static WebMessagePort[] g(b2.n[] nVarArr) {
        if (nVarArr == null) {
            return null;
        }
        int length = nVarArr.length;
        WebMessagePort[] webMessagePortArr = new WebMessagePort[length];
        for (int i10 = 0; i10 < length; i10++) {
            webMessagePortArr[i10] = nVarArr[i10].b();
        }
        return webMessagePortArr;
    }

    public static b2.m h(WebMessage webMessage) {
        return h.d(webMessage);
    }

    private WebMessagePortBoundaryInterface i() {
        if (this.f5355b == null) {
            this.f5355b = (WebMessagePortBoundaryInterface) q9.a.a(WebMessagePortBoundaryInterface.class, h1.c().h(this.f5354a));
        }
        return this.f5355b;
    }

    private WebMessagePort j() {
        if (this.f5354a == null) {
            this.f5354a = h1.c().g(Proxy.getInvocationHandler(this.f5355b));
        }
        return this.f5354a;
    }

    public static b2.n[] k(WebMessagePort[] webMessagePortArr) {
        if (webMessagePortArr == null) {
            return null;
        }
        b2.n[] nVarArr = new b2.n[webMessagePortArr.length];
        for (int i10 = 0; i10 < webMessagePortArr.length; i10++) {
            nVarArr[i10] = new c1(webMessagePortArr[i10]);
        }
        return nVarArr;
    }

    @Override // b2.n
    public void a() {
        a.b bVar = g1.B;
        if (bVar.c()) {
            h.a(j());
        } else if (!bVar.d()) {
            throw g1.a();
        } else {
            i().close();
        }
    }

    @Override // b2.n
    public WebMessagePort b() {
        return j();
    }

    @Override // b2.n
    public InvocationHandler c() {
        return Proxy.getInvocationHandler(i());
    }

    @Override // b2.n
    public void d(b2.m mVar) {
        a.b bVar = g1.A;
        if (bVar.c() && mVar.e() == 0) {
            h.h(j(), f(mVar));
        } else if (!bVar.d() || !y0.a(mVar.e())) {
            throw g1.a();
        } else {
            i().postMessage(q9.a.c(new y0(mVar)));
        }
    }

    @Override // b2.n
    public void e(n.a aVar) {
        a.b bVar = g1.D;
        if (bVar.d()) {
            i().setWebMessageCallback(q9.a.c(new z0(aVar)));
        } else if (!bVar.c()) {
            throw g1.a();
        } else {
            h.l(j(), aVar);
        }
    }
}
