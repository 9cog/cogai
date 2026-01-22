package q3;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class x0 extends AbstractSet {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ a1 f13905e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x0(a1 a1Var) {
        this.f13905e = a1Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f13905e.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f13905e.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        a1 a1Var = this.f13905e;
        Map j10 = a1Var.j();
        return j10 != null ? j10.keySet().iterator() : new r0(a1Var);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Object s9;
        Object obj2;
        Map j10 = this.f13905e.j();
        if (j10 != null) {
            return j10.keySet().remove(obj);
        }
        s9 = this.f13905e.s(obj);
        obj2 = a1.f12794n;
        return s9 != obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f13905e.size();
    }
}
