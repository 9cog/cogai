package j$.util.stream;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* renamed from: j$.util.stream.j2  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
abstract class AbstractC0120j2 extends AbstractC0094e2 implements InterfaceC0088d2 {
    long b;

    public /* synthetic */ void accept(double d) {
        F0.a();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.InterfaceC0088d2
    public final void g(InterfaceC0088d2 interfaceC0088d2) {
        this.b += ((AbstractC0120j2) interfaceC0088d2).b;
    }

    @Override // j$.util.stream.AbstractC0094e2, java.util.function.Supplier
    public final Object get() {
        return Long.valueOf(this.b);
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ void k() {
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final void l(long j) {
        this.b = 0L;
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ boolean n() {
        return false;
    }

    public /* synthetic */ void accept(int i) {
        F0.k();
        throw null;
    }

    public /* synthetic */ void accept(long j) {
        F0.l();
        throw null;
    }
}
