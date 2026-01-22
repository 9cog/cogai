package q3;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class d0 implements Iterator {

    /* renamed from: e  reason: collision with root package name */
    Map.Entry f12916e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ Iterator f12917f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ e0 f12918g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d0(e0 e0Var, Iterator it) {
        this.f12918g = e0Var;
        this.f12917f = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f12917f.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.f12917f.next();
        this.f12916e = entry;
        return entry.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i10;
        w.e(this.f12916e != null, "no calls to next() since the last call to remove()");
        Collection collection = (Collection) this.f12916e.getValue();
        this.f12917f.remove();
        k0 k0Var = this.f12918g.f12966f;
        i10 = k0Var.f13211h;
        k0Var.f13211h = i10 - collection.size();
        collection.clear();
        this.f12916e = null;
    }
}
