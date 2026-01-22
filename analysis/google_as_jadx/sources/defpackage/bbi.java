package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: bbi  reason: default package */
/* loaded from: classes.dex */
public final class bbi extends bbo {
    public bbi(List list) {
        super(list);
    }

    @Override // defpackage.bbh
    public final /* bridge */ /* synthetic */ Object f(bfy bfyVar, float f) {
        return Integer.valueOf(l(bfyVar, f));
    }

    public final int k() {
        return l(d(), b());
    }

    public final int l(bfy bfyVar, float f) {
        Integer num;
        if (bfyVar.b != null && bfyVar.c != null) {
            bga bgaVar = this.d;
            if (bgaVar != null && (num = (Integer) bgaVar.b(bfyVar.g, bfyVar.h.floatValue(), (Integer) bfyVar.b, (Integer) bfyVar.c, f, c(), this.c)) != null) {
                return num.intValue();
            }
            return wp.n(bfs.a(f, 0.0f, 1.0f), ((Integer) bfyVar.b).intValue(), ((Integer) bfyVar.c).intValue());
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
