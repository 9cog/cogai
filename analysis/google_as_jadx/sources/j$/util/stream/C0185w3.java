package j$.util.stream;

import j$.util.function.IntConsumer$CC;
import java.util.function.IntConsumer;
/* renamed from: j$.util.stream.w3  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0185w3 extends AbstractC0195y3 implements IntConsumer {
    final int[] c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0185w3(int i) {
        this.c = new int[i];
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        int i2 = this.b;
        this.b = i2 + 1;
        this.c[i2] = i;
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return IntConsumer$CC.$default$andThen(this, intConsumer);
    }

    @Override // j$.util.stream.AbstractC0195y3
    public final void b(Object obj, long j) {
        IntConsumer intConsumer = (IntConsumer) obj;
        for (int i = 0; i < j; i++) {
            intConsumer.accept(this.c[i]);
        }
    }
}
