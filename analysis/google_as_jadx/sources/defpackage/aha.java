package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: aha  reason: default package */
/* loaded from: classes.dex */
public final class aha implements oel {
    public static final omn c = new omn();
    public final oek a;
    public final AtomicInteger b;

    public aha(oek oekVar) {
        ogo.e(oekVar, "transactionDispatcher");
        this.a = oekVar;
        this.b = new AtomicInteger(0);
    }

    public final void a() {
        if (this.b.decrementAndGet() >= 0) {
            return;
        }
        throw new IllegalStateException("Transaction was never started or was already released.");
    }

    @Override // defpackage.oeo
    public final Object fold(Object obj, ofx ofxVar) {
        return ogl.J(this, obj, ofxVar);
    }

    @Override // defpackage.oel, defpackage.oeo
    public final oel get(oem oemVar) {
        return ogl.K(this, oemVar);
    }

    @Override // defpackage.oel
    public final oem getKey() {
        return c;
    }

    @Override // defpackage.oeo
    public final oeo minusKey(oem oemVar) {
        return ogl.L(this, oemVar);
    }

    @Override // defpackage.oeo
    public final oeo plus(oeo oeoVar) {
        return ogl.M(this, oeoVar);
    }
}
