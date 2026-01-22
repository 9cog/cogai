package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: kln  reason: default package */
/* loaded from: classes.dex */
public final class kln extends kmi {
    private float f;
    private float g;
    private float h;
    private float i;
    private float j;
    private float k;
    private int l;
    private float m;
    private boolean n;
    private boolean o;
    private float p;
    private final RectF q;
    private final Pair r;

    public kln(kly klyVar) {
        super(klyVar);
        this.q = new RectF();
        this.r = new Pair(new nhv((byte[]) null), new nhv((byte[]) null));
    }

    private final int j() {
        kly klyVar = (kly) this.a;
        int i = klyVar.n;
        int i2 = klyVar.o;
        return i + i2 + i2;
    }

    private final void k(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3, float f3, float f4, boolean z) {
        float f5;
        Paint.Cap cap;
        int i4;
        PathMeasure pathMeasure;
        float f6;
        if (f2 >= f) {
            f5 = f2 - f;
        } else {
            f5 = (f2 + 1.0f) - f;
        }
        float f7 = f % 1.0f;
        if (f7 < 0.0f) {
            f7 += 1.0f;
        }
        float f8 = f7;
        if (this.p < 1.0f) {
            float f9 = f8 + f5;
            if (f9 > 1.0f) {
                k(canvas, paint, f8, 1.0f, i, i2, 0, f3, f4, z);
                k(canvas, paint, 1.0f, f9, i, 0, i3, f3, f4, z);
                return;
            }
        }
        float degrees = (float) Math.toDegrees(this.g / this.i);
        float f10 = (-0.99f) + f5;
        if (f10 >= 0.0f) {
            float f11 = ((f10 * degrees) / 180.0f) / 0.01f;
            f5 += f11;
            if (!z) {
                f8 -= f11 / 2.0f;
            }
        }
        float f12 = this.p;
        float m = kjt.m(1.0f - f12, 1.0f, f8);
        float m2 = kjt.m(0.0f, f12, f5);
        float degrees2 = (float) Math.toDegrees(i2 / this.i);
        float degrees3 = ((m2 * 360.0f) - degrees2) - ((float) Math.toDegrees(i3 / this.i));
        if (degrees3 > 0.0f) {
            boolean z2 = false;
            if (((kly) this.a).b(this.o) && z && f3 > 0.0f) {
                z2 = true;
            }
            float f13 = (m * 360.0f) + degrees2;
            paint.setAntiAlias(true);
            paint.setColor(i);
            paint.setStrokeWidth(this.f);
            float f14 = this.g;
            float f15 = f14 + f14;
            float f16 = degrees + degrees;
            if (degrees3 < f16) {
                float f17 = degrees3 / f16;
                float f18 = f13 + (degrees * f17);
                nhv nhvVar = new nhv((byte[]) null);
                if (!z2) {
                    nhvVar.g(f18 + 90.0f);
                    nhvVar.d(-this.i);
                } else {
                    float length = ((f18 / 360.0f) * this.d.getLength()) / 2.0f;
                    float f19 = this.h * f3;
                    float f20 = this.i;
                    if (f20 != this.m || f19 != this.k) {
                        this.k = f19;
                        this.m = f20;
                        g();
                    }
                    this.d.getPosTan(length, (float[]) nhvVar.a, (float[]) nhvVar.b);
                }
                paint.setStyle(Paint.Style.FILL);
                m(canvas, paint, nhvVar, f15, this.f, f17);
                return;
            }
            paint.setStyle(Paint.Style.STROKE);
            if (this.n) {
                cap = Paint.Cap.ROUND;
            } else {
                cap = Paint.Cap.BUTT;
            }
            paint.setStrokeCap(cap);
            float f21 = degrees + f13;
            float f22 = degrees3 - f16;
            ((nhv) this.r.first).f();
            ((nhv) this.r.second).f();
            if (!z2) {
                ((nhv) this.r.first).g(f21 + 90.0f);
                ((nhv) this.r.first).d(-this.i);
                ((nhv) this.r.second).g(f21 + f22 + 90.0f);
                ((nhv) this.r.second).d(-this.i);
                RectF rectF = this.q;
                float f23 = this.i;
                float f24 = -f23;
                rectF.set(f24, f24, f23, f23);
                canvas.drawArc(this.q, f21, f22, false, paint);
            } else {
                PathMeasure pathMeasure2 = this.d;
                Path path = this.c;
                Pair pair = this.r;
                float f25 = f21 / 360.0f;
                float f26 = f22 / 360.0f;
                float f27 = this.h * f3;
                if (this.o) {
                    i4 = ((kly) this.a).h;
                } else {
                    i4 = ((kly) this.a).i;
                }
                float f28 = this.i;
                if (f28 != this.m || f27 != this.k || i4 != this.l) {
                    this.k = f27;
                    this.l = i4;
                    this.m = f28;
                    g();
                }
                path.rewind();
                float C = ta.C(f26, 0.0f, 1.0f);
                if (((kly) this.a).b(this.o)) {
                    pathMeasure = pathMeasure2;
                    float f29 = f4 / ((float) ((this.i * 6.283185307179586d) / this.j));
                    f25 += f29;
                    f6 = -(f29 * 360.0f);
                } else {
                    pathMeasure = pathMeasure2;
                    f6 = 0.0f;
                }
                float f30 = f25 % 1.0f;
                float length2 = (pathMeasure.getLength() * f30) / 2.0f;
                float length3 = ((f30 + C) * pathMeasure.getLength()) / 2.0f;
                PathMeasure pathMeasure3 = pathMeasure;
                pathMeasure3.getSegment(length2, length3, path, true);
                nhv nhvVar2 = (nhv) pair.first;
                nhvVar2.f();
                pathMeasure3.getPosTan(length2, (float[]) nhvVar2.a, (float[]) nhvVar2.b);
                nhv nhvVar3 = (nhv) pair.second;
                nhvVar3.f();
                pathMeasure3.getPosTan(length3, (float[]) nhvVar3.a, (float[]) nhvVar3.b);
                this.e.reset();
                this.e.setRotate(f6);
                nhvVar2.g(f6);
                nhvVar3.g(f6);
                path.transform(this.e);
                canvas.drawPath(this.c, paint);
            }
            if (!this.n && this.g > 0.0f) {
                paint.setStyle(Paint.Style.FILL);
                l(canvas, paint, (nhv) this.r.first, f15, this.f);
                l(canvas, paint, (nhv) this.r.second, f15, this.f);
            }
        }
    }

