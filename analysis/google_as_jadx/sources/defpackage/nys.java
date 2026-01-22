package defpackage;
/* compiled from: PG */
/* renamed from: nys  reason: default package */
/* loaded from: classes.dex */
final class nys implements Runnable {
    final /* synthetic */ nyu a;

    public nys(nyu nyuVar) {
        this.a = nyuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nyu nyuVar = this.a;
        nyuVar.l.execute(nyuVar.n);
        synchronized (this.a.j) {
            nyu nyuVar2 = this.a;
            nyuVar2.u = Integer.MAX_VALUE;
            nyuVar2.q();
        }
    }
}
