package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.StateSet;
import j$.util.Objects;
import java.util.BitSet;
/* compiled from: PG */
/* renamed from: knm  reason: default package */
/* loaded from: classes.dex */
public class knm extends Drawable implements koa {
    private static final Paint j;
    private static final knl[] k;
    private zk A;
    private float[] B;
    private final nzf C;
    private final pac D;
    private final pac E;
    public knk a;
    public final kny[] b;
    public final kny[] c;
    public final BitSet d;
    public boolean e;
    public boolean f;
    public int g;
    public float[] h;
    zi[] i;
    private final Matrix l;
    private final Path m;
    private final Path n;
    private final RectF o;
    private final RectF p;
    private final Region q;
    private final Region r;
    private final Paint s;
    private final Paint t;
    private final knt u;
    private PorterDuffColorFilter v;
    private PorterDuffColorFilter w;
    private final RectF x;
    private boolean y;
    private knr z;

    static {
        knq knqVar = new knq();
        int i = 0;
        knj h = knj.h(0);
        knqVar.d(h);
        knqVar.e(h);
        knqVar.c(h);
        knqVar.b(h);
        knqVar.a(0.0f);
        Paint paint = new Paint(1);
        j = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        k = new knl[4];
        while (true) {
            knl[] knlVarArr = k;
            int length = knlVarArr.length;
            if (i < 4) {
                knlVarArr[i] = new knl(i);
                i++;
            } else {
                return;
            }
        }
    }

    public knm() {
        this(new knr());
    }

    private final void A(int[] iArr, boolean z) {
        boolean z2;
        boolean z3;
        RectF h = h();
        if (this.a.w != null && !h.isEmpty()) {
            if (this.A == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z4 = z | z2;
            if (this.h == null) {
                this.h = new float[4];
            }
            nls nlsVar = this.a.w;
            int a = nlsVar.a(iArr);
            if (a < 0) {
                a = nlsVar.a(StateSet.WILD_CARD);
            }
            knr knrVar = ((knr[]) nlsVar.b)[a];
            for (int i = 0; i < 4; i++) {
                float a2 = knt.a(i, knrVar).a(h);
                if (z4) {
                    this.h[i] = a2;
                    z3 = true;
                } else {
                    z3 = false;
                }
                zi ziVar = this.i[i];
                if (ziVar != null) {
                    ziVar.c(a2);
                    if (z3) {
                        this.i[i].d();
                    }
                }
            }
            if (z4) {
                invalidateSelf();
            }
        }
    }

    private final boolean B() {
        if ((this.a.v == Paint.Style.FILL_AND_STROKE || this.a.v == Paint.Style.STROKE) && this.t.getStrokeWidth() > 0.0f) {
            return true;
        }
        return false;
    }

    private final boolean C(int[] iArr) {
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        boolean z = false;
        if (this.a.d != null && color2 != (colorForState2 = this.a.d.getColorForState(iArr, (color2 = this.s.getColor())))) {
            this.s.setColor(colorForState2);
            z = true;
        }
        if (this.a.e != null && color != (colorForState = this.a.e.getColorForState(iArr, (color = this.t.getColor())))) {
            this.t.setColor(colorForState);
            return true;
        }
        return z;
    }

    private final boolean D() {
        PorterDuffColorFilter porterDuffColorFilter = this.v;
        PorterDuffColorFilter porterDuffColorFilter2 = this.w;
        knk knkVar = this.a;
        this.v = w(knkVar.g, knkVar.h, this.s, true);
        knk knkVar2 = this.a;
        ColorStateList colorStateList = knkVar2.f;
        this.w = w(null, knkVar2.h, this.t, false);
        boolean z = this.a.u;
        if (!Objects.equals(porterDuffColorFilter, this.v) || !Objects.equals(porterDuffColorFilter2, this.w)) {
            return true;
        }
        return false;
    }

    private static final float E(RectF rectF, knr knrVar, float[] fArr) {
        if (fArr == null) {
            if (knrVar.g(rectF)) {
                return knrVar.b.a(rectF);
            }
            return -1.0f;
        } else if (kjt.n(fArr) && knrVar.f()) {
            return fArr[0];
        } else {
            return -1.0f;
        }
    }

    private static int v(int i, int i2) {
        return (i * (i2 + (i2 >>> 7))) >>> 8;
    }

    private final PorterDuffColorFilter w(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        if (colorStateList != null && mode != null) {
            int colorForState = colorStateList.getColorForState(getState(), 0);
            if (z) {
                colorForState = g(colorForState);
            }
            this.g = colorForState;
            return new PorterDuffColorFilter(colorForState, mode);
        }
        if (z) {
            int color = paint.getColor();
            int g = g(color);
            this.g = g;
            if (g != color) {
                return new PorterDuffColorFilter(g, PorterDuff.Mode.SRC_IN);
            }
        }
        return null;
    }

    private final RectF x() {
        this.p.set(h());
        RectF rectF = this.p;
        float b = b();
        rectF.inset(b, b);
        return this.p;
    }

    private final void y(RectF rectF, Path path) {
        knk knkVar = this.a;
        this.u.b(knkVar.a, this.h, knkVar.k, rectF, this.D, path);
        if (this.a.j != 1.0f) {
            this.l.reset();
            Matrix matrix = this.l;
            float f = this.a.j;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.l);
        }
        path.computeBounds(this.x, true);
    }

