package defpackage;
/* compiled from: PG */
/* renamed from: aiq  reason: default package */
/* loaded from: classes.dex */
public final class aiq extends ofb implements ofx {
    int a;
    final /* synthetic */ agp b;
    final /* synthetic */ boolean c;
    final /* synthetic */ boolean d;
    final /* synthetic */ oft e;
    private final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aiq(agp agpVar, boolean z, boolean z2, oft oftVar, oei oeiVar, int i) {
        super(2, oeiVar);
        this.f = i;
        this.b = agpVar;
        this.c = z;
        this.d = z2;
        this.e = oftVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        if (this.f != 0) {
            return ((aiq) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((aiq) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        if (this.f != 0) {
            oeq oeqVar = oeq.a;
            int i = this.a;
            obr.k(obj);
            if (i == 0) {
                agp agpVar = this.b;
                ait aitVar = new ait(this.d, this.c, agpVar, null, this.e, 1, null);
                this.a = 1;
                obj = agpVar.x(aitVar, this);
                if (obj == oeqVar) {
                    return oeqVar;
                }
            }
            return obj;
        }
        oeq oeqVar2 = oeq.a;
        if (this.a != 0) {
            obr.k(obj);
        } else {
            obr.k(obj);
            agp agpVar2 = this.b;
            ait aitVar2 = new ait(this.d, this.c, agpVar2, null, this.e, 0);
            this.a = 1;
            obj = agpVar2.x(aitVar2, this);
            if (obj == oeqVar2) {
                return oeqVar2;
            }
        }
        return obj;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        if (this.f != 0) {
            return new aiq(this.b, this.c, this.d, this.e, oeiVar, 1);
        }
        return new aiq(oeiVar, this.b, this.c, this.d, this.e, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aiq(oei oeiVar, agp agpVar, boolean z, boolean z2, oft oftVar, int i) {
        super(2, oeiVar);
        this.f = i;
        this.b = agpVar;
        this.c = z;
        this.d = z2;
        this.e = oftVar;
    }
}
