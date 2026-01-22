package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
/* compiled from: PG */
/* renamed from: jk  reason: default package */
/* loaded from: classes.dex */
final class jk implements Runnable {
    final /* synthetic */ jl a;
    private final /* synthetic */ int b;

    public jk(jl jlVar, int i) {
        this.b = i;
        this.a = jlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            ViewParent parent = this.a.c.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
                return;
            }
            return;
        }
        jl jlVar = this.a;
        jlVar.d();
        View view = jlVar.c;
        if (view.isEnabled() && !view.isLongClickable() && jlVar.b()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(obtain);
            obtain.recycle();
            jlVar.d = true;
        }
    }
}
