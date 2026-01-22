package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CancellableContinuationImpl;
/* compiled from: PG */
/* renamed from: omr  reason: default package */
/* loaded from: classes.dex */
public final class omr extends oms implements oko {
    public final Handler a;
    private final String d;
    private final boolean e;
    private final omr f;

    public omr(Handler handler, String str) {
        this(handler, str, false);
    }

    private final void i(oeo oeoVar, Runnable runnable) {
        okl.k(oeoVar, new CancellationException(a.al(this, "The task was rejected, the handler underlying the dispatcher '", "' was closed")));
        okd okdVar = oks.a;
        osc.a.a(oeoVar, runnable);
    }

    @Override // defpackage.okd
    public final void a(oeo oeoVar, Runnable runnable) {
        if (!this.a.post(runnable)) {
            i(oeoVar, runnable);
        }
    }

    @Override // defpackage.okd
    public final boolean b(oeo oeoVar) {
        if (this.e) {
            if (ogo.i(Looper.myLooper(), this.a.getLooper())) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // defpackage.oko
    public final void c(long j, final CancellableContinuationImpl cancellableContinuationImpl) {
        Runnable runnable = new Runnable() { // from class: kotlinx.coroutines.android.HandlerContext$scheduleResumeAfterDelay$$inlined$Runnable$1
            @Override // java.lang.Runnable
            public final void run() {
                CancellableContinuationImpl.this.u(this, ocn.a);
            }
        };
        if (this.a.postDelayed(runnable, ogl.l(j, 4611686018427387903L))) {
            cancellableContinuationImpl.r(new omq(this, runnable));
        } else {
            i(cancellableContinuationImpl.b, runnable);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof omr) {
            omr omrVar = (omr) obj;
            if (omrVar.a == this.a && omrVar.e == this.e) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // defpackage.oms, defpackage.oko
    public final oku g(long j, final Runnable runnable, oeo oeoVar) {
        if (this.a.postDelayed(runnable, ogl.l(j, 4611686018427387903L))) {
            return new oku() { // from class: omp
                @Override // defpackage.oku
                public final void bC() {
                    omr.this.a.removeCallbacks(runnable);
                }
            };
        }
        i(oeoVar, runnable);
        return olz.a;
    }

    @Override // defpackage.olx
    public final /* synthetic */ olx h() {
        return this.f;
    }

    public final int hashCode() {
        int i;
        boolean z = this.e;
        int identityHashCode = System.identityHashCode(this.a);
        if (true != z) {
            i = 1237;
        } else {
            i = 1231;
        }
        return identityHashCode ^ i;
    }

    @Override // defpackage.olx, defpackage.okd
    public final String toString() {
        String e = e();
        if (e == null) {
            String str = this.d;
            if (str == null) {
                str = this.a.toString();
            }
            if (this.e) {
                return String.valueOf(str).concat(".immediate");
            }
            return str;
        }
        return e;
    }

    private omr(Handler handler, String str, boolean z) {
        this.a = handler;
        this.d = str;
        this.e = z;
        this.f = z ? this : new omr(handler, str, true);
    }
}
