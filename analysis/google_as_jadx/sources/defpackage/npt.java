package defpackage;
/* compiled from: PG */
/* renamed from: npt  reason: default package */
/* loaded from: classes.dex */
final class npt implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ npz b;

    public npt(npz npzVar, int i) {
        this.a = i;
        this.b = npzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.b.c(this.a);
    }
}
