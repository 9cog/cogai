package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;
/* compiled from: PG */
/* renamed from: mbj  reason: default package */
/* loaded from: classes.dex */
public final class mbj extends lzu implements RunnableFuture {
    private volatile mal a;

    public mbj(lzb lzbVar) {
        this.a = new mbh(this, lzbVar);
    }

    public static mbj e(Runnable runnable, Object obj) {
        return new mbj(Executors.callable(runnable, obj));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.lyo
    public final String a() {
        mal malVar = this.a;
        if (malVar != null) {
            return bfn.c(malVar, "task=[", "]");
        }
        return super.a();
    }

    @Override // defpackage.lyo
    protected final void b() {
        mal malVar;
        if (o() && (malVar = this.a) != null) {
            malVar.h();
        }
        this.a = null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        mal malVar = this.a;
        if (malVar != null) {
            malVar.run();
        }
        this.a = null;
    }

    public mbj(Callable callable) {
        this.a = new mbi(this, callable);
    }
}
