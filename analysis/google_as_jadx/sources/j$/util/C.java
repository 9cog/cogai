package j$.util;

import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
/* loaded from: classes2.dex */
public final /* synthetic */ class C implements E, InterfaceC0203v {
    public final /* synthetic */ PrimitiveIterator.OfInt a;

    private /* synthetic */ C(PrimitiveIterator.OfInt ofInt) {
        this.a = ofInt;
    }

    public static /* synthetic */ E a(PrimitiveIterator.OfInt ofInt) {
        if (ofInt == null) {
            return null;
        }
        return ofInt instanceof D ? ((D) ofInt).a : new C(ofInt);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        PrimitiveIterator.OfInt ofInt = this.a;
        if (obj instanceof C) {
            obj = ((C) obj).a;
        }
        return ofInt.equals(obj);
    }

    @Override // j$.util.K
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.a.forEachRemaining((PrimitiveIterator.OfInt) obj);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }

    @Override // j$.util.E, java.util.Iterator
    public final /* synthetic */ Integer next() {
        Integer next;
        next = this.a.next();
        return next;
    }

    @Override // j$.util.E
    public final /* synthetic */ int nextInt() {
        int nextInt;
        nextInt = this.a.nextInt();
        return nextInt;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.a.remove();
    }

    @Override // j$.util.E, java.util.Iterator, j$.util.InterfaceC0203v
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.a.forEachRemaining((Consumer<? super Integer>) consumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Object next;
        next = this.a.next();
        return next;
    }

    @Override // j$.util.E
    public final /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        this.a.forEachRemaining(intConsumer);
    }
}
