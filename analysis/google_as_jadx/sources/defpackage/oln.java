package defpackage;

import java.util.concurrent.CancellationException;
/* compiled from: PG */
/* renamed from: oln  reason: default package */
/* loaded from: classes.dex */
public final class oln extends CancellationException implements ojy {
    public final transient olm a;

    public oln(String str, Throwable th, olm olmVar) {
        super(str);
        this.a = olmVar;
        if (th != null) {
            initCause(th);
        }
    }

    @Override // defpackage.ojy
    public final /* bridge */ /* synthetic */ Throwable a() {
        if (okk.a) {
            String message = getMessage();
            ogo.b(message);
            return new oln(message, this, this.a);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof oln) {
            oln olnVar = (oln) obj;
            if (ogo.i(olnVar.getMessage(), getMessage()) && ogo.i(olnVar.a, this.a)) {
                if (ogo.i(olnVar.getCause(), getCause())) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        if (okk.a) {
            return super.fillInStackTrace();
        }
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        int i;
        String message = getMessage();
        ogo.b(message);
        int hashCode = (message.hashCode() * 31) + this.a.hashCode();
        Throwable cause = getCause();
        if (cause != null) {
            i = cause.hashCode();
        } else {
            i = 0;
        }
        return (hashCode * 31) + i;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String cancellationException = super.toString();
        return cancellationException + "; job=" + this.a;
    }
}
