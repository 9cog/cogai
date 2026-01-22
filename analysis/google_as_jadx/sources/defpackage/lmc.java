package defpackage;

import j$.util.Objects;
/* compiled from: PG */
/* renamed from: lmc  reason: default package */
/* loaded from: classes.dex */
public final class lmc extends lgq {
    public static final lgq a = new lmc(new Object[0], 0);
    final transient Object[] b;
    public final transient int c;

    public lmc(Object[] objArr, int i) {
        this.b = objArr;
        this.c = i;
    }

    @Override // defpackage.lgh
    public final int A() {
        return 0;
    }

    @Override // defpackage.lgh
    public final Object[] B() {
        return this.b;
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        hgz.as(i, this.c);
        return Objects.requireNonNull(this.b[i]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c;
    }

    @Override // defpackage.lgq, defpackage.lgh
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // defpackage.lgq, defpackage.lgh
    public final int y(Object[] objArr, int i) {
        System.arraycopy(this.b, 0, objArr, i, this.c);
        return i + this.c;
    }

    @Override // defpackage.lgh
    public final int z() {
        return this.c;
    }
}
