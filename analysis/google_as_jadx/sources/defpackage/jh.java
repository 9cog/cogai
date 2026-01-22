package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
/* compiled from: PG */
/* renamed from: jh  reason: default package */
/* loaded from: classes.dex */
final class jh extends AnimatorListenerAdapter {
    final /* synthetic */ jj a;
    private boolean b = false;

    public jh(jj jjVar) {
        this.a = jjVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.b = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.b) {
            this.b = false;
        } else if (((Float) this.a.p.getAnimatedValue()).floatValue() == 0.0f) {
            jj jjVar = this.a;
            jjVar.q = 0;
            jjVar.f(0);
        } else {
            jj jjVar2 = this.a;
            jjVar2.q = 2;
            jjVar2.e();
        }
    }
}
