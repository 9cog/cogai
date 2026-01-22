package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: ncy  reason: default package */
/* loaded from: classes.dex */
public final class ncy implements acg {
    public static final acn a = new ncu();
    private final Map b;
    private final acg c;
    private final acg d;

    public ncy(Map map, acg acgVar, bpd bpdVar) {
        this.b = map;
        this.c = acgVar;
        this.d = new ncw(bpdVar);
    }

    @Override // defpackage.acg
    public final ace a(Class cls) {
        if (this.b.containsKey(cls)) {
            return wo.f(cls);
        }
        return this.c.a(cls);
    }

    @Override // defpackage.acg
    public final ace b(Class cls, aco acoVar) {
        if (this.b.containsKey(cls)) {
            return this.d.b(cls, acoVar);
        }
        return this.c.b(cls, acoVar);
    }

    @Override // defpackage.acg
    public final /* synthetic */ ace c(ohn ohnVar, aco acoVar) {
        return wo.e(this, ohnVar, acoVar);
    }
}
