package j$.util.stream;

import com.google.android.libraries.barhopper.Barcode;
import java.util.HashSet;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;
/* renamed from: j$.util.stream.v  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0176v extends AbstractC0179v2 {
    public final /* synthetic */ int b;
    Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0176v(AbstractC0073b abstractC0073b, InterfaceC0199z2 interfaceC0199z2, int i) {
        super(interfaceC0199z2);
        this.b = i;
        this.c = abstractC0073b;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.b) {
            case 0:
                if (!((HashSet) this.c).contains(obj)) {
                    ((HashSet) this.c).add(obj);
                    this.a.accept((InterfaceC0199z2) obj);
                    return;
                }
                return;
            case 1:
                ((Consumer) ((A) this.c).n).accept(obj);
                this.a.accept((InterfaceC0199z2) obj);
                return;
            case 2:
                if (((Predicate) ((A) this.c).n).test(obj)) {
                    this.a.accept((InterfaceC0199z2) obj);
                    return;
                }
                return;
            case 3:
                this.a.accept((InterfaceC0199z2) ((C0140n2) this.c).n.apply(obj));
                return;
            case 4:
                this.a.accept(((ToIntFunction) ((C0092e0) this.c).n).applyAsInt(obj));
                return;
            case Barcode.PRODUCT /* 5 */:
                this.a.accept(((ToLongFunction) ((C0153q0) this.c).n).applyAsLong(obj));
                return;
            default:
                this.a.accept(((ToDoubleFunction) ((F) this.c).n).applyAsDouble(obj));
                return;
        }
    }

    @Override // j$.util.stream.AbstractC0179v2, j$.util.stream.InterfaceC0199z2
    public void k() {
        switch (this.b) {
            case 0:
                this.c = null;
                this.a.k();
                return;
            default:
                super.k();
                return;
        }
    }

    @Override // j$.util.stream.AbstractC0179v2, j$.util.stream.InterfaceC0199z2
    public void l(long j) {
        switch (this.b) {
            case 0:
                this.c = new HashSet();
                this.a.l(-1L);
                return;
            case 1:
            default:
                super.l(j);
                return;
            case 2:
                this.a.l(-1L);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0176v(InterfaceC0199z2 interfaceC0199z2) {
        super(interfaceC0199z2);
        this.b = 0;
    }
}
