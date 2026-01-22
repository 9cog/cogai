package q3;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
class s1 extends f2 {

    /* renamed from: e  reason: collision with root package name */
    final Map f13589e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s1(Map map) {
        this.f13589e = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f13589e.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f13589e.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f13589e.size();
    }
}
