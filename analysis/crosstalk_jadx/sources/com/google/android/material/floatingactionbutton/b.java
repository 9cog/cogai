package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.View;
import java.util.ArrayList;
/* loaded from: classes.dex */
class b extends a {
    private StateListAnimator N;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(FloatingActionButton floatingActionButton, q4.b bVar) {
        super(floatingActionButton, bVar);
    }

    private StateListAnimator g0(float f10, float f11, float f12) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(a.H, h0(f10, f12));
        stateListAnimator.addState(a.I, h0(f10, f11));
        stateListAnimator.addState(a.J, h0(f10, f11));
        stateListAnimator.addState(a.K, h0(f10, f11));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.f7601v, "elevation", f10).setDuration(0L));
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 22 && i10 <= 24) {
            FloatingActionButton floatingActionButton = this.f7601v;
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
        }
        arrayList.add(ObjectAnimator.ofFloat(this.f7601v, View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(a.C);
        stateListAnimator.addState(a.L, animatorSet);
        stateListAnimator.addState(a.M, h0(0.0f, 0.0f));
        return stateListAnimator;
    }

    private Animator h0(float f10, float f11) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f7601v, "elevation", f10).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f7601v, View.TRANSLATION_Z, f11).setDuration(100L));
        animatorSet.setInterpolator(a.C);
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.a
    public void B() {
        d0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.a
    public void D(int[] iArr) {
        FloatingActionButton floatingActionButton;
        if (Build.VERSION.SDK_INT == 21) {
            float f10 = 0.0f;
            if (this.f7601v.isEnabled()) {
                this.f7601v.setElevation(this.f7586g);
                if (this.f7601v.isPressed()) {
                    floatingActionButton = this.f7601v;
                    f10 = this.f7588i;
                } else if (this.f7601v.isFocused() || this.f7601v.isHovered()) {
                    floatingActionButton = this.f7601v;
                    f10 = this.f7587h;
                }
                floatingActionButton.setTranslationZ(f10);
            }
            this.f7601v.setElevation(0.0f);
            floatingActionButton = this.f7601v;
            floatingActionButton.setTranslationZ(f10);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.a
    void E(float f10, float f11, float f12) {
        if (Build.VERSION.SDK_INT == 21) {
            this.f7601v.refreshDrawableState();
        } else if (this.f7601v.getStateListAnimator() == this.N) {
            StateListAnimator g02 = g0(f10, f11, f12);
            this.N = g02;
            this.f7601v.setStateListAnimator(g02);
        }
        if (X()) {
            d0();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.a
    boolean J() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.a
    public void T(ColorStateList colorStateList) {
        Drawable drawable = this.f7582c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(p4.b.b(colorStateList));
        } else {
            super.T(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.a
    boolean X() {
        return this.f7602w.c() || !Z();
    }

    @Override // com.google.android.material.floatingactionbutton.a
    void b0() {
    }

    @Override // com.google.android.material.floatingactionbutton.a
    public float m() {
        return this.f7601v.getElevation();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.a
    public void r(Rect rect) {
        if (this.f7602w.c()) {
            super.r(rect);
            return;
        }
        int sizeDimension = !Z() ? (this.f7589j - this.f7601v.getSizeDimension()) / 2 : 0;
        rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.a
    public void z() {
    }
}
