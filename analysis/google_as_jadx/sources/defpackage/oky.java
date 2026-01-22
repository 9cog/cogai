package defpackage;

import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.DefaultExecutor;
import kotlinx.coroutines.DispatchedTask;
import kotlinx.coroutines.EventLoopImplBase$DelayedTask;
/* compiled from: PG */
/* renamed from: oky  reason: default package */
/* loaded from: classes.dex */
public abstract class oky extends okd {
    private long a;
    public ocz d;
    private boolean e;

    private static final long bK(boolean z) {
        if (z) {
            return 4294967296L;
        }
        return 1L;
    }

    public static /* synthetic */ void s(oky okyVar) {
        okyVar.l(false);
    }

    public static /* synthetic */ void t(oky okyVar) {
        okyVar.n(false);
    }

    protected abstract Thread e();

    /* JADX INFO: Access modifiers changed from: protected */
    public void i(long j, EventLoopImplBase$DelayedTask eventLoopImplBase$DelayedTask) {
        DefaultExecutor.a.v(j, eventLoopImplBase$DelayedTask);
    }

    public void j() {
        throw null;
    }

    public long k() {
        throw null;
    }

    public final void l(boolean z) {
        long bK = this.a - bK(z);
        this.a = bK;
        if (bK <= 0) {
            boolean z2 = okk.a;
            if (this.e) {
                j();
            }
        }
    }

    public final void m(DispatchedTask dispatchedTask) {
        ocz oczVar = this.d;
        if (oczVar == null) {
            oczVar = new ocz();
            this.d = oczVar;
        }
        oczVar.addLast(dispatchedTask);
    }

    public final void n(boolean z) {
        this.a += bK(z);
        if (!z) {
            this.e = true;
        }
    }

    public final boolean o() {
        if (this.a >= bK(true)) {
            return true;
        }
        return false;
    }

    public final boolean p() {
        ocz oczVar = this.d;
        if (oczVar != null) {
            return oczVar.isEmpty();
        }
        return true;
    }

    public final boolean q() {
        Object removeFirst;
        ocz oczVar = this.d;
        if (oczVar != null) {
            if (oczVar.isEmpty()) {
                removeFirst = null;
            } else {
                removeFirst = oczVar.removeFirst();
            }
            DispatchedTask dispatchedTask = (DispatchedTask) removeFirst;
            if (dispatchedTask != null) {
                dispatchedTask.run();
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void r() {
        Thread e = e();
        if (Thread.currentThread() != e) {
            LockSupport.unpark(e);
        }
    }
}
