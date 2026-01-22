package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
/* compiled from: PG */
/* renamed from: kok  reason: default package */
/* loaded from: classes.dex */
final class kok extends AnimatorListenerAdapter {
    final /* synthetic */ kon a;

    public kok(kon konVar) {
        this.a = konVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.e();
    }
}
