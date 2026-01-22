package defpackage;

import kotlinx.coroutines.CancellableContinuationImpl;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: omb  reason: default package */
/* loaded from: classes.dex */
public final class omb extends olq {
    private final CancellableContinuationImpl a;

    public omb(CancellableContinuationImpl cancellableContinuationImpl) {
        this.a = cancellableContinuationImpl;
    }

    @Override // defpackage.olq
    public final void a(Throwable th) {
        Object B = e().B();
        boolean z = okk.a;
        if (B instanceof ojv) {
            this.a.bN(obr.j(((ojv) B).b));
        } else {
            this.a.bN(olu.b(B));
        }
    }

    @Override // defpackage.olq
    public final boolean b() {
        return false;
    }
}