    private final void l(Canvas canvas, Paint paint, nhv nhvVar, float f, float f2) {
        m(canvas, paint, nhvVar, f, f2, 1.0f);
    }

    private final void m(Canvas canvas, Paint paint, nhv nhvVar, float f, float f2, float f3) {
        float min = Math.min(f2, this.f);
        float f4 = (this.g * min) / this.f;
        float f5 = -f;
        float f6 = f / 2.0f;
        float min2 = Math.min(f6, f4);
        RectF rectF = new RectF(f5 / 2.0f, (-min) / 2.0f, f6, min / 2.0f);
        canvas.save();
        float[] fArr = (float[]) nhvVar.a;
        canvas.translate(fArr[0], fArr[1]);
        canvas.rotate(i((float[]) nhvVar.b));
        canvas.scale(f3, f3);
        canvas.drawRoundRect(rectF, min2, min2, paint);
        canvas.restore();
    }

    @Override // defpackage.kmi
    public final int a() {
        return j();
    }

    @Override // defpackage.kmi
    public final int b() {
        return j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ac, code lost:
        if (r9.f == 2) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b7, code lost:
        if (r9.f == 3) goto L12;
     */
    @Override // defpackage.kmi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Canvas canvas, Rect rect, float f, boolean z, boolean z2) {
        boolean z3;
        kly klyVar = (kly) this.a;
        float f2 = (klyVar.n / 2.0f) + klyVar.o;
        float width = rect.width() / j();
        float height = rect.height() / j();
        canvas.translate((f2 * width) + rect.left, (f2 * height) + rect.top);
        canvas.rotate(-90.0f);
        canvas.scale(width, height);
        if (((kly) this.a).p != 0) {
            canvas.scale(1.0f, -1.0f);
        }
        float f3 = -f2;
        canvas.clipRect(f3, f3, f2, f2);
        kly klyVar2 = (kly) this.a;
        float f4 = klyVar2.a;
        float f5 = f4 / 2.0f;
        float f6 = klyVar2.b;
        boolean z4 = true;
        if (f5 <= f6) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.n = z3;
        this.f = f4 * f;
        this.g = Math.min(f5, f6) * f;
        kly klyVar3 = (kly) this.a;
        this.h = klyVar3.j * f;
        int i = klyVar3.n;
        int i2 = klyVar3.a;
        float f7 = (i - i2) / 2.0f;
        this.i = f7;
        if (!z) {
            if (z2) {
                z2 = true;
            }
            f = 1.0f;
            this.p = f;
        }
        float f8 = ((1.0f - f) * i2) / 2.0f;
        if ((z && klyVar3.e == 2) || (z2 && klyVar3.f == 1)) {
            this.i = f7 + f8;
        } else {
            if (z && klyVar3.e == 1) {
                z4 = z2;
            } else if (z2) {
            }
            this.i = f7 - f8;
            z2 = z4;
        }
        if (z2) {
        }
        f = 1.0f;
        this.p = f;
    }

