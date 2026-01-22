package x5;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class e<K, V> {

    /* renamed from: a  reason: collision with root package name */
    private final Map f16345a = new HashMap();

    protected abstract V a(K k10);

    public V b(K k10) {
        synchronized (this.f16345a) {
            if (this.f16345a.containsKey(k10)) {
                return (V) this.f16345a.get(k10);
            }
            V a10 = a(k10);
            this.f16345a.put(k10, a10);
            return a10;
        }
    }
}
