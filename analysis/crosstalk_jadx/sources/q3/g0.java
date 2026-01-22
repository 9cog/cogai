package q3;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
class g0 implements Iterator {

    /* renamed from: e  reason: collision with root package name */
    final Iterator f13062e;

    /* renamed from: f  reason: collision with root package name */
    final Collection f13063f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ h0 f13064g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g0(h0 h0Var) {
        this.f13064g = h0Var;
        Collection collection = h0Var.f13103f;
        this.f13063f = collection;
        this.f13062e = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g0(h0 h0Var, Iterator it) {
        this.f13064g = h0Var;
        this.f13063f = h0Var.f13103f;
        this.f13062e = it;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        this.f13064g.zzb();
        if (this.f13064g.f13103f != this.f13063f) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        b();
        return this.f13062e.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        b();
        return this.f13062e.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i10;
        this.f13062e.remove();
        k0 k0Var = this.f13064g.f13106i;
        i10 = k0Var.f13211h;
        k0Var.f13211h = i10 - 1;
        this.f13064g.m();
    }
}
