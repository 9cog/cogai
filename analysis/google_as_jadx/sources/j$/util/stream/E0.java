package j$.util.stream;

import j$.util.Spliterator;
/* loaded from: classes2.dex */
final class E0 extends AbstractC0079c {
    private final D0 j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public E0(D0 d0, AbstractC0073b abstractC0073b, Spliterator spliterator) {
        super(abstractC0073b, spliterator);
        this.j = d0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j$.util.stream.AbstractC0091e
    public final Object a() {
        boolean z;
        AbstractC0073b abstractC0073b = this.a;
        B0 b0 = (B0) this.j.b.get();
        abstractC0073b.R(this.b, b0);
        boolean z2 = b0.b;
        z = this.j.a.b;
        if (z2 == z) {
            j$.util.concurrent.n.a(this.h, null, Boolean.valueOf(z2));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j$.util.stream.AbstractC0091e
    public final AbstractC0091e e(Spliterator spliterator) {
        return new E0(this, spliterator);
    }

    @Override // j$.util.stream.AbstractC0079c
    protected final Object j() {
        boolean z;
        z = this.j.a.b;
        return Boolean.valueOf(!z);
    }

    E0(E0 e0, Spliterator spliterator) {
        super(e0, spliterator);
        this.j = e0.j;
    }
}
