package defpackage;

import android.animation.Animator;
/* compiled from: PG */
/* renamed from: akm  reason: default package */
/* loaded from: classes.dex */
final class akm implements Animator.AnimatorListener {
    final /* synthetic */ akn a;
    final /* synthetic */ ako b;

    public akm(ako akoVar, akn aknVar) {
        this.b = akoVar;
        this.a = aknVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        this.b.a(1.0f, this.a, true);
        this.a.e();
        akn aknVar = this.a;
        aknVar.f();
        aknVar.g();
        ako akoVar = this.b;
        if (akoVar.d) {
            akoVar.d = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            return;
        }
        akoVar.c += 1.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.b.c = 0.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }
}
