package q3;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
/* loaded from: classes.dex */
class h0 extends AbstractCollection {

    /* renamed from: e  reason: collision with root package name */
    final Object f13102e;

    /* renamed from: f  reason: collision with root package name */
    Collection f13103f;

    /* renamed from: g  reason: collision with root package name */
    final h0 f13104g;

    /* renamed from: h  reason: collision with root package name */
    final Collection f13105h;

    /* renamed from: i  reason: collision with root package name */
    final /* synthetic */ k0 f13106i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h0(k0 k0Var, Object obj, Collection collection, h0 h0Var) {
        this.f13106i = k0Var;
        this.f13102e = obj;
        this.f13103f = collection;
        this.f13104g = h0Var;
        this.f13105h = h0Var == null ? null : h0Var.f13103f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        zzb();
        boolean isEmpty = this.f13103f.isEmpty();
        boolean add = this.f13103f.add(obj);
        if (add) {
            k0 k0Var = this.f13106i;
            k0.m(k0Var, k0.i(k0Var) + 1);
            if (isEmpty) {
                g();
                return true;
            }
        }
        return add;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = this.f13103f.addAll(collection);
        if (addAll) {
            int size2 = this.f13103f.size();
            k0 k0Var = this.f13106i;
            k0.m(k0Var, k0.i(k0Var) + (size2 - size));
            if (size == 0) {
                g();
                return true;
            }
            return addAll;
        }
        return addAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f13103f.clear();
        k0 k0Var = this.f13106i;
        k0.m(k0Var, k0.i(k0Var) - size);
        m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        zzb();
        return this.f13103f.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        zzb();
        return this.f13103f.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        zzb();
        return this.f13103f.equals(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void g() {
        h0 h0Var = this.f13104g;
        if (h0Var != null) {
            h0Var.g();
        } else {
            k0.l(this.f13106i).put(this.f13102e, this.f13103f);
        }
    }

    @Override // java.util.Collection
    public final int hashCode() {
        zzb();
        return this.f13103f.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        zzb();
        return new g0(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void m() {
        h0 h0Var = this.f13104g;
        if (h0Var != null) {
            h0Var.m();
        } else if (this.f13103f.isEmpty()) {
            k0.l(this.f13106i).remove(this.f13102e);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        zzb();
        boolean remove = this.f13103f.remove(obj);
        if (remove) {
            k0 k0Var = this.f13106i;
            k0.m(k0Var, k0.i(k0Var) - 1);
            m();
        }
        return remove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean removeAll = this.f13103f.removeAll(collection);
        if (removeAll) {
            int size2 = this.f13103f.size();
            k0 k0Var = this.f13106i;
            k0.m(k0Var, k0.i(k0Var) + (size2 - size));
            m();
        }
        return removeAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean retainAll = this.f13103f.retainAll(collection);
        if (retainAll) {
            int size2 = this.f13103f.size();
            k0 k0Var = this.f13106i;
            k0.m(k0Var, k0.i(k0Var) + (size2 - size));
            m();
        }
        return retainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        zzb();
        return this.f13103f.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        zzb();
        return this.f13103f.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzb() {
        Collection collection;
        h0 h0Var = this.f13104g;
        if (h0Var != null) {
            h0Var.zzb();
            if (this.f13104g.f13103f != this.f13105h) {
                throw new ConcurrentModificationException();
            }
        } else if (!this.f13103f.isEmpty() || (collection = (Collection) k0.l(this.f13106i).get(this.f13102e)) == null) {
        } else {
            this.f13103f = collection;
        }
    }
}
