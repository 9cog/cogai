package defpackage;
/* compiled from: PG */
/* renamed from: cda  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cda implements Runnable {
    public final /* synthetic */ cdi a;
    private final /* synthetic */ int b;

    public /* synthetic */ cda(cdi cdiVar, int i) {
        this.b = i;
        this.a = cdiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                for (ccu ccuVar : this.a.l) {
                    ccuVar.d();
                }
                return;
            }
            for (ccu ccuVar2 : this.a.l) {
                ccuVar2.b();
            }
            return;
        }
        for (ccu ccuVar3 : this.a.l) {
            ccuVar3.e();
        }
    }
}
