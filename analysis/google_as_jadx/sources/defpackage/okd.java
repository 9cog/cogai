package defpackage;

import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.internal.DispatchedContinuation;
/* compiled from: PG */
/* renamed from: okd  reason: default package */
/* loaded from: classes.dex */
public abstract class okd extends oec implements oek {
    public static final oed c = new oed(oek.b, okc.a);

    public okd() {
        super(oek.b);
    }

    public abstract void a(oeo oeoVar, Runnable runnable);

    public boolean b(oeo oeoVar) {
        return true;
    }

    @Override // defpackage.oek
    public final oei bE(oei oeiVar) {
        return new DispatchedContinuation(this, oeiVar);
    }

    @Override // defpackage.oek
    public final void d(oei oeiVar) {
        CancellableContinuationImpl cancellableContinuationImpl;
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) oeiVar;
        do {
        } while (dispatchedContinuation.f.a == oqx.b);
        Object obj = dispatchedContinuation.f.a;
        if (obj instanceof CancellableContinuationImpl) {
            cancellableContinuationImpl = (CancellableContinuationImpl) obj;
        } else {
            cancellableContinuationImpl = null;
        }
        if (cancellableContinuationImpl != null) {
            cancellableContinuationImpl.o();
        }
    }

    public void f(oeo oeoVar, Runnable runnable) {
        a(oeoVar, runnable);
    }

    @Override // defpackage.oec, defpackage.oel, defpackage.oeo
    public final oel get(oem oemVar) {
        ogo.e(oemVar, "key");
        if (oemVar instanceof oed) {
            oed oedVar = (oed) oemVar;
            if (oedVar.b(getKey())) {
                oel a = oedVar.a(this);
                if (a instanceof oel) {
                    return a;
                }
                return null;
            }
            return null;
        } else if (oek.b == oemVar) {
            return this;
        } else {
            return null;
        }
    }

    @Override // defpackage.oec, defpackage.oeo
    public final oeo minusKey(oem oemVar) {
        ogo.e(oemVar, "key");
        if (oemVar instanceof oed) {
            oed oedVar = (oed) oemVar;
            if (!oedVar.b(getKey()) || oedVar.a(this) == null) {
                return this;
            }
        } else if (oek.b != oemVar) {
            return this;
        }
        return oep.a;
    }

    public String toString() {
        String a = okl.a(this);
        String b = okl.b(this);
        return a + "@" + b;
    }
}
