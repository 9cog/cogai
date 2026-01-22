package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lzh  reason: default package */
/* loaded from: classes.dex */
public abstract class lzh extends mal {
    private final Executor a;
    final /* synthetic */ lzi b;

    public lzh(lzi lziVar, Executor executor) {
        this.b = lziVar;
        hgz.at(executor);
        this.a = executor;
    }

    public abstract void c(Object obj);

    @Override // defpackage.mal
    public final void d(Throwable th) {
        this.b.b = null;
        if (th instanceof ExecutionException) {
            this.b.n(((ExecutionException) th).getCause());
        } else if (th instanceof CancellationException) {
            this.b.cancel(false);
        } else {
            this.b.n(th);
        }
    }

    @Override // defpackage.mal
    public final void e(Object obj) {
        this.b.b = null;
        c(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void f() {
        try {
            this.a.execute(this);
        } catch (RejectedExecutionException e) {
            this.b.n(e);
        }
    }

    @Override // defpackage.mal
    public final boolean g() {
        return this.b.isDone();
    }
}
