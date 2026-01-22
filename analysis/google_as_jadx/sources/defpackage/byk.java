package defpackage;

import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: byk  reason: default package */
/* loaded from: classes.dex */
public final class byk extends ofb implements ofx {
    int a;
    final /* synthetic */ ond b;
    final /* synthetic */ byl c;
    final /* synthetic */ List d;
    final /* synthetic */ boc e;
    final /* synthetic */ List f;
    final /* synthetic */ bol g;
    final /* synthetic */ cai h;
    final /* synthetic */ can i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public byk(ond ondVar, byl bylVar, List list, boc bocVar, List list2, bol bolVar, cai caiVar, can canVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = ondVar;
        this.c = bylVar;
        this.d = list;
        this.e = bocVar;
        this.f = list2;
        this.g = bolVar;
        this.h = caiVar;
        this.i = canVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((byk) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        Object c;
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i != 0) {
            c = obj;
        } else {
            ond ondVar = this.b;
            this.a = 1;
            c = ondVar.c(this);
            if (c == oeqVar) {
                return oeqVar;
            }
        }
        long j = ((oiw) c).a;
        byl bylVar = this.c;
        List list = this.d;
        boc bocVar = this.e;
        List<byc> list2 = this.f;
        bol bolVar = this.g;
        cai caiVar = this.h;
        can canVar = this.i;
        lph lphVar = byl.a;
        int i2 = cah.c;
        epa epaVar = new epa(null);
        nqj nqjVar = new nqj(null, null, null, null, null);
        for (byc bycVar : list2) {
            nqjVar.x().f(bycVar.d.a());
        }
        epaVar.d(nqjVar.w());
        epaVar.e(bolVar);
        cah c2 = epaVar.c();
        bylVar.b.d(list);
        cap capVar = bylVar.b;
        String str = bocVar.a;
        boq boqVar = bocVar.d;
        String b = bocVar.e.b();
        efu efuVar = bocVar.c;
        capVar.c(str, boqVar, b, (efuVar == null || (r4 = efuVar.b()) == null) ? "" : "", bocVar.g, c2, oiw.b(j), bocVar.b, caiVar, canVar);
        ehd ehdVar = bylVar.c;
        if (ehdVar != null) {
            ehdVar.b(ehc.AUTOFILL_REQUEST);
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new byk(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, oeiVar);
    }
}
