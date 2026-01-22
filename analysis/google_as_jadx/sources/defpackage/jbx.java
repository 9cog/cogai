package defpackage;

import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: jbx  reason: default package */
/* loaded from: classes.dex */
public final class jbx extends ofb implements ofx {
    int a;
    final /* synthetic */ jby b;
    final /* synthetic */ List c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jbx(jby jbyVar, List list, oei oeiVar) {
        super(2, oeiVar);
        this.b = jbyVar;
        this.c = list;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((jbx) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            jby jbyVar = this.b;
            List list = this.c;
            this.a = 1;
            ArrayList arrayList = new ArrayList(obr.aC(list));
            lnr listIterator = ((lgq) list).listIterator();
            while (listIterator.hasNext()) {
                jbw jbwVar = (jbw) listIterator.next();
                jcn jcnVar = jbwVar.c;
                if (jcnVar == null) {
                    jcnVar = jcn.a;
                }
                String str = jcnVar.c;
                ogo.d(str, "getPackageName(...)");
                arrayList.add(new jbn(hjl.t(str, ((jct) jbyVar).a.a()), jbwVar));
            }
            Object i2 = ((jct) jbyVar).b.i(arrayList, this);
            if (i2 != oeq.a) {
                i2 = ocn.a;
            }
            if (i2 == oeqVar) {
                return oeqVar;
            }
            return null;
        }
        return null;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new jbx(this.b, this.c, oeiVar);
    }
}
