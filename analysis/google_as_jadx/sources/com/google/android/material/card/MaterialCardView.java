package com.google.android.material.card;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.cardview.widget.CardView;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class MaterialCardView extends CardView implements Checkable, koa {
    private static final int[] h = {16842911};
    private static final int[] i = {16842912};
    public boolean g;
    private final kji j;
    private boolean k;

    public MaterialCardView(Context context) {
        this(context, null);
    }

    @Override // defpackage.koa
    public final void c(knr knrVar) {
        RectF rectF = new RectF();
        rectF.set(this.j.d.getBounds());
        setClipToOutline(knrVar.g(rectF));
        this.j.h(knrVar);
    }

    public final void d(int i2) {
        this.j.f(ColorStateList.valueOf(i2));
    }

    public final boolean e() {
        kji kjiVar = this.j;
        if (kjiVar != null && kjiVar.r) {
            return true;
        }
        return false;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.g;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j.i();
        knj.g(this, this.j.d);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final int[] onCreateDrawableState(int i2) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i2 + 3);
        if (e()) {
            mergeDrawableStates(onCreateDrawableState, h);
        }
        if (this.g) {
            mergeDrawableStates(onCreateDrawableState, i);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(this.g);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(e());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(this.g);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected final void onMeasure(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        super.onMeasure(i2, i3);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        kji kjiVar = this.j;
        if (kjiVar.p != null) {
            if (kjiVar.b.a) {
                float c = kjiVar.c();
                i4 = (int) Math.ceil(c + c);
                float b = kjiVar.b();
                i5 = (int) Math.ceil(b + b);
            } else {
                i4 = 0;
                i5 = 0;
            }
            if (kjiVar.l()) {
                i6 = ((measuredWidth - kjiVar.f) - kjiVar.g) - i5;
            } else {
                i6 = kjiVar.f;
            }
            if (kjiVar.k()) {
                i7 = kjiVar.f;
            } else {
                i7 = ((measuredHeight - kjiVar.f) - kjiVar.g) - i4;
            }
            int i12 = i7;
            if (kjiVar.l()) {
                i8 = kjiVar.f;
            } else {
                i8 = ((measuredWidth - kjiVar.f) - kjiVar.g) - i5;
            }
            if (kjiVar.k()) {
                i9 = ((measuredHeight - kjiVar.f) - kjiVar.g) - i4;
            } else {
                i9 = kjiVar.f;
            }
            int i13 = i9;
            int layoutDirection = kjiVar.b.getLayoutDirection();
            if (layoutDirection == 1) {
                i10 = i6;
            } else {
                i10 = i8;
            }
            if (layoutDirection != 1) {
                i11 = i6;
            } else {
                i11 = i8;
            }
            kjiVar.p.setLayerInset(2, i11, i13, i10, i12);
        }
    }

    @Override // android.view.View
    public final void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public final void setBackgroundDrawable(Drawable drawable) {
        if (this.k) {
            if (!this.j.q) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.j.q = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Checkable
    public final void setChecked(boolean z) {
        if (this.g != z) {
            toggle();
        }
    }

    @Override // android.view.View
    public final void setClickable(boolean z) {
        super.setClickable(z);
        kji kjiVar = this.j;
        if (kjiVar != null) {
            kjiVar.i();
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        if (e() && isEnabled()) {
            this.g = !this.g;
            refreshDrawableState();
            kji kjiVar = this.j;
            Drawable drawable = kjiVar.o;
            if (drawable != null) {
                Rect bounds = drawable.getBounds();
                int i2 = bounds.bottom;
                kjiVar.o.setBounds(bounds.left, bounds.top, bounds.right, i2 - 1);
                kjiVar.o.setBounds(bounds.left, bounds.top, bounds.right, i2);
            }
            this.j.g(this.g, true);
        }
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialCardViewStyle);
    }

    public MaterialCardView(Context context, AttributeSet attributeSet, int i2) {
        super(kpc.a(context, attributeSet, i2, 2132019562), attributeSet, i2);
        this.g = false;
        this.k = true;
        TypedArray b = kla.b(getContext(), attributeSet, kjj.b, i2, 2132019562);
        kji kjiVar = new kji(this, attributeSet, i2);
        this.j = kjiVar;
        kjiVar.f(((pl) this.e.a).e);
        kjiVar.c.set(this.c.left, this.c.top, this.c.right, this.c.bottom);
        float f = 0.0f;
        float a = ((!kjiVar.b.b || kjiVar.j()) && !kjiVar.m()) ? 0.0f : kjiVar.a();
        MaterialCardView materialCardView = kjiVar.b;
        if (materialCardView.b && materialCardView.a) {
            f = (float) ((1.0d - kji.a) * a.ac(materialCardView.e));
        }
        float f2 = a - f;
        MaterialCardView materialCardView2 = kjiVar.b;
        int i3 = (int) f2;
        materialCardView2.c.set(kjiVar.c.left + i3, kjiVar.c.top + i3, kjiVar.c.right + i3, kjiVar.c.bottom + i3);
        a.ad(materialCardView2.e);
        kjiVar.n = knj.l(kjiVar.b.getContext(), b, 11);
        if (kjiVar.n == null) {
            kjiVar.n = ColorStateList.valueOf(-1);
        }
        kjiVar.i = b.getDimensionPixelSize(12, 0);
        boolean z = b.getBoolean(0, false);
        kjiVar.r = z;
        kjiVar.b.setLongClickable(z);
        kjiVar.m = knj.l(kjiVar.b.getContext(), b, 6);
        Drawable m = knj.m(kjiVar.b.getContext(), b, 2);
        if (m != null) {
            kjiVar.k = m.mutate();
            kjiVar.k.setTintList(kjiVar.m);
            kjiVar.g(kjiVar.b.g, false);
        } else {
            kjiVar.k = null;
        }
        LayerDrawable layerDrawable = kjiVar.p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R.id.mtrl_card_checked_layer_id, kjiVar.k);
        }
        kjiVar.g = b.getDimensionPixelSize(5, 0);
        kjiVar.f = b.getDimensionPixelSize(4, 0);
        kjiVar.h = b.getInteger(3, 8388661);
        kjiVar.l = knj.l(kjiVar.b.getContext(), b, 7);
        if (kjiVar.l == null) {
            kjiVar.l = ColorStateList.valueOf(kjt.g(kjiVar.b, R.attr.colorControlHighlight));
        }
        ColorStateList l = knj.l(kjiVar.b.getContext(), b, 1);
        kjiVar.e.m(l == null ? ColorStateList.valueOf(0) : l);
        Drawable drawable = kjiVar.o;
        if (drawable != null) {
            ((RippleDrawable) drawable).setColor(kjiVar.l);
        }
        kjiVar.d.l(((View) kjiVar.b.e.b).getElevation());
        kjiVar.e.o(kjiVar.i, kjiVar.n);
        super.setBackgroundDrawable(kjiVar.e(kjiVar.d));
        kjiVar.j = kjiVar.n() ? kjiVar.d() : kjiVar.e;
        kjiVar.b.setForeground(kjiVar.e(kjiVar.j));
        b.recycle();
    }
}
