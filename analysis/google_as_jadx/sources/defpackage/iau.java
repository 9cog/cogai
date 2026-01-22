package defpackage;
/* compiled from: PG */
/* renamed from: iau  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class iau implements lzc {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ iau(iba ibaVar, hvs hvsVar, int i) {
        this.c = i;
        this.b = ibaVar;
        this.a = hvsVar;
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.concurrent.Future, java.lang.Object] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    Void r8 = (Void) obj;
                    mnz mnzVar = (mnz) this.a;
                    mns builder = mnzVar.toBuilder();
                    if (!builder.b.isMutable()) {
                        builder.o();
                    }
                    Object obj2 = this.b;
                    hvs hvsVar = (hvs) builder.b;
                    hvsVar.b |= 8;
                    hvsVar.f = false;
                    hvs hvsVar2 = (hvs) builder.m();
                    hzv hzvVar = ((iba) obj2).d;
                    return hzvVar.q(hzvVar.c.g(hvsVar2), new hyq(hzvVar, (mnz) hvsVar2, mnzVar, 8));
                }
                Void r82 = (Void) obj;
                icm icmVar = (icm) this.b;
                hvj hvjVar = icmVar.b;
                hvi hviVar = hvjVar.c;
                if (hviVar == null) {
                    hviVar = hvi.a;
                }
                mns builder2 = hviVar.toBuilder();
                if (!builder2.b.isMutable()) {
                    builder2.o();
                }
                hvi hviVar2 = (hvi) builder2.b;
                hviVar2.b |= 32;
                hviVar2.h = true;
                hvi hviVar3 = (hvi) builder2.m();
                mns builder3 = hvjVar.toBuilder();
                if (!builder3.b.isMutable()) {
                    builder3.o();
                }
                Object obj3 = this.a;
                hvj hvjVar2 = (hvj) builder3.b;
                hviVar3.getClass();
                hvjVar2.c = hviVar3;
                hvjVar2.b = 1 | hvjVar2.b;
                iba ibaVar = (iba) obj3;
                return knj.C(ibaVar.e.l(icmVar.a, (hvj) builder3.m()), new iaq(0), ibaVar.j);
            }
            Void r83 = (Void) obj;
            iba ibaVar2 = (iba) this.a;
            ibaVar2.l.B();
            ibaVar2.c.k(1032);
            hzv hzvVar2 = ibaVar2.d;
            return hzvVar2.q(hzvVar2.c.d(), kwy.c(new hyv(hzvVar2, this.b, 12)));
        }
        if (((hzu) obj) == hzu.DOWNLOADED) {
            ?? r84 = this.b;
            Object obj4 = this.a;
            hvj hvjVar3 = (hvj) mgb.P(r84);
            hgz.at(hvjVar3);
            ((iba) obj4).c.l(1034, hvjVar3.d, hvjVar3.f, hvjVar3.s, hvjVar3.t);
        }
        return mai.a;
    }

    public /* synthetic */ iau(iba ibaVar, Object obj, int i) {
        this.c = i;
        this.a = ibaVar;
        this.b = obj;
    }
}
