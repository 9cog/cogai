package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import androidx.core.view.v0;
/* loaded from: classes.dex */
final class b {

    /* renamed from: a  reason: collision with root package name */
    private final Rect f7443a;

    /* renamed from: b  reason: collision with root package name */
    private final ColorStateList f7444b;

    /* renamed from: c  reason: collision with root package name */
    private final ColorStateList f7445c;

    /* renamed from: d  reason: collision with root package name */
    private final ColorStateList f7446d;

    /* renamed from: e  reason: collision with root package name */
    private final int f7447e;

    /* renamed from: f  reason: collision with root package name */
    private final r4.k f7448f;

    private b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i10, r4.k kVar, Rect rect) {
        w0.h.h(rect.left);
        w0.h.h(rect.top);
        w0.h.h(rect.right);
        w0.h.h(rect.bottom);
        this.f7443a = rect;
        this.f7444b = colorStateList2;
        this.f7445c = colorStateList;
        this.f7446d = colorStateList3;
        this.f7447e = i10;
        this.f7448f = kVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static b a(Context context, int i10) {
        w0.h.b(i10 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, x3.k.O2);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(x3.k.P2, 0), obtainStyledAttributes.getDimensionPixelOffset(x3.k.R2, 0), obtainStyledAttributes.getDimensionPixelOffset(x3.k.Q2, 0), obtainStyledAttributes.getDimensionPixelOffset(x3.k.S2, 0));
        ColorStateList a10 = o4.c.a(context, obtainStyledAttributes, x3.k.T2);
        ColorStateList a11 = o4.c.a(context, obtainStyledAttributes, x3.k.Y2);
        ColorStateList a12 = o4.c.a(context, obtainStyledAttributes, x3.k.W2);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(x3.k.X2, 0);
        r4.k m10 = r4.k.b(context, obtainStyledAttributes.getResourceId(x3.k.U2, 0), obtainStyledAttributes.getResourceId(x3.k.V2, 0)).m();
        obtainStyledAttributes.recycle();
        return new b(a10, a11, a12, dimensionPixelSize, m10, rect);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f7443a.bottom;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f7443a.top;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(TextView textView) {
        e(textView, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(TextView textView, ColorStateList colorStateList, ColorStateList colorStateList2) {
        r4.g gVar = new r4.g();
        r4.g gVar2 = new r4.g();
        gVar.setShapeAppearanceModel(this.f7448f);
        gVar2.setShapeAppearanceModel(this.f7448f);
        if (colorStateList == null) {
            colorStateList = this.f7445c;
        }
        gVar.Y(colorStateList);
        gVar.d0(this.f7447e, this.f7446d);
        if (colorStateList2 == null) {
            colorStateList2 = this.f7444b;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f7444b.withAlpha(30), gVar, gVar2);
        Rect rect = this.f7443a;
        v0.v0(textView, new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
