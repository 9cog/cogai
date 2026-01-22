package defpackage;
/* compiled from: PG */
/* renamed from: lho  reason: default package */
/* loaded from: classes.dex */
final class lho extends lgh {
    private static final long serialVersionUID = 0;
    private final transient lhp a;

    public lho(lhp lhpVar) {
        this.a = lhpVar;
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* renamed from: br */
    public final lnq iterator() {
        return new lhi(this.a);
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        throw null;
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.a.x(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.a.size;
    }

    @Override // defpackage.lgh
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // defpackage.lgh
    public final int y(Object[] objArr, int i) {
        lnq it = this.a.map.values().iterator();
        while (it.hasNext()) {
            i = ((lgh) it.next()).y(objArr, i);
        }
        return i;
    }
}
