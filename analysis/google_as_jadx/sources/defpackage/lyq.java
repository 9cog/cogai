package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lyq  reason: default package */
/* loaded from: classes.dex */
public final class lyq extends lys {
    public lyq(man manVar, lzc lzcVar) {
        super(manVar, lzcVar);
    }

    @Override // defpackage.lys
    public final /* bridge */ /* synthetic */ Object e(Object obj, Object obj2) {
        lzc lzcVar = (lzc) obj;
        man a = lzcVar.a(obj2);
        hgz.au(a, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", lzcVar);
        return a;
    }

    @Override // defpackage.lys
    public final /* synthetic */ void f(Object obj) {
        p((man) obj);
    }
}
