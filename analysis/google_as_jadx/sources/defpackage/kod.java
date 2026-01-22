package defpackage;

import android.animation.ValueAnimator;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kod  reason: default package */
/* loaded from: classes.dex */
public final class kod implements ValueAnimator.AnimatorUpdateListener {
    final /* synthetic */ kon a;
    private final /* synthetic */ int b;

    public kod(kon konVar, int i) {
        this.b = i;
        this.a = konVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    this.a.j.setTranslationY(((Integer) valueAnimator.getAnimatedValue()).intValue());
                    return;
                }
                this.a.j.setTranslationY(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            }
            this.a.j.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            return;
        }
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.a.j.setScaleX(floatValue);
        this.a.j.setScaleY(floatValue);
    }
}
