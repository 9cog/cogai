package j$.util.stream;

import j$.util.function.IntConsumer$CC;
import java.util.function.IntConsumer;
import java.util.function.IntPredicate;
/* renamed from: j$.util.stream.y0  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0192y0 extends B0 implements InterfaceC0189x2 {
    final /* synthetic */ C0 c;
    final /* synthetic */ IntPredicate d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0192y0(C0 c0, IntPredicate intPredicate) {
        super(c0);
        this.c = c0;
        this.d = intPredicate;
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        m((Integer) obj);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return IntConsumer$CC.$default$andThen(this, intConsumer);
    }

    @Override // j$.util.stream.InterfaceC0189x2
    public final /* synthetic */ void m(Integer num) {
        F0.g(this, num);
    }

    @Override // j$.util.stream.B0, j$.util.stream.InterfaceC0199z2, j$.util.stream.InterfaceC0189x2, java.util.function.IntConsumer
    public final void accept(int i) {
        boolean z;
        boolean z2;
        if (this.a) {
            return;
        }
        boolean test = this.d.test(i);
        C0 c0 = this.c;
        z = c0.a;
        if (test == z) {
            this.a = true;
            z2 = c0.b;
            this.b = z2;
        }
    }
}
