package j$.util;

import java.util.Iterator;
import java.util.Map;
import java.util.function.Consumer;
/* renamed from: j$.util.i  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0057i implements Iterator, InterfaceC0203v {
    public final /* synthetic */ int a = 0;
    private final Iterator b;

    public C0057i(C0058j c0058j) {
        this.b = c0058j.a.iterator();
    }

    @Override // java.util.Iterator, j$.util.InterfaceC0203v
    public final void forEachRemaining(Consumer consumer) {
        switch (this.a) {
            case 0:
                Iterator$EL.forEachRemaining(this.b, consumer);
                return;
            default:
                Iterator$EL.forEachRemaining(this.b, new C0061m(consumer));
                return;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                return this.b.hasNext();
            default:
                return this.b.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.a) {
            case 0:
                return this.b.next();
            default:
                return new C0062n((Map.Entry) this.b.next());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public C0057i(C0064p c0064p) {
        this.b = c0064p.a.iterator();
    }
}
