package defpackage;
/* compiled from: PG */
/* renamed from: ifn  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ifn implements lzc {
    public final /* synthetic */ ifq a;
    private final /* synthetic */ int b;

    public /* synthetic */ ifn(ifq ifqVar, int i) {
        this.b = i;
        this.a = ifqVar;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        if (this.b != 0) {
            hvv hvvVar = (hvv) obj;
            hvx hvxVar = hvvVar.f;
            if (hvxVar == null) {
                hvxVar = hvx.a;
            }
            if ((hvxVar.b & 1) != 0) {
                hvx hvxVar2 = hvvVar.f;
                if (hvxVar2 == null) {
                    hvxVar2 = hvx.a;
                }
                return mgb.I(hvxVar2);
            }
            ifq ifqVar = this.a;
            return ihe.d(ifqVar.c.b(new ifm(ifqVar, 2), ifqVar.a)).f(new ifn(ifqVar, 0), ifqVar.a).e(new kza() { // from class: ifo
                @Override // defpackage.kza
                public final Object a(Object obj2) {
                    hvx hvxVar3 = ((hvv) obj2).f;
                    if (hvxVar3 == null) {
                        return hvx.a;
                    }
                    return hvxVar3;
                }
            }, ifqVar.a);
        }
        Void r3 = (Void) obj;
        return this.a.c.a();
    }
}
