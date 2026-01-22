package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.u;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class j1<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* renamed from: e  reason: collision with root package name */
    private final int f3871e;

    /* renamed from: f  reason: collision with root package name */
    private List<j1<K, V>.e> f3872f;

    /* renamed from: g  reason: collision with root package name */
    private Map<K, V> f3873g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f3874h;

    /* renamed from: i  reason: collision with root package name */
    private volatile j1<K, V>.g f3875i;

    /* renamed from: j  reason: collision with root package name */
    private Map<K, V> f3876j;

    /* renamed from: k  reason: collision with root package name */
    private volatile j1<K, V>.c f3877k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* loaded from: classes.dex */
    public static class a<FieldDescriptorType> extends j1<FieldDescriptorType, Object> {
        a(int i10) {
            super(i10, null);
        }

        @Override // androidx.datastore.preferences.protobuf.j1
        public void p() {
            if (!o()) {
                for (int i10 = 0; i10 < k(); i10++) {
                    Map.Entry<FieldDescriptorType, Object> j10 = j(i10);
                    if (((u.b) j10.getKey()).h()) {
                        j10.setValue(Collections.unmodifiableList((List) j10.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : m()) {
                    if (((u.b) entry.getKey()).h()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.p();
        }

        @Override // androidx.datastore.preferences.protobuf.j1, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.put((u.b) obj, obj2);
        }
    }

    /* loaded from: classes.dex */
    private class b implements Iterator<Map.Entry<K, V>> {

        /* renamed from: e  reason: collision with root package name */
        private int f3878e;

        /* renamed from: f  reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f3879f;

        private b() {
            this.f3878e = j1.this.f3872f.size();
        }

        /* synthetic */ b(j1 j1Var, a aVar) {
            this();
        }

        private Iterator<Map.Entry<K, V>> b() {
            if (this.f3879f == null) {
                this.f3879f = j1.this.f3876j.entrySet().iterator();
            }
            return this.f3879f;
        }

        @Override // java.util.Iterator
        /* renamed from: c */
        public Map.Entry<K, V> next() {
            Map.Entry<K, V> entry;
            if (b().hasNext()) {
                entry = b().next();
            } else {
                List list = j1.this.f3872f;
                int i10 = this.f3878e - 1;
                this.f3878e = i10;
                entry = (Map.Entry<K, V>) list.get(i10);
            }
            return entry;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.f3878e;
            return (i10 > 0 && i10 <= j1.this.f3872f.size()) || b().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class c extends j1<K, V>.g {
        private c() {
            super(j1.this, null);
        }

        /* synthetic */ c(j1 j1Var, a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.j1.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(j1.this, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        private static final Iterator<Object> f3882a = new a();

        /* renamed from: b  reason: collision with root package name */
        private static final Iterable<Object> f3883b = new b();

        /* loaded from: classes.dex */
        static class a implements Iterator<Object> {
            a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        /* loaded from: classes.dex */
        static class b implements Iterable<Object> {
            b() {
            }

            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return d.f3882a;
            }
        }

        static <T> Iterable<T> b() {
            return (Iterable<T>) f3883b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class e implements Map.Entry<K, V>, Comparable<j1<K, V>.e> {

        /* renamed from: e  reason: collision with root package name */
        private final K f3884e;

        /* renamed from: f  reason: collision with root package name */
        private V f3885f;

        e(K k10, V v9) {
            this.f3884e = k10;
            this.f3885f = v9;
        }

        e(j1 j1Var, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        private boolean i(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                return i(this.f3884e, entry.getKey()) && i(this.f3885f, entry.getValue());
            }
            return false;
        }

        @Override // java.lang.Comparable
        /* renamed from: g */
        public int compareTo(j1<K, V>.e eVar) {
            return getKey().compareTo(eVar.getKey());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f3885f;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k10 = this.f3884e;
            int hashCode = k10 == null ? 0 : k10.hashCode();
            V v9 = this.f3885f;
            return hashCode ^ (v9 != null ? v9.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        /* renamed from: k */
        public K getKey() {
            return this.f3884e;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v9) {
            j1.this.g();
            V v10 = this.f3885f;
            this.f3885f = v9;
            return v10;
        }

        public String toString() {
            return this.f3884e + "=" + this.f3885f;
        }
    }

    /* loaded from: classes.dex */
    private class f implements Iterator<Map.Entry<K, V>> {

        /* renamed from: e  reason: collision with root package name */
        private int f3887e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f3888f;

        /* renamed from: g  reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f3889g;

        private f() {
            this.f3887e = -1;
        }

        /* synthetic */ f(j1 j1Var, a aVar) {
            this();
        }

        private Iterator<Map.Entry<K, V>> b() {
            if (this.f3889g == null) {
                this.f3889g = j1.this.f3873g.entrySet().iterator();
            }
            return this.f3889g;
        }

        @Override // java.util.Iterator
        /* renamed from: c */
        public Map.Entry<K, V> next() {
            this.f3888f = true;
            int i10 = this.f3887e + 1;
            this.f3887e = i10;
            return i10 < j1.this.f3872f.size() ? (Map.Entry<K, V>) j1.this.f3872f.get(this.f3887e) : b().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f3887e + 1 >= j1.this.f3872f.size()) {
                return !j1.this.f3873g.isEmpty() && b().hasNext();
            }
            return true;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f3888f) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f3888f = false;
            j1.this.g();
            if (this.f3887e >= j1.this.f3872f.size()) {
                b().remove();
                return;
            }
            j1 j1Var = j1.this;
            int i10 = this.f3887e;
            this.f3887e = i10 - 1;
            j1Var.s(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class g extends AbstractSet<Map.Entry<K, V>> {
        private g() {
        }

        /* synthetic */ g(j1 j1Var, a aVar) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            j1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = j1.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj2 == value || (obj2 != null && obj2.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* renamed from: g */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            j1.this.put(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f(j1.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (contains(entry)) {
                j1.this.remove(entry.getKey());
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return j1.this.size();
        }
    }

    private j1(int i10) {
        this.f3871e = i10;
        this.f3872f = Collections.emptyList();
        this.f3873g = Collections.emptyMap();
        this.f3876j = Collections.emptyMap();
    }

    /* synthetic */ j1(int i10, a aVar) {
        this(i10);
    }

    private int f(K k10) {
        int size = this.f3872f.size() - 1;
        if (size >= 0) {
            int compareTo = k10.compareTo(this.f3872f.get(size).getKey());
            if (compareTo > 0) {
                return -(size + 2);
            }
            if (compareTo == 0) {
                return size;
            }
        }
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) / 2;
            int compareTo2 = k10.compareTo(this.f3872f.get(i11).getKey());
            if (compareTo2 < 0) {
                size = i11 - 1;
            } else if (compareTo2 <= 0) {
                return i11;
            } else {
                i10 = i11 + 1;
            }
        }
        return -(i10 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f3874h) {
            throw new UnsupportedOperationException();
        }
    }

    private void i() {
        g();
        if (!this.f3872f.isEmpty() || (this.f3872f instanceof ArrayList)) {
            return;
        }
        this.f3872f = new ArrayList(this.f3871e);
    }

    private SortedMap<K, V> n() {
        g();
        if (this.f3873g.isEmpty() && !(this.f3873g instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f3873g = treeMap;
            this.f3876j = treeMap.descendingMap();
        }
        return (SortedMap) this.f3873g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <FieldDescriptorType extends u.b<FieldDescriptorType>> j1<FieldDescriptorType, Object> q(int i10) {
        return new a(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V s(int i10) {
        g();
        V value = this.f3872f.remove(i10).getValue();
        if (!this.f3873g.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = n().entrySet().iterator();
            this.f3872f.add(new e(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        g();
        if (!this.f3872f.isEmpty()) {
            this.f3872f.clear();
        }
        if (this.f3873g.isEmpty()) {
            return;
        }
        this.f3873g.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return f(comparable) >= 0 || this.f3873g.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f3875i == null) {
            this.f3875i = new g(this, null);
        }
        return this.f3875i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j1) {
            j1 j1Var = (j1) obj;
            int size = size();
            if (size != j1Var.size()) {
                return false;
            }
            int k10 = k();
            if (k10 != j1Var.k()) {
                return entrySet().equals(j1Var.entrySet());
            }
            for (int i10 = 0; i10 < k10; i10++) {
                if (!j(i10).equals(j1Var.j(i10))) {
                    return false;
                }
            }
            if (k10 != size) {
                return this.f3873g.equals(j1Var.f3873g);
            }
            return true;
        }
        return super.equals(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int f10 = f(comparable);
        return f10 >= 0 ? this.f3872f.get(f10).getValue() : this.f3873g.get(comparable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Set<Map.Entry<K, V>> h() {
        if (this.f3877k == null) {
            this.f3877k = new c(this, null);
        }
        return this.f3877k;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int k10 = k();
        int i10 = 0;
        for (int i11 = 0; i11 < k10; i11++) {
            i10 += this.f3872f.get(i11).hashCode();
        }
        return l() > 0 ? i10 + this.f3873g.hashCode() : i10;
    }

    public Map.Entry<K, V> j(int i10) {
        return this.f3872f.get(i10);
    }

    public int k() {
        return this.f3872f.size();
    }

    public int l() {
        return this.f3873g.size();
    }

    public Iterable<Map.Entry<K, V>> m() {
        return this.f3873g.isEmpty() ? d.b() : this.f3873g.entrySet();
    }

    public boolean o() {
        return this.f3874h;
    }

    public void p() {
        if (this.f3874h) {
            return;
        }
        this.f3873g = this.f3873g.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f3873g);
        this.f3876j = this.f3876j.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f3876j);
        this.f3874h = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: r */
    public V put(K k10, V v9) {
        g();
        int f10 = f(k10);
        if (f10 >= 0) {
            return this.f3872f.get(f10).setValue(v9);
        }
        i();
        int i10 = -(f10 + 1);
        if (i10 >= this.f3871e) {
            return n().put(k10, v9);
        }
        int size = this.f3872f.size();
        int i11 = this.f3871e;
        if (size == i11) {
            j1<K, V>.e remove = this.f3872f.remove(i11 - 1);
            n().put((K) remove.getKey(), remove.getValue());
        }
        this.f3872f.add(i10, new e(k10, v9));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int f10 = f(comparable);
        if (f10 >= 0) {
            return (V) s(f10);
        }
        if (this.f3873g.isEmpty()) {
            return null;
        }
        return this.f3873g.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f3872f.size() + this.f3873g.size();
    }
}
