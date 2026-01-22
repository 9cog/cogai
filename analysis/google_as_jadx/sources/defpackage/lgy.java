package defpackage;

import j$.util.Map;
import j$.util.stream.Collector;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: lgy  reason: default package */
/* loaded from: classes.dex */
public abstract class lgy implements Map, Serializable, j$.util.Map {
    private static final long serialVersionUID = 912559;
    private transient lhz a;
    private transient lhz b;
    private transient lgh c;

    public static lgu g(int i) {
        hgz.S(i, "expectedSize");
        return new lgu(i);
    }

    public static lgy h(Map map) {
        int i;
        if ((map instanceof lgy) && !(map instanceof SortedMap)) {
            lgy lgyVar = (lgy) map;
            if (!lgyVar.c()) {
                return lgyVar;
            }
        }
        Set entrySet = map.entrySet();
        if (entrySet instanceof Collection) {
            i = entrySet.size();
        } else {
            i = 4;
        }
        lgu lguVar = new lgu(i);
        lguVar.i(entrySet);
        return lguVar.b();
    }

    public static lgy i() {
        return lmh.a;
    }

    public static lgy j(Object obj, Object obj2) {
        hgz.Q(obj, obj2);
        return lmh.a(1, new Object[]{obj, obj2});
    }

    public static lgy k(Object obj, Object obj2, Object obj3, Object obj4) {
        hgz.Q(obj, obj2);
        hgz.Q(obj3, obj4);
        return lmh.a(2, new Object[]{obj, obj2, obj3, obj4});
    }

    public static lgy l(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        hgz.Q(obj, obj2);
        hgz.Q(obj3, obj4);
        hgz.Q(obj5, obj6);
        return lmh.a(3, new Object[]{obj, obj2, obj3, obj4, obj5, obj6});
    }

    public static lgy m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        hgz.Q(obj, obj2);
        hgz.Q(obj3, obj4);
        hgz.Q(obj5, obj6);
        hgz.Q(obj7, obj8);
        return lmh.a(4, new Object[]{obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8});
    }

    public static lgy n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12) {
        hgz.Q(obj, obj2);
        hgz.Q(obj3, obj4);
        hgz.Q(obj5, obj6);
        hgz.Q(obj7, obj8);
        hgz.Q(obj9, obj10);
        hgz.Q(obj11, obj12);
        return lmh.a(6, new Object[]{obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12});
    }

    public static Collector q(Function function, Function function2) {
        return led.a(function, function2);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public abstract lgh bt();

    @Override // java.util.Map
    /* renamed from: bu */
    public lgh values() {
        lgh lghVar = this.c;
        if (lghVar == null) {
            lgh bt = bt();
            this.c = bt;
            return bt;
        }
        return lghVar;
    }

    public abstract lhz bw();

    public abstract boolean c();

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, j$.util.Map, j$.util.concurrent.ConcurrentMap
    public final /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        return Map.CC.$default$compute(this, obj, biFunction);
    }

    @Override // java.util.Map, j$.util.Map, j$.util.concurrent.ConcurrentMap
    public final /* synthetic */ Object computeIfAbsent(Object obj, Function function) {
        return Map.CC.$default$computeIfAbsent(this, obj, function);
    }

    @Override // java.util.Map, j$.util.Map, j$.util.concurrent.ConcurrentMap
    public final /* synthetic */ Object computeIfPresent(Object obj, BiFunction biFunction) {
        return Map.CC.$default$computeIfPresent(this, obj, biFunction);
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public abstract lhz d();

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return hie.L(this, obj);
    }

    @Override // java.util.Map, j$.util.Map, j$.util.concurrent.ConcurrentMap
    public final /* synthetic */ void forEach(BiConsumer biConsumer) {
        Map.CC.$default$forEach(this, biConsumer);
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map, j$.util.Map, j$.util.concurrent.ConcurrentMap
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        if (obj3 != null) {
            return obj3;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return hie.q(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map, j$.util.Map, j$.util.concurrent.ConcurrentMap
    public final /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return Map.CC.$default$merge(this, obj, obj2, biFunction);
    }

    @Override // java.util.Map
    /* renamed from: o */
    public final lhz entrySet() {
        lhz lhzVar = this.a;
        if (lhzVar == null) {
            lhz bw = bw();
            this.a = bw;
            return bw;
        }
        return lhzVar;
    }

    @Override // java.util.Map
    /* renamed from: p */
    public final lhz keySet() {
        lhz lhzVar = this.b;
        if (lhzVar == null) {
            lhz d = d();
            this.b = d;
            return d;
        }
        return lhzVar;
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(java.util.Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final /* synthetic */ Object putIfAbsent(Object obj, Object obj2) {
        return Map.CC.$default$putIfAbsent(this, obj, obj2);
    }

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final /* synthetic */ boolean remove(Object obj, Object obj2) {
        return Map.CC.$default$remove(this, obj, obj2);
    }

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final /* synthetic */ Object replace(Object obj, Object obj2) {
        return Map.CC.$default$replace(this, obj, obj2);
    }

    @Override // java.util.Map, j$.util.Map, j$.util.concurrent.ConcurrentMap
    public final /* synthetic */ void replaceAll(BiFunction biFunction) {
        Map.CC.$default$replaceAll(this, biFunction);
    }

    public final String toString() {
        return hie.J(this);
    }

    public Object writeReplace() {
        return new lgx(this);
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        return Map.CC.$default$replace(this, obj, obj2, obj3);
    }
}
