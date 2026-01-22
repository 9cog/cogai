package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fxf  reason: default package */
/* loaded from: classes.dex */
public final class fxf implements Set, ogz {
    public final Map a;
    private final /* synthetic */ Set b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fxf(Collection collection) {
        this(r1);
        LinkedHashMap linkedHashMap = new LinkedHashMap(ogl.i(obr.B(obr.aC(collection)), 16));
        for (Object obj : collection) {
            linkedHashMap.put(((fvr) obj).getClass(), obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        return a.c();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        return a.d();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        a.b();
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof fvr)) {
            return false;
        }
        fvr fvrVar = (fvr) obj;
        ogo.e(fvrVar, "element");
        return this.b.contains(fvrVar);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        ogo.e(collection, "elements");
        return this.b.containsAll(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof fxf) && ogo.i(this.a, ((fxf) obj).a)) {
            return true;
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.b.iterator();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return a.c();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return a.d();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return a.d();
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return this.b.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return ogk.a(this);
    }

    public final String toString() {
        String aE = obr.aE(this.a.entrySet(), null, null, null, 0, null, fxe.a, 31);
        return "[" + aE + "]";
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        ogo.e(objArr, "array");
        return ogk.b(this, objArr);
    }

    public fxf(Map map) {
        ogo.e(map, "labelTypeMap");
        this.b = obr.ax(map.values());
        this.a = map;
    }
}
