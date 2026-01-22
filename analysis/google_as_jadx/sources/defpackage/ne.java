package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ne  reason: default package */
/* loaded from: classes.dex */
public final class ne implements ViewTreeObserver.OnDrawListener, Runnable, Executor {
    public Runnable a;
    final /* synthetic */ ni b;
    private final long c = SystemClock.uptimeMillis() + 10000;
    private boolean d;

    public ne(ni niVar) {
        this.b = niVar;
    }

    public final void a(View view) {
        ogo.e(view, "view");
        if (!this.d) {
            this.d = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ogo.e(runnable, "runnable");
        this.a = runnable;
        View decorView = this.b.getWindow().getDecorView();
        ogo.d(decorView, "window.decorView");
        if (this.d) {
            if (ogo.i(Looper.myLooper(), Looper.getMainLooper())) {
                decorView.invalidate();
                return;
            } else {
                decorView.postInvalidate();
                return;
            }
        }
        decorView.postOnAnimation(new nd(this, 0));
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z;
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
            this.a = null;
            knb q = this.b.q();
            synchronized (q.b) {
                z = q.a;
            }
            if (z) {
                this.d = false;
                this.b.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        if (SystemClock.uptimeMillis() > this.c) {
            this.d = false;
            this.b.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
