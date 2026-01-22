package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: lej  reason: default package */
/* loaded from: classes.dex */
final class lej extends AbstractSet {
    final /* synthetic */ lem a;

    public lej(lem lemVar) {
        this.a = lemVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.a.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        lem lemVar = this.a;
        Map j = lemVar.j();
        if (j != null) {
            return j.keySet().iterator();
        }
        return new lee(lemVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Map j = this.a.j();
        if (j != null) {
            return j.keySet().remove(obj);
        }
        if (this.a.f(obj) == lem.a) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.size();
    }
}
