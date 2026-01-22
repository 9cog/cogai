package j$.util.stream;

import j$.util.Objects;
import java.util.function.DoubleConsumer;
import java.util.function.LongConsumer;
/* renamed from: j$.util.stream.l2  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0130l2 extends AbstractC0179v2 {
    public final /* synthetic */ int b = 1;
    boolean c;
    Object d;
    final /* synthetic */ AbstractC0073b e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0130l2(F f, InterfaceC0199z2 interfaceC0199z2) {
        super(interfaceC0199z2);
        this.e = f;
        InterfaceC0199z2 interfaceC0199z22 = this.a;
        Objects.requireNonNull(interfaceC0199z22);
        this.d = new C0186x(interfaceC0199z22);
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.b) {
            case 0:
                InterfaceC0177v0 interfaceC0177v0 = (InterfaceC0177v0) ((C0137n) ((C0153q0) this.e).n).apply(obj);
                if (interfaceC0177v0 != null) {
                    try {
                        boolean z = this.c;
                        C0133m0 c0133m0 = (C0133m0) this.d;
                        if (!z) {
                            interfaceC0177v0.sequential().forEach(c0133m0);
                        } else {
                            j$.util.W spliterator = interfaceC0177v0.sequential().spliterator();
                            while (!this.a.n() && spliterator.tryAdvance((LongConsumer) c0133m0)) {
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            interfaceC0177v0.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                if (interfaceC0177v0 != null) {
                    interfaceC0177v0.close();
                    return;
                }
                return;
            default:
                DoubleStream doubleStream = (DoubleStream) ((C0137n) ((F) this.e).n).apply(obj);
                if (doubleStream != null) {
                    try {
                        boolean z2 = this.c;
                        C0186x c0186x = (C0186x) this.d;
                        if (!z2) {
                            doubleStream.sequential().forEach(c0186x);
                        } else {
                            j$.util.P spliterator2 = doubleStream.sequential().spliterator();
                            while (!this.a.n() && spliterator2.tryAdvance((DoubleConsumer) c0186x)) {
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            doubleStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
                if (doubleStream != null) {
                    doubleStream.close();
                    return;
                }
                return;
        }
    }

    @Override // j$.util.stream.AbstractC0179v2, j$.util.stream.InterfaceC0199z2
    public final void l(long j) {
        switch (this.b) {
            case 0:
                this.a.l(-1L);
                return;
            default:
                this.a.l(-1L);
                return;
        }
    }

    @Override // j$.util.stream.AbstractC0179v2, j$.util.stream.InterfaceC0199z2
    public final boolean n() {
        switch (this.b) {
            case 0:
                this.c = true;
                return this.a.n();
            default:
                this.c = true;
                return this.a.n();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0130l2(C0153q0 c0153q0, InterfaceC0199z2 interfaceC0199z2) {
        super(interfaceC0199z2);
        this.e = c0153q0;
        InterfaceC0199z2 interfaceC0199z22 = this.a;
        Objects.requireNonNull(interfaceC0199z22);
        this.d = new C0133m0(interfaceC0199z22);
    }
}
