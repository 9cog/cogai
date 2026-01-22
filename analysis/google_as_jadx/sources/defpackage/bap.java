package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: bap  reason: default package */
/* loaded from: classes.dex */
public final class bap implements bam, bbc, bas {
    float a;
    private final String b;
    private final boolean c;
    private final bdl d;
    private final px e = new px();
    private final px f = new px();
    private final Path g;
    private final Paint h;
    private final RectF i;
    private final List j;
    private final bbh k;
    private final bbh l;
    private final bbh m;
    private final bbh n;
    private bbh o;
    private bby p;
    private final azw q;
    private final int r;
    private bbh s;
    private bbk t;
    private final int u;

    public bap(azw azwVar, azj azjVar, bdl bdlVar, bcx bcxVar) {
        Path path = new Path();
        this.g = path;
        this.h = new bai(1);
        this.i = new RectF();
        this.j = new ArrayList();
        this.a = 0.0f;
        this.d = bdlVar;
        this.b = bcxVar.f;
        this.c = bcxVar.g;
        this.q = azwVar;
        this.u = bcxVar.h;
        path.setFillType(bcxVar.a);
        this.r = (int) (azjVar.a() / 32.0f);
        bbh a = bcxVar.b.a();
        this.k = a;
        a.h(this);
        bdlVar.i(a);
        bbh a2 = bcxVar.c.a();
        this.l = a2;
        a2.h(this);
        bdlVar.i(a2);
        bbh a3 = bcxVar.d.a();
        this.m = a3;
        a3.h(this);
        bdlVar.i(a3);
        bbh a4 = bcxVar.e.a();
        this.n = a4;
        a4.h(this);
        bdlVar.i(a4);
        if (bdlVar.q() != null) {
            bbh a5 = ((bcj) bdlVar.q().a).a();
            this.s = a5;
            a5.h(this);
            bdlVar.i(this.s);
        }
        if (bdlVar.r() != null) {
            this.t = new bbk(this, bdlVar, bdlVar.r());
        }
    }

    private final int h() {
        int i;
        float f = this.m.c;
        float f2 = this.r;
        int round = Math.round(f * f2);
        int round2 = Math.round(this.n.c * f2);
        int round3 = Math.round(this.k.c * this.r);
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
        bby bbyVar = this.p;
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

    @Override // defpackage.bcf
    public final void a(Object obj, bga bgaVar) {
        bbk bbkVar;
        bbk bbkVar2;
        bbk bbkVar3;
        bbk bbkVar4;
        bbk bbkVar5;
        if (obj == baa.d) {
            this.l.d = bgaVar;
        } else if (obj == baa.K) {
            bbh bbhVar = this.o;
            if (bbhVar != null) {
                this.d.k(bbhVar);
            }
            bby bbyVar = new bby(bgaVar);
            this.o = bbyVar;
            bbyVar.h(this);
            this.d.i(this.o);
        } else if (obj == baa.L) {
            bby bbyVar2 = this.p;
            if (bbyVar2 != null) {
                this.d.k(bbyVar2);
            }
            this.e.e();
            this.f.e();
            bby bbyVar3 = new bby(bgaVar);
            this.p = bbyVar3;
            bbyVar3.h(this);
            this.d.i(this.p);
        } else if (obj == baa.j) {
            bbh bbhVar2 = this.s;
            if (bbhVar2 != null) {
                bbhVar2.d = bgaVar;
                return;
            }
            bby bbyVar4 = new bby(bgaVar);
            this.s = bbyVar4;
            bbyVar4.h(this);
            this.d.i(this.s);
        } else if (obj == baa.e && (bbkVar5 = this.t) != null) {
            bbkVar5.b(bgaVar);
        } else if (obj == baa.G && (bbkVar4 = this.t) != null) {
            bbkVar4.f(bgaVar);
        } else if (obj == baa.H && (bbkVar3 = this.t) != null) {
            bbkVar3.c(bgaVar);
        } else if (obj == baa.I && (bbkVar2 = this.t) != null) {
            bbkVar2.e(bgaVar);
        } else if (obj == baa.J && (bbkVar = this.t) != null) {
            bbkVar.g(bgaVar);
        }
    }

    @Override // defpackage.bam
    public final void b(Canvas canvas, Matrix matrix, int i) {
        Shader shader;
        if (this.c) {
            return;
        }
        this.g.reset();
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            this.g.addPath(((bau) this.j.get(i2)).i(), matrix);
        }
        this.g.computeBounds(this.i, false);
        if (this.u == 1) {
            long h = h();
            shader = (LinearGradient) this.e.c(h);
            if (shader == null) {
                PointF pointF = (PointF) this.m.e();
                PointF pointF2 = (PointF) this.n.e();
                abs absVar = (abs) this.k.e();
                LinearGradient linearGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, i((int[]) absVar.a), (float[]) absVar.b, Shader.TileMode.CLAMP);
                this.e.f(h, linearGradient);
                shader = linearGradient;
            }
        } else {
            long h2 = h();
            shader = (RadialGradient) this.f.c(h2);
            if (shader == null) {
                PointF pointF3 = (PointF) this.m.e();
                PointF pointF4 = (PointF) this.n.e();
                abs absVar2 = (abs) this.k.e();
                int[] i3 = i((int[]) absVar2.a);
                Object obj = absVar2.b;
                float f = pointF3.x;
                float f2 = pointF3.y;
                float hypot = (float) Math.hypot(pointF4.x - f, pointF4.y - f2);
                if (hypot <= 0.0f) {
                    hypot = 0.001f;
                }
                shader = new RadialGradient(f, f2, hypot, i3, (float[]) obj, Shader.TileMode.CLAMP);
                this.f.f(h2, shader);
            }
        }
        shader.setLocalMatrix(matrix);
        this.h.setShader(shader);
        bbh bbhVar = this.o;
        if (bbhVar != null) {
            this.h.setColorFilter((ColorFilter) bbhVar.e());
        }
        bbh bbhVar2 = this.s;
        if (bbhVar2 != null) {
            float floatValue = ((Float) bbhVar2.e()).floatValue();
            if (floatValue == 0.0f) {
                this.h.setMaskFilter(null);
            } else if (floatValue != this.a) {
                this.h.setMaskFilter(new BlurMaskFilter(floatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.a = floatValue;
        }
        bbk bbkVar = this.t;
        if (bbkVar != null) {
            bbkVar.a(this.h);
        }
        this.h.setAlpha(bfs.e((int) ((((i / 255.0f) * ((Integer) this.l.e()).intValue()) / 100.0f) * 255.0f)));
        canvas.drawPath(this.g, this.h);
        ayz.a();
    }

    @Override // defpackage.bam
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        this.g.reset();
        for (int i = 0; i < this.j.size(); i++) {
            this.g.addPath(((bau) this.j.get(i)).i(), matrix);
        }
        this.g.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // defpackage.bbc
    public final void d() {
        this.q.invalidateSelf();
    }

    @Override // defpackage.bcf
    public final void e(bce bceVar, int i, List list, bce bceVar2) {
        bfs.d(bceVar, i, list, bceVar2, this);
    }

    @Override // defpackage.bak
    public final void f(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            bak bakVar = (bak) list2.get(i);
            if (bakVar instanceof bau) {
                this.j.add((bau) bakVar);
            }
        }
    }

    @Override // defpackage.bak
    public final String g() {
        return this.b;
    }
}
