package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.Collections;
import java.util.List;
/* compiled from: PG */
/* renamed from: bdq  reason: default package */
/* loaded from: classes.dex */
public final class bdq extends bdl {
    private final bal j;
    private final bdm k;

    public bdq(azw azwVar, bdo bdoVar, bdm bdmVar, azj azjVar) {
        super(azwVar, bdoVar);
        this.k = bdmVar;
        bal balVar = new bal(azwVar, this, new bdg("__container", bdoVar.a, false), azjVar);
        this.j = balVar;
        balVar.f(Collections.emptyList(), Collections.emptyList());
    }

    @Override // defpackage.bdl, defpackage.bam
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        super.c(rectF, matrix, z);
        this.j.c(rectF, this.a, z);
    }

    @Override // defpackage.bdl
    public final void j(Canvas canvas, Matrix matrix, int i) {
        this.j.b(canvas, matrix, i);
    }

    @Override // defpackage.bdl
    public final void l(bce bceVar, int i, List list, bce bceVar2) {
        this.j.e(bceVar, i, list, bceVar2);
    }

    @Override // defpackage.bdl
    public final bdx q() {
        bdx q = super.q();
        if (q != null) {
            return q;
        }
        return this.k.q();
    }

    @Override // defpackage.bdl
    public final osh r() {
        osh r = super.r();
        if (r != null) {
            return r;
        }
        return this.k.r();
    }
}
