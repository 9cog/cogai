package w3;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
final class x implements g0 {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f15878a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f15879b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private e f15880c;

    public x(Executor executor, e eVar) {
        this.f15878a = executor;
        this.f15880c = eVar;
    }

    @Override // w3.g0
    public final void c(l lVar) {
        if (lVar.k()) {
            synchronized (this.f15879b) {
                if (this.f15880c == null) {
                    return;
                }
                this.f15878a.execute(new w(this));
            }
        }
    }
}
