package j$.util;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
/* loaded from: classes2.dex */
public interface J extends K {
    @Override // java.util.Iterator, j$.util.InterfaceC0203v
    void forEachRemaining(Consumer consumer);

    void forEachRemaining(LongConsumer longConsumer);

    @Override // java.util.Iterator
    Long next();

    long nextLong();
}
