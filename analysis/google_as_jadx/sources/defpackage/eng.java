package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: eng  reason: default package */
/* loaded from: classes.dex */
public final class eng extends ofb implements ofx {
    final /* synthetic */ enk a;
    final /* synthetic */ String b;
    final /* synthetic */ boolean c;
    final /* synthetic */ elm d;
    private /* synthetic */ Object e;
    private final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eng(enk enkVar, String str, boolean z, elm elmVar, oei oeiVar, int i) {
        super(2, oeiVar);
        this.f = i;
        this.a = enkVar;
        this.b = str;
        this.c = z;
        this.d = elmVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        if (this.f != 0) {
            return ((eng) c((elq) obj, (oei) obj2)).b(ocn.a);
        }
        return ((eng) c((elq) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        if (this.f != 0) {
            obr.k(obj);
            int intValue = ((Number) this.a.c.a(this.b)).intValue();
            elm elmVar = this.d;
            ((elq) this.e).e(intValue, this.b, this.c, elmVar);
            return ocn.a;
        }
        obr.k(obj);
        int intValue2 = ((Number) this.a.c.a(this.b)).intValue();
        elm elmVar2 = this.d;
        ((elq) this.e).i(intValue2, this.b, this.c, elmVar2);
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        if (this.f != 0) {
            eng engVar = new eng(this.a, this.b, this.c, this.d, oeiVar, 1, null);
            engVar.e = obj;
            return engVar;
        }
        eng engVar2 = new eng(this.a, this.b, this.c, this.d, oeiVar, 0);
        engVar2.e = obj;
        return engVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eng(enk enkVar, String str, boolean z, elm elmVar, oei oeiVar, int i, byte[] bArr) {
        super(2, oeiVar);
        this.f = i;
        this.a = enkVar;
        this.b = str;
        this.c = z;
        this.d = elmVar;
    }
}
