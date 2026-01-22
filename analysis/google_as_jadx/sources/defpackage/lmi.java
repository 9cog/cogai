package defpackage;
/* compiled from: PG */
/* renamed from: lmi  reason: default package */
/* loaded from: classes.dex */
public final class lmi extends lhz {
    public static final lmi a;
    private static final Object[] f;
    final transient Object[] b;
    public final transient int c;
    final transient Object[] d;
    public final transient int e;
    private final transient int g;

    static {
        Object[] objArr = new Object[0];
        f = objArr;
        a = new lmi(objArr, 0, objArr, 0, 0);
    }

    public lmi(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.b = objArr;
        this.c = i;
        this.d = objArr2;
        this.g = i2;
        this.e = i3;
    }

    @Override // defpackage.lgh
    public final int A() {
        return 0;
    }

    @Override // defpackage.lgh
    public final Object[] B() {
        return this.b;
    }

    @Override // defpackage.lhz
    public final lgq D() {
        return lgq.g(this.b, this.e);
    }

    @Override // defpackage.lhz, defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* renamed from: br */
    public final lnq iterator() {
        return w().listIterator();
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        return false;
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.d;
            if (objArr.length != 0) {
                int F = hgz.F(obj);
                while (true) {
                    int i = F & this.g;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    F = i + 1;
                }
            }
        }
        return false;
    }

    @Override // defpackage.lhz, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.e;
    }

    @Override // defpackage.lhz, defpackage.lgh
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // defpackage.lhz
    public final boolean x() {
        return true;
    }

    @Override // defpackage.lgh
    public final int y(Object[] objArr, int i) {
        System.arraycopy(this.b, 0, objArr, i, this.e);
        return i + this.e;
    }

    @Override // defpackage.lgh
    public final int z() {
        return this.e;
    }
}
