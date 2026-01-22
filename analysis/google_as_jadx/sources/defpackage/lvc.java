package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
/* compiled from: PG */
/* renamed from: lvc  reason: default package */
/* loaded from: classes.dex */
final class lvc implements Executor {
    final /* synthetic */ Executor a;
    final /* synthetic */ lvf b;

    public lvc(lvf lvfVar, Executor executor) {
        this.a = executor;
        this.b = lvfVar;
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
