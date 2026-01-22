package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public final class y2 {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<View> f3704a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z2 f3705a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f3706b;

        a(z2 z2Var, View view) {
            this.f3705a = z2Var;
            this.f3706b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3705a.a(this.f3706b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3705a.b(this.f3706b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f3705a.c(this.f3706b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public y2(View view) {
        this.f3704a = new WeakReference<>(view);
    }

    private void i(View view, z2 z2Var) {
        if (z2Var != null) {
            view.animate().setListener(new a(z2Var, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public y2 b(float f10) {
        View view = this.f3704a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
        return this;
    }

    public void c() {
        View view = this.f3704a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long d() {
        View view = this.f3704a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public y2 f(long j10) {
        View view = this.f3704a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
        return this;
    }

    public y2 g(Interpolator interpolator) {
        View view = this.f3704a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public y2 h(z2 z2Var) {
        View view = this.f3704a.get();
        if (view != null) {
            i(view, z2Var);
        }
        return this;
    }

    public y2 j(long j10) {
        View view = this.f3704a.get();
        if (view != null) {
            view.animate().setStartDelay(j10);
        }
        return this;
    }

    public y2 k(final b3 b3Var) {
        final View view = this.f3704a.get();
        if (view != null) {
            view.animate().setUpdateListener(b3Var != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.x2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    b3.this.a(view);
                }
            } : null);
        }
        return this;
    }

    public void l() {
        View view = this.f3704a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public y2 m(float f10) {
        View view = this.f3704a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
        return this;
    }
}
