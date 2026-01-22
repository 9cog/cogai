package m5;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
/* loaded from: classes.dex */
public final class h<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: m  reason: collision with root package name */
    private static final Comparator<Comparable> f11741m = new a();

    /* renamed from: e  reason: collision with root package name */
    private final Comparator<? super K> f11742e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f11743f;

    /* renamed from: g  reason: collision with root package name */
    e<K, V> f11744g;

    /* renamed from: h  reason: collision with root package name */
    int f11745h;

    /* renamed from: i  reason: collision with root package name */
    int f11746i;

    /* renamed from: j  reason: collision with root package name */
    final e<K, V> f11747j;

    /* renamed from: k  reason: collision with root package name */
    private h<K, V>.b f11748k;

    /* renamed from: l  reason: collision with root package name */
    private h<K, V>.c f11749l;

    /* loaded from: classes.dex */
    class a implements Comparator<Comparable> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* loaded from: classes.dex */
    class b extends AbstractSet<Map.Entry<K, V>> {

        /* loaded from: classes.dex */
        class a extends h<K, V>.d<Map.Entry<K, V>> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            /* renamed from: c */
            public Map.Entry<K, V> next() {
                return b();
            }
        }

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && h.this.c((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e<K, V> c10;
            if ((obj instanceof Map.Entry) && (c10 = h.this.c((Map.Entry) obj)) != null) {
                h.this.f(c10, true);
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.f11745h;
        }
    }

    /* loaded from: classes.dex */
    final class c extends AbstractSet<K> {

        /* loaded from: classes.dex */
        class a extends h<K, V>.d<K> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return b().f11763j;
            }
        }

        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return h.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return h.this.g(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.f11745h;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public abstract class d<T> implements Iterator<T> {

        /* renamed from: e  reason: collision with root package name */
        e<K, V> f11754e;

        /* renamed from: f  reason: collision with root package name */
        e<K, V> f11755f = null;

        /* renamed from: g  reason: collision with root package name */
        int f11756g;

        d() {
            this.f11754e = h.this.f11747j.f11761h;
            this.f11756g = h.this.f11746i;
        }

        final e<K, V> b() {
            e<K, V> eVar = this.f11754e;
            h hVar = h.this;
            if (eVar != hVar.f11747j) {
                if (hVar.f11746i == this.f11756g) {
                    this.f11754e = eVar.f11761h;
                    this.f11755f = eVar;
                    return eVar;
                }
                throw new ConcurrentModificationException();
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f11754e != h.this.f11747j;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e<K, V> eVar = this.f11755f;
            if (eVar == null) {
                throw new IllegalStateException();
            }
            h.this.f(eVar, true);
            this.f11755f = null;
            this.f11756g = h.this.f11746i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class e<K, V> implements Map.Entry<K, V> {

        /* renamed from: e  reason: collision with root package name */
        e<K, V> f11758e;

        /* renamed from: f  reason: collision with root package name */
        e<K, V> f11759f;

        /* renamed from: g  reason: collision with root package name */
        e<K, V> f11760g;

        /* renamed from: h  reason: collision with root package name */
        e<K, V> f11761h;

        /* renamed from: i  reason: collision with root package name */
        e<K, V> f11762i;

        /* renamed from: j  reason: collision with root package name */
        final K f11763j;

        /* renamed from: k  reason: collision with root package name */
        final boolean f11764k;

        /* renamed from: l  reason: collision with root package name */
        V f11765l;

        /* renamed from: m  reason: collision with root package name */
        int f11766m;

        e(boolean z9) {
            this.f11763j = null;
            this.f11764k = z9;
            this.f11762i = this;
            this.f11761h = this;
        }

        e(boolean z9, e<K, V> eVar, K k10, e<K, V> eVar2, e<K, V> eVar3) {
            this.f11758e = eVar;
            this.f11763j = k10;
            this.f11764k = z9;
            this.f11766m = 1;
            this.f11761h = eVar2;
            this.f11762i = eVar3;
            eVar3.f11761h = this;
            eVar2.f11762i = this;
        }

        public e<K, V> a() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.f11759f; eVar2 != null; eVar2 = eVar2.f11759f) {
                eVar = eVar2;
            }
            return eVar;
        }

        public e<K, V> b() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.f11760g; eVar2 != null; eVar2 = eVar2.f11760g) {
                eVar = eVar2;
            }
            return eVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k10 = this.f11763j;
                if (k10 == null) {
                    if (entry.getKey() != null) {
                        return false;
                    }
                } else if (!k10.equals(entry.getKey())) {
                    return false;
                }
                V v9 = this.f11765l;
                Object value = entry.getValue();
                if (v9 == null) {
                    if (value != null) {
                        return false;
                    }
                } else if (!v9.equals(value)) {
                    return false;
                }
                return true;
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f11763j;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f11765l;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k10 = this.f11763j;
            int hashCode = k10 == null ? 0 : k10.hashCode();
            V v9 = this.f11765l;
            return hashCode ^ (v9 != null ? v9.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v9) {
            if (v9 != null || this.f11764k) {
                V v10 = this.f11765l;
                this.f11765l = v9;
                return v10;
            }
            throw new NullPointerException("value == null");
        }

        public String toString() {
            return this.f11763j + "=" + this.f11765l;
        }
    }

    public h() {
        this(f11741m, true);
    }

    public h(Comparator<? super K> comparator, boolean z9) {
        this.f11745h = 0;
        this.f11746i = 0;
        this.f11742e = comparator == null ? f11741m : comparator;
        this.f11743f = z9;
        this.f11747j = new e<>(z9);
    }

    public h(boolean z9) {
        this(f11741m, z9);
    }

    private boolean a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    private void e(e<K, V> eVar, boolean z9) {
        while (eVar != null) {
            e<K, V> eVar2 = eVar.f11759f;
            e<K, V> eVar3 = eVar.f11760g;
            int i10 = eVar2 != null ? eVar2.f11766m : 0;
            int i11 = eVar3 != null ? eVar3.f11766m : 0;
            int i12 = i10 - i11;
            if (i12 == -2) {
                e<K, V> eVar4 = eVar3.f11759f;
                e<K, V> eVar5 = eVar3.f11760g;
                int i13 = (eVar4 != null ? eVar4.f11766m : 0) - (eVar5 != null ? eVar5.f11766m : 0);
                if (i13 != -1 && (i13 != 0 || z9)) {
                    j(eVar3);
                }
                i(eVar);
                if (z9) {
                    return;
                }
            } else if (i12 == 2) {
                e<K, V> eVar6 = eVar2.f11759f;
                e<K, V> eVar7 = eVar2.f11760g;
                int i14 = (eVar6 != null ? eVar6.f11766m : 0) - (eVar7 != null ? eVar7.f11766m : 0);
                if (i14 != 1 && (i14 != 0 || z9)) {
                    i(eVar2);
                }
                j(eVar);
                if (z9) {
                    return;
                }
            } else if (i12 == 0) {
                eVar.f11766m = i10 + 1;
                if (z9) {
                    return;
                }
            } else {
                eVar.f11766m = Math.max(i10, i11) + 1;
                if (!z9) {
                    return;
                }
            }
            eVar = eVar.f11758e;
        }
    }

    private void h(e<K, V> eVar, e<K, V> eVar2) {
        e<K, V> eVar3 = eVar.f11758e;
        eVar.f11758e = null;
        if (eVar2 != null) {
            eVar2.f11758e = eVar3;
        }
        if (eVar3 == null) {
            this.f11744g = eVar2;
        } else if (eVar3.f11759f == eVar) {
            eVar3.f11759f = eVar2;
        } else {
            eVar3.f11760g = eVar2;
        }
    }

    private void i(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f11759f;
        e<K, V> eVar3 = eVar.f11760g;
        e<K, V> eVar4 = eVar3.f11759f;
        e<K, V> eVar5 = eVar3.f11760g;
        eVar.f11760g = eVar4;
        if (eVar4 != null) {
            eVar4.f11758e = eVar;
        }
        h(eVar, eVar3);
        eVar3.f11759f = eVar;
        eVar.f11758e = eVar3;
        int max = Math.max(eVar2 != null ? eVar2.f11766m : 0, eVar4 != null ? eVar4.f11766m : 0) + 1;
        eVar.f11766m = max;
        eVar3.f11766m = Math.max(max, eVar5 != null ? eVar5.f11766m : 0) + 1;
    }

    private void j(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f11759f;
        e<K, V> eVar3 = eVar.f11760g;
        e<K, V> eVar4 = eVar2.f11759f;
        e<K, V> eVar5 = eVar2.f11760g;
        eVar.f11759f = eVar5;
        if (eVar5 != null) {
            eVar5.f11758e = eVar;
        }
        h(eVar, eVar2);
        eVar2.f11760g = eVar;
        eVar.f11758e = eVar2;
        int max = Math.max(eVar3 != null ? eVar3.f11766m : 0, eVar5 != null ? eVar5.f11766m : 0) + 1;
        eVar.f11766m = max;
        eVar2.f11766m = Math.max(max, eVar4 != null ? eVar4.f11766m : 0) + 1;
    }

    e<K, V> b(K k10, boolean z9) {
        int i10;
        e<K, V> eVar;
        Comparator<? super K> comparator = this.f11742e;
        e<K, V> eVar2 = this.f11744g;
        if (eVar2 != null) {
            Comparable comparable = comparator == f11741m ? (Comparable) k10 : null;
            while (true) {
                Object obj = (K) eVar2.f11763j;
                i10 = comparable != null ? comparable.compareTo(obj) : comparator.compare(k10, obj);
                if (i10 == 0) {
                    return eVar2;
                }
                e<K, V> eVar3 = i10 < 0 ? eVar2.f11759f : eVar2.f11760g;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            i10 = 0;
        }
        if (z9) {
            e<K, V> eVar4 = this.f11747j;
            if (eVar2 != null) {
                eVar = new e<>(this.f11743f, eVar2, k10, eVar4, eVar4.f11762i);
                if (i10 < 0) {
                    eVar2.f11759f = eVar;
                } else {
                    eVar2.f11760g = eVar;
                }
                e(eVar2, true);
            } else if (comparator == f11741m && !(k10 instanceof Comparable)) {
                throw new ClassCastException(k10.getClass().getName() + " is not Comparable");
            } else {
                eVar = new e<>(this.f11743f, eVar2, k10, eVar4, eVar4.f11762i);
                this.f11744g = eVar;
            }
            this.f11745h++;
            this.f11746i++;
            return eVar;
        }
        return null;
    }

    e<K, V> c(Map.Entry<?, ?> entry) {
        e<K, V> d10 = d(entry.getKey());
        if (d10 != null && a(d10.f11765l, entry.getValue())) {
            return d10;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f11744g = null;
        this.f11745h = 0;
        this.f11746i++;
        e<K, V> eVar = this.f11747j;
        eVar.f11762i = eVar;
        eVar.f11761h = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return d(obj) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    e<K, V> d(Object obj) {
        if (obj != 0) {
            try {
                return b(obj, false);
            } catch (ClassCastException unused) {
                return null;
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        h<K, V>.b bVar = this.f11748k;
        if (bVar != null) {
            return bVar;
        }
        h<K, V>.b bVar2 = new b();
        this.f11748k = bVar2;
        return bVar2;
    }

    void f(e<K, V> eVar, boolean z9) {
        int i10;
        if (z9) {
            e<K, V> eVar2 = eVar.f11762i;
            eVar2.f11761h = eVar.f11761h;
            eVar.f11761h.f11762i = eVar2;
        }
        e<K, V> eVar3 = eVar.f11759f;
        e<K, V> eVar4 = eVar.f11760g;
        e<K, V> eVar5 = eVar.f11758e;
        int i11 = 0;
        if (eVar3 == null || eVar4 == null) {
            if (eVar3 != null) {
                h(eVar, eVar3);
                eVar.f11759f = null;
            } else if (eVar4 != null) {
                h(eVar, eVar4);
                eVar.f11760g = null;
            } else {
                h(eVar, null);
            }
            e(eVar5, false);
            this.f11745h--;
            this.f11746i++;
            return;
        }
        e<K, V> b10 = eVar3.f11766m > eVar4.f11766m ? eVar3.b() : eVar4.a();
        f(b10, false);
        e<K, V> eVar6 = eVar.f11759f;
        if (eVar6 != null) {
            i10 = eVar6.f11766m;
            b10.f11759f = eVar6;
            eVar6.f11758e = b10;
            eVar.f11759f = null;
        } else {
            i10 = 0;
        }
        e<K, V> eVar7 = eVar.f11760g;
        if (eVar7 != null) {
            i11 = eVar7.f11766m;
            b10.f11760g = eVar7;
            eVar7.f11758e = b10;
            eVar.f11760g = null;
        }
        b10.f11766m = Math.max(i10, i11) + 1;
        h(eVar, b10);
    }

    e<K, V> g(Object obj) {
        e<K, V> d10 = d(obj);
        if (d10 != null) {
            f(d10, true);
        }
        return d10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        e<K, V> d10 = d(obj);
        if (d10 != null) {
            return d10.f11765l;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        h<K, V>.c cVar = this.f11749l;
        if (cVar != null) {
            return cVar;
        }
        h<K, V>.c cVar2 = new c();
        this.f11749l = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k10, V v9) {
        if (k10 != null) {
            if (v9 != null || this.f11743f) {
                e<K, V> b10 = b(k10, true);
                V v10 = b10.f11765l;
                b10.f11765l = v9;
                return v10;
            }
            throw new NullPointerException("value == null");
        }
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        e<K, V> g10 = g(obj);
        if (g10 != null) {
            return g10.f11765l;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f11745h;
    }
}
