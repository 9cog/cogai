package i8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* loaded from: classes.dex */
final class o1 extends s1 {

    /* renamed from: j  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f9747j = AtomicIntegerFieldUpdater.newUpdater(o1.class, "_invoked");
    private volatile int _invoked;

    /* renamed from: i  reason: collision with root package name */
    private final y7.l<Throwable, o7.r> f9748i;

    /* JADX WARN: Multi-variable type inference failed */
    public o1(y7.l<? super Throwable, o7.r> lVar) {
        this.f9748i = lVar;
    }

    @Override // y7.l
    public /* bridge */ /* synthetic */ o7.r invoke(Throwable th) {
        u(th);
        return o7.r.f12379a;
    }

    @Override // i8.b0
    public void u(Throwable th) {
        if (f9747j.compareAndSet(this, 0, 1)) {
            this.f9748i.invoke(th);
        }
    }
}
