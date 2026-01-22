package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: lei  reason: default package */
/* loaded from: classes.dex */
abstract class lei implements Iterator {
    int b;
    int c;
    int d = -1;
    final /* synthetic */ lem e;

    public lei(lem lemVar) {
        this.e = lemVar;
        this.b = lemVar.e;
        this.c = lemVar.a();
    }

    private final void b() {
        if (this.e.e == this.b) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    public abstract Object a(int i);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.c >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        b();
        if (hasNext()) {
            int i = this.c;
            this.d = i;
            Object a = a(i);
            this.c = this.e.b(this.c);
            return a;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        boolean z;
        b();
        if (this.d >= 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.R(z);
        this.b += 32;
        int i = this.d;
        lem lemVar = this.e;
        lemVar.remove(lemVar.e(i));
        this.c--;
        this.d = -1;
    }
}
