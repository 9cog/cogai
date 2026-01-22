package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.k0;
import androidx.datastore.preferences.protobuf.t1;
import androidx.datastore.preferences.protobuf.u1;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class l implements u1 {

    /* renamed from: a  reason: collision with root package name */
    private final k f3917a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3918a;

        static {
            int[] iArr = new int[t1.b.values().length];
            f3918a = iArr;
            try {
                iArr[t1.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3918a[t1.b.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3918a[t1.b.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3918a[t1.b.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3918a[t1.b.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3918a[t1.b.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3918a[t1.b.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3918a[t1.b.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3918a[t1.b.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3918a[t1.b.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3918a[t1.b.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3918a[t1.b.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private l(k kVar) {
        k kVar2 = (k) a0.b(kVar, "output");
        this.f3917a = kVar2;
        kVar2.f3894a = this;
    }

    public static l P(k kVar) {
        l lVar = kVar.f3894a;
        return lVar != null ? lVar : new l(kVar);
    }

    private <V> void Q(int i10, boolean z9, V v9, k0.a<Boolean, V> aVar) {
        this.f3917a.W0(i10, 2);
        this.f3917a.Y0(k0.b(aVar, Boolean.valueOf(z9), v9));
        k0.e(this.f3917a, aVar, Boolean.valueOf(z9), v9);
    }

    private <V> void R(int i10, k0.a<Integer, V> aVar, Map<Integer, V> map) {
        int size = map.size();
        int[] iArr = new int[size];
        int i11 = 0;
        for (Integer num : map.keySet()) {
            iArr[i11] = num.intValue();
            i11++;
        }
        Arrays.sort(iArr);
        for (int i12 = 0; i12 < size; i12++) {
            int i13 = iArr[i12];
            V v9 = map.get(Integer.valueOf(i13));
            this.f3917a.W0(i10, 2);
            this.f3917a.Y0(k0.b(aVar, Integer.valueOf(i13), v9));
            k0.e(this.f3917a, aVar, Integer.valueOf(i13), v9);
        }
    }

    private <V> void S(int i10, k0.a<Long, V> aVar, Map<Long, V> map) {
        int size = map.size();
        long[] jArr = new long[size];
        int i11 = 0;
        for (Long l10 : map.keySet()) {
            jArr[i11] = l10.longValue();
            i11++;
        }
        Arrays.sort(jArr);
        for (int i12 = 0; i12 < size; i12++) {
            long j10 = jArr[i12];
            V v9 = map.get(Long.valueOf(j10));
            this.f3917a.W0(i10, 2);
            this.f3917a.Y0(k0.b(aVar, Long.valueOf(j10), v9));
            k0.e(this.f3917a, aVar, Long.valueOf(j10), v9);
        }
    }

    private <K, V> void T(int i10, k0.a<K, V> aVar, Map<K, V> map) {
        switch (a.f3918a[aVar.f3908a.ordinal()]) {
            case 1:
                V v9 = map.get(Boolean.FALSE);
                if (v9 != null) {
                    Q(i10, false, v9, aVar);
                }
                V v10 = map.get(Boolean.TRUE);
                if (v10 != null) {
                    Q(i10, true, v10, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                R(i10, aVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                S(i10, aVar, map);
                return;
            case 12:
                U(i10, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.f3908a);
        }
    }

    private <V> void U(int i10, k0.a<String, V> aVar, Map<String, V> map) {
        int size = map.size();
        String[] strArr = new String[size];
        int i11 = 0;
        for (String str : map.keySet()) {
            strArr[i11] = str;
            i11++;
        }
        Arrays.sort(strArr);
        for (int i12 = 0; i12 < size; i12++) {
            String str2 = strArr[i12];
            V v9 = map.get(str2);
            this.f3917a.W0(i10, 2);
            this.f3917a.Y0(k0.b(aVar, str2, v9));
            k0.e(this.f3917a, aVar, str2, v9);
        }
    }

    private void V(int i10, Object obj) {
        if (obj instanceof String) {
            this.f3917a.U0(i10, (String) obj);
        } else {
            this.f3917a.o0(i10, (h) obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void A(int i10, List<Boolean> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f3917a.k0(i10, list.get(i11).booleanValue());
                i11++;
            }
            return;
        }
        this.f3917a.W0(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += k.e(list.get(i13).booleanValue());
        }
        this.f3917a.Y0(i12);
        while (i11 < list.size()) {
            this.f3917a.l0(list.get(i11).booleanValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void B(int i10, List<Integer> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f3917a.X0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f3917a.W0(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += k.X(list.get(i13).intValue());
        }
        this.f3917a.Y0(i12);
        while (i11 < list.size()) {
            this.f3917a.Y0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void C(int i10, List<Long> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f3917a.S0(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f3917a.W0(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += k.S(list.get(i13).longValue());
        }
        this.f3917a.Y0(i12);
        while (i11 < list.size()) {
            this.f3917a.T0(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void D(int i10, long j10) {
        this.f3917a.S0(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void E(int i10, float f10) {
        this.f3917a.y0(i10, f10);
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void F(int i10) {
        this.f3917a.W0(i10, 4);
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void G(int i10, List<Integer> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f3917a.Q0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f3917a.W0(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += k.Q(list.get(i13).intValue());
        }
        this.f3917a.Y0(i12);
        while (i11 < list.size()) {
            this.f3917a.R0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void H(int i10, int i11) {
        this.f3917a.s0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void I(int i10, List<Long> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f3917a.G0(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f3917a.W0(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += k.y(list.get(i13).longValue());
        }
        this.f3917a.Y0(i12);
        while (i11 < list.size()) {
            this.f3917a.H0(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void J(int i10, List<Integer> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f3917a.s0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f3917a.W0(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += k.l(list.get(i13).intValue());
        }
        this.f3917a.Y0(i12);
        while (i11 < list.size()) {
            this.f3917a.t0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void K(int i10, List<Double> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f3917a.q0(i10, list.get(i11).doubleValue());
                i11++;
            }
            return;
        }
        this.f3917a.W0(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += k.j(list.get(i13).doubleValue());
        }
        this.f3917a.Y0(i12);
        while (i11 < list.size()) {
            this.f3917a.r0(list.get(i11).doubleValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public <K, V> void L(int i10, k0.a<K, V> aVar, Map<K, V> map) {
        if (this.f3917a.e0()) {
            T(i10, aVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f3917a.W0(i10, 2);
            this.f3917a.Y0(k0.b(aVar, entry.getKey(), entry.getValue()));
            k0.e(this.f3917a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void M(int i10, int i11) {
        this.f3917a.Q0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void N(int i10, List<h> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f3917a.o0(i10, list.get(i11));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void O(int i10, Object obj, g1 g1Var) {
        this.f3917a.B0(i10, (r0) obj, g1Var);
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void a(int i10, List<Float> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f3917a.y0(i10, list.get(i11).floatValue());
                i11++;
            }
            return;
        }
        this.f3917a.W0(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += k.r(list.get(i13).floatValue());
        }
        this.f3917a.Y0(i12);
        while (i11 < list.size()) {
            this.f3917a.z0(list.get(i11).floatValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void b(int i10, int i11) {
        this.f3917a.X0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public final void c(int i10, Object obj) {
        if (obj instanceof h) {
            this.f3917a.L0(i10, (h) obj);
        } else {
            this.f3917a.K0(i10, (r0) obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void d(int i10, int i11) {
        this.f3917a.u0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void e(int i10, double d10) {
        this.f3917a.q0(i10, d10);
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void f(int i10, List<Long> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f3917a.O0(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f3917a.W0(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += k.O(list.get(i13).longValue());
        }
        this.f3917a.Y0(i12);
        while (i11 < list.size()) {
            this.f3917a.P0(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void g(int i10, List<Long> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f3917a.Z0(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f3917a.W0(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += k.Z(list.get(i13).longValue());
        }
        this.f3917a.Y0(i12);
        while (i11 < list.size()) {
            this.f3917a.a1(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void h(int i10, long j10) {
        this.f3917a.w0(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public u1.a i() {
        return u1.a.ASCENDING;
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void j(int i10, List<?> list, g1 g1Var) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            z(i10, list.get(i11), g1Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void k(int i10, List<String> list) {
        int i11 = 0;
        if (!(list instanceof g0)) {
            while (i11 < list.size()) {
                this.f3917a.U0(i10, list.get(i11));
                i11++;
            }
            return;
        }
        g0 g0Var = (g0) list;
        while (i11 < list.size()) {
            V(i10, g0Var.r(i11));
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void l(int i10, List<?> list, g1 g1Var) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            O(i10, list.get(i11), g1Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void m(int i10, String str) {
        this.f3917a.U0(i10, str);
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void n(int i10, long j10) {
        this.f3917a.Z0(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void o(int i10, List<Integer> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f3917a.E0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f3917a.W0(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += k.w(list.get(i13).intValue());
        }
        this.f3917a.Y0(i12);
        while (i11 < list.size()) {
            this.f3917a.F0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void p(int i10, long j10) {
        this.f3917a.G0(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void q(int i10, boolean z9) {
        this.f3917a.k0(i10, z9);
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void r(int i10, int i11) {
        this.f3917a.M0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void s(int i10) {
        this.f3917a.W0(i10, 3);
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void t(int i10, int i11) {
        this.f3917a.E0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void u(int i10, List<Long> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f3917a.w0(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f3917a.W0(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += k.p(list.get(i13).longValue());
        }
        this.f3917a.Y0(i12);
        while (i11 < list.size()) {
            this.f3917a.x0(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void v(int i10, List<Integer> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f3917a.M0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f3917a.W0(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += k.M(list.get(i13).intValue());
        }
        this.f3917a.Y0(i12);
        while (i11 < list.size()) {
            this.f3917a.N0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void w(int i10, h hVar) {
        this.f3917a.o0(i10, hVar);
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void x(int i10, long j10) {
        this.f3917a.O0(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void y(int i10, List<Integer> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f3917a.u0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f3917a.W0(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += k.n(list.get(i13).intValue());
        }
        this.f3917a.Y0(i12);
        while (i11 < list.size()) {
            this.f3917a.v0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.u1
    public void z(int i10, Object obj, g1 g1Var) {
        this.f3917a.I0(i10, (r0) obj, g1Var);
    }
}
