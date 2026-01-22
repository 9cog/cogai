package defpackage;
/* compiled from: PG */
/* renamed from: lmy  reason: default package */
/* loaded from: classes.dex */
public final class lmy extends lhz {
    final transient Object a;

    public lmy(Object obj) {
        hgz.at(obj);
        this.a = obj;
    }

    @Override // defpackage.lhz, defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* renamed from: br */
    public final lnq iterator() {
        return new lis(this.a);
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        return false;
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.a.equals(obj);
    }

    @Override // defpackage.lhz, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String obj = this.a.toString();
        return "[" + obj + "]";
    }

    @Override // defpackage.lhz, defpackage.lgh
    public final lgq w() {
        return lgq.m(this.a);
    }

    @Override // defpackage.lhz, defpackage.lgh
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // defpackage.lgh
    public final int y(Object[] objArr, int i) {
        objArr[i] = this.a;
        return i + 1;
    }
}
