package defpackage;

import java.util.concurrent.CancellationException;
/* compiled from: PG */
/* renamed from: opr  reason: default package */
/* loaded from: classes.dex */
public final class opr extends CancellationException {
    public opr() {
        super("Child of the scoped flow was cancelled");
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        if (okk.a) {
            return super.fillInStackTrace();
        }
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
