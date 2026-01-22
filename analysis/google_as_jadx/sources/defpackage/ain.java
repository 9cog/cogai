package defpackage;
/* compiled from: PG */
/* renamed from: ain  reason: default package */
/* loaded from: classes.dex */
public final class ain extends ofb implements ofx {
    int a;
    final /* synthetic */ oft b;
    private /* synthetic */ Object c;
    private final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ain(oei oeiVar, oft oftVar, int i) {
        super(2, oeiVar);
        this.d = i;
        this.b = oftVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        if (this.d != 0) {
            return ((ain) c((aib) obj, (oei) obj2)).b(ocn.a);
        }
        return ((ain) c((aib) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        if (this.d != 0) {
            oeq oeqVar = oeq.a;
            int i = this.a;
            obr.k(obj);
            if (i == 0) {
                aib aibVar = (aib) this.c;
                oft oftVar = this.b;
                this.a = 1;
                obj = oftVar.a(this);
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
            aib aibVar2 = (aib) this.c;
            oft oftVar2 = this.b;
            this.a = 1;
            obj = oftVar2.a(this);
            if (obj == oeqVar2) {
                return oeqVar2;
            }
        }
        return obj;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        int i = this.d;
        oft oftVar = this.b;
        if (i != 0) {
            ain ainVar = new ain(oeiVar, oftVar, 1, null);
            ainVar.c = obj;
            return ainVar;
        }
        ain ainVar2 = new ain(oeiVar, oftVar, 0);
        ainVar2.c = obj;
        return ainVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ain(oei oeiVar, oft oftVar, int i, byte[] bArr) {
        super(2, oeiVar);
        this.d = i;
        this.b = oftVar;
    }
}
