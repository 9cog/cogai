package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* compiled from: PG */
/* renamed from: wi  reason: default package */
/* loaded from: classes.dex */
public final class wi implements Iterator, ogz {
    private final oft a;
    private final List b = new ArrayList();
    private Iterator c;

    public wi(Iterator it, oft oftVar) {
        this.a = oftVar;
        this.c = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c.hasNext();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Iterator, java.lang.Object] */
    @Override // java.util.Iterator
    public final Object next() {
        Object next = this.c.next();
        ?? a = this.a.a(next);
        if (a != 0 && a.hasNext()) {
            this.b.add(this.c);
            this.c = a;
        } else {
            while (!this.c.hasNext() && !this.b.isEmpty()) {
                this.c = (Iterator) obr.aj(this.b);
                obr.Y(this.b);
            }
        }
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        a.b();
    }
}
