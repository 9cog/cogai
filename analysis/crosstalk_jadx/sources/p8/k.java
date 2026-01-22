package p8;

import i8.n0;
/* loaded from: classes.dex */
public final class k extends h {

    /* renamed from: g  reason: collision with root package name */
    public final Runnable f12686g;

    public k(Runnable runnable, long j10, i iVar) {
        super(j10, iVar);
        this.f12686g = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f12686g.run();
        } finally {
            this.f12684f.a();
        }
    }

    public String toString() {
        return "Task[" + n0.a(this.f12686g) + '@' + n0.b(this.f12686g) + ", " + this.f12683e + ", " + this.f12684f + ']';
    }
}
