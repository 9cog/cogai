package i8;

import java.util.concurrent.CancellationException;
/* loaded from: classes.dex */
public final class r1 extends CancellationException {

    /* renamed from: e  reason: collision with root package name */
    public final transient q1 f9758e;

    public r1(String str, Throwable th, q1 q1Var) {
        super(str);
        this.f9758e = q1Var;
        if (th != null) {
            initCause(th);
        }
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof r1) {
                r1 r1Var = (r1) obj;
                if (!kotlin.jvm.internal.k.a(r1Var.getMessage(), getMessage()) || !kotlin.jvm.internal.k.a(r1Var.f9758e, this.f9758e) || !kotlin.jvm.internal.k.a(r1Var.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        kotlin.jvm.internal.k.b(message);
        int hashCode = ((message.hashCode() * 31) + this.f9758e.hashCode()) * 31;
        Throwable cause = getCause();
        return hashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + this.f9758e;
    }
}
