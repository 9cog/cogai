package defpackage;

import android.animation.ValueAnimator;
/* compiled from: PG */
/* renamed from: ji  reason: default package */
/* loaded from: classes.dex */
final class ji implements ValueAnimator.AnimatorUpdateListener {
    final /* synthetic */ jj a;

    public ji(jj jjVar) {
        this.a = jjVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
        this.a.b.setAlpha(floatValue);
        this.a.c.setAlpha(floatValue);
        this.a.e();
    }
}
