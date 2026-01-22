package defpackage;

import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.internal.DispatchedContinuation;
/* compiled from: PG */
/* renamed from: ojq  reason: default package */
/* loaded from: classes.dex */
public final class ojq extends olq {
    public final CancellableContinuationImpl a;

    public ojq(CancellableContinuationImpl cancellableContinuationImpl) {
        this.a = cancellableContinuationImpl;
    }

    @Override // defpackage.olq
    public final void a(Throwable th) {
        Throwable j = this.a.j(e());
        CancellableContinuationImpl cancellableContinuationImpl = this.a;
        if (cancellableContinuationImpl.w()) {
            oei oeiVar = cancellableContinuationImpl.a;
            ogo.c(oeiVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) oeiVar;
            ojc ojcVar = dispatchedContinuation.f;
            while (true) {
                Object obj = ojcVar.a;
                if (ogo.i(obj, oqx.b)) {
                    if (dispatchedContinuation.f.d(oqx.b, j)) {
                        return;
                    }
                } else if (!(obj instanceof Throwable)) {
                    if (dispatchedContinuation.f.d(obj, null)) {
                        break;
                    }
                } else {
                    return;
                }
            }
        }
        cancellableContinuationImpl.A(j);
        cancellableContinuationImpl.p();
    }

    @Override // defpackage.olq
    public final boolean b() {
        return true;
    }
}
