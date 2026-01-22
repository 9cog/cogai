package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
/* compiled from: PG */
/* renamed from: kii  reason: default package */
/* loaded from: classes.dex */
public final class kii extends AnimatorListenerAdapter {
    final /* synthetic */ HideViewOnScrollBehavior a;

    public kii(HideViewOnScrollBehavior hideViewOnScrollBehavior) {
        this.a = hideViewOnScrollBehavior;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.a = null;
    }
}
