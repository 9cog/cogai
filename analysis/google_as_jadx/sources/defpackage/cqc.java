package defpackage;
/* compiled from: PG */
/* renamed from: cqc  reason: default package */
/* loaded from: classes.dex */
final class cqc extends ofb implements ofx {
    Object a;
    int b;
    final /* synthetic */ oft c;
    final /* synthetic */ cqi d;
    final /* synthetic */ String e;
    final /* synthetic */ elm f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cqc(oft oftVar, cqi cqiVar, elm elmVar, String str, oei oeiVar) {
        super(2, oeiVar);
        this.c = oftVar;
        this.d = cqiVar;
        this.f = elmVar;
        this.e = str;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cqc) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oev
    public final Object b(Object obj) {
        oft oftVar;
        oeq oeqVar = oeq.a;
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                obr.k(obj);
                return obj;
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
            if (obj == oeqVar) {
                return oeqVar;
            }
        }
        oftVar.a(obj);
        elm elmVar = this.f;
        String str = this.e;
        this.a = null;
        this.b = 2;
        obj = elmVar.c(str, this);
        if (obj == oeqVar) {
            return oeqVar;
        }
        return obj;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new cqc(this.c, this.d, this.f, this.e, oeiVar);
    }
}
