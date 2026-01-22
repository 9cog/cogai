package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.as.R;
import com.google.android.material.card.MaterialCardView;
/* compiled from: PG */
/* renamed from: kji  reason: default package */
/* loaded from: classes.dex */
public final class kji {
    public static final double a = Math.cos(Math.toRadians(45.0d));
    public final MaterialCardView b;
    public final knm d;
    public final knm e;
    public int f;
    public int g;
    public int h;
    public int i;
    public Drawable j;
    public Drawable k;
    public ColorStateList l;
    public ColorStateList m;
    public ColorStateList n;
    public Drawable o;
    public LayerDrawable p;
    public boolean r;
    private knr t;
    private knm u;
    private ValueAnimator v;
    private final TimeInterpolator w;
    private final int x;
    private final int y;
    public final Rect c = new Rect();
    public boolean q = false;
    public float s = 0.0f;

    public kji(MaterialCardView materialCardView, AttributeSet attributeSet, int i) {
        this.b = materialCardView;
        knm knmVar = new knm(materialCardView.getContext(), attributeSet, i, 2132019562);
        this.d = knmVar;
        knmVar.j(materialCardView.getContext());
        knmVar.t();
        knq knqVar = new knq(knmVar.i());
        TypedArray obtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, kjj.a, i, R.style.CardView);
        if (obtainStyledAttributes.hasValue(3)) {
            knqVar.a(obtainStyledAttributes.getDimension(3, 0.0f));
        }
        this.e = new knm();
        h(new knr(knqVar));
        this.w = kjt.l(materialCardView.getContext(), R.attr.motionEasingLinearInterpolator, khf.a);
        this.x = knj.n(materialCardView.getContext(), R.attr.motionDurationShort2, 300);
        this.y = knj.n(materialCardView.getContext(), R.attr.motionDurationShort1, 300);
        obtainStyledAttributes.recycle();
    }

    private static final float o(knj knjVar, float f) {
        if (knjVar instanceof knp) {
            return (float) ((1.0d - a) * f);
        }
        if (knjVar instanceof kni) {
            return f / 2.0f;
        }
        return 0.0f;
    }

    public final float a() {
        float a2;
        float a3;
        float max = Math.max(o(this.t.j, this.d.d()), o(this.t.k, this.d.e()));
        knj knjVar = this.t.l;
        knm knmVar = this.d;
        float[] fArr = knmVar.h;
        if (fArr != null) {
            a2 = fArr[1];
        } else {
            a2 = knmVar.a.a.d.a(knmVar.h());
        }
        float o = o(knjVar, a2);
        knj knjVar2 = this.t.m;
        knm knmVar2 = this.d;
        float[] fArr2 = knmVar2.h;
        if (fArr2 != null) {
            a3 = fArr2[2];
        } else {
            a3 = knmVar2.a.a.e.a(knmVar2.h());
        }
        return Math.max(max, Math.max(o, o(knjVar2, a3)));
    }

    public final float b() {
        float f;
        float a2 = this.b.a();
        if (m()) {
            f = a();
        } else {
            f = 0.0f;
        }
        return a2 + f;
    }

    public final float c() {
        float f;
        float a2 = this.b.a() * 1.5f;
        if (m()) {
            f = a();
        } else {
            f = 0.0f;
        }
        return a2 + f;
    }

    public final Drawable d() {
        if (this.o == null) {
            this.u = new knm(this.t);
            this.o = new RippleDrawable(this.l, null, this.u);
        }
        if (this.p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.o, this.e, this.k});
            this.p = layerDrawable;
            layerDrawable.setId(2, R.id.mtrl_card_checked_layer_id);
        }
        return this.p;
    }

    public final Drawable e(Drawable drawable) {
        int i;
        int i2;
        if (this.b.a) {
            i = (int) Math.ceil(b());
            i2 = (int) Math.ceil(c());
        } else {
            i = 0;
            i2 = 0;
        }
        return new kjh(drawable, i, i2, i, i2);
    }

    public final void f(ColorStateList colorStateList) {
        this.d.m(colorStateList);
    }

    public final void g(boolean z, boolean z2) {
        float f;
        float f2;
        int i;
        Drawable drawable = this.k;
        if (drawable != null) {
            if (true != z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            int i2 = 0;
            if (z2) {
                if (z) {
                    f2 = 1.0f - this.s;
                } else {
                    f2 = this.s;
                }
                ValueAnimator valueAnimator = this.v;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.v = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, f);
                this.v = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kjg
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                        kji kjiVar = kji.this;
                        kjiVar.k.setAlpha((int) (255.0f * floatValue));
                        kjiVar.s = floatValue;
                    }
                });
                this.v.setInterpolator(this.w);
                ValueAnimator valueAnimator2 = this.v;
                if (z) {
                    i = this.x;
                } else {
                    i = this.y;
                }
                valueAnimator2.setDuration(i * f2);
                this.v.start();
                return;
            }
            if (true == z) {
                i2 = 255;
            }
            drawable.setAlpha(i2);
            this.s = f;
        }
    }

    public final void h(knr knrVar) {
        this.t = knrVar;
        this.d.c(knrVar);
        this.d.s();
        this.e.c(knrVar);
        knm knmVar = this.u;
        if (knmVar != null) {
            knmVar.c(knrVar);
        }
    }

    public final void i() {
        Drawable drawable;
        Drawable drawable2 = this.j;
        if (n()) {
            drawable = d();
        } else {
            drawable = this.e;
        }
        this.j = drawable;
        if (drawable2 != drawable) {
            if (this.b.getForeground() instanceof InsetDrawable) {
                ((InsetDrawable) this.b.getForeground()).setDrawable(drawable);
            } else {
                this.b.setForeground(e(drawable));
            }
        }
    }

    public final boolean j() {
        return this.d.s();
    }

    public final boolean k() {
        if ((this.h & 80) == 80) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        if ((this.h & 8388613) == 8388613) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        if (this.b.b && j() && this.b.a) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        if (this.b.isClickable()) {
            return true;
        }
        View view = this.b;
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }
}
