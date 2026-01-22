package p3;

import java.util.Iterator;
/* loaded from: classes.dex */
final class w extends r {

    /* renamed from: g  reason: collision with root package name */
    private final transient q f12583g;

    /* renamed from: h  reason: collision with root package name */
    private final transient n f12584h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(q qVar, n nVar) {
        this.f12583g = qVar;
        this.f12584h = nVar;
    }

    @Override // p3.k, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f12583g.get(obj) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p3.k
    public final int g(Object[] objArr, int i10) {
        return this.f12584h.g(objArr, 0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f12584h.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f12583g.size();
    }
}
