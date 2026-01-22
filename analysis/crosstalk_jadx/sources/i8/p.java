package i8;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* loaded from: classes.dex */
public final class p extends z {

    /* renamed from: c  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f9749c = AtomicIntegerFieldUpdater.newUpdater(p.class, "_resumed");
    private volatile int _resumed;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p(q7.d<?> dVar, Throwable th, boolean z9) {
        super(th, z9);
        if (th == null) {
            th = new CancellationException("Continuation " + dVar + " was cancelled normally");
        }
        this._resumed = 0;
    }

    public final boolean c() {
        return f9749c.compareAndSet(this, 0, 1);
    }
}
