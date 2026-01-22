package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
/* compiled from: PG */
/* renamed from: azw  reason: default package */
/* loaded from: classes.dex */
public final class azw extends Drawable implements Drawable.Callback, Animatable {
    private RectF A;
    private Matrix B;
    private Matrix C;
    private jbg D;
    public azj a;
    public final bfr b;
    public boolean c;
    public boolean d;
    public final ArrayList e;
    public bbz f;
    public String g;
    public String h;
    public boolean i;
    public boolean j;
    public bdm k;
    public boolean l;
    public boolean m;
    public int n;
    public int o;
    private final ValueAnimator.AnimatorUpdateListener p;
    private int q;
    private final Matrix r;
    private Bitmap s;
    private Canvas t;
    private Rect u;
    private RectF v;
    private Paint w;
    private Rect x;
    private Rect y;
    private RectF z;

    public azw() {
        bfr bfrVar = new bfr();
        this.b = bfrVar;
        this.c = true;
        this.d = false;
        this.n = 1;
        this.e = new ArrayList();
        azu azuVar = new azu(this);
        this.p = azuVar;
        this.j = true;
        this.q = 255;
        this.o = 1;
        this.l = false;
        this.r = new Matrix();
        this.m = false;
        bfrVar.addUpdateListener(azuVar);
    }

    private final boolean r() {
        if (!this.c && !this.d) {
            return false;
        }
        return true;
    }

