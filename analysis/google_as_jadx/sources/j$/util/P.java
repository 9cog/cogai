package j$.util;

import java.util.function.DoubleConsumer;
/* loaded from: classes2.dex */
public interface P extends Z {
    void forEachRemaining(DoubleConsumer doubleConsumer);

    boolean tryAdvance(DoubleConsumer doubleConsumer);

    @Override // j$.util.Z, j$.util.Spliterator
    P trySplit();
}
