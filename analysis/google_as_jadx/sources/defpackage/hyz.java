package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: hyz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hyz implements lzb {
    public final /* synthetic */ hzv a;
    public final /* synthetic */ hvs b;
    public final /* synthetic */ lzc c;
    public final /* synthetic */ List d;
    private final /* synthetic */ int e;

    public /* synthetic */ hyz(hzv hzvVar, hvs hvsVar, lzc lzcVar, List list, int i) {
        this.e = i;
        this.a = hzvVar;
        this.b = hvsVar;
        this.c = lzcVar;
        this.d = list;
    }

    @Override // defpackage.lzb
    public final man a() {
        if (this.e != 0) {
            List list = this.d;
            lzc lzcVar = this.c;
            hvs hvsVar = this.b;
            hzv hzvVar = this.a;
            return hzvVar.k.p(new hyz(hzvVar, hvsVar, lzcVar, list, 0), hzvVar.e);
        }
        hvs hvsVar2 = this.b;
        hzv hzvVar2 = this.a;
        return hzvVar2.q(knj.B(new hzk(hzvVar2, hvsVar2, 1), hzvVar2.e), new hza(hzvVar2, hvsVar2, this.c, this.d, 10));
    }
}
