package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
/* compiled from: PG */
/* renamed from: bba  reason: default package */
/* loaded from: classes.dex */
public final class bba extends baj {
    private final bdl d;
    private final String e;
    private final boolean f;
    private final bbh g;
    private bbh h;

    public bba(azw azwVar, bdl bdlVar, bdi bdiVar) {
        super(azwVar, bdlVar, wo.r(bdiVar.i), wo.q(bdiVar.j), bdiVar.g, bdiVar.e, bdiVar.f, bdiVar.c, bdiVar.b);
        this.d = bdlVar;
        this.e = bdiVar.a;
        this.f = bdiVar.h;
        bbh a = bdiVar.d.a();
        this.g = a;
        a.h(this);
        bdlVar.i(a);
    }

    @Override // defpackage.baj, defpackage.bcf
    public final void a(Object obj, bga bgaVar) {
        super.a(obj, bgaVar);
        if (obj == baa.b) {
            this.g.d = bgaVar;
        } else if (obj == baa.K) {
            bbh bbhVar = this.h;
            if (bbhVar != null) {
                this.d.k(bbhVar);
            }
            bby bbyVar = new bby(bgaVar);
            this.h = bbyVar;
            bbyVar.h(this);
            this.d.i(this.g);
        }
    }

    @Override // defpackage.baj, defpackage.bam
    public final void b(Canvas canvas, Matrix matrix, int i) {
        if (this.f) {
            return;
        }
        this.b.setColor(((bbi) this.g).k());
        bbh bbhVar = this.h;
        if (bbhVar != null) {
            this.b.setColorFilter((ColorFilter) bbhVar.e());
        }
        super.b(canvas, matrix, i);
    }

    @Override // defpackage.bak
    public final String g() {
        return this.e;
    }
}
