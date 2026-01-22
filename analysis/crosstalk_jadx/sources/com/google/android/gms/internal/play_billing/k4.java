package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class k4 extends AbstractMap {

    /* renamed from: e  reason: collision with root package name */
    private final int f6837e;

    /* renamed from: h  reason: collision with root package name */
    private boolean f6840h;

    /* renamed from: i  reason: collision with root package name */
    private volatile i4 f6841i;

    /* renamed from: f  reason: collision with root package name */
    private List f6838f = Collections.emptyList();

    /* renamed from: g  reason: collision with root package name */
    private Map f6839g = Collections.emptyMap();

    /* renamed from: j  reason: collision with root package name */
    private Map f6842j = Collections.emptyMap();

    private final int k(Comparable comparable) {
        int size = this.f6838f.size() - 1;
        int i10 = 0;
        if (size >= 0) {
            int compareTo = comparable.compareTo(((e4) this.f6838f.get(size)).g());
            if (compareTo > 0) {
                return -(size + 2);
            }
            if (compareTo == 0) {
                return size;
            }
        }
        while (i10 <= size) {
            int i11 = (i10 + size) / 2;
            int compareTo2 = comparable.compareTo(((e4) this.f6838f.get(i11)).g());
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
    public final Object l(int i10) {
        n();
        Object value = ((e4) this.f6838f.remove(i10)).getValue();
        if (!this.f6839g.isEmpty()) {
            Iterator it = m().entrySet().iterator();
            List list = this.f6838f;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new e4(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return value;
    }

    private final SortedMap m() {
        n();
        if (this.f6839g.isEmpty() && !(this.f6839g instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f6839g = treeMap;
            this.f6842j = treeMap.descendingMap();
        }
        return (SortedMap) this.f6839g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        if (this.f6840h) {
            throw new UnsupportedOperationException();
        }
    }

    public void a() {
        if (this.f6840h) {
            return;
        }
        this.f6839g = this.f6839g.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f6839g);
        this.f6842j = this.f6842j.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f6842j);
        this.f6840h = true;
    }

    public final int b() {
        return this.f6838f.size();
    }

    public final Iterable c() {
        return this.f6839g.isEmpty() ? d4.a() : this.f6839g.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        n();
        if (!this.f6838f.isEmpty()) {
            this.f6838f.clear();
        }
        if (this.f6839g.isEmpty()) {
            return;
        }
        this.f6839g.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return k(comparable) >= 0 || this.f6839g.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: e */
    public final Object put(Comparable comparable, Object obj) {
        n();
        int k10 = k(comparable);
        if (k10 >= 0) {
            return ((e4) this.f6838f.get(k10)).setValue(obj);
        }
        n();
        if (this.f6838f.isEmpty() && !(this.f6838f instanceof ArrayList)) {
            this.f6838f = new ArrayList(this.f6837e);
        }
        int i10 = -(k10 + 1);
        if (i10 >= this.f6837e) {
            return m().put(comparable, obj);
        }
        int size = this.f6838f.size();
        int i11 = this.f6837e;
        if (size == i11) {
            e4 e4Var = (e4) this.f6838f.remove(i11 - 1);
            m().put(e4Var.g(), e4Var.getValue());
        }
        this.f6838f.add(i10, new e4(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f6841i == null) {
            this.f6841i = new i4(this, null);
        }
        return this.f6841i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        Object entrySet;
        Object entrySet2;
        if (this == obj) {
            return true;
        }
        if (obj instanceof k4) {
            k4 k4Var = (k4) obj;
            int size = size();
            if (size != k4Var.size()) {
                return false;
            }
            int b10 = b();
            if (b10 == k4Var.b()) {
                for (int i10 = 0; i10 < b10; i10++) {
                    if (!g(i10).equals(k4Var.g(i10))) {
                        return false;
                    }
                }
                if (b10 == size) {
                    return true;
                }
                entrySet = this.f6839g;
                entrySet2 = k4Var.f6839g;
            } else {
                entrySet = entrySet();
                entrySet2 = k4Var.entrySet();
            }
            return entrySet.equals(entrySet2);
        }
        return super.equals(obj);
    }

    public final Map.Entry g(int i10) {
        return (Map.Entry) this.f6838f.get(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int k10 = k(comparable);
        return k10 >= 0 ? ((e4) this.f6838f.get(k10)).getValue() : this.f6839g.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int b10 = b();
        int i10 = 0;
        for (int i11 = 0; i11 < b10; i11++) {
            i10 += ((e4) this.f6838f.get(i11)).hashCode();
        }
        return this.f6839g.size() > 0 ? i10 + this.f6839g.hashCode() : i10;
    }

    public final boolean j() {
        return this.f6840h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        n();
        Comparable comparable = (Comparable) obj;
        int k10 = k(comparable);
        if (k10 >= 0) {
            return l(k10);
        }
        if (this.f6839g.isEmpty()) {
            return null;
        }
        return this.f6839g.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f6838f.size() + this.f6839g.size();
    }
}
