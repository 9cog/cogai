package defpackage;

import java.util.concurrent.locks.LockSupport;
/* compiled from: PG */
/* renamed from: ojj  reason: default package */
/* loaded from: classes.dex */
public final class ojj extends oje {
    public final oky b;
    private final Thread e;

    public ojj(oeo oeoVar, Thread thread, oky okyVar) {
        super(oeoVar, true);
        this.e = thread;
        this.b = okyVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.olt
    public final void bR(Object obj) {
        if (!ogo.i(Thread.currentThread(), this.e)) {
            LockSupport.unpark(this.e);
        }
    }

    @Override // defpackage.olt
    protected final boolean n() {
        return true;
    }
}
