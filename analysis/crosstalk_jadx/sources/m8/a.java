package m8;

import java.util.concurrent.CancellationException;
/* loaded from: classes.dex */
public final class a extends CancellationException {

    /* renamed from: e  reason: collision with root package name */
    public final transient l8.c<?> f11793e;

    public a(l8.c<?> cVar) {
        super("Flow was aborted, no more elements needed");
        this.f11793e = cVar;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
