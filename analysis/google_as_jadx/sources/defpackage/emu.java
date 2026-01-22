package defpackage;

import android.animation.Animator;
/* compiled from: PG */
/* renamed from: emu  reason: default package */
/* loaded from: classes.dex */
public final class emu implements Animator.AnimatorListener {
    final /* synthetic */ ofi a;

    public emu(ofi ofiVar) {
        this.a = ofiVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.a();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
