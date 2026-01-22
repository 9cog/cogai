package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
/* compiled from: PG */
/* renamed from: mas  reason: default package */
/* loaded from: classes.dex */
public final class mas implements Executor {
    final /* synthetic */ Executor a;
    final /* synthetic */ lyo b;

    public mas(Executor executor, lyo lyoVar) {
        this.a = executor;
        this.b = lyoVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        try {
            this.a.execute(runnable);
        } catch (RejectedExecutionException e) {
            this.b.n(e);
        }
    }
}
