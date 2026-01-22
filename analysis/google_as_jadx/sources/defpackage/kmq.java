package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
/* compiled from: PG */
/* renamed from: kmq  reason: default package */
/* loaded from: classes.dex */
final class kmq extends AnimatorListenerAdapter {
    final /* synthetic */ kms a;

    public kmq(kms kmsVar) {
        this.a = kmsVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.a();
        kms kmsVar = this.a;
        akr akrVar = kmsVar.h;
        if (akrVar != null) {
            akrVar.b(kmsVar.j);
        }
    }
}
