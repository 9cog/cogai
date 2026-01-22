package defpackage;
/* compiled from: PG */
/* renamed from: cqb  reason: default package */
/* loaded from: classes.dex */
final class cqb extends ofb implements ofx {
    Object a;
    int b;
    final /* synthetic */ oft c;
    final /* synthetic */ cqi d;
    final /* synthetic */ elm e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cqb(oft oftVar, cqi cqiVar, elm elmVar, oei oeiVar) {
        super(2, oeiVar);
        this.c = oftVar;
        this.d = cqiVar;
        this.e = elmVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cqb) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0069, code lost:
        if (r5 == r0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006f, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
        if (r6 != r0) goto L9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        oft oftVar;
        oeq oeqVar = oeq.a;
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                obr.k(obj);
                return ocn.a;
            }
            Object obj2 = this.a;
            obr.k(obj);
            oftVar = obj2;
        } else {
            obr.k(obj);
            oft oftVar2 = this.c;
            okn f = this.d.f();
            this.a = oftVar2;
            this.b = 1;
            obj = ((olt) f).y(this);
            oftVar = oftVar2;
        }
        oftVar.a(obj);
        elm elmVar = this.e;
        this.a = null;
        this.b = 2;
        Object u = ogl.u(obr.U(obr.P(elmVar.a.values(), elmVar.b.values(), elmVar.c.values(), elmVar.d.values(), elmVar.e.values())), this);
        if (u != oeq.a) {
            u = ocn.a;
        }
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new cqb(this.c, this.d, this.e, oeiVar);
    }
}
