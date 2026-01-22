package defpackage;

import java.util.Locale;
/* compiled from: PG */
/* renamed from: mdy  reason: default package */
/* loaded from: classes.dex */
final class mdy extends mdp {
    final /* synthetic */ mei c;
    private final mel d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mdy(mei meiVar, mel melVar) {
        super(meiVar);
        this.c = meiVar;
        this.d = melVar;
    }

    @Override // defpackage.mdp, defpackage.mdl
    public final /* bridge */ /* synthetic */ mdl a() {
        try {
            super.j();
            this.c.d.a("Failed");
            this.c.a.n(this.d);
            mei meiVar = this.c;
            meiVar.g.a(meiVar.f, this.d);
            return null;
        } catch (Exception e) {
            mei meiVar2 = this.c;
            meiVar2.j.d("Additional failure occurred while entering FailedState; pirUri=%s, original exception=%s, new exception=%s", meiVar2.f, this.d, e);
            return null;
        }
    }

    @Override // defpackage.mdl
    public final String c() {
        if (this.d.getMessage() != null && !this.d.getMessage().isEmpty()) {
            return String.format(Locale.US, "Failed[%s]", this.d.getMessage());
        }
        return "Failed";
    }

    @Override // defpackage.mdp
    public final lwb e() {
        return lwb.FAILED;
    }
}
