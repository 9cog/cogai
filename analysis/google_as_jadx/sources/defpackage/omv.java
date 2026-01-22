package defpackage;

import kotlinx.coroutines.CancellableContinuationImpl;
/* compiled from: PG */
/* renamed from: omv  reason: default package */
/* loaded from: classes.dex */
public final class omv implements omm {
    public Object a = onb.o;
    public CancellableContinuationImpl b;
    public final /* synthetic */ omz c;

    public omv(omz omzVar) {
        this.c = omzVar;
    }

    @Override // defpackage.omm
    public final void x(oqs oqsVar, int i) {
        CancellableContinuationImpl cancellableContinuationImpl = this.b;
        if (cancellableContinuationImpl != null) {
            cancellableContinuationImpl.x(oqsVar, i);
        }
    }
}
