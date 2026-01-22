package defpackage;
/* compiled from: PG */
/* renamed from: oqw  reason: default package */
/* loaded from: classes.dex */
public final class oqw extends RuntimeException {
    private final transient oeo a;

    public oqw(oeo oeoVar) {
        this.a = oeoVar;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.a.toString();
    }
}
