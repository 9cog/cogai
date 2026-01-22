package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
/* compiled from: PG */
/* renamed from: knt  reason: default package */
/* loaded from: classes.dex */
public final class knt {
    private final knz[] a = new knz[4];
    private final Matrix[] b = new Matrix[4];
    private final Matrix[] c = new Matrix[4];
    private final PointF d = new PointF();
    private final Path e = new Path();
    private final Path f = new Path();
    private final knz g = new knz();
    private final float[] h = new float[2];
    private final float[] i = new float[2];
    private final Path j = new Path();
    private final Path k = new Path();
    private boolean l = true;

    public knt() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new knz();
            this.b[i] = new Matrix();
            this.c[i] = new Matrix();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final knh a(int i, knr knrVar) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return knrVar.c;
                }
                return knrVar.b;
            }
            return knrVar.e;
        }
        return knrVar.d;
    }

    private final boolean c(Path path, int i) {
        this.k.reset();
        this.a[i].c(this.b[i], this.k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.k.computeBounds(rectF, true);
        path.op(this.k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (!rectF.isEmpty()) {
            return true;
        }
        if (rectF.width() > 1.0f && rectF.height() > 1.0f) {
            return true;
        }
        return false;
    }

    private static final float d(int i) {
        return ((i + 1) % 4) * 90;
    }

    public final void b(knr knrVar, float[] fArr, float f, RectF rectF, pac pacVar, Path path) {
        int i;
        char c;
        float[] fArr2;
        char c2;
        char c3;
        char c4;
        knh kngVar;
        knj knjVar;
        path.rewind();
        this.e.rewind();
        this.f.rewind();
        this.f.addRect(rectF, Path.Direction.CW);
        int i2 = 0;
        while (true) {
            c = 1;
            if (i2 >= 4) {
                break;
            }
            if (fArr == null) {
                kngVar = a(i2, knrVar);
            } else {
                kngVar = new kng(fArr[i2]);
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        knjVar = knrVar.k;
                    } else {
                        knjVar = knrVar.j;
                    }
                } else {
                    knjVar = knrVar.m;
                }
            } else {
                knjVar = knrVar.l;
            }
            knjVar.a(this.a[i2], f, kngVar.a(rectF));
            float d = d(i2);
            this.b[i2].reset();
            PointF pointF = this.d;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        pointF.set(rectF.right, rectF.top);
                    } else {
                        pointF.set(rectF.left, rectF.top);
                    }
                } else {
                    pointF.set(rectF.left, rectF.bottom);
                }
            } else {
                pointF.set(rectF.right, rectF.bottom);
            }
            Matrix matrix = this.b[i2];
            PointF pointF2 = this.d;
            matrix.setTranslate(pointF2.x, pointF2.y);
            this.b[i2].preRotate(d);
            float[] fArr3 = this.h;
            knz knzVar = this.a[i2];
            fArr3[0] = knzVar.b;
            fArr3[1] = knzVar.c;
            this.b[i2].mapPoints(fArr3);
            float d2 = d(i2);
            this.c[i2].reset();
            Matrix matrix2 = this.c[i2];
            float[] fArr4 = this.h;
            matrix2.setTranslate(fArr4[0], fArr4[1]);
            this.c[i2].preRotate(d2);
            i2++;
        }
        int i3 = 0;
        for (i = 4; i3 < i; i = 4) {
            float[] fArr5 = this.h;
            knz knzVar2 = this.a[i3];
            fArr5[0] = 0.0f;
            fArr5[c] = knzVar2.a;
            this.b[i3].mapPoints(fArr5);
            if (i3 == 0) {
                float[] fArr6 = this.h;
                path.moveTo(fArr6[0], fArr6[c]);
            } else {
                float[] fArr7 = this.h;
                path.lineTo(fArr7[0], fArr7[c]);
            }
            this.a[i3].c(this.b[i3], path);
            if (pacVar != null) {
                knz knzVar3 = this.a[i3];
                Matrix matrix3 = this.b[i3];
                ((knm) pacVar.a).d.set(i3, false);
                ((knm) pacVar.a).b[i3] = knzVar3.a(matrix3);
            }
            int i4 = i3 + 1;
            float[] fArr8 = this.h;
            knz knzVar4 = this.a[i3];
            fArr8[0] = knzVar4.b;
            fArr8[c] = knzVar4.c;
            this.b[i3].mapPoints(fArr8);
            float[] fArr9 = this.i;
            int i5 = i4 % 4;
            knz knzVar5 = this.a[i5];
            fArr9[0] = 0.0f;
            fArr9[c] = knzVar5.a;
            this.b[i5].mapPoints(fArr9);
            float f2 = this.h[0];
            float[] fArr10 = this.i;
            float max = Math.max(((float) Math.hypot(f2 - fArr10[0], fArr2[c] - fArr10[c])) - 0.001f, 0.0f);
            float[] fArr11 = this.h;
            knz knzVar6 = this.a[i3];
            fArr11[0] = knzVar6.b;
            fArr11[1] = knzVar6.c;
            this.b[i3].mapPoints(fArr11);
            if (i3 != 1 && i3 != 3) {
                Math.abs(rectF.centerY() - this.h[1]);
            } else {
                Math.abs(rectF.centerX() - this.h[0]);
            }
            this.g.e();
            if (i3 != 1) {
                c2 = 2;
                if (i3 != 2) {
                    c3 = 3;
                    if (i3 != 3) {
                        knj knjVar2 = knrVar.g;
                    } else {
                        knj knjVar3 = knrVar.f;
                    }
                } else {
                    c3 = 3;
                    knj knjVar4 = knrVar.i;
                }
            } else {
                c2 = 2;
                c3 = 3;
                knj knjVar5 = knrVar.h;
            }
            this.g.d(max, 0.0f);
            this.j.reset();
            this.g.c(this.c[i3], this.j);
            if (this.l && (c(this.j, i3) || c(this.j, i5))) {
                Path path2 = this.j;
                path2.op(path2, this.f, Path.Op.DIFFERENCE);
                float[] fArr12 = this.h;
                fArr12[0] = 0.0f;
                c4 = 1;
                fArr12[1] = this.g.a;
                this.c[i3].mapPoints(fArr12);
                Path path3 = this.e;
                float[] fArr13 = this.h;
                path3.moveTo(fArr13[0], fArr13[1]);
                this.g.c(this.c[i3], this.e);
            } else {
                c4 = 1;
                this.g.c(this.c[i3], path);
            }
            if (pacVar != null) {
                knz knzVar7 = this.g;
                Matrix matrix4 = this.c[i3];
                ((knm) pacVar.a).d.set(i3 + 4, false);
                ((knm) pacVar.a).c[i3] = knzVar7.a(matrix4);
            }
            i3 = i4;
            c = c4;
        }
        path.close();
        this.e.close();
        if (!this.e.isEmpty()) {
            path.op(this.e, Path.Op.UNION);
        }
    }
}