    private final void z(Canvas canvas, Paint paint, Path path, knr knrVar, float[] fArr, RectF rectF) {
        float E = E(rectF, knrVar, fArr);
        if (E >= 0.0f) {
            float f = E * this.a.k;
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        canvas.drawPath(path, paint);
    }

    public final float a() {
        return this.a.o;
    }

    public final float b() {
        if (B()) {
            return this.t.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    @Override // defpackage.koa
    public final void c(knr knrVar) {
        knk knkVar = this.a;
        knkVar.a = knrVar;
        knkVar.w = null;
        this.h = null;
        this.B = null;
        invalidateSelf();
    }

    public final float d() {
        float[] fArr = this.h;
        if (fArr != null) {
            return fArr[3];
        }
        return this.a.a.b.a(h());
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.s.setColorFilter(this.v);
        int alpha = this.s.getAlpha();
        this.s.setAlpha(v(alpha, this.a.m));
        this.t.setColorFilter(this.w);
        this.t.setStrokeWidth(this.a.l);
        int alpha2 = this.t.getAlpha();
        this.t.setAlpha(v(alpha2, this.a.m));
        if (this.a.v == Paint.Style.FILL_AND_STROKE || this.a.v == Paint.Style.FILL) {
            if (this.e) {
                y(h(), this.m);
                this.e = false;
            }
            knk knkVar = this.a;
            int i = knkVar.q;
            if (knkVar.r > 0 && !s()) {
                this.m.isConvex();
            }
            z(canvas, this.s, this.m, this.a.a, this.h, h());
        }
        if (B()) {
            if (this.f) {
                knr i2 = i();
                pac pacVar = this.E;
                knq knqVar = new knq(i2);
                knqVar.a = pacVar.e(i2.b);
                knqVar.b = pacVar.e(i2.c);
                knqVar.d = pacVar.e(i2.e);
                knqVar.c = pacVar.e(i2.d);
                this.z = new knr(knqVar);
                if (this.h == null) {
                    this.B = null;
                } else {
                    if (this.B == null) {
                        this.B = new float[4];
                    }
                    float b = b();
                    int i3 = 0;
                    while (true) {
                        float[] fArr = this.h;
                        int length = fArr.length;
                        if (i3 >= 4) {
                            break;
                        }
                        this.B[i3] = Math.max(0.0f, fArr[i3] - b);
                        i3++;
                    }
                }
                this.u.b(this.z, this.B, this.a.k, x(), null, this.n);
                this.f = false;
            }
            z(canvas, this.t, this.n, this.z, this.B, x());
        }
        this.s.setAlpha(alpha);
        this.t.setAlpha(alpha2);
    }

    public final float e() {
        float[] fArr = this.h;
        if (fArr != null) {
            return fArr[0];
        }
        return this.a.a.c.a(h());
    }

    public final float f() {
        float a = a();
        float f = this.a.p;
        return a + 0.0f;
    }

    protected final int g(int i) {
        float f = f();
        knk knkVar = this.a;
        float f2 = f + knkVar.n;
        kju kjuVar = knkVar.b;
        if (kjuVar != null) {
            return kjuVar.a(i, f2);
        }
        return i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.a.m;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        int i = this.a.q;
        RectF h = h();
        if (h.isEmpty()) {
            return;
        }
        float E = E(h, this.a.a, this.h);
        if (E >= 0.0f) {
            outline.setRoundRect(getBounds(), E * this.a.k);
            return;
        }
        if (this.e) {
            y(h, this.m);
            this.e = false;
        }
        kjt.a(outline, this.m);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.a.i;
        if (rect2 != null) {
            rect.set(rect2);
            return true;
        }
        return super.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        this.q.set(getBounds());
        y(h(), this.m);
        this.r.setPath(this.m, this.q);
        this.q.op(this.r, Region.Op.DIFFERENCE);
        return this.q;
    }

    public final RectF h() {
        this.o.set(getBounds());
        return this.o;
    }

    public final knr i() {
        return this.a.a;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.e = true;
        this.f = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.a.g;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        knk knkVar = this.a;
        ColorStateList colorStateList2 = knkVar.f;
        ColorStateList colorStateList3 = knkVar.e;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.a.d;
        if (colorStateList4 != null && colorStateList4.isStateful()) {
            return true;
        }
        nls nlsVar = this.a.w;
        if (nlsVar != null && nlsVar.a > 1) {
            return true;
        }
        return false;
    }

    public final void j(Context context) {
        this.a.b = new kju(context);
        r();
    }

    public final void k(zk zkVar) {
        if (this.A != zkVar) {
            this.A = zkVar;
            int i = 0;
            while (true) {
                zi[] ziVarArr = this.i;
                int length = ziVarArr.length;
                if (i < 4) {
                    if (ziVarArr[i] == null) {
                        ziVarArr[i] = new zi(this, k[i]);
                    }
                    zi ziVar = this.i[i];
                    zk zkVar2 = new zk();
                    zkVar2.c((float) zkVar.b);
                    double d = zkVar.a;
                    zkVar2.e((float) (d * d));
                    ziVar.r = zkVar2;
                    i++;
                } else {
                    A(getState(), true);
                    invalidateSelf();
                    return;
                }
            }
        }
    }

    public final void l(float f) {
        knk knkVar = this.a;
        if (knkVar.o != f) {
            knkVar.o = f;
            r();
        }
    }

    public final void m(ColorStateList colorStateList) {
        knk knkVar = this.a;
        if (knkVar.d != colorStateList) {
            knkVar.d = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.a = new knk(this.a);
        return this;
    }

    public final void n(float f) {
        knk knkVar = this.a;
        if (knkVar.k != f) {
            knkVar.k = f;
            this.e = true;
            this.f = true;
            invalidateSelf();
        }
    }

    public final void o(float f, ColorStateList colorStateList) {
        q(f);
        p(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    protected final void onBoundsChange(Rect rect) {
        this.e = true;
        this.f = true;
        super.onBoundsChange(rect);
        if (this.a.w != null && !rect.isEmpty()) {
            A(getState(), this.y);
        }
        this.y = rect.isEmpty();
    }

    @Override // android.graphics.drawable.Drawable
    protected final boolean onStateChange(int[] iArr) {
        boolean z = false;
        if (this.a.w != null) {
            A(iArr, false);
        }
        boolean C = C(iArr);
        boolean D = D();
        if (C || D) {
            z = true;
        }
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    public final void p(ColorStateList colorStateList) {
        knk knkVar = this.a;
        if (knkVar.e != colorStateList) {
            knkVar.e = colorStateList;
            onStateChange(getState());
        }
    }

    public final void q(float f) {
        this.a.l = f;
        invalidateSelf();
    }

    public final void r() {
        float f = f();
        this.a.r = (int) Math.ceil(0.75f * f);
        this.a.s = (int) Math.ceil(f * 0.25f);
        D();
        super.invalidateSelf();
    }

    public final boolean s() {
        if (this.a.a.g(h())) {
            return true;
        }
        float[] fArr = this.h;
        if (fArr == null || !kjt.n(fArr)) {
            return false;
        }
        if (this.a.a.f()) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        knk knkVar = this.a;
        if (knkVar.m != i) {
            knkVar.m = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.c = colorFilter;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.a.g = colorStateList;
        D();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        knk knkVar = this.a;
        if (knkVar.h != mode) {
            knkVar.h = mode;
            D();
            super.invalidateSelf();
        }
    }

    public final void t() {
        this.C.e(-12303292);
        this.a.u = false;
        super.invalidateSelf();
    }

    public final void u(nls nlsVar) {
        knk knkVar = this.a;
        if (knkVar.w != nlsVar) {
            knkVar.w = nlsVar;
            A(getState(), true);
            invalidateSelf();
        }
    }

    public knm(Context context, AttributeSet attributeSet, int i, int i2) {
        this(new knr(knr.c(context, attributeSet, i, i2)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public knm(knk knkVar) {
        knt kntVar;
        this.E = new pac(this, null);
        this.b = new kny[4];
        this.c = new kny[4];
        this.d = new BitSet(8);
        this.l = new Matrix();
        this.m = new Path();
        this.n = new Path();
        this.o = new RectF();
        this.p = new RectF();
        this.q = new Region();
        this.r = new Region();
        Paint paint = new Paint(1);
        this.s = paint;
        Paint paint2 = new Paint(1);
        this.t = paint2;
        this.C = new nzf();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            kntVar = kns.a;
        } else {
            kntVar = new knt();
        }
        this.u = kntVar;
        this.x = new RectF();
        this.y = true;
        this.i = new zi[4];
        this.a = knkVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        D();
        C(getState());
        this.D = new pac(this, null);
    }

    public knm(knr knrVar) {
        this(new knk(knrVar));
    }
}
