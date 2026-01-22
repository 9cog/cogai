package i8;

import java.util.concurrent.CancellationException;
import o7.k;
/* loaded from: classes.dex */
public abstract class t0<T> extends p8.h {

    /* renamed from: g  reason: collision with root package name */
    public int f9761g;

    public t0(int i10) {
        this.f9761g = i10;
    }

    public void a(Object obj, Throwable th) {
    }

    public abstract q7.d<T> b();

    public Throwable c(Object obj) {
        z zVar = obj instanceof z ? (z) obj : null;
        if (zVar != null) {
            return zVar.f9796a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T f(Object obj) {
        return obj;
    }

    public final void h(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            o7.b.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        kotlin.jvm.internal.k.b(th);
        i0.a(b().getContext(), new m0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        Object a10;
        Object a11;
        Object a12;
        p8.i iVar = this.f12684f;
        try {
            q7.d<T> b10 = b();
            kotlin.jvm.internal.k.c(b10, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            n8.j jVar = (n8.j) b10;
            q7.d<T> dVar = jVar.f12127i;
            Object obj = jVar.f12129k;
            q7.g context = dVar.getContext();
            Object c10 = n8.l0.c(context, obj);
            m2<?> g10 = c10 != n8.l0.f12134a ? f0.g(dVar, context, c10) : null;
            q7.g context2 = dVar.getContext();
            Object i10 = i();
            Throwable c11 = c(i10);
            q1 q1Var = (c11 == null && u0.b(this.f9761g)) ? (q1) context2.b(q1.f9756b) : null;
            if (q1Var != null && !q1Var.a()) {
                CancellationException n10 = q1Var.n();
                a(i10, n10);
                k.a aVar = o7.k.f12370e;
                a11 = o7.k.a(o7.l.a(n10));
            } else if (c11 != null) {
                k.a aVar2 = o7.k.f12370e;
                a11 = o7.k.a(o7.l.a(c11));
            } else {
                k.a aVar3 = o7.k.f12370e;
                a11 = o7.k.a(f(i10));
            }
            dVar.resumeWith(a11);
            o7.r rVar = o7.r.f12379a;
            if (g10 == null || g10.J0()) {
                n8.l0.a(context, c10);
            }
            try {
                iVar.a();
                a12 = o7.k.a(o7.r.f12379a);
            } catch (Throwable th) {
                k.a aVar4 = o7.k.f12370e;
                a12 = o7.k.a(o7.l.a(th));
            }
            h(null, o7.k.b(a12));
        } catch (Throwable th2) {
            try {
                k.a aVar5 = o7.k.f12370e;
                iVar.a();
                a10 = o7.k.a(o7.r.f12379a);
            } catch (Throwable th3) {
                k.a aVar6 = o7.k.f12370e;
                a10 = o7.k.a(o7.l.a(th3));
            }
            h(th2, o7.k.b(a10));
        }
    }
}
