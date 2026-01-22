package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.t1;
import androidx.datastore.preferences.protobuf.y;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
final class r extends q<y.d> {

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3948a;

        static {
            int[] iArr = new int[t1.b.values().length];
            f3948a = iArr;
            try {
                iArr[t1.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3948a[t1.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3948a[t1.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3948a[t1.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3948a[t1.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3948a[t1.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3948a[t1.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3948a[t1.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3948a[t1.b.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3948a[t1.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3948a[t1.b.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3948a[t1.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f3948a[t1.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f3948a[t1.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f3948a[t1.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f3948a[t1.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f3948a[t1.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f3948a[t1.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.q
    public int a(Map.Entry<?, ?> entry) {
        return ((y.d) entry.getKey()).d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.q
    public Object b(p pVar, r0 r0Var, int i10) {
        return pVar.a(r0Var, i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.q
    public u<y.d> c(Object obj) {
        return ((y.c) obj).extensions;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.q
    public u<y.d> d(Object obj) {
        return ((y.c) obj).K();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.q
    public boolean e(r0 r0Var) {
        return r0Var instanceof y.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.q
    public void f(Object obj) {
        c(obj).t();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x018f  */
    @Override // androidx.datastore.preferences.protobuf.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <UT, UB> UB g(f1 f1Var, Object obj, p pVar, u<y.d> uVar, UB ub, n1<UT, UB> n1Var) {
        long M;
        int F;
        Object i10;
        ArrayList arrayList;
        y.e eVar = (y.e) obj;
        int c10 = eVar.c();
        if (eVar.f4026b.h() && eVar.f4026b.t()) {
            switch (a.f3948a[eVar.a().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    f1Var.K(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    f1Var.E(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    f1Var.p(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    f1Var.m(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    f1Var.r(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    f1Var.O(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    f1Var.v(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    f1Var.y(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    f1Var.i(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    f1Var.f(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    f1Var.q(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    f1Var.b(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    f1Var.g(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    f1Var.s(arrayList);
                    ub = (UB) i1.z(c10, arrayList, eVar.f4026b.i(), ub, n1Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f4026b.j());
            }
            uVar.x(eVar.f4026b, arrayList);
        } else {
            Object obj2 = null;
            if (eVar.a() == t1.b.ENUM) {
                F = f1Var.F();
                if (eVar.f4026b.i().a(F) == null) {
                    return (UB) i1.L(c10, F, ub, n1Var);
                }
            } else {
                switch (a.f3948a[eVar.a().ordinal()]) {
                    case 1:
                        obj2 = Double.valueOf(f1Var.readDouble());
                        break;
                    case 2:
                        obj2 = Float.valueOf(f1Var.readFloat());
                        break;
                    case 3:
                        M = f1Var.M();
                        obj2 = Long.valueOf(M);
                        break;
                    case 4:
                        M = f1Var.c();
                        obj2 = Long.valueOf(M);
                        break;
                    case 5:
                        F = f1Var.F();
                        break;
                    case 6:
                        M = f1Var.d();
                        obj2 = Long.valueOf(M);
                        break;
                    case 7:
                        F = f1Var.j();
                        break;
                    case 8:
                        obj2 = Boolean.valueOf(f1Var.k());
                        break;
                    case 9:
                        F = f1Var.o();
                        break;
                    case 10:
                        F = f1Var.I();
                        break;
                    case 11:
                        M = f1Var.l();
                        obj2 = Long.valueOf(M);
                        break;
                    case 12:
                        F = f1Var.w();
                        break;
                    case 13:
                        M = f1Var.x();
                        obj2 = Long.valueOf(M);
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        obj2 = f1Var.D();
                        break;
                    case 16:
                        obj2 = f1Var.z();
                        break;
                    case 17:
                        obj2 = f1Var.n(eVar.b().getClass(), pVar);
                        break;
                    case 18:
                        obj2 = f1Var.e(eVar.b().getClass(), pVar);
                        break;
                }
                if (eVar.d()) {
                    int i11 = a.f3948a[eVar.a().ordinal()];
                    if ((i11 == 17 || i11 == 18) && (i10 = uVar.i(eVar.f4026b)) != null) {
                        obj2 = a0.h(i10, obj2);
                    }
                    uVar.x(eVar.f4026b, obj2);
                } else {
                    uVar.a(eVar.f4026b, obj2);
                }
            }
            obj2 = Integer.valueOf(F);
            if (eVar.d()) {
            }
        }
        return ub;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.q
    public void h(f1 f1Var, Object obj, p pVar, u<y.d> uVar) {
        y.e eVar = (y.e) obj;
        uVar.x(eVar.f4026b, f1Var.e(eVar.b().getClass(), pVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.q
    public void i(h hVar, Object obj, p pVar, u<y.d> uVar) {
        y.e eVar = (y.e) obj;
        r0 m10 = eVar.b().i().m();
        e Q = e.Q(ByteBuffer.wrap(hVar.G()), true);
        c1.a().b(m10, Q, pVar);
        uVar.x(eVar.f4026b, m10);
        if (Q.A() != Integer.MAX_VALUE) {
            throw b0.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.q
    public void j(u1 u1Var, Map.Entry<?, ?> entry) {
        y.d dVar = (y.d) entry.getKey();
        if (!dVar.h()) {
            switch (a.f3948a[dVar.j().ordinal()]) {
                case 1:
                    u1Var.e(dVar.d(), ((Double) entry.getValue()).doubleValue());
                    return;
                case 2:
                    u1Var.E(dVar.d(), ((Float) entry.getValue()).floatValue());
                    return;
                case 3:
                    u1Var.p(dVar.d(), ((Long) entry.getValue()).longValue());
                    return;
                case 4:
                    u1Var.n(dVar.d(), ((Long) entry.getValue()).longValue());
                    return;
                case 5:
                case 14:
                    u1Var.t(dVar.d(), ((Integer) entry.getValue()).intValue());
                    return;
                case 6:
                    u1Var.h(dVar.d(), ((Long) entry.getValue()).longValue());
                    return;
                case 7:
                    u1Var.d(dVar.d(), ((Integer) entry.getValue()).intValue());
                    return;
                case 8:
                    u1Var.q(dVar.d(), ((Boolean) entry.getValue()).booleanValue());
                    return;
                case 9:
                    u1Var.b(dVar.d(), ((Integer) entry.getValue()).intValue());
                    return;
                case 10:
                    u1Var.r(dVar.d(), ((Integer) entry.getValue()).intValue());
                    return;
                case 11:
                    u1Var.x(dVar.d(), ((Long) entry.getValue()).longValue());
                    return;
                case 12:
                    u1Var.M(dVar.d(), ((Integer) entry.getValue()).intValue());
                    return;
                case 13:
                    u1Var.D(dVar.d(), ((Long) entry.getValue()).longValue());
                    return;
                case 15:
                    u1Var.w(dVar.d(), (h) entry.getValue());
                    return;
                case 16:
                    u1Var.m(dVar.d(), (String) entry.getValue());
                    return;
                case 17:
                    u1Var.O(dVar.d(), entry.getValue(), c1.a().d(entry.getValue().getClass()));
                    return;
                case 18:
                    u1Var.z(dVar.d(), entry.getValue(), c1.a().d(entry.getValue().getClass()));
                    return;
                default:
                    return;
            }
        }
        switch (a.f3948a[dVar.j().ordinal()]) {
            case 1:
                i1.P(dVar.d(), (List) entry.getValue(), u1Var, dVar.t());
                return;
            case 2:
                i1.T(dVar.d(), (List) entry.getValue(), u1Var, dVar.t());
                return;
            case 3:
                i1.W(dVar.d(), (List) entry.getValue(), u1Var, dVar.t());
                return;
            case 4:
                i1.e0(dVar.d(), (List) entry.getValue(), u1Var, dVar.t());
                return;
            case 5:
            case 14:
                i1.V(dVar.d(), (List) entry.getValue(), u1Var, dVar.t());
                return;
            case 6:
                i1.S(dVar.d(), (List) entry.getValue(), u1Var, dVar.t());
                return;
            case 7:
                i1.R(dVar.d(), (List) entry.getValue(), u1Var, dVar.t());
                return;
            case 8:
                i1.N(dVar.d(), (List) entry.getValue(), u1Var, dVar.t());
                return;
            case 9:
                i1.d0(dVar.d(), (List) entry.getValue(), u1Var, dVar.t());
                return;
            case 10:
                i1.Y(dVar.d(), (List) entry.getValue(), u1Var, dVar.t());
                return;
            case 11:
                i1.Z(dVar.d(), (List) entry.getValue(), u1Var, dVar.t());
                return;
            case 12:
                i1.a0(dVar.d(), (List) entry.getValue(), u1Var, dVar.t());
                return;
            case 13:
                i1.b0(dVar.d(), (List) entry.getValue(), u1Var, dVar.t());
                return;
            case 15:
                i1.O(dVar.d(), (List) entry.getValue(), u1Var);
                return;
            case 16:
                i1.c0(dVar.d(), (List) entry.getValue(), u1Var);
                return;
            case 17:
                List list = (List) entry.getValue();
                if (list == null || list.isEmpty()) {
                    return;
                }
                i1.U(dVar.d(), (List) entry.getValue(), u1Var, c1.a().d(list.get(0).getClass()));
                return;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 == null || list2.isEmpty()) {
                    return;
                }
                i1.X(dVar.d(), (List) entry.getValue(), u1Var, c1.a().d(list2.get(0).getClass()));
                return;
            default:
                return;
        }
    }
}
