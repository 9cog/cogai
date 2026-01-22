package defpackage;

import android.graphics.PointF;
import java.util.List;
/* compiled from: PG */
/* renamed from: bbl  reason: default package */
/* loaded from: classes.dex */
public final class bbl extends bbo {
    public bbl(List list) {
        super(list);
    }

    @Override // defpackage.bbh
    public final /* bridge */ /* synthetic */ Object f(bfy bfyVar, float f) {
        return Float.valueOf(l(bfyVar, f));
    }

    public final float k() {
        return l(d(), b());
    }

    final float l(bfy bfyVar, float f) {
        Float f2;
        if (bfyVar.b != null && bfyVar.c != null) {
            bga bgaVar = this.d;
            if (bgaVar != null && (f2 = (Float) bgaVar.b(bfyVar.g, bfyVar.h.floatValue(), (Float) bfyVar.b, (Float) bfyVar.c, f, c(), this.c)) != null) {
                return f2.floatValue();
            }
            float f3 = bfyVar.i;
            if (f3 == -3987645.8f) {
                f3 = ((Float) bfyVar.b).floatValue();
                bfyVar.i = f3;
            }
            float f4 = bfyVar.j;
            if (f4 == -3987645.8f) {
                f4 = ((Float) bfyVar.c).floatValue();
                bfyVar.j = f4;
            }
            PointF pointF = bfs.a;
            return f3 + (f * (f4 - f3));
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
