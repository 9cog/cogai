package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.LongConsumer;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class B1 extends D1 implements InterfaceC0194y2 {
    private final long[] h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public B1(Spliterator spliterator, AbstractC0073b abstractC0073b, long[] jArr) {
        super(spliterator, abstractC0073b, jArr.length);
        this.h = jArr;
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        j((Long) obj);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.nio.channels.c.b(this, longConsumer);
    }

    @Override // j$.util.stream.D1
    final D1 b(Spliterator spliterator, long j, long j2) {
        return new B1(this, spliterator, j, j2);
    }

    @Override // j$.util.stream.InterfaceC0194y2
    public final /* synthetic */ void j(Long l) {
        F0.i(this, l);
    }

    @Override // j$.util.stream.D1, j$.util.stream.InterfaceC0199z2
    public final void accept(long j) {
        int i = this.f;
        if (i < this.g) {
            long[] jArr = this.h;
            this.f = i + 1;
            jArr[i] = j;
            return;
        }
        throw new IndexOutOfBoundsException(Integer.toString(this.f));
    }

    B1(B1 b1, Spliterator spliterator, long j, long j2) {
        super(b1, spliterator, j, j2, b1.h.length);
        this.h = b1.h;
    }
}
