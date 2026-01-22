package defpackage;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: acy  reason: default package */
/* loaded from: classes.dex */
public final class acy extends acz {
    public volatile acx a;
    public volatile acx b;
    public List c;
    private Executor k;

    public acy(Context context) {
        super(context.getApplicationContext());
    }

    public final void a() {
        if (this.b == null && this.a != null) {
            boolean z = this.a.a;
            if (this.k == null) {
                this.k = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            acx acxVar = this.a;
            Executor executor = this.k;
            if (acxVar.f != 1) {
                int i = acxVar.f;
                int i2 = i - 1;
                if (i != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("We should never reach this state");
                        }
                        throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
                    }
                    throw new IllegalStateException("Cannot execute task: the task is already running.");
                }
                throw null;
            }
            acxVar.f = 2;
            executor.execute(acxVar.c);
        }
    }

    public final void b(List list) {
        this.c = list;
        act actVar = this.j;
        if (actVar != null) {
            if (acs.b(2)) {
                Objects.toString(actVar);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                actVar.h(list);
                return;
            }
            if (acs.b(4)) {
                Log.i("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            actVar.i(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c(acx acxVar) {
        if (this.b == acxVar) {
            SystemClock.uptimeMillis();
            this.b = null;
            a();
        }
    }

    @Override // defpackage.acz
    public final void d() {
        if (this.a != null) {
            if (!this.f) {
                this.i = true;
            }
            if (this.b != null) {
                boolean z = this.a.a;
            } else {
                boolean z2 = this.a.a;
                acx acxVar = this.a;
                acxVar.d.set(true);
                if (acxVar.c.cancel(false)) {
                    this.b = this.a;
                }
            }
            this.a = null;
        }
    }
}
