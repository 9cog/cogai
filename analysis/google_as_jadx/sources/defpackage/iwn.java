package defpackage;

import android.os.RemoteException;
import java.util.List;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: iwn  reason: default package */
/* loaded from: classes.dex */
public final class iwn extends ofb implements ofx {
    int a;
    final /* synthetic */ iwp b;
    final /* synthetic */ Object c;
    final /* synthetic */ Object d;
    private final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iwn(iwp iwpVar, List list, oft oftVar, oei oeiVar, int i) {
        super(2, oeiVar);
        this.e = i;
        this.b = iwpVar;
        this.c = list;
        this.d = oftVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        int i = this.e;
        if (i != 0) {
            if (i != 1) {
                return ((iwn) c((okh) obj, (oei) obj2)).b(ocn.a);
            }
            return ((iwn) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((iwn) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r10v7, types: [okn, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, oft] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, oft] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, oft] */
    @Override // defpackage.oev
    public final Object b(Object obj) {
        int i = this.e;
        if (i != 0) {
            if (i != 1) {
                oeq oeqVar = oeq.a;
                int i2 = this.a;
                obr.k(obj);
                if (i2 == 0) {
                    iwn iwnVar = new iwn(this.b, (List) this.c, (oft) this.d, (oei) null, 0);
                    this.a = 1;
                    if (ogo.D(iwnVar, this) == oeqVar) {
                        return oeqVar;
                    }
                }
                return ocn.a;
            }
            oeq oeqVar2 = oeq.a;
            if (this.a != 0) {
                obr.k(obj);
            } else {
                obr.k(obj);
                ?? r10 = this.d;
                this.a = 1;
                obj = r10.l(this);
                if (obj == oeqVar2) {
                    return oeqVar2;
                }
            }
            ?? r0 = this.c;
            iwp iwpVar = this.b;
            iwa iwaVar = (iwa) obj;
            for (iwi iwiVar : r0) {
                iwpVar.e(iwaVar, iwiVar);
            }
            return iwaVar;
        }
        oeq oeqVar3 = oeq.a;
        try {
            if (this.a != 0) {
                obr.k(obj);
            } else {
                obr.k(obj);
                okn oknVar = this.b.b;
                this.a = 1;
                obj = oknVar.l(this);
                if (obj == oeqVar3) {
                    return oeqVar3;
                }
            }
            ((iwa) obj).k(this.c, new iwm(this.d));
        } catch (RemoteException e) {
            this.d.a(e);
        }
        return ocn.a;
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [okn, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.Set, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, oft] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, oft] */
    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        int i = this.e;
        if (i != 0) {
            if (i != 1) {
                return new iwn(this.b, this.c, this.d, oeiVar, 2, null);
            }
            return new iwn((okn) this.d, (Set) this.c, this.b, oeiVar, 1);
        }
        return new iwn(this.b, (List) this.c, (oft) this.d, oeiVar, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iwn(iwp iwpVar, List list, oft oftVar, oei oeiVar, int i, byte[] bArr) {
        super(2, oeiVar);
        this.e = i;
        this.b = iwpVar;
        this.c = list;
        this.d = oftVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iwn(okn oknVar, Set set, iwp iwpVar, oei oeiVar, int i) {
        super(2, oeiVar);
        this.e = i;
        this.d = oknVar;
        this.c = set;
        this.b = iwpVar;
    }
}
