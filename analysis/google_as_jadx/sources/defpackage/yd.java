package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: yd  reason: default package */
/* loaded from: classes.dex */
public final class yd implements Runnable {
    final /* synthetic */ ye a;

    public yd(ye yeVar) {
        this.a = yeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ye yeVar = this.a;
        if (!yeVar.e) {
            return;
        }
        if (yeVar.c) {
            yeVar.c = false;
            yc ycVar = yeVar.a;
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            ycVar.e = currentAnimationTimeMillis;
            ycVar.g = -1L;
            ycVar.f = currentAnimationTimeMillis;
            ycVar.h = 0.5f;
        }
        yc ycVar2 = this.a.a;
        if ((ycVar2.g > 0 && AnimationUtils.currentAnimationTimeMillis() > ycVar2.g + ycVar2.i) || !this.a.b()) {
            this.a.e = false;
            return;
        }
        ye yeVar2 = this.a;
        if (yeVar2.d) {
            yeVar2.d = false;
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            yeVar2.b.onTouchEvent(obtain);
            obtain.recycle();
        }
        if (ycVar2.f != 0) {
            long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
            float a = ycVar2.a(currentAnimationTimeMillis2);
            ycVar2.f = currentAnimationTimeMillis2;
            this.a.f.scrollListBy((int) (((float) (currentAnimationTimeMillis2 - ycVar2.f)) * (((-4.0f) * a * a) + (a * 4.0f)) * ycVar2.d));
            ye yeVar3 = this.a;
            int i = wt.a;
            yeVar3.b.postOnAnimation(this);
            return;
        }
        throw new RuntimeException("Cannot compute scroll delta before calling start()");
    }
}
