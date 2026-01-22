package i8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* loaded from: classes.dex */
public class z {

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f9795b = AtomicIntegerFieldUpdater.newUpdater(z.class, "_handled");
    private volatile int _handled;

    /* renamed from: a  reason: collision with root package name */
    public final Throwable f9796a;

    public z(Throwable th, boolean z9) {
        this.f9796a = th;
        this._handled = z9 ? 1 : 0;
    }

    public /* synthetic */ z(Throwable th, boolean z9, int i10, kotlin.jvm.internal.g gVar) {
        this(th, (i10 & 2) != 0 ? false : z9);
    }

    public final boolean a() {
        return f9795b.get(this) != 0;
    }

    public final boolean b() {
        return f9795b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return n0.a(this) + '[' + this.f9796a + ']';
    }
}
