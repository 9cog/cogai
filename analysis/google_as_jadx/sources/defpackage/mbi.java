package defpackage;

import java.util.concurrent.Callable;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: mbi  reason: default package */
/* loaded from: classes.dex */
public final class mbi extends mal {
    final /* synthetic */ mbj a;
    private final Callable b;

    public mbi(mbj mbjVar, Callable callable) {
        this.a = mbjVar;
        hgz.at(callable);
        this.b = callable;
    }

    @Override // defpackage.mal
    public final Object a() {
        return this.b.call();
    }

    @Override // defpackage.mal
    public final String b() {
        return this.b.toString();
    }

    @Override // defpackage.mal
    public final void d(Throwable th) {
        this.a.n(th);
    }

    @Override // defpackage.mal
    public final void e(Object obj) {
        this.a.d(obj);
    }

    @Override // defpackage.mal
    public final boolean g() {
        return this.a.isDone();
    }
}
