package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: lzw  reason: default package */
/* loaded from: classes.dex */
final class lzw extends maf {
    private final man a;

    public lzw(man manVar) {
        hgz.at(manVar);
        this.a = manVar;
    }

    @Override // defpackage.lyo, defpackage.man
    public final void c(Runnable runnable, Executor executor) {
        this.a.c(runnable, executor);
    }

    @Override // defpackage.lyo, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.a.cancel(z);
    }

    @Override // defpackage.lyo, java.util.concurrent.Future
    public final Object get() {
        return this.a.get();
    }

    @Override // defpackage.lyo, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a.isCancelled();
    }

    @Override // defpackage.lyo, java.util.concurrent.Future
    public final boolean isDone() {
        return this.a.isDone();
    }

    @Override // defpackage.lyo
    public final String toString() {
        return this.a.toString();
    }

    @Override // defpackage.lyo, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.a.get(j, timeUnit);
    }
}
