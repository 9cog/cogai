package defpackage;

import java.util.List;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ene  reason: default package */
/* loaded from: classes.dex */
public final class ene extends ofb implements ofx {
    final /* synthetic */ enk a;
    final /* synthetic */ String b;
    final /* synthetic */ elm c;
    final /* synthetic */ Object d;
    private /* synthetic */ Object e;
    private final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ene(enk enkVar, String str, String str2, elm elmVar, oei oeiVar, int i) {
        super(2, oeiVar);
        this.f = i;
        this.a = enkVar;
        this.d = str;
        this.b = str2;
        this.c = elmVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        int i = this.f;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return ((ene) c((elq) obj, (oei) obj2)).b(ocn.a);
                }
                return ((ene) c((elq) obj, (oei) obj2)).b(ocn.a);
            }
            return ((ene) c((elq) obj, (oei) obj2)).b(ocn.a);
        }
        return ((ene) c((elq) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.lang.Iterable] */
    @Override // defpackage.oev
    public final Object b(Object obj) {
        int i = this.f;
        List list = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    obr.k(obj);
                    elq elqVar = (elq) this.e;
                    int intValue = ((Number) this.a.c.a(this.b)).intValue();
                    ?? r2 = this.d;
                    if (r2 != 0) {
                        list = obr.as(r2);
                    }
                    elqVar.m(intValue, this.b, list, this.c);
                    return ocn.a;
                }
                obr.k(obj);
                ((elq) this.e).l(((Number) this.a.c.a(this.b)).intValue(), this.b, (String) this.d, this.c);
                return ocn.a;
            }
            obr.k(obj);
            int intValue2 = ((Number) this.a.c.a(this.d)).intValue();
            elm elmVar = this.c;
            ((elq) this.e).g(intValue2, (String) this.d, this.b, elmVar);
            return ocn.a;
        }
        obr.k(obj);
        elq elqVar2 = (elq) this.e;
        int intValue3 = ((Number) this.a.c.a(this.b)).intValue();
        ?? r22 = this.d;
        if (r22 != 0) {
            list = obr.as(r22);
        }
        elqVar2.h(intValue3, this.b, list, this.c);
        return ocn.a;
    }

    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.Set, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Set, java.lang.Object] */
    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        int i = this.f;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    ene eneVar = new ene(this.a, this.b, (Set) this.d, this.c, oeiVar, 3, (byte[]) null);
                    eneVar.e = obj;
                    return eneVar;
                }
                ene eneVar2 = new ene(this.a, this.b, (String) this.d, this.c, oeiVar, 2, (byte[]) null);
                eneVar2.e = obj;
                return eneVar2;
            }
            ene eneVar3 = new ene(this.a, (String) this.d, this.b, this.c, oeiVar, 1);
            eneVar3.e = obj;
            return eneVar3;
        }
        ene eneVar4 = new ene(this.a, this.b, (Set) this.d, this.c, oeiVar, 0);
        eneVar4.e = obj;
        return eneVar4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ene(enk enkVar, String str, String str2, elm elmVar, oei oeiVar, int i, byte[] bArr) {
        super(2, oeiVar);
        this.f = i;
        this.a = enkVar;
        this.b = str;
        this.d = str2;
        this.c = elmVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ene(enk enkVar, String str, Set set, elm elmVar, oei oeiVar, int i) {
        super(2, oeiVar);
        this.f = i;
        this.a = enkVar;
        this.b = str;
        this.d = set;
        this.c = elmVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ene(enk enkVar, String str, Set set, elm elmVar, oei oeiVar, int i, byte[] bArr) {
        super(2, oeiVar);
        this.f = i;
        this.a = enkVar;
        this.b = str;
        this.d = set;
        this.c = elmVar;
    }
}
