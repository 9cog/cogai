package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ajz  reason: default package */
/* loaded from: classes.dex */
public final class ajz extends RuntimeException {
    public final aka a;
    public final Throwable b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajz(aka akaVar, Throwable th) {
        super(th);
        ogo.e(akaVar, "callbackName");
        this.a = akaVar;
        this.b = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.b;
    }
}
