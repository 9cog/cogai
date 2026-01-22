package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: jki  reason: default package */
/* loaded from: classes.dex */
final class jki implements Iterator {
    final /* synthetic */ jkj a;
    private int b;

    public jki(jkj jkjVar) {
        this.a = jkjVar;
        this.b = jkjVar.c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b != this.a.b) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        hgz.am(hasNext());
        Object[] objArr = this.a.a;
        int i = this.b;
        Object obj = objArr[i];
        this.b = jkj.a(i);
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
