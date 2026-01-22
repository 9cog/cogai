package x5;

import java.io.Closeable;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
final class k0 implements Closeable {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ o f16363e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ k0(o oVar, j0 j0Var) {
        AtomicReference atomicReference;
        this.f16363e = oVar;
        atomicReference = oVar.f16393d;
        b3.r.n(((Thread) atomicReference.getAndSet(Thread.currentThread())) == null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AtomicReference atomicReference;
        atomicReference = this.f16363e.f16393d;
        atomicReference.set(null);
        this.f16363e.d();
    }
}
