package defpackage;
/* compiled from: PG */
/* renamed from: iay  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class iay implements lzc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ iay(iba ibaVar, hvs hvsVar, boolean z, int i) {
        this.d = i;
        this.b = ibaVar;
        this.c = hvsVar;
        this.a = z;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        if (this.d != 0) {
            Void r5 = (Void) obj;
            iba ibaVar = (iba) this.c;
            ibaVar.l.z();
            ibaVar.c.k(1031);
            hzv hzvVar = ibaVar.d;
            Object obj2 = this.b;
            return hzvVar.q(hzvVar.c.d(), kwy.c(new hzb(hzvVar, this.a, obj2, 0)));
        }
        Void r52 = (Void) obj;
        return ((iba) this.b).d.g((hvs) this.c, this.a);
    }

    public /* synthetic */ iay(iba ibaVar, boolean z, lzc lzcVar, int i) {
        this.d = i;
        this.c = ibaVar;
        this.a = z;
        this.b = lzcVar;
    }
}
