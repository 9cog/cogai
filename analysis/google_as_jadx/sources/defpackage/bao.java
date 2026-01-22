package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: bao  reason: default package */
/* loaded from: classes.dex */
public final class bao implements bam, bbc, bas {
    float a;
    private final Path b;
    private final Paint c;
    private final bdl d;
    private final String e;
    private final boolean f;
    private final List g;
    private final bbh h;
    private final bbh i;
    private bbh j;
    private final azw k;
    private bbh l;
    private bbk m;

    public bao(azw azwVar, bdl bdlVar, bdf bdfVar) {
        Path path = new Path();
        this.b = path;
        this.c = new bai(1);
        this.g = new ArrayList();
        this.d = bdlVar;
        this.e = bdfVar.b;
        this.f = bdfVar.e;
        this.k = azwVar;
        if (bdlVar.q() != null) {
            bbh a = ((bcj) bdlVar.q().a).a();
            this.l = a;
            a.h(this);
            bdlVar.i(this.l);
        }
        if (bdlVar.r() != null) {
            this.m = new bbk(this, bdlVar, bdlVar.r());
        }
        if (bdfVar.c != null) {
            path.setFillType(bdfVar.a);
            bbh a2 = bdfVar.c.a();
            this.h = a2;
            a2.h(this);
            bdlVar.i(a2);
            bbh a3 = bdfVar.d.a();
            this.i = a3;
            a3.h(this);
            bdlVar.i(a3);
            return;
        }
        this.h = null;
        this.i = null;
    }

    @Override // defpackage.bcf
    public final void a(Object obj, bga bgaVar) {
        bbk bbkVar;
        bbk bbkVar2;
        bbk bbkVar3;
        bbk bbkVar4;
        bbk bbkVar5;
        if (obj == baa.a) {
            this.h.d = bgaVar;
        } else if (obj == baa.d) {
            this.i.d = bgaVar;
        } else if (obj == baa.K) {
            bbh bbhVar = this.j;
            if (bbhVar != null) {
                this.d.k(bbhVar);
            }
            bby bbyVar = new bby(bgaVar);
            this.j = bbyVar;
            bbyVar.h(this);
            this.d.i(this.j);
        } else if (obj == baa.j) {
            bbh bbhVar2 = this.l;
            if (bbhVar2 != null) {
                bbhVar2.d = bgaVar;
                return;
            }
            bby bbyVar2 = new bby(bgaVar);
            this.l = bbyVar2;
            bbyVar2.h(this);
            this.d.i(this.l);
        } else if (obj == baa.e && (bbkVar5 = this.m) != null) {
            bbkVar5.b(bgaVar);
        } else if (obj == baa.G && (bbkVar4 = this.m) != null) {
            bbkVar4.f(bgaVar);
        } else if (obj == baa.H && (bbkVar3 = this.m) != null) {
            bbkVar3.c(bgaVar);
        } else if (obj == baa.I && (bbkVar2 = this.m) != null) {
            bbkVar2.e(bgaVar);
        } else if (obj == baa.J && (bbkVar = this.m) != null) {
            bbkVar.g(bgaVar);
        }
    }

    @Override // defpackage.bam
    public final void b(Canvas canvas, Matrix matrix, int i) {
        if (this.f) {
            return;
        }
        bbh bbhVar = this.h;
        this.c.setColor((bfs.e((int) ((((i / 255.0f) * ((Integer) this.i.e()).intValue()) / 100.0f) * 255.0f)) << 24) | (((bbi) bbhVar).k() & 16777215));
        bbh bbhVar2 = this.j;
        if (bbhVar2 != null) {
            this.c.setColorFilter((ColorFilter) bbhVar2.e());
        }
        bbh bbhVar3 = this.l;
        if (bbhVar3 != null) {
            float floatValue = ((Float) bbhVar3.e()).floatValue();
            if (floatValue == 0.0f) {
                this.c.setMaskFilter(null);
            } else if (floatValue != this.a) {
                this.c.setMaskFilter(this.d.h(floatValue));
            }
            this.a = floatValue;
        }
        bbk bbkVar = this.m;
        if (bbkVar != null) {
            bbkVar.a(this.c);
        }
        this.b.reset();
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            this.b.addPath(((bau) this.g.get(i2)).i(), matrix);
        }
        canvas.drawPath(this.b, this.c);
        ayz.a();
    }

    @Override // defpackage.bam
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        this.b.reset();
        for (int i = 0; i < this.g.size(); i++) {
            this.b.addPath(((bau) this.g.get(i)).i(), matrix);
        }
        this.b.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // defpackage.bbc
    public final void d() {
        this.k.invalidateSelf();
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
                this.g.add((bau) bakVar);
            }
        }
    }

    @Override // defpackage.bak
    public final String g() {
        return this.e;
    }
}
