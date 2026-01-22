package defpackage;
/* compiled from: PG */
/* renamed from: meg  reason: default package */
/* loaded from: classes.dex */
final class meg extends mdp {
    final /* synthetic */ mei c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public meg(mei meiVar) {
        super(meiVar);
        this.c = meiVar;
    }

    @Override // defpackage.mdp, defpackage.mdl
    public final /* bridge */ /* synthetic */ mdl a() {
        super.j();
        this.c.d.a("Success");
        mei meiVar = this.c;
        meiVar.a.d(new meo(meiVar.f));
        mns createBuilder = lwk.a.createBuilder();
        mns createBuilder2 = lwi.a.createBuilder();
        lwh lwhVar = lwh.a;
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        lwi lwiVar = (lwi) createBuilder2.b;
        lwhVar.getClass();
        lwiVar.c = lwhVar;
        lwiVar.b = 1;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mei meiVar2 = this.c;
        lwk lwkVar = (lwk) createBuilder.b;
        lwi lwiVar2 = (lwi) createBuilder2.m();
        lwiVar2.getClass();
        lwkVar.d = lwiVar2;
        lwkVar.c = 7;
        meiVar2.h(createBuilder);
        mei meiVar3 = this.c;
        meiVar3.g.d(meiVar3.f);
        return null;
    }

    @Override // defpackage.mdl
    public final String c() {
        return "Success";
    }

    @Override // defpackage.mdp
    public final lwb e() {
        return lwb.SUCCESS;
    }
}
