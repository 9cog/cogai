package defpackage;

import android.graphics.PointF;
import java.util.List;
/* compiled from: PG */
/* renamed from: bbn  reason: default package */
/* loaded from: classes.dex */
public final class bbn extends bbo {
    public bbn(List list) {
        super(list);
    }

    @Override // defpackage.bbh
    public final /* bridge */ /* synthetic */ Object f(bfy bfyVar, float f) {
        return Integer.valueOf(k(bfyVar, f));
    }

    public final int k(bfy bfyVar, float f) {
        Integer num;
        if (bfyVar.b != null && bfyVar.c != null) {
            bga bgaVar = this.d;
            if (bgaVar != null && (num = (Integer) bgaVar.b(bfyVar.g, bfyVar.h.floatValue(), (Integer) bfyVar.b, (Integer) bfyVar.c, f, c(), this.c)) != null) {
                return num.intValue();
            }
            int i = bfyVar.k;
            if (i == 784923401) {
                i = ((Integer) bfyVar.b).intValue();
                bfyVar.k = i;
            }
            int i2 = bfyVar.l;
            if (i2 == 784923401) {
                i2 = ((Integer) bfyVar.c).intValue();
                bfyVar.l = i2;
            }
            PointF pointF = bfs.a;
            return (int) (i + (f * (i2 - i)));
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
