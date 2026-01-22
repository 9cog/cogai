package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;
import com.google.android.material.snackbar.SnackbarContentLayout;
/* compiled from: PG */
/* renamed from: koe  reason: default package */
/* loaded from: classes.dex */
final class koe extends AnimatorListenerAdapter {
    final /* synthetic */ kon a;

    public koe(kon konVar) {
        this.a = konVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.e();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        kon konVar = this.a;
        SnackbarContentLayout snackbarContentLayout = konVar.r;
        snackbarContentLayout.a.setAlpha(0.0f);
        ViewPropertyAnimator alpha = snackbarContentLayout.a.animate().alpha(1.0f);
        int i = konVar.c;
        long j = i;
        ViewPropertyAnimator interpolator = alpha.setDuration(j).setInterpolator(snackbarContentLayout.c);
        long j2 = konVar.e - i;
        interpolator.setStartDelay(j2).start();
        if (snackbarContentLayout.b.getVisibility() == 0) {
            snackbarContentLayout.b.setAlpha(0.0f);
            snackbarContentLayout.b.animate().alpha(1.0f).setDuration(j).setInterpolator(snackbarContentLayout.c).setStartDelay(j2).start();
        }
    }
}
