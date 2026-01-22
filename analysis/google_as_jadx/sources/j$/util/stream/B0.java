package j$.util.stream;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* loaded from: classes2.dex */
abstract class B0 implements InterfaceC0199z2 {
    boolean a;
    boolean b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public B0(C0 c0) {
        boolean z;
        z = c0.b;
        this.b = !z;
    }

    @Override // j$.util.stream.InterfaceC0199z2, j$.util.stream.InterfaceC0184w2, java.util.function.DoubleConsumer
    public /* synthetic */ void accept(double d) {
        F0.a();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ void k() {
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ void l(long j) {
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final boolean n() {
        return this.a;
    }

    @Override // j$.util.stream.InterfaceC0199z2, j$.util.stream.InterfaceC0189x2, java.util.function.IntConsumer
    public /* synthetic */ void accept(int i) {
        F0.k();
        throw null;
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public /* synthetic */ void accept(long j) {
        F0.l();
        throw null;
    }
}
