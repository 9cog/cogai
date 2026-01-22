package q3;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
final class a0 extends r1 {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ c0 f12793e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0(c0 c0Var) {
        this.f12793e = c0Var;
    }

    @Override // q3.r1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Set entrySet = this.f12793e.f12874g.entrySet();
        entrySet.getClass();
        try {
            return entrySet.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // q3.r1
    final Map g() {
        return this.f12793e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new b0(this.f12793e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (contains(obj)) {
            Map.Entry entry = (Map.Entry) obj;
            entry.getClass();
            k0.n(this.f12793e.f12875h, entry.getKey());
            return true;
        }
        return false;
    }
}
