package p7;

import java.util.AbstractList;
/* loaded from: classes.dex */
public abstract class c<E> extends AbstractList<E> implements z7.a {
    public abstract int g();

    public abstract E m(int i10);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int i10) {
        return m(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return g();
    }
}
