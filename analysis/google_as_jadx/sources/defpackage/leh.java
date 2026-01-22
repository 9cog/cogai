package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: leh  reason: default package */
/* loaded from: classes.dex */
final class leh extends AbstractSet {
    final /* synthetic */ lem a;

    public leh(lem lemVar) {
        this.a = lemVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map j = this.a.j();
        if (j != null) {
            return j.entrySet().contains(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            int d = this.a.d(entry.getKey());
            if (d != -1 && a.m(this.a.h(d), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return this.a.i();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        lem lemVar;
        Map j = this.a.j();
        if (j != null) {
            return j.entrySet().remove(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            lem lemVar2 = this.a;
            if (!lemVar2.o()) {
                int c = lemVar2.c();
                Object key = entry.getKey();
                Object value = entry.getValue();
                lem lemVar3 = this.a;
                int J = hgz.J(key, value, c, lemVar3.g(), lemVar3.p(), lemVar3.q(), lemVar3.r());
                if (J != -1) {
                    this.a.m(J, c);
                    lemVar.f--;
                    this.a.k();
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.size();
    }
}
