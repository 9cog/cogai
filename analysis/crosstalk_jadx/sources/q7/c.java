package q7;

import java.io.Serializable;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import q7.g;
import y7.p;
/* loaded from: classes.dex */
public final class c implements g, Serializable {

    /* renamed from: e  reason: collision with root package name */
    private final g f14058e;

    /* renamed from: f  reason: collision with root package name */
    private final g.b f14059f;

    /* loaded from: classes.dex */
    static final class a extends l implements p<String, g.b, String> {

        /* renamed from: e  reason: collision with root package name */
        public static final a f14060e = new a();

        a() {
            super(2);
        }

        @Override // y7.p
        /* renamed from: a */
        public final String invoke(String acc, g.b element) {
            k.e(acc, "acc");
            k.e(element, "element");
            if (acc.length() == 0) {
                return element.toString();
            }
            return acc + ", " + element;
        }
    }

    public c(g left, g.b element) {
        k.e(left, "left");
        k.e(element, "element");
        this.f14058e = left;
        this.f14059f = element;
    }

    private final boolean d(g.b bVar) {
        return k.a(b(bVar.getKey()), bVar);
    }

    private final boolean e(c cVar) {
        while (d(cVar.f14059f)) {
            g gVar = cVar.f14058e;
            if (!(gVar instanceof c)) {
                k.c(gVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return d((g.b) gVar);
            }
            cVar = (c) gVar;
        }
        return false;
    }

    private final int f() {
        int i10 = 2;
        c cVar = this;
        while (true) {
            g gVar = cVar.f14058e;
            cVar = gVar instanceof c ? (c) gVar : null;
            if (cVar == null) {
                return i10;
            }
            i10++;
        }
    }

    @Override // q7.g
    public <E extends g.b> E b(g.c<E> key) {
        k.e(key, "key");
        c cVar = this;
        while (true) {
            E e10 = (E) cVar.f14059f.b(key);
            if (e10 != null) {
                return e10;
            }
            g gVar = cVar.f14058e;
            if (!(gVar instanceof c)) {
                return (E) gVar.b(key);
            }
            cVar = (c) gVar;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (cVar.f() != f() || !cVar.e(this)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.f14058e.hashCode() + this.f14059f.hashCode();
    }

    @Override // q7.g
    public g i(g.c<?> key) {
        k.e(key, "key");
        if (this.f14059f.b(key) != null) {
            return this.f14058e;
        }
        g i10 = this.f14058e.i(key);
        return i10 == this.f14058e ? this : i10 == h.f14064e ? this.f14059f : new c(i10, this.f14059f);
    }

    @Override // q7.g
    public g l(g gVar) {
        return g.a.a(this, gVar);
    }

    public String toString() {
        return '[' + ((String) u("", a.f14060e)) + ']';
    }

    @Override // q7.g
    public <R> R u(R r9, p<? super R, ? super g.b, ? extends R> operation) {
        k.e(operation, "operation");
        return operation.invoke((Object) this.f14058e.u(r9, operation), this.f14059f);
    }
}
