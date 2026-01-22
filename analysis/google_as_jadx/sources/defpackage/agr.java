package defpackage;

import kotlinx.coroutines.CancellableContinuationImpl;
/* compiled from: PG */
/* renamed from: agr  reason: default package */
/* loaded from: classes.dex */
public final class agr implements Runnable {
    final /* synthetic */ oeo a;
    final /* synthetic */ agp b;
    final /* synthetic */ ofx c;
    final /* synthetic */ CancellableContinuationImpl d;

    public agr(oeo oeoVar, CancellableContinuationImpl cancellableContinuationImpl, agp agpVar, ofx ofxVar) {
        this.a = oeoVar;
        this.d = cancellableContinuationImpl;
        this.b = agpVar;
        this.c = ofxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ogo.v(this.a.minusKey(oek.b), new agq(this.b, this.d, this.c, null));
        } catch (Throwable th) {
            this.d.A(th);
        }
    }
}
