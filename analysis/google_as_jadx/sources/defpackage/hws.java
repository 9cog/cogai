package defpackage;
/* compiled from: PG */
/* renamed from: hws  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hws implements lzc {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ hws(hxj hxjVar, hvb hvbVar, hvs hvsVar, int i) {
        this.d = i;
        this.c = hxjVar;
        this.b = hvbVar;
        this.a = hvsVar;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    hvj hvjVar = (hvj) obj;
                    if (hvjVar == null) {
                        int i2 = iey.a;
                    } else {
                        int i3 = iey.a;
                    }
                    Object obj2 = this.a;
                    Object obj3 = this.b;
                    Object obj4 = this.c;
                    hvb hvbVar = (hvb) obj3;
                    return ((hxj) obj4).m((hvs) obj2, hvjVar, true, hvbVar.d, hvbVar.e);
                }
                Void r9 = (Void) obj;
                hxj hxjVar = (hxj) this.a;
                lzc lzcVar = hxjVar.h;
                return hxjVar.d.c((hvs) this.b, (kzi) this.c, lzcVar);
            }
            icm icmVar = (icm) this.c;
            hvs hvsVar = icmVar.a;
            boolean z = hvsVar.f;
            Object obj5 = this.a;
            hvj hvjVar2 = icmVar.b;
            hvd hvdVar = (hvd) this.b;
            boolean z2 = hvdVar.f;
            boolean z3 = hvdVar.g;
            hxj hxjVar2 = (hxj) obj5;
            return knj.C(hxjVar2.m(hvsVar, hvjVar2, z, z2, z3), new hwq((lgl) obj, 3), hxjVar2.e);
        }
        Void r92 = (Void) obj;
        hxj hxjVar3 = (hxj) this.a;
        lzc lzcVar2 = hxjVar3.h;
        return hxjVar3.d.c((hvs) this.b, (kzi) this.c, lzcVar2);
    }

    public /* synthetic */ hws(hxj hxjVar, hvs hvsVar, kzi kziVar, int i) {
        this.d = i;
        this.a = hxjVar;
        this.b = hvsVar;
        this.c = kziVar;
    }

    public /* synthetic */ hws(hxj hxjVar, icm icmVar, hvd hvdVar, int i) {
        this.d = i;
        this.a = hxjVar;
        this.c = icmVar;
        this.b = hvdVar;
    }
}
