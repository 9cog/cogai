package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: oij  reason: default package */
/* loaded from: classes.dex */
public final class oij implements Iterator, ogz {
    private int a;
    private final Iterator b;

    public oij(oik oikVar) {
        this.a = oikVar.b;
        this.b = oikVar.a.a();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a > 0 && this.b.hasNext()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.a;
        if (i != 0) {
            this.a = i - 1;
            return this.b.next();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        a.b();
    }
}
