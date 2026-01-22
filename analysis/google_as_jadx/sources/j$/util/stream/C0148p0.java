package j$.util.stream;

import j$.util.Objects;
import java.util.function.LongConsumer;
/* renamed from: j$.util.stream.p0  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0148p0 extends AbstractC0174u2 {
    boolean b;
    C0133m0 c;
    final /* synthetic */ C0153q0 d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0148p0(C0153q0 c0153q0, InterfaceC0199z2 interfaceC0199z2) {
        super(interfaceC0199z2);
        this.d = c0153q0;
        InterfaceC0199z2 interfaceC0199z22 = this.a;
        Objects.requireNonNull(interfaceC0199z22);
        this.c = new C0133m0(interfaceC0199z22);
    }

    @Override // j$.util.stream.InterfaceC0194y2, j$.util.stream.InterfaceC0199z2
    public final void accept(long j) {
        InterfaceC0177v0 interfaceC0177v0 = (InterfaceC0177v0) ((C0067a) this.d.n).apply(j);
        if (interfaceC0177v0 != null) {
            try {
                boolean z = this.b;
                C0133m0 c0133m0 = this.c;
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
        }
    }

    @Override // j$.util.stream.AbstractC0174u2, j$.util.stream.InterfaceC0199z2
    public final void l(long j) {
        this.a.l(-1L);
    }

    @Override // j$.util.stream.AbstractC0174u2, j$.util.stream.InterfaceC0199z2
    public final boolean n() {
        this.b = true;
        return this.a.n();
    }
}
