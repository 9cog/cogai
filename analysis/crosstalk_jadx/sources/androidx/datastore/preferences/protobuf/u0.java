package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a0;
import androidx.datastore.preferences.protobuf.b0;
import androidx.datastore.preferences.protobuf.h;
import androidx.datastore.preferences.protobuf.k0;
import androidx.datastore.preferences.protobuf.t1;
import androidx.datastore.preferences.protobuf.u;
import androidx.datastore.preferences.protobuf.u1;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;
/* loaded from: classes.dex */
final class u0<T> implements g1<T> {

    /* renamed from: r  reason: collision with root package name */
    private static final int[] f3987r = new int[0];

    /* renamed from: s  reason: collision with root package name */
    private static final Unsafe f3988s = r1.B();

    /* renamed from: a  reason: collision with root package name */
    private final int[] f3989a;

    /* renamed from: b  reason: collision with root package name */
    private final Object[] f3990b;

    /* renamed from: c  reason: collision with root package name */
    private final int f3991c;

    /* renamed from: d  reason: collision with root package name */
    private final int f3992d;

    /* renamed from: e  reason: collision with root package name */
    private final r0 f3993e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f3994f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f3995g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f3996h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f3997i;

    /* renamed from: j  reason: collision with root package name */
    private final int[] f3998j;

    /* renamed from: k  reason: collision with root package name */
    private final int f3999k;

    /* renamed from: l  reason: collision with root package name */
    private final int f4000l;

    /* renamed from: m  reason: collision with root package name */
    private final w0 f4001m;

    /* renamed from: n  reason: collision with root package name */
    private final h0 f4002n;

    /* renamed from: o  reason: collision with root package name */
    private final n1<?, ?> f4003o;

    /* renamed from: p  reason: collision with root package name */
    private final q<?> f4004p;

    /* renamed from: q  reason: collision with root package name */
    private final m0 f4005q;

