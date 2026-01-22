package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;
import com.google.android.material.snackbar.SnackbarContentLayout;
/* compiled from: PG */
/* renamed from: kof  reason: default package */
/* loaded from: classes.dex */
final class kof extends AnimatorListenerAdapter {
    final /* synthetic */ kon a;

    public kof(kon konVar) {
        this.a = konVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.j();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        kon konVar = this.a;
        SnackbarContentLayout snackbarContentLayout = konVar.r;
        snackbarContentLayout.a.setAlpha(1.0f);
        ViewPropertyAnimator alpha = snackbarContentLayout.a.animate().alpha(0.0f);
        long j = konVar.d;
        alpha.setDuration(j).setInterpolator(snackbarContentLayout.c).setStartDelay(0L).start();
        if (snackbarContentLayout.b.getVisibility() == 0) {
            snackbarContentLayout.b.setAlpha(1.0f);
            snackbarContentLayout.b.animate().alpha(0.0f).setDuration(j).setInterpolator(snackbarContentLayout.c).setStartDelay(0L).start();
        }
    }
}
