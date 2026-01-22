package defpackage;
/* compiled from: PG */
/* renamed from: maz  reason: default package */
/* loaded from: classes.dex */
final class maz implements Runnable {
    final /* synthetic */ Runnable a;

    public maz(Runnable runnable) {
        this.a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.run();
    }

    public final String toString() {
        return this.a.toString();
    }
}
