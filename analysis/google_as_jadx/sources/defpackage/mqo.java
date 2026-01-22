package defpackage;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;
/* compiled from: PG */
/* renamed from: mqo  reason: default package */
/* loaded from: classes.dex */
public final class mqo {
    public static final boolean a;
    static final long b;
    static final boolean c;
    private static final Unsafe d;
    private static final Class e;
    private static final boolean f;
    private static final mqn g;
    private static final long h;

    /* JADX WARN: Removed duplicated region for block: B:33:0x0138  */
    static {
        boolean z;
        Field i;
        long j;
        mqn mqnVar;
        Unsafe j2 = j();
        d = j2;
        e = Memory.class;
        boolean v = v(Long.TYPE);
        f = v;
        boolean v2 = v(Integer.TYPE);
        mqn mqnVar2 = null;
        if (j2 != null) {
            if (v) {
                mqnVar2 = new mqm(j2);
            } else if (v2) {
                mqnVar2 = new mql(j2);
            }
        }
        g = mqnVar2;
        if (mqnVar2 != null) {
            try {
                Class<?> cls = mqnVar2.a.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                i();
            } catch (Throwable th) {
                l(th);
            }
        }
        mqn mqnVar3 = g;
        boolean z2 = true;
        if (mqnVar3 != null) {
            try {
                Class<?> cls2 = mqnVar3.a.getClass();
                cls2.getMethod("objectFieldOffset", Field.class);
                cls2.getMethod("arrayBaseOffset", Class.class);
                cls2.getMethod("arrayIndexScale", Class.class);
                cls2.getMethod("getInt", Object.class, Long.TYPE);
                cls2.getMethod("putInt", Object.class, Long.TYPE, Integer.TYPE);
                cls2.getMethod("getLong", Object.class, Long.TYPE);
                cls2.getMethod("putLong", Object.class, Long.TYPE, Long.TYPE);
                cls2.getMethod("getObject", Object.class, Long.TYPE);
                cls2.getMethod("putObject", Object.class, Long.TYPE, Object.class);
                z = true;
            } catch (Throwable th2) {
                l(th2);
            }
            a = z;
            b = z(byte[].class);
            z(boolean[].class);
            B(boolean[].class);
            z(int[].class);
            B(int[].class);
            z(long[].class);
            B(long[].class);
            z(float[].class);
            B(float[].class);
            z(double[].class);
            B(double[].class);
            z(Object[].class);
            B(Object[].class);
            i = i();
            j = -1;
            if (i != null && (mqnVar = g) != null) {
                j = mqnVar.a.objectFieldOffset(i);
            }
            h = j;
            if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
                z2 = false;
            }
            c = z2;
        }
        z = false;
        a = z;
        b = z(byte[].class);
        z(boolean[].class);
        B(boolean[].class);
        z(int[].class);
        B(int[].class);
        z(long[].class);
        B(long[].class);
        z(float[].class);
        B(float[].class);
        z(double[].class);
        B(double[].class);
        z(Object[].class);
        B(Object[].class);
        i = i();
        j = -1;
        if (i != null) {
            j = mqnVar.a.objectFieldOffset(i);
        }
        h = j;
        if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
        }
        c = z2;
    }

    private mqo() {
    }

    private static Field A(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static void B(Class cls) {
        if (a) {
            g.a.arrayIndexScale(cls);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte a(long j) {
        return g.a(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static double b(Object obj, long j) {
        return g.b(obj, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static float c(Object obj, long j) {
        return g.c(obj, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int d(Object obj, long j) {
        return g.j(obj, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long e(ByteBuffer byteBuffer) {
        return g.k(byteBuffer, h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long f(Object obj, long j) {
        return g.k(obj, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object g(Class cls) {
        try {
            return d.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static Object h(Object obj, long j) {
        return g.a.getObject(obj, j);
    }

    public static Field i() {
        Field A = A(Buffer.class, "effectiveDirectAddress");
        if (A == null) {
            Field A2 = A(Buffer.class, "address");
            if (A2 != null && A2.getType() == Long.TYPE) {
                return A2;
            }
            return null;
        }
        return A;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Unsafe j() {
        try {
            return (Unsafe) AccessController.doPrivileged(new mqk());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void k(long j, byte[] bArr, long j2, long j3) {
        g.d(j, bArr, j2, j3);
    }

    public static void l(Throwable th) {
        Logger.getLogger(mqo.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void m(Object obj, long j, boolean z) {
        g.e(obj, j, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void n(byte[] bArr, long j, byte b2) {
        g.f(bArr, b + j, b2);
    }

    public static void o(Object obj, long j, byte b2) {
        int i = ((~((int) j)) & 3) << 3;
        long j2 = j & (-4);
        int i2 = (b2 & 255) << i;
        s(obj, j2, i2 | ((~(255 << i)) & d(obj, j2)));
    }

    public static void p(Object obj, long j, byte b2) {
        int i = (((int) j) & 3) << 3;
        long j2 = j & (-4);
        int i2 = (b2 & 255) << i;
        s(obj, j2, i2 | ((~(255 << i)) & d(obj, j2)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void q(Object obj, long j, double d2) {
        g.g(obj, j, d2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void r(Object obj, long j, float f2) {
        g.h(obj, j, f2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void s(Object obj, long j, int i) {
        g.l(obj, j, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void t(Object obj, long j, long j2) {
        g.m(obj, j, j2);
    }

    public static void u(Object obj, long j, Object obj2) {
        g.a.putObject(obj, j, obj2);
    }

    static boolean v(Class cls) {
        try {
            Class cls2 = e;
            cls2.getMethod("peekLong", cls, Boolean.TYPE);
            cls2.getMethod("pokeLong", cls, Long.TYPE, Boolean.TYPE);
            cls2.getMethod("pokeInt", cls, Integer.TYPE, Boolean.TYPE);
            cls2.getMethod("peekInt", cls, Boolean.TYPE);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, Integer.TYPE, Integer.TYPE);
            cls2.getMethod("peekByteArray", cls, byte[].class, Integer.TYPE, Integer.TYPE);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean w(Object obj, long j) {
        return g.i(obj, j);
    }

    public static boolean x(Object obj, long j) {
        if (((byte) ((d(obj, j & (-4)) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0) {
            return true;
        }
        return false;
    }

    public static boolean y(Object obj, long j) {
        if (((byte) ((d(obj, j & (-4)) >>> ((int) ((3 & j) << 3))) & 255)) != 0) {
            return true;
        }
        return false;
    }

    private static int z(Class cls) {
        if (a) {
            return g.a.arrayBaseOffset(cls);
        }
        return -1;
    }
}
