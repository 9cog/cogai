package j$.util;

import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
/* loaded from: classes2.dex */
public final /* synthetic */ class H implements J, InterfaceC0203v {
    public final /* synthetic */ PrimitiveIterator.OfLong a;

    private /* synthetic */ H(PrimitiveIterator.OfLong ofLong) {
        this.a = ofLong;
    }

    public static /* synthetic */ J a(PrimitiveIterator.OfLong ofLong) {
        if (ofLong == null) {
            return null;
        }
        return ofLong instanceof I ? ((I) ofLong).a : new H(ofLong);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        PrimitiveIterator.OfLong ofLong = this.a;
        if (obj instanceof H) {
            obj = ((H) obj).a;
        }
        return ofLong.equals(obj);
    }

    @Override // j$.util.K
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.a.forEachRemaining((PrimitiveIterator.OfLong) obj);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }

    @Override // j$.util.J, java.util.Iterator
    public final /* synthetic */ Long next() {
        Long next;
        next = this.a.next();
        return next;
    }

    @Override // j$.util.J
    public final /* synthetic */ long nextLong() {
        long nextLong;
        nextLong = this.a.nextLong();
        return nextLong;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.a.remove();
    }

    @Override // j$.util.J, java.util.Iterator, j$.util.InterfaceC0203v
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.a.forEachRemaining((Consumer<? super Long>) consumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Object next;
        next = this.a.next();
        return next;
    }

    @Override // j$.util.J
    public final /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        this.a.forEachRemaining(longConsumer);
    }
}
