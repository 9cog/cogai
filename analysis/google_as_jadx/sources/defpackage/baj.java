package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: baj  reason: default package */
/* loaded from: classes.dex */
public abstract class baj implements bbc, bas, bam {
    protected final bdl a;
    final Paint b;
    float c;
    private final azw h;
    private final float[] j;
    private final bbh k;
    private final bbh l;
    private final List m;
    private final bbh n;
    private bbh o;
    private bbh p;
    private bbk q;
    private final PathMeasure d = new PathMeasure();
    private final Path e = new Path();
    private final Path f = new Path();
    private final RectF g = new RectF();
    private final List i = new ArrayList();

    public baj(azw azwVar, bdl bdlVar, Paint.Cap cap, Paint.Join join, float f, bcl bclVar, bcj bcjVar, List list, bcj bcjVar2) {
        bai baiVar = new bai(1);
        this.b = baiVar;
        this.c = 0.0f;
        this.h = azwVar;
        this.a = bdlVar;
        baiVar.setStyle(Paint.Style.STROKE);
        baiVar.setStrokeCap(cap);
        baiVar.setStrokeJoin(join);
        baiVar.setStrokeMiter(f);
        this.l = bclVar.a();
        this.k = bcjVar.a();
        if (bcjVar2 == null) {
            this.n = null;
        } else {
            this.n = bcjVar2.a();
        }
        this.m = new ArrayList(list.size());
        this.j = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.m.add(((bcj) list.get(i)).a());
        }
        bdlVar.i(this.l);
        bdlVar.i(this.k);
        for (int i2 = 0; i2 < this.m.size(); i2++) {
            bdlVar.i((bbh) this.m.get(i2));
        }
        bbh bbhVar = this.n;
        if (bbhVar != null) {
            bdlVar.i(bbhVar);
        }
        this.l.h(this);
        this.k.h(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((bbh) this.m.get(i3)).h(this);
        }
        bbh bbhVar2 = this.n;
        if (bbhVar2 != null) {
            bbhVar2.h(this);
        }
        if (bdlVar.q() != null) {
            bbh a = ((bcj) bdlVar.q().a).a();
            this.p = a;
            a.h(this);
            bdlVar.i(this.p);
        }
        if (bdlVar.r() != null) {
            this.q = new bbk(this, bdlVar, bdlVar.r());
        }
    }

    @Override // defpackage.bcf
    public void a(Object obj, bga bgaVar) {
        bbk bbkVar;
        bbk bbkVar2;
        bbk bbkVar3;
        bbk bbkVar4;
        bbk bbkVar5;
        if (obj == baa.d) {
            this.l.d = bgaVar;
        } else if (obj == baa.s) {
            this.k.d = bgaVar;
        } else if (obj == baa.K) {
            bbh bbhVar = this.o;
            if (bbhVar != null) {
                this.a.k(bbhVar);
            }
            bby bbyVar = new bby(bgaVar);
            this.o = bbyVar;
            bbyVar.h(this);
            this.a.i(this.o);
        } else if (obj == baa.j) {
            bbh bbhVar2 = this.p;
            if (bbhVar2 != null) {
                bbhVar2.d = bgaVar;
                return;
            }
            bby bbyVar2 = new bby(bgaVar);
            this.p = bbyVar2;
            bbyVar2.h(this);
            this.a.i(this.p);
        } else if (obj == baa.e && (bbkVar5 = this.q) != null) {
            bbkVar5.b(bgaVar);
        } else if (obj == baa.G && (bbkVar4 = this.q) != null) {
            bbkVar4.f(bgaVar);
        } else if (obj == baa.H && (bbkVar3 = this.q) != null) {
            bbkVar3.c(bgaVar);
        } else if (obj == baa.I && (bbkVar2 = this.q) != null) {
            bbkVar2.e(bgaVar);
        } else if (obj == baa.J && (bbkVar = this.q) != null) {
            bbkVar.g(bgaVar);
        }
    }

    /* JADX WARN: Type inference failed for: r10v13, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v15, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.util.List, java.lang.Object] */
    @Override // defpackage.bam
    public void b(Canvas canvas, Matrix matrix, int i) {
        float floatValue;
        float f;
        float f2;
        float f3;
        float[] fArr = (float[]) bfx.a.get();
        boolean z = false;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        if (fArr[0] != fArr[2] && fArr[1] != fArr[3]) {
            bbn bbnVar = (bbn) this.l;
            this.b.setAlpha(bfs.e((int) ((((i / 255.0f) * bbnVar.k(bbnVar.d(), bbnVar.b())) / 100.0f) * 255.0f)));
            this.b.setStrokeWidth(((bbl) this.k).k() * bfx.b(matrix));
            if (this.b.getStrokeWidth() > 0.0f) {
                if (this.m.isEmpty()) {
                    ayz.a();
                } else {
                    float b = bfx.b(matrix);
                    for (int i2 = 0; i2 < this.m.size(); i2++) {
                        this.j[i2] = ((Float) ((bbh) this.m.get(i2)).e()).floatValue();
                        if (i2 % 2 == 0) {
                            float[] fArr2 = this.j;
                            if (fArr2[i2] < 1.0f) {
                                fArr2[i2] = 1.0f;
                            }
                        } else {
                            float[] fArr3 = this.j;
                            if (fArr3[i2] < 0.1f) {
                                fArr3[i2] = 0.1f;
                            }
                        }
                        float[] fArr4 = this.j;
                        fArr4[i2] = fArr4[i2] * b;
                    }
                    bbh bbhVar = this.n;
                    if (bbhVar == null) {
                        floatValue = 0.0f;
                    } else {
                        floatValue = ((Float) bbhVar.e()).floatValue() * b;
                    }
                    this.b.setPathEffect(new DashPathEffect(this.j, floatValue));
                    ayz.a();
                }
                bbh bbhVar2 = this.o;
                if (bbhVar2 != null) {
                    this.b.setColorFilter((ColorFilter) bbhVar2.e());
                }
                bbh bbhVar3 = this.p;
                if (bbhVar3 != null) {
                    float floatValue2 = ((Float) bbhVar3.e()).floatValue();
                    if (floatValue2 == 0.0f) {
                        this.b.setMaskFilter(null);
                    } else if (floatValue2 != this.c) {
                        this.b.setMaskFilter(this.a.h(floatValue2));
                    }
                    this.c = floatValue2;
                }
                bbk bbkVar = this.q;
                if (bbkVar != null) {
                    bbkVar.a(this.b);
                }
                int i3 = 0;
                while (i3 < this.i.size()) {
                    csx csxVar = (csx) this.i.get(i3);
                    if (csxVar.b != null) {
                        this.e.reset();
                        int size = csxVar.a.size();
                        while (true) {
                            size--;
                            if (size < 0) {
                                break;
                            }
                            this.e.addPath(((bau) csxVar.a.get(size)).i(), matrix);
                        }
                        float floatValue3 = ((Float) ((bbb) csxVar.b).b.e()).floatValue() / 100.0f;
                        float floatValue4 = ((Float) ((bbb) csxVar.b).c.e()).floatValue() / 100.0f;
                        float floatValue5 = ((Float) ((bbb) csxVar.b).d.e()).floatValue() / 360.0f;
                        if (floatValue3 < 0.01f && floatValue4 > 0.99f) {
                            canvas.drawPath(this.e, this.b);
                            ayz.a();
                        } else {
                            this.d.setPath(this.e, z);
                            float length = this.d.getLength();
                            while (this.d.nextContour()) {
                                length += this.d.getLength();
                            }
                            float f4 = floatValue5 * length;
                            float f5 = (floatValue3 * length) + f4;
                            float min = Math.min((floatValue4 * length) + f4, (f5 + length) - 1.0f);
                            int size2 = csxVar.a.size() - 1;
                            float f6 = 0.0f;
                            while (size2 >= 0) {
                                this.f.set(((bau) csxVar.a.get(size2)).i());
                                this.f.transform(matrix);
                                this.d.setPath(this.f, z);
                                float length2 = this.d.getLength();
                                float f7 = f6 + length2;
                                if (min > length) {
                                    float f8 = min - length;
                                    if (f8 < f7 && f6 < f8) {
                                        if (f5 > length) {
                                            f3 = (f5 - length) / length2;
                                        } else {
                                            f3 = 0.0f;
                                        }
                                        bfx.d(this.f, f3, Math.min(f8 / length2, 1.0f), 0.0f);
                                        canvas.drawPath(this.f, this.b);
                                        size2--;
                                        f6 = f7;
                                        z = false;
                                    }
                                }
                                if (f7 >= f5 && f6 <= min) {
                                    if (f7 <= min && f5 < f6) {
                                        canvas.drawPath(this.f, this.b);
                                    } else {
                                        if (f5 < f6) {
                                            f = 0.0f;
                                        } else {
                                            f = (f5 - f6) / length2;
                                        }
                                        if (min > f7) {
                                            f2 = 1.0f;
                                        } else {
                                            f2 = (min - f6) / length2;
                                        }
                                        bfx.d(this.f, f, f2, 0.0f);
                                        canvas.drawPath(this.f, this.b);
                                    }
                                }
                                size2--;
                                f6 = f7;
                                z = false;
                            }
                            ayz.a();
                        }
                    } else {
                        this.e.reset();
                        int size3 = csxVar.a.size();
                        while (true) {
                            size3--;
                            if (size3 < 0) {
                                break;
                            }
                            this.e.addPath(((bau) csxVar.a.get(size3)).i(), matrix);
                        }
                        ayz.a();
                        canvas.drawPath(this.e, this.b);
                        ayz.a();
                    }
                    i3++;
                    z = false;
                }
                ayz.a();
                return;
            }
            ayz.a();
            return;
        }
        ayz.a();
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List, java.lang.Object] */
    @Override // defpackage.bam
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        this.e.reset();
        for (int i = 0; i < this.i.size(); i++) {
            csx csxVar = (csx) this.i.get(i);
            for (int i2 = 0; i2 < csxVar.a.size(); i2++) {
                this.e.addPath(((bau) csxVar.a.get(i2)).i(), matrix);
            }
        }
        this.e.computeBounds(this.g, false);
        bbh bbhVar = this.k;
        RectF rectF2 = this.g;
        float k = ((bbl) bbhVar).k() / 2.0f;
        rectF2.set(rectF2.left - k, this.g.top - k, this.g.right + k, this.g.bottom + k);
        rectF.set(this.g);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        ayz.a();
    }

    @Override // defpackage.bbc
    public final void d() {
        this.h.invalidateSelf();
    }

    @Override // defpackage.bcf
    public final void e(bce bceVar, int i, List list, bce bceVar2) {
        bfs.d(bceVar, i, list, bceVar2, this);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List, java.lang.Object] */
    @Override // defpackage.bak
    public final void f(List list, List list2) {
        csx csxVar = null;
        bbb bbbVar = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            bak bakVar = (bak) list.get(size);
            if (bakVar instanceof bbb) {
                bbb bbbVar2 = (bbb) bakVar;
                if (bbbVar2.e == 2) {
                    bbbVar = bbbVar2;
                }
            }
        }
        if (bbbVar != null) {
            bbbVar.a(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            bak bakVar2 = (bak) list2.get(size2);
            if (bakVar2 instanceof bbb) {
                bbb bbbVar3 = (bbb) bakVar2;
                if (bbbVar3.e == 2) {
                    if (csxVar != null) {
                        this.i.add(csxVar);
                    }
                    csx csxVar2 = new csx(bbbVar3);
                    bbbVar3.a(this);
                    csxVar = csxVar2;
                }
            }
            if (bakVar2 instanceof bau) {
                if (csxVar == null) {
                    csxVar = new csx(bbbVar);
                }
                csxVar.a.add((bau) bakVar2);
            }
        }
        if (csxVar != null) {
            this.i.add(csxVar);
        }
    }
}
