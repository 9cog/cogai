package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
/* compiled from: PG */
/* renamed from: ako  reason: default package */
/* loaded from: classes.dex */
public final class ako extends Drawable implements Animatable {
    private static final Interpolator e = new LinearInterpolator();
    private static final Interpolator f = new aaj();
    private static final int[] g = {-16777216};
    public final akn a;
    public final Resources b;
    float c;
    boolean d;
    private float h;
    private final Animator i;

    public ako(Context context) {
        wl.s(context);
        this.b = context.getResources();
        akn aknVar = new akn();
        this.a = aknVar;
        aknVar.c(g);
        aknVar.d(2.5f);
        invalidateSelf();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new akl(this, aknVar));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(e);
        ofFloat.addListener(new akm(this, aknVar));
        this.i = ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void b(float f2, akn aknVar) {
        if (f2 > 0.75f) {
            int a = aknVar.a();
            int[] iArr = aknVar.i;
            aknVar.f();
            int i = iArr[0];
            int i2 = a >> 24;
            int i3 = a >> 16;
            int i4 = a >> 8;
            int i5 = a & 255;
            float f3 = (f2 - 0.75f) / 0.25f;
            int i6 = i4 & 255;
            int i7 = i3 & 255;
            int i8 = i2 & 255;
            aknVar.q = ((i8 + ((int) (f3 * (((i >> 24) & 255) - i8)))) << 24) | ((i7 + ((int) ((((i >> 16) & 255) - i7) * f3))) << 16) | ((i6 + ((int) ((((i >> 8) & 255) - i6) * f3))) << 8) | (i5 + ((int) (((i & 255) - i5) * f3)));
            return;
        }
        aknVar.q = aknVar.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(float f2, akn aknVar, boolean z) {
        float interpolation;
        float f3;
        if (this.d) {
            b(f2, aknVar);
            float f4 = aknVar.j;
            float f5 = aknVar.k;
            aknVar.e = f4 + ((((-0.01f) + f5) - f4) * f2);
            aknVar.f = f5;
            float f6 = aknVar.l;
            aknVar.g = f6 + ((((float) (Math.floor(aknVar.l / 0.8f) + 1.0d)) - f6) * f2);
        } else if (f2 == 1.0f && !z) {
        } else {
            float f7 = aknVar.l;
            if (f2 < 0.5f) {
                interpolation = aknVar.j;
                f3 = (f.getInterpolation(f2 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float f8 = aknVar.j + 0.79f;
                interpolation = f8 - (((1.0f - f.getInterpolation(((-0.5f) + f2) / 0.5f)) * 0.79f) + 0.01f);
                f3 = f8;
            }
            aknVar.e = interpolation;
            aknVar.f = f3;
            aknVar.g = f7 + (0.20999998f * f2);
            this.h = (f2 + this.c) * 216.0f;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.h, bounds.exactCenterX(), bounds.exactCenterY());
        akn aknVar = this.a;
        float f2 = aknVar.n;
        float f3 = (aknVar.h / 2.0f) + f2;
        if (f2 <= 0.0f) {
            float f4 = aknVar.m;
            f3 = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max(aknVar.o / 2.0f, aknVar.h / 2.0f);
        }
        RectF rectF = aknVar.a;
        rectF.set(bounds.centerX() - f3, bounds.centerY() - f3, bounds.centerX() + f3, bounds.centerY() + f3);
        float f5 = aknVar.e;
        float f6 = aknVar.g;
        float f7 = f5 + f6;
        float f8 = aknVar.f + f6;
        aknVar.b.setColor(aknVar.q);
        aknVar.b.setAlpha(aknVar.p);
        float f9 = aknVar.h / 2.0f;
        rectF.inset(f9, f9);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, aknVar.d);
        float f10 = -f9;
        rectF.inset(f10, f10);
        float f11 = f7 * 360.0f;
        canvas.drawArc(rectF, f11, (f8 * 360.0f) - f11, false, aknVar.b);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.a.p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.i.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.p = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.i.cancel();
        this.a.e();
        akn aknVar = this.a;
        if (aknVar.f != aknVar.e) {
            this.d = true;
            this.i.setDuration(666L);
            this.i.start();
            return;
        }
        aknVar.g();
        this.a.b();
        this.i.setDuration(1332L);
        this.i.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.i.cancel();
        this.h = 0.0f;
        this.a.g();
        this.a.b();
        invalidateSelf();
    }
}
