package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: ohu  reason: default package */
/* loaded from: classes.dex */
public final class ohu implements Iterator, ogz {
    private final Iterator a;
    private int b;

    public ohu(ohv ohvVar) {
        this.a = ohvVar.a.a();
        this.b = ohvVar.b;
    }

    private final void a() {
        while (this.b > 0 && this.a.hasNext()) {
            this.a.next();
            this.b--;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        a();
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        a();
        return this.a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        a.b();
    }
}
