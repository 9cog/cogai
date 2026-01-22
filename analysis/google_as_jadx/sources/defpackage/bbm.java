package defpackage;

import android.graphics.PointF;
import java.util.List;
/* compiled from: PG */
/* renamed from: bbm  reason: default package */
/* loaded from: classes.dex */
public final class bbm extends bbo {
    private final abs e;

    public bbm(List list) {
        super(list);
        abs absVar = (abs) ((bfy) list.get(0)).b;
        int length = absVar != null ? ((int[]) absVar.a).length : 0;
        this.e = new abs(new float[length], new int[length]);
    }

    @Override // defpackage.bbh
    public final /* bridge */ /* synthetic */ Object f(bfy bfyVar, float f) {
        abs absVar = (abs) bfyVar.b;
        abs absVar2 = (abs) bfyVar.c;
        int length = ((int[]) absVar.a).length;
        int length2 = ((int[]) absVar2.a).length;
        if (length == length2) {
            for (int i = 0; i < ((int[]) absVar.a).length; i++) {
                abs absVar3 = this.e;
                float f2 = ((float[]) absVar.b)[i];
                float f3 = ((float[]) absVar2.b)[i];
                PointF pointF = bfs.a;
                ((float[]) absVar3.b)[i] = f2 + ((f3 - f2) * f);
                ((int[]) absVar3.a)[i] = wp.n(f, ((int[]) absVar.a)[i], ((int[]) absVar2.a)[i]);
            }
            return this.e;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + length + " vs " + length2 + ")");
    }
}
