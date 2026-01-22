package w3;

import java.util.concurrent.CountDownLatch;
/* loaded from: classes.dex */
final class r<T> implements s<T> {

    /* renamed from: a  reason: collision with root package name */
    private final CountDownLatch f15870a = new CountDownLatch(1);

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ r(q qVar) {
    }

    @Override // w3.h
    public final void a(T t9) {
        this.f15870a.countDown();
    }

    @Override // w3.e
    public final void b() {
        this.f15870a.countDown();
    }

    public final void c() {
        this.f15870a.await();
    }

    @Override // w3.g
    public final void d(Exception exc) {
        this.f15870a.countDown();
    }
}
