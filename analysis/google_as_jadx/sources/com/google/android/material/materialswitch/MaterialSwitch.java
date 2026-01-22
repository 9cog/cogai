package com.google.android.material.materialswitch;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.support.v7.widget.SwitchCompat;
import android.util.AttributeSet;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class MaterialSwitch extends SwitchCompat {
    private static final int[] m = {R.attr.state_with_icon};
    private Drawable n;
    private Drawable o;
    private int p;
    private Drawable q;
    private Drawable r;
    private ColorStateList s;
    private ColorStateList t;
    private PorterDuff.Mode u;
    private ColorStateList v;
    private ColorStateList w;
    private PorterDuff.Mode x;
    private int[] y;
    private int[] z;

    public MaterialSwitch(Context context) {
        this(context, null);
    }

    private static void i(Drawable drawable, ColorStateList colorStateList, int[] iArr, int[] iArr2, float f) {
        if (drawable != null) {
            int colorForState = colorStateList.getColorForState(iArr, 0);
            int colorForState2 = colorStateList.getColorForState(iArr2, 0);
            float f2 = 1.0f - f;
            int i = ul.a;
            float blue = (Color.blue(colorForState) * f2) + (Color.blue(colorForState2) * f);
            float green = Color.green(colorForState) * f2;
            float red = Color.red(colorForState) * f2;
            drawable.setTint(Color.argb((int) ((Color.alpha(colorForState) * f2) + (Color.alpha(colorForState2) * f)), (int) (red + (Color.red(colorForState2) * f)), (int) (green + (Color.green(colorForState2) * f)), (int) blue));
        }
    }

    private final void j() {
        ColorStateList colorStateList = this.s;
        if (colorStateList != null || this.t != null || this.v != null || this.w != null) {
            float f = this.j;
            if (colorStateList != null) {
                i(this.n, colorStateList, this.y, this.z, f);
            }
            ColorStateList colorStateList2 = this.t;
            if (colorStateList2 != null) {
                i(this.o, colorStateList2, this.y, this.z, f);
            }
            ColorStateList colorStateList3 = this.v;
            if (colorStateList3 != null) {
                i(this.q, colorStateList3, this.y, this.z, f);
            }
            ColorStateList colorStateList4 = this.w;
            if (colorStateList4 != null) {
                i(this.r, colorStateList4, this.y, this.z, f);
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        j();
        super.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (this.o != null) {
            mergeDrawableStates(onCreateDrawableState, m);
        }
        int[] iArr = new int[onCreateDrawableState.length];
        int i2 = 0;
        for (int i3 : onCreateDrawableState) {
            if (i3 != 16842912) {
                iArr[i2] = i3;
                i2++;
            }
        }
        this.y = iArr;
        this.z = kjt.d(onCreateDrawableState);
        return onCreateDrawableState;
    }

    public MaterialSwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSwitchStyle);
    }

    public MaterialSwitch(Context context, AttributeSet attributeSet, int i) {
        super(kpc.a(context, attributeSet, i, 2132019414), attributeSet, i);
        Drawable drawable;
        this.p = -1;
        Context context2 = getContext();
        this.n = this.a;
        this.s = this.b;
        this.b = null;
        this.d = true;
        super.a();
        this.q = this.e;
        this.v = this.f;
        this.f = null;
        this.h = true;
        super.b();
        iru c = kla.c(context2, attributeSet, klh.a, i, 2132019414);
        this.o = c.k(0);
        this.p = c.e(1, -1);
        this.t = c.j(2);
        this.u = a.f(c.f(3, -1), PorterDuff.Mode.SRC_IN);
        this.r = c.k(4);
        this.w = c.j(5);
        this.x = a.f(c.f(6, -1), PorterDuff.Mode.SRC_IN);
        c.o();
        this.k = false;
        invalidate();
        this.n = kjt.e(this.n, this.s, this.c);
        this.o = kjt.e(this.o, this.t, this.u);
        j();
        Drawable drawable2 = this.n;
        Drawable drawable3 = this.o;
        int i2 = this.p;
        Drawable c2 = kjt.c(drawable2, drawable3, i2, i2);
        Drawable drawable4 = this.a;
        if (drawable4 != null) {
            drawable4.setCallback(null);
        }
        this.a = c2;
        if (c2 != null) {
            c2.setCallback(this);
        }
        requestLayout();
        refreshDrawableState();
        this.q = kjt.e(this.q, this.v, this.g);
        this.r = kjt.e(this.r, this.w, this.x);
        j();
        Drawable drawable5 = this.q;
        if (drawable5 != null && (drawable = this.r) != null) {
            drawable5 = new LayerDrawable(new Drawable[]{drawable5, drawable});
        } else if (drawable5 == null) {
            drawable5 = this.r;
        }
        if (drawable5 != null) {
            this.i = drawable5.getIntrinsicWidth();
            requestLayout();
        }
        Drawable drawable6 = this.e;
        if (drawable6 != null) {
            drawable6.setCallback(null);
        }
        this.e = drawable5;
        if (drawable5 != null) {
            drawable5.setCallback(this);
        }
        requestLayout();
    }
}
