package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
/* compiled from: PG */
/* renamed from: klp  reason: default package */
/* loaded from: classes.dex */
final class klp extends AnimatorListenerAdapter {
    final /* synthetic */ kls a;

    public klp(kls klsVar) {
        this.a = klsVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.a();
        kls klsVar = this.a;
        akr akrVar = klsVar.i;
        if (akrVar != null) {
            akrVar.b(klsVar.j);
        }
    }
}
