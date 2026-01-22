package defpackage;

import j$.util.Objects;
/* compiled from: PG */
/* renamed from: lmg  reason: default package */
/* loaded from: classes.dex */
final class lmg extends lgq {
    private final transient Object[] a;
    private final transient int b;
    private final transient int c;

    public lmg(Object[] objArr, int i, int i2) {
        this.a = objArr;
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        hgz.as(i, this.c);
        return Objects.requireNonNull(this.a[i + i + this.b]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c;
    }

    @Override // defpackage.lgq, defpackage.lgh
    public Object writeReplace() {
        return super.writeReplace();
    }
}
