package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.DoubleConsumer;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.util.stream.z1  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0198z1 extends D1 implements InterfaceC0184w2 {
    private final double[] h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0198z1(Spliterator spliterator, AbstractC0073b abstractC0073b, double[] dArr) {
        super(spliterator, abstractC0073b, dArr.length);
        this.h = dArr;
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        q((Double) obj);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return j$.nio.channels.c.a(this, doubleConsumer);
    }

    @Override // j$.util.stream.D1
    final D1 b(Spliterator spliterator, long j, long j2) {
        return new C0198z1(this, spliterator, j, j2);
    }

    @Override // j$.util.stream.InterfaceC0184w2
    public final /* synthetic */ void q(Double d) {
        F0.e(this, d);
    }

    @Override // j$.util.stream.D1, j$.util.stream.InterfaceC0199z2, j$.util.stream.InterfaceC0184w2, java.util.function.DoubleConsumer
    public final void accept(double d) {
        int i = this.f;
        if (i < this.g) {
            double[] dArr = this.h;
            this.f = i + 1;
            dArr[i] = d;
            return;
        }
        throw new IndexOutOfBoundsException(Integer.toString(this.f));
    }

    C0198z1(C0198z1 c0198z1, Spliterator spliterator, long j, long j2) {
        super(c0198z1, spliterator, j, j2, c0198z1.h.length);
        this.h = c0198z1.h;
    }
}
