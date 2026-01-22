package defpackage;
/* compiled from: PG */
/* renamed from: abu  reason: default package */
/* loaded from: classes.dex */
public final class abu implements AutoCloseable, aba {
    public final abs a;
    public boolean b;
    private final String c;

    public abu(String str, abs absVar) {
        this.c = str;
        this.a = absVar;
    }

    @Override // defpackage.aba
    public final void a(abc abcVar, aax aaxVar) {
        if (aaxVar == aax.ON_DESTROY) {
            this.b = false;
            abcVar.J().d(this);
        }
    }

    public final void b(chy chyVar, aaz aazVar) {
        ogo.e(chyVar, "registry");
        ogo.e(aazVar, "lifecycle");
        if (!this.b) {
            this.b = true;
            aazVar.a(this);
            chyVar.c(this.c, this.a.b());
            return;
        }
        throw new IllegalStateException("Already attached to lifecycleOwner");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
