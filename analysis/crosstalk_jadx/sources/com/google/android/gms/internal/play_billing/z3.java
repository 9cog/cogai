package com.google.android.gms.internal.play_billing;

import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class z3 {

    /* renamed from: a  reason: collision with root package name */
    private static final Class f6981a;

    /* renamed from: b  reason: collision with root package name */
    private static final o4 f6982b;

    /* renamed from: c  reason: collision with root package name */
    private static final o4 f6983c;

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ int f6984d = 0;

    static {
        Class<?> cls;
        Class<?> cls2;
        o4 o4Var = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f6981a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                o4Var = (o4) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable unused3) {
            }
        }
        f6982b = o4Var;
        f6983c = new q4();
    }

    public static void A(int i10, List list, h5 h5Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h5Var.j(i10, list, z9);
    }

    public static void B(int i10, List list, h5 h5Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h5Var.p(i10, list, z9);
    }

    public static void C(int i10, List list, h5 h5Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h5Var.t(i10, list, z9);
    }

    public static void D(int i10, List list, h5 h5Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h5Var.k(i10, list, z9);
    }

    public static void E(int i10, List list, h5 h5Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h5Var.r(i10, list, z9);
    }

    public static void F(int i10, List list, h5 h5Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h5Var.E(i10, list, z9);
    }

    public static void a(int i10, List list, h5 h5Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h5Var.b(i10, list, z9);
    }

    public static void b(int i10, List list, h5 h5Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h5Var.C(i10, list, z9);
    }

    public static void c(int i10, List list, h5 h5Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h5Var.H(i10, list, z9);
    }

    public static void d(int i10, List list, h5 h5Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h5Var.y(i10, list, z9);
    }

    public static void e(int i10, List list, h5 h5Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h5Var.D(i10, list, z9);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean f(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int g(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof h2) {
            h2 h2Var = (h2) list;
            i10 = 0;
            while (i11 < size) {
                i10 += n1.x(h2Var.m(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += n1.x(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int h(int i10, List list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (n1.w(i10 << 3) + 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int i(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int j(int i10, List list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (n1.w(i10 << 3) + 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int k(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int l(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof h2) {
            h2 h2Var = (h2) list;
            i10 = 0;
            while (i11 < size) {
                i10 += n1.x(h2Var.m(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += n1.x(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int m(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof b3) {
            b3 b3Var = (b3) list;
            i10 = 0;
            while (i11 < size) {
                i10 += n1.x(b3Var.m(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += n1.x(((Long) list.get(i11)).longValue());
                i11++;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int n(int i10, Object obj, x3 x3Var) {
        int i11 = i10 << 3;
        if (obj instanceof s2) {
            int w9 = n1.w(i11);
            int a10 = ((s2) obj).a();
            return w9 + n1.w(a10) + a10;
        }
        return n1.w(i11) + n1.u((m3) obj, x3Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int o(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof h2) {
            h2 h2Var = (h2) list;
            i10 = 0;
            while (i11 < size) {
                int m10 = h2Var.m(i11);
                i10 += n1.w((m10 >> 31) ^ (m10 + m10));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                int intValue = ((Integer) list.get(i11)).intValue();
                i10 += n1.w((intValue >> 31) ^ (intValue + intValue));
                i11++;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int p(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof b3) {
            b3 b3Var = (b3) list;
            i10 = 0;
            while (i11 < size) {
                long m10 = b3Var.m(i11);
                i10 += n1.x((m10 >> 63) ^ (m10 + m10));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                long longValue = ((Long) list.get(i11)).longValue();
                i10 += n1.x((longValue >> 63) ^ (longValue + longValue));
                i11++;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int q(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof h2) {
            h2 h2Var = (h2) list;
            i10 = 0;
            while (i11 < size) {
                i10 += n1.w(h2Var.m(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += n1.w(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int r(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof b3) {
            b3 b3Var = (b3) list;
            i10 = 0;
            while (i11 < size) {
                i10 += n1.x(b3Var.m(i11));
                i11++;
            }
        } else {
            i10 = 0;
            while (i11 < size) {
                i10 += n1.x(((Long) list.get(i11)).longValue());
                i11++;
            }
        }
        return i10;
    }

    public static o4 s() {
        return f6982b;
    }

    public static o4 t() {
        return f6983c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object u(Object obj, int i10, int i11, Object obj2, o4 o4Var) {
        if (obj2 == null) {
            obj2 = o4Var.c(obj);
        }
        o4Var.f(obj2, i10, i11);
        return obj2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void v(o4 o4Var, Object obj, Object obj2) {
        o4Var.h(obj, o4Var.e(o4Var.d(obj), o4Var.d(obj2)));
    }

    public static void w(Class cls) {
        Class cls2;
        if (!g2.class.isAssignableFrom(cls) && (cls2 = f6981a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void x(int i10, List list, h5 h5Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h5Var.i(i10, list, z9);
    }

    public static void y(int i10, List list, h5 h5Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h5Var.s(i10, list, z9);
    }

    public static void z(int i10, List list, h5 h5Var, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h5Var.m(i10, list, z9);
    }
}
