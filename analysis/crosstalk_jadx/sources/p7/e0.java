package p7;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class e0 extends d0 {
    public static <K, V> Map<K, V> d() {
        y yVar = y.f12650e;
        kotlin.jvm.internal.k.c(yVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return yVar;
    }

    public static <K, V> HashMap<K, V> e(o7.j<? extends K, ? extends V>... pairs) {
        kotlin.jvm.internal.k.e(pairs, "pairs");
        HashMap<K, V> hashMap = new HashMap<>(b0.a(pairs.length));
        i(hashMap, pairs);
        return hashMap;
    }

    public static <K, V> Map<K, V> f(o7.j<? extends K, ? extends V>... pairs) {
        kotlin.jvm.internal.k.e(pairs, "pairs");
        return pairs.length > 0 ? m(pairs, new LinkedHashMap(b0.a(pairs.length))) : b0.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> g(Map<K, ? extends V> map) {
        kotlin.jvm.internal.k.e(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? map : d0.c(map) : b0.d();
    }

    public static final <K, V> void h(Map<? super K, ? super V> map, Iterable<? extends o7.j<? extends K, ? extends V>> pairs) {
        kotlin.jvm.internal.k.e(map, "<this>");
        kotlin.jvm.internal.k.e(pairs, "pairs");
        for (o7.j<? extends K, ? extends V> jVar : pairs) {
            map.put((K) jVar.a(), (V) jVar.b());
        }
    }

    public static final <K, V> void i(Map<? super K, ? super V> map, o7.j<? extends K, ? extends V>[] pairs) {
        kotlin.jvm.internal.k.e(map, "<this>");
        kotlin.jvm.internal.k.e(pairs, "pairs");
        for (o7.j<? extends K, ? extends V> jVar : pairs) {
            map.put((K) jVar.a(), (V) jVar.b());
        }
    }

    public static <K, V> Map<K, V> j(Iterable<? extends o7.j<? extends K, ? extends V>> iterable) {
        kotlin.jvm.internal.k.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size != 1) {
                    return k(iterable, new LinkedHashMap(b0.a(collection.size())));
                }
                return d0.b(iterable instanceof List ? (o7.j<? extends K, ? extends V>) ((List) iterable).get(0) : iterable.iterator().next());
            }
            return b0.d();
        }
        return g(k(iterable, new LinkedHashMap()));
    }

    public static final <K, V, M extends Map<? super K, ? super V>> M k(Iterable<? extends o7.j<? extends K, ? extends V>> iterable, M destination) {
        kotlin.jvm.internal.k.e(iterable, "<this>");
        kotlin.jvm.internal.k.e(destination, "destination");
        h(destination, iterable);
        return destination;
    }

    public static <K, V> Map<K, V> l(Map<? extends K, ? extends V> map) {
        kotlin.jvm.internal.k.e(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? b0.n(map) : d0.c(map) : b0.d();
    }

    public static final <K, V, M extends Map<? super K, ? super V>> M m(o7.j<? extends K, ? extends V>[] jVarArr, M destination) {
        kotlin.jvm.internal.k.e(jVarArr, "<this>");
        kotlin.jvm.internal.k.e(destination, "destination");
        i(destination, jVarArr);
        return destination;
    }

    public static <K, V> Map<K, V> n(Map<? extends K, ? extends V> map) {
        kotlin.jvm.internal.k.e(map, "<this>");
        return new LinkedHashMap(map);
    }
}
