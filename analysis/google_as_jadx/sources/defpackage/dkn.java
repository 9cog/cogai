package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
/* compiled from: PG */
/* renamed from: dkn  reason: default package */
/* loaded from: classes.dex */
final class dkn extends AnimatorListenerAdapter {
    final /* synthetic */ dko a;

    public dkn(dko dkoVar) {
        this.a = dkoVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.g.a();
    }
}
