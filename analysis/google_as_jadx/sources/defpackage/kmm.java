package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
/* compiled from: PG */
/* renamed from: kmm  reason: default package */
/* loaded from: classes.dex */
final class kmm extends AnimatorListenerAdapter {
    final /* synthetic */ kmo a;

    public kmm(kmo kmoVar) {
        this.a = kmoVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        kmo kmoVar = this.a;
        kmoVar.c = (kmoVar.c + 1) % kmoVar.b.c.length;
        kmoVar.d = true;
    }
}
