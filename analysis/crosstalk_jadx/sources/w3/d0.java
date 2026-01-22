package w3;

import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class d0 implements g0 {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f15847a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f15848b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private h f15849c;

    public d0(Executor executor, h hVar) {
        this.f15847a = executor;
        this.f15849c = hVar;
    }

    @Override // w3.g0
    public final void c(l lVar) {
        if (lVar.m()) {
            synchronized (this.f15848b) {
                if (this.f15849c == null) {
                    return;
                }
                this.f15847a.execute(new c0(this, lVar));
            }
        }
    }
}
