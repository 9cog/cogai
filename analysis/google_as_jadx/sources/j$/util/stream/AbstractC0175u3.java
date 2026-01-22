package j$.util.stream;

import j$.util.Spliterator;
import java.util.Comparator;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
/* renamed from: j$.util.stream.u3  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
abstract class AbstractC0175u3 implements Spliterator {
    final boolean a;
    final AbstractC0073b b;
    private Supplier c;
    Spliterator d;
    InterfaceC0199z2 e;
    BooleanSupplier f;
    long g;
    AbstractC0085d h;
    boolean i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC0175u3(AbstractC0073b abstractC0073b, Supplier supplier, boolean z) {
        this.b = abstractC0073b;
        this.c = supplier;
        this.d = null;
        this.a = z;
    }

    private boolean b() {
        while (this.h.count() == 0) {
            if (this.e.n() || !this.f.getAsBoolean()) {
                if (this.i) {
                    return false;
                }
                this.e.k();
                this.i = true;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean a() {
        AbstractC0085d abstractC0085d = this.h;
        boolean z = false;
        if (abstractC0085d == null) {
            if (this.i) {
                return false;
            }
            c();
            d();
            this.g = 0L;
            this.e.l(this.d.getExactSizeIfKnown());
            return b();
        }
        long j = this.g + 1;
        this.g = j;
        if (j < abstractC0085d.count()) {
            z = true;
        }
        if (!z) {
            this.g = 0L;
            this.h.clear();
            return b();
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c() {
        if (this.d == null) {
            this.d = (Spliterator) this.c.get();
            this.c = null;
        }
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        c();
        int J = EnumC0165s3.J(this.b.G()) & EnumC0165s3.f;
        if ((J & 64) != 0) {
            return (J & (-16449)) | (this.d.characteristics() & 16448);
        }
        return J;
    }

    abstract void d();

    abstract AbstractC0175u3 e(Spliterator spliterator);

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        c();
        return this.d.estimateSize();
    }

    @Override // j$.util.Spliterator
    public final Comparator getComparator() {
        if (Spliterator.CC.$default$hasCharacteristics(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }

    @Override // j$.util.Spliterator
    public final long getExactSizeIfKnown() {
        c();
        if (EnumC0165s3.SIZED.w(this.b.G())) {
            return this.d.getExactSizeIfKnown();
        }
        return -1L;
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i) {
        return Spliterator.CC.$default$hasCharacteristics(this, i);
    }

    public final String toString() {
        return String.format("%s[%s]", getClass().getName(), this.d);
    }

    @Override // j$.util.Spliterator
    public Spliterator trySplit() {
        if (!this.a || this.h != null || this.i) {
            return null;
        }
        c();
        Spliterator trySplit = this.d.trySplit();
        if (trySplit == null) {
            return null;
        }
        return e(trySplit);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC0175u3(AbstractC0073b abstractC0073b, Spliterator spliterator, boolean z) {
        this.b = abstractC0073b;
        this.c = null;
        this.d = spliterator;
        this.a = z;
    }
}
