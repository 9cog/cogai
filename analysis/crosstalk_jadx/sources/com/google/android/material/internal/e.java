package com.google.android.material.internal;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
/* loaded from: classes.dex */
public class e extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    private final Drawable f7697a;

    /* renamed from: b  reason: collision with root package name */
    private final Drawable f7698b;

    /* renamed from: c  reason: collision with root package name */
    private final float[] f7699c;

    /* renamed from: d  reason: collision with root package name */
    private float f7700d;

    public void a(float f10) {
        if (this.f7700d != f10) {
            this.f7700d = f10;
            f.a(f10, this.f7699c);
            this.f7697a.setAlpha((int) (this.f7699c[0] * 255.0f));
            this.f7698b.setAlpha((int) (this.f7699c[1] * 255.0f));
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f7697a.draw(canvas);
        this.f7698b.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return Math.max(this.f7697a.getIntrinsicHeight(), this.f7698b.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.max(this.f7697a.getIntrinsicWidth(), this.f7698b.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return Math.max(this.f7697a.getMinimumHeight(), this.f7698b.getMinimumHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return Math.max(this.f7697a.getMinimumWidth(), this.f7698b.getMinimumWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f7697a.isStateful() || this.f7698b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f7700d <= 0.5f) {
            this.f7697a.setAlpha(i10);
            this.f7698b.setAlpha(0);
        } else {
            this.f7697a.setAlpha(0);
            this.f7698b.setAlpha(i10);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i10, int i11, int i12, int i13) {
        super.setBounds(i10, i11, i12, i13);
        this.f7697a.setBounds(i10, i11, i12, i13);
        this.f7698b.setBounds(i10, i11, i12, i13);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f7697a.setColorFilter(colorFilter);
        this.f7698b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return this.f7697a.setState(iArr) || this.f7698b.setState(iArr);
    }
}
