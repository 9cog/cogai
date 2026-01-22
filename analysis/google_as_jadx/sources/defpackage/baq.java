package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
/* compiled from: PG */
/* renamed from: baq  reason: default package */
/* loaded from: classes.dex */
public final class baq extends baj {
    private final String d;
    private final boolean e;
    private final px f;
    private final px g;
    private final RectF h;
    private final int i;
    private final bbh j;
    private final bbh k;
    private final bbh l;
    private bby m;
    private final int n;

    public baq(azw azwVar, bdl bdlVar, bcy bcyVar) {
        super(azwVar, bdlVar, wo.r(bcyVar.l), wo.q(bcyVar.m), bcyVar.g, bcyVar.c, bcyVar.f, bcyVar.h, bcyVar.i);
        this.f = new px();
        this.g = new px();
        this.h = new RectF();
        this.d = bcyVar.a;
        this.n = bcyVar.k;
        this.e = bcyVar.j;
        this.i = (int) (azwVar.a.a() / 32.0f);
        bbh a = bcyVar.b.a();
        this.j = a;
        a.h(this);
        bdlVar.i(a);
        bbh a2 = bcyVar.d.a();
        this.k = a2;
        a2.h(this);
        bdlVar.i(a2);
        bbh a3 = bcyVar.e.a();
        this.l = a3;
        a3.h(this);
        bdlVar.i(a3);
    }

    private final int h() {
        int i;
        float f = this.k.c;
        float f2 = this.i;
        int round = Math.round(f * f2);
        int round2 = Math.round(this.l.c * f2);
        int round3 = Math.round(this.j.c * this.i);
        if (round != 0) {
            i = round * 527;
        } else {
            i = 17;
        }
        if (round2 != 0) {
            i = i * 31 * round2;
        }
        if (round3 != 0) {
            return i * 31 * round3;
        }
        return i;
    }

    private final int[] i(int[] iArr) {
        bby bbyVar = this.m;
        if (bbyVar != null) {
            Integer[] numArr = (Integer[]) bbyVar.e();
            int length = iArr.length;
            int length2 = numArr.length;
            int i = 0;
            if (length == length2) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[length2];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    @Override // defpackage.baj, defpackage.bcf
    public final void a(Object obj, bga bgaVar) {
        super.a(obj, bgaVar);
        if (obj == baa.L) {
            bby bbyVar = this.m;
            if (bbyVar != null) {
                this.a.k(bbyVar);
            }
            bby bbyVar2 = new bby(bgaVar);
            this.m = bbyVar2;
            bbyVar2.h(this);
            this.a.i(this.m);
        }
    }

    @Override // defpackage.baj, defpackage.bam
    public final void b(Canvas canvas, Matrix matrix, int i) {
        Shader shader;
        float f;
        float f2;
        if (this.e) {
            return;
        }
        c(this.h, matrix, false);
        if (this.n == 1) {
            long h = h();
            shader = (LinearGradient) this.f.c(h);
            if (shader == null) {
                PointF pointF = (PointF) this.k.e();
                PointF pointF2 = (PointF) this.l.e();
                abs absVar = (abs) this.j.e();
                shader = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, i((int[]) absVar.a), (float[]) absVar.b, Shader.TileMode.CLAMP);
                this.f.f(h, shader);
            }
        } else {
            long h2 = h();
            shader = (RadialGradient) this.g.c(h2);
            if (shader == null) {
                PointF pointF3 = (PointF) this.k.e();
                PointF pointF4 = (PointF) this.l.e();
                abs absVar2 = (abs) this.j.e();
                int[] i2 = i((int[]) absVar2.a);
                Object obj = absVar2.b;
                shader = new RadialGradient(pointF3.x, pointF3.y, (float) Math.hypot(pointF4.x - f, pointF4.y - f2), i2, (float[]) obj, Shader.TileMode.CLAMP);
                this.g.f(h2, shader);
            }
        }
        shader.setLocalMatrix(matrix);
        this.b.setShader(shader);
        super.b(canvas, matrix, i);
    }

    @Override // defpackage.bak
    public final String g() {
        return this.d;
    }
}
