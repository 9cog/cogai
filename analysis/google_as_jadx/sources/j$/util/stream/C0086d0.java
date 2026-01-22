package j$.util.stream;

import com.google.android.libraries.barhopper.Barcode;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.IntToDoubleFunction;
import java.util.function.IntToLongFunction;
import java.util.function.IntUnaryOperator;
/* renamed from: j$.util.stream.d0  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0086d0 extends AbstractC0169t2 {
    public final /* synthetic */ int b;
    final /* synthetic */ AbstractC0073b c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0086d0(AbstractC0073b abstractC0073b, InterfaceC0199z2 interfaceC0199z2, int i) {
        super(interfaceC0199z2);
        this.b = i;
        this.c = abstractC0073b;
    }

    @Override // j$.util.stream.InterfaceC0189x2, java.util.function.IntConsumer
    public final void accept(int i) {
        switch (this.b) {
            case 0:
                this.a.accept((InterfaceC0199z2) ((IntFunction) ((A) this.c).n).apply(i));
                return;
            case 1:
                ((IntConsumer) ((C0092e0) this.c).n).accept(i);
                this.a.accept(i);
                return;
            case 2:
                this.a.accept(((IntUnaryOperator) ((C0092e0) this.c).n).applyAsInt(i));
                return;
            case 3:
                ((D) this.c).getClass();
                IntToLongFunction intToLongFunction = null;
                intToLongFunction.applyAsLong(i);
                throw null;
            case 4:
                ((B) this.c).getClass();
                IntToDoubleFunction intToDoubleFunction = null;
                intToDoubleFunction.applyAsDouble(i);
                throw null;
            default:
                if (((IntPredicate) ((C0092e0) this.c).n).test(i)) {
                    this.a.accept(i);
                    return;
                }
                return;
        }
    }

    @Override // j$.util.stream.AbstractC0169t2, j$.util.stream.InterfaceC0199z2
    public void l(long j) {
        switch (this.b) {
            case Barcode.PRODUCT /* 5 */:
                this.a.l(-1L);
                return;
            default:
                super.l(j);
                return;
        }
    }
}
