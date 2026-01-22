package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: lir  reason: default package */
/* loaded from: classes.dex */
final class lir implements Iterator {
    public final Iterator a;
    public boolean b;
    public Object c;

    public lir(Iterator it) {
        hgz.at(it);
        this.a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.b && !this.a.hasNext()) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.b) {
            return this.a.next();
        }
        Object obj = this.c;
        this.b = false;
        this.c = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        hgz.an(!this.b, "Can't remove after you've peeked at next");
        this.a.remove();
    }
}
