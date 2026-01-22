package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;
/* compiled from: PG */
/* renamed from: bbx  reason: default package */
/* loaded from: classes.dex */
public final class bbx {
    public bbh a;
    public bbh b;
    public bbh c;
    public bbh d;
    public bbh e;
    public bbl f;
    public bbl g;
    public bbh h;
    public bbh i;
    private final Matrix j = new Matrix();
    private final Matrix k;
    private final Matrix l;
    private final Matrix m;
    private final float[] n;

    public bbx(bcs bcsVar) {
        bbh a;
        bbh a2;
        bbh a3;
        bbh a4;
        bbh a5;
        bbh a6;
        bcm bcmVar = bcsVar.a;
        if (bcmVar == null) {
            a = null;
        } else {
            a = bcmVar.a();
        }
        this.a = a;
        bct bctVar = bcsVar.b;
        if (bctVar == null) {
            a2 = null;
        } else {
            a2 = bctVar.a();
        }
        this.b = a2;
        bco bcoVar = bcsVar.c;
        if (bcoVar == null) {
            a3 = null;
        } else {
            a3 = bcoVar.a();
        }
        this.c = a3;
        bcj bcjVar = bcsVar.d;
        if (bcjVar == null) {
            a4 = null;
        } else {
            a4 = bcjVar.a();
        }
        this.d = a4;
        bcj bcjVar2 = bcsVar.f;
        if (bcjVar2 == null) {
            a5 = null;
        } else {
            a5 = bcjVar2.a();
        }
        bbl bblVar = (bbl) a5;
        this.f = bblVar;
        if (bblVar != null) {
            this.k = new Matrix();
            this.l = new Matrix();
            this.m = new Matrix();
            this.n = new float[9];
        } else {
            this.k = null;
            this.l = null;
            this.m = null;
            this.n = null;
        }
        bcj bcjVar3 = bcsVar.g;
        if (bcjVar3 == null) {
            a6 = null;
        } else {
            a6 = bcjVar3.a();
        }
        this.g = (bbl) a6;
        bcl bclVar = bcsVar.e;
        if (bclVar != null) {
            this.e = bclVar.a();
        }
        bcj bcjVar4 = bcsVar.h;
        if (bcjVar4 != null) {
            this.h = bcjVar4.a();
        } else {
            this.h = null;
        }
        bcj bcjVar5 = bcsVar.i;
        if (bcjVar5 != null) {
            this.i = bcjVar5.a();
        } else {
            this.i = null;
        }
    }

    private final void f() {
        for (int i = 0; i < 9; i++) {
            this.n[i] = 0.0f;
        }
    }

    public final Matrix a() {
        bbl bblVar;
        PointF pointF;
        bbl bblVar2;
        float cos;
        bbl bblVar3;
        float sin;
        float k;
        PointF pointF2;
        this.j.reset();
        bbh bbhVar = this.b;
        if (bbhVar != null && (pointF2 = (PointF) bbhVar.e()) != null && (pointF2.x != 0.0f || pointF2.y != 0.0f)) {
            this.j.preTranslate(pointF2.x, pointF2.y);
        }
        bbh bbhVar2 = this.d;
        if (bbhVar2 != null) {
            if (bbhVar2 instanceof bby) {
                k = ((Float) bbhVar2.e()).floatValue();
            } else {
                k = ((bbl) bbhVar2).k();
            }
            if (k != 0.0f) {
                this.j.preRotate(k);
            }
        }
        if (this.f != null) {
            if (this.g == null) {
                cos = 0.0f;
            } else {
                cos = (float) Math.cos(Math.toRadians((-bblVar2.k()) + 90.0f));
            }
            if (this.g == null) {
                sin = 1.0f;
            } else {
                sin = (float) Math.sin(Math.toRadians((-bblVar3.k()) + 90.0f));
            }
            float tan = (float) Math.tan(Math.toRadians(bblVar.k()));
            f();
            float[] fArr = this.n;
            fArr[0] = cos;
            fArr[1] = sin;
            float f = -sin;
            fArr[3] = f;
            fArr[4] = cos;
            fArr[8] = 1.0f;
            this.k.setValues(fArr);
            f();
            float[] fArr2 = this.n;
            fArr2[0] = 1.0f;
            fArr2[3] = tan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.l.setValues(fArr2);
            f();
            float[] fArr3 = this.n;
            fArr3[0] = cos;
            fArr3[1] = f;
            fArr3[3] = sin;
            fArr3[4] = cos;
            fArr3[8] = 1.0f;
            this.m.setValues(fArr3);
            this.l.preConcat(this.k);
            this.m.preConcat(this.l);
            this.j.preConcat(this.m);
        }
        bbh bbhVar3 = this.c;
        if (bbhVar3 != null) {
            bgb bgbVar = (bgb) bbhVar3.e();
            float f2 = bgbVar.a;
            if (f2 != 1.0f || bgbVar.b != 1.0f) {
                this.j.preScale(f2, bgbVar.b);
            }
        }
        bbh bbhVar4 = this.a;
        if (bbhVar4 != null && (((pointF = (PointF) bbhVar4.e()) != null && pointF.x != 0.0f) || pointF.y != 0.0f)) {
            this.j.preTranslate(-pointF.x, -pointF.y);
        }
        return this.j;
    }

