package defpackage;

import android.animation.ValueAnimator;
/* compiled from: PG */
/* renamed from: jf  reason: default package */
/* loaded from: classes.dex */
final class jf implements Runnable {
    final /* synthetic */ jj a;

    public jf(jj jjVar) {
        this.a = jjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jj jjVar = this.a;
        int i = jjVar.q;
        if (i != 1) {
            if (i != 2) {
                return;
            }
        } else {
            jjVar.p.cancel();
        }
        jjVar.q = 3;
        ValueAnimator valueAnimator = jjVar.p;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        jjVar.p.setDuration(500L);
        jjVar.p.start();
    }
}
