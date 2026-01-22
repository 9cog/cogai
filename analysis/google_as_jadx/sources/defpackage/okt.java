package defpackage;

import java.util.concurrent.Future;
/* compiled from: PG */
/* renamed from: okt  reason: default package */
/* loaded from: classes.dex */
final class okt implements oku {
    private final Future a;

    public okt(Future future) {
        this.a = future;
    }

    @Override // defpackage.oku
    public final void bC() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + "]";
    }
}
