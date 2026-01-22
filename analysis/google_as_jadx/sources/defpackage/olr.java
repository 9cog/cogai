package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: olr  reason: default package */
/* loaded from: classes.dex */
public final class olr extends olq {
    private final olt a;
    private final ols b;
    private final ojs c;
    private final Object h;

    public olr(olt oltVar, ols olsVar, ojs ojsVar, Object obj) {
        this.a = oltVar;
        this.b = olsVar;
        this.c = ojsVar;
        this.h = obj;
    }

    @Override // defpackage.olq
    public final void a(Throwable th) {
        boolean z = okk.a;
        olt oltVar = this.a;
        ols olsVar = this.b;
        ojs ojsVar = this.c;
        ojs F = oltVar.F(ojsVar);
        Object obj = this.h;
        if (F == null || !oltVar.P(olsVar, F, obj)) {
            olsVar.a.j(2);
            ojs F2 = oltVar.F(ojsVar);
            if (F2 != null && oltVar.P(olsVar, F2, obj)) {
                return;
            }
            oltVar.bR(oltVar.z(olsVar, obj));
        }
    }

    @Override // defpackage.olq
    public final boolean b() {
        return false;
    }
}
