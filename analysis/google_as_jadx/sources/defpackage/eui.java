package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: eui  reason: default package */
/* loaded from: classes.dex */
final class eui extends ofb implements oft {
    int a;
    final /* synthetic */ euj b;
    final /* synthetic */ List c;
    final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eui(euj eujVar, List list, int i, oei oeiVar) {
        super(1, oeiVar);
        this.b = eujVar;
        this.c = list;
        this.d = i;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        return new eui(this.b, this.c, this.d, (oei) obj).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            euj eujVar = this.b;
            List list = this.c;
            int i2 = this.d;
            this.a = 1;
            obj = dph.j(eujVar, list, i2, this);
            if (obj == oeqVar) {
                return oeqVar;
            }
        }
        return obj;
    }
}
