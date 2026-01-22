package defpackage;
/* compiled from: PG */
/* renamed from: ais  reason: default package */
/* loaded from: classes.dex */
public final class ais extends ofb implements ofx {
    final /* synthetic */ oft a;
    private /* synthetic */ Object b;
    private final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ais(oei oeiVar, oft oftVar, int i) {
        super(2, oeiVar);
        this.c = i;
        this.a = oftVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        if (this.c != 0) {
            return ((ais) c((aib) obj, (oei) obj2)).b(ocn.a);
        }
        return ((ais) c((aib) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        if (this.c != 0) {
            obr.k(obj);
            aib aibVar = (aib) this.b;
            ogo.c(aibVar, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
            return this.a.a(aibVar.b());
        }
        obr.k(obj);
        aib aibVar2 = (aib) this.b;
        ogo.c(aibVar2, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
        return this.a.a(aibVar2.b());
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        int i = this.c;
        oft oftVar = this.a;
        if (i != 0) {
            ais aisVar = new ais(oeiVar, oftVar, 1, null);
            aisVar.b = obj;
            return aisVar;
        }
        ais aisVar2 = new ais(oeiVar, oftVar, 0);
        aisVar2.b = obj;
        return aisVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ais(oei oeiVar, oft oftVar, int i, byte[] bArr) {
        super(2, oeiVar);
        this.c = i;
        this.a = oftVar;
    }
}
