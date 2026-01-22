package defpackage;

import android.graphics.PointF;
import java.util.List;
/* compiled from: PG */
/* renamed from: bbs  reason: default package */
/* loaded from: classes.dex */
public final class bbs extends bbo {
    private final bgb e;

    public bbs(List list) {
        super(list);
        this.e = new bgb();
    }

    @Override // defpackage.bbh
    public final /* bridge */ /* synthetic */ Object f(bfy bfyVar, float f) {
        Object obj;
        bgb bgbVar;
        Object obj2 = bfyVar.b;
        if (obj2 != null && (obj = bfyVar.c) != null) {
            bgb bgbVar2 = (bgb) obj2;
            bgb bgbVar3 = (bgb) obj;
            bga bgaVar = this.d;
            if (bgaVar != null && (bgbVar = (bgb) bgaVar.b(bfyVar.g, bfyVar.h.floatValue(), bgbVar2, bgbVar3, f, c(), this.c)) != null) {
                return bgbVar;
            }
            bgb bgbVar4 = this.e;
            float f2 = bgbVar2.a;
            float f3 = bgbVar3.a;
            PointF pointF = bfs.a;
            float f4 = bgbVar2.b;
            bgbVar4.a = f2 + ((f3 - f2) * f);
            bgbVar4.b = f4 + (f * (bgbVar3.b - f4));
            return this.e;
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
