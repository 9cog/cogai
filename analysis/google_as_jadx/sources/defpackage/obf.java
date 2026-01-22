package defpackage;

import java.util.concurrent.ScheduledExecutorService;
/* compiled from: PG */
/* renamed from: obf  reason: default package */
/* loaded from: classes.dex */
public abstract class obf extends nia {
    @Override // defpackage.nia
    public final nif b(nhx nhxVar) {
        return g().b(nhxVar);
    }

    @Override // defpackage.nia
    public final nkl c() {
        return g().c();
    }

    @Override // defpackage.nia
    public final ScheduledExecutorService d() {
        return g().d();
    }

    @Override // defpackage.nia
    public final void e() {
        g().e();
    }

    @Override // defpackage.nia
    public void f(ngi ngiVar, nig nigVar) {
        throw null;
    }

    protected abstract nia g();

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("delegate", g());
        return aA.toString();
    }
}
