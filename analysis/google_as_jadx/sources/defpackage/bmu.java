package defpackage;
/* compiled from: PG */
/* renamed from: bmu  reason: default package */
/* loaded from: classes.dex */
final class bmu extends ofb implements ofx {
    final /* synthetic */ bmv a;
    final /* synthetic */ long b;
    private final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bmu(bmv bmvVar, long j, oei oeiVar, int i) {
        super(2, oeiVar);
        this.c = i;
        this.a = bmvVar;
        this.b = j;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        if (this.c != 0) {
            return ((bmu) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((bmu) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        if (this.c != 0) {
            obr.k(obj);
            this.a.a.b(this.b);
            return ocn.a;
        }
        obr.k(obj);
        this.a.b.b(this.b);
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        if (this.c != 0) {
            return new bmu(this.a, this.b, oeiVar, 1, null);
        }
        return new bmu(this.a, this.b, oeiVar, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bmu(bmv bmvVar, long j, oei oeiVar, int i, byte[] bArr) {
        super(2, oeiVar);
        this.c = i;
        this.a = bmvVar;
        this.b = j;
    }
}