    @Override // defpackage.kmi
    public final void e(Canvas canvas, Paint paint, kmh kmhVar, int i) {
        int f = kjt.f(kmhVar.c, i);
        canvas.save();
        canvas.rotate(kmhVar.g);
        this.o = kmhVar.h;
        float f2 = kmhVar.a;
        float f3 = kmhVar.b;
        int i2 = kmhVar.d;
        k(canvas, paint, f2, f3, f, i2, i2, kmhVar.e, kmhVar.f, true);
        canvas.restore();
    }

    @Override // defpackage.kmi
    public final void f(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3) {
        int f3 = kjt.f(i, i2);
        this.o = false;
        k(canvas, paint, f, f2, f3, i3, i3, 0.0f, 0.0f, false);
    }

    @Override // defpackage.kmi
    public final void g() {
        int i;
        this.b.rewind();
        this.b.moveTo(1.0f, 0.0f);
        for (int i2 = 0; i2 < 2; i2++) {
            this.b.cubicTo(1.0f, 0.5522848f, 0.5522848f, 1.0f, 0.0f, 1.0f);
            this.b.cubicTo(-0.5522848f, 1.0f, -1.0f, 0.5522848f, -1.0f, 0.0f);
            this.b.cubicTo(-1.0f, -0.5522848f, -0.5522848f, -1.0f, 0.0f, -1.0f);
            this.b.cubicTo(0.5522848f, -1.0f, 1.0f, -0.5522848f, 1.0f, 0.0f);
        }
        this.e.reset();
        Matrix matrix = this.e;
        float f = this.i;
        matrix.setScale(f, f);
        this.b.transform(this.e);
        if (((kly) this.a).b(this.o)) {
            this.d.setPath(this.b, false);
            PathMeasure pathMeasure = this.d;
            Path path = this.b;
            float f2 = this.k;
            path.rewind();
            float length = pathMeasure.getLength();
            if (this.o) {
                i = ((kly) this.a).h;
            } else {
                i = ((kly) this.a).i;
            }
            int max = Math.max(3, (int) ((length / i) / 2.0f));
            int i3 = max + max;
            this.j = length / i3;
            ArrayList arrayList = new ArrayList();
            for (int i4 = 0; i4 < i3; i4++) {
                nhv nhvVar = new nhv((byte[]) null);
                float f3 = i4;
                pathMeasure.getPosTan(this.j * f3, (float[]) nhvVar.a, (float[]) nhvVar.b);
                nhv nhvVar2 = new nhv((byte[]) null);
                float f4 = this.j;
                pathMeasure.getPosTan((f3 * f4) + (f4 / 2.0f), (float[]) nhvVar2.a, (float[]) nhvVar2.b);
                arrayList.add(nhvVar);
                nhvVar2.d(f2 + f2);
                arrayList.add(nhvVar2);
            }
            arrayList.add((nhv) arrayList.get(0));
            nhv nhvVar3 = (nhv) arrayList.get(0);
            float[] fArr = (float[]) nhvVar3.a;
            path.moveTo(fArr[0], fArr[1]);
            int i5 = 1;
            while (i5 < arrayList.size()) {
                nhv nhvVar4 = (nhv) arrayList.get(i5);
                nhv nhvVar5 = new nhv(nhvVar3);
                nhv nhvVar6 = new nhv(nhvVar4);
                float f5 = (this.j / 2.0f) * 0.48f;
                nhvVar5.e(f5);
                nhvVar6.e(-f5);
                float[] fArr2 = (float[]) nhvVar5.a;
                float f6 = fArr2[0];
                float f7 = fArr2[1];
                float[] fArr3 = (float[]) nhvVar6.a;
                float f8 = fArr3[0];
                float f9 = fArr3[1];
                float[] fArr4 = (float[]) nhvVar4.a;
                path.cubicTo(f6, f7, f8, f9, fArr4[0], fArr4[1]);
                i5++;
                nhvVar3 = nhvVar4;
            }
        }
        this.d.setPath(this.b, false);
    }

    @Override // defpackage.kmi
    public final void d(Canvas canvas, Paint paint, int i, int i2) {
    }
}
