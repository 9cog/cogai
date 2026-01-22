package w3;

import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class b0 implements g0 {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f15842a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f15843b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private g f15844c;

    public b0(Executor executor, g gVar) {
        this.f15842a = executor;
        this.f15844c = gVar;
    }

    @Override // w3.g0
    public final void c(l lVar) {
        if (lVar.m() || lVar.k()) {
            return;
        }
        synchronized (this.f15843b) {
            if (this.f15844c == null) {
                return;
            }
            this.f15842a.execute(new a0(this, lVar));
        }
    }
}
