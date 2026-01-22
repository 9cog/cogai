package defpackage;

import android.view.animation.Animation;
/* compiled from: PG */
/* renamed from: dih  reason: default package */
/* loaded from: classes.dex */
final class dih implements Animation.AnimationListener {
    final /* synthetic */ Runnable a;

    public dih(Runnable runnable) {
        this.a = runnable;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.a.run();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
