package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: eni  reason: default package */
/* loaded from: classes.dex */
public final class eni extends ofb implements ofx {
    final /* synthetic */ enk a;
    final /* synthetic */ String b;
    final /* synthetic */ int c;
    final /* synthetic */ elm d;
    private /* synthetic */ Object e;
    private final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eni(enk enkVar, String str, int i, elm elmVar, oei oeiVar, int i2) {
        super(2, oeiVar);
        this.f = i2;
        this.a = enkVar;
        this.b = str;
        this.c = i;
        this.d = elmVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        if (this.f != 0) {
            return ((eni) c((elq) obj, (oei) obj2)).b(ocn.a);
        }
        return ((eni) c((elq) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        if (this.f != 0) {
            obr.k(obj);
            int intValue = ((Number) this.a.c.a(this.b)).intValue();
            elm elmVar = this.d;
            ((elq) this.e).f(intValue, this.b, this.c, elmVar);
            return ocn.a;
        }
        obr.k(obj);
        int intValue2 = ((Number) this.a.c.a(this.b)).intValue();
        elm elmVar2 = this.d;
        ((elq) this.e).j(intValue2, this.b, this.c, elmVar2);
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        if (this.f != 0) {
            eni eniVar = new eni(this.a, this.b, this.c, this.d, oeiVar, 1, null);
            eniVar.e = obj;
            return eniVar;
        }
        eni eniVar2 = new eni(this.a, this.b, this.c, this.d, oeiVar, 0);
        eniVar2.e = obj;
        return eniVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eni(enk enkVar, String str, int i, elm elmVar, oei oeiVar, int i2, byte[] bArr) {
        super(2, oeiVar);
        this.f = i2;
        this.a = enkVar;
        this.b = str;
        this.c = i;
        this.d = elmVar;
    }
}
