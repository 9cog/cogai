package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.v0;
import com.google.android.material.internal.p;
import com.google.android.material.internal.q;
import r4.g;
import r4.h;
import x3.j;
import x3.k;
/* loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {

    /* renamed from: g0  reason: collision with root package name */
    private static final int f7072g0 = j.Widget_MaterialComponents_Toolbar;

    /* renamed from: h0  reason: collision with root package name */
    private static final ImageView.ScaleType[] f7073h0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: b0  reason: collision with root package name */
    private Integer f7074b0;

    /* renamed from: c0  reason: collision with root package name */
    private boolean f7075c0;

    /* renamed from: d0  reason: collision with root package name */
    private boolean f7076d0;

    /* renamed from: e0  reason: collision with root package name */
    private ImageView.ScaleType f7077e0;

    /* renamed from: f0  reason: collision with root package name */
    private Boolean f7078f0;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, x3.b.W);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialToolbar(Context context, AttributeSet attributeSet, int i10) {
        super(v4.a.c(context, attributeSet, i10, r4), attributeSet, i10);
        int i11 = f7072g0;
        Context context2 = getContext();
        TypedArray i12 = p.i(context2, attributeSet, k.D3, i10, i11, new int[0]);
        int i13 = k.G3;
        if (i12.hasValue(i13)) {
            setNavigationIconTint(i12.getColor(i13, -1));
        }
        this.f7075c0 = i12.getBoolean(k.I3, false);
        this.f7076d0 = i12.getBoolean(k.H3, false);
        int i14 = i12.getInt(k.F3, -1);
        if (i14 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f7073h0;
            if (i14 < scaleTypeArr.length) {
                this.f7077e0 = scaleTypeArr[i14];
            }
        }
        int i15 = k.E3;
        if (i12.hasValue(i15)) {
            this.f7078f0 = Boolean.valueOf(i12.getBoolean(i15, false));
        }
        i12.recycle();
        T(context2);
    }

    private Pair<Integer, Integer> S(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i10 = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i10 && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i10 && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair<>(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    private void T(Context context) {
        Drawable background = getBackground();
        ColorStateList valueOf = background == null ? ColorStateList.valueOf(0) : i4.c.f(background);
        if (valueOf != null) {
            g gVar = new g();
            gVar.Y(valueOf);
            gVar.O(context);
            gVar.X(v0.x(this));
            v0.v0(this, gVar);
        }
    }

    private void U(View view, Pair<Integer, Integer> pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i10 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i11 = measuredWidth2 + i10;
        int max = Math.max(Math.max(((Integer) pair.first).intValue() - i10, 0), Math.max(i11 - ((Integer) pair.second).intValue(), 0));
        if (max > 0) {
            i10 += max;
            i11 -= max;
            view.measure(View.MeasureSpec.makeMeasureSpec(i11 - i10, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i10, view.getTop(), i11, view.getBottom());
    }

    private void V() {
        if (this.f7075c0 || this.f7076d0) {
            TextView f10 = q.f(this);
            TextView d10 = q.d(this);
            if (f10 == null && d10 == null) {
                return;
            }
            Pair<Integer, Integer> S = S(f10, d10);
            if (this.f7075c0 && f10 != null) {
                U(f10, S);
            }
            if (!this.f7076d0 || d10 == null) {
                return;
            }
            U(d10, S);
        }
    }

    private Drawable W(Drawable drawable) {
        if (drawable == null || this.f7074b0 == null) {
            return drawable;
        }
        Drawable r9 = androidx.core.graphics.drawable.a.r(drawable.mutate());
        androidx.core.graphics.drawable.a.n(r9, this.f7074b0.intValue());
        return r9;
    }

    private void X() {
        ImageView b10 = q.b(this);
        if (b10 != null) {
            Boolean bool = this.f7078f0;
            if (bool != null) {
                b10.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f7077e0;
            if (scaleType != null) {
                b10.setScaleType(scaleType);
            }
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f7077e0;
    }

    public Integer getNavigationIconTint() {
        return this.f7074b0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.e(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z9, int i10, int i11, int i12, int i13) {
        super.onLayout(z9, i10, i11, i12, i13);
        V();
        X();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        h.d(this, f10);
    }

    public void setLogoAdjustViewBounds(boolean z9) {
        Boolean bool = this.f7078f0;
        if (bool == null || bool.booleanValue() != z9) {
            this.f7078f0 = Boolean.valueOf(z9);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f7077e0 != scaleType) {
            this.f7077e0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(W(drawable));
    }

    public void setNavigationIconTint(int i10) {
        this.f7074b0 = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z9) {
        if (this.f7076d0 != z9) {
            this.f7076d0 = z9;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z9) {
        if (this.f7075c0 != z9) {
            this.f7075c0 = z9;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void x(int i10) {
        Menu menu = getMenu();
        boolean z9 = menu instanceof androidx.appcompat.view.menu.g;
        if (z9) {
            ((androidx.appcompat.view.menu.g) menu).e0();
        }
        super.x(i10);
        if (z9) {
            ((androidx.appcompat.view.menu.g) menu).d0();
        }
    }
}
