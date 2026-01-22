package defpackage;
/* compiled from: PG */
/* renamed from: oqd  reason: default package */
/* loaded from: classes.dex */
public final class oqd extends oex implements oob, oey {
    public final oob a;
    public final oeo b;
    public final int c;
    private oeo d;
    private oei e;

    public oqd(oob oobVar, oeo oeoVar) {
        super(opz.a, oep.a);
        this.a = oobVar;
        this.b = oeoVar;
        this.c = ((Number) oeoVar.fold(0, oqc.a)).intValue();
    }

    @Override // defpackage.oob
    public final Object a(Object obj, oei oeiVar) {
        try {
            oeo e = oeiVar.e();
            okl.l(e);
            oeo oeoVar = this.d;
            if (oeoVar != e) {
                if (!(oeoVar instanceof opw)) {
                    if (((Number) e.fold(0, new oqg(this))).intValue() == this.c) {
                        this.d = e;
                    } else {
                        oeo oeoVar2 = this.b;
                        throw new IllegalStateException("Flow invariant is violated:\n\t\tFlow was collected in " + oeoVar2 + ",\n\t\tbut emission happened in " + e + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead");
                    }
                } else {
                    Throwable th = ((opw) oeoVar).a;
                    throw new IllegalStateException(ogy.k("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + th + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            "));
                }
            }
            this.e = oeiVar;
            ofy ofyVar = oqf.a;
            oob oobVar = this.a;
            ogo.c(oobVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
            Object a = oobVar.a(obj, this);
            if (!ogo.i(a, oeq.a)) {
                this.e = null;
            }
            if (a == oeq.a) {
                ogl.F(oeiVar);
            }
            if (a == oeq.a) {
                return a;
            }
            return ocn.a;
        } catch (Throwable th2) {
            this.d = new opw(th2, oeiVar.e());
            throw th2;
        }
    }

    @Override // defpackage.oev
    protected final Object b(Object obj) {
        Throwable a = ocd.a(obj);
        if (a != null) {
            this.d = new opw(a, e());
        }
        oei oeiVar = this.e;
        if (oeiVar != null) {
            oeiVar.bN(obj);
        }
        return oeq.a;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [oei, oey] */
    @Override // defpackage.oev, defpackage.oey
    public final oey d() {
        ?? r1 = this.e;
        if (r1 instanceof oey) {
            return r1;
        }
        return null;
    }

    @Override // defpackage.oex, defpackage.oei
    public final oeo e() {
        oeo oeoVar = this.d;
        if (oeoVar == null) {
            return oep.a;
        }
        return oeoVar;
    }

    @Override // defpackage.oex, defpackage.oev
    public final void g() {
        super.g();
    }

    @Override // defpackage.oev, defpackage.oey
    public final void bI() {
    }
}
