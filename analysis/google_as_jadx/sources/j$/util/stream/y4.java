package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntConsumer;
/* loaded from: classes2.dex */
final class y4 extends A4 {
    @Override // j$.util.stream.D4
    final Spliterator c(Spliterator spliterator) {
        return new A4((Spliterator.OfInt) spliterator, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
        if (r0 == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
        r6.b.set(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
        r7.accept(r6.f);
     */
    @Override // j$.util.Spliterator.OfInt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean tryAdvance(IntConsumer intConsumer) {
        boolean tryAdvance;
        boolean z = this.c;
        Spliterator spliterator = this.a;
        if (z) {
            boolean z2 = false;
            this.c = false;
            while (true) {
                tryAdvance = ((Spliterator.OfInt) spliterator).tryAdvance((IntConsumer) this);
                if (!tryAdvance || !b() || !this.e.test(this.f)) {
                    break;
                }
                z2 = true;
            }
            return tryAdvance;
        }
        return ((Spliterator.OfInt) spliterator).tryAdvance(intConsumer);
    }
}
