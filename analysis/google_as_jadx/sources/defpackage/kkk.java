package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kkk  reason: default package */
/* loaded from: classes.dex */
public abstract class kkk extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
    private boolean a;
    final /* synthetic */ kkl b;
    private float c;
    private float d;

    public kkk(kkl kklVar) {
        this.b = kklVar;
    }

    protected abstract float a();

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.b.l((int) this.d);
        this.a = false;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float a;
        if (!this.a) {
            knm knmVar = this.b.m;
            if (knmVar == null) {
                a = 0.0f;
            } else {
                a = knmVar.a();
            }
            this.c = a;
            this.d = a();
            this.a = true;
        }
        kkl kklVar = this.b;
        float f = this.c;
        kklVar.l((int) (f + ((this.d - f) * valueAnimator.getAnimatedFraction())));
    }
}
