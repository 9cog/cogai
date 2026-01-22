package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;
/* compiled from: PG */
/* renamed from: baw  reason: default package */
/* loaded from: classes.dex */
public final class baw implements bbc, bas, bau {
    private final String c;
    private final boolean d;
    private final azw e;
    private final bbh f;
    private final bbh g;
    private final bbh h;
    private boolean j;
    private final Path a = new Path();
    private final RectF b = new RectF();
    private final bdx k = new bdx();
    private bbh i = null;

    public baw(azw azwVar, bdl bdlVar, bdb bdbVar) {
        this.c = bdbVar.a;
        this.d = bdbVar.e;
        this.e = azwVar;
        bbh a = bdbVar.b.a();
        this.f = a;
        bbh a2 = bdbVar.c.a();
        this.g = a2;
        bbh a3 = bdbVar.d.a();
        this.h = a3;
        bdlVar.i(a);
        bdlVar.i(a2);
        bdlVar.i(a3);
        a.h(this);
        a2.h(this);
        a3.h(this);
    }

    @Override // defpackage.bcf
    public final void a(Object obj, bga bgaVar) {
        bbh bbhVar;
        if (obj == baa.l) {
            bbhVar = this.g;
        } else if (obj == baa.n) {
            bbhVar = this.f;
        } else if (obj == baa.m) {
            bbhVar = this.h;
        } else {
            return;
        }
        bbhVar.d = bgaVar;
    }

    @Override // defpackage.bbc
    public final void d() {
        this.j = false;
        this.e.invalidateSelf();
    }

    @Override // defpackage.bcf
    public final void e(bce bceVar, int i, List list, bce bceVar2) {
        bfs.d(bceVar, i, list, bceVar2, this);
    }

    @Override // defpackage.bak
    public final void f(List list, List list2) {
        for (int i = 0; i < list.size(); i++) {
            bak bakVar = (bak) list.get(i);
            if (bakVar instanceof bbb) {
                bbb bbbVar = (bbb) bakVar;
                if (bbbVar.e == 1) {
                    this.k.d(bbbVar);
                    bbbVar.a(this);
                }
            }
            if (bakVar instanceof bay) {
                this.i = ((bay) bakVar).a;
            }
        }
    }

    @Override // defpackage.bak
    public final String g() {
        return this.c;
    }

    @Override // defpackage.bau
    public final Path i() {
        bbh bbhVar;
        if (this.j) {
            return this.a;
        }
        this.a.reset();
        if (this.d) {
            this.j = true;
            return this.a;
        }
        PointF pointF = (PointF) this.g.e();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        float k = ((bbl) this.h).k();
        if (k == 0.0f && (bbhVar = this.i) != null) {
            k = Math.min(((Float) bbhVar.e()).floatValue(), Math.min(f, f2));
        }
        float min = Math.min(f, f2);
        if (k > min) {
            k = min;
        }
        PointF pointF2 = (PointF) this.f.e();
        this.a.moveTo(pointF2.x + f, (pointF2.y - f2) + k);
        this.a.lineTo(pointF2.x + f, (pointF2.y + f2) - k);
        int i = (k > 0.0f ? 1 : (k == 0.0f ? 0 : -1));
        if (i > 0) {
            float f3 = k + k;
            this.b.set((pointF2.x + f) - f3, (pointF2.y + f2) - f3, pointF2.x + f, pointF2.y + f2);
            this.a.arcTo(this.b, 0.0f, 90.0f, false);
        }
        this.a.lineTo((pointF2.x - f) + k, pointF2.y + f2);
        if (i > 0) {
            float f4 = k + k;
            this.b.set(pointF2.x - f, (pointF2.y + f2) - f4, (pointF2.x - f) + f4, pointF2.y + f2);
            this.a.arcTo(this.b, 90.0f, 90.0f, false);
        }
        this.a.lineTo(pointF2.x - f, (pointF2.y - f2) + k);
        if (i > 0) {
            float f5 = k + k;
            this.b.set(pointF2.x - f, pointF2.y - f2, (pointF2.x - f) + f5, (pointF2.y - f2) + f5);
            this.a.arcTo(this.b, 180.0f, 90.0f, false);
        }
        this.a.lineTo((pointF2.x + f) - k, pointF2.y - f2);
        if (i > 0) {
            float f6 = k + k;
            this.b.set((pointF2.x + f) - f6, pointF2.y - f2, pointF2.x + f, (pointF2.y - f2) + f6);
            this.a.arcTo(this.b, 270.0f, 90.0f, false);
        }
        this.a.close();
        this.k.e(this.a);
        this.j = true;
        return this.a;
    }
}
