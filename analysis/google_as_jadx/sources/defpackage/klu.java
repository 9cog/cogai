package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
/* compiled from: PG */
/* renamed from: klu  reason: default package */
/* loaded from: classes.dex */
final class klu extends AnimatorListenerAdapter {
    final /* synthetic */ klx a;

    public klu(klx klxVar) {
        this.a = klxVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.a();
        klx klxVar = this.a;
        akr akrVar = klxVar.h;
        if (akrVar != null) {
            akrVar.b(klxVar.j);
        }
    }
}
