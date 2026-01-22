package defpackage;

import java.util.concurrent.Future;
/* compiled from: PG */
/* renamed from: ojl  reason: default package */
/* loaded from: classes.dex */
final class ojl implements ojn {
    private final Future a;

    public ojl(Future future) {
        this.a = future;
    }

    @Override // defpackage.ojn
    public final void b(Throwable th) {
        this.a.cancel(false);
    }

    public final String toString() {
        return "CancelFutureOnCancel[" + this.a + "]";
    }
}
