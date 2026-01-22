package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: njn  reason: default package */
/* loaded from: classes.dex */
public abstract class njn extends nfz {
    @Override // defpackage.nfz
    public void a(String str, Throwable th) {
        f().a(str, th);
    }

    @Override // defpackage.nfz
    public final void b() {
        f().b();
    }

    @Override // defpackage.nfz
    public final void c(int i) {
        f().c(i);
    }

    protected abstract nfz f();

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("delegate", f());
        return aA.toString();
    }
}
