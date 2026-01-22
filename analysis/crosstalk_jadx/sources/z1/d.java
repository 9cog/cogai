package z1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.v0;
/* loaded from: classes.dex */
public class d extends n0 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f16666a;

        a(View view) {
            this.f16666a = view;
        }

        @Override // z1.l.f
        public void c(l lVar) {
            a0.g(this.f16666a, 1.0f);
            a0.a(this.f16666a);
            lVar.V(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final View f16668a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f16669b = false;

        b(View view) {
            this.f16668a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a0.g(this.f16668a, 1.0f);
            if (this.f16669b) {
                this.f16668a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (v0.R(this.f16668a) && this.f16668a.getLayerType() == 0) {
                this.f16669b = true;
                this.f16668a.setLayerType(2, null);
            }
        }
    }

    public d() {
    }

    public d(int i10) {
        o0(i10);
    }

    private Animator p0(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        a0.g(view, f10);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, a0.f16638b, f11);
        ofFloat.addListener(new b(view));
        c(new a(view));
        return ofFloat;
    }

    private static float q0(s sVar, float f10) {
        Float f11;
        return (sVar == null || (f11 = (Float) sVar.f16756a.get("android:fade:transitionAlpha")) == null) ? f10 : f11.floatValue();
    }

    @Override // z1.n0
    public Animator k0(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        float q02 = q0(sVar, 0.0f);
        return p0(view, q02 != 1.0f ? q02 : 0.0f, 1.0f);
    }

    @Override // z1.n0
    public Animator m0(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        a0.e(view);
        return p0(view, q0(sVar, 1.0f), 0.0f);
    }

    @Override // z1.n0, z1.l
    public void n(s sVar) {
        super.n(sVar);
        sVar.f16756a.put("android:fade:transitionAlpha", Float.valueOf(a0.c(sVar.f16757b)));
    }
}