    public final Matrix b(float f) {
        PointF pointF;
        bgb bgbVar;
        float f2;
        bbh bbhVar = this.b;
        PointF pointF2 = null;
        if (bbhVar == null) {
            pointF = null;
        } else {
            pointF = (PointF) bbhVar.e();
        }
        bbh bbhVar2 = this.c;
        if (bbhVar2 == null) {
            bgbVar = null;
        } else {
            bgbVar = (bgb) bbhVar2.e();
        }
        this.j.reset();
        if (pointF != null) {
            this.j.preTranslate(pointF.x * f, pointF.y * f);
        }
        if (bgbVar != null) {
            double d = f;
            this.j.preScale((float) Math.pow(bgbVar.a, d), (float) Math.pow(bgbVar.b, d));
        }
        bbh bbhVar3 = this.d;
        if (bbhVar3 != null) {
            float floatValue = ((Float) bbhVar3.e()).floatValue();
            bbh bbhVar4 = this.a;
            if (bbhVar4 != null) {
                pointF2 = (PointF) bbhVar4.e();
            }
            Matrix matrix = this.j;
            float f3 = floatValue * f;
            float f4 = 0.0f;
            if (pointF2 == null) {
                f2 = 0.0f;
            } else {
                f2 = pointF2.x;
            }
            if (pointF2 != null) {
                f4 = pointF2.y;
            }
            matrix.preRotate(f3, f2, f4);
        }
        return this.j;
    }

    public final void c(bdl bdlVar) {
        bdlVar.i(this.e);
        bdlVar.i(this.h);
        bdlVar.i(this.i);
        bdlVar.i(this.a);
        bdlVar.i(this.b);
        bdlVar.i(this.c);
        bdlVar.i(this.d);
        bdlVar.i(this.f);
        bdlVar.i(this.g);
    }

    public final void d(bbc bbcVar) {
        bbh bbhVar = this.e;
        if (bbhVar != null) {
            bbhVar.h(bbcVar);
        }
        bbh bbhVar2 = this.h;
        if (bbhVar2 != null) {
            bbhVar2.h(bbcVar);
        }
        bbh bbhVar3 = this.i;
        if (bbhVar3 != null) {
            bbhVar3.h(bbcVar);
        }
        bbh bbhVar4 = this.a;
        if (bbhVar4 != null) {
            bbhVar4.h(bbcVar);
        }
        bbh bbhVar5 = this.b;
        if (bbhVar5 != null) {
            bbhVar5.h(bbcVar);
        }
        bbh bbhVar6 = this.c;
        if (bbhVar6 != null) {
            bbhVar6.h(bbcVar);
        }
        bbh bbhVar7 = this.d;
        if (bbhVar7 != null) {
            bbhVar7.h(bbcVar);
        }
        bbl bblVar = this.f;
        if (bblVar != null) {
            bblVar.h(bbcVar);
        }
        bbl bblVar2 = this.g;
        if (bblVar2 != null) {
            bblVar2.h(bbcVar);
        }
    }

    public final boolean e(Object obj, bga bgaVar) {
        if (obj == baa.f) {
            bbh bbhVar = this.a;
            if (bbhVar == null) {
                this.a = new bby(bgaVar, new PointF());
                return true;
            }
            bbhVar.d = bgaVar;
            return true;
        } else if (obj == baa.g) {
            bbh bbhVar2 = this.b;
            if (bbhVar2 == null) {
                this.b = new bby(bgaVar, new PointF());
                return true;
            }
            bbhVar2.d = bgaVar;
            return true;
        } else {
            if (obj == baa.h) {
                bbh bbhVar3 = this.b;
                if (bbhVar3 instanceof bbu) {
                    bbu bbuVar = (bbu) bbhVar3;
                    bga bgaVar2 = bbuVar.e;
                    bbuVar.e = bgaVar;
                    return true;
                }
            }
            if (obj == baa.i) {
                bbh bbhVar4 = this.b;
                if (bbhVar4 instanceof bbu) {
                    bbu bbuVar2 = (bbu) bbhVar4;
                    bga bgaVar3 = bbuVar2.f;
                    bbuVar2.f = bgaVar;
                    return true;
                }
            }
            if (obj == baa.o) {
                bbh bbhVar5 = this.c;
                if (bbhVar5 == null) {
                    this.c = new bby(bgaVar, new bgb());
                    return true;
                }
                bbhVar5.d = bgaVar;
                return true;
            } else if (obj == baa.p) {
                bbh bbhVar6 = this.d;
                if (bbhVar6 == null) {
                    this.d = new bby(bgaVar, Float.valueOf(0.0f));
                    return true;
                }
                bbhVar6.d = bgaVar;
                return true;
            } else if (obj == baa.c) {
                bbh bbhVar7 = this.e;
                if (bbhVar7 == null) {
                    this.e = new bby(bgaVar, 100);
                    return true;
                }
                bbhVar7.d = bgaVar;
                return true;
            } else if (obj == baa.C) {
                bbh bbhVar8 = this.h;
                if (bbhVar8 == null) {
                    this.h = new bby(bgaVar, Float.valueOf(100.0f));
                    return true;
                }
                bbhVar8.d = bgaVar;
                return true;
            } else if (obj == baa.D) {
                bbh bbhVar9 = this.i;
                if (bbhVar9 == null) {
                    this.i = new bby(bgaVar, Float.valueOf(100.0f));
                    return true;
                }
                bbhVar9.d = bgaVar;
                return true;
            } else if (obj == baa.q) {
                if (this.f == null) {
                    this.f = new bbl(Collections.singletonList(new bfy(Float.valueOf(0.0f))));
                }
                this.f.d = bgaVar;
                return true;
            } else if (obj == baa.r) {
                if (this.g == null) {
                    this.g = new bbl(Collections.singletonList(new bfy(Float.valueOf(0.0f))));
                }
                this.g.d = bgaVar;
                return true;
            } else {
                return false;
            }
        }
    }
}
