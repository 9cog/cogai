package i8;

import java.util.concurrent.locks.LockSupport;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class e<T> extends a<T> {

    /* renamed from: h  reason: collision with root package name */
    private final Thread f9712h;

    /* renamed from: i  reason: collision with root package name */
    private final a1 f9713i;

    public e(q7.g gVar, Thread thread, a1 a1Var) {
        super(gVar, true, true);
        this.f9712h = thread;
        this.f9713i = a1Var;
    }

    public final T J0() {
        c.a();
        try {
            a1 a1Var = this.f9713i;
            if (a1Var != null) {
                a1.Y(a1Var, false, 1, null);
            }
            while (!Thread.interrupted()) {
                a1 a1Var2 = this.f9713i;
                long b02 = a1Var2 != null ? a1Var2.b0() : Long.MAX_VALUE;
                if (e0()) {
                    a1 a1Var3 = this.f9713i;
                    if (a1Var3 != null) {
                        a1.T(a1Var3, false, 1, null);
                    }
                    c.a();
                    T t9 = (T) y1.h(a0());
                    z zVar = t9 instanceof z ? (z) t9 : null;
                    if (zVar == null) {
                        return t9;
                    }
                    throw zVar.f9796a;
                }
                c.a();
                LockSupport.parkNanos(this, b02);
            }
            InterruptedException interruptedException = new InterruptedException();
            z(interruptedException);
            throw interruptedException;
        } catch (Throwable th) {
            c.a();
            throw th;
        }
    }

    @Override // i8.x1
    protected boolean f0() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // i8.x1
    public void s(Object obj) {
        if (kotlin.jvm.internal.k.a(Thread.currentThread(), this.f9712h)) {
            return;
        }
        Thread thread = this.f9712h;
        c.a();
        LockSupport.unpark(thread);
    }
}
