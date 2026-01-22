package q3;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class z0 extends AbstractCollection {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ a1 f13992e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public z0(a1 a1Var) {
        this.f13992e = a1Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f13992e.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        a1 a1Var = this.f13992e;
        Map j10 = a1Var.j();
        return j10 != null ? j10.values().iterator() : new t0(a1Var);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f13992e.size();
    }
}
