package defpackage;
/* compiled from: PG */
/* renamed from: ojm  reason: default package */
/* loaded from: classes.dex */
public final class ojm implements ojn {
    private final oft a;

    public ojm(oft oftVar) {
        this.a = oftVar;
    }

    @Override // defpackage.ojn
    public final void b(Throwable th) {
        this.a.a(th);
    }

    public final String toString() {
        String a = okl.a(this.a);
        String b = okl.b(this);
        return "CancelHandler.UserSupplied[" + a + "@" + b + "]";
    }
}
