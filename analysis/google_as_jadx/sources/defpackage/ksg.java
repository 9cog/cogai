package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: ksg  reason: default package */
/* loaded from: classes.dex */
final class ksg implements Iterator {
    final /* synthetic */ ksi a;
    private int b = -1;
    private ksk c;
    private Object d;
    private boolean e;
    private boolean f;
    private ksk g;

    public ksg(ksi ksiVar) {
        this.a = ksiVar;
    }

    @Override // java.util.Iterator
    /* renamed from: a */
    public final Map.Entry next() {
        if (hasNext()) {
            this.g = this.c;
            Object obj = this.d;
            this.f = false;
            this.e = false;
            this.c = null;
            this.d = null;
            return new ksf(this.a, this.g, obj);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f) {
            this.f = true;
            this.d = null;
            while (this.d == null) {
                int i = this.b + 1;
                this.b = i;
                if (i >= this.a.b.b.size()) {
                    break;
                }
                ksi ksiVar = this.a;
                ksk c = ksiVar.b.c((String) ksiVar.b.b.get(this.b));
                this.c = c;
                this.d = c.d(this.a.a);
            }
        }
        if (this.d != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final void remove() {
        boolean z = false;
        if (this.g != null && !this.e) {
            z = true;
        }
        hgz.am(z);
        this.e = true;
        this.g.e(this.a.a, null);
    }
}
