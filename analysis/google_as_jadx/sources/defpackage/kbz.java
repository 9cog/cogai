package defpackage;
/* compiled from: PG */
/* renamed from: kbz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class kbz implements Runnable {
    public final /* synthetic */ mnz a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ kbz(kcj kcjVar, mnz mnzVar, kcs kcsVar, int i) {
        this.d = i;
        this.b = kcjVar;
        this.a = mnzVar;
        this.c = kcsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                mnz mnzVar = this.a;
                kcj kcjVar = (kcj) this.b;
                mvi mviVar = (mvi) mnzVar;
                kce kceVar = new kce(kcjVar.a, kcjVar.d, mviVar);
                kceVar.d();
                long j = kcu.a;
                kcc kccVar = new kcc(kcjVar, mviVar, kceVar, (kcs) this.c);
                kcjVar.g.c(kceVar.c(), kccVar);
                return;
            }
            mnz mnzVar2 = this.a;
            kcj kcjVar2 = (kcj) this.b;
            mvg mvgVar = (mvg) mnzVar2;
            kcd kcdVar = new kcd(kcjVar2.a, kcjVar2.d, mvgVar);
            kcdVar.d();
            long j2 = kcu.a;
            kcb kcbVar = new kcb(kcjVar2, mvgVar, kcdVar, (kcs) this.c);
            kcjVar2.g.c(kcdVar.c(), kcbVar);
            return;
        }
        kcj kcjVar3 = (kcj) this.c;
        kbw kbwVar = new kbw(kcjVar3.a, kcjVar3.d, (nek) this.a);
        kbwVar.d();
        kbi kbiVar = kbi.a;
        boolean z = kbiVar.b;
        kbiVar.b = true;
        kbb c = kbwVar.c();
        kbi.a.b = z;
        long j3 = kcu.a;
        kcjVar3.g.c(c, new kca(kcjVar3, kbwVar, (kbj) this.b));
    }

    public /* synthetic */ kbz(kcj kcjVar, nek nekVar, kbj kbjVar, int i) {
        this.d = i;
        this.c = kcjVar;
        this.a = nekVar;
        this.b = kbjVar;
    }
}
