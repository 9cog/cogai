package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: aps  reason: default package */
/* loaded from: classes.dex */
public abstract class aps {
    public Context b;
    public WorkerParameters c;
    public final AtomicInteger d = new AtomicInteger(-256);
    public boolean e;

    public aps(Context context, WorkerParameters workerParameters) {
        if (context != null) {
            if (workerParameters != null) {
                this.b = context;
                this.c = workerParameters;
                return;
            }
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        throw new IllegalArgumentException("Application Context is null");
    }

    public abstract man a();

    public final apa c() {
        return this.c.b;
    }

    public final Executor d() {
        return this.c.c;
    }

    public final void e(int i) {
        this.d.compareAndSet(-256, i);
    }

    public final boolean f() {
        if (this.d.get() != -256) {
            return true;
        }
        return false;
    }
}
