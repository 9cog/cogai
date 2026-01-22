package defpackage;
/* compiled from: PG */
/* renamed from: omj  reason: default package */
/* loaded from: classes.dex */
public final class omj extends okd {
    public static final /* synthetic */ int a = 0;

    static {
        new omj();
    }

    private omj() {
    }

    @Override // defpackage.okd
    public final void a(oeo oeoVar, Runnable runnable) {
        omo omoVar = (omo) oeoVar.get(omo.a);
        if (omoVar != null) {
            omoVar.b = true;
            return;
        }
        throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
    }

    @Override // defpackage.okd
    public final boolean b(oeo oeoVar) {
        return false;
    }

    @Override // defpackage.okd
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
