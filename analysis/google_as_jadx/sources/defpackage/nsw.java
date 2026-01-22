package defpackage;
/* compiled from: PG */
/* renamed from: nsw  reason: default package */
/* loaded from: classes.dex */
final class nsw implements Runnable {
    final /* synthetic */ nig a;
    final /* synthetic */ ngi b;
    final /* synthetic */ nsx c;

    public nsw(nsx nsxVar, nig nigVar, ngi ngiVar) {
        this.a = nigVar;
        this.b = ngiVar;
        this.c = nsxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nsx nsxVar = this.c;
        ntg ntgVar = nsxVar.b;
        if (nsxVar == ntgVar.s && !ntgVar.t) {
            ntgVar.k(this.a);
            ngi ngiVar = this.b;
            if (ngiVar != ngi.SHUTDOWN) {
                this.c.b.F.b(2, "Entering {0} state with picker: {1}", ngiVar, this.a);
                nsx nsxVar2 = this.c;
                nsxVar2.b.o.a(this.b);
            }
        }
    }
}
