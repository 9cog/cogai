package defpackage;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;
/* compiled from: PG */
/* renamed from: bbq  reason: default package */
/* loaded from: classes.dex */
public final class bbq extends bbo {
    private final PointF e;
    private final float[] f;
    private final PathMeasure g;
    private bbp h;

    public bbq(List list) {
        super(list);
        this.e = new PointF();
        this.f = new float[2];
        this.g = new PathMeasure();
    }

    @Override // defpackage.bbh
    public final /* bridge */ /* synthetic */ Object f(bfy bfyVar, float f) {
        PointF pointF;
        bbp bbpVar = (bbp) bfyVar;
        Path path = bbpVar.a;
        if (path == null) {
            return (PointF) bfyVar.b;
        }
        bga bgaVar = this.d;
        if (bgaVar != null && (pointF = (PointF) bgaVar.b(bbpVar.g, bbpVar.h.floatValue(), (PointF) bbpVar.b, (PointF) bbpVar.c, c(), f, this.c)) != null) {
            return pointF;
        }
        if (this.h != bbpVar) {
            this.g.setPath(path, false);
            this.h = bbpVar;
        }
        PathMeasure pathMeasure = this.g;
        pathMeasure.getPosTan(f * pathMeasure.getLength(), this.f, null);
        PointF pointF2 = this.e;
        float[] fArr = this.f;
        pointF2.set(fArr[0], fArr[1]);
        return this.e;
    }
}
