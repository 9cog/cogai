package defpackage;
/* compiled from: PG */
/* renamed from: aup  reason: default package */
/* loaded from: classes.dex */
public abstract class aup implements aus {
    public final avg a;

    public aup(avg avgVar) {
        this.a = avgVar;
    }

    @Override // defpackage.aus
    public final ooa a(aow aowVar) {
        ogo.e(aowVar, "constraints");
        return new onv(new auo(this, null));
    }

    @Override // defpackage.aus
    public final boolean c(awp awpVar) {
        ogo.e(awpVar, "workSpec");
        if (b(awpVar) && e(this.a.b())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract int d();

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean e(Object obj) {
        throw null;
    }
}
