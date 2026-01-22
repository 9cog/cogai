package q3;

import java.util.Iterator;
/* loaded from: classes.dex */
abstract class h2 implements Iterator {

    /* renamed from: e  reason: collision with root package name */
    final Iterator f13107e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h2(Iterator it) {
        it.getClass();
        this.f13107e = it;
    }

    abstract Object b(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f13107e.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return b(this.f13107e.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f13107e.remove();
    }
}
