package defpackage;
/* compiled from: PG */
/* renamed from: axy  reason: default package */
/* loaded from: classes.dex */
final class axy implements Runnable {
    final axz a;
    final Runnable b;

    public axy(axz axzVar, Runnable runnable) {
        this.a = axzVar;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.b.run();
            synchronized (this.a.b) {
                this.a.a();
            }
        } catch (Throwable th) {
            synchronized (this.a.b) {
                this.a.a();
                throw th;
            }
        }
    }
}
