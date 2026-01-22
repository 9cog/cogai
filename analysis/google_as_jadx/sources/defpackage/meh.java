package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: meh  reason: default package */
/* loaded from: classes.dex */
public final class meh extends mdp {
    final /* synthetic */ mei c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public meh(mei meiVar) {
        super(meiVar);
        this.c = meiVar;
    }

    @Override // defpackage.mdp, defpackage.mdl
    public final /* synthetic */ mdl a() {
        super.j();
        this.c.c.a(new mdz());
        return this;
    }

    @Override // defpackage.mdl
    public final String c() {
        return "WaitingToRun";
    }

    @Override // defpackage.mdp
    public final lwb e() {
        return lwb.WAITING_TO_RUN;
    }

    @Override // defpackage.mdp
    public final mdp k() {
        this.c.e();
        return new mdv(this.c);
    }
}
