package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: lno  reason: default package */
/* loaded from: classes.dex */
abstract class lno implements Iterator {
    final Iterator b;

    public lno(Iterator it) {
        hgz.at(it);
        this.b = it;
    }

    public abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.b.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.b.remove();
    }
}
