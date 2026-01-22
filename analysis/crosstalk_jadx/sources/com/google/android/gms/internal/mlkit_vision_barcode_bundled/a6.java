package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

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
public class a6 extends AbstractMap {

    /* renamed from: e  reason: collision with root package name */
    private final int f6492e;

    /* renamed from: h  reason: collision with root package name */
    private boolean f6495h;

    /* renamed from: i  reason: collision with root package name */
    private volatile y5 f6496i;

    /* renamed from: f  reason: collision with root package name */
    private List f6493f = Collections.emptyList();

    /* renamed from: g  reason: collision with root package name */
    private Map f6494g = Collections.emptyMap();

    /* renamed from: j  reason: collision with root package name */
    private Map f6497j = Collections.emptyMap();

    private final int k(Comparable comparable) {
        int size = this.f6493f.size() - 1;
        int i10 = 0;
        if (size >= 0) {
            int compareTo = comparable.compareTo(((u5) this.f6493f.get(size)).g());
            if (compareTo > 0) {
                return -(size + 2);
            }
            if (compareTo == 0) {
                return size;
            }
        }
        while (i10 <= size) {
            int i11 = (i10 + size) / 2;
            int compareTo2 = comparable.compareTo(((u5) this.f6493f.get(i11)).g());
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
        Object value = ((u5) this.f6493f.remove(i10)).getValue();
        if (!this.f6494g.isEmpty()) {
            Iterator it = m().entrySet().iterator();
            List list = this.f6493f;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new u5(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return value;
    }

    private final SortedMap m() {
        n();
        if (this.f6494g.isEmpty() && !(this.f6494g instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f6494g = treeMap;
            this.f6497j = treeMap.descendingMap();
        }
        return (SortedMap) this.f6494g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        if (this.f6495h) {
            throw new UnsupportedOperationException();
        }
    }

    public void a() {
        if (this.f6495h) {
            return;
        }
        this.f6494g = this.f6494g.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f6494g);
        this.f6497j = this.f6497j.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f6497j);
        this.f6495h = true;
    }

    public final int b() {
        return this.f6493f.size();
    }

    public final Iterable c() {
        return this.f6494g.isEmpty() ? t5.a() : this.f6494g.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        n();
        if (!this.f6493f.isEmpty()) {
            this.f6493f.clear();
        }
        if (this.f6494g.isEmpty()) {
            return;
        }
        this.f6494g.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return k(comparable) >= 0 || this.f6494g.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: e */
    public final Object put(Comparable comparable, Object obj) {
        n();
        int k10 = k(comparable);
        if (k10 >= 0) {
            return ((u5) this.f6493f.get(k10)).setValue(obj);
        }
        n();
        if (this.f6493f.isEmpty() && !(this.f6493f instanceof ArrayList)) {
            this.f6493f = new ArrayList(this.f6492e);
        }
        int i10 = -(k10 + 1);
        if (i10 >= this.f6492e) {
            return m().put(comparable, obj);
        }
        int size = this.f6493f.size();
        int i11 = this.f6492e;
        if (size == i11) {
            u5 u5Var = (u5) this.f6493f.remove(i11 - 1);
            m().put(u5Var.g(), u5Var.getValue());
        }
        this.f6493f.add(i10, new u5(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f6496i == null) {
            this.f6496i = new y5(this, null);
        }
        return this.f6496i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        Object entrySet;
        Object entrySet2;
        if (this == obj) {
            return true;
        }
        if (obj instanceof a6) {
            a6 a6Var = (a6) obj;
            int size = size();
            if (size != a6Var.size()) {
                return false;
            }
            int b10 = b();
            if (b10 == a6Var.b()) {
                for (int i10 = 0; i10 < b10; i10++) {
                    if (!g(i10).equals(a6Var.g(i10))) {
                        return false;
                    }
                }
                if (b10 == size) {
                    return true;
                }
                entrySet = this.f6494g;
                entrySet2 = a6Var.f6494g;
            } else {
                entrySet = entrySet();
                entrySet2 = a6Var.entrySet();
            }
            return entrySet.equals(entrySet2);
        }
        return super.equals(obj);
    }

    public final Map.Entry g(int i10) {
        return (Map.Entry) this.f6493f.get(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int k10 = k(comparable);
        return k10 >= 0 ? ((u5) this.f6493f.get(k10)).getValue() : this.f6494g.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int b10 = b();
        int i10 = 0;
        for (int i11 = 0; i11 < b10; i11++) {
            i10 += ((u5) this.f6493f.get(i11)).hashCode();
        }
        return this.f6494g.size() > 0 ? i10 + this.f6494g.hashCode() : i10;
    }

    public final boolean j() {
        return this.f6495h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        n();
        Comparable comparable = (Comparable) obj;
        int k10 = k(comparable);
        if (k10 >= 0) {
            return l(k10);
        }
        if (this.f6494g.isEmpty()) {
            return null;
        }
        return this.f6494g.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f6493f.size() + this.f6494g.size();
    }
}
