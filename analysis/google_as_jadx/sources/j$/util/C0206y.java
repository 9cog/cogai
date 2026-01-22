package j$.util;

import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
/* renamed from: j$.util.y  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0206y implements A, InterfaceC0203v {
    public final /* synthetic */ PrimitiveIterator.OfDouble a;

    private /* synthetic */ C0206y(PrimitiveIterator.OfDouble ofDouble) {
        this.a = ofDouble;
    }

    public static /* synthetic */ A a(PrimitiveIterator.OfDouble ofDouble) {
        if (ofDouble == null) {
            return null;
        }
        return ofDouble instanceof C0207z ? ((C0207z) ofDouble).a : new C0206y(ofDouble);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        PrimitiveIterator.OfDouble ofDouble = this.a;
        if (obj instanceof C0206y) {
            obj = ((C0206y) obj).a;
        }
        return ofDouble.equals(obj);
    }

    @Override // j$.util.K
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.a.forEachRemaining((PrimitiveIterator.OfDouble) obj);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }

    @Override // j$.util.A, java.util.Iterator
    public final /* synthetic */ Double next() {
        Double next;
        next = this.a.next();
        return next;
    }

    @Override // j$.util.A
    public final /* synthetic */ double nextDouble() {
        double nextDouble;
        nextDouble = this.a.nextDouble();
        return nextDouble;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.a.remove();
    }

    @Override // j$.util.A, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.a.forEachRemaining((Consumer<? super Double>) consumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Object next;
        next = this.a.next();
        return next;
    }

    @Override // j$.util.A
    public final /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        this.a.forEachRemaining(doubleConsumer);
    }
}
