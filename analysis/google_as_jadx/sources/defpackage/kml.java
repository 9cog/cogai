package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
/* compiled from: PG */
/* renamed from: kml  reason: default package */
/* loaded from: classes.dex */
public final class kml extends kmi {
    final Pair f;
    private float g;
    private float h;
    private float i;
    private float j;
    private float k;
    private int l;
    private boolean m;
    private boolean n;
    private float o;

    public kml(kmt kmtVar) {
        super(kmtVar);
        this.g = 300.0f;
        this.f = new Pair(new nhv((byte[]) null), new nhv((byte[]) null));
    }

    private final void j(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3, float f3, float f4, boolean z) {
        float m;
        boolean z2;
        Paint.Cap cap;
        int i4;
        float f5 = 1.0f - this.o;
        float m2 = kjt.m(f5, 1.0f, ta.C(f, 0.0f, 1.0f));
        float f6 = this.g;
        float f7 = m2 * f6;
        float m3 = kjt.m(f5, 1.0f, ta.C(f2, 0.0f, 1.0f)) * f6;
        float f8 = -f6;
        if (((kmt) this.a).b(this.n) && z && f3 > 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float C = m3 - ((int) ((i3 * (1.0f - ta.C(m, 0.99f, 1.0f))) / 0.01f));
        int C2 = (int) (f7 + ((int) ((i2 * ta.C(m2, 0.0f, 0.01f)) / 0.01f)));
        int i5 = (int) C;
        if (C2 <= i5) {
            float f9 = f8 / 2.0f;
            float f10 = this.i;
            float f11 = C2 + f10;
            float f12 = i5 - f10;
            float f13 = f10 + f10;
            paint.setColor(i);
            paint.setAntiAlias(true);
            paint.setStrokeWidth(this.h);
            ((nhv) this.f.first).f();
            ((nhv) this.f.second).f();
            ((nhv) this.f.first).i(f11 + f9);
            ((nhv) this.f.second).i(f9 + f12);
            if (f11 >= f12) {
                l(canvas, paint, (nhv) this.f.first, (nhv) this.f.second, f13, this.h);
                return;
            }
            paint.setStyle(Paint.Style.STROKE);
            if (this.m) {
                cap = Paint.Cap.ROUND;
            } else {
                cap = Paint.Cap.BUTT;
            }
            paint.setStrokeCap(cap);
            if (!z2) {
                canvas.drawLine(((float[]) ((nhv) this.f.first).a)[0], ((float[]) ((nhv) this.f.first).a)[1], ((float[]) ((nhv) this.f.second).a)[0], ((float[]) ((nhv) this.f.second).a)[1], paint);
            } else {
                PathMeasure pathMeasure = this.d;
                Path path = this.c;
                Pair pair = this.f;
                float f14 = this.g;
                float f15 = f11 / f14;
                float f16 = f12 / f14;
                if (this.n) {
                    i4 = ((kmt) this.a).h;
                } else {
                    i4 = ((kmt) this.a).i;
                }
                if (i4 != this.l) {
                    this.l = i4;
                    g();
                }
                path.rewind();
                float f17 = (-this.g) / 2.0f;
                boolean b = ((kmt) this.a).b(this.n);
                if (b) {
                    float f18 = this.g;
                    float f19 = this.k;
                    float f20 = f18 / f19;
                    float f21 = f4 / f20;
                    f17 -= f19 * f4;
                    float f22 = f20 / (f20 + 1.0f);
                    f16 = (f16 + f21) * f22;
                    f15 = (f15 + f21) * f22;
                }
                float length = f15 * pathMeasure.getLength();
                float length2 = f16 * pathMeasure.getLength();
                pathMeasure.getSegment(length, length2, path, true);
                nhv nhvVar = (nhv) pair.first;
                nhvVar.f();
                pathMeasure.getPosTan(length, (float[]) nhvVar.a, (float[]) nhvVar.b);
                nhv nhvVar2 = (nhv) pair.second;
                nhvVar2.f();
                pathMeasure.getPosTan(length2, (float[]) nhvVar2.a, (float[]) nhvVar2.b);
                this.e.reset();
                this.e.setTranslate(f17, 0.0f);
                nhvVar.i(f17);
                nhvVar2.i(f17);
                if (b) {
                    float f23 = this.j * f3;
                    this.e.postScale(1.0f, f23);
                    nhvVar.h(f23);
                    nhvVar2.h(f23);
                }
                path.transform(this.e);
                canvas.drawPath(this.c, paint);
            }
            if (!this.m && this.i > 0.0f) {
                if (f11 > 0.0f) {
                    k(canvas, paint, (nhv) this.f.first, f13, this.h);
                }
                if (f12 < this.g) {
                    k(canvas, paint, (nhv) this.f.second, f13, this.h);
                }
            }
        }
    }

    private final void k(Canvas canvas, Paint paint, nhv nhvVar, float f, float f2) {
        l(canvas, paint, nhvVar, null, f, f2);
    }

    private final void l(Canvas canvas, Paint paint, nhv nhvVar, nhv nhvVar2, float f, float f2) {
        float min = Math.min(f2, this.h);
        float f3 = (this.i * min) / this.h;
        float f4 = -f;
        float f5 = f / 2.0f;
        float min2 = Math.min(f5, f3);
        RectF rectF = new RectF(f4 / 2.0f, (-min) / 2.0f, f5, min / 2.0f);
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        if (nhvVar2 != null) {
            float[] fArr = (float[]) nhvVar2.a;
            canvas.translate(fArr[0], fArr[1]);
            canvas.rotate(i((float[]) nhvVar2.b));
            Path path = new Path();
            path.addRoundRect(rectF, min2, min2, Path.Direction.CCW);
            canvas.clipPath(path);
            canvas.rotate(-i((float[]) nhvVar2.b));
            float[] fArr2 = (float[]) nhvVar2.a;
            canvas.translate(-fArr2[0], -fArr2[1]);
        }
        float[] fArr3 = (float[]) nhvVar.a;
        canvas.translate(fArr3[0], fArr3[1]);
        canvas.rotate(i((float[]) nhvVar.b));
        canvas.drawRoundRect(rectF, min2, min2, paint);
        canvas.restore();
    }

    @Override // defpackage.kmi
    public final int a() {
        kmt kmtVar = (kmt) this.a;
        int i = kmtVar.a;
        int i2 = kmtVar.j;
        return i + i2 + i2;
    }

    @Override // defpackage.kmi
    public final int b() {
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bb, code lost:
        if (((defpackage.kmt) r8.a).f == 3) goto L15;
     */
    @Override // defpackage.kmi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Canvas canvas, Rect rect, float f, boolean z, boolean z2) {
        boolean z3;
        if (this.g != rect.width()) {
            this.g = rect.width();
            g();
        }
        float a = a();
        canvas.translate(rect.left + (rect.width() / 2.0f), rect.top + (rect.height() / 2.0f) + Math.max(0.0f, (rect.height() - a) / 2.0f));
        if (((kmt) this.a).o) {
            canvas.scale(-1.0f, 1.0f);
        }
        float f2 = this.g / 2.0f;
        float f3 = a / 2.0f;
        canvas.clipRect(-f2, -f3, f2, f3);
        kmt kmtVar = (kmt) this.a;
        float f4 = kmtVar.a;
        float f5 = f4 / 2.0f;
        float f6 = kmtVar.b;
        if (f5 <= f6) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.m = z3;
        this.h = f4 * f;
        this.i = Math.min(f5, f6) * f;
        kmt kmtVar2 = (kmt) this.a;
        this.j = kmtVar2.j * f;
        if (!z) {
            if (z2) {
                z2 = true;
            }
            f = 1.0f;
            this.o = f;
        }
        if ((z && kmtVar2.e == 2) || (z2 && kmtVar2.f == 1)) {
            canvas.scale(1.0f, -1.0f);
        }
        if (z || ((kmt) this.a).f != 3) {
            canvas.translate(0.0f, (((kmt) this.a).a * (1.0f - f)) / 2.0f);
        }
        if (z2) {
        }
        f = 1.0f;
        this.o = f;
    }

    @Override // defpackage.kmi
    public final void d(Canvas canvas, Paint paint, int i, int i2) {
        int f = kjt.f(i, i2);
        this.n = false;
        if (((kmt) this.a).p > 0 && f != 0) {
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(f);
            nhv nhvVar = new nhv(new float[]{(this.g / 2.0f) - (this.h / 2.0f), 0.0f}, new float[]{1.0f, 0.0f});
            float f2 = ((kmt) this.a).p;
            k(canvas, paint, nhvVar, f2, f2);
        }
    }

    @Override // defpackage.kmi
    public final void e(Canvas canvas, Paint paint, kmh kmhVar, int i) {
        int f = kjt.f(kmhVar.c, i);
        this.n = kmhVar.h;
        float f2 = kmhVar.a;
        float f3 = kmhVar.b;
        int i2 = kmhVar.d;
        j(canvas, paint, f2, f3, f, i2, i2, kmhVar.e, kmhVar.f, true);
    }

    @Override // defpackage.kmi
    public final void f(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3) {
        int f3 = kjt.f(i, i2);
        this.n = false;
        j(canvas, paint, f, f2, f3, i3, i3, 0.0f, 0.0f, false);
    }

    @Override // defpackage.kmi
    public final void g() {
        int i;
        this.b.rewind();
        if (((kmt) this.a).b(this.n)) {
            if (this.n) {
                i = ((kmt) this.a).h;
            } else {
                i = ((kmt) this.a).i;
            }
            float f = this.g;
            int i2 = (int) (f / i);
            this.k = f / i2;
            for (int i3 = 0; i3 <= i2; i3++) {
                int i4 = i3 + i3;
                float f2 = i4 + 1;
                this.b.cubicTo(i4 + 0.48f, 0.0f, f2 - 0.48f, 1.0f, f2, 1.0f);
                float f3 = i4 + 2;
                this.b.cubicTo(f2 + 0.48f, 1.0f, f3 - 0.48f, 0.0f, f3, 0.0f);
            }
            this.e.reset();
            this.e.setScale(this.k / 2.0f, -2.0f);
            this.e.postTranslate(0.0f, 1.0f);
            this.b.transform(this.e);
        } else {
            this.b.lineTo(this.g, 0.0f);
        }
        this.d.setPath(this.b, false);
    }
}
