package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nqa  reason: default package */
/* loaded from: classes.dex */
public final class nqa implements Runnable {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public nqa(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, nts] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, nts] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    hgz.an(((nst) ((nqc) this.a).f).a.z.get(), "Channel must have been shut down");
                    return;
                }
                nst nstVar = (nst) this.a;
                hgz.an(nstVar.a.z.get(), "Channel must have been shut down");
                ntg ntgVar = nstVar.a;
                ntgVar.A = true;
                ntgVar.j(false);
                nstVar.a.h();
                return;
            }
            this.a.a(true);
            return;
        }
        this.a.a(false);
    }
}
