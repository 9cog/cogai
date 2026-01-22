package i8;

import i8.b1;
import java.util.concurrent.locks.LockSupport;
/* loaded from: classes.dex */
public abstract class c1 extends a1 {
    protected abstract Thread e0();

    /* JADX INFO: Access modifiers changed from: protected */
    public void f0(long j10, b1.a aVar) {
        o0.f9745m.q0(j10, aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void g0() {
        Thread e02 = e0();
        if (Thread.currentThread() != e02) {
            c.a();
            LockSupport.unpark(e02);
        }
    }
}
