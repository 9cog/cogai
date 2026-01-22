package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: guu  reason: default package */
/* loaded from: classes.dex */
public final class guu implements acg {
    private final Map a;

    public guu(Map map) {
        this.a = map;
    }

    @Override // defpackage.acg
    public final ace a(Class cls) {
        obt obtVar = (obt) this.a.get(cls);
        hgz.V(obtVar, "expected a non-null reference", new Object[0]);
        return (ace) obtVar.a();
    }

    @Override // defpackage.acg
    public final /* synthetic */ ace b(Class cls, aco acoVar) {
        return wo.g(this, cls);
    }

    @Override // defpackage.acg
    public final /* synthetic */ ace c(ohn ohnVar, aco acoVar) {
        return wo.e(this, ohnVar, acoVar);
    }
}
