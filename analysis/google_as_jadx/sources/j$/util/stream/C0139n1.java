package j$.util.stream;

import j$.util.Spliterator;
import j$.util.Spliterators;
import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.util.stream.n1  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C0139n1 implements N0 {
    final int[] a;
    int b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0139n1(long j) {
        if (j < 2147483639) {
            this.a = new int[(int) j];
            this.b = 0;
            return;
        }
        throw new IllegalArgumentException("Stream size exceeds max array size");
    }

    @Override // j$.util.stream.R0
    public final /* bridge */ /* synthetic */ R0 b(int i) {
        b(i);
        throw null;
    }

    @Override // j$.util.stream.R0
    public final long count() {
        return this.b;
    }

    @Override // j$.util.stream.Q0
    public final Object d() {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = this.b;
        if (length != i) {
            return Arrays.copyOf(iArr, i);
        }
        return iArr;
    }

    @Override // j$.util.stream.Q0
    public final void e(Object obj) {
        IntConsumer intConsumer = (IntConsumer) obj;
        for (int i = 0; i < this.b; i++) {
            intConsumer.accept(this.a[i]);
        }
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ void forEach(Consumer consumer) {
        F0.r(this, consumer);
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ R0 h(long j, long j2, IntFunction intFunction) {
        return F0.u(this, j, j2);
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ void i(Object[] objArr, int i) {
        F0.o(this, (Integer[]) objArr, i);
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ Object[] o(IntFunction intFunction) {
        return F0.m(this, intFunction);
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ int r() {
        return 0;
    }

    @Override // j$.util.stream.Q0
    public final void s(int i, Object obj) {
        int i2 = this.b;
        System.arraycopy(this.a, 0, (int[]) obj, i, i2);
    }

    @Override // j$.util.stream.Q0, j$.util.stream.R0
    public final j$.util.Z spliterator() {
        return Spliterators.spliterator(this.a, 0, this.b, 1040);
    }

    public String toString() {
        int[] iArr = this.a;
        return String.format("IntArrayNode[%d][%s]", Integer.valueOf(iArr.length - this.b), Arrays.toString(iArr));
    }

    @Override // j$.util.stream.Q0, j$.util.stream.R0
    public final Q0 b(int i) {
        throw new IndexOutOfBoundsException();
    }

    @Override // j$.util.stream.R0
    public final Spliterator spliterator() {
        return Spliterators.spliterator(this.a, 0, this.b, 1040);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0139n1(int[] iArr) {
        this.a = iArr;
        this.b = iArr.length;
    }
}
