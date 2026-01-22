package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: hwq  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hwq implements kza {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ hwq(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        Void r3 = (Void) obj;
                        return (hug) ((mns) this.a).m();
                    }
                    hug hugVar = (hug) obj;
                    Object obj2 = this.a;
                    if (hugVar != null) {
                        ((lgl) obj2).h(hugVar);
                    }
                    return obj2;
                }
                return new icn((hvj) this.a, (hvj) obj);
            }
            List<icm> list = (List) obj;
            int i2 = lgq.d;
            lgl lglVar = new lgl();
            if (((hvd) this.a).a) {
                lglVar.i(list);
                return lglVar.f();
            }
            for (icm icmVar : list) {
                hvs hvsVar = icmVar.a;
                hvj hvjVar = icmVar.b;
                lglVar.h(icmVar);
            }
            return lglVar.f();
        }
        hug hugVar2 = (hug) obj;
        if (hugVar2 != null) {
            Object obj3 = this.a;
            ((hxj) obj3).b.h(hxj.l(hugVar2));
        }
        return hugVar2;
    }
}
