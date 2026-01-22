package q3;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class b0 implements Iterator {

    /* renamed from: e  reason: collision with root package name */
    final Iterator f12846e;

    /* renamed from: f  reason: collision with root package name */
    Collection f12847f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ c0 f12848g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b0(c0 c0Var) {
        this.f12848g = c0Var;
        this.f12846e = c0Var.f12874g.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f12846e.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f12846e.next();
        this.f12847f = (Collection) entry.getValue();
        c0 c0Var = this.f12848g;
        Object key = entry.getKey();
        return new g1(key, c0Var.f12875h.h(key, (Collection) entry.getValue()));
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i10;
        w.e(this.f12847f != null, "no calls to next() since the last call to remove()");
        this.f12846e.remove();
        k0 k0Var = this.f12848g.f12875h;
        i10 = k0Var.f13211h;
        k0Var.f13211h = i10 - this.f12847f.size();
        this.f12847f.clear();
        this.f12847f = null;
    }
}
