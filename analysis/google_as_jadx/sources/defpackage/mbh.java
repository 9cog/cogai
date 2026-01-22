package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: mbh  reason: default package */
/* loaded from: classes.dex */
public final class mbh extends mal {
    final /* synthetic */ mbj a;
    private final lzb b;

    public mbh(mbj mbjVar, lzb lzbVar) {
        this.a = mbjVar;
        this.b = lzbVar;
    }

    @Override // defpackage.mal
    public final /* bridge */ /* synthetic */ Object a() {
        lzb lzbVar = this.b;
        man a = lzbVar.a();
        hgz.au(a, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", lzbVar);
        return a;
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
    public final /* bridge */ /* synthetic */ void e(Object obj) {
        this.a.p((man) obj);
    }

    @Override // defpackage.mal
    public final boolean g() {
        return this.a.isDone();
    }
}
