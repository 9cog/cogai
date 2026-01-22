package defpackage;

import android.animation.ValueAnimator;
/* compiled from: PG */
/* renamed from: akl  reason: default package */
/* loaded from: classes.dex */
final class akl implements ValueAnimator.AnimatorUpdateListener {
    final /* synthetic */ akn a;
    final /* synthetic */ ako b;

    public akl(ako akoVar, akn aknVar) {
        this.b = akoVar;
        this.a = aknVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ako.b(floatValue, this.a);
        this.b.a(floatValue, this.a, false);
        this.b.invalidateSelf();
    }
}
