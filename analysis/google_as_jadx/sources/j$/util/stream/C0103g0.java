package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.function.IntConsumer;
/* renamed from: j$.util.stream.g0  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0103g0 extends AbstractC0169t2 {
    boolean b;
    C0074b0 c;
    final /* synthetic */ C0092e0 d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0103g0(C0092e0 c0092e0, InterfaceC0199z2 interfaceC0199z2) {
        super(interfaceC0199z2);
        this.d = c0092e0;
        InterfaceC0199z2 interfaceC0199z22 = this.a;
        Objects.requireNonNull(interfaceC0199z22);
        this.c = new C0074b0(interfaceC0199z22);
    }

    @Override // j$.util.stream.InterfaceC0189x2, java.util.function.IntConsumer
    public final void accept(int i) {
        IntStream intStream = (IntStream) ((X0) this.d.n).apply(i);
        if (intStream != null) {
            try {
                boolean z = this.b;
                C0074b0 c0074b0 = this.c;
                if (!z) {
                    intStream.sequential().forEach(c0074b0);
                } else {
                    Spliterator.OfInt spliterator = intStream.sequential().spliterator();
                    while (!this.a.n() && spliterator.tryAdvance((IntConsumer) c0074b0)) {
                    }
                }
            } catch (Throwable th) {
                try {
                    intStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (intStream != null) {
            intStream.close();
        }
    }

    @Override // j$.util.stream.AbstractC0169t2, j$.util.stream.InterfaceC0199z2
    public final void l(long j) {
        this.a.l(-1L);
    }

    @Override // j$.util.stream.AbstractC0169t2, j$.util.stream.InterfaceC0199z2
    public final boolean n() {
        this.b = true;
        return this.a.n();
    }
}
