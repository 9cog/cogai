package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: odu  reason: default package */
/* loaded from: classes.dex */
public final class odu extends odl {
    private final odt a;

    public odu(odt odtVar) {
        this.a = odtVar;
    }

    @Override // defpackage.ocx
    public final int a() {
        return this.a.g;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        ogo.e((Map.Entry) obj, "element");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        ogo.e(collection, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.odl
    public final boolean b(Map.Entry entry) {
        ogo.e(entry, "element");
        return this.a.i(entry);
    }

    @Override // defpackage.odl
    public final boolean c(Map.Entry entry) {
        ogo.e(entry, "element");
        ogo.e(entry, "entry");
        odt odtVar = this.a;
        odtVar.f();
        int b = odtVar.b(entry.getKey());
        if (b >= 0) {
            Object[] objArr = odtVar.c;
            ogo.b(objArr);
            if (ogo.i(objArr[b], entry.getValue())) {
                odtVar.g(b);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        ogo.e(collection, "elements");
        return this.a.h(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new odp(this.a);
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        ogo.e(collection, "elements");
        this.a.f();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        ogo.e(collection, "elements");
        this.a.f();
        return super.retainAll(collection);
    }
}
