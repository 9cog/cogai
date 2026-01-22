package j$.util.stream;

import j$.util.Objects;
import java.util.function.DoubleConsumer;
/* loaded from: classes2.dex */
final class E extends AbstractC0164s2 {
    boolean b;
    C0186x c;
    final /* synthetic */ F d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(F f, InterfaceC0199z2 interfaceC0199z2) {
        super(interfaceC0199z2);
        this.d = f;
        InterfaceC0199z2 interfaceC0199z22 = this.a;
        Objects.requireNonNull(interfaceC0199z22);
        this.c = new C0186x(interfaceC0199z22);
    }

    @Override // j$.util.stream.InterfaceC0184w2, java.util.function.DoubleConsumer
    public final void accept(double d) {
        DoubleStream doubleStream = (DoubleStream) ((C0067a) this.d.n).apply(d);
        if (doubleStream != null) {
            try {
                boolean z = this.b;
                C0186x c0186x = this.c;
                if (!z) {
                    doubleStream.sequential().forEach(c0186x);
                } else {
                    j$.util.P spliterator = doubleStream.sequential().spliterator();
                    while (!this.a.n() && spliterator.tryAdvance((DoubleConsumer) c0186x)) {
                    }
                }
            } catch (Throwable th) {
                try {
                    doubleStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (doubleStream != null) {
            doubleStream.close();
        }
    }

    @Override // j$.util.stream.AbstractC0164s2, j$.util.stream.InterfaceC0199z2
    public final void l(long j) {
        this.a.l(-1L);
    }

    @Override // j$.util.stream.AbstractC0164s2, j$.util.stream.InterfaceC0199z2
    public final boolean n() {
        this.b = true;
        return this.a.n();
    }
}
