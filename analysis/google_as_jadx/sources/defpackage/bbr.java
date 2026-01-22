package defpackage;

import android.graphics.PointF;
import java.util.List;
/* compiled from: PG */
/* renamed from: bbr  reason: default package */
/* loaded from: classes.dex */
public final class bbr extends bbo {
    private final PointF e;

    public bbr(List list) {
        super(list);
        this.e = new PointF();
    }

    @Override // defpackage.bbh
    public final /* synthetic */ Object f(bfy bfyVar, float f) {
        return g(bfyVar, f, f, f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.bbh
    /* renamed from: k */
    public final PointF g(bfy bfyVar, float f, float f2, float f3) {
        Object obj;
        PointF pointF;
        Object obj2 = bfyVar.b;
        if (obj2 != null && (obj = bfyVar.c) != null) {
            PointF pointF2 = (PointF) obj2;
            PointF pointF3 = (PointF) obj;
            bga bgaVar = this.d;
            if (bgaVar != null && (pointF = (PointF) bgaVar.b(bfyVar.g, bfyVar.h.floatValue(), pointF2, pointF3, f, c(), this.c)) != null) {
                return pointF;
            }
            this.e.set(pointF2.x + (f2 * (pointF3.x - pointF2.x)), pointF2.y + (f3 * (pointF3.y - pointF2.y)));
            return this.e;
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
