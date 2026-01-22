package androidx.webkit.internal;

import android.webkit.TracingController;
import androidx.webkit.internal.a;
import java.io.OutputStream;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.TracingControllerBoundaryInterface;
/* loaded from: classes.dex */
public class x0 extends b2.l {

    /* renamed from: a  reason: collision with root package name */
    private TracingController f5432a;

    /* renamed from: b  reason: collision with root package name */
    private TracingControllerBoundaryInterface f5433b;

    public x0() {
        a.g gVar = g1.L;
        if (gVar.c()) {
            this.f5432a = a0.a();
            this.f5433b = null;
        } else if (!gVar.d()) {
            throw g1.a();
        } else {
            this.f5432a = null;
            this.f5433b = h1.d().getTracingController();
        }
    }

    private TracingControllerBoundaryInterface e() {
        if (this.f5433b == null) {
            this.f5433b = h1.d().getTracingController();
        }
        return this.f5433b;
    }

    private TracingController f() {
        if (this.f5432a == null) {
            this.f5432a = a0.a();
        }
        return this.f5432a;
    }

    @Override // b2.l
    public boolean b() {
        a.g gVar = g1.L;
        if (gVar.c()) {
            return a0.d(f());
        }
        if (gVar.d()) {
            return e().isTracing();
        }
        throw g1.a();
    }

    @Override // b2.l
    public void c(b2.k kVar) {
        if (kVar == null) {
            throw new IllegalArgumentException("Tracing config must be non null");
        }
        a.g gVar = g1.L;
        if (gVar.c()) {
            a0.f(f(), kVar);
        } else if (!gVar.d()) {
            throw g1.a();
        } else {
            e().start(kVar.b(), kVar.a(), kVar.c());
        }
    }

    @Override // b2.l
    public boolean d(OutputStream outputStream, Executor executor) {
        a.g gVar = g1.L;
        if (gVar.c()) {
            return a0.g(f(), outputStream, executor);
        }
        if (gVar.d()) {
            return e().stop(outputStream, executor);
        }
        throw g1.a();
    }
}