    private u0(int[] iArr, Object[] objArr, int i10, int i11, r0 r0Var, boolean z9, boolean z10, int[] iArr2, int i12, int i13, w0 w0Var, h0 h0Var, n1<?, ?> n1Var, q<?> qVar, m0 m0Var) {
        this.f3989a = iArr;
        this.f3990b = objArr;
        this.f3991c = i10;
        this.f3992d = i11;
        this.f3995g = r0Var instanceof y;
        this.f3996h = z9;
        this.f3994f = qVar != null && qVar.e(r0Var);
        this.f3997i = z10;
        this.f3998j = iArr2;
        this.f3999k = i12;
        this.f4000l = i13;
        this.f4001m = w0Var;
        this.f4002n = h0Var;
        this.f4003o = n1Var;
        this.f4004p = qVar;
        this.f3993e = r0Var;
        this.f4005q = m0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean A(Object obj, int i10, g1 g1Var) {
        return g1Var.d(r1.A(obj, R(i10)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean B(Object obj, int i10, int i11) {
        List list = (List) r1.A(obj, R(i10));
        if (list.isEmpty()) {
            return true;
        }
        g1 s9 = s(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (!s9.d(list.get(i12))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [androidx.datastore.preferences.protobuf.g1] */
    private boolean C(T t9, int i10, int i11) {
        Map<?, ?> h10 = this.f4005q.h(r1.A(t9, R(i10)));
        if (h10.isEmpty()) {
            return true;
        }
        if (this.f4005q.c(r(i11)).f3910c.g() != t1.c.MESSAGE) {
            return true;
        }
        g1<T> g1Var = 0;
        for (Object obj : h10.values()) {
            if (g1Var == null) {
                g1Var = c1.a().d(obj.getClass());
            }
            boolean d10 = g1Var.d(obj);
            g1Var = g1Var;
            if (!d10) {
                return false;
            }
        }
        return true;
    }

    private boolean D(T t9, T t10, int i10) {
        long Y = Y(i10) & 1048575;
        return r1.x(t9, Y) == r1.x(t10, Y);
    }

    private boolean E(T t9, int i10, int i11) {
        return r1.x(t9, (long) (Y(i11) & 1048575)) == i10;
    }

    private static boolean F(int i10) {
        return (i10 & 268435456) != 0;
    }

    private static List<?> G(Object obj, long j10) {
        return (List) r1.A(obj, j10);
    }

    private static <T> long H(T t9, long j10) {
        return r1.y(t9, j10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:327:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0077, code lost:
        r0 = r16.f3999k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007b, code lost:
        if (r0 >= r16.f4000l) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007d, code lost:
        r13 = n(r19, r16.f3998j[r0], r13, r17);
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0088, code lost:
        if (r13 == null) goto L296;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008a, code lost:
        r17.o(r19, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008d, code lost:
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private <UT, UB, ET extends u.b<ET>> void I(n1<UT, UB> n1Var, q<ET> qVar, T t9, f1 f1Var, p pVar) {
        Object h10;
        long R;
        int u9;
        List<Double> e10;
        List<Float> e11;
        List<Long> e12;
        List<Long> e13;
        List<Integer> e14;
        List<Long> e15;
        List<Integer> e16;
        List<Boolean> e17;
        List<Integer> e18;
        List<Integer> e19;
        a0.e q10;
        List<Integer> e20;
        List<Long> e21;
        List<Integer> e22;
        List<Long> e23;
        Object obj = null;
        u<ET> uVar = null;
        while (true) {
            try {
                int A = f1Var.A();
                int X = X(A);
                if (X >= 0) {
                    int i02 = i0(X);
                    try {
                        switch (h0(i02)) {
                            case 0:
                                r1.K(t9, R(i02), f1Var.readDouble());
                                e0(t9, X);
                                break;
                            case 1:
                                r1.L(t9, R(i02), f1Var.readFloat());
                                e0(t9, X);
                                break;
                            case 2:
                                r1.N(t9, R(i02), f1Var.M());
                                e0(t9, X);
                                break;
                            case 3:
                                r1.N(t9, R(i02), f1Var.c());
                                e0(t9, X);
                                break;
                            case 4:
                                r1.M(t9, R(i02), f1Var.F());
                                e0(t9, X);
                                break;
                            case 5:
                                r1.N(t9, R(i02), f1Var.d());
                                e0(t9, X);
                                break;
                            case 6:
                                r1.M(t9, R(i02), f1Var.j());
                                e0(t9, X);
                                break;
                            case 7:
                                r1.E(t9, R(i02), f1Var.k());
                                e0(t9, X);
                                break;
                            case 8:
                                b0(t9, i02, f1Var);
                                e0(t9, X);
                                break;
                            case 9:
                                if (y(t9, X)) {
                                    h10 = a0.h(r1.A(t9, R(i02)), f1Var.a(s(X), pVar));
                                    R = R(i02);
                                    r1.O(t9, R, h10);
                                    break;
                                } else {
                                    r1.O(t9, R(i02), f1Var.a(s(X), pVar));
                                    e0(t9, X);
                                    break;
                                }
                            case 10:
                                r1.O(t9, R(i02), f1Var.D());
                                e0(t9, X);
                                break;
                            case 11:
                                r1.M(t9, R(i02), f1Var.o());
                                e0(t9, X);
                                break;
                            case 12:
                                u9 = f1Var.u();
                                a0.e q11 = q(X);
                                if (q11 != null && !q11.a(u9)) {
                                    obj = i1.L(A, u9, obj, n1Var);
                                    break;
                                } else {
                                    r1.M(t9, R(i02), u9);
                                    e0(t9, X);
                                    break;
                                }
                                break;
                            case 13:
                                r1.M(t9, R(i02), f1Var.I());
                                e0(t9, X);
                                break;
                            case 14:
                                r1.N(t9, R(i02), f1Var.l());
                                e0(t9, X);
                                break;
                            case 15:
                                r1.M(t9, R(i02), f1Var.w());
                                e0(t9, X);
                                break;
                            case 16:
                                r1.N(t9, R(i02), f1Var.x());
                                e0(t9, X);
                                break;
                            case 17:
                                if (y(t9, X)) {
                                    h10 = a0.h(r1.A(t9, R(i02)), f1Var.P(s(X), pVar));
                                    R = R(i02);
                                    r1.O(t9, R, h10);
                                    break;
                                } else {
                                    r1.O(t9, R(i02), f1Var.P(s(X), pVar));
                                    e0(t9, X);
                                    break;
                                }
                            case 18:
                                e10 = this.f4002n.e(t9, R(i02));
                                f1Var.K(e10);
                                break;
                            case 19:
                                e11 = this.f4002n.e(t9, R(i02));
                                f1Var.E(e11);
                                break;
                            case 20:
                                e12 = this.f4002n.e(t9, R(i02));
                                f1Var.p(e12);
                                break;
                            case 21:
                                e13 = this.f4002n.e(t9, R(i02));
                                f1Var.m(e13);
                                break;
                            case 22:
                                e14 = this.f4002n.e(t9, R(i02));
                                f1Var.r(e14);
                                break;
                            case 23:
                                e15 = this.f4002n.e(t9, R(i02));
                                f1Var.O(e15);
                                break;
                            case 24:
                                e16 = this.f4002n.e(t9, R(i02));
                                f1Var.v(e16);
                                break;
                            case 25:
                                e17 = this.f4002n.e(t9, R(i02));
                                f1Var.y(e17);
                                break;
                            case 26:
                                c0(t9, i02, f1Var);
                                break;
                            case 27:
                                a0(t9, i02, f1Var, s(X), pVar);
                                break;
                            case 28:
                                f1Var.J(this.f4002n.e(t9, R(i02)));
                                break;
                            case 29:
                                e18 = this.f4002n.e(t9, R(i02));
                                f1Var.i(e18);
                                break;
                            case 30:
                                e19 = this.f4002n.e(t9, R(i02));
                                f1Var.s(e19);
                                q10 = q(X);
                                obj = i1.A(A, e19, q10, obj, n1Var);
                                break;
                            case 31:
                                e20 = this.f4002n.e(t9, R(i02));
                                f1Var.f(e20);
                                break;
                            case 32:
                                e21 = this.f4002n.e(t9, R(i02));
                                f1Var.q(e21);
                                break;
                            case 33:
                                e22 = this.f4002n.e(t9, R(i02));
                                f1Var.b(e22);
                                break;
                            case 34:
                                e23 = this.f4002n.e(t9, R(i02));
                                f1Var.g(e23);
                                break;
                            case 35:
                                e10 = this.f4002n.e(t9, R(i02));
                                f1Var.K(e10);
                                break;
                            case 36:
                                e11 = this.f4002n.e(t9, R(i02));
                                f1Var.E(e11);
                                break;
                            case 37:
                                e12 = this.f4002n.e(t9, R(i02));
                                f1Var.p(e12);
                                break;
                            case 38:
                                e13 = this.f4002n.e(t9, R(i02));
                                f1Var.m(e13);
                                break;
                            case 39:
                                e14 = this.f4002n.e(t9, R(i02));
                                f1Var.r(e14);
                                break;
                            case 40:
                                e15 = this.f4002n.e(t9, R(i02));
                                f1Var.O(e15);
                                break;
                            case 41:
                                e16 = this.f4002n.e(t9, R(i02));
                                f1Var.v(e16);
                                break;
                            case 42:
                                e17 = this.f4002n.e(t9, R(i02));
                                f1Var.y(e17);
                                break;
                            case 43:
                                e18 = this.f4002n.e(t9, R(i02));
                                f1Var.i(e18);
                                break;
                            case 44:
                                e19 = this.f4002n.e(t9, R(i02));
                                f1Var.s(e19);
                                q10 = q(X);
                                obj = i1.A(A, e19, q10, obj, n1Var);
                                break;
                            case 45:
                                e20 = this.f4002n.e(t9, R(i02));
                                f1Var.f(e20);
                                break;
                            case 46:
                                e21 = this.f4002n.e(t9, R(i02));
                                f1Var.q(e21);
                                break;
                            case 47:
                                e22 = this.f4002n.e(t9, R(i02));
                                f1Var.b(e22);
                                break;
                            case 48:
                                e23 = this.f4002n.e(t9, R(i02));
                                f1Var.g(e23);
                                break;
                            case 49:
                                Z(t9, R(i02), f1Var, s(X), pVar);
                                break;
                            case 50:
                                J(t9, X, r(X), pVar, f1Var);
                                break;
                            case 51:
                                r1.O(t9, R(i02), Double.valueOf(f1Var.readDouble()));
                                f0(t9, A, X);
                                break;
                            case 52:
                                r1.O(t9, R(i02), Float.valueOf(f1Var.readFloat()));
                                f0(t9, A, X);
                                break;
                            case 53:
                                r1.O(t9, R(i02), Long.valueOf(f1Var.M()));
                                f0(t9, A, X);
                                break;
                            case 54:
                                r1.O(t9, R(i02), Long.valueOf(f1Var.c()));
                                f0(t9, A, X);
                                break;
                            case 55:
                                r1.O(t9, R(i02), Integer.valueOf(f1Var.F()));
                                f0(t9, A, X);
                                break;
                            case 56:
                                r1.O(t9, R(i02), Long.valueOf(f1Var.d()));
                                f0(t9, A, X);
                                break;
                            case 57:
                                r1.O(t9, R(i02), Integer.valueOf(f1Var.j()));
                                f0(t9, A, X);
                                break;
                            case 58:
                                r1.O(t9, R(i02), Boolean.valueOf(f1Var.k()));
                                f0(t9, A, X);
                                break;
                            case 59:
                                b0(t9, i02, f1Var);
                                f0(t9, A, X);
                                break;
                            case 60:
                                if (E(t9, A, X)) {
                                    r1.O(t9, R(i02), a0.h(r1.A(t9, R(i02)), f1Var.a(s(X), pVar)));
                                } else {
                                    r1.O(t9, R(i02), f1Var.a(s(X), pVar));
                                    e0(t9, X);
                                }
                                f0(t9, A, X);
                                break;
                            case 61:
                                r1.O(t9, R(i02), f1Var.D());
                                f0(t9, A, X);
                                break;
                            case 62:
                                r1.O(t9, R(i02), Integer.valueOf(f1Var.o()));
                                f0(t9, A, X);
                                break;
                            case 63:
                                u9 = f1Var.u();
                                a0.e q12 = q(X);
                                if (q12 != null && !q12.a(u9)) {
                                    obj = i1.L(A, u9, obj, n1Var);
                                    break;
                                }
                                r1.O(t9, R(i02), Integer.valueOf(u9));
                                f0(t9, A, X);
                                break;
                            case 64:
                                r1.O(t9, R(i02), Integer.valueOf(f1Var.I()));
                                f0(t9, A, X);
                                break;
                            case 65:
                                r1.O(t9, R(i02), Long.valueOf(f1Var.l()));
                                f0(t9, A, X);
                                break;
                            case 66:
                                r1.O(t9, R(i02), Integer.valueOf(f1Var.w()));
                                f0(t9, A, X);
                                break;
                            case 67:
                                r1.O(t9, R(i02), Long.valueOf(f1Var.x()));
                                f0(t9, A, X);
                                break;
                            case 68:
                                r1.O(t9, R(i02), f1Var.P(s(X), pVar));
                                f0(t9, A, X);
                                break;
                            default:
                                if (obj == null) {
                                    obj = n1Var.n();
                                }
                                if (!n1Var.m(obj, f1Var)) {
                                    for (int i10 = this.f3999k; i10 < this.f4000l; i10++) {
                                        obj = n(t9, this.f3998j[i10], obj, n1Var);
                                    }
                                    if (obj != null) {
                                        n1Var.o(t9, obj);
                                        return;
                                    }
                                    return;
                                }
                                break;
                        }
                    } catch (b0.a unused) {
                        if (!n1Var.q(f1Var)) {
                            if (obj == null) {
                                obj = n1Var.f(t9);
                            }
                            if (!n1Var.m(obj, f1Var)) {
                                for (int i11 = this.f3999k; i11 < this.f4000l; i11++) {
                                    obj = n(t9, this.f3998j[i11], obj, n1Var);
                                }
                                if (obj != null) {
                                    n1Var.o(t9, obj);
                                    return;
                                }
                                return;
                            }
                        } else if (!f1Var.H()) {
                            for (int i12 = this.f3999k; i12 < this.f4000l; i12++) {
                                obj = n(t9, this.f3998j[i12], obj, n1Var);
                            }
                            if (obj != null) {
                                n1Var.o(t9, obj);
                                return;
                            }
                            return;
                        }
                    }
                } else if (A == Integer.MAX_VALUE) {
                    for (int i13 = this.f3999k; i13 < this.f4000l; i13++) {
                        obj = n(t9, this.f3998j[i13], obj, n1Var);
                    }
                    if (obj != null) {
                        n1Var.o(t9, obj);
                        return;
                    }
                    return;
                } else {
                    Object b10 = !this.f3994f ? null : qVar.b(pVar, this.f3993e, A);
                    if (b10 != null) {
                        if (uVar == null) {
                            uVar = qVar.d(t9);
                        }
                        obj = qVar.g(f1Var, b10, pVar, uVar, obj, n1Var);
                    } else if (!n1Var.q(f1Var)) {
                        if (obj == null) {
                            obj = n1Var.f(t9);
                        }
                        if (n1Var.m(obj, f1Var)) {
                        }
                    } else if (f1Var.H()) {
                    }
                }
            } catch (Throwable th) {
                for (int i14 = this.f3999k; i14 < this.f4000l; i14++) {
                    obj = n(t9, this.f3998j[i14], obj, n1Var);
                }
                if (obj != null) {
                    n1Var.o(t9, obj);
                }
                throw th;
            }
        }
    }

    private final <K, V> void J(Object obj, int i10, Object obj2, p pVar, f1 f1Var) {
        long R = R(i0(i10));
        Object A = r1.A(obj, R);
        if (A == null) {
            A = this.f4005q.e(obj2);
            r1.O(obj, R, A);
        } else if (this.f4005q.g(A)) {
            Object e10 = this.f4005q.e(obj2);
            this.f4005q.a(e10, A);
            r1.O(obj, R, e10);
            A = e10;
        }
        f1Var.t(this.f4005q.d(A), this.f4005q.c(obj2), pVar);
    }

    private void K(T t9, T t10, int i10) {
        long R = R(i0(i10));
        if (y(t10, i10)) {
            Object A = r1.A(t9, R);
            Object A2 = r1.A(t10, R);
            if (A != null && A2 != null) {
                A2 = a0.h(A, A2);
            } else if (A2 == null) {
                return;
            }
            r1.O(t9, R, A2);
            e0(t9, i10);
        }
    }

    private void L(T t9, T t10, int i10) {
        int i02 = i0(i10);
        int Q = Q(i10);
        long R = R(i02);
        if (E(t10, Q, i10)) {
            Object A = r1.A(t9, R);
            Object A2 = r1.A(t10, R);
            if (A != null && A2 != null) {
                A2 = a0.h(A, A2);
            } else if (A2 == null) {
                return;
            }
            r1.O(t9, R, A2);
            f0(t9, Q, i10);
        }
    }

    private void M(T t9, T t10, int i10) {
        int i02 = i0(i10);
        long R = R(i02);
        int Q = Q(i10);
        switch (h0(i02)) {
            case 0:
                if (y(t10, i10)) {
                    r1.K(t9, R, r1.v(t10, R));
                    e0(t9, i10);
                    return;
                }
                return;
            case 1:
                if (y(t10, i10)) {
                    r1.L(t9, R, r1.w(t10, R));
                    e0(t9, i10);
                    return;
                }
                return;
            case 2:
                if (!y(t10, i10)) {
                    return;
                }
                r1.N(t9, R, r1.y(t10, R));
                e0(t9, i10);
                return;
            case 3:
                if (!y(t10, i10)) {
                    return;
                }
                r1.N(t9, R, r1.y(t10, R));
                e0(t9, i10);
                return;
            case 4:
                if (!y(t10, i10)) {
                    return;
                }
                r1.M(t9, R, r1.x(t10, R));
                e0(t9, i10);
                return;
            case 5:
                if (!y(t10, i10)) {
                    return;
                }
                r1.N(t9, R, r1.y(t10, R));
                e0(t9, i10);
                return;
            case 6:
                if (!y(t10, i10)) {
                    return;
                }
                r1.M(t9, R, r1.x(t10, R));
                e0(t9, i10);
                return;
            case 7:
                if (y(t10, i10)) {
                    r1.E(t9, R, r1.p(t10, R));
                    e0(t9, i10);
                    return;
                }
                return;
            case 8:
                if (!y(t10, i10)) {
                    return;
                }
                r1.O(t9, R, r1.A(t10, R));
                e0(t9, i10);
                return;
            case 9:
            case 17:
                K(t9, t10, i10);
                return;
            case 10:
                if (!y(t10, i10)) {
                    return;
                }
                r1.O(t9, R, r1.A(t10, R));
                e0(t9, i10);
                return;
            case 11:
                if (!y(t10, i10)) {
                    return;
                }
                r1.M(t9, R, r1.x(t10, R));
                e0(t9, i10);
                return;
            case 12:
                if (!y(t10, i10)) {
                    return;
                }
                r1.M(t9, R, r1.x(t10, R));
                e0(t9, i10);
                return;
            case 13:
                if (!y(t10, i10)) {
                    return;
                }
                r1.M(t9, R, r1.x(t10, R));
                e0(t9, i10);
                return;
            case 14:
                if (!y(t10, i10)) {
                    return;
                }
                r1.N(t9, R, r1.y(t10, R));
                e0(t9, i10);
                return;
            case 15:
                if (!y(t10, i10)) {
                    return;
                }
                r1.M(t9, R, r1.x(t10, R));
                e0(t9, i10);
                return;
            case 16:
                if (!y(t10, i10)) {
                    return;
                }
                r1.N(t9, R, r1.y(t10, R));
                e0(t9, i10);
                return;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.f4002n.d(t9, t10, R);
                return;
            case 50:
                i1.F(this.f4005q, t9, t10, R);
                return;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (!E(t10, Q, i10)) {
                    return;
                }
                r1.O(t9, R, r1.A(t10, R));
                f0(t9, Q, i10);
                return;
            case 60:
            case 68:
                L(t9, t10, i10);
                return;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (!E(t10, Q, i10)) {
                    return;
                }
                r1.O(t9, R, r1.A(t10, R));
                f0(t9, Q, i10);
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> u0<T> N(Class<T> cls, p0 p0Var, w0 w0Var, h0 h0Var, n1<?, ?> n1Var, q<?> qVar, m0 m0Var) {
        return p0Var instanceof e1 ? P((e1) p0Var, w0Var, h0Var, n1Var, qVar, m0Var) : O((k1) p0Var, w0Var, h0Var, n1Var, qVar, m0Var);
    }

    static <T> u0<T> O(k1 k1Var, w0 w0Var, h0 h0Var, n1<?, ?> n1Var, q<?> qVar, m0 m0Var) {
        boolean z9 = k1Var.c() == b1.PROTO3;
        t[] e10 = k1Var.e();
        if (e10.length != 0) {
            t tVar = e10[0];
            throw null;
        }
        int length = e10.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        if (e10.length > 0) {
            t tVar2 = e10[0];
            throw null;
        }
        int[] d10 = k1Var.d();
        if (d10 == null) {
            d10 = f3987r;
        }
        if (e10.length > 0) {
            t tVar3 = e10[0];
            throw null;
        }
        int[] iArr2 = f3987r;
        int[] iArr3 = f3987r;
        int[] iArr4 = new int[d10.length + iArr2.length + iArr3.length];
        System.arraycopy(d10, 0, iArr4, 0, d10.length);
        System.arraycopy(iArr2, 0, iArr4, d10.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, d10.length + iArr2.length, iArr3.length);
        return new u0<>(iArr, objArr, 0, 0, k1Var.b(), z9, true, iArr4, d10.length, d10.length + iArr2.length, w0Var, h0Var, n1Var, qVar, m0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x039f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static <T> u0<T> P(e1 e1Var, w0 w0Var, h0 h0Var, n1<?, ?> n1Var, q<?> qVar, m0 m0Var) {
        int i10;
        int charAt;
        int charAt2;
        int charAt3;
        int i11;
        int i12;
        int[] iArr;
        int i13;
        int i14;
        char charAt4;
        int i15;
        char charAt5;
        int i16;
        char charAt6;
        int i17;
        char charAt7;
        int i18;
        char charAt8;
        int i19;
        char charAt9;
        int i20;
        char charAt10;
        int i21;
        char charAt11;
        int i22;
        int i23;
        boolean z9;
        int i24;
        int[] iArr2;
        int i25;
        int i26;
        int i27;
        int objectFieldOffset;
        String str;
        Class<?> cls;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        Field d02;
        int i33;
        char charAt12;
        int i34;
        int i35;
        Object obj;
        Field d03;
        Object obj2;
        Field d04;
        int i36;
        char charAt13;
        int i37;
        char charAt14;
        int i38;
        char charAt15;
        int i39;
        char charAt16;
        char charAt17;
        int i40 = 0;
        boolean z10 = e1Var.c() == b1.PROTO3;
        String e10 = e1Var.e();
        int length = e10.length();
        int charAt18 = e10.charAt(0);
        if (charAt18 >= 55296) {
            int i41 = charAt18 & 8191;
            int i42 = 1;
            int i43 = 13;
            while (true) {
                i10 = i42 + 1;
                charAt17 = e10.charAt(i42);
                if (charAt17 < 55296) {
                    break;
                }
                i41 |= (charAt17 & 8191) << i43;
                i43 += 13;
                i42 = i10;
            }
            charAt18 = i41 | (charAt17 << i43);
        } else {
            i10 = 1;
        }
        int i44 = i10 + 1;
        int charAt19 = e10.charAt(i10);
        if (charAt19 >= 55296) {
            int i45 = charAt19 & 8191;
            int i46 = 13;
            while (true) {
                i39 = i44 + 1;
                charAt16 = e10.charAt(i44);
                if (charAt16 < 55296) {
                    break;
                }
                i45 |= (charAt16 & 8191) << i46;
                i46 += 13;
                i44 = i39;
            }
            charAt19 = i45 | (charAt16 << i46);
            i44 = i39;
        }
        if (charAt19 == 0) {
            iArr = f3987r;
            i12 = 0;
            i13 = 0;
            charAt = 0;
            charAt2 = 0;
            i11 = 0;
            charAt3 = 0;
        } else {
            int i47 = i44 + 1;
            int charAt20 = e10.charAt(i44);
            if (charAt20 >= 55296) {
                int i48 = charAt20 & 8191;
                int i49 = 13;
                while (true) {
                    i21 = i47 + 1;
                    charAt11 = e10.charAt(i47);
                    if (charAt11 < 55296) {
                        break;
                    }
                    i48 |= (charAt11 & 8191) << i49;
                    i49 += 13;
                    i47 = i21;
                }
                charAt20 = i48 | (charAt11 << i49);
                i47 = i21;
            }
            int i50 = i47 + 1;
            int charAt21 = e10.charAt(i47);
            if (charAt21 >= 55296) {
                int i51 = charAt21 & 8191;
                int i52 = 13;
                while (true) {
                    i20 = i50 + 1;
                    charAt10 = e10.charAt(i50);
                    if (charAt10 < 55296) {
                        break;
                    }
                    i51 |= (charAt10 & 8191) << i52;
                    i52 += 13;
                    i50 = i20;
                }
                charAt21 = i51 | (charAt10 << i52);
                i50 = i20;
            }
            int i53 = i50 + 1;
            int charAt22 = e10.charAt(i50);
            if (charAt22 >= 55296) {
                int i54 = charAt22 & 8191;
                int i55 = 13;
                while (true) {
                    i19 = i53 + 1;
                    charAt9 = e10.charAt(i53);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i54 |= (charAt9 & 8191) << i55;
                    i55 += 13;
                    i53 = i19;
                }
                charAt22 = i54 | (charAt9 << i55);
                i53 = i19;
            }
            int i56 = i53 + 1;
            charAt = e10.charAt(i53);
            if (charAt >= 55296) {
                int i57 = charAt & 8191;
                int i58 = 13;
                while (true) {
                    i18 = i56 + 1;
                    charAt8 = e10.charAt(i56);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i57 |= (charAt8 & 8191) << i58;
                    i58 += 13;
                    i56 = i18;
                }
                charAt = i57 | (charAt8 << i58);
                i56 = i18;
            }
            int i59 = i56 + 1;
            charAt2 = e10.charAt(i56);
            if (charAt2 >= 55296) {
                int i60 = charAt2 & 8191;
                int i61 = 13;
                while (true) {
                    i17 = i59 + 1;
                    charAt7 = e10.charAt(i59);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i60 |= (charAt7 & 8191) << i61;
                    i61 += 13;
                    i59 = i17;
                }
                charAt2 = i60 | (charAt7 << i61);
                i59 = i17;
            }
            int i62 = i59 + 1;
            int charAt23 = e10.charAt(i59);
            if (charAt23 >= 55296) {
                int i63 = charAt23 & 8191;
                int i64 = 13;
                while (true) {
                    i16 = i62 + 1;
                    charAt6 = e10.charAt(i62);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i63 |= (charAt6 & 8191) << i64;
                    i64 += 13;
                    i62 = i16;
                }
                charAt23 = i63 | (charAt6 << i64);
                i62 = i16;
            }
            int i65 = i62 + 1;
            int charAt24 = e10.charAt(i62);
            if (charAt24 >= 55296) {
                int i66 = charAt24 & 8191;
                int i67 = 13;
                while (true) {
                    i15 = i65 + 1;
                    charAt5 = e10.charAt(i65);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i66 |= (charAt5 & 8191) << i67;
                    i67 += 13;
                    i65 = i15;
                }
                charAt24 = i66 | (charAt5 << i67);
                i65 = i15;
            }
            int i68 = i65 + 1;
            charAt3 = e10.charAt(i65);
            if (charAt3 >= 55296) {
                int i69 = charAt3 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i14 = i70 + 1;
                    charAt4 = e10.charAt(i70);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i69 |= (charAt4 & 8191) << i71;
                    i71 += 13;
                    i70 = i14;
                }
                charAt3 = i69 | (charAt4 << i71);
                i68 = i14;
            }
            i11 = (charAt20 * 2) + charAt21;
            i12 = charAt20;
            i44 = i68;
            int i72 = charAt23;
            iArr = new int[charAt3 + charAt23 + charAt24];
            i40 = charAt22;
            i13 = i72;
        }
        Unsafe unsafe = f3988s;
        Object[] d10 = e1Var.d();
        Class<?> cls2 = e1Var.b().getClass();
        int[] iArr3 = new int[charAt2 * 3];
        Object[] objArr = new Object[charAt2 * 2];
        int i73 = charAt3 + i13;
        int i74 = charAt3;
        int i75 = i73;
        int i76 = 0;
        int i77 = 0;
        while (i44 < length) {
            int i78 = i44 + 1;
            int charAt25 = e10.charAt(i44);
            int i79 = length;
            if (charAt25 >= 55296) {
                int i80 = charAt25 & 8191;
                int i81 = i78;
                int i82 = 13;
                while (true) {
                    i38 = i81 + 1;
                    charAt15 = e10.charAt(i81);
                    i22 = charAt3;
                    if (charAt15 < 55296) {
                        break;
                    }
                    i80 |= (charAt15 & 8191) << i82;
                    i82 += 13;
                    i81 = i38;
                    charAt3 = i22;
                }
                charAt25 = i80 | (charAt15 << i82);
                i23 = i38;
            } else {
                i22 = charAt3;
                i23 = i78;
            }
            int i83 = i23 + 1;
            int charAt26 = e10.charAt(i23);
            if (charAt26 >= 55296) {
                int i84 = charAt26 & 8191;
                int i85 = i83;
                int i86 = 13;
                while (true) {
                    i37 = i85 + 1;
                    charAt14 = e10.charAt(i85);
                    z9 = z10;
                    if (charAt14 < 55296) {
                        break;
                    }
                    i84 |= (charAt14 & 8191) << i86;
                    i86 += 13;
                    i85 = i37;
                    z10 = z9;
                }
                charAt26 = i84 | (charAt14 << i86);
                i24 = i37;
            } else {
                z9 = z10;
                i24 = i83;
            }
            int i87 = charAt26 & 255;
            int i88 = charAt;
            if ((charAt26 & RecognitionOptions.UPC_E) != 0) {
                iArr[i76] = i77;
                i76++;
            }
            int i89 = i76;
            if (i87 >= 51) {
                int i90 = i24 + 1;
                int charAt27 = e10.charAt(i24);
                char c10 = 55296;
                if (charAt27 >= 55296) {
                    int i91 = charAt27 & 8191;
                    int i92 = 13;
                    while (true) {
                        i36 = i90 + 1;
                        charAt13 = e10.charAt(i90);
                        if (charAt13 < c10) {
                            break;
                        }
                        i91 |= (charAt13 & 8191) << i92;
                        i92 += 13;
                        i90 = i36;
                        c10 = 55296;
                    }
                    charAt27 = i91 | (charAt13 << i92);
                    i90 = i36;
                }
                int i93 = i87 - 51;
                int i94 = i90;
                if (i93 == 9 || i93 == 17) {
                    i35 = i11 + 1;
                    objArr[((i77 / 3) * 2) + 1] = d10[i11];
                } else {
                    if (i93 == 12 && (charAt18 & 1) == 1) {
                        i35 = i11 + 1;
                        objArr[((i77 / 3) * 2) + 1] = d10[i11];
                    }
                    int i95 = charAt27 * 2;
                    obj = d10[i95];
                    if (obj instanceof Field) {
                        d03 = d0(cls2, (String) obj);
                        d10[i95] = d03;
                    } else {
                        d03 = (Field) obj;
                    }
                    iArr2 = iArr3;
                    i25 = charAt25;
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(d03);
                    int i96 = i95 + 1;
                    obj2 = d10[i96];
                    if (obj2 instanceof Field) {
                        d04 = d0(cls2, (String) obj2);
                        d10[i96] = d04;
                    } else {
                        d04 = (Field) obj2;
                    }
                    str = e10;
                    cls = cls2;
                    i28 = charAt18;
                    i31 = (int) unsafe.objectFieldOffset(d04);
                    objectFieldOffset = objectFieldOffset2;
                    i29 = i87;
                    i26 = i11;
                    i30 = i94;
                    i32 = 0;
                }
                i11 = i35;
                int i952 = charAt27 * 2;
                obj = d10[i952];
                if (obj instanceof Field) {
                }
                iArr2 = iArr3;
                i25 = charAt25;
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(d03);
                int i962 = i952 + 1;
                obj2 = d10[i962];
                if (obj2 instanceof Field) {
                }
                str = e10;
                cls = cls2;
                i28 = charAt18;
                i31 = (int) unsafe.objectFieldOffset(d04);
                objectFieldOffset = objectFieldOffset22;
                i29 = i87;
                i26 = i11;
                i30 = i94;
                i32 = 0;
            } else {
                iArr2 = iArr3;
                i25 = charAt25;
                i26 = i11 + 1;
                Field d05 = d0(cls2, (String) d10[i11]);
                if (i87 == 9 || i87 == 17) {
                    objArr[((i77 / 3) * 2) + 1] = d05.getType();
                } else {
                    if (i87 == 27 || i87 == 49) {
                        i34 = i26 + 1;
                        objArr[((i77 / 3) * 2) + 1] = d10[i26];
                    } else if (i87 == 12 || i87 == 30 || i87 == 44) {
                        if ((charAt18 & 1) == 1) {
                            i34 = i26 + 1;
                            objArr[((i77 / 3) * 2) + 1] = d10[i26];
                        }
                    } else if (i87 == 50) {
                        int i97 = i74 + 1;
                        iArr[i74] = i77;
                        int i98 = (i77 / 3) * 2;
                        int i99 = i26 + 1;
                        objArr[i98] = d10[i26];
                        if ((charAt26 & RecognitionOptions.PDF417) != 0) {
                            i26 = i99 + 1;
                            objArr[i98 + 1] = d10[i99];
                            i74 = i97;
                        } else {
                            i74 = i97;
                            i26 = i99;
                        }
                    }
                    i27 = i87;
                    i26 = i34;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(d05);
                    if ((charAt18 & 1) != 1) {
                        i29 = i27;
                        if (i29 <= 17) {
                            i30 = i24 + 1;
                            int charAt28 = e10.charAt(i24);
                            if (charAt28 >= 55296) {
                                int i100 = charAt28 & 8191;
                                int i101 = 13;
                                while (true) {
                                    i33 = i30 + 1;
                                    charAt12 = e10.charAt(i30);
                                    if (charAt12 < 55296) {
                                        break;
                                    }
                                    i100 |= (charAt12 & 8191) << i101;
                                    i101 += 13;
                                    i30 = i33;
                                }
                                charAt28 = i100 | (charAt12 << i101);
                                i30 = i33;
                            }
                            int i102 = (i12 * 2) + (charAt28 / 32);
                            Object obj3 = d10[i102];
                            str = e10;
                            if (obj3 instanceof Field) {
                                d02 = (Field) obj3;
                            } else {
                                d02 = d0(cls2, (String) obj3);
                                d10[i102] = d02;
                            }
                            cls = cls2;
                            i28 = charAt18;
                            i31 = (int) unsafe.objectFieldOffset(d02);
                            i32 = charAt28 % 32;
                            if (i29 >= 18 && i29 <= 49) {
                                iArr[i75] = objectFieldOffset;
                                i75++;
                            }
                        } else {
                            str = e10;
                            cls = cls2;
                            i28 = charAt18;
                        }
                    } else {
                        str = e10;
                        cls = cls2;
                        i28 = charAt18;
                        i29 = i27;
                    }
                    i30 = i24;
                    i31 = 0;
                    i32 = 0;
                    if (i29 >= 18) {
                        iArr[i75] = objectFieldOffset;
                        i75++;
                    }
                }
                i27 = i87;
                objectFieldOffset = (int) unsafe.objectFieldOffset(d05);
                if ((charAt18 & 1) != 1) {
                }
                i30 = i24;
                i31 = 0;
                i32 = 0;
                if (i29 >= 18) {
                }
            }
            int i103 = i77 + 1;
            iArr2[i77] = i25;
            int i104 = i103 + 1;
            int i105 = i28;
            iArr2[i103] = ((charAt26 & RecognitionOptions.UPC_A) != 0 ? 536870912 : 0) | ((charAt26 & RecognitionOptions.QR_CODE) != 0 ? 268435456 : 0) | (i29 << 20) | objectFieldOffset;
            int i106 = i104 + 1;
            iArr2[i104] = (i32 << 20) | i31;
            i44 = i30;
            cls2 = cls;
            charAt18 = i105;
            length = i79;
            charAt3 = i22;
            z10 = z9;
            i76 = i89;
            i77 = i106;
            i11 = i26;
            iArr3 = iArr2;
            charAt = i88;
            e10 = str;
        }
        return new u0<>(iArr3, objArr, i40, charAt, e1Var.b(), z10, false, iArr, charAt3, i73, w0Var, h0Var, n1Var, qVar, m0Var);
    }

    private int Q(int i10) {
        return this.f3989a[i10];
    }

    private static long R(int i10) {
        return i10 & 1048575;
    }

    private static <T> boolean S(T t9, long j10) {
        return ((Boolean) r1.A(t9, j10)).booleanValue();
    }

    private static <T> double T(T t9, long j10) {
        return ((Double) r1.A(t9, j10)).doubleValue();
    }

    private static <T> float U(T t9, long j10) {
        return ((Float) r1.A(t9, j10)).floatValue();
    }

    private static <T> int V(T t9, long j10) {
        return ((Integer) r1.A(t9, j10)).intValue();
    }

    private static <T> long W(T t9, long j10) {
        return ((Long) r1.A(t9, j10)).longValue();
    }

    private int X(int i10) {
        if (i10 < this.f3991c || i10 > this.f3992d) {
            return -1;
        }
        return g0(i10, 0);
    }

    private int Y(int i10) {
        return this.f3989a[i10 + 2];
    }

    private <E> void Z(Object obj, long j10, f1 f1Var, g1<E> g1Var, p pVar) {
        f1Var.G(this.f4002n.e(obj, j10), g1Var, pVar);
    }

    private <E> void a0(Object obj, int i10, f1 f1Var, g1<E> g1Var, p pVar) {
        f1Var.L(this.f4002n.e(obj, R(i10)), g1Var, pVar);
    }

    private void b0(Object obj, int i10, f1 f1Var) {
        long R;
        Object D;
        if (x(i10)) {
            R = R(i10);
            D = f1Var.N();
        } else if (this.f3995g) {
            R = R(i10);
            D = f1Var.z();
        } else {
            R = R(i10);
            D = f1Var.D();
        }
        r1.O(obj, R, D);
    }

    private void c0(Object obj, int i10, f1 f1Var) {
        if (x(i10)) {
            f1Var.C(this.f4002n.e(obj, R(i10)));
        } else {
            f1Var.B(this.f4002n.e(obj, R(i10)));
        }
    }

    private static Field d0(Class<?> cls, String str) {
        Field[] declaredFields;
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            for (Field field : cls.getDeclaredFields()) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private void e0(T t9, int i10) {
        if (this.f3996h) {
            return;
        }
        int Y = Y(i10);
        long j10 = Y & 1048575;
        r1.M(t9, j10, r1.x(t9, j10) | (1 << (Y >>> 20)));
    }

    private void f0(T t9, int i10, int i11) {
        r1.M(t9, Y(i11) & 1048575, i10);
    }

    private int g0(int i10, int i11) {
        int length = (this.f3989a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int Q = Q(i13);
            if (i10 == Q) {
                return i13;
            }
            if (i10 < Q) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    private static int h0(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    private int i0(int i10) {
        return this.f3989a[i10 + 1];
    }

    private boolean j(T t9, T t10, int i10) {
        return y(t9, i10) == y(t10, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x049e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void j0(T t9, u1 u1Var) {
        Iterator<Map.Entry<?, Object>> it;
        Map.Entry<?, Object> entry;
        int length;
        int i10;
        Map.Entry<?, Object> entry2;
        int i11;
        if (this.f3994f) {
            u<?> c10 = this.f4004p.c(t9);
            if (!c10.n()) {
                it = c10.s();
                entry = it.next();
                int i12 = -1;
                length = this.f3989a.length;
                Unsafe unsafe = f3988s;
                i10 = 0;
                int i13 = 0;
                while (i10 < length) {
                    int i02 = i0(i10);
                    int Q = Q(i10);
                    int h02 = h0(i02);
                    if (this.f3996h || h02 > 17) {
                        entry2 = entry;
                        i11 = 0;
                    } else {
                        int i14 = this.f3989a[i10 + 2];
                        int i15 = i14 & 1048575;
                        Map.Entry<?, ?> entry3 = entry;
                        if (i15 != i12) {
                            i13 = unsafe.getInt(t9, i15);
                            i12 = i15;
                        }
                        i11 = 1 << (i14 >>> 20);
                        entry2 = entry3;
                    }
                    while (entry2 != null && this.f4004p.a(entry2) <= Q) {
                        this.f4004p.j(u1Var, entry2);
                        entry2 = it.hasNext() ? it.next() : null;
                    }
                    Map.Entry<?, ?> entry4 = entry2;
                    int i16 = i12;
                    long R = R(i02);
                    switch (h02) {
                        case 0:
                            if ((i11 & i13) != 0) {
                                u1Var.e(Q, l(t9, R));
                                continue;
                            }
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 1:
                            if ((i11 & i13) != 0) {
                                u1Var.E(Q, p(t9, R));
                            } else {
                                continue;
                            }
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 2:
                            if ((i11 & i13) != 0) {
                                u1Var.p(Q, unsafe.getLong(t9, R));
                            } else {
                                continue;
                            }
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 3:
                            if ((i11 & i13) != 0) {
                                u1Var.n(Q, unsafe.getLong(t9, R));
                            } else {
                                continue;
                            }
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 4:
                            if ((i11 & i13) != 0) {
                                u1Var.t(Q, unsafe.getInt(t9, R));
                            } else {
                                continue;
                            }
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 5:
                            if ((i11 & i13) != 0) {
                                u1Var.h(Q, unsafe.getLong(t9, R));
                            } else {
                                continue;
                            }
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 6:
                            if ((i11 & i13) != 0) {
                                u1Var.d(Q, unsafe.getInt(t9, R));
                            } else {
                                continue;
                            }
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 7:
                            if ((i11 & i13) != 0) {
                                u1Var.q(Q, k(t9, R));
                            } else {
                                continue;
                            }
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 8:
                            if ((i11 & i13) != 0) {
                                n0(Q, unsafe.getObject(t9, R), u1Var);
                            } else {
                                continue;
                            }
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 9:
                            if ((i11 & i13) != 0) {
                                u1Var.z(Q, unsafe.getObject(t9, R), s(i10));
                            } else {
                                continue;
                            }
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 10:
                            if ((i11 & i13) != 0) {
                                u1Var.w(Q, (h) unsafe.getObject(t9, R));
                            } else {
                                continue;
                            }
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 11:
                            if ((i11 & i13) != 0) {
                                u1Var.b(Q, unsafe.getInt(t9, R));
                            } else {
                                continue;
                            }
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 12:
                            if ((i11 & i13) != 0) {
                                u1Var.H(Q, unsafe.getInt(t9, R));
                            } else {
                                continue;
                            }
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 13:
                            if ((i11 & i13) != 0) {
                                u1Var.r(Q, unsafe.getInt(t9, R));
                            } else {
                                continue;
                            }
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 14:
                            if ((i11 & i13) != 0) {
                                u1Var.x(Q, unsafe.getLong(t9, R));
                            } else {
                                continue;
                            }
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 15:
                            if ((i11 & i13) != 0) {
                                u1Var.M(Q, unsafe.getInt(t9, R));
                            } else {
                                continue;
                            }
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 16:
                            if ((i11 & i13) != 0) {
                                u1Var.D(Q, unsafe.getLong(t9, R));
                            } else {
                                continue;
                            }
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 17:
                            if ((i11 & i13) != 0) {
                                u1Var.O(Q, unsafe.getObject(t9, R), s(i10));
                            } else {
                                continue;
                            }
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 18:
                            i1.P(Q(i10), (List) unsafe.getObject(t9, R), u1Var, false);
                            continue;
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 19:
                            i1.T(Q(i10), (List) unsafe.getObject(t9, R), u1Var, false);
                            continue;
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 20:
                            i1.W(Q(i10), (List) unsafe.getObject(t9, R), u1Var, false);
                            continue;
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 21:
                            i1.e0(Q(i10), (List) unsafe.getObject(t9, R), u1Var, false);
                            continue;
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 22:
                            i1.V(Q(i10), (List) unsafe.getObject(t9, R), u1Var, false);
                            continue;
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 23:
                            i1.S(Q(i10), (List) unsafe.getObject(t9, R), u1Var, false);
                            continue;
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 24:
                            i1.R(Q(i10), (List) unsafe.getObject(t9, R), u1Var, false);
                            continue;
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 25:
                            i1.N(Q(i10), (List) unsafe.getObject(t9, R), u1Var, false);
                            continue;
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 26:
                            i1.c0(Q(i10), (List) unsafe.getObject(t9, R), u1Var);
                            break;
                        case 27:
                            i1.X(Q(i10), (List) unsafe.getObject(t9, R), u1Var, s(i10));
                            break;
                        case 28:
                            i1.O(Q(i10), (List) unsafe.getObject(t9, R), u1Var);
                            break;
                        case 29:
                            i1.d0(Q(i10), (List) unsafe.getObject(t9, R), u1Var, false);
                            continue;
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 30:
                            i1.Q(Q(i10), (List) unsafe.getObject(t9, R), u1Var, false);
                            continue;
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 31:
                            i1.Y(Q(i10), (List) unsafe.getObject(t9, R), u1Var, false);
                            continue;
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 32:
                            i1.Z(Q(i10), (List) unsafe.getObject(t9, R), u1Var, false);
                            continue;
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 33:
                            i1.a0(Q(i10), (List) unsafe.getObject(t9, R), u1Var, false);
                            continue;
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 34:
                            i1.b0(Q(i10), (List) unsafe.getObject(t9, R), u1Var, false);
                            continue;
                            i10 += 3;
                            i12 = i16;
                            entry = entry4;
                        case 35:
                            i1.P(Q(i10), (List) unsafe.getObject(t9, R), u1Var, true);
                            break;
                        case 36:
                            i1.T(Q(i10), (List) unsafe.getObject(t9, R), u1Var, true);
                            break;
                        case 37:
                            i1.W(Q(i10), (List) unsafe.getObject(t9, R), u1Var, true);
                            break;
                        case 38:
                            i1.e0(Q(i10), (List) unsafe.getObject(t9, R), u1Var, true);
                            break;
                        case 39:
                            i1.V(Q(i10), (List) unsafe.getObject(t9, R), u1Var, true);
                            break;
                        case 40:
                            i1.S(Q(i10), (List) unsafe.getObject(t9, R), u1Var, true);
                            break;
                        case 41:
                            i1.R(Q(i10), (List) unsafe.getObject(t9, R), u1Var, true);
                            break;
                        case 42:
                            i1.N(Q(i10), (List) unsafe.getObject(t9, R), u1Var, true);
                            break;
                        case 43:
                            i1.d0(Q(i10), (List) unsafe.getObject(t9, R), u1Var, true);
                            break;
                        case 44:
                            i1.Q(Q(i10), (List) unsafe.getObject(t9, R), u1Var, true);
                            break;
                        case 45:
                            i1.Y(Q(i10), (List) unsafe.getObject(t9, R), u1Var, true);
                            break;
                        case 46:
                            i1.Z(Q(i10), (List) unsafe.getObject(t9, R), u1Var, true);
                            break;
                        case 47:
                            i1.a0(Q(i10), (List) unsafe.getObject(t9, R), u1Var, true);
                            break;
                        case 48:
                            i1.b0(Q(i10), (List) unsafe.getObject(t9, R), u1Var, true);
                            break;
                        case 49:
                            i1.U(Q(i10), (List) unsafe.getObject(t9, R), u1Var, s(i10));
                            break;
                        case 50:
                            m0(u1Var, Q, unsafe.getObject(t9, R), i10);
                            break;
                        case 51:
                            if (E(t9, Q, i10)) {
                                u1Var.e(Q, T(t9, R));
                                break;
                            }
                            break;
                        case 52:
                            if (E(t9, Q, i10)) {
                                u1Var.E(Q, U(t9, R));
                                break;
                            }
                            break;
                        case 53:
                            if (E(t9, Q, i10)) {
                                u1Var.p(Q, W(t9, R));
                                break;
                            }
                            break;
                        case 54:
                            if (E(t9, Q, i10)) {
                                u1Var.n(Q, W(t9, R));
                                break;
                            }
                            break;
                        case 55:
                            if (E(t9, Q, i10)) {
                                u1Var.t(Q, V(t9, R));
                                break;
                            }
                            break;
                        case 56:
                            if (E(t9, Q, i10)) {
                                u1Var.h(Q, W(t9, R));
                                break;
                            }
                            break;
                        case 57:
                            if (E(t9, Q, i10)) {
                                u1Var.d(Q, V(t9, R));
                                break;
                            }
                            break;
                        case 58:
                            if (E(t9, Q, i10)) {
                                u1Var.q(Q, S(t9, R));
                                break;
                            }
                            break;
                        case 59:
                            if (E(t9, Q, i10)) {
                                n0(Q, unsafe.getObject(t9, R), u1Var);
                                break;
                            }
                            break;
                        case 60:
                            if (E(t9, Q, i10)) {
                                u1Var.z(Q, unsafe.getObject(t9, R), s(i10));
                                break;
                            }
                            break;
                        case 61:
                            if (E(t9, Q, i10)) {
                                u1Var.w(Q, (h) unsafe.getObject(t9, R));
                                break;
                            }
                            break;
                        case 62:
                            if (E(t9, Q, i10)) {
                                u1Var.b(Q, V(t9, R));
                                break;
                            }
                            break;
                        case 63:
                            if (E(t9, Q, i10)) {
                                u1Var.H(Q, V(t9, R));
                                break;
                            }
                            break;
                        case 64:
                            if (E(t9, Q, i10)) {
                                u1Var.r(Q, V(t9, R));
                                break;
                            }
                            break;
                        case 65:
                            if (E(t9, Q, i10)) {
                                u1Var.x(Q, W(t9, R));
                                break;
                            }
                            break;
                        case 66:
                            if (E(t9, Q, i10)) {
                                u1Var.M(Q, V(t9, R));
                                break;
                            }
                            break;
                        case 67:
                            if (E(t9, Q, i10)) {
                                u1Var.D(Q, W(t9, R));
                                break;
                            }
                            break;
                        case 68:
                            if (E(t9, Q, i10)) {
                                u1Var.O(Q, unsafe.getObject(t9, R), s(i10));
                                break;
                            }
                            break;
                    }
                    i10 += 3;
                    i12 = i16;
                    entry = entry4;
                }
                while (entry != null) {
                    this.f4004p.j(u1Var, entry);
                    entry = it.hasNext() ? it.next() : null;
                }
                o0(this.f4003o, t9, u1Var);
            }
        }
        it = null;
        entry = null;
        int i122 = -1;
        length = this.f3989a.length;
        Unsafe unsafe2 = f3988s;
        i10 = 0;
        int i132 = 0;
        while (i10 < length) {
        }
        while (entry != null) {
        }
        o0(this.f4003o, t9, u1Var);
    }

    private static <T> boolean k(T t9, long j10) {
        return r1.p(t9, j10);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0528  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void k0(T t9, u1 u1Var) {
        Iterator<Map.Entry<?, Object>> it;
        Map.Entry<?, Object> entry;
        int length;
        int i10;
        double l10;
        float p10;
        long H;
        long H2;
        int w9;
        long H3;
        int w10;
        boolean k10;
        int w11;
        int w12;
        int w13;
        long H4;
        int w14;
        long H5;
        if (this.f3994f) {
            u<?> c10 = this.f4004p.c(t9);
            if (!c10.n()) {
                it = c10.s();
                entry = it.next();
                length = this.f3989a.length;
                for (i10 = 0; i10 < length; i10 += 3) {
                    int i02 = i0(i10);
                    int Q = Q(i10);
                    while (entry != null && this.f4004p.a(entry) <= Q) {
                        this.f4004p.j(u1Var, entry);
                        entry = it.hasNext() ? it.next() : null;
                    }
                    switch (h0(i02)) {
                        case 0:
                            if (y(t9, i10)) {
                                l10 = l(t9, R(i02));
                                u1Var.e(Q, l10);
                                break;
                            } else {
                                break;
                            }
                        case 1:
                            if (y(t9, i10)) {
                                p10 = p(t9, R(i02));
                                u1Var.E(Q, p10);
                                break;
                            } else {
                                break;
                            }
                        case 2:
                            if (y(t9, i10)) {
                                H = H(t9, R(i02));
                                u1Var.p(Q, H);
                                break;
                            } else {
                                break;
                            }
                        case 3:
                            if (y(t9, i10)) {
                                H2 = H(t9, R(i02));
                                u1Var.n(Q, H2);
                                break;
                            } else {
                                break;
                            }
                        case 4:
                            if (y(t9, i10)) {
                                w9 = w(t9, R(i02));
                                u1Var.t(Q, w9);
                                break;
                            } else {
                                break;
                            }
                        case 5:
                            if (y(t9, i10)) {
                                H3 = H(t9, R(i02));
                                u1Var.h(Q, H3);
                                break;
                            } else {
                                break;
                            }
                        case 6:
                            if (y(t9, i10)) {
                                w10 = w(t9, R(i02));
                                u1Var.d(Q, w10);
                                break;
                            } else {
                                break;
                            }
                        case 7:
                            if (y(t9, i10)) {
                                k10 = k(t9, R(i02));
                                u1Var.q(Q, k10);
                                break;
                            } else {
                                break;
                            }
                        case 8:
                            if (!y(t9, i10)) {
                                break;
                            }
                            n0(Q, r1.A(t9, R(i02)), u1Var);
                            break;
                        case 9:
                            if (!y(t9, i10)) {
                                break;
                            }
                            u1Var.z(Q, r1.A(t9, R(i02)), s(i10));
                            break;
                        case 10:
                            if (!y(t9, i10)) {
                                break;
                            }
                            u1Var.w(Q, (h) r1.A(t9, R(i02)));
                            break;
                        case 11:
                            if (y(t9, i10)) {
                                w11 = w(t9, R(i02));
                                u1Var.b(Q, w11);
                                break;
                            } else {
                                break;
                            }
                        case 12:
                            if (y(t9, i10)) {
                                w12 = w(t9, R(i02));
                                u1Var.H(Q, w12);
                                break;
                            } else {
                                break;
                            }
                        case 13:
                            if (y(t9, i10)) {
                                w13 = w(t9, R(i02));
                                u1Var.r(Q, w13);
                                break;
                            } else {
                                break;
                            }
                        case 14:
                            if (y(t9, i10)) {
                                H4 = H(t9, R(i02));
                                u1Var.x(Q, H4);
                                break;
                            } else {
                                break;
                            }
                        case 15:
                            if (y(t9, i10)) {
                                w14 = w(t9, R(i02));
                                u1Var.M(Q, w14);
                                break;
                            } else {
                                break;
                            }
                        case 16:
                            if (y(t9, i10)) {
                                H5 = H(t9, R(i02));
                                u1Var.D(Q, H5);
                                break;
                            } else {
                                break;
                            }
                        case 17:
                            if (!y(t9, i10)) {
                                break;
                            }
                            u1Var.O(Q, r1.A(t9, R(i02)), s(i10));
                            break;
                        case 18:
                            i1.P(Q(i10), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 19:
                            i1.T(Q(i10), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 20:
                            i1.W(Q(i10), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 21:
                            i1.e0(Q(i10), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 22:
                            i1.V(Q(i10), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 23:
                            i1.S(Q(i10), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 24:
                            i1.R(Q(i10), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 25:
                            i1.N(Q(i10), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 26:
                            i1.c0(Q(i10), (List) r1.A(t9, R(i02)), u1Var);
                            break;
                        case 27:
                            i1.X(Q(i10), (List) r1.A(t9, R(i02)), u1Var, s(i10));
                            break;
                        case 28:
                            i1.O(Q(i10), (List) r1.A(t9, R(i02)), u1Var);
                            break;
                        case 29:
                            i1.d0(Q(i10), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 30:
                            i1.Q(Q(i10), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 31:
                            i1.Y(Q(i10), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 32:
                            i1.Z(Q(i10), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 33:
                            i1.a0(Q(i10), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 34:
                            i1.b0(Q(i10), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 35:
                            i1.P(Q(i10), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 36:
                            i1.T(Q(i10), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 37:
                            i1.W(Q(i10), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 38:
                            i1.e0(Q(i10), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 39:
                            i1.V(Q(i10), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 40:
                            i1.S(Q(i10), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 41:
                            i1.R(Q(i10), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 42:
                            i1.N(Q(i10), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 43:
                            i1.d0(Q(i10), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 44:
                            i1.Q(Q(i10), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 45:
                            i1.Y(Q(i10), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 46:
                            i1.Z(Q(i10), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 47:
                            i1.a0(Q(i10), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 48:
                            i1.b0(Q(i10), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 49:
                            i1.U(Q(i10), (List) r1.A(t9, R(i02)), u1Var, s(i10));
                            break;
                        case 50:
                            m0(u1Var, Q, r1.A(t9, R(i02)), i10);
                            break;
                        case 51:
                            if (E(t9, Q, i10)) {
                                l10 = T(t9, R(i02));
                                u1Var.e(Q, l10);
                                break;
                            } else {
                                break;
                            }
                        case 52:
                            if (E(t9, Q, i10)) {
                                p10 = U(t9, R(i02));
                                u1Var.E(Q, p10);
                                break;
                            } else {
                                break;
                            }
                        case 53:
                            if (E(t9, Q, i10)) {
                                H = W(t9, R(i02));
                                u1Var.p(Q, H);
                                break;
                            } else {
                                break;
                            }
                        case 54:
                            if (E(t9, Q, i10)) {
                                H2 = W(t9, R(i02));
                                u1Var.n(Q, H2);
                                break;
                            } else {
                                break;
                            }
                        case 55:
                            if (E(t9, Q, i10)) {
                                w9 = V(t9, R(i02));
                                u1Var.t(Q, w9);
                                break;
                            } else {
                                break;
                            }
                        case 56:
                            if (E(t9, Q, i10)) {
                                H3 = W(t9, R(i02));
                                u1Var.h(Q, H3);
                                break;
                            } else {
                                break;
                            }
                        case 57:
                            if (E(t9, Q, i10)) {
                                w10 = V(t9, R(i02));
                                u1Var.d(Q, w10);
                                break;
                            } else {
                                break;
                            }
                        case 58:
                            if (E(t9, Q, i10)) {
                                k10 = S(t9, R(i02));
                                u1Var.q(Q, k10);
                                break;
                            } else {
                                break;
                            }
                        case 59:
                            if (!E(t9, Q, i10)) {
                                break;
                            }
                            n0(Q, r1.A(t9, R(i02)), u1Var);
                            break;
                        case 60:
                            if (!E(t9, Q, i10)) {
                                break;
                            }
                            u1Var.z(Q, r1.A(t9, R(i02)), s(i10));
                            break;
                        case 61:
                            if (!E(t9, Q, i10)) {
                                break;
                            }
                            u1Var.w(Q, (h) r1.A(t9, R(i02)));
                            break;
                        case 62:
                            if (E(t9, Q, i10)) {
                                w11 = V(t9, R(i02));
                                u1Var.b(Q, w11);
                                break;
                            } else {
                                break;
                            }
                        case 63:
                            if (E(t9, Q, i10)) {
                                w12 = V(t9, R(i02));
                                u1Var.H(Q, w12);
                                break;
                            } else {
                                break;
                            }
                        case 64:
                            if (E(t9, Q, i10)) {
                                w13 = V(t9, R(i02));
                                u1Var.r(Q, w13);
                                break;
                            } else {
                                break;
                            }
                        case 65:
                            if (E(t9, Q, i10)) {
                                H4 = W(t9, R(i02));
                                u1Var.x(Q, H4);
                                break;
                            } else {
                                break;
                            }
                        case 66:
                            if (E(t9, Q, i10)) {
                                w14 = V(t9, R(i02));
                                u1Var.M(Q, w14);
                                break;
                            } else {
                                break;
                            }
                        case 67:
                            if (E(t9, Q, i10)) {
                                H5 = W(t9, R(i02));
                                u1Var.D(Q, H5);
                                break;
                            } else {
                                break;
                            }
                        case 68:
                            if (!E(t9, Q, i10)) {
                                break;
                            }
                            u1Var.O(Q, r1.A(t9, R(i02)), s(i10));
                            break;
                    }
                }
                while (entry != null) {
                    this.f4004p.j(u1Var, entry);
                    entry = it.hasNext() ? it.next() : null;
                }
                o0(this.f4003o, t9, u1Var);
            }
        }
        it = null;
        entry = null;
        length = this.f3989a.length;
        while (i10 < length) {
        }
        while (entry != null) {
        }
        o0(this.f4003o, t9, u1Var);
    }

    private static <T> double l(T t9, long j10) {
        return r1.v(t9, j10);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x052e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void l0(T t9, u1 u1Var) {
        Iterator<Map.Entry<?, Object>> it;
        Map.Entry<?, Object> entry;
        int length;
        double l10;
        float p10;
        long H;
        long H2;
        int w9;
        long H3;
        int w10;
        boolean k10;
        int w11;
        int w12;
        int w13;
        long H4;
        int w14;
        long H5;
        o0(this.f4003o, t9, u1Var);
        if (this.f3994f) {
            u<?> c10 = this.f4004p.c(t9);
            if (!c10.n()) {
                it = c10.g();
                entry = it.next();
                for (length = this.f3989a.length - 3; length >= 0; length -= 3) {
                    int i02 = i0(length);
                    int Q = Q(length);
                    while (entry != null && this.f4004p.a(entry) > Q) {
                        this.f4004p.j(u1Var, entry);
                        entry = it.hasNext() ? it.next() : null;
                    }
                    switch (h0(i02)) {
                        case 0:
                            if (y(t9, length)) {
                                l10 = l(t9, R(i02));
                                u1Var.e(Q, l10);
                                break;
                            } else {
                                break;
                            }
                        case 1:
                            if (y(t9, length)) {
                                p10 = p(t9, R(i02));
                                u1Var.E(Q, p10);
                                break;
                            } else {
                                break;
                            }
                        case 2:
                            if (y(t9, length)) {
                                H = H(t9, R(i02));
                                u1Var.p(Q, H);
                                break;
                            } else {
                                break;
                            }
                        case 3:
                            if (y(t9, length)) {
                                H2 = H(t9, R(i02));
                                u1Var.n(Q, H2);
                                break;
                            } else {
                                break;
                            }
                        case 4:
                            if (y(t9, length)) {
                                w9 = w(t9, R(i02));
                                u1Var.t(Q, w9);
                                break;
                            } else {
                                break;
                            }
                        case 5:
                            if (y(t9, length)) {
                                H3 = H(t9, R(i02));
                                u1Var.h(Q, H3);
                                break;
                            } else {
                                break;
                            }
                        case 6:
                            if (y(t9, length)) {
                                w10 = w(t9, R(i02));
                                u1Var.d(Q, w10);
                                break;
                            } else {
                                break;
                            }
                        case 7:
                            if (y(t9, length)) {
                                k10 = k(t9, R(i02));
                                u1Var.q(Q, k10);
                                break;
                            } else {
                                break;
                            }
                        case 8:
                            if (!y(t9, length)) {
                                break;
                            }
                            n0(Q, r1.A(t9, R(i02)), u1Var);
                            break;
                        case 9:
                            if (!y(t9, length)) {
                                break;
                            }
                            u1Var.z(Q, r1.A(t9, R(i02)), s(length));
                            break;
                        case 10:
                            if (!y(t9, length)) {
                                break;
                            }
                            u1Var.w(Q, (h) r1.A(t9, R(i02)));
                            break;
                        case 11:
                            if (y(t9, length)) {
                                w11 = w(t9, R(i02));
                                u1Var.b(Q, w11);
                                break;
                            } else {
                                break;
                            }
                        case 12:
                            if (y(t9, length)) {
                                w12 = w(t9, R(i02));
                                u1Var.H(Q, w12);
                                break;
                            } else {
                                break;
                            }
                        case 13:
                            if (y(t9, length)) {
                                w13 = w(t9, R(i02));
                                u1Var.r(Q, w13);
                                break;
                            } else {
                                break;
                            }
                        case 14:
                            if (y(t9, length)) {
                                H4 = H(t9, R(i02));
                                u1Var.x(Q, H4);
                                break;
                            } else {
                                break;
                            }
                        case 15:
                            if (y(t9, length)) {
                                w14 = w(t9, R(i02));
                                u1Var.M(Q, w14);
                                break;
                            } else {
                                break;
                            }
                        case 16:
                            if (y(t9, length)) {
                                H5 = H(t9, R(i02));
                                u1Var.D(Q, H5);
                                break;
                            } else {
                                break;
                            }
                        case 17:
                            if (!y(t9, length)) {
                                break;
                            }
                            u1Var.O(Q, r1.A(t9, R(i02)), s(length));
                            break;
                        case 18:
                            i1.P(Q(length), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 19:
                            i1.T(Q(length), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 20:
                            i1.W(Q(length), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 21:
                            i1.e0(Q(length), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 22:
                            i1.V(Q(length), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 23:
                            i1.S(Q(length), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 24:
                            i1.R(Q(length), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 25:
                            i1.N(Q(length), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 26:
                            i1.c0(Q(length), (List) r1.A(t9, R(i02)), u1Var);
                            break;
                        case 27:
                            i1.X(Q(length), (List) r1.A(t9, R(i02)), u1Var, s(length));
                            break;
                        case 28:
                            i1.O(Q(length), (List) r1.A(t9, R(i02)), u1Var);
                            break;
                        case 29:
                            i1.d0(Q(length), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 30:
                            i1.Q(Q(length), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 31:
                            i1.Y(Q(length), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 32:
                            i1.Z(Q(length), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 33:
                            i1.a0(Q(length), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 34:
                            i1.b0(Q(length), (List) r1.A(t9, R(i02)), u1Var, false);
                            break;
                        case 35:
                            i1.P(Q(length), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 36:
                            i1.T(Q(length), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 37:
                            i1.W(Q(length), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 38:
                            i1.e0(Q(length), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 39:
                            i1.V(Q(length), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 40:
                            i1.S(Q(length), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 41:
                            i1.R(Q(length), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 42:
                            i1.N(Q(length), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 43:
                            i1.d0(Q(length), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 44:
                            i1.Q(Q(length), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 45:
                            i1.Y(Q(length), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 46:
                            i1.Z(Q(length), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 47:
                            i1.a0(Q(length), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 48:
                            i1.b0(Q(length), (List) r1.A(t9, R(i02)), u1Var, true);
                            break;
                        case 49:
                            i1.U(Q(length), (List) r1.A(t9, R(i02)), u1Var, s(length));
                            break;
                        case 50:
                            m0(u1Var, Q, r1.A(t9, R(i02)), length);
                            break;
                        case 51:
                            if (E(t9, Q, length)) {
                                l10 = T(t9, R(i02));
                                u1Var.e(Q, l10);
                                break;
                            } else {
                                break;
                            }
                        case 52:
                            if (E(t9, Q, length)) {
                                p10 = U(t9, R(i02));
                                u1Var.E(Q, p10);
                                break;
                            } else {
                                break;
                            }
                        case 53:
                            if (E(t9, Q, length)) {
                                H = W(t9, R(i02));
                                u1Var.p(Q, H);
                                break;
                            } else {
                                break;
                            }
                        case 54:
                            if (E(t9, Q, length)) {
                                H2 = W(t9, R(i02));
                                u1Var.n(Q, H2);
                                break;
                            } else {
                                break;
                            }
                        case 55:
                            if (E(t9, Q, length)) {
                                w9 = V(t9, R(i02));
                                u1Var.t(Q, w9);
                                break;
                            } else {
                                break;
                            }
                        case 56:
                            if (E(t9, Q, length)) {
                                H3 = W(t9, R(i02));
                                u1Var.h(Q, H3);
                                break;
                            } else {
                                break;
                            }
                        case 57:
                            if (E(t9, Q, length)) {
                                w10 = V(t9, R(i02));
                                u1Var.d(Q, w10);
                                break;
                            } else {
                                break;
                            }
                        case 58:
                            if (E(t9, Q, length)) {
                                k10 = S(t9, R(i02));
                                u1Var.q(Q, k10);
                                break;
                            } else {
                                break;
                            }
                        case 59:
                            if (!E(t9, Q, length)) {
                                break;
                            }
                            n0(Q, r1.A(t9, R(i02)), u1Var);
                            break;
                        case 60:
                            if (!E(t9, Q, length)) {
                                break;
                            }
                            u1Var.z(Q, r1.A(t9, R(i02)), s(length));
                            break;
                        case 61:
                            if (!E(t9, Q, length)) {
                                break;
                            }
                            u1Var.w(Q, (h) r1.A(t9, R(i02)));
                            break;
                        case 62:
                            if (E(t9, Q, length)) {
                                w11 = V(t9, R(i02));
                                u1Var.b(Q, w11);
                                break;
                            } else {
                                break;
                            }
                        case 63:
                            if (E(t9, Q, length)) {
                                w12 = V(t9, R(i02));
                                u1Var.H(Q, w12);
                                break;
                            } else {
                                break;
                            }
                        case 64:
                            if (E(t9, Q, length)) {
                                w13 = V(t9, R(i02));
                                u1Var.r(Q, w13);
                                break;
                            } else {
                                break;
                            }
                        case 65:
                            if (E(t9, Q, length)) {
                                H4 = W(t9, R(i02));
                                u1Var.x(Q, H4);
                                break;
                            } else {
                                break;
                            }
                        case 66:
                            if (E(t9, Q, length)) {
                                w14 = V(t9, R(i02));
                                u1Var.M(Q, w14);
                                break;
                            } else {
                                break;
                            }
                        case 67:
                            if (E(t9, Q, length)) {
                                H5 = W(t9, R(i02));
                                u1Var.D(Q, H5);
                                break;
                            } else {
                                break;
                            }
                        case 68:
                            if (!E(t9, Q, length)) {
                                break;
                            }
                            u1Var.O(Q, r1.A(t9, R(i02)), s(length));
                            break;
                    }
                }
                while (entry != null) {
                    this.f4004p.j(u1Var, entry);
                    entry = it.hasNext() ? it.next() : null;
                }
            }
        }
        it = null;
        entry = null;
        while (length >= 0) {
        }
        while (entry != null) {
        }
    }

    private boolean m(T t9, T t10, int i10) {
        int i02 = i0(i10);
        long R = R(i02);
        switch (h0(i02)) {
            case 0:
                return j(t9, t10, i10) && Double.doubleToLongBits(r1.v(t9, R)) == Double.doubleToLongBits(r1.v(t10, R));
            case 1:
                return j(t9, t10, i10) && Float.floatToIntBits(r1.w(t9, R)) == Float.floatToIntBits(r1.w(t10, R));
            case 2:
                return j(t9, t10, i10) && r1.y(t9, R) == r1.y(t10, R);
            case 3:
                return j(t9, t10, i10) && r1.y(t9, R) == r1.y(t10, R);
            case 4:
                return j(t9, t10, i10) && r1.x(t9, R) == r1.x(t10, R);
            case 5:
                return j(t9, t10, i10) && r1.y(t9, R) == r1.y(t10, R);
            case 6:
                return j(t9, t10, i10) && r1.x(t9, R) == r1.x(t10, R);
            case 7:
                return j(t9, t10, i10) && r1.p(t9, R) == r1.p(t10, R);
            case 8:
                return j(t9, t10, i10) && i1.K(r1.A(t9, R), r1.A(t10, R));
            case 9:
                return j(t9, t10, i10) && i1.K(r1.A(t9, R), r1.A(t10, R));
            case 10:
                return j(t9, t10, i10) && i1.K(r1.A(t9, R), r1.A(t10, R));
            case 11:
                return j(t9, t10, i10) && r1.x(t9, R) == r1.x(t10, R);
            case 12:
                return j(t9, t10, i10) && r1.x(t9, R) == r1.x(t10, R);
            case 13:
                return j(t9, t10, i10) && r1.x(t9, R) == r1.x(t10, R);
            case 14:
                return j(t9, t10, i10) && r1.y(t9, R) == r1.y(t10, R);
            case 15:
                return j(t9, t10, i10) && r1.x(t9, R) == r1.x(t10, R);
            case 16:
                return j(t9, t10, i10) && r1.y(t9, R) == r1.y(t10, R);
            case 17:
                return j(t9, t10, i10) && i1.K(r1.A(t9, R), r1.A(t10, R));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
                return i1.K(r1.A(t9, R), r1.A(t10, R));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                return D(t9, t10, i10) && i1.K(r1.A(t9, R), r1.A(t10, R));
            default:
                return true;
        }
    }

    private <K, V> void m0(u1 u1Var, int i10, Object obj, int i11) {
        if (obj != null) {
            u1Var.L(i10, this.f4005q.c(r(i11)), this.f4005q.h(obj));
        }
    }

    private final <UT, UB> UB n(Object obj, int i10, UB ub, n1<UT, UB> n1Var) {
        a0.e q10;
        int Q = Q(i10);
        Object A = r1.A(obj, R(i0(i10)));
        return (A == null || (q10 = q(i10)) == null) ? ub : (UB) o(i10, Q, this.f4005q.d(A), q10, ub, n1Var);
    }

    private void n0(int i10, Object obj, u1 u1Var) {
        if (obj instanceof String) {
            u1Var.m(i10, (String) obj);
        } else {
            u1Var.w(i10, (h) obj);
        }
    }

    private final <K, V, UT, UB> UB o(int i10, int i11, Map<K, V> map, a0.e eVar, UB ub, n1<UT, UB> n1Var) {
        k0.a<?, ?> c10 = this.f4005q.c(r(i10));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!eVar.a(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = n1Var.n();
                }
                h.C0045h B = h.B(k0.b(c10, next.getKey(), next.getValue()));
                try {
                    k0.e(B.b(), c10, next.getKey(), next.getValue());
                    n1Var.d(ub, i11, B.a());
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return ub;
    }

    private <UT, UB> void o0(n1<UT, UB> n1Var, T t9, u1 u1Var) {
        n1Var.t(n1Var.g(t9), u1Var);
    }

    private static <T> float p(T t9, long j10) {
        return r1.w(t9, j10);
    }

    private a0.e q(int i10) {
        return (a0.e) this.f3990b[((i10 / 3) * 2) + 1];
    }

    private Object r(int i10) {
        return this.f3990b[(i10 / 3) * 2];
    }

    private g1 s(int i10) {
        int i11 = (i10 / 3) * 2;
        g1 g1Var = (g1) this.f3990b[i11];
        if (g1Var != null) {
            return g1Var;
        }
        g1<T> d10 = c1.a().d((Class) this.f3990b[i11 + 1]);
        this.f3990b[i11] = d10;
        return d10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01aa, code lost:
        if (r17.f3997i != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01bc, code lost:
        if (r17.f3997i != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01ce, code lost:
        if (r17.f3997i != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01e0, code lost:
        if (r17.f3997i != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01f2, code lost:
        if (r17.f3997i != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0203, code lost:
        if (r17.f3997i != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0214, code lost:
        if (r17.f3997i != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0225, code lost:
        if (r17.f3997i != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0236, code lost:
        if (r17.f3997i != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0247, code lost:
        if (r17.f3997i != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0258, code lost:
        if (r17.f3997i != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x025a, code lost:
        r2.putInt(r18, r11, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x025e, code lost:
        r4 = (androidx.datastore.preferences.protobuf.k.V(r9) + androidx.datastore.preferences.protobuf.k.X(r3)) + r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x030f, code lost:
        if ((r7 & r14) != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0311, code lost:
        r3 = androidx.datastore.preferences.protobuf.k.s(r9, (androidx.datastore.preferences.protobuf.r0) r2.getObject(r18, r12), s(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x033c, code lost:
        if ((r7 & r14) != 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x033e, code lost:
        r3 = androidx.datastore.preferences.protobuf.k.N(r9, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0345, code lost:
        if ((r7 & r14) != 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0347, code lost:
        r4 = androidx.datastore.preferences.protobuf.k.L(r9, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x036a, code lost:
        if ((r7 & r14) != 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x036c, code lost:
        r3 = androidx.datastore.preferences.protobuf.k.g(r9, (androidx.datastore.preferences.protobuf.h) r2.getObject(r18, r12));
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0379, code lost:
        if ((r7 & r14) != 0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x037b, code lost:
        r3 = androidx.datastore.preferences.protobuf.i1.o(r9, r2.getObject(r18, r12), s(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x03a6, code lost:
        if ((r7 & r14) != 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x03a8, code lost:
        r3 = androidx.datastore.preferences.protobuf.k.d(r9, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
        if (E(r18, r9, r5) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0089, code lost:
        if (E(r18, r9, r5) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0091, code lost:
        if (E(r18, r9, r5) != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b1, code lost:
        if (E(r18, r9, r5) != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b9, code lost:
        if (E(r18, r9, r5) != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00df, code lost:
        if (E(r18, r9, r5) != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0174, code lost:
        if (r17.f3997i != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0186, code lost:
        if (r17.f3997i != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0198, code lost:
        if (r17.f3997i != false) goto L82;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int t(T t9) {
        int i10;
        int i11;
        int i12;
        int g10;
        int i13;
        int i14;
        int i15;
        long j10;
        int i16;
        Unsafe unsafe = f3988s;
        int i17 = -1;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        while (i18 < this.f3989a.length) {
            int i02 = i0(i18);
            int Q = Q(i18);
            int h02 = h0(i02);
            if (h02 <= 17) {
                i10 = this.f3989a[i18 + 2];
                int i21 = 1048575 & i10;
                int i22 = 1 << (i10 >>> 20);
                if (i21 != i17) {
                    i20 = unsafe.getInt(t9, i21);
                    i17 = i21;
                }
                i11 = i22;
            } else {
                i10 = (!this.f3997i || h02 < v.DOUBLE_LIST_PACKED.g() || h02 > v.SINT64_LIST_PACKED.g()) ? 0 : this.f3989a[i18 + 2] & 1048575;
                i11 = 0;
            }
            long R = R(i02);
            int i23 = i17;
            switch (h02) {
                case 0:
                    if ((i20 & i11) == 0) {
                        break;
                    } else {
                        i12 = k.i(Q, 0.0d);
                        i19 += i12;
                        break;
                    }
                case 1:
                    if ((i20 & i11) == 0) {
                        break;
                    } else {
                        i12 = k.q(Q, 0.0f);
                        i19 += i12;
                        break;
                    }
                case 2:
                    if ((i20 & i11) == 0) {
                        break;
                    } else {
                        i12 = k.x(Q, unsafe.getLong(t9, R));
                        i19 += i12;
                        break;
                    }
                case 3:
                    if ((i20 & i11) == 0) {
                        break;
                    } else {
                        i12 = k.Y(Q, unsafe.getLong(t9, R));
                        i19 += i12;
                        break;
                    }
                case 4:
                    if ((i20 & i11) == 0) {
                        break;
                    } else {
                        i12 = k.v(Q, unsafe.getInt(t9, R));
                        i19 += i12;
                        break;
                    }
                case 5:
                    if ((i20 & i11) == 0) {
                        break;
                    } else {
                        i12 = k.o(Q, 0L);
                        i19 += i12;
                        break;
                    }
                case 6:
                    if ((i20 & i11) != 0) {
                        i12 = k.m(Q, 0);
                        i19 += i12;
                        break;
                    }
                    break;
                case 8:
                    if ((i20 & i11) != 0) {
                        Object object = unsafe.getObject(t9, R);
                        g10 = object instanceof h ? k.g(Q, (h) object) : k.T(Q, (String) object);
                        i19 += g10;
                    }
                    break;
                case 11:
                    if ((i20 & i11) != 0) {
                        i13 = unsafe.getInt(t9, R);
                        g10 = k.W(Q, i13);
                        i19 += g10;
                    }
                    break;
                case 12:
                    if ((i20 & i11) != 0) {
                        i14 = unsafe.getInt(t9, R);
                        g10 = k.k(Q, i14);
                        i19 += g10;
                    }
                    break;
                case 15:
                    if ((i20 & i11) != 0) {
                        i15 = unsafe.getInt(t9, R);
                        g10 = k.P(Q, i15);
                        i19 += g10;
                    }
                    break;
                case 16:
                    if ((i20 & i11) != 0) {
                        j10 = unsafe.getLong(t9, R);
                        g10 = k.R(Q, j10);
                        i19 += g10;
                    }
                    break;
                case 18:
                case 23:
                case 32:
                    g10 = i1.h(Q, (List) unsafe.getObject(t9, R), false);
                    i19 += g10;
                    break;
                case 19:
                case 24:
                case 31:
                    g10 = i1.f(Q, (List) unsafe.getObject(t9, R), false);
                    i19 += g10;
                    break;
                case 20:
                    g10 = i1.m(Q, (List) unsafe.getObject(t9, R), false);
                    i19 += g10;
                    break;
                case 21:
                    g10 = i1.x(Q, (List) unsafe.getObject(t9, R), false);
                    i19 += g10;
                    break;
                case 22:
                    g10 = i1.k(Q, (List) unsafe.getObject(t9, R), false);
                    i19 += g10;
                    break;
                case 25:
                    g10 = i1.a(Q, (List) unsafe.getObject(t9, R), false);
                    i19 += g10;
                    break;
                case 26:
                    g10 = i1.u(Q, (List) unsafe.getObject(t9, R));
                    i19 += g10;
                    break;
                case 27:
                    g10 = i1.p(Q, (List) unsafe.getObject(t9, R), s(i18));
                    i19 += g10;
                    break;
                case 28:
                    g10 = i1.c(Q, (List) unsafe.getObject(t9, R));
                    i19 += g10;
                    break;
                case 29:
                    g10 = i1.v(Q, (List) unsafe.getObject(t9, R), false);
                    i19 += g10;
                    break;
                case 30:
                    g10 = i1.d(Q, (List) unsafe.getObject(t9, R), false);
                    i19 += g10;
                    break;
                case 33:
                    g10 = i1.q(Q, (List) unsafe.getObject(t9, R), false);
                    i19 += g10;
                    break;
                case 34:
                    g10 = i1.s(Q, (List) unsafe.getObject(t9, R), false);
                    i19 += g10;
                    break;
                case 35:
                    i16 = i1.i((List) unsafe.getObject(t9, R));
                    if (i16 > 0) {
                        break;
                    }
                    break;
                case 36:
                    i16 = i1.g((List) unsafe.getObject(t9, R));
                    if (i16 > 0) {
                        break;
                    }
                    break;
                case 37:
                    i16 = i1.n((List) unsafe.getObject(t9, R));
                    if (i16 > 0) {
                        break;
                    }
                    break;
                case 38:
                    i16 = i1.y((List) unsafe.getObject(t9, R));
                    if (i16 > 0) {
                        break;
                    }
                    break;
                case 39:
                    i16 = i1.l((List) unsafe.getObject(t9, R));
                    if (i16 > 0) {
                        break;
                    }
                    break;
                case 40:
                    i16 = i1.i((List) unsafe.getObject(t9, R));
                    if (i16 > 0) {
                        break;
                    }
                    break;
                case 41:
                    i16 = i1.g((List) unsafe.getObject(t9, R));
                    if (i16 > 0) {
                        break;
                    }
                    break;
                case 42:
                    i16 = i1.b((List) unsafe.getObject(t9, R));
                    if (i16 > 0) {
                        break;
                    }
                    break;
                case 43:
                    i16 = i1.w((List) unsafe.getObject(t9, R));
                    if (i16 > 0) {
                        break;
                    }
                    break;
                case 44:
                    i16 = i1.e((List) unsafe.getObject(t9, R));
                    if (i16 > 0) {
                        break;
                    }
                    break;
                case 45:
                    i16 = i1.g((List) unsafe.getObject(t9, R));
                    if (i16 > 0) {
                        break;
                    }
                    break;
                case 46:
                    i16 = i1.i((List) unsafe.getObject(t9, R));
                    if (i16 > 0) {
                        break;
                    }
                    break;
                case 47:
                    i16 = i1.r((List) unsafe.getObject(t9, R));
                    if (i16 > 0) {
                        break;
                    }
                    break;
                case 48:
                    i16 = i1.t((List) unsafe.getObject(t9, R));
                    if (i16 > 0) {
                        break;
                    }
                    break;
                case 49:
                    g10 = i1.j(Q, (List) unsafe.getObject(t9, R), s(i18));
                    i19 += g10;
                    break;
                case 50:
                    g10 = this.f4005q.f(Q, unsafe.getObject(t9, R), r(i18));
                    i19 += g10;
                    break;
                case 51:
                    if (E(t9, Q, i18)) {
                        g10 = k.i(Q, 0.0d);
                        i19 += g10;
                    }
                    break;
                case 52:
                    if (E(t9, Q, i18)) {
                        g10 = k.q(Q, 0.0f);
                        i19 += g10;
                    }
                    break;
                case 53:
                    if (E(t9, Q, i18)) {
                        g10 = k.x(Q, W(t9, R));
                        i19 += g10;
                    }
                    break;
                case 54:
                    if (E(t9, Q, i18)) {
                        g10 = k.Y(Q, W(t9, R));
                        i19 += g10;
                    }
                    break;
                case 55:
                    if (E(t9, Q, i18)) {
                        g10 = k.v(Q, V(t9, R));
                        i19 += g10;
                    }
                    break;
                case 56:
                    if (E(t9, Q, i18)) {
                        g10 = k.o(Q, 0L);
                        i19 += g10;
                    }
                    break;
                case 57:
                    if (E(t9, Q, i18)) {
                        int V = k.m(Q, 0);
                        i19 += V;
                    }
                    break;
                case 59:
                    if (E(t9, Q, i18)) {
                        Object object2 = unsafe.getObject(t9, R);
                        g10 = object2 instanceof h ? k.g(Q, (h) object2) : k.T(Q, (String) object2);
                        i19 += g10;
                    }
                    break;
                case 62:
                    if (E(t9, Q, i18)) {
                        i13 = V(t9, R);
                        g10 = k.W(Q, i13);
                        i19 += g10;
                    }
                    break;
                case 63:
                    if (E(t9, Q, i18)) {
                        i14 = V(t9, R);
                        g10 = k.k(Q, i14);
                        i19 += g10;
                    }
                    break;
                case 66:
                    if (E(t9, Q, i18)) {
                        i15 = V(t9, R);
                        g10 = k.P(Q, i15);
                        i19 += g10;
                    }
                    break;
                case 67:
                    if (E(t9, Q, i18)) {
                        j10 = W(t9, R);
                        g10 = k.R(Q, j10);
                        i19 += g10;
                    }
                    break;
            }
            i18 += 3;
            i17 = i23;
        }
        int v9 = i19 + v(this.f4003o, t9);
        return this.f3994f ? v9 + this.f4004p.c(t9).l() : v9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0184, code lost:
        if (r15.f3997i != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0196, code lost:
        if (r15.f3997i != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01a8, code lost:
        if (r15.f3997i != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01b9, code lost:
        if (r15.f3997i != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01ca, code lost:
        if (r15.f3997i != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x01db, code lost:
        if (r15.f3997i != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x01ec, code lost:
        if (r15.f3997i != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x01fd, code lost:
        if (r15.f3997i != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x020e, code lost:
        if (r15.f3997i != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0210, code lost:
        r2.putInt(r16, r6, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0214, code lost:
        r6 = (androidx.datastore.preferences.protobuf.k.V(r8) + androidx.datastore.preferences.protobuf.k.X(r7)) + r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0334, code lost:
        if ((r6 instanceof androidx.datastore.preferences.protobuf.h) != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a6, code lost:
        if ((r6 instanceof androidx.datastore.preferences.protobuf.h) != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00aa, code lost:
        r6 = androidx.datastore.preferences.protobuf.k.T(r8, (java.lang.String) r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x012a, code lost:
        if (r15.f3997i != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x013c, code lost:
        if (r15.f3997i != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x014e, code lost:
        if (r15.f3997i != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0160, code lost:
        if (r15.f3997i != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0172, code lost:
        if (r15.f3997i != false) goto L103;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int u(T t9) {
        long y9;
        long y10;
        int x9;
        Object A;
        int x10;
        int x11;
        int x12;
        long y11;
        int h10;
        int i10;
        Unsafe unsafe = f3988s;
        int i11 = 0;
        for (int i12 = 0; i12 < this.f3989a.length; i12 += 3) {
            int i02 = i0(i12);
            int h02 = h0(i02);
            int Q = Q(i12);
            long R = R(i02);
            int i13 = (h02 < v.DOUBLE_LIST_PACKED.g() || h02 > v.SINT64_LIST_PACKED.g()) ? 0 : this.f3989a[i12 + 2] & 1048575;
            switch (h02) {
                case 0:
                    if (!y(t9, i12)) {
                        continue;
                    }
                    h10 = k.i(Q, 0.0d);
                    break;
                case 1:
                    if (!y(t9, i12)) {
                        continue;
                    }
                    h10 = k.q(Q, 0.0f);
                    break;
                case 2:
                    if (y(t9, i12)) {
                        y9 = r1.y(t9, R);
                        h10 = k.x(Q, y9);
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    if (y(t9, i12)) {
                        y10 = r1.y(t9, R);
                        h10 = k.Y(Q, y10);
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    if (y(t9, i12)) {
                        x9 = r1.x(t9, R);
                        h10 = k.v(Q, x9);
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    if (!y(t9, i12)) {
                        continue;
                    }
                    h10 = k.o(Q, 0L);
                    break;
                case 6:
                    if (!y(t9, i12)) {
                        continue;
                    }
                    h10 = k.m(Q, 0);
                    break;
                case 7:
                    if (!y(t9, i12)) {
                        continue;
                    }
                    h10 = k.d(Q, true);
                    break;
                case 8:
                    if (y(t9, i12)) {
                        A = r1.A(t9, R);
                        break;
                    } else {
                        continue;
                    }
                case 9:
                    if (!y(t9, i12)) {
                        continue;
                    }
                    h10 = i1.o(Q, r1.A(t9, R), s(i12));
                    break;
                case 10:
                    if (!y(t9, i12)) {
                        continue;
                    }
                    A = r1.A(t9, R);
                    h10 = k.g(Q, (h) A);
                    break;
                case 11:
                    if (y(t9, i12)) {
                        x10 = r1.x(t9, R);
                        h10 = k.W(Q, x10);
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    if (y(t9, i12)) {
                        x11 = r1.x(t9, R);
                        h10 = k.k(Q, x11);
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    if (!y(t9, i12)) {
                        continue;
                    }
                    h10 = k.L(Q, 0);
                    break;
                case 14:
                    if (!y(t9, i12)) {
                        continue;
                    }
                    h10 = k.N(Q, 0L);
                    break;
                case 15:
                    if (y(t9, i12)) {
                        x12 = r1.x(t9, R);
                        h10 = k.P(Q, x12);
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if (y(t9, i12)) {
                        y11 = r1.y(t9, R);
                        h10 = k.R(Q, y11);
                        break;
                    } else {
                        continue;
                    }
                case 17:
                    if (!y(t9, i12)) {
                        continue;
                    }
                    h10 = k.s(Q, (r0) r1.A(t9, R), s(i12));
                    break;
                case 18:
                case 23:
                case 32:
                    h10 = i1.h(Q, G(t9, R), false);
                    break;
                case 19:
                case 24:
                case 31:
                    h10 = i1.f(Q, G(t9, R), false);
                    break;
                case 20:
                    h10 = i1.m(Q, G(t9, R), false);
                    break;
                case 21:
                    h10 = i1.x(Q, G(t9, R), false);
                    break;
                case 22:
                    h10 = i1.k(Q, G(t9, R), false);
                    break;
                case 25:
                    h10 = i1.a(Q, G(t9, R), false);
                    break;
                case 26:
                    h10 = i1.u(Q, G(t9, R));
                    break;
                case 27:
                    h10 = i1.p(Q, G(t9, R), s(i12));
                    break;
                case 28:
                    h10 = i1.c(Q, G(t9, R));
                    break;
                case 29:
                    h10 = i1.v(Q, G(t9, R), false);
                    break;
                case 30:
                    h10 = i1.d(Q, G(t9, R), false);
                    break;
                case 33:
                    h10 = i1.q(Q, G(t9, R), false);
                    break;
                case 34:
                    h10 = i1.s(Q, G(t9, R), false);
                    break;
                case 35:
                    i10 = i1.i((List) unsafe.getObject(t9, R));
                    if (i10 > 0) {
                        break;
                    } else {
                        continue;
                    }
                case 36:
                    i10 = i1.g((List) unsafe.getObject(t9, R));
                    if (i10 > 0) {
                        break;
                    } else {
                        continue;
                    }
                case 37:
                    i10 = i1.n((List) unsafe.getObject(t9, R));
                    if (i10 > 0) {
                        break;
                    } else {
                        continue;
                    }
                case 38:
                    i10 = i1.y((List) unsafe.getObject(t9, R));
                    if (i10 > 0) {
                        break;
                    } else {
                        continue;
                    }
                case 39:
                    i10 = i1.l((List) unsafe.getObject(t9, R));
                    if (i10 > 0) {
                        break;
                    } else {
                        continue;
                    }
                case 40:
                    i10 = i1.i((List) unsafe.getObject(t9, R));
                    if (i10 > 0) {
                        break;
                    } else {
                        continue;
                    }
                case 41:
                    i10 = i1.g((List) unsafe.getObject(t9, R));
                    if (i10 > 0) {
                        break;
                    } else {
                        continue;
                    }
                case 42:
                    i10 = i1.b((List) unsafe.getObject(t9, R));
                    if (i10 > 0) {
                        break;
                    } else {
                        continue;
                    }
                case 43:
                    i10 = i1.w((List) unsafe.getObject(t9, R));
                    if (i10 > 0) {
                        break;
                    } else {
                        continue;
                    }
                case 44:
                    i10 = i1.e((List) unsafe.getObject(t9, R));
                    if (i10 > 0) {
                        break;
                    } else {
                        continue;
                    }
                case 45:
                    i10 = i1.g((List) unsafe.getObject(t9, R));
                    if (i10 > 0) {
                        break;
                    } else {
                        continue;
                    }
                case 46:
                    i10 = i1.i((List) unsafe.getObject(t9, R));
                    if (i10 > 0) {
                        break;
                    } else {
                        continue;
                    }
                case 47:
                    i10 = i1.r((List) unsafe.getObject(t9, R));
                    if (i10 > 0) {
                        break;
                    } else {
                        continue;
                    }
                case 48:
                    i10 = i1.t((List) unsafe.getObject(t9, R));
                    if (i10 > 0) {
                        break;
                    } else {
                        continue;
                    }
                case 49:
                    h10 = i1.j(Q, G(t9, R), s(i12));
                    break;
                case 50:
                    h10 = this.f4005q.f(Q, r1.A(t9, R), r(i12));
                    break;
                case 51:
                    if (!E(t9, Q, i12)) {
                        continue;
                    }
                    h10 = k.i(Q, 0.0d);
                    break;
                case 52:
                    if (!E(t9, Q, i12)) {
                        continue;
                    }
                    h10 = k.q(Q, 0.0f);
                    break;
                case 53:
                    if (E(t9, Q, i12)) {
                        y9 = W(t9, R);
                        h10 = k.x(Q, y9);
                        break;
                    } else {
                        continue;
                    }
                case 54:
                    if (E(t9, Q, i12)) {
                        y10 = W(t9, R);
                        h10 = k.Y(Q, y10);
                        break;
                    } else {
                        continue;
                    }
                case 55:
                    if (E(t9, Q, i12)) {
                        x9 = V(t9, R);
                        h10 = k.v(Q, x9);
                        break;
                    } else {
                        continue;
                    }
                case 56:
                    if (!E(t9, Q, i12)) {
                        continue;
                    }
                    h10 = k.o(Q, 0L);
                    break;
                case 57:
                    if (!E(t9, Q, i12)) {
                        continue;
                    }
                    h10 = k.m(Q, 0);
                    break;
                case 58:
                    if (!E(t9, Q, i12)) {
                        continue;
                    }
                    h10 = k.d(Q, true);
                    break;
                case 59:
                    if (E(t9, Q, i12)) {
                        A = r1.A(t9, R);
                        break;
                    } else {
                        continue;
                    }
                case 60:
                    if (!E(t9, Q, i12)) {
                        continue;
                    }
                    h10 = i1.o(Q, r1.A(t9, R), s(i12));
                    break;
                case 61:
                    if (!E(t9, Q, i12)) {
                        continue;
                    }
                    A = r1.A(t9, R);
                    h10 = k.g(Q, (h) A);
                    break;
                case 62:
                    if (E(t9, Q, i12)) {
                        x10 = V(t9, R);
                        h10 = k.W(Q, x10);
                        break;
                    } else {
                        continue;
                    }
                case 63:
                    if (E(t9, Q, i12)) {
                        x11 = V(t9, R);
                        h10 = k.k(Q, x11);
                        break;
                    } else {
                        continue;
                    }
                case 64:
                    if (!E(t9, Q, i12)) {
                        continue;
                    }
                    h10 = k.L(Q, 0);
                    break;
                case 65:
                    if (!E(t9, Q, i12)) {
                        continue;
                    }
                    h10 = k.N(Q, 0L);
                    break;
                case 66:
                    if (E(t9, Q, i12)) {
                        x12 = V(t9, R);
                        h10 = k.P(Q, x12);
                        break;
                    } else {
                        continue;
                    }
                case 67:
                    if (E(t9, Q, i12)) {
                        y11 = W(t9, R);
                        h10 = k.R(Q, y11);
                        break;
                    } else {
                        continue;
                    }
                case 68:
                    if (!E(t9, Q, i12)) {
                        continue;
                    }
                    h10 = k.s(Q, (r0) r1.A(t9, R), s(i12));
                    break;
                default:
            }
            i11 += h10;
        }
        return i11 + v(this.f4003o, t9);
    }

    private <UT, UB> int v(n1<UT, UB> n1Var, T t9) {
        return n1Var.h(n1Var.g(t9));
    }

    private static <T> int w(T t9, long j10) {
        return r1.x(t9, j10);
    }

    private static boolean x(int i10) {
        return (i10 & 536870912) != 0;
    }

    private boolean y(T t9, int i10) {
        if (!this.f3996h) {
            int Y = Y(i10);
            return (r1.x(t9, (long) (Y & 1048575)) & (1 << (Y >>> 20))) != 0;
        }
        int i02 = i0(i10);
        long R = R(i02);
        switch (h0(i02)) {
            case 0:
                return r1.v(t9, R) != 0.0d;
            case 1:
                return r1.w(t9, R) != 0.0f;
            case 2:
                return r1.y(t9, R) != 0;
            case 3:
                return r1.y(t9, R) != 0;
            case 4:
                return r1.x(t9, R) != 0;
            case 5:
                return r1.y(t9, R) != 0;
            case 6:
                return r1.x(t9, R) != 0;
            case 7:
                return r1.p(t9, R);
            case 8:
                Object A = r1.A(t9, R);
                if (A instanceof String) {
                    return !((String) A).isEmpty();
                }
                if (A instanceof h) {
                    return !h.f3818f.equals(A);
                }
                throw new IllegalArgumentException();
            case 9:
                return r1.A(t9, R) != null;
            case 10:
                return !h.f3818f.equals(r1.A(t9, R));
            case 11:
                return r1.x(t9, R) != 0;
            case 12:
                return r1.x(t9, R) != 0;
            case 13:
                return r1.x(t9, R) != 0;
            case 14:
                return r1.y(t9, R) != 0;
            case 15:
                return r1.x(t9, R) != 0;
            case 16:
                return r1.y(t9, R) != 0;
            case 17:
                return r1.A(t9, R) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private boolean z(T t9, int i10, int i11, int i12) {
        return this.f3996h ? y(t9, i10) : (i11 & i12) != 0;
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public void a(T t9, T t10) {
        t10.getClass();
        for (int i10 = 0; i10 < this.f3989a.length; i10 += 3) {
            M(t9, t10, i10);
        }
        if (this.f3996h) {
            return;
        }
        i1.G(this.f4003o, t9, t10);
        if (this.f3994f) {
            i1.E(this.f4004p, t9, t10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public void b(T t9, f1 f1Var, p pVar) {
        pVar.getClass();
        I(this.f4003o, this.f4004p, t9, f1Var, pVar);
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public void c(T t9) {
        int i10;
        int i11 = this.f3999k;
        while (true) {
            i10 = this.f4000l;
            if (i11 >= i10) {
                break;
            }
            long R = R(i0(this.f3998j[i11]));
            Object A = r1.A(t9, R);
            if (A != null) {
                r1.O(t9, R, this.f4005q.b(A));
            }
            i11++;
        }
        int length = this.f3998j.length;
        while (i10 < length) {
            this.f4002n.c(t9, this.f3998j[i10]);
            i10++;
        }
        this.f4003o.j(t9);
        if (this.f3994f) {
            this.f4004p.f(t9);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public final boolean d(T t9) {
        int i10;
        int i11 = -1;
        int i12 = 0;
        for (int i13 = 0; i13 < this.f3999k; i13++) {
            int i14 = this.f3998j[i13];
            int Q = Q(i14);
            int i02 = i0(i14);
            if (this.f3996h) {
                i10 = 0;
            } else {
                int i15 = this.f3989a[i14 + 2];
                int i16 = 1048575 & i15;
                i10 = 1 << (i15 >>> 20);
                if (i16 != i11) {
                    i12 = f3988s.getInt(t9, i16);
                    i11 = i16;
                }
            }
            if (F(i02) && !z(t9, i14, i12, i10)) {
                return false;
            }
            int h02 = h0(i02);
            if (h02 != 9 && h02 != 17) {
                if (h02 != 27) {
                    if (h02 == 60 || h02 == 68) {
                        if (E(t9, Q, i14) && !A(t9, i02, s(i14))) {
                            return false;
                        }
                    } else if (h02 != 49) {
                        if (h02 == 50 && !C(t9, i02, i14)) {
                            return false;
                        }
                    }
                }
                if (!B(t9, i02, i14)) {
                    return false;
                }
            } else if (z(t9, i14, i12, i10) && !A(t9, i02, s(i14))) {
                return false;
            }
        }
        return !this.f3994f || this.f4004p.c(t9).p();
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public void e(T t9, u1 u1Var) {
        if (u1Var.i() == u1.a.DESCENDING) {
            l0(t9, u1Var);
        } else if (this.f3996h) {
            k0(t9, u1Var);
        } else {
            j0(t9, u1Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public boolean f(T t9, T t10) {
        int length = this.f3989a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            if (!m(t9, t10, i10)) {
                return false;
            }
        }
        if (this.f4003o.g(t9).equals(this.f4003o.g(t10))) {
            if (this.f3994f) {
                return this.f4004p.c(t9).equals(this.f4004p.c(t10));
            }
            return true;
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public int g(T t9) {
        return this.f3996h ? u(t9) : t(t9);
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public T h() {
        return (T) this.f4001m.a(this.f3993e);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00cc, code lost:
        if (r3 != null) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00de, code lost:
        if (r3 != null) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00e0, code lost:
        r7 = r3.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00e4, code lost:
        r2 = (r2 * 53) + r7;
     */
    @Override // androidx.datastore.preferences.protobuf.g1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int i(T t9) {
        int i10;
        double v9;
        float w9;
        long y9;
        int x9;
        boolean p10;
        Object A;
        Object A2;
        int length = this.f3989a.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int i02 = i0(i12);
            int Q = Q(i12);
            long R = R(i02);
            int i13 = 37;
            switch (h0(i02)) {
                case 0:
                    i10 = i11 * 53;
                    v9 = r1.v(t9, R);
                    y9 = Double.doubleToLongBits(v9);
                    x9 = a0.f(y9);
                    i11 = i10 + x9;
                    break;
                case 1:
                    i10 = i11 * 53;
                    w9 = r1.w(t9, R);
                    x9 = Float.floatToIntBits(w9);
                    i11 = i10 + x9;
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    i10 = i11 * 53;
                    y9 = r1.y(t9, R);
                    x9 = a0.f(y9);
                    i11 = i10 + x9;
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    i10 = i11 * 53;
                    x9 = r1.x(t9, R);
                    i11 = i10 + x9;
                    break;
                case 7:
                    i10 = i11 * 53;
                    p10 = r1.p(t9, R);
                    x9 = a0.c(p10);
                    i11 = i10 + x9;
                    break;
                case 8:
                    i10 = i11 * 53;
                    x9 = ((String) r1.A(t9, R)).hashCode();
                    i11 = i10 + x9;
                    break;
                case 9:
                    A = r1.A(t9, R);
                    break;
                case 10:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                case 50:
                    i10 = i11 * 53;
                    A2 = r1.A(t9, R);
                    x9 = A2.hashCode();
                    i11 = i10 + x9;
                    break;
                case 17:
                    A = r1.A(t9, R);
                    break;
                case 51:
                    if (E(t9, Q, i12)) {
                        i10 = i11 * 53;
                        v9 = T(t9, R);
                        y9 = Double.doubleToLongBits(v9);
                        x9 = a0.f(y9);
                        i11 = i10 + x9;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (E(t9, Q, i12)) {
                        i10 = i11 * 53;
                        w9 = U(t9, R);
                        x9 = Float.floatToIntBits(w9);
                        i11 = i10 + x9;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (!E(t9, Q, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    y9 = W(t9, R);
                    x9 = a0.f(y9);
                    i11 = i10 + x9;
                    break;
                case 54:
                    if (!E(t9, Q, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    y9 = W(t9, R);
                    x9 = a0.f(y9);
                    i11 = i10 + x9;
                    break;
                case 55:
                    if (!E(t9, Q, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    x9 = V(t9, R);
                    i11 = i10 + x9;
                    break;
                case 56:
                    if (!E(t9, Q, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    y9 = W(t9, R);
                    x9 = a0.f(y9);
                    i11 = i10 + x9;
                    break;
                case 57:
                    if (!E(t9, Q, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    x9 = V(t9, R);
                    i11 = i10 + x9;
                    break;
                case 58:
                    if (E(t9, Q, i12)) {
                        i10 = i11 * 53;
                        p10 = S(t9, R);
                        x9 = a0.c(p10);
                        i11 = i10 + x9;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!E(t9, Q, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    x9 = ((String) r1.A(t9, R)).hashCode();
                    i11 = i10 + x9;
                    break;
                case 60:
                    if (!E(t9, Q, i12)) {
                        break;
                    }
                    A2 = r1.A(t9, R);
                    i10 = i11 * 53;
                    x9 = A2.hashCode();
                    i11 = i10 + x9;
                    break;
                case 61:
                    if (!E(t9, Q, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    A2 = r1.A(t9, R);
                    x9 = A2.hashCode();
                    i11 = i10 + x9;
                    break;
                case 62:
                    if (!E(t9, Q, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    x9 = V(t9, R);
                    i11 = i10 + x9;
                    break;
                case 63:
                    if (!E(t9, Q, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    x9 = V(t9, R);
                    i11 = i10 + x9;
                    break;
                case 64:
                    if (!E(t9, Q, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    x9 = V(t9, R);
                    i11 = i10 + x9;
                    break;
                case 65:
                    if (!E(t9, Q, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    y9 = W(t9, R);
                    x9 = a0.f(y9);
                    i11 = i10 + x9;
                    break;
                case 66:
                    if (!E(t9, Q, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    x9 = V(t9, R);
                    i11 = i10 + x9;
                    break;
                case 67:
                    if (!E(t9, Q, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    y9 = W(t9, R);
                    x9 = a0.f(y9);
                    i11 = i10 + x9;
                    break;
                case 68:
                    if (!E(t9, Q, i12)) {
                        break;
                    }
                    A2 = r1.A(t9, R);
                    i10 = i11 * 53;
                    x9 = A2.hashCode();
                    i11 = i10 + x9;
                    break;
            }
        }
        int hashCode = (i11 * 53) + this.f4003o.g(t9).hashCode();
        return this.f3994f ? (hashCode * 53) + this.f4004p.c(t9).hashCode() : hashCode;
    }
}
