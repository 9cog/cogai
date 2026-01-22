package defpackage;

import android.content.Context;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ndc  reason: default package */
/* loaded from: classes.dex */
public final class ndc implements acg {
    final /* synthetic */ Context a;

    public ndc(Context context) {
        this.a = context;
    }

    @Override // defpackage.acg
    public final /* synthetic */ ace a(Class cls) {
        return wo.f(cls);
    }

    @Override // defpackage.acg
    public final ace b(Class cls, aco acoVar) {
        ndp ndpVar = new ndp(acoVar);
        chy cA = ((ndd) mic.G(this.a, ndd.class)).cA();
        cA.a = ndpVar;
        ogl.T(cA.a, ndp.class);
        return new nde(new bjy((bkc) cA.b), ndpVar);
    }

    @Override // defpackage.acg
    public final /* synthetic */ ace c(ohn ohnVar, aco acoVar) {
        return wo.e(this, ohnVar, acoVar);
    }
}
