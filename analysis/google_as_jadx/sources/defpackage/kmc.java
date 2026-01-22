package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
/* compiled from: PG */
/* renamed from: kmc  reason: default package */
/* loaded from: classes.dex */
public final class kmc extends kmg {
    private static final zj p = new kmb();
    public final kmi a;
    public final kmh b;
    public float c;
    public ValueAnimator d;
    public TimeInterpolator e;
    public TimeInterpolator f;
    public TimeInterpolator g;
    private final zk q;
    private boolean r;
    private final ValueAnimator s;
    private final zi t;

    public kmc(Context context, final klm klmVar, kmi kmiVar) {
        super(context, klmVar);
        this.r = false;
        this.a = kmiVar;
        kmh kmhVar = new kmh();
        this.b = kmhVar;
        kmhVar.h = true;
        zk zkVar = new zk();
        this.q = zkVar;
        zkVar.c(1.0f);
        zkVar.e(50.0f);
        zi ziVar = new zi(this, p);
        this.t = ziVar;
        ziVar.r = zkVar;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.s = valueAnimator;
        valueAnimator.setDuration(1000L);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.setRepeatCount(-1);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kma
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                klm klmVar2 = klmVar;
                if (klmVar2.b(true) && klmVar2.k != 0) {
                    kmc kmcVar = kmc.this;
                    if (kmcVar.isVisible()) {
                        kmcVar.invalidateSelf();
                    }
                }
            }
        });
        if (klmVar.b(true) && klmVar.k != 0) {
            valueAnimator.start();
        }
        j(1.0f);
    }

    public final float c(int i) {
        float f = i;
        if (f >= 1000.0f && f <= 9000.0f) {
            return 1.0f;
        }
        return 0.0f;
    }

    public final float d() {
        return this.b.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(this.n)) {
            canvas.save();
            this.a.h(canvas, getBounds(), h(), l(), k());
            this.b.f = i();
            this.l.setStyle(Paint.Style.FILL);
            this.l.setAntiAlias(true);
            kmh kmhVar = this.b;
            klm klmVar = this.i;
            kmhVar.c = klmVar.c[0];
            int i = klmVar.g;
            if (i > 0) {
                if (!(this.a instanceof kml)) {
                    i = (int) ((i * ta.C(d(), 0.0f, 0.01f)) / 0.01f);
                }
                this.a.f(canvas, this.l, d(), 1.0f, this.i.d, this.m, i);
            } else {
                this.a.f(canvas, this.l, 0.0f, 1.0f, klmVar.d, this.m, 0);
            }
            this.a.e(canvas, this.l, this.b, this.m);
            this.a.d(canvas, this.l, this.i.c[0], this.m);
            canvas.restore();
        }
    }

    public final void e(float f) {
        this.b.e = f;
        invalidateSelf();
    }

    public final void f(float f) {
        this.b.b = f;
        invalidateSelf();
    }

    @Override // defpackage.kmg
    public final boolean g(boolean z, boolean z2, boolean z3) {
        Context context = this.h;
        boolean g = super.g(z, z2, z3);
        float r = knj.r(context.getContentResolver());
        if (r == 0.0f) {
            this.r = true;
        } else {
            this.r = false;
            this.q.e(50.0f / r);
        }
        return g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.a.a();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.a.b();
    }

    @Override // defpackage.kmg, android.graphics.drawable.Drawable
    public final /* bridge */ /* synthetic */ int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.t.d();
        f(getLevel() / 10000.0f);
    }

    @Override // android.graphics.drawable.Drawable
    protected final boolean onLevelChange(int i) {
        float f = i;
        if (this.r) {
            float c = c(i);
            this.t.d();
            f(f / 10000.0f);
            e(c);
        } else {
            zi ziVar = this.t;
            ziVar.h = d() * 10000.0f;
            ziVar.i = true;
            this.t.c(f);
        }
        return true;
    }
}
