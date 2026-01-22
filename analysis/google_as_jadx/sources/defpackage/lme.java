package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: lme  reason: default package */
/* loaded from: classes.dex */
final class lme extends lhz {
    public final transient Object[] a;
    public final transient int b;
    public final transient int c;
    private final transient lgy d;

    public lme(lgy lgyVar, Object[] objArr, int i, int i2) {
        this.d = lgyVar;
        this.a = objArr;
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.lhz
    public final lgq D() {
        return new lmd(this);
    }

    @Override // defpackage.lhz, defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* renamed from: br */
    public final lnq iterator() {
        return w().listIterator();
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        return true;
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.c;
    }

    @Override // defpackage.lhz, defpackage.lgh
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // defpackage.lgh
    public final int y(Object[] objArr, int i) {
        return w().y(objArr, i);
    }
}
