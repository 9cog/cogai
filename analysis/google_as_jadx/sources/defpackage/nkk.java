package defpackage;
/* compiled from: PG */
/* renamed from: nkk  reason: default package */
/* loaded from: classes.dex */
public final class nkk implements Runnable {
    final Runnable a;
    public boolean b;
    public boolean c;

    public nkk(Runnable runnable) {
        this.a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.b) {
            this.c = true;
            this.a.run();
        }
    }
}
