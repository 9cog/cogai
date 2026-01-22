package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
/* compiled from: PG */
/* renamed from: kmp  reason: default package */
/* loaded from: classes.dex */
final class kmp extends AnimatorListenerAdapter {
    final /* synthetic */ kms a;

    public kmp(kms kmsVar) {
        this.a = kmsVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        kms kmsVar = this.a;
        kmsVar.e = (kmsVar.e + 1) % kmsVar.d.c.length;
        kmsVar.f = true;
    }
}
