package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.as.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.List;
/* compiled from: PG */
/* loaded from: classes.dex */
public class FloatingActionButton extends klg implements koa, sz {
    public int a;
    public boolean b;
    public final Rect c;
    private ColorStateList e;
    private PorterDuff.Mode f;
    private ColorStateList g;
    private int h;
    private int i;
    private int j;
    private int k;
    private final Rect l;
    private kkl m;
    private final kor n;
    private final out o;

    /* compiled from: PG */
    /* loaded from: classes.dex */
    public class BaseBehavior extends ta {
        private Rect a;
        private final boolean b;

        public BaseBehavior() {
            this.b = true;
        }

        private static boolean ae(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof td) {
                return ((td) layoutParams).a instanceof BottomSheetBehavior;
            }
            return false;
        }

        private final boolean af(View view, FloatingActionButton floatingActionButton) {
            td tdVar = (td) floatingActionButton.getLayoutParams();
            if (!this.b || tdVar.f != view.getId() || floatingActionButton.d != 0) {
                return false;
            }
            return true;
        }

        private final boolean ag(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!af(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.a == null) {
                this.a = new Rect();
            }
            Rect rect = this.a;
            kku.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.d()) {
                floatingActionButton.e();
                return true;
            }
            floatingActionButton.f();
            return true;
        }

        private final boolean ah(View view, FloatingActionButton floatingActionButton) {
            if (!af(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((td) floatingActionButton.getLayoutParams()).topMargin) {
                floatingActionButton.e();
                return true;
            }
            floatingActionButton.f();
            return true;
        }

        @Override // defpackage.ta
        public final void a(td tdVar) {
            if (tdVar.h == 0) {
                tdVar.h = 80;
            }
        }

        @Override // defpackage.ta
        public final /* bridge */ /* synthetic */ boolean e(CoordinatorLayout coordinatorLayout, View view, int i) {
            int i2;
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            List a = coordinatorLayout.a(floatingActionButton);
            int size = a.size();
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                View view2 = (View) a.get(i4);
                if (view2 instanceof AppBarLayout) {
                    if (ag(coordinatorLayout, (AppBarLayout) view2, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (ae(view2) && ah(view2, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.j(floatingActionButton, i);
            Rect rect = floatingActionButton.c;
            if (rect != null && rect.centerX() > 0 && rect.centerY() > 0) {
                td tdVar = (td) floatingActionButton.getLayoutParams();
                if (floatingActionButton.getRight() >= coordinatorLayout.getWidth() - tdVar.rightMargin) {
                    i2 = rect.right;
                } else if (floatingActionButton.getLeft() <= tdVar.leftMargin) {
                    i2 = -rect.left;
                } else {
                    i2 = 0;
                }
                if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - tdVar.bottomMargin) {
                    i3 = rect.bottom;
                } else if (floatingActionButton.getTop() <= tdVar.topMargin) {
                    i3 = -rect.top;
                }
                if (i3 != 0) {
                    int i5 = wt.a;
                    floatingActionButton.offsetTopAndBottom(i3);
                }
                if (i2 != 0) {
                    int i6 = wt.a;
                    floatingActionButton.offsetLeftAndRight(i2);
                    return true;
                }
                return true;
            }
            return true;
        }

        @Override // defpackage.ta
        public final /* bridge */ /* synthetic */ void i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                ag(coordinatorLayout, (AppBarLayout) view2, floatingActionButton);
            } else if (ae(view2)) {
                ah(view2, floatingActionButton);
            }
        }

        @Override // defpackage.ta
        public final /* bridge */ /* synthetic */ boolean r(View view, Rect rect) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            Rect rect2 = floatingActionButton.c;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kko.c);
            this.b = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: PG */
    /* loaded from: classes.dex */
    public class Behavior extends BaseBehavior {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void d(FloatingActionButton floatingActionButton, Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    private final int h(int i) {
        int i2 = this.j;
        if (i2 != 0) {
            return i2;
        }
        Resources resources = getResources();
        if (i != -1) {
            if (i != 1) {
                return resources.getDimensionPixelSize(R.dimen.design_fab_size_normal);
            }
            return resources.getDimensionPixelSize(R.dimen.design_fab_size_mini);
        } else if (Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470) {
            return h(1);
        } else {
            return h(0);
        }
    }

    private final kkl i() {
        if (this.m == null) {
            this.m = new kkn(this, new pac(this, null));
        }
        return this.m;
    }

    @Override // defpackage.sz
    public final ta a() {
        return new Behavior();
    }

    public final int b() {
        return h(this.i);
    }

    @Override // defpackage.koa
    public final void c(knr knrVar) {
        i().i(knrVar);
    }

    @Override // android.widget.ImageView, android.view.View
    protected final void drawableStateChanged() {
        super.drawableStateChanged();
        i();
        getDrawableState();
    }

    final void e() {
        AnimatorSet d;
        kkl i = i();
        if (i.B.getVisibility() == 0) {
            if (i.A == 1) {
                return;
            }
        } else if (i.A != 2) {
            return;
        }
        Animator animator = i.v;
        if (animator != null) {
            animator.cancel();
        }
        if (i.n()) {
            khj khjVar = i.x;
            if (khjVar != null) {
                d = i.c(khjVar, 0.0f, 0.0f, 0.0f);
            } else {
                d = i.d(0.0f, 0.4f, 0.4f, kkl.d, kkl.e);
            }
            d.addListener(new kkc(i));
            d.start();
            return;
        }
        i.B.g(4, false);
    }

    final void f() {
        AnimatorSet d;
        kkl i = i();
        if (i.B.getVisibility() != 0) {
            if (i.A == 2) {
                return;
            }
        } else if (i.A != 1) {
            return;
        }
        Animator animator = i.v;
        if (animator != null) {
            animator.cancel();
        }
        khj khjVar = i.w;
        if (i.n()) {
            if (i.B.getVisibility() != 0) {
                float f = 0.0f;
                i.B.setAlpha(0.0f);
                FloatingActionButton floatingActionButton = i.B;
                if (khjVar == null) {
                    f = 0.4f;
                }
                floatingActionButton.setScaleY(f);
                i.B.setScaleX(f);
                i.h(f);
            }
            khj khjVar2 = i.w;
            if (khjVar2 != null) {
                d = i.c(khjVar2, 1.0f, 1.0f, 1.0f);
            } else {
                d = i.d(1.0f, 1.0f, 1.0f, kkl.b, kkl.c);
            }
            d.addListener(new kkd(i));
            d.start();
            return;
        }
        i.B.g(0, false);
        i.B.setAlpha(1.0f);
        i.B.setScaleY(1.0f);
        i.B.setScaleX(1.0f);
        i.h(1.0f);
    }

    @Override // android.widget.ImageButton, android.widget.ImageView, android.view.View
    public final CharSequence getAccessibilityClassName() {
        return "com.google.android.material.floatingactionbutton.FloatingActionButton";
    }

    @Override // android.view.View
    public final ColorStateList getBackgroundTintList() {
        return this.e;
    }

    @Override // android.view.View
    public final PorterDuff.Mode getBackgroundTintMode() {
        return this.f;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        i();
    }

    @Override // android.widget.ImageView, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kkl i = i();
        knm knmVar = i.m;
        if (knmVar != null) {
            knj.g(i.B, knmVar);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kkl i = i();
        i.B.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = i.C;
    }

    @Override // android.widget.ImageView, android.view.View
    protected final void onMeasure(int i, int i2) {
        int b = b();
        this.a = (b - this.k) / 2;
        i().k();
        int min = Math.min(View.resolveSize(b, i), View.resolveSize(b, i2));
        setMeasuredDimension(this.c.left + min + this.c.right, min + this.c.top + this.c.bottom);
    }

    @Override // android.view.View
    protected final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof kou)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        kou kouVar = (kou) parcelable;
        super.onRestoreInstanceState(kouVar.d);
        kor korVar = this.n;
        Bundle bundle = (Bundle) kouVar.a.get("expandableWidgetHelper");
        wl.s(bundle);
        korVar.b = bundle.getBoolean("expanded", false);
        korVar.a = bundle.getInt("expandedComponentIdHint", 0);
        if (korVar.b) {
            ViewParent parent = ((View) korVar.c).getParent();
            if (parent instanceof CoordinatorLayout) {
                ((CoordinatorLayout) parent).b((View) korVar.c);
            }
        }
    }

    @Override // android.view.View
    protected final Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        if (onSaveInstanceState == null) {
            onSaveInstanceState = new Bundle();
        }
        kou kouVar = new kou(onSaveInstanceState);
        qa qaVar = kouVar.a;
        kor korVar = this.n;
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", korVar.b);
        bundle.putInt("expandedComponentIdHint", korVar.a);
        qaVar.put("expandableWidgetHelper", bundle);
        return kouVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            Rect rect = this.l;
            rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
            rect.left += this.c.left;
            rect.top += this.c.top;
            rect.right -= this.c.right;
            rect.bottom -= this.c.bottom;
            int i = -this.m.b();
            rect.inset(i, i);
            if (!this.l.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public final void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public final void setBackgroundResource(int i) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public final void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.e != colorStateList) {
            this.e = colorStateList;
            kkl i = i();
            knm knmVar = i.m;
            if (knmVar != null) {
                knmVar.setTintList(colorStateList);
            }
            kjw kjwVar = i.o;
            if (kjwVar != null) {
                kjwVar.b(colorStateList);
            }
        }
    }

    @Override // android.view.View
    public final void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f != mode) {
            this.f = mode;
            knm knmVar = i().m;
            if (knmVar != null) {
                knmVar.setTintMode(mode);
            }
        }
    }

    @Override // android.view.View
    public final void setElevation(float f) {
        super.setElevation(f);
        i().l(f);
    }

    @Override // android.widget.ImageView
    public final void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            i().j();
        }
    }

    @Override // android.widget.ImageView
    public final void setImageResource(int i) {
        this.o.m(i);
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        drawable.clearColorFilter();
    }

    @Override // android.view.View
    public final void setScaleX(float f) {
        super.setScaleX(f);
        i();
    }

    @Override // android.view.View
    public final void setScaleY(float f) {
        super.setScaleY(f);
        i();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        i();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        i();
    }

    @Override // android.view.View
    public final void setTranslationZ(float f) {
        super.setTranslationZ(f);
        i();
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.floatingActionButtonStyle);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet, int i) {
        super(kpc.a(context, attributeSet, i, 2132018979), attributeSet, i);
        boolean z;
        Drawable drawable;
        Drawable drawable2;
        this.c = new Rect();
        this.l = new Rect();
        Context context2 = getContext();
        TypedArray b = kla.b(context2, attributeSet, kko.b, i, 2132018979);
        this.e = knj.l(context2, b, 1);
        this.f = a.f(b.getInt(2, -1), null);
        this.g = knj.l(context2, b, 12);
        this.i = b.getInt(7, -1);
        this.j = b.getDimensionPixelSize(6, 0);
        this.h = b.getDimensionPixelSize(3, 0);
        float dimension = b.getDimension(4, 0.0f);
        float dimension2 = b.getDimension(9, 0.0f);
        float dimension3 = b.getDimension(11, 0.0f);
        this.b = b.getBoolean(16, false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.mtrl_fab_min_touch_target);
        int dimensionPixelSize2 = b.getDimensionPixelSize(10, 0);
        this.k = dimensionPixelSize2;
        kkl i2 = i();
        if (i2.z != dimensionPixelSize2) {
            i2.z = dimensionPixelSize2;
            i2.j();
        }
        khj a = khj.a(context2, b, 15);
        khj a2 = khj.a(context2, b, 8);
        knr knrVar = new knr(knr.d(context2, attributeSet, i, 2132018979, knr.a));
        boolean z2 = b.getBoolean(5, false);
        setEnabled(b.getBoolean(0, true));
        b.recycle();
        out outVar = new out(this);
        this.o = outVar;
        outVar.k(attributeSet, i);
        this.n = new kor(this);
        i().i(knrVar);
        kkl i3 = i();
        ColorStateList colorStateList = this.e;
        PorterDuff.Mode mode = this.f;
        ColorStateList colorStateList2 = this.g;
        int i4 = this.h;
        kkn kknVar = (kkn) i3;
        knr knrVar2 = kknVar.l;
        wl.s(knrVar2);
        kknVar.m = new kkm(knrVar2);
        kknVar.m.setTintList(colorStateList);
        if (mode != null) {
            kknVar.m.setTintMode(mode);
        }
        kknVar.m.j(kknVar.B.getContext());
        if (i4 > 0) {
            Context context3 = kknVar.B.getContext();
            knr knrVar3 = kknVar.l;
            wl.s(knrVar3);
            kjw kjwVar = new kjw(knrVar3);
            int color = context3.getColor(R.color.design_fab_stroke_top_outer_color);
            int color2 = context3.getColor(R.color.design_fab_stroke_top_inner_color);
            int color3 = context3.getColor(R.color.design_fab_stroke_end_inner_color);
            z = z2;
            int color4 = context3.getColor(R.color.design_fab_stroke_end_outer_color);
            kjwVar.c = color;
            kjwVar.d = color2;
            kjwVar.e = color3;
            kjwVar.f = color4;
            float f = i4;
            if (kjwVar.b != f) {
                kjwVar.b = f;
                kjwVar.a.setStrokeWidth(f * 1.3333f);
                kjwVar.g = true;
                kjwVar.invalidateSelf();
            }
            kjwVar.b(colorStateList);
            kknVar.o = kjwVar;
            kjw kjwVar2 = kknVar.o;
            wl.s(kjwVar2);
            knm knmVar = kknVar.m;
            wl.s(knmVar);
            drawable2 = new LayerDrawable(new Drawable[]{kjwVar2, knmVar});
            drawable = null;
        } else {
            z = z2;
            drawable = null;
            kknVar.o = null;
            drawable2 = kknVar.m;
        }
        kknVar.n = new RippleDrawable(knc.a(colorStateList2), drawable2, drawable);
        kknVar.p = kknVar.n;
        i().u = dimensionPixelSize;
        kkl i5 = i();
        if (i5.r != dimension) {
            i5.r = dimension;
            i5.g(dimension, i5.s, i5.t);
        }
        kkl i6 = i();
        if (i6.s != dimension2) {
            i6.s = dimension2;
            i6.g(i6.r, dimension2, i6.t);
        }
        kkl i7 = i();
        if (i7.t != dimension3) {
            i7.t = dimension3;
            i7.g(i7.r, i7.s, dimension3);
        }
        i().w = a;
        i().x = a2;
        i().q = z;
        setScaleType(ImageView.ScaleType.MATRIX);
    }
}
