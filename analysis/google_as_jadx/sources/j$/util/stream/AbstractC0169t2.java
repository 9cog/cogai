package j$.util.stream;

import j$.util.Objects;
import j$.util.function.Consumer$CC;
import j$.util.function.IntConsumer$CC;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
/* renamed from: j$.util.stream.t2  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC0169t2 implements InterfaceC0189x2 {
    protected final InterfaceC0199z2 a;

    public AbstractC0169t2(InterfaceC0199z2 interfaceC0199z2) {
        this.a = (InterfaceC0199z2) Objects.requireNonNull(interfaceC0199z2);
    }

    @Override // j$.util.stream.InterfaceC0199z2, j$.util.stream.InterfaceC0184w2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d) {
        F0.a();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public void k() {
        this.a.k();
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public void l(long j) {
        this.a.l(j);
    }

    @Override // j$.util.stream.InterfaceC0189x2
    public final /* synthetic */ void m(Integer num) {
        F0.g(this, num);
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public boolean n() {
        return this.a.n();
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
}
