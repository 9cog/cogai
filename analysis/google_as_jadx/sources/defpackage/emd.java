package defpackage;
/* compiled from: PG */
/* renamed from: emd  reason: default package */
/* loaded from: classes.dex */
final class emd extends ofb implements ofx {
    final /* synthetic */ int a;
    final /* synthetic */ String b;
    final /* synthetic */ long c;
    final /* synthetic */ eln d;
    final /* synthetic */ elp e;
    private final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public emd(elp elpVar, int i, String str, long j, eln elnVar, oei oeiVar, int i2) {
        super(2, oeiVar);
        this.f = i2;
        this.e = elpVar;
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = elnVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        if (this.f != 0) {
            return ((emd) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((emd) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        if (this.f != 0) {
            obr.k(obj);
            int i = eme.a;
            long j = this.c;
            eme.a(this.e.b, new elt(this.a, this.b, j), this.d);
            return ocn.a;
        }
        obr.k(obj);
        int i2 = eme.a;
        long j2 = this.c;
        eme.b(this.e.b, new elt(this.a, this.b, j2), this.d);
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        if (this.f != 0) {
            return new emd(this.e, this.a, this.b, this.c, this.d, oeiVar, 1, null);
        }
        return new emd(this.e, this.a, this.b, this.c, this.d, oeiVar, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public emd(elp elpVar, int i, String str, long j, eln elnVar, oei oeiVar, int i2, byte[] bArr) {
        super(2, oeiVar);
        this.f = i2;
        this.e = elpVar;
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = elnVar;
    }
}
