package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: len  reason: default package */
/* loaded from: classes.dex */
final class len implements Iterator {
    int a;
    int b;
    int c = -1;
    final /* synthetic */ leo d;

    public len(leo leoVar) {
        this.d = leoVar;
        this.a = leoVar.b;
        this.b = leoVar.a();
    }

    private final void a() {
        if (this.d.b == this.a) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        a();
        if (hasNext()) {
            int i = this.b;
            this.c = i;
            Object c = this.d.c(i);
            this.b = this.d.b(this.b);
            return c;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        boolean z;
        a();
        if (this.c >= 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.R(z);
        this.a += 32;
        int i = this.c;
        leo leoVar = this.d;
        leoVar.remove(leoVar.c(i));
        this.b--;
        this.c = -1;
    }
}
