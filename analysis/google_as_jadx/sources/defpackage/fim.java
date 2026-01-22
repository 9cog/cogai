package defpackage;

import j$.util.Collection;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: fim  reason: default package */
/* loaded from: classes.dex */
final class fim extends ofb implements ofx {
    Object a;
    int b;
    final /* synthetic */ fio c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fim(fio fioVar, oei oeiVar) {
        super(2, oeiVar);
        this.c = fioVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fim) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.oev
    public final Object b(Object obj) {
        Iterator it;
        oeq oeqVar = oeq.a;
        if (this.b != 0) {
            Object obj2 = this.a;
            obr.k(obj);
            it = obj2;
        } else {
            obr.k(obj);
            this.c.a.g();
            jzm jzmVar = this.c.d;
            for (fez fezVar : jzmVar.g.values()) {
                fezVar.b();
            }
            Object obj3 = jzmVar.e;
            Collection.EL.forEach(((fjv) obj3).a, new fjt(0));
            it = this.c.c.iterator();
        }
        while (it.hasNext()) {
            this.a = it;
            this.b = 1;
            if (((ewy) it.next()).e(this) == oeqVar) {
                return oeqVar;
            }
        }
        this.c.b.a();
        return true;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new fim(this.c, oeiVar);
    }
}
