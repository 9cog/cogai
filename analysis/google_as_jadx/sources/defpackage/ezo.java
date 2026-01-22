package defpackage;
/* compiled from: PG */
/* renamed from: ezo  reason: default package */
/* loaded from: classes.dex */
final class ezo extends ofb implements ofx {
    int a;
    final /* synthetic */ Object b;
    final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ezo(ezt eztVar, ewl ewlVar, oei oeiVar, int i) {
        super(2, oeiVar);
        this.d = i;
        this.b = eztVar;
        this.c = ewlVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        if (this.d != 0) {
            return ((ezo) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((ezo) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        if (this.d != 0) {
            oeq oeqVar = oeq.a;
            int i = this.a;
            obr.k(obj);
            if (i == 0) {
                Object obj2 = this.b;
                Object obj3 = this.c;
                this.a = 1;
                if (((ezt) obj3).b.g((fcs) obj2, this) == oeqVar) {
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
            Object obj4 = this.b;
            ezn eznVar = new ezn(obj4, this.c, 0);
            this.a = 1;
            if (((ezt) obj4).b.b(eznVar, this) == oeqVar2) {
                return oeqVar2;
            }
        }
        return ocn.a;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, ewl] */
    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        if (this.d != 0) {
            return new ezo((fcs) this.b, (ezt) this.c, oeiVar, 1);
        }
        return new ezo((ezt) this.b, (ewl) this.c, oeiVar, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ezo(fcs fcsVar, ezt eztVar, oei oeiVar, int i) {
        super(2, oeiVar);
        this.d = i;
        this.b = fcsVar;
        this.c = eztVar;
    }
}
