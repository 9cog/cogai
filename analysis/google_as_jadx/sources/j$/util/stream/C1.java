package j$.util.stream;

import j$.util.Spliterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class C1 extends D1 {
    private final Object[] h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1(Spliterator spliterator, AbstractC0073b abstractC0073b, Object[] objArr) {
        super(spliterator, abstractC0073b, objArr.length);
        this.h = objArr;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f;
        if (i < this.g) {
            Object[] objArr = this.h;
            this.f = i + 1;
            objArr[i] = obj;
            return;
        }
        throw new IndexOutOfBoundsException(Integer.toString(this.f));
    }

    @Override // j$.util.stream.D1
    final D1 b(Spliterator spliterator, long j, long j2) {
        return new C1(this, spliterator, j, j2);
    }

    C1(C1 c1, Spliterator spliterator, long j, long j2) {
        super(c1, spliterator, j, j2, c1.h.length);
        this.h = c1.h;
    }
}
