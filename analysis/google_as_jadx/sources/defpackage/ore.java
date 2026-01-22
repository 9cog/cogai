package defpackage;

import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.internal.LimitedDispatcher$Worker;
/* compiled from: PG */
/* renamed from: ore  reason: default package */
/* loaded from: classes.dex */
public final class ore extends okd implements oko {
    public final okd a;
    private final int e;
    private final /* synthetic */ oko d = okm.a;
    private final oja f = new oja(0, ojd.a);
    private final ftc h = new ftc((byte[]) null, (byte[]) null, (byte[]) null, (byte[]) null);
    private final Object g = new Object();

    public ore(okd okdVar, int i) {
        this.a = okdVar;
        this.e = i;
    }

    private final boolean h() {
        synchronized (this.g) {
            if (this.f.b >= this.e) {
                return false;
            }
            this.f.b();
            return true;
        }
    }

    @Override // defpackage.okd
    public final void a(oeo oeoVar, Runnable runnable) {
        Runnable e;
        this.h.ab(runnable);
        if (this.f.b < this.e && h() && (e = e()) != null) {
            this.a.a(this, new LimitedDispatcher$Worker(this, e));
        }
    }

    @Override // defpackage.oko
    public final void c(long j, CancellableContinuationImpl cancellableContinuationImpl) {
        this.d.c(j, cancellableContinuationImpl);
    }

    public final Runnable e() {
        while (true) {
            Runnable runnable = (Runnable) this.h.Z();
            if (runnable == null) {
                synchronized (this.g) {
                    this.f.a();
                    if (this.h.Y() == 0) {
                        return null;
                    }
                    this.f.b();
                }
            } else {
                return runnable;
            }
        }
    }

    @Override // defpackage.okd
    public final void f(oeo oeoVar, Runnable runnable) {
        Runnable e;
        this.h.ab(runnable);
        if (this.f.b < this.e && h() && (e = e()) != null) {
            this.a.f(this, new LimitedDispatcher$Worker(this, e));
        }
    }

    @Override // defpackage.oko
    public final oku g(long j, Runnable runnable, oeo oeoVar) {
        return this.d.g(j, runnable, oeoVar);
    }

    @Override // defpackage.okd
    public final String toString() {
        return this.a + ".limitedParallelism(" + this.e + ")";
    }
}
