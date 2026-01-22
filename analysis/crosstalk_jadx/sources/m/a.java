package m;

import java.util.HashMap;
import java.util.Map;
import m.b;
/* loaded from: classes.dex */
public class a<K, V> extends b<K, V> {

    /* renamed from: i  reason: collision with root package name */
    private final HashMap<K, b.c<K, V>> f11638i = new HashMap<>();

    public boolean contains(K k10) {
        return this.f11638i.containsKey(k10);
    }

    @Override // m.b
    protected b.c<K, V> m(K k10) {
        return this.f11638i.get(k10);
    }

    @Override // m.b
    public V v(K k10, V v9) {
        b.c<K, V> m10 = m(k10);
        if (m10 != null) {
            return m10.f11644f;
        }
        this.f11638i.put(k10, u(k10, v9));
        return null;
    }

    @Override // m.b
    public V w(K k10) {
        V v9 = (V) super.w(k10);
        this.f11638i.remove(k10);
        return v9;
    }

    public Map.Entry<K, V> x(K k10) {
        if (contains(k10)) {
            return this.f11638i.get(k10).f11646h;
        }
        return null;
    }
}
