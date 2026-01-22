package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: bbw  reason: default package */
/* loaded from: classes.dex */
public final class bbw extends bbo {
    public bbw(List list) {
        super(list);
    }

    @Override // defpackage.bbh
    public final /* bridge */ /* synthetic */ Object f(bfy bfyVar, float f) {
        Object obj;
        float floatValue;
        bcb bcbVar;
        bga bgaVar = this.d;
        if (bgaVar != null) {
            float f2 = bfyVar.g;
            Float f3 = bfyVar.h;
            if (f3 == null) {
                floatValue = Float.MAX_VALUE;
            } else {
                floatValue = f3.floatValue();
            }
            bcb bcbVar2 = (bcb) bfyVar.b;
            Object obj2 = bfyVar.c;
            if (obj2 == null) {
                bcbVar = bcbVar2;
            } else {
                bcbVar = (bcb) obj2;
            }
            return (bcb) bgaVar.b(f2, floatValue, bcbVar2, bcbVar, f, b(), this.c);
        } else if (f == 1.0f && (obj = bfyVar.c) != null) {
            return (bcb) obj;
        } else {
            return (bcb) bfyVar.b;
        }
    }
}
