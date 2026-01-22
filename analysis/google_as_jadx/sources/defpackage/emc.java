package defpackage;
/* compiled from: PG */
/* renamed from: emc  reason: default package */
/* loaded from: classes.dex */
final class emc extends ofb implements ofx {
    final /* synthetic */ int a;
    final /* synthetic */ String b;
    final /* synthetic */ int c;
    final /* synthetic */ eln d;
    final /* synthetic */ elp e;
    private final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public emc(elp elpVar, int i, String str, int i2, eln elnVar, oei oeiVar, int i3) {
        super(2, oeiVar);
        this.f = i3;
        this.e = elpVar;
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = elnVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        if (this.f != 0) {
            return ((emc) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((emc) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        if (this.f != 0) {
            obr.k(obj);
            int i = eme.a;
            int i2 = this.a;
            eme.a(this.e.b, new els(this.c, this.b, i2), this.d);
            return ocn.a;
        }
        obr.k(obj);
        int i3 = eme.a;
        int i4 = this.c;
        eme.b(this.e.b, new els(this.a, this.b, i4), this.d);
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        if (this.f != 0) {
            return new emc(this.e, this.c, this.b, this.a, this.d, oeiVar, 1, null);
        }
        return new emc(this.e, this.a, this.b, this.c, this.d, oeiVar, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public emc(elp elpVar, int i, String str, int i2, eln elnVar, oei oeiVar, int i3, byte[] bArr) {
        super(2, oeiVar);
        this.f = i3;
        this.e = elpVar;
        this.c = i;
        this.b = str;
        this.a = i2;
        this.d = elnVar;
    }
}
