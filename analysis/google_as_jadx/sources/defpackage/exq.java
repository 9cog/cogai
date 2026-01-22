package defpackage;
/* compiled from: PG */
/* renamed from: exq  reason: default package */
/* loaded from: classes.dex */
final class exq extends ofb implements ofx {
    int a;
    final /* synthetic */ eya b;
    final /* synthetic */ String c;
    final /* synthetic */ boolean d;
    private final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public exq(eya eyaVar, String str, boolean z, oei oeiVar, int i) {
        super(2, oeiVar);
        this.e = i;
        this.b = eyaVar;
        this.c = str;
        this.d = z;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        if (this.e != 0) {
            return ((exq) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((exq) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        if (this.e != 0) {
            oeq oeqVar = oeq.a;
            int i = this.a;
            obr.k(obj);
            if (i == 0) {
                eya eyaVar = this.b;
                String str = this.c;
                boolean z = this.d;
                this.a = 1;
                if (eyaVar.c(str, z, this) == oeqVar) {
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
            eya eyaVar2 = this.b;
            String str2 = this.c;
            boolean z2 = this.d;
            this.a = 1;
            if (eyaVar2.c(str2, z2, this) == oeqVar2) {
                return oeqVar2;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        if (this.e != 0) {
            return new exq(this.b, this.c, this.d, oeiVar, 1, null);
        }
        return new exq(this.b, this.c, this.d, oeiVar, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public exq(eya eyaVar, String str, boolean z, oei oeiVar, int i, byte[] bArr) {
        super(2, oeiVar);
        this.e = i;
        this.b = eyaVar;
        this.c = str;
        this.d = z;
    }
}
