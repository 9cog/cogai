package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Shader;
/* compiled from: PG */
/* renamed from: ald  reason: default package */
/* loaded from: classes.dex */
final class ald {
    public static final Matrix a = new Matrix();
    Paint b;
    Paint c;
    final alb d;
    float e;
    float f;
    float g;
    float h;
    int i;
    String j;
    Boolean k;
    final pt l;
    private final Path m;
    private final Path n;
    private final Matrix o;
    private PathMeasure p;
    private int q;

    public ald() {
        this.o = new Matrix();
        this.e = 0.0f;
        this.f = 0.0f;
        this.g = 0.0f;
        this.h = 0.0f;
        this.i = 255;
        this.j = null;
        this.k = null;
        this.l = new pt();
        this.d = new alb();
        this.m = new Path();
        this.n = new Path();
    }

    public final void a(alb albVar, Matrix matrix, Canvas canvas, int i, int i2) {
        float f;
        Path.FillType fillType;
        Path.FillType fillType2;
        albVar.a.set(matrix);
        albVar.a.preConcat(albVar.j);
        canvas.save();
        for (int i3 = 0; i3 < albVar.b.size(); i3++) {
            wr wrVar = (wr) albVar.b.get(i3);
            if (wrVar instanceof alb) {
                a((alb) wrVar, albVar.a, canvas, i, i2);
            } else if (wrVar instanceof alc) {
                alc alcVar = (alc) wrVar;
                float f2 = i / this.g;
                float f3 = i2 / this.h;
                float min = Math.min(f2, f3);
                Matrix matrix2 = albVar.a;
                this.o.set(matrix2);
                this.o.postScale(f2, f3);
                float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                matrix2.mapVectors(fArr);
                float f4 = fArr[0];
                float f5 = fArr[1];
                float f6 = fArr[2];
                float f7 = f4 * fArr[3];
                float f8 = f5 * f6;
                float max = Math.max((float) Math.hypot(fArr[0], fArr[1]), (float) Math.hypot(fArr[2], fArr[3]));
                if (max > 0.0f) {
                    f = Math.abs(f7 - f8) / max;
                } else {
                    f = 0.0f;
                }
                if (f != 0.0f) {
                    Path path = this.m;
                    path.reset();
                    un[] unVarArr = alcVar.m;
                    if (unVarArr != null) {
                        ta.M(unVarArr, path);
                    }
                    Path path2 = this.m;
                    this.n.reset();
                    if (alcVar.x()) {
                        Path path3 = this.n;
                        if (alcVar.o == 0) {
                            fillType2 = Path.FillType.WINDING;
                        } else {
                            fillType2 = Path.FillType.EVEN_ODD;
                        }
                        path3.setFillType(fillType2);
                        this.n.addPath(path2, this.o);
                        canvas.clipPath(this.n);
                    } else {
                        ala alaVar = (ala) alcVar;
                        float f9 = alaVar.g;
                        if (f9 != 0.0f || alaVar.h != 1.0f) {
                            float f10 = alaVar.i;
                            float f11 = (f9 + f10) % 1.0f;
                            float f12 = (alaVar.h + f10) % 1.0f;
                            if (this.p == null) {
                                this.p = new PathMeasure();
                            }
                            this.p.setPath(this.m, false);
                            float length = this.p.getLength();
                            float f13 = f11 * length;
                            float f14 = f12 * length;
                            path2.reset();
                            if (f13 > f14) {
                                this.p.getSegment(f13, length, path2, true);
                                this.p.getSegment(0.0f, f14, path2, true);
                            } else {
                                this.p.getSegment(f13, f14, path2, true);
                            }
                            path2.rLineTo(0.0f, 0.0f);
                        }
                        this.n.addPath(path2, this.o);
                        if (alaVar.d.d()) {
                            ud udVar = alaVar.d;
                            if (this.c == null) {
                                Paint paint = new Paint(1);
                                this.c = paint;
                                paint.setStyle(Paint.Style.FILL);
                            }
                            Paint paint2 = this.c;
                            if (udVar.a()) {
                                Shader shader = (Shader) udVar.b;
                                shader.setLocalMatrix(this.o);
                                paint2.setShader(shader);
                                paint2.setAlpha(Math.round(alaVar.f * 255.0f));
                            } else {
                                paint2.setShader(null);
                                paint2.setAlpha(255);
                                paint2.setColor(alg.a(udVar.a, alaVar.f));
                            }
                            paint2.setColorFilter(null);
                            Path path4 = this.n;
                            if (alaVar.o == 0) {
                                fillType = Path.FillType.WINDING;
                            } else {
                                fillType = Path.FillType.EVEN_ODD;
                            }
                            path4.setFillType(fillType);
                            canvas.drawPath(this.n, paint2);
                        }
                        if (alaVar.b.d()) {
                            ud udVar2 = alaVar.b;
                            if (this.b == null) {
                                Paint paint3 = new Paint(1);
                                this.b = paint3;
                                paint3.setStyle(Paint.Style.STROKE);
                            }
                            Paint paint4 = this.b;
                            Paint.Join join = alaVar.k;
                            if (join != null) {
                                paint4.setStrokeJoin(join);
                            }
                            Paint.Cap cap = alaVar.j;
                            if (cap != null) {
                                paint4.setStrokeCap(cap);
                            }
                            paint4.setStrokeMiter(alaVar.l);
                            if (udVar2.a()) {
                                Shader shader2 = (Shader) udVar2.b;
                                shader2.setLocalMatrix(this.o);
                                paint4.setShader(shader2);
                                paint4.setAlpha(Math.round(alaVar.e * 255.0f));
                            } else {
                                paint4.setShader(null);
                                paint4.setAlpha(255);
                                paint4.setColor(alg.a(udVar2.a, alaVar.e));
                            }
                            paint4.setColorFilter(null);
                            paint4.setStrokeWidth(alaVar.c * f * min);
                            canvas.drawPath(this.n, paint4);
                        }
                    }
                }
            }
        }
        canvas.restore();
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.i;
    }

    public void setAlpha(float f) {
        setRootAlpha((int) (f * 255.0f));
    }

    public void setRootAlpha(int i) {
        this.i = i;
    }

    public ald(ald aldVar) {
        this.o = new Matrix();
        this.e = 0.0f;
        this.f = 0.0f;
        this.g = 0.0f;
        this.h = 0.0f;
        this.i = 255;
        this.j = null;
        this.k = null;
        pt ptVar = new pt();
        this.l = ptVar;
        this.d = new alb(aldVar.d, ptVar);
        this.m = new Path(aldVar.m);
        this.n = new Path(aldVar.n);
        this.e = aldVar.e;
        this.f = aldVar.f;
        this.g = aldVar.g;
        this.h = aldVar.h;
        int i = aldVar.q;
        this.q = 0;
        this.i = aldVar.i;
        this.j = aldVar.j;
        String str = aldVar.j;
        if (str != null) {
            ptVar.put(str, this);
        }
        this.k = aldVar.k;
    }
}
