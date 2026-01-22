package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
/* compiled from: PG */
/* renamed from: bax  reason: default package */
/* loaded from: classes.dex */
public final class bax implements bam, bau, bar, bbc, bas {
    private final Matrix a = new Matrix();
    private final Path b = new Path();
    private final azw c;
    private final bdl d;
    private final String e;
    private final boolean f;
    private final bbh g;
    private final bbh h;
    private final bbx i;
    private bal j;

    public bax(azw azwVar, bdl bdlVar, bdc bdcVar) {
        this.c = azwVar;
        this.d = bdlVar;
        this.e = bdcVar.a;
        this.f = bdcVar.e;
        bbh a = bdcVar.b.a();
        this.g = a;
        bdlVar.i(a);
        a.h(this);
        bbh a2 = bdcVar.c.a();
        this.h = a2;
        bdlVar.i(a2);
        a2.h(this);
        bbx bbxVar = new bbx(bdcVar.d);
        this.i = bbxVar;
        bbxVar.c(bdlVar);
        bbxVar.d(this);
    }

    @Override // defpackage.bcf
    public final void a(Object obj, bga bgaVar) {
        bbh bbhVar;
        if (!this.i.e(obj, bgaVar)) {
            if (obj == baa.u) {
                bbhVar = this.g;
            } else if (obj == baa.v) {
                bbhVar = this.h;
            } else {
                return;
            }
            bbhVar.d = bgaVar;
        }
    }

    @Override // defpackage.bam
    public final void b(Canvas canvas, Matrix matrix, int i) {
        float floatValue = ((Float) this.g.e()).floatValue();
        float floatValue2 = ((Float) this.h.e()).floatValue();
        float floatValue3 = ((Float) this.i.h.e()).floatValue() / 100.0f;
        float floatValue4 = ((Float) this.i.i.e()).floatValue() / 100.0f;
        int i2 = (int) floatValue;
        while (true) {
            i2--;
            if (i2 >= 0) {
                this.a.set(matrix);
                float f = i2;
                this.a.preConcat(this.i.b(f + floatValue2));
                PointF pointF = bfs.a;
                this.j.b(canvas, this.a, (int) (i * (((f / floatValue) * (floatValue4 - floatValue3)) + floatValue3)));
            } else {
                return;
            }
        }
    }

    @Override // defpackage.bam
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        this.j.c(rectF, matrix, z);
    }

    @Override // defpackage.bbc
    public final void d() {
        this.c.invalidateSelf();
    }

    @Override // defpackage.bcf
    public final void e(bce bceVar, int i, List list, bce bceVar2) {
        bfs.d(bceVar, i, list, bceVar2, this);
        for (int i2 = 0; i2 < this.j.a.size(); i2++) {
            bak bakVar = (bak) this.j.a.get(i2);
            if (bakVar instanceof bas) {
                bfs.d(bceVar, i, list, bceVar2, (bas) bakVar);
            }
        }
    }

    @Override // defpackage.bak
    public final void f(List list, List list2) {
        this.j.f(list, list2);
    }

    @Override // defpackage.bak
    public final String g() {
        return this.e;
    }

    @Override // defpackage.bar
    public final void h(ListIterator listIterator) {
        if (this.j == null) {
            while (listIterator.hasPrevious() && listIterator.previous() != this) {
            }
            ArrayList arrayList = new ArrayList();
            while (listIterator.hasPrevious()) {
                arrayList.add((bak) listIterator.previous());
                listIterator.remove();
            }
            Collections.reverse(arrayList);
            this.j = new bal(this.c, this.d, "Repeater", this.f, arrayList, null);
        }
    }

    @Override // defpackage.bau
    public final Path i() {
        Path i = this.j.i();
        this.b.reset();
        float floatValue = ((Float) this.g.e()).floatValue();
        float floatValue2 = ((Float) this.h.e()).floatValue();
        int i2 = (int) floatValue;
        while (true) {
            i2--;
            if (i2 >= 0) {
                this.a.set(this.i.b(i2 + floatValue2));
                this.b.addPath(i, this.a);
            } else {
                return this.b;
            }
        }
    }
}
