package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
/* compiled from: PG */
/* renamed from: klo  reason: default package */
/* loaded from: classes.dex */
final class klo extends AnimatorListenerAdapter {
    final /* synthetic */ kls a;

    public klo(kls klsVar) {
        this.a = klsVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        kls klsVar = this.a;
        klsVar.f = (klsVar.f + 4) % klsVar.e.c.length;
    }
}
