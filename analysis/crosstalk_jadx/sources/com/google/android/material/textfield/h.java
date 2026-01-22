package com.google.android.material.textfield;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import r4.g;
/* loaded from: classes.dex */
class h extends r4.g {
    b D;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b extends g.c {

        /* renamed from: w  reason: collision with root package name */
        private final RectF f7982w;

        private b(b bVar) {
            super(bVar);
            this.f7982w = bVar.f7982w;
        }

        private b(r4.k kVar, RectF rectF) {
            super(kVar, null);
            this.f7982w = rectF;
        }

        @Override // r4.g.c, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            h k02 = h.k0(this);
            k02.invalidateSelf();
            return k02;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(18)
    /* loaded from: classes.dex */
    public static class c extends h {
        c(b bVar) {
            super(bVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // r4.g
        public void r(Canvas canvas) {
            if (this.D.f7982w.isEmpty()) {
                super.r(canvas);
                return;
            }
            canvas.save();
            if (Build.VERSION.SDK_INT >= 26) {
                canvas.clipOutRect(this.D.f7982w);
            } else {
                canvas.clipRect(this.D.f7982w, Region.Op.DIFFERENCE);
            }
            super.r(canvas);
            canvas.restore();
        }
    }

    private h(b bVar) {
        super(bVar);
        this.D = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static h k0(b bVar) {
        return new c(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static h l0(r4.k kVar) {
        if (kVar == null) {
            kVar = new r4.k();
        }
        return k0(new b(kVar, new RectF()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean m0() {
        return !this.D.f7982w.isEmpty();
    }

    @Override // r4.g, android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.D = new b(this.D);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n0() {
        o0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    void o0(float f10, float f11, float f12, float f13) {
        if (f10 == this.D.f7982w.left && f11 == this.D.f7982w.top && f12 == this.D.f7982w.right && f13 == this.D.f7982w.bottom) {
            return;
        }
        this.D.f7982w.set(f10, f11, f12, f13);
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p0(RectF rectF) {
        o0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
