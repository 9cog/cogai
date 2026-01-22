package defpackage;

import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: ksl  reason: default package */
/* loaded from: classes.dex */
final class ksl implements Iterator {
    private boolean a;
    private final Iterator b;
    private final Iterator c;

    public ksl(kso ksoVar, ksh kshVar) {
        this.b = kshVar.iterator();
        this.c = ksoVar.a.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.b.hasNext() && !this.c.hasNext()) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (!this.a) {
            if (this.b.hasNext()) {
                return ((ksg) this.b).next();
            }
            this.a = true;
        }
        return (Map.Entry) this.c.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.a) {
            this.c.remove();
        }
        this.b.remove();
    }
}
