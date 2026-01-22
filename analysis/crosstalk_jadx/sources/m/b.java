package m;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
/* loaded from: classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: e  reason: collision with root package name */
    c<K, V> f11639e;

    /* renamed from: f  reason: collision with root package name */
    private c<K, V> f11640f;

    /* renamed from: g  reason: collision with root package name */
    private final WeakHashMap<f<K, V>, Boolean> f11641g = new WeakHashMap<>();

    /* renamed from: h  reason: collision with root package name */
    private int f11642h = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a<K, V> extends e<K, V> {
        a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // m.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f11646h;
        }

        @Override // m.b.e
        c<K, V> d(c<K, V> cVar) {
            return cVar.f11645g;
        }
    }

    /* renamed from: m.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0179b<K, V> extends e<K, V> {
        C0179b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // m.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f11645g;
        }

        @Override // m.b.e
        c<K, V> d(c<K, V> cVar) {
            return cVar.f11646h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c<K, V> implements Map.Entry<K, V> {

        /* renamed from: e  reason: collision with root package name */
        final K f11643e;

        /* renamed from: f  reason: collision with root package name */
        final V f11644f;

        /* renamed from: g  reason: collision with root package name */
        c<K, V> f11645g;

        /* renamed from: h  reason: collision with root package name */
        c<K, V> f11646h;

        c(K k10, V v9) {
            this.f11643e = k10;
            this.f11644f = v9;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof c) {
                c cVar = (c) obj;
                return this.f11643e.equals(cVar.f11643e) && this.f11644f.equals(cVar.f11644f);
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f11643e;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f11644f;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f11643e.hashCode() ^ this.f11644f.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v9) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f11643e + "=" + this.f11644f;
        }
    }

    /* loaded from: classes.dex */
    public class d extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* renamed from: e  reason: collision with root package name */
        private c<K, V> f11647e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f11648f = true;

        d() {
        }

        @Override // m.b.f
        void b(c<K, V> cVar) {
            c<K, V> cVar2 = this.f11647e;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f11646h;
                this.f11647e = cVar3;
                this.f11648f = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* renamed from: c */
        public Map.Entry<K, V> next() {
            c<K, V> cVar;
            if (this.f11648f) {
                this.f11648f = false;
                cVar = b.this.f11639e;
            } else {
                c<K, V> cVar2 = this.f11647e;
                cVar = cVar2 != null ? cVar2.f11645g : null;
            }
            this.f11647e = cVar;
            return this.f11647e;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f11648f) {
                return b.this.f11639e != null;
            }
            c<K, V> cVar = this.f11647e;
            return (cVar == null || cVar.f11645g == null) ? false : true;
        }
    }

    /* loaded from: classes.dex */
    private static abstract class e<K, V> extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* renamed from: e  reason: collision with root package name */
        c<K, V> f11650e;

        /* renamed from: f  reason: collision with root package name */
        c<K, V> f11651f;

        e(c<K, V> cVar, c<K, V> cVar2) {
            this.f11650e = cVar2;
            this.f11651f = cVar;
        }

        private c<K, V> f() {
            c<K, V> cVar = this.f11651f;
            c<K, V> cVar2 = this.f11650e;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return d(cVar);
        }

        @Override // m.b.f
        public void b(c<K, V> cVar) {
            if (this.f11650e == cVar && cVar == this.f11651f) {
                this.f11651f = null;
                this.f11650e = null;
            }
            c<K, V> cVar2 = this.f11650e;
            if (cVar2 == cVar) {
                this.f11650e = c(cVar2);
            }
            if (this.f11651f == cVar) {
                this.f11651f = f();
            }
        }

        abstract c<K, V> c(c<K, V> cVar);

        abstract c<K, V> d(c<K, V> cVar);

        @Override // java.util.Iterator
        /* renamed from: e */
        public Map.Entry<K, V> next() {
            c<K, V> cVar = this.f11651f;
            this.f11651f = f();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f11651f != null;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class f<K, V> {
        abstract void b(c<K, V> cVar);
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        C0179b c0179b = new C0179b(this.f11640f, this.f11639e);
        this.f11641g.put(c0179b, Boolean.FALSE);
        return c0179b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (size() != bVar.size()) {
                return false;
            }
            Iterator<Map.Entry<K, V>> it = iterator();
            Iterator<Map.Entry<K, V>> it2 = bVar.iterator();
            while (it.hasNext() && it2.hasNext()) {
                Map.Entry<K, V> next = it.next();
                Map.Entry<K, V> next2 = it2.next();
                if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                    return false;
                }
            }
            return (it.hasNext() || it2.hasNext()) ? false : true;
        }
        return false;
    }

    public Map.Entry<K, V> g() {
        return this.f11639e;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10 += it.next().hashCode();
        }
        return i10;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f11639e, this.f11640f);
        this.f11641g.put(aVar, Boolean.FALSE);
        return aVar;
    }

    protected c<K, V> m(K k10) {
        c<K, V> cVar = this.f11639e;
        while (cVar != null && !cVar.f11643e.equals(k10)) {
            cVar = cVar.f11645g;
        }
        return cVar;
    }

    public b<K, V>.d o() {
        b<K, V>.d dVar = new d();
        this.f11641g.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public Map.Entry<K, V> s() {
        return this.f11640f;
    }

    public int size() {
        return this.f11642h;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c<K, V> u(K k10, V v9) {
        c<K, V> cVar = new c<>(k10, v9);
        this.f11642h++;
        c<K, V> cVar2 = this.f11640f;
        if (cVar2 == null) {
            this.f11639e = cVar;
        } else {
            cVar2.f11645g = cVar;
            cVar.f11646h = cVar2;
        }
        this.f11640f = cVar;
        return cVar;
    }

    public V v(K k10, V v9) {
        c<K, V> m10 = m(k10);
        if (m10 != null) {
            return m10.f11644f;
        }
        u(k10, v9);
        return null;
    }

    public V w(K k10) {
        c<K, V> m10 = m(k10);
        if (m10 == null) {
            return null;
        }
        this.f11642h--;
        if (!this.f11641g.isEmpty()) {
            for (f<K, V> fVar : this.f11641g.keySet()) {
                fVar.b(m10);
            }
        }
        c<K, V> cVar = m10.f11646h;
        c<K, V> cVar2 = m10.f11645g;
        if (cVar != null) {
            cVar.f11645g = cVar2;
        } else {
            this.f11639e = cVar2;
        }
        c<K, V> cVar3 = m10.f11645g;
        if (cVar3 != null) {
            cVar3.f11646h = cVar;
        } else {
            this.f11640f = cVar;
        }
        m10.f11645g = null;
        m10.f11646h = null;
        return m10.f11644f;
    }
}
