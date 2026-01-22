package j$.util.stream;

import java.util.function.DoubleConsumer;
/* loaded from: classes2.dex */
final class T extends X implements InterfaceC0184w2 {
    final DoubleConsumer b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public T(DoubleConsumer doubleConsumer, boolean z) {
        super(z);
        this.b = doubleConsumer;
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        q((Double) obj);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return j$.nio.channels.c.a(this, doubleConsumer);
    }

    @Override // j$.util.stream.InterfaceC0184w2
    public final /* synthetic */ void q(Double d) {
        F0.e(this, d);
    }

    @Override // j$.util.stream.X, j$.util.stream.InterfaceC0199z2, j$.util.stream.InterfaceC0184w2, java.util.function.DoubleConsumer
    public final void accept(double d) {
        this.b.accept(d);
    }
}
