package defpackage;
/* compiled from: PG */
/* renamed from: bmt  reason: default package */
/* loaded from: classes.dex */
final class bmt extends ofb implements ofx {
    int a;
    final /* synthetic */ bmv b;
    private final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bmt(bmv bmvVar, oei oeiVar, int i) {
        super(2, oeiVar);
        this.c = i;
        this.b = bmvVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                return ((bmt) c((okh) obj, (oei) obj2)).b(ocn.a);
            }
            return ((bmt) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((bmt) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                oeq oeqVar = oeq.a;
                int i2 = this.a;
                obr.k(obj);
                if (i2 == 0) {
                    man d = this.b.c.d(0);
                    ogo.d(d, "clearAllData(...)");
                    this.a = 1;
                    if (ogy.ah(d, this) == oeqVar) {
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
                man d2 = this.b.a.d(0);
                ogo.d(d2, "clearAllData(...)");
                this.a = 1;
                if (ogy.ah(d2, this) == oeqVar2) {
                    return oeqVar2;
                }
            }
            return ocn.a;
        }
        oeq oeqVar3 = oeq.a;
        if (this.a != 0) {
            obr.k(obj);
        } else {
            obr.k(obj);
            man d3 = this.b.b.d(0);
            ogo.d(d3, "clearAllData(...)");
            this.a = 1;
            if (ogy.ah(d3, this) == oeqVar3) {
                return oeqVar3;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                return new bmt(this.b, oeiVar, 2, (char[]) null);
            }
            return new bmt(this.b, oeiVar, 1, (byte[]) null);
        }
        return new bmt(this.b, oeiVar, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bmt(bmv bmvVar, oei oeiVar, int i, byte[] bArr) {
        super(2, oeiVar);
        this.c = i;
        this.b = bmvVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bmt(bmv bmvVar, oei oeiVar, int i, char[] cArr) {
        super(2, oeiVar);
        this.c = i;
        this.b = bmvVar;
    }
}