    private static final void s(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public final float a() {
        return this.b.d();
    }

    public final float b() {
        return this.b.e();
    }

    public final float c() {
        return this.b.c();
    }

    public final float d() {
        return this.b.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ea, code lost:
        if (((android.view.ViewGroup) r4).getClipChildren() == false) goto L18;
     */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas) {
        if (this.l) {
            bdm bdmVar = this.k;
            if (this.a != null && bdmVar != null) {
                if (this.t == null) {
                    this.t = new Canvas();
                    this.A = new RectF();
                    this.B = new Matrix();
                    this.C = new Matrix();
                    this.u = new Rect();
                    this.v = new RectF();
                    this.w = new bai();
                    this.x = new Rect();
                    this.y = new Rect();
                    this.z = new RectF();
                }
                canvas.getMatrix(this.B);
                canvas.getClipBounds(this.u);
                Rect rect = this.u;
                this.v.set(rect.left, rect.top, rect.right, rect.bottom);
                this.B.mapRect(this.v);
                s(this.v, this.u);
                if (this.j) {
                    this.A.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
                } else {
                    bdmVar.c(this.A, null, false);
                }
                this.B.mapRect(this.A);
                Rect bounds = getBounds();
                RectF rectF = this.A;
                float width = bounds.width() / getIntrinsicWidth();
                float height = bounds.height() / getIntrinsicHeight();
                rectF.set(rectF.left * width, rectF.top * height, rectF.right * width, rectF.bottom * height);
                Drawable.Callback callback = getCallback();
                if (callback instanceof View) {
                    ViewParent parent = ((View) callback).getParent();
                    if (parent instanceof ViewGroup) {
                    }
                }
                this.A.intersect(this.u.left, this.u.top, this.u.right, this.u.bottom);
                int ceil = (int) Math.ceil(this.A.width());
                int ceil2 = (int) Math.ceil(this.A.height());
                if (ceil > 0 && ceil2 > 0) {
                    Bitmap bitmap = this.s;
                    if (bitmap != null && bitmap.getWidth() >= ceil && this.s.getHeight() >= ceil2) {
                        if (this.s.getWidth() > ceil || this.s.getHeight() > ceil2) {
                            Bitmap createBitmap = Bitmap.createBitmap(this.s, 0, 0, ceil, ceil2);
                            this.s = createBitmap;
                            this.t.setBitmap(createBitmap);
                            this.m = true;
                        }
                    } else {
                        Bitmap createBitmap2 = Bitmap.createBitmap(ceil, ceil2, Bitmap.Config.ARGB_8888);
                        this.s = createBitmap2;
                        this.t.setBitmap(createBitmap2);
                        this.m = true;
                    }
                    if (this.m) {
                        this.r.set(this.B);
                        this.r.preScale(width, height);
                        this.r.postTranslate(-this.A.left, -this.A.top);
                        this.s.eraseColor(0);
                        bdmVar.b(this.t, this.r, this.q);
                        this.B.invert(this.C);
                        this.C.mapRect(this.z, this.A);
                        s(this.z, this.y);
                    }
                    this.x.set(0, 0, ceil, ceil2);
                    canvas.drawBitmap(this.s, this.x, this.y, this.w);
                }
            }
        } else {
            bdm bdmVar2 = this.k;
            azj azjVar = this.a;
            if (bdmVar2 != null && azjVar != null) {
                this.r.reset();
                Rect bounds2 = getBounds();
                if (!bounds2.isEmpty()) {
                    this.r.preScale(bounds2.width() / azjVar.g.width(), bounds2.height() / azjVar.g.height());
                    this.r.preTranslate(bounds2.left, bounds2.top);
                }
                bdmVar2.b(canvas, this.r, this.q);
            }
        }
        this.m = false;
        ayz.a();
    }

    public final int e() {
        return this.b.getRepeatCount();
    }

    public final void f(final bce bceVar, final Object obj, final bga bgaVar) {
        bdm bdmVar = this.k;
        if (bdmVar == null) {
            this.e.add(new azv() { // from class: azq
                @Override // defpackage.azv
                public final void a() {
                    azw.this.f(bceVar, obj, bgaVar);
                }
            });
            return;
        }
        if (bceVar == bce.a) {
            bdmVar.a(obj, bgaVar);
        } else {
            bcf bcfVar = bceVar.b;
            if (bcfVar != null) {
                bcfVar.a(obj, bgaVar);
            } else {
                ArrayList arrayList = new ArrayList();
                this.k.e(bceVar, 0, arrayList, new bce(new String[0]));
                for (int i = 0; i < arrayList.size(); i++) {
                    ((bce) arrayList.get(i)).b.a(obj, bgaVar);
                }
                if (arrayList.isEmpty()) {
                    return;
                }
            }
        }
        invalidateSelf();
        if (obj == baa.E) {
            n(c());
        }
    }

    public final void g() {
        azj azjVar = this.a;
        if (azjVar == null) {
            return;
        }
        int i = bes.a;
        Rect rect = azjVar.g;
        bdm bdmVar = new bdm(this, new bdo(Collections.emptyList(), azjVar, "__container", -1L, 1, -1L, null, Collections.emptyList(), new bcs(null, null, null, null, null, null, null, null, null), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, Collections.emptyList(), 1, null, false, null, null), azjVar.f, azjVar);
        this.k = bdmVar;
        bdmVar.j = this.j;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.q;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        azj azjVar = this.a;
        if (azjVar == null) {
            return -1;
        }
        return azjVar.g.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        azj azjVar = this.a;
        if (azjVar == null) {
            return -1;
        }
        return azjVar.g.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h() {
        bfr bfrVar = this.b;
        if (bfrVar.k) {
            bfrVar.cancel();
            if (!isVisible()) {
                this.n = 1;
            }
        }
        this.a = null;
        this.k = null;
        this.f = null;
        bfr bfrVar2 = this.b;
        bfrVar2.j = null;
        bfrVar2.h = -2.14748365E9f;
        bfrVar2.i = 2.14748365E9f;
        invalidateSelf();
    }

    public final void i() {
        azj azjVar = this.a;
        if (azjVar == null) {
            return;
        }
        int i = this.o - 1;
        int i2 = azjVar.k;
        boolean z = false;
        if (i != 1 && (i == 2 || i2 > 4)) {
            z = true;
        }
        this.l = z;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (!this.m) {
            this.m = true;
            Drawable.Callback callback = getCallback();
            if (callback != null) {
                callback.invalidateDrawable(this);
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return p();
    }

    public final void j() {
        this.e.clear();
        bfr bfrVar = this.b;
        bfrVar.h();
        for (Animator.AnimatorPauseListener animatorPauseListener : bfrVar.b) {
            animatorPauseListener.onAnimationPause(bfrVar);
        }
        if (!isVisible()) {
            this.n = 1;
        }
    }

    public final void k() {
        float e;
        float a;
        if (this.k == null) {
            this.e.add(new azr(this, 0));
            return;
        }
        i();
        if (r() || e() == 0) {
            if (isVisible()) {
                bfr bfrVar = this.b;
                bfrVar.k = true;
                Set<Animator.AnimatorListener> set = bfrVar.a;
                boolean m = bfrVar.m();
                for (Animator.AnimatorListener animatorListener : set) {
                    animatorListener.onAnimationStart(bfrVar, m);
                }
                if (bfrVar.m()) {
                    e = bfrVar.d();
                } else {
                    e = bfrVar.e();
                }
                bfrVar.k((int) e);
                bfrVar.d = 0L;
                bfrVar.g = 0;
                bfrVar.g();
                this.n = 1;
            } else {
                this.n = 2;
            }
        }
        if (!r()) {
            if (d() < 0.0f) {
                a = b();
            } else {
                a = a();
            }
            m((int) a);
            this.b.f();
            if (!isVisible()) {
                this.n = 1;
            }
        }
    }

    public final void l() {
        float a;
        if (this.k == null) {
            this.e.add(new azr(this, 1));
            return;
        }
        i();
        if (r() || e() == 0) {
            if (isVisible()) {
                bfr bfrVar = this.b;
                bfrVar.k = true;
                bfrVar.g();
                bfrVar.d = 0L;
                if (bfrVar.m() && bfrVar.f == bfrVar.e()) {
                    bfrVar.k(bfrVar.d());
                } else if (!bfrVar.m() && bfrVar.f == bfrVar.d()) {
                    bfrVar.k(bfrVar.e());
                }
                for (Animator.AnimatorPauseListener animatorPauseListener : bfrVar.b) {
                    animatorPauseListener.onAnimationResume(bfrVar);
                }
                this.n = 1;
            } else {
                this.n = 3;
            }
        }
        if (!r()) {
            if (d() < 0.0f) {
                a = b();
            } else {
                a = a();
            }
            m((int) a);
            this.b.f();
            if (!isVisible()) {
                this.n = 1;
            }
        }
    }

    public final void m(final int i) {
        if (this.a == null) {
            this.e.add(new azv() { // from class: azt
                @Override // defpackage.azv
                public final void a() {
                    azw.this.m(i);
                }
            });
        } else {
            this.b.k(i);
        }
    }

    public final void n(final float f) {
        azj azjVar = this.a;
        if (azjVar == null) {
            this.e.add(new azv() { // from class: azs
                @Override // defpackage.azv
                public final void a() {
                    azw.this.n(f);
                }
            });
            return;
        }
        bfr bfrVar = this.b;
        float f2 = azjVar.h;
        float f3 = azjVar.i;
        PointF pointF = bfs.a;
        bfrVar.k(f2 + (f * (f3 - f2)));
        ayz.a();
    }

    public final void o(int i) {
        this.b.setRepeatCount(i);
    }

    public final boolean p() {
        bfr bfrVar = this.b;
        if (bfrVar == null) {
            return false;
        }
        return bfrVar.k;
    }

    public final jbg q() {
        if (getCallback() == null) {
            return null;
        }
        if (this.D == null) {
            jbg jbgVar = new jbg(getCallback());
            this.D = jbgVar;
            String str = this.h;
            if (str != null) {
                jbgVar.d = str;
            }
        }
        return this.D;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.q = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        bfq.a("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean isVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            int i = this.n;
            if (i == 2) {
                k();
            } else if (i == 3) {
                l();
            }
        } else if (this.b.k) {
            j();
            this.n = 3;
        } else if (isVisible) {
            this.n = 1;
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        k();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.e.clear();
        this.b.f();
        if (!isVisible()) {
            this.n = 1;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }
}
