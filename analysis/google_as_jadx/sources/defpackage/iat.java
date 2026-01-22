package defpackage;
/* compiled from: PG */
/* renamed from: iat  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class iat implements lzc {
    public final /* synthetic */ iba a;
    public final /* synthetic */ hvs b;
    public final /* synthetic */ lzc c;
    private final /* synthetic */ int d;

    public /* synthetic */ iat(iba ibaVar, hvs hvsVar, lzc lzcVar, int i) {
        this.d = i;
        this.a = ibaVar;
        this.b = hvsVar;
        this.c = lzcVar;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        if (this.d != 0) {
            if (((Boolean) obj).booleanValue()) {
                lzc lzcVar = this.c;
                hvs hvsVar = this.b;
                iba ibaVar = this.a;
                man g = ibaVar.d.g(hvsVar, false);
                return ihe.d(g).f(new iat(ibaVar, hvsVar, lzcVar, 0), ibaVar.j).f(new iau(ibaVar, g, 0), ibaVar.j);
            }
            return mai.a;
        }
        hvj hvjVar = (hvj) obj;
        if (hvjVar == null) {
            return mgb.I(hzu.PENDING);
        }
        lzc lzcVar2 = this.c;
        hvs hvsVar2 = this.b;
        iba ibaVar2 = this.a;
        return ibaVar2.d.C(hvsVar2, hvjVar, lzcVar2, new ggp(ibaVar2.c, (byte[]) null));
    }
}
