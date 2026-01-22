package defpackage;

import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: lhc  reason: default package */
/* loaded from: classes.dex */
final class lhc extends lij {
    private final lgy a;

    public lhc(lgy lgyVar) {
        this.a = lgyVar;
    }

    @Override // defpackage.lij
    public final Object a(int i) {
        return ((Map.Entry) this.a.entrySet().w().get(i)).getKey();
    }

    @Override // defpackage.lij, defpackage.lhz, defpackage.lgh
    public final lnq br() {
        return new lgt(this.a.entrySet().iterator());
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        return true;
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.a.containsKey(obj);
    }

    @Override // defpackage.lij, defpackage.lhz, defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public final /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.size();
    }

    @Override // defpackage.lij, defpackage.lhz, defpackage.lgh
    public Object writeReplace() {
        return new lhb(this.a);
    }
}
