package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.List;
/* loaded from: classes.dex */
final class p5 {

    /* renamed from: a  reason: collision with root package name */
    private static final Class f6617a;

    /* renamed from: b  reason: collision with root package name */
    private static final e6 f6618b;

    /* renamed from: c  reason: collision with root package name */
    private static final e6 f6619c;

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ int f6620d = 0;

    static {
        Class<?> cls;
        Class<?> cls2;
        e6 e6Var = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f6617a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                e6Var = (e6) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable unused3) {
            }
        }
        f6618b = e6Var;
        f6619c = new h6();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int A(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof i3) {
            i3 i3Var = (i3) list;
            i10 = 0;
            while (i11 < size) {
                i10 += n2.w(i3Var.m(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += n2.w(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int B(int i10, List list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (n2.A(i10 << 3) + 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int C(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int D(int i10, List list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (n2.A(i10 << 3) + 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int E(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int F(int i10, List list, n5 n5Var) {
        int size = list.size();
        if (size != 0) {
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                i11 += n2.v(i10, (t4) list.get(i12), n5Var);
            }
            return i11;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int G(int i10, List list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return H(list) + (size * n2.A(i10 << 3));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int H(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof i3) {
            i3 i3Var = (i3) list;
            i10 = 0;
            while (i11 < size) {
                i10 += n2.w(i3Var.m(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += n2.w(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int I(int i10, List list, boolean z9) {
        if (list.size() == 0) {
            return 0;
        }
        return J(list) + (list.size() * n2.A(i10 << 3));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int J(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof i4) {
            i4 i4Var = (i4) list;
            i10 = 0;
            while (i11 < size) {
                i10 += n2.B(i4Var.m(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += n2.B(((Long) list.get(i11)).longValue());
                i11++;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int K(int i10, Object obj, n5 n5Var) {
        if (!(obj instanceof y3)) {
            return n2.A(i10 << 3) + n2.y((t4) obj, n5Var);
        }
        int i11 = n2.f6602d;
        int a10 = ((y3) obj).a();
        return n2.A(i10 << 3) + n2.A(a10) + a10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int L(int i10, List list, n5 n5Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int A = n2.A(i10 << 3) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            if (obj instanceof y3) {
                int a10 = ((y3) obj).a();
                A += n2.A(a10) + a10;
            } else {
                A += n2.y((t4) obj, n5Var);
            }
        }
        return A;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int M(int i10, List list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return N(list) + (size * n2.A(i10 << 3));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int N(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof i3) {
            i3 i3Var = (i3) list;
            i10 = 0;
            while (i11 < size) {
                int m10 = i3Var.m(i11);
                i10 += n2.A((m10 >> 31) ^ (m10 + m10));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                int intValue = ((Integer) list.get(i11)).intValue();
                i10 += n2.A((intValue >> 31) ^ (intValue + intValue));
                i11++;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int O(int i10, List list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return P(list) + (size * n2.A(i10 << 3));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int P(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof i4) {
            i4 i4Var = (i4) list;
            i10 = 0;
            while (i11 < size) {
                long m10 = i4Var.m(i11);
                i10 += n2.B((m10 >> 63) ^ (m10 + m10));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                long longValue = ((Long) list.get(i11)).longValue();
                i10 += n2.B((longValue >> 63) ^ (longValue + longValue));
                i11++;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int Q(int i10, List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        boolean z9 = list instanceof a4;
        int A = n2.A(i10 << 3) * size;
        if (z9) {
            a4 a4Var = (a4) list;
            while (i11 < size) {
                Object c10 = a4Var.c(i11);
                if (c10 instanceof f2) {
                    int s9 = ((f2) c10).s();
                    A += n2.A(s9) + s9;
                } else {
                    A += n2.z((String) c10);
                }
                i11++;
            }
        } else {
            while (i11 < size) {
                Object obj = list.get(i11);
                if (obj instanceof f2) {
                    int s10 = ((f2) obj).s();
                    A += n2.A(s10) + s10;
                } else {
                    A += n2.z((String) obj);
                }
                i11++;
            }
        }
        return A;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int R(int i10, List list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return S(list) + (size * n2.A(i10 << 3));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int S(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof i3) {
            i3 i3Var = (i3) list;
            i10 = 0;
            while (i11 < size) {
                i10 += n2.A(i3Var.m(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += n2.A(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int T(int i10, List list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return U(list) + (size * n2.A(i10 << 3));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int U(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof i4) {
            i4 i4Var = (i4) list;
            i10 = 0;
            while (i11 < size) {
                i10 += n2.B(i4Var.m(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += n2.B(((Long) list.get(i11)).longValue());
                i11++;
            }
        }
        return i10;
    }

    public static e6 V() {
        return f6618b;
    }

    public static e6 W() {
        return f6619c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object a(Object obj, int i10, int i11, Object obj2, e6 e6Var) {
        if (obj2 == null) {
            obj2 = e6Var.c(obj);
        }
        e6Var.f(obj2, i10, i11);
        return obj2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(t2 t2Var, Object obj, Object obj2) {
        x2 b10 = t2Var.b(obj2);
        if (b10.f6745a.isEmpty()) {
            return;
        }
        t2Var.c(obj).h(b10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(e6 e6Var, Object obj, Object obj2) {
        e6Var.h(obj, e6Var.e(e6Var.d(obj), e6Var.d(obj2)));
    }

    public static void d(Class cls) {
        Class cls2;
        if (!h3.class.isAssignableFrom(cls) && (cls2 = f6617a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void e(int i10, List list, x6 x6Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        x6Var.i(i10, list, z9);
    }

    public static void f(int i10, List list, x6 x6Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        x6Var.e(i10, list);
    }

    public static void g(int i10, List list, x6 x6Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        x6Var.s(i10, list, z9);
    }

    public static void h(int i10, List list, x6 x6Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        x6Var.m(i10, list, z9);
    }

    public static void i(int i10, List list, x6 x6Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        x6Var.j(i10, list, z9);
    }

    public static void j(int i10, List list, x6 x6Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        x6Var.p(i10, list, z9);
    }

    public static void k(int i10, List list, x6 x6Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        x6Var.t(i10, list, z9);
    }

    public static void l(int i10, List list, x6 x6Var, n5 n5Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((o2) x6Var).C(i10, list.get(i11), n5Var);
        }
    }

    public static void m(int i10, List list, x6 x6Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        x6Var.k(i10, list, z9);
    }

    public static void n(int i10, List list, x6 x6Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        x6Var.r(i10, list, z9);
    }

    public static void o(int i10, List list, x6 x6Var, n5 n5Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((o2) x6Var).K(i10, list.get(i11), n5Var);
        }
    }

    public static void p(int i10, List list, x6 x6Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        x6Var.y(i10, list, z9);
    }

    public static void q(int i10, List list, x6 x6Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        x6Var.A(i10, list, z9);
    }

    public static void r(int i10, List list, x6 x6Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        x6Var.D(i10, list, z9);
    }

    public static void s(int i10, List list, x6 x6Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        x6Var.I(i10, list, z9);
    }

    public static void t(int i10, List list, x6 x6Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        x6Var.L(i10, list);
    }

    public static void u(int i10, List list, x6 x6Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        x6Var.z(i10, list, z9);
    }

    public static void v(int i10, List list, x6 x6Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        x6Var.F(i10, list, z9);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean w(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int x(int i10, List list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (n2.A(i10 << 3) + 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int y(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int A = size * n2.A(i10 << 3);
        for (int i11 = 0; i11 < list.size(); i11++) {
            int s9 = ((f2) list.get(i11)).s();
            A += n2.A(s9) + s9;
        }
        return A;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int z(int i10, List list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return A(list) + (size * n2.A(i10 << 3));
    }
}
