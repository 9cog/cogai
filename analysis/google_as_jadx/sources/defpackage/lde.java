package defpackage;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
/* compiled from: PG */
/* renamed from: lde  reason: default package */
/* loaded from: classes.dex */
class lde implements Iterator {
    final Iterator a;
    final Collection b;
    final /* synthetic */ ldf c;

    public lde(ldf ldfVar, Iterator it) {
        this.c = ldfVar;
        this.b = ldfVar.b;
        this.a = it;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        this.c.b();
        if (this.c.b == this.b) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        a();
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        a();
        return this.a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.a.remove();
        ldf ldfVar = this.c;
        ldj ldjVar = ldfVar.e;
        ldjVar.b--;
        ldfVar.c();
    }

    public lde(ldf ldfVar) {
        Iterator it;
        this.c = ldfVar;
        this.b = ldfVar.b;
        Collection collection = ldfVar.b;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.a = it;
    }
}
