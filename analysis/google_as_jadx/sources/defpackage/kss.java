package defpackage;

import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: kss  reason: default package */
/* loaded from: classes.dex */
final class kss implements Iterator {
    final int a;
    int b = 0;
    final /* synthetic */ Object c;

    public kss(Object obj) {
        this.c = obj;
        this.a = Array.getLength(obj);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b < this.a) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            Object obj = this.c;
            int i = this.b;
            this.b = i + 1;
            return Array.get(obj, i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
