package defpackage;
/* compiled from: PG */
/* renamed from: abi  reason: default package */
/* loaded from: classes.dex */
public final class abi extends abj implements aba {
    final abc a;
    final /* synthetic */ abk b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public abi(abk abkVar, abc abcVar, abm abmVar) {
        super(abkVar, abmVar);
        this.b = abkVar;
        this.a = abcVar;
    }

    @Override // defpackage.aba
    public final void a(abc abcVar, aax aaxVar) {
        aay aayVar = this.a.J().a;
        if (aayVar != aay.DESTROYED) {
            aay aayVar2 = null;
            while (aayVar2 != aayVar) {
                d(aN());
                aayVar2 = aayVar;
                aayVar = this.a.J().a;
            }
            return;
        }
        this.b.g(this.c);
    }

    @Override // defpackage.abj
    public final boolean aN() {
        return this.a.J().a.a(aay.STARTED);
    }

    @Override // defpackage.abj
    public final void b() {
        this.a.J().d(this);
    }

    @Override // defpackage.abj
    public final boolean c(abc abcVar) {
        if (this.a == abcVar) {
            return true;
        }
        return false;
    }
}
