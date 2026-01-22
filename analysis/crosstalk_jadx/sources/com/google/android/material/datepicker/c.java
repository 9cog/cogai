package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    final b f7449a;

    /* renamed from: b  reason: collision with root package name */
    final b f7450b;

    /* renamed from: c  reason: collision with root package name */
    final b f7451c;

    /* renamed from: d  reason: collision with root package name */
    final b f7452d;

    /* renamed from: e  reason: collision with root package name */
    final b f7453e;

    /* renamed from: f  reason: collision with root package name */
    final b f7454f;

    /* renamed from: g  reason: collision with root package name */
    final b f7455g;

    /* renamed from: h  reason: collision with root package name */
    final Paint f7456h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(o4.b.d(context, x3.b.materialCalendarStyle, i.class.getCanonicalName()), x3.k.E2);
        this.f7449a = b.a(context, obtainStyledAttributes.getResourceId(x3.k.I2, 0));
        this.f7455g = b.a(context, obtainStyledAttributes.getResourceId(x3.k.G2, 0));
        this.f7450b = b.a(context, obtainStyledAttributes.getResourceId(x3.k.H2, 0));
        this.f7451c = b.a(context, obtainStyledAttributes.getResourceId(x3.k.J2, 0));
        ColorStateList a10 = o4.c.a(context, obtainStyledAttributes, x3.k.K2);
        this.f7452d = b.a(context, obtainStyledAttributes.getResourceId(x3.k.M2, 0));
        this.f7453e = b.a(context, obtainStyledAttributes.getResourceId(x3.k.L2, 0));
        this.f7454f = b.a(context, obtainStyledAttributes.getResourceId(x3.k.N2, 0));
        Paint paint = new Paint();
        this.f7456h = paint;
        paint.setColor(a10.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
