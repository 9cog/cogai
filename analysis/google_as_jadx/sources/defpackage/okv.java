package defpackage;
/* compiled from: PG */
/* renamed from: okv  reason: default package */
/* loaded from: classes.dex */
public final class okv implements ojn {
    private final oku a;

    public okv(oku okuVar) {
        this.a = okuVar;
    }

    @Override // defpackage.ojn
    public final void b(Throwable th) {
        this.a.bC();
    }

    public final String toString() {
        return "DisposeOnCancel[" + this.a + "]";
    }
}
