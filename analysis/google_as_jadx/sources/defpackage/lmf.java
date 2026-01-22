package defpackage;
/* compiled from: PG */
/* renamed from: lmf  reason: default package */
/* loaded from: classes.dex */
final class lmf extends lhz {
    private final transient lgy a;
    private final transient lgq b;

    public lmf(lgy lgyVar, lgq lgqVar) {
        this.a = lgyVar;
        this.b = lgqVar;
    }

    @Override // defpackage.lhz, defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* renamed from: br */
    public final lnq iterator() {
        return this.b.listIterator();
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        return true;
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (this.a.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.size();
    }

    @Override // defpackage.lhz, defpackage.lgh
    public final lgq w() {
        return this.b;
    }

    @Override // defpackage.lhz, defpackage.lgh
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // defpackage.lgh
    public final int y(Object[] objArr, int i) {
        return this.b.y(objArr, i);
    }
}
