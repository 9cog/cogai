package j$.util.stream;

import j$.util.function.Consumer$CC;
import j$.util.function.IntConsumer$CC;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.ObjIntConsumer;
import java.util.function.Supplier;
/* renamed from: j$.util.stream.a2  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0070a2 extends AbstractC0094e2 implements InterfaceC0088d2, InterfaceC0189x2 {
    final /* synthetic */ Supplier b;
    final /* synthetic */ ObjIntConsumer c;
    final /* synthetic */ C0191y d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0070a2(Supplier supplier, ObjIntConsumer objIntConsumer, C0191y c0191y) {
        this.b = supplier;
        this.c = objIntConsumer;
        this.d = c0191y;
    }

    @Override // j$.util.stream.InterfaceC0199z2, j$.util.stream.InterfaceC0184w2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d) {
        F0.a();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.InterfaceC0088d2
    public final void g(InterfaceC0088d2 interfaceC0088d2) {
        this.a = this.d.apply(this.a, ((C0070a2) interfaceC0088d2).a);
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ void k() {
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final void l(long j) {
        this.a = this.b.get();
    }

    @Override // j$.util.stream.InterfaceC0189x2
    public final /* synthetic */ void m(Integer num) {
        F0.g(this, num);
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ boolean n() {
        return false;
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ void accept(long j) {
        F0.l();
        throw null;
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return IntConsumer$CC.$default$andThen(this, intConsumer);
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        m((Integer) obj);
    }

    @Override // j$.util.stream.InterfaceC0199z2, j$.util.stream.InterfaceC0189x2, java.util.function.IntConsumer
    public final void accept(int i) {
        this.c.accept(this.a, i);
    }
}
