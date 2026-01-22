package defpackage;
/* compiled from: PG */
/* renamed from: osg  reason: default package */
/* loaded from: classes.dex */
final class osg extends okd {
    public static final osg a = new osg();

    private osg() {
    }

    @Override // defpackage.okd
    public final void a(oeo oeoVar, Runnable runnable) {
        osd.a.e(runnable, false);
    }

    @Override // defpackage.okd
    public final void f(oeo oeoVar, Runnable runnable) {
        osd.a.e(runnable, true);
    }

    @Override // defpackage.okd
    public final String toString() {
        return "Dispatchers.IO";
    }
}
