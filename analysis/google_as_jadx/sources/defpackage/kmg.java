package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kmg  reason: default package */
/* loaded from: classes.dex */
public abstract class kmg extends Drawable implements aks {
    private static final Property a = new kmf(Float.class);
    private ValueAnimator b;
    private ValueAnimator c;
    private float e;
    final Context h;
    final klm i;
    public List j;
    public boolean k;
    public int m;
    private final float d = -1.0f;
    final Paint l = new Paint();
    final Rect n = new Rect();
    final knj o = new knj();

    public kmg(Context context, klm klmVar) {
        this.h = context;
        this.i = klmVar;
        setAlpha(255);
    }

    private final void c(ValueAnimator... valueAnimatorArr) {
        boolean z = this.k;
        this.k = true;
        valueAnimatorArr[0].end();
        this.k = z;
    }

    @Override // defpackage.aks
    public final void a() {
        this.j.clear();
        this.j = null;
    }

    @Override // defpackage.aks
    public final void b(akr akrVar) {
        if (this.j == null) {
            this.j = new ArrayList();
        }
        if (!this.j.contains(akrVar)) {
            this.j.add(akrVar);
        }
    }

    public boolean g(boolean z, boolean z2, boolean z3) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        boolean c;
        if (this.b == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, a, 0.0f, 1.0f);
            this.b = ofFloat;
            ofFloat.setDuration(500L);
            this.b.setInterpolator(khf.b);
            ValueAnimator valueAnimator3 = this.b;
            if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
            }
            this.b = valueAnimator3;
            valueAnimator3.addListener(new kmd(this));
        }
        if (this.c == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, a, 1.0f, 0.0f);
            this.c = ofFloat2;
            ofFloat2.setDuration(500L);
            this.c.setInterpolator(khf.b);
            ValueAnimator valueAnimator4 = this.c;
            if (valueAnimator4 != null && valueAnimator4.isRunning()) {
                throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
            }
            this.c = valueAnimator4;
            valueAnimator4.addListener(new kme(this));
        }
        boolean z4 = false;
        if (!isVisible() && !z) {
            return false;
        }
        if (z) {
            valueAnimator = this.b;
        } else {
            valueAnimator = this.c;
        }
        if (z) {
            valueAnimator2 = this.c;
        } else {
            valueAnimator2 = this.b;
        }
        if (!z3) {
            if (valueAnimator2.isRunning()) {
                boolean z5 = this.k;
                this.k = true;
                valueAnimator2.cancel();
                this.k = z5;
            }
            if (valueAnimator.isRunning()) {
                valueAnimator.end();
            } else {
                c(valueAnimator);
            }
            return super.setVisible(z, false);
        } else if (valueAnimator.isRunning()) {
            return false;
        } else {
            if (!z || super.setVisible(true, false)) {
                z4 = true;
            }
            if (z) {
                c = this.i.d();
            } else {
                c = this.i.c();
            }
            if (!c) {
                c(valueAnimator);
                return z4;
            }
            if (!z2 && valueAnimator.isPaused()) {
                valueAnimator.resume();
            } else {
                valueAnimator.start();
            }
            return z4;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final float h() {
        if (!this.i.d() && !this.i.c()) {
            return 1.0f;
        }
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final float i() {
        int i;
        float f = this.d;
        if (f > 0.0f) {
            return f;
        }
        boolean z = this instanceof kmc;
        if (!this.i.b(z) || this.i.k == 0) {
            return 0.0f;
        }
        float r = knj.r(this.h.getContentResolver());
        if (r <= 0.0f) {
            return 0.0f;
        }
        if (z) {
            i = this.i.h;
        } else {
            i = this.i.i;
        }
        int i2 = (int) (((i * 1000.0f) / this.i.k) * r);
        float currentTimeMillis = ((float) (System.currentTimeMillis() % i2)) / i2;
        if (currentTimeMillis < 0.0f) {
            return (currentTimeMillis % 1.0f) + 1.0f;
        }
        return currentTimeMillis;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        if (!l() && !k()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void j(float f) {
        if (this.e != f) {
            this.e = f;
            invalidateSelf();
        }
    }

    public final boolean k() {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return true;
        }
        return false;
    }

    public final boolean m(boolean z, boolean z2, boolean z3) {
        float r = knj.r(this.h.getContentResolver());
        boolean z4 = false;
        if (z3 && r > 0.0f) {
            z4 = true;
        }
        return g(z, z2, z4);
    }

    public final void o() {
        m(false, false, false);
    }

    public final void p(akr akrVar) {
        List list = this.j;
        if (list != null && list.contains(akrVar)) {
            this.j.remove(akrVar);
            if (this.j.isEmpty()) {
                this.j = null;
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.m = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.l.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        return m(z, z2, true);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        g(true, true, false);
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        g(false, true, false);
    }
}
