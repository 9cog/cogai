package k8;

import i8.o2;
import kotlin.jvm.internal.u;
import n8.h0;
import n8.q0;
import n8.z;
import o7.r;
/* loaded from: classes.dex */
public class l<E> extends b<E> {

    /* renamed from: n  reason: collision with root package name */
    private final int f11422n;

    /* renamed from: o  reason: collision with root package name */
    private final a f11423o;

    public l(int i10, a aVar, y7.l<? super E, r> lVar) {
        super(i10, lVar);
        this.f11422n = i10;
        this.f11423o = aVar;
        if (!(aVar != a.SUSPEND)) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + u.b(b.class).a() + " instead").toString());
        }
        if (i10 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i10 + " was specified").toString());
    }

    private final Object A0(E e10, boolean z9) {
        return this.f11423o == a.DROP_LATEST ? y0(e10, z9) : z0(e10);
    }

    private final Object y0(E e10, boolean z9) {
        y7.l<E, r> lVar;
        q0 d10;
        Object c10 = super.c(e10);
        if (g.i(c10) || g.h(c10)) {
            return c10;
        }
        if (!z9 || (lVar = this.f11382c) == null || (d10 = z.d(lVar, e10, null, 2, null)) == null) {
            return g.f11416b.c(r.f12379a);
        }
        throw d10;
    }

    private final Object z0(E e10) {
        i iVar;
        h0 h0Var = c.f11396d;
        i iVar2 = (i) b.f11376i.get(this);
        while (true) {
            long andIncrement = b.f11372e.getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean S = S(andIncrement);
            int i10 = c.f11394b;
            long j11 = j10 / i10;
            int i11 = (int) (j10 % i10);
            if (iVar2.f12117g != j11) {
                i C = C(j11, iVar2);
                if (C != null) {
                    iVar = C;
                } else if (S) {
                    return g.f11416b.a(H());
                }
            } else {
                iVar = iVar2;
            }
            int t02 = t0(iVar, i11, e10, j10, h0Var, S);
            if (t02 == 0) {
                iVar.b();
                return g.f11416b.c(r.f12379a);
            } else if (t02 == 1) {
                return g.f11416b.c(r.f12379a);
            } else {
                if (t02 == 2) {
                    if (S) {
                        iVar.p();
                        return g.f11416b.a(H());
                    }
                    o2 o2Var = h0Var instanceof o2 ? (o2) h0Var : null;
                    if (o2Var != null) {
                        f0(o2Var, iVar, i11);
                    }
                    y((iVar.f12117g * i10) + i11);
                    return g.f11416b.c(r.f12379a);
                } else if (t02 == 3) {
                    throw new IllegalStateException("unexpected".toString());
                } else {
                    if (t02 == 4) {
                        if (j10 < G()) {
                            iVar.b();
                        }
                        return g.f11416b.a(H());
                    }
                    if (t02 == 5) {
                        iVar.b();
                    }
                    iVar2 = iVar;
                }
            }
        }
    }

    @Override // k8.b
    protected boolean T() {
        return this.f11423o == a.DROP_OLDEST;
    }

    @Override // k8.b, k8.o
    public Object c(E e10) {
        return A0(e10, false);
    }
}
