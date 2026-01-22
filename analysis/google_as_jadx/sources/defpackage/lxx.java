package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lxx  reason: default package */
/* loaded from: classes.dex */
public final class lxx extends lxz {
    public lxx(man manVar, Class cls, lzc lzcVar) {
        super(manVar, cls, lzcVar);
    }

    @Override // defpackage.lxz
    public final /* bridge */ /* synthetic */ Object e(Object obj, Throwable th) {
        lzc lzcVar = (lzc) obj;
        man a = lzcVar.a(th);
        hgz.au(a, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", lzcVar);
        return a;
    }

    @Override // defpackage.lxz
    public final /* synthetic */ void f(Object obj) {
        p((man) obj);
    }
}
