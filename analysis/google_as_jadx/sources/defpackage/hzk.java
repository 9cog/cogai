package defpackage;
/* compiled from: PG */
/* renamed from: hzk  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hzk implements lzb {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ hzk(hzv hzvVar, hvs hvsVar, int i) {
        this.c = i;
        this.b = hzvVar;
        this.a = hvsVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.concurrent.Future, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.concurrent.Future, java.lang.Object] */
    @Override // defpackage.lzb
    public final man a() {
        if (this.c != 0) {
            Object obj = this.a;
            hzv hzvVar = (hzv) this.b;
            hvs hvsVar = (hvs) obj;
            man g = hzvVar.g(hvsVar, false);
            man g2 = hzvVar.g(hvsVar, true);
            return gsc.I(g, g2).n(new hzk(g, g2, 0), hzvVar.e);
        }
        return mgb.I(new icn((hvj) mgb.P(this.a), (hvj) mgb.P(this.b)));
    }

    public /* synthetic */ hzk(man manVar, man manVar2, int i) {
        this.c = i;
        this.a = manVar;
        this.b = manVar2;
    }
}
