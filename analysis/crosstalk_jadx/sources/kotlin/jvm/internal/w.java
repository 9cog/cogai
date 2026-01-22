package kotlin.jvm.internal;

import java.util.Map;
/* loaded from: classes.dex */
public class w {
    public static Map a(Object obj) {
        if (obj instanceof z7.a) {
            h(obj, "kotlin.collections.MutableMap");
        }
        return c(obj);
    }

    public static Object b(Object obj, int i10) {
        if (obj != null && !e(obj, i10)) {
            h(obj, "kotlin.jvm.functions.Function" + i10);
        }
        return obj;
    }

    public static Map c(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e10) {
            throw g(e10);
        }
    }

    public static int d(Object obj) {
        if (obj instanceof h) {
            return ((h) obj).getArity();
        }
        if (obj instanceof y7.a) {
            return 0;
        }
        if (obj instanceof y7.l) {
            return 1;
        }
        if (obj instanceof y7.p) {
            return 2;
        }
        if (obj instanceof y7.q) {
            return 3;
        }
        if (obj instanceof y7.r) {
            return 4;
        }
        if (obj instanceof y7.s) {
            return 5;
        }
        if (obj instanceof y7.t) {
            return 6;
        }
        if (obj instanceof y7.u) {
            return 7;
        }
        if (obj instanceof y7.v) {
            return 8;
        }
        if (obj instanceof y7.w) {
            return 9;
        }
        if (obj instanceof y7.b) {
            return 10;
        }
        if (obj instanceof y7.c) {
            return 11;
        }
        if (obj instanceof y7.d) {
            return 12;
        }
        if (obj instanceof y7.e) {
            return 13;
        }
        if (obj instanceof y7.f) {
            return 14;
        }
        if (obj instanceof y7.g) {
            return 15;
        }
        if (obj instanceof y7.h) {
            return 16;
        }
        if (obj instanceof y7.i) {
            return 17;
        }
        if (obj instanceof y7.j) {
            return 18;
        }
        if (obj instanceof y7.k) {
            return 19;
        }
        if (obj instanceof y7.m) {
            return 20;
        }
        if (obj instanceof y7.n) {
            return 21;
        }
        return obj instanceof y7.o ? 22 : -1;
    }

    public static boolean e(Object obj, int i10) {
        return (obj instanceof o7.c) && d(obj) == i10;
    }

    private static <T extends Throwable> T f(T t9) {
        return (T) k.i(t9, w.class.getName());
    }

    public static ClassCastException g(ClassCastException classCastException) {
        throw ((ClassCastException) f(classCastException));
    }

    public static void h(Object obj, String str) {
        String name = obj == null ? "null" : obj.getClass().getName();
        i(name + " cannot be cast to " + str);
    }

    public static void i(String str) {
        throw g(new ClassCastException(str));
    }
}
