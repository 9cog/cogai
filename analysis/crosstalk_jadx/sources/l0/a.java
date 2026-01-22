package l0;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public class a<K, V> extends g<K, V> implements Map<K, V> {

    /* renamed from: l  reason: collision with root package name */
    f<K, V> f11479l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0175a extends f<K, V> {
        C0175a() {
        }

        @Override // l0.f
        protected void a() {
            a.this.clear();
        }

        @Override // l0.f
        protected Object b(int i10, int i11) {
            return a.this.f11528f[(i10 << 1) + i11];
        }

        @Override // l0.f
        protected Map<K, V> c() {
            return a.this;
        }

        @Override // l0.f
        protected int d() {
            return a.this.f11529g;
        }

        @Override // l0.f
        protected int e(Object obj) {
            return a.this.f(obj);
        }

        @Override // l0.f
        protected int f(Object obj) {
            return a.this.h(obj);
        }

        @Override // l0.f
        protected void g(K k10, V v9) {
            a.this.put(k10, v9);
        }

        @Override // l0.f
        protected void h(int i10) {
            a.this.k(i10);
        }

        @Override // l0.f
        protected V i(int i10, V v9) {
            return a.this.l(i10, v9);
        }
    }

    public a() {
    }

    public a(int i10) {
        super(i10);
    }

    public a(g gVar) {
        super(gVar);
    }

    private f<K, V> n() {
        if (this.f11479l == null) {
            this.f11479l = new C0175a();
        }
        return this.f11479l;
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return n().l();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return n().m();
    }

    public boolean o(Collection<?> collection) {
        return f.p(this, collection);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        c(this.f11529g + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return n().n();
    }
}
