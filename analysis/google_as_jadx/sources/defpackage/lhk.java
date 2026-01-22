package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: lhk  reason: default package */
/* loaded from: classes.dex */
final class lhk extends lgh {
    private static final long serialVersionUID = 0;
    final lhp a;

    public lhk(lhp lhpVar) {
        this.a = lhpVar;
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* renamed from: br */
    public final lnq iterator() {
        return new lhh(this.a);
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        throw null;
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            return this.a.w(entry.getKey(), entry.getValue());
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.a.size;
    }

    @Override // defpackage.lgh
    public Object writeReplace() {
        return super.writeReplace();
    }
}
