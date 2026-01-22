package q3;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class c0 extends u1 {

    /* renamed from: g  reason: collision with root package name */
    final transient Map f12874g;

    /* renamed from: h  reason: collision with root package name */
    final /* synthetic */ k0 f12875h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c0(k0 k0Var, Map map) {
        this.f12875h = k0Var;
        this.f12874g = map;
    }

    @Override // q3.u1
    protected final Set a() {
        return new a0(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: b */
    public final Collection get(Object obj) {
        Collection collection = (Collection) v1.a(this.f12874g, obj);
        if (collection == null) {
            return null;
        }
        return this.f12875h.h(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Map map;
        Map map2 = this.f12874g;
        k0 k0Var = this.f12875h;
        map = k0Var.f13210g;
        if (map2 == map) {
            k0Var.o();
        } else {
            o1.a(new b0(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return v1.b(this.f12874g, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f12874g.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f12874g.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.f12875h.c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        int i10;
        Collection collection = (Collection) this.f12874g.remove(obj);
        if (collection == null) {
            return null;
        }
        Collection g10 = this.f12875h.g();
        g10.addAll(collection);
        k0 k0Var = this.f12875h;
        i10 = k0Var.f13211h;
        k0Var.f13211h = i10 - collection.size();
        collection.clear();
        return g10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f12874g.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f12874g.toString();
    }
}
