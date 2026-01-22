package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
/* compiled from: PG */
/* renamed from: kkd  reason: default package */
/* loaded from: classes.dex */
public final class kkd extends AnimatorListenerAdapter {
    final /* synthetic */ kkl a;

    public kkd(kkl kklVar) {
        this.a = kklVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        kkl kklVar = this.a;
        kklVar.A = 0;
        kklVar.v = null;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.a.B.g(0, false);
        kkl kklVar = this.a;
        kklVar.A = 2;
        kklVar.v = animator;
    }
}
