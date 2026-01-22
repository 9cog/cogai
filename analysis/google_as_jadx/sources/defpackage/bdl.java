package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: PG */
/* renamed from: bdl  reason: default package */
/* loaded from: classes.dex */
public abstract class bdl implements bam, bbc, bcf {
    final Matrix a;
    final azw b;
    final bdo c;
    public bbl d;
    public bdl e;
    public bdl f;
    final bbx g;
    float h;
    BlurMaskFilter i;
    private final Path j = new Path();
    private final Matrix k = new Matrix();
    private final Matrix l = new Matrix();
    private final Paint m = new bai(1);
    private final Paint n = new bai(PorterDuff.Mode.DST_IN, null);
    private final Paint o = new bai(PorterDuff.Mode.DST_OUT, null);
    private final Paint p;
    private final Paint q;
    private final RectF r;
    private final RectF s;
    private final RectF t;
    private final RectF u;
    private final RectF v;
    private List w;
    private final List x;
    private boolean y;
    private nzn z;

    /* JADX WARN: Type inference failed for: r5v18, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.util.List, java.lang.Object] */
    public bdl(azw azwVar, bdo bdoVar) {
        bai baiVar = new bai(1);
        this.p = baiVar;
        this.q = new bai(PorterDuff.Mode.CLEAR);
        this.r = new RectF();
        this.s = new RectF();
        this.t = new RectF();
        this.u = new RectF();
        this.v = new RectF();
        this.a = new Matrix();
        this.x = new ArrayList();
        this.y = true;
        this.h = 0.0f;
        this.b = azwVar;
        this.c = bdoVar;
        String str = bdoVar.c;
        if (bdoVar.u == 3) {
            baiVar.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            baiVar.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        }
        bbx bbxVar = new bbx(bdoVar.h);
        this.g = bbxVar;
        bbxVar.d(this);
        List list = bdoVar.g;
        if (list != null && !list.isEmpty()) {
            nzn nznVar = new nzn(bdoVar.g);
            this.z = nznVar;
            for (bbh bbhVar : nznVar.c) {
                bbhVar.h(this);
            }
            for (bbh bbhVar2 : this.z.a) {
                i(bbhVar2);
                bbhVar2.h(this);
            }
        }
        if (!this.c.r.isEmpty()) {
            bbl bblVar = new bbl(this.c.r);
            this.d = bblVar;
            bblVar.b = true;
            bblVar.h(new bbc() { // from class: bdk
                @Override // defpackage.bbc
                public final void d() {
                    boolean z;
                    bdl bdlVar = bdl.this;
                    if (bdlVar.d.k() == 1.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bdlVar.n(z);
                }
            });
            n(((Float) this.d.e()).floatValue() == 1.0f);
            i(this.d);
            return;
        }
        n(true);
    }

    private final void s() {
        if (this.w == null) {
            if (this.f == null) {
                this.w = Collections.emptyList();
                return;
            }
            this.w = new ArrayList();
            for (bdl bdlVar = this.f; bdlVar != null; bdlVar = bdlVar.f) {
                this.w.add(bdlVar);
            }
        }
    }

    private final void t(Canvas canvas) {
        canvas.drawRect(this.r.left - 1.0f, this.r.top - 1.0f, this.r.right + 1.0f, this.r.bottom + 1.0f, this.q);
        ayz.a();
    }

    private final void u() {
        this.b.invalidateSelf();
    }

    private final void v() {
        wo woVar = this.b.a.l;
        String str = this.c.c;
    }

    @Override // defpackage.bcf
    public void a(Object obj, bga bgaVar) {
        this.g.e(obj, bgaVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012f  */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v56, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v44, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v48, types: [java.util.List, java.lang.Object] */
    @Override // defpackage.bam
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, Matrix matrix, int i) {
        float f;
        Integer num;
        if (this.y && !this.c.s) {
            s();
            this.k.reset();
            this.k.set(matrix);
            int size = this.w.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                this.k.preConcat(((bdl) this.w.get(size)).g.a());
            }
            ayz.a();
            bbh bbhVar = this.g.e;
            int i2 = 100;
            if (bbhVar != null && (num = (Integer) bbhVar.e()) != null) {
                i2 = num.intValue();
            }
            int i3 = (int) ((((i / 255.0f) * i2) / 100.0f) * 255.0f);
            if (!p() && !o()) {
                this.k.preConcat(this.g.a());
                j(canvas, this.k, i3);
                ayz.a();
                ayz.a();
                v();
                return;
            }
            boolean z = false;
            c(this.r, this.k, false);
            RectF rectF = this.r;
            int i4 = 3;
            if (p() && this.c.u != 3) {
                this.u.set(0.0f, 0.0f, 0.0f, 0.0f);
                this.e.c(this.u, matrix, true);
                if (!rectF.intersect(this.u)) {
                    rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                }
            }
            this.k.preConcat(this.g.a());
            RectF rectF2 = this.r;
            Matrix matrix2 = this.k;
            this.t.set(0.0f, 0.0f, 0.0f, 0.0f);
            int i5 = 2;
            if (!o()) {
                f = 0.0f;
            } else {
                int size2 = this.z.b.size();
                int i6 = 0;
                while (true) {
                    if (i6 < size2) {
                        hmf hmfVar = (hmf) this.z.b.get(i6);
                        Path path = (Path) ((bbh) this.z.c.get(i6)).e();
                        if (path != null) {
                            this.j.set(path);
                            this.j.transform(matrix2);
                            int i7 = hmfVar.a;
                            int i8 = i7 - 1;
                            if (i7 != 0) {
                                if (i8 != 0) {
                                    if (i8 == 1) {
                                        break;
                                    } else if (i8 != i5) {
                                        if (i8 == i4) {
                                            break;
                                        }
                                        this.j.computeBounds(this.v, z);
                                        if (i6 != 0) {
                                            this.t.set(this.v);
                                        } else {
                                            RectF rectF3 = this.t;
                                            rectF3.set(Math.min(rectF3.left, this.v.left), Math.min(this.t.top, this.v.top), Math.max(this.t.right, this.v.right), Math.max(this.t.bottom, this.v.bottom));
                                        }
                                    }
                                }
                                if (hmfVar.b) {
                                    break;
                                }
                                this.j.computeBounds(this.v, z);
                                if (i6 != 0) {
                                }
                            } else {
                                throw null;
                            }
                        }
                        i6++;
                        z = false;
                        i4 = 3;
                        i5 = 2;
                    } else if (!rectF2.intersect(this.t)) {
                        f = 0.0f;
                        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                }
                f = 0.0f;
            }
            this.s.set(f, f, canvas.getWidth(), canvas.getHeight());
            canvas.getMatrix(this.l);
            if (!this.l.isIdentity()) {
                Matrix matrix3 = this.l;
                matrix3.invert(matrix3);
                this.l.mapRect(this.s);
            }
            if (!this.r.intersect(this.s)) {
                this.r.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
            ayz.a();
            if (this.r.width() >= 1.0f && this.r.height() >= 1.0f) {
                this.m.setAlpha(255);
                bfx.f(canvas, this.r, this.m);
                ayz.a();
                t(canvas);
                j(canvas, this.k, i3);
                ayz.a();
                if (o()) {
                    Matrix matrix4 = this.k;
                    bfx.f(canvas, this.r, this.n);
                    ayz.a();
                    int i9 = 0;
                    while (i9 < this.z.b.size()) {
                        hmf hmfVar2 = (hmf) this.z.b.get(i9);
                        bbh bbhVar2 = (bbh) this.z.c.get(i9);
                        bbh bbhVar3 = (bbh) this.z.a.get(i9);
                        int i10 = hmfVar2.a;
                        int i11 = i10 - 1;
                        if (i10 != 0) {
                            if (i11 != 0) {
                                if (i11 != 1) {
                                    if (i11 != 2) {
                                        if (i11 == 3 && !this.z.c.isEmpty()) {
                                            int i12 = 0;
                                            while (true) {
                                                if (i12 < this.z.b.size()) {
                                                    if (((hmf) this.z.b.get(i12)).a == 4) {
                                                        i12++;
                                                    }
                                                } else {
                                                    this.m.setAlpha(255);
                                                    canvas.drawRect(this.r, this.m);
                                                    break;
                                                }
                                            }
                                        }
                                    } else if (hmfVar2.b) {
                                        bfx.f(canvas, this.r, this.n);
                                        canvas.drawRect(this.r, this.m);
                                        this.o.setAlpha((int) (((Integer) bbhVar3.e()).intValue() * 2.55f));
                                        this.j.set((Path) bbhVar2.e());
                                        this.j.transform(matrix4);
                                        canvas.drawPath(this.j, this.o);
                                        canvas.restore();
                                    } else {
                                        bfx.f(canvas, this.r, this.n);
                                        this.j.set((Path) bbhVar2.e());
                                        this.j.transform(matrix4);
                                        this.m.setAlpha((int) (((Integer) bbhVar3.e()).intValue() * 2.55f));
                                        canvas.drawPath(this.j, this.m);
                                        canvas.restore();
                                    }
                                } else {
                                    if (i9 == 0) {
                                        this.m.setColor(-16777216);
                                        this.m.setAlpha(255);
                                        canvas.drawRect(this.r, this.m);
                                        i9 = 0;
                                    }
                                    if (hmfVar2.b) {
                                        bfx.f(canvas, this.r, this.o);
                                        canvas.drawRect(this.r, this.m);
                                        this.o.setAlpha((int) (((Integer) bbhVar3.e()).intValue() * 2.55f));
                                        this.j.set((Path) bbhVar2.e());
                                        this.j.transform(matrix4);
                                        canvas.drawPath(this.j, this.o);
                                        canvas.restore();
                                    } else {
                                        this.j.set((Path) bbhVar2.e());
                                        this.j.transform(matrix4);
                                        canvas.drawPath(this.j, this.o);
                                    }
                                }
                            } else if (hmfVar2.b) {
                                bfx.f(canvas, this.r, this.m);
                                canvas.drawRect(this.r, this.m);
                                this.j.set((Path) bbhVar2.e());
                                this.j.transform(matrix4);
                                this.m.setAlpha((int) (((Integer) bbhVar3.e()).intValue() * 2.55f));
                                canvas.drawPath(this.j, this.o);
                                canvas.restore();
                            } else {
                                this.j.set((Path) bbhVar2.e());
                                this.j.transform(matrix4);
                                this.m.setAlpha((int) (((Integer) bbhVar3.e()).intValue() * 2.55f));
                                canvas.drawPath(this.j, this.m);
                            }
                            i9++;
                        } else {
                            throw null;
                        }
                    }
                    canvas.restore();
                    ayz.a();
                }
                if (p()) {
                    bfx.f(canvas, this.r, this.p);
                    ayz.a();
                    t(canvas);
                    this.e.b(canvas, matrix, i3);
                    canvas.restore();
                    ayz.a();
                    ayz.a();
                }
                canvas.restore();
                ayz.a();
            }
            ayz.a();
            v();
            return;
        }
        ayz.a();
    }

    @Override // defpackage.bam
    public void c(RectF rectF, Matrix matrix, boolean z) {
        this.r.set(0.0f, 0.0f, 0.0f, 0.0f);
        s();
        this.a.set(matrix);
        if (z) {
            List list = this.w;
            if (list != null) {
                int size = list.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    this.a.preConcat(((bdl) this.w.get(size)).g.a());
                }
            } else {
                bdl bdlVar = this.f;
                if (bdlVar != null) {
                    this.a.preConcat(bdlVar.g.a());
                }
            }
        }
        this.a.preConcat(this.g.a());
    }

    @Override // defpackage.bbc
    public final void d() {
        u();
    }

    @Override // defpackage.bcf
    public final void e(bce bceVar, int i, List list, bce bceVar2) {
        bdl bdlVar = this.e;
        if (bdlVar != null) {
            bce b = bceVar2.b(bdlVar.g());
            if (bceVar.d(this.e.g(), i)) {
                list.add(b.c(this.e));
            }
            if (bceVar.f(g(), i)) {
                this.e.l(bceVar, bceVar.a(this.e.g(), i) + i, list, b);
            }
        }
        if (bceVar.e(g(), i)) {
            if (!"__container".equals(g())) {
                bceVar2 = bceVar2.b(g());
                if (bceVar.d(g(), i)) {
                    list.add(bceVar2.c(this));
                }
            }
            if (bceVar.f(g(), i)) {
                l(bceVar, i + bceVar.a(g(), i), list, bceVar2);
            }
        }
    }

    @Override // defpackage.bak
    public final String g() {
        return this.c.c;
    }

    public final BlurMaskFilter h(float f) {
        if (this.h == f) {
            return this.i;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.i = blurMaskFilter;
        this.h = f;
        return blurMaskFilter;
    }

    public final void i(bbh bbhVar) {
        if (bbhVar == null) {
            return;
        }
        this.x.add(bbhVar);
    }

    public abstract void j(Canvas canvas, Matrix matrix, int i);

    public final void k(bbh bbhVar) {
        this.x.remove(bbhVar);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List, java.lang.Object] */
    public void m(float f) {
        bbx bbxVar = this.g;
        bbh bbhVar = bbxVar.e;
        if (bbhVar != null) {
            bbhVar.j(f);
        }
        bbh bbhVar2 = bbxVar.h;
        if (bbhVar2 != null) {
            bbhVar2.j(f);
        }
        bbh bbhVar3 = bbxVar.i;
        if (bbhVar3 != null) {
            bbhVar3.j(f);
        }
        bbh bbhVar4 = bbxVar.a;
        if (bbhVar4 != null) {
            bbhVar4.j(f);
        }
        bbh bbhVar5 = bbxVar.b;
        if (bbhVar5 != null) {
            bbhVar5.j(f);
        }
        bbh bbhVar6 = bbxVar.c;
        if (bbhVar6 != null) {
            bbhVar6.j(f);
        }
        bbh bbhVar7 = bbxVar.d;
        if (bbhVar7 != null) {
            bbhVar7.j(f);
        }
        bbl bblVar = bbxVar.f;
        if (bblVar != null) {
            bblVar.j(f);
        }
        bbl bblVar2 = bbxVar.g;
        if (bblVar2 != null) {
            bblVar2.j(f);
        }
        if (this.z != null) {
            for (int i = 0; i < this.z.c.size(); i++) {
                ((bbh) this.z.c.get(i)).j(f);
            }
        }
        bbl bblVar3 = this.d;
        if (bblVar3 != null) {
            bblVar3.j(f);
        }
        bdl bdlVar = this.e;
        if (bdlVar != null) {
            bdlVar.m(f);
        }
        for (int i2 = 0; i2 < this.x.size(); i2++) {
            ((bbh) this.x.get(i2)).j(f);
        }
    }

    public final void n(boolean z) {
        if (z != this.y) {
            this.y = z;
            u();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List, java.lang.Object] */
    final boolean o() {
        nzn nznVar = this.z;
        if (nznVar != null && !nznVar.c.isEmpty()) {
            return true;
        }
        return false;
    }

    final boolean p() {
        if (this.e != null) {
            return true;
        }
        return false;
    }

    public bdx q() {
        return this.c.v;
    }

    public osh r() {
        return this.c.x;
    }

    @Override // defpackage.bak
    public final void f(List list, List list2) {
    }

    public void l(bce bceVar, int i, List list, bce bceVar2) {
    }
}
