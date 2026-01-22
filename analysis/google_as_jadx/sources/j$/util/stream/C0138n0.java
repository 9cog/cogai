package j$.util.stream;

import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.LongPredicate;
import java.util.function.LongToDoubleFunction;
import java.util.function.LongToIntFunction;
import java.util.function.LongUnaryOperator;
/* renamed from: j$.util.stream.n0  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0138n0 extends AbstractC0174u2 {
    public final /* synthetic */ int b;
    final /* synthetic */ AbstractC0073b c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0138n0(AbstractC0073b abstractC0073b, InterfaceC0199z2 interfaceC0199z2, int i) {
        super(interfaceC0199z2);
        this.b = i;
        this.c = abstractC0073b;
    }

    @Override // j$.util.stream.InterfaceC0194y2, j$.util.stream.InterfaceC0199z2
    public final void accept(long j) {
        switch (this.b) {
            case 0:
                this.a.accept((InterfaceC0199z2) ((LongFunction) ((A) this.c).n).apply(j));
                return;
            case 1:
                ((D) this.c).getClass();
                LongUnaryOperator longUnaryOperator = null;
                longUnaryOperator.applyAsLong(j);
                throw null;
            case 2:
                ((C) this.c).getClass();
                LongToIntFunction longToIntFunction = null;
                longToIntFunction.applyAsInt(j);
                throw null;
            case 3:
                ((B) this.c).getClass();
                LongToDoubleFunction longToDoubleFunction = null;
                longToDoubleFunction.applyAsDouble(j);
                throw null;
            case 4:
                ((D) this.c).getClass();
                LongPredicate longPredicate = null;
                longPredicate.test(j);
                throw null;
            default:
                ((LongConsumer) ((C0153q0) this.c).n).accept(j);
                this.a.accept(j);
                return;
        }
    }

    @Override // j$.util.stream.AbstractC0174u2, j$.util.stream.InterfaceC0199z2
    public void l(long j) {
        switch (this.b) {
            case 4:
                this.a.l(-1L);
                return;
            default:
                super.l(j);
                return;
        }
    }
}
