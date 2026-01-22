package w3;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
final class z implements g0 {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f15883a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f15884b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private f f15885c;

    public z(Executor executor, f fVar) {
        this.f15883a = executor;
        this.f15885c = fVar;
    }

    @Override // w3.g0
    public final void c(l lVar) {
        synchronized (this.f15884b) {
            if (this.f15885c == null) {
                return;
            }
            this.f15883a.execute(new y(this, lVar));
        }
    }
}
