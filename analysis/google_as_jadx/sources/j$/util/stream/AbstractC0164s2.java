package j$.util.stream;

import j$.util.Objects;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
/* renamed from: j$.util.stream.s2  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC0164s2 implements InterfaceC0184w2 {
    protected final InterfaceC0199z2 a;

    public AbstractC0164s2(InterfaceC0199z2 interfaceC0199z2) {
        this.a = (InterfaceC0199z2) Objects.requireNonNull(interfaceC0199z2);
    }

    @Override // j$.util.stream.InterfaceC0199z2, j$.util.stream.InterfaceC0189x2, java.util.function.IntConsumer
    public final /* synthetic */ void accept(int i) {
        F0.k();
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

    @Override // j$.util.stream.InterfaceC0199z2
    public boolean n() {
        return this.a.n();
    }

    @Override // j$.util.stream.InterfaceC0184w2
    public final /* synthetic */ void q(Double d) {
        F0.e(this, d);
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ void accept(long j) {
        F0.l();
        throw null;
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return j$.nio.channels.c.a(this, doubleConsumer);
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        q((Double) obj);
    }
}
