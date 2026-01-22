package j$.nio.file;

import java.util.Iterator;
/* loaded from: classes2.dex */
public final class H implements Iterator {
    private final Iterator a;

    public H(Iterator it) {
        this.a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return AbstractC0022m.b(this.a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.a.remove();
    }
}
