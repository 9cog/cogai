package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: opn  reason: default package */
/* loaded from: classes.dex */
public final class opn extends ofb implements ofx {
    int a;
    final /* synthetic */ oob b;
    final /* synthetic */ opp c;
    private /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public opn(oob oobVar, opp oppVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = oobVar;
        this.c = oppVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((opn) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        Object obj2 = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            oob oobVar = this.b;
            opp oppVar = this.c;
            oki okiVar = oki.c;
            opo opoVar = new opo(oppVar, null);
            int i2 = oppVar.b;
            int i3 = oppVar.c;
            oeo oeoVar = oppVar.a;
            onn onnVar = new onn(okb.b((okh) this.d, oeoVar), ogo.B(i2, i3, 4));
            okiVar.a(opoVar, onnVar, onnVar);
            this.a = 1;
            Object x = ogo.x(oobVar, onnVar, true, this);
            if (x != oeq.a) {
                x = ocn.a;
            }
            if (x == obj2) {
                return obj2;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        opn opnVar = new opn(this.b, this.c, oeiVar);
        opnVar.d = obj;
        return opnVar;
    }
}
