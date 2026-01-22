package q3;

import java.util.Iterator;
/* loaded from: classes.dex */
final class c2 extends n1 {

    /* renamed from: g  reason: collision with root package name */
    private final transient m1 f12876g;

    /* renamed from: h  reason: collision with root package name */
    private final transient k1 f12877h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c2(m1 m1Var, k1 k1Var) {
        this.f12876g = m1Var;
        this.f12877h = k1Var;
    }

    @Override // q3.f1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f12876g.get(obj) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // q3.f1
    public final int g(Object[] objArr, int i10) {
        return this.f12877h.g(objArr, i10);
    }

    @Override // q3.f1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f12877h.listIterator(0);
    }

    @Override // q3.f1
    public final i2 s() {
        return this.f12877h.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f12876g.size();
    }
}
