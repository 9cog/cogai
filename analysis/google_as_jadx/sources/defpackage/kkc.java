package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
/* compiled from: PG */
/* renamed from: kkc  reason: default package */
/* loaded from: classes.dex */
public final class kkc extends AnimatorListenerAdapter {
    final /* synthetic */ kkl a;
    private boolean b;

    public kkc(kkl kklVar) {
        this.a = kklVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.b = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        kkl kklVar = this.a;
        kklVar.A = 0;
        kklVar.v = null;
        if (!this.b) {
            kklVar.B.g(4, false);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.a.B.g(0, false);
        kkl kklVar = this.a;
        kklVar.A = 1;
        kklVar.v = animator;
        this.b = false;
    }
}
