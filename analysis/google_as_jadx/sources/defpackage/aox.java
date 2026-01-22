package defpackage;
/* compiled from: PG */
/* renamed from: aox  reason: default package */
/* loaded from: classes.dex */
public final class aox extends okd {
    public static final aox a = new aox();
    private static final okd d = oks.a;

    private aox() {
    }

    @Override // defpackage.okd
    public final void a(oeo oeoVar, Runnable runnable) {
        ogo.e(oeoVar, "context");
        ogo.e(runnable, "block");
        d.a(oeoVar, runnable);
    }

    @Override // defpackage.okd
    public final boolean b(oeo oeoVar) {
        ogo.e(oeoVar, "context");
        return true;
    }
}
