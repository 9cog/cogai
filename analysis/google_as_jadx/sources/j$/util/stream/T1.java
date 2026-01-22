package j$.util.stream;

import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
/* loaded from: classes2.dex */
final class T1 implements InterfaceC0088d2 {
    private boolean a;
    private Object b;
    final /* synthetic */ BinaryOperator c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public T1(BinaryOperator binaryOperator) {
        this.c = binaryOperator;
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
        T1 t1 = (T1) interfaceC0088d2;
        if (!t1.a) {
            accept(t1.b);
        }
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.a) {
            return Optional.empty();
        }
        return Optional.of(this.b);
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ void k() {
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final void l(long j) {
        this.a = true;
        this.b = null;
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

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ void accept(long j) {
        F0.l();
        throw null;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.a) {
            this.a = false;
            this.b = obj;
            return;
        }
        this.b = this.c.apply(this.b, obj);
    }
}
