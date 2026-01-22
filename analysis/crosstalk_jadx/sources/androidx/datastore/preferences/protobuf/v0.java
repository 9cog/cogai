package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.d0;
import androidx.datastore.preferences.protobuf.t1;
import androidx.datastore.preferences.protobuf.u;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class v0<T> implements g1<T> {

    /* renamed from: a  reason: collision with root package name */
    private final r0 f4008a;

    /* renamed from: b  reason: collision with root package name */
    private final n1<?, ?> f4009b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f4010c;

    /* renamed from: d  reason: collision with root package name */
    private final q<?> f4011d;

    private v0(n1<?, ?> n1Var, q<?> qVar, r0 r0Var) {
        this.f4009b = n1Var;
        this.f4010c = qVar.e(r0Var);
        this.f4011d = qVar;
        this.f4008a = r0Var;
    }

    private <UT, UB> int j(n1<UT, UB> n1Var, T t9) {
        return n1Var.i(n1Var.g(t9));
    }

    private <UT, UB, ET extends u.b<ET>> void k(n1<UT, UB> n1Var, q<ET> qVar, T t9, f1 f1Var, p pVar) {
        UB f10 = n1Var.f(t9);
        u<ET> d10 = qVar.d(t9);
        do {
            try {
                if (f1Var.A() == Integer.MAX_VALUE) {
                    return;
                }
            } finally {
                n1Var.o(t9, f10);
            }
        } while (m(f1Var, pVar, qVar, d10, n1Var, f10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> v0<T> l(n1<?, ?> n1Var, q<?> qVar, r0 r0Var) {
        return new v0<>(n1Var, qVar, r0Var);
    }

    private <UT, UB, ET extends u.b<ET>> boolean m(f1 f1Var, p pVar, q<ET> qVar, u<ET> uVar, n1<UT, UB> n1Var, UB ub) {
        int h10 = f1Var.h();
        if (h10 != t1.f3977a) {
            if (t1.b(h10) == 2) {
                Object b10 = qVar.b(pVar, this.f4008a, t1.a(h10));
                if (b10 != null) {
                    qVar.h(f1Var, b10, pVar, uVar);
                    return true;
                }
                return n1Var.m(ub, f1Var);
            }
            return f1Var.H();
        }
        int i10 = 0;
        Object obj = null;
        h hVar = null;
        while (f1Var.A() != Integer.MAX_VALUE) {
            int h11 = f1Var.h();
            if (h11 == t1.f3979c) {
                i10 = f1Var.o();
                obj = qVar.b(pVar, this.f4008a, i10);
            } else if (h11 == t1.f3980d) {
                if (obj != null) {
                    qVar.h(f1Var, obj, pVar, uVar);
                } else {
                    hVar = f1Var.D();
                }
            } else if (!f1Var.H()) {
                break;
            }
        }
        if (f1Var.h() == t1.f3978b) {
            if (hVar != null) {
                if (obj != null) {
                    qVar.i(hVar, obj, pVar, uVar);
                } else {
                    n1Var.d(ub, i10, hVar);
                }
            }
            return true;
        }
        throw b0.a();
    }

    private <UT, UB> void n(n1<UT, UB> n1Var, T t9, u1 u1Var) {
        n1Var.s(n1Var.g(t9), u1Var);
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public void a(T t9, T t10) {
        i1.G(this.f4009b, t9, t10);
        if (this.f4010c) {
            i1.E(this.f4011d, t9, t10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public void b(T t9, f1 f1Var, p pVar) {
        k(this.f4009b, this.f4011d, t9, f1Var, pVar);
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public void c(T t9) {
        this.f4009b.j(t9);
        this.f4011d.f(t9);
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public final boolean d(T t9) {
        return this.f4011d.c(t9).p();
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public void e(T t9, u1 u1Var) {
        Iterator<Map.Entry<?, Object>> s9 = this.f4011d.c(t9).s();
        while (s9.hasNext()) {
            Map.Entry<?, Object> next = s9.next();
            u.b bVar = (u.b) next.getKey();
            if (bVar.s() != t1.c.MESSAGE || bVar.h() || bVar.t()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            u1Var.c(bVar.d(), next instanceof d0.b ? ((d0.b) next).a().e() : next.getValue());
        }
        n(this.f4009b, t9, u1Var);
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public boolean f(T t9, T t10) {
        if (this.f4009b.g(t9).equals(this.f4009b.g(t10))) {
            if (this.f4010c) {
                return this.f4011d.c(t9).equals(this.f4011d.c(t10));
            }
            return true;
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public int g(T t9) {
        int j10 = j(this.f4009b, t9) + 0;
        return this.f4010c ? j10 + this.f4011d.c(t9).j() : j10;
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public T h() {
        return (T) this.f4008a.i().m();
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public int i(T t9) {
        int hashCode = this.f4009b.g(t9).hashCode();
        return this.f4010c ? (hashCode * 53) + this.f4011d.c(t9).hashCode() : hashCode;
    }
}
