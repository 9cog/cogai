package j$.util.stream;

import java.util.function.Predicate;
/* renamed from: j$.util.stream.x0  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0187x0 extends B0 {
    final /* synthetic */ C0 c;
    final /* synthetic */ Predicate d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0187x0(C0 c0, Predicate predicate) {
        super(c0);
        this.c = c0;
        this.d = predicate;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z;
        boolean z2;
        if (!this.a) {
            boolean test = this.d.test(obj);
            C0 c0 = this.c;
            z = c0.a;
            if (test == z) {
                this.a = true;
                z2 = c0.b;
                this.b = z2;
            }
        }
    }
}
