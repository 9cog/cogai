package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: ohx  reason: default package */
/* loaded from: classes.dex */
public final class ohx implements Iterator, ogz {
    final /* synthetic */ ohy a;
    private final Iterator b;
    private int c = -1;
    private Object d;

    public ohx(ohy ohyVar) {
        this.a = ohyVar;
        this.b = ohyVar.a.a();
    }

    private final void a() {
        while (this.b.hasNext()) {
            Iterator it = this.b;
            oft oftVar = this.a.b;
            Object next = it.next();
            if (((Boolean) oftVar.a(next)).booleanValue()) {
                this.d = next;
                this.c = 1;
                return;
            }
        }
        this.c = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.c == -1) {
            a();
        }
        if (this.c == 1) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.c == -1) {
            a();
        }
        if (this.c != 0) {
            Object obj = this.d;
            this.d = null;
            this.c = -1;
            return obj;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        a.b();
    }
}
