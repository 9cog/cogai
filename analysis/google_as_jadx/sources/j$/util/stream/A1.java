package j$.util.stream;

import j$.util.Spliterator;
import j$.util.function.IntConsumer$CC;
import java.util.function.IntConsumer;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class A1 extends D1 implements InterfaceC0189x2 {
    private final int[] h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public A1(Spliterator spliterator, AbstractC0073b abstractC0073b, int[] iArr) {
        super(spliterator, abstractC0073b, iArr.length);
        this.h = iArr;
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        m((Integer) obj);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return IntConsumer$CC.$default$andThen(this, intConsumer);
    }

    @Override // j$.util.stream.D1
    final D1 b(Spliterator spliterator, long j, long j2) {
        return new A1(this, spliterator, j, j2);
    }

    @Override // j$.util.stream.InterfaceC0189x2
    public final /* synthetic */ void m(Integer num) {
        F0.g(this, num);
    }

    @Override // j$.util.stream.D1, j$.util.stream.InterfaceC0199z2, j$.util.stream.InterfaceC0189x2, java.util.function.IntConsumer
    public final void accept(int i) {
        int i2 = this.f;
        if (i2 < this.g) {
            int[] iArr = this.h;
            this.f = i2 + 1;
            iArr[i2] = i;
            return;
        }
        throw new IndexOutOfBoundsException(Integer.toString(this.f));
    }

    A1(A1 a1, Spliterator spliterator, long j, long j2) {
        super(a1, spliterator, j, j2, a1.h.length);
        this.h = a1.h;
    }
}
