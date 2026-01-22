package androidx.work;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class Worker extends aps {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        ogo.e(context, "context");
        ogo.e(workerParameters, "workerParams");
    }

    @Override // defpackage.aps
    public final man a() {
        final Executor d = d();
        ogo.d(d, "backgroundExecutor");
        final aqk aqkVar = new aqk(this);
        return kr.y(new qq() { // from class: aqp
            @Override // defpackage.qq
            public final Object a(final qo qoVar) {
                final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                qoVar.a(new Runnable() { // from class: aqn
                    @Override // java.lang.Runnable
                    public final void run() {
                        atomicBoolean.set(true);
                    }
                }, apf.a);
                final ofi ofiVar = aqkVar;
                d.execute(new Runnable() { // from class: aqo
                    @Override // java.lang.Runnable
                    public final void run() {
                        jju.c(atomicBoolean, qoVar, ofiVar);
                    }
                });
                return ocn.a;
            }
        });
    }

    public abstract yf b();
}
