package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nrw  reason: default package */
/* loaded from: classes.dex */
public final class nrw implements Runnable {
    final /* synthetic */ npn a;
    final /* synthetic */ boolean b;
    final /* synthetic */ nse c;

    public nrw(nse nseVar, npn npnVar, boolean z) {
        this.a = npnVar;
        this.b = z;
        this.c = nseVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.m.c(this.a, this.b);
    }
}
