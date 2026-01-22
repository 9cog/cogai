package defpackage;
/* compiled from: PG */
/* renamed from: loo  reason: default package */
/* loaded from: classes.dex */
public final class loo extends Exception {
    public loo(Throwable th, lpd lpdVar, StackTraceElement[] stackTraceElementArr) {
        super(lpdVar.toString(), th);
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }
}
