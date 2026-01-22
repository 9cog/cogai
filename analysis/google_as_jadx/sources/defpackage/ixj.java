package defpackage;

import j$.util.Optional;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: ixj  reason: default package */
/* loaded from: classes.dex */
public final class ixj {
    public static final lob a = lob.m("com/google/android/libraries/micore/telephony/common/infra/SequentialTaskSubmitter");
    private final maq b;
    private final Queue c = new ArrayDeque();
    private Optional d = Optional.empty();

    public ixj(maq maqVar) {
        this.b = maqVar;
    }

    private final void e(mao maoVar) {
        this.d = Optional.of(maoVar);
        maoVar.c(new Runnable() { // from class: ixg
            @Override // java.lang.Runnable
            public final void run() {
                ixj.this.b();
            }
        }, this.b);
        this.b.execute(maoVar);
    }

    public final synchronized Optional a() {
        Optional optional;
        optional = this.d;
        this.d = Optional.empty();
        for (ixi ixiVar : this.c) {
            ixiVar.a.cancel(false);
        }
        this.c.clear();
        ((lnz) ((lnz) a.d()).j("com/google/android/libraries/micore/telephony/common/infra/SequentialTaskSubmitter", "cancelPendingTasksAndGetActive", 120, "SequentialTaskSubmitter.java")).s("cancelPendingTasksAndGetActive - cleared all pending tasks");
        return optional;
    }

    public final synchronized void b() {
        ixi ixiVar = (ixi) this.c.poll();
        if (ixiVar == null) {
            this.d = Optional.empty();
        } else {
            e(ixiVar.a);
        }
    }

    public final void c(Runnable runnable) {
        d(new ixh(runnable));
    }

    public final synchronized man d(Callable callable) {
        mao maoVar;
        maoVar = new mao(callable);
        if (this.d.isEmpty()) {
            e(maoVar);
        } else {
            this.c.add(new ixi(Optional.ofNullable(null), maoVar));
        }
        return maoVar;
    }
}
