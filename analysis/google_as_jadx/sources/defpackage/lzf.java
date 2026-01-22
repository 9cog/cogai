package defpackage;

import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lzf  reason: default package */
/* loaded from: classes.dex */
public final class lzf extends lzh {
    final /* synthetic */ lzi a;
    private final lzb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lzf(lzi lziVar, lzb lzbVar, Executor executor) {
        super(lziVar, executor);
        this.a = lziVar;
        this.c = lzbVar;
    }

    @Override // defpackage.mal
    public final /* bridge */ /* synthetic */ Object a() {
        lzb lzbVar = this.c;
        man a = lzbVar.a();
        hgz.au(a, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", lzbVar);
        return a;
    }

    @Override // defpackage.mal
    public final String b() {
        return this.c.toString();
    }

    @Override // defpackage.lzh
    public final /* bridge */ /* synthetic */ void c(Object obj) {
        this.a.p((man) obj);
    }
}
