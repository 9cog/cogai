package j$.util.stream;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;
/* loaded from: classes2.dex */
final class K1 extends AbstractC0094e2 implements InterfaceC0088d2, InterfaceC0194y2 {
    final /* synthetic */ Supplier b;
    final /* synthetic */ ObjLongConsumer c;
    final /* synthetic */ C0191y d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public K1(Supplier supplier, ObjLongConsumer objLongConsumer, C0191y c0191y) {
        this.b = supplier;
        this.c = objLongConsumer;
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
        this.a = this.d.apply(this.a, ((K1) interfaceC0088d2).a);
    }

    @Override // j$.util.stream.InterfaceC0194y2
    public final /* synthetic */ void j(Long l) {
        F0.i(this, l);
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ void k() {
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final void l(long j) {
        this.a = this.b.get();
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ boolean n() {
        return false;
    }

    @Override // j$.util.stream.InterfaceC0199z2, j$.util.stream.InterfaceC0189x2, java.util.function.IntConsumer
    public final /* synthetic */ void accept(int i) {
        F0.k();
        throw null;
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.nio.channels.c.b(this, longConsumer);
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        j((Long) obj);
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final void accept(long j) {
        this.c.accept(this.a, j);
    }
}
