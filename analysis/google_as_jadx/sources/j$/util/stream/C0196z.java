package j$.util.stream;

import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.function.DoublePredicate;
import java.util.function.DoubleToIntFunction;
import java.util.function.DoubleToLongFunction;
import java.util.function.DoubleUnaryOperator;
/* renamed from: j$.util.stream.z  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0196z extends AbstractC0164s2 {
    public final /* synthetic */ int b;
    final /* synthetic */ AbstractC0073b c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0196z(AbstractC0073b abstractC0073b, InterfaceC0199z2 interfaceC0199z2, int i) {
        super(interfaceC0199z2);
        this.b = i;
        this.c = abstractC0073b;
    }

    @Override // j$.util.stream.InterfaceC0184w2, java.util.function.DoubleConsumer
    public final void accept(double d) {
        switch (this.b) {
            case 0:
                this.a.accept((InterfaceC0199z2) ((DoubleFunction) ((A) this.c).n).apply(d));
                return;
            case 1:
                ((B) this.c).getClass();
                DoubleUnaryOperator doubleUnaryOperator = null;
                doubleUnaryOperator.applyAsDouble(d);
                throw null;
            case 2:
                ((C) this.c).getClass();
                DoubleToIntFunction doubleToIntFunction = null;
                doubleToIntFunction.applyAsInt(d);
                throw null;
            case 3:
                ((D) this.c).getClass();
                DoubleToLongFunction doubleToLongFunction = null;
                doubleToLongFunction.applyAsLong(d);
                throw null;
            case 4:
                ((B) this.c).getClass();
                DoublePredicate doublePredicate = null;
                doublePredicate.test(d);
                throw null;
            default:
                ((DoubleConsumer) ((F) this.c).n).accept(d);
                this.a.accept(d);
                return;
        }
    }

    @Override // j$.util.stream.AbstractC0164s2, j$.util.stream.InterfaceC0199z2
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
