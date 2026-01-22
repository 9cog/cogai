package kotlinx.coroutines;
/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class EventLoopImplBase$DelayedTask implements Runnable, Comparable, oku, ory {
    public volatile Object _heap;
    private int a = -1;
    public long b;

    public EventLoopImplBase$DelayedTask(long j) {
        this.b = j;
    }

    @Override // defpackage.ory
    public final int b() {
        return this.a;
    }

    @Override // defpackage.oku
    public final void bC() {
        okz okzVar;
        synchronized (this) {
            Object obj = this._heap;
            if (obj == olb.a) {
                return;
            }
            if (obj instanceof okz) {
                okzVar = (okz) obj;
            } else {
                okzVar = null;
            }
            if (okzVar != null) {
                synchronized (okzVar) {
                    if (c() != null) {
                        int b = b();
                        boolean z = okk.a;
                        okzVar.d(b);
                    }
                }
            }
            this._heap = olb.a;
        }
    }

    @Override // defpackage.ory
    public final orx c() {
        Object obj = this._heap;
        if (obj instanceof orx) {
            return (orx) obj;
        }
        return null;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        int i = ((this.b - ((EventLoopImplBase$DelayedTask) obj).b) > 0L ? 1 : ((this.b - ((EventLoopImplBase$DelayedTask) obj).b) == 0L ? 0 : -1));
        if (i > 0) {
            return 1;
        }
        if (i >= 0) {
            return 0;
        }
        return -1;
    }

    @Override // defpackage.ory
    public final void d(orx orxVar) {
        if (this._heap != olb.a) {
            this._heap = orxVar;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @Override // defpackage.ory
    public final void e(int i) {
        this.a = i;
    }

    public String toString() {
        long j = this.b;
        return "Delayed[nanos=" + j + "]";
    }
}
