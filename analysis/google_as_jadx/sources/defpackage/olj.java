package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: olj  reason: default package */
/* loaded from: classes.dex */
public final class olj extends olq {
    private final oft a;
    private final oiz b = new oiz(false, ojd.a);

    public olj(oft oftVar) {
        this.a = oftVar;
    }

    @Override // defpackage.olq
    public final void a(Throwable th) {
        if (this.b.a(false, true)) {
            this.a.a(th);
        }
    }

    @Override // defpackage.olq
    public final boolean b() {
        return true;
    }
}
