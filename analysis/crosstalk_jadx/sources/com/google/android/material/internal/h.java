package com.google.android.material.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.q1;
import com.pichillilorenzo.flutter_inappwebview_android.R;
/* loaded from: classes.dex */
public class h extends q1 {

    /* renamed from: t  reason: collision with root package name */
    private Drawable f7705t;

    /* renamed from: u  reason: collision with root package name */
    private final Rect f7706u;

    /* renamed from: v  reason: collision with root package name */
    private final Rect f7707v;

    /* renamed from: w  reason: collision with root package name */
    private int f7708w;

    /* renamed from: x  reason: collision with root package name */
    protected boolean f7709x;

    /* renamed from: y  reason: collision with root package name */
    boolean f7710y;

    public h(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public h(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f7706u = new Rect();
        this.f7707v = new Rect();
        this.f7708w = 119;
        this.f7709x = true;
        this.f7710y = false;
        TypedArray i11 = p.i(context, attributeSet, x3.k.A1, i10, 0, new int[0]);
        this.f7708w = i11.getInt(x3.k.C1, this.f7708w);
        Drawable drawable = i11.getDrawable(x3.k.B1);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f7709x = i11.getBoolean(x3.k.D1, true);
        i11.recycle();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f7705t;
        if (drawable != null) {
            if (this.f7710y) {
                this.f7710y = false;
                Rect rect = this.f7706u;
                Rect rect2 = this.f7707v;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f7709x) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f7708w, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    @TargetApi(21)
    public void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        Drawable drawable = this.f7705t;
        if (drawable != null) {
            drawable.setHotspot(f10, f11);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f7705t;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f7705t.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f7705t;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f7708w;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f7705t;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.q1, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z9, int i10, int i11, int i12, int i13) {
        super.onLayout(z9, i10, i11, i12, i13);
        this.f7710y = z9 | this.f7710y;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f7710y = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f7705t;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f7705t);
            }
            this.f7705t = drawable;
            this.f7710y = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f7708w == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i10) {
        if (this.f7708w != i10) {
            if ((8388615 & i10) == 0) {
                i10 |= 8388611;
            }
            if ((i10 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0) {
                i10 |= 48;
            }
            this.f7708w = i10;
            if (i10 == 119 && this.f7705t != null) {
                this.f7705t.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f7705t;
    }
}
