package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
/* compiled from: PG */
/* renamed from: klt  reason: default package */
/* loaded from: classes.dex */
final class klt extends AnimatorListenerAdapter {
    final /* synthetic */ klx a;

    public klt(klx klxVar) {
        this.a = klxVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        klx klxVar = this.a;
        int i = klxVar.e;
        int length = klx.a.length;
        klxVar.e = (i + 4) % klxVar.d.c.length;
    }
}
