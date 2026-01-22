package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;
/* loaded from: classes.dex */
final class p6 {

    /* renamed from: a  reason: collision with root package name */
    private static final Unsafe f6621a;

    /* renamed from: b  reason: collision with root package name */
    private static final Class f6622b;

    /* renamed from: c  reason: collision with root package name */
    private static final boolean f6623c;

    /* renamed from: d  reason: collision with root package name */
    private static final o6 f6624d;

    /* renamed from: e  reason: collision with root package name */
    private static final boolean f6625e;

    /* renamed from: f  reason: collision with root package name */
    private static final boolean f6626f;

    /* renamed from: g  reason: collision with root package name */
    static final long f6627g;

    /* renamed from: h  reason: collision with root package name */
    static final boolean f6628h;

    /* JADX WARN: Removed duplicated region for block: B:22:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0134  */
    static {
        boolean z9;
        o6 o6Var;
        boolean z10;
        Field b10;
        o6 o6Var2;
        Unsafe l10 = l();
        f6621a = l10;
        int i10 = q1.f6637a;
        f6622b = Memory.class;
        Class<?> cls = Long.TYPE;
        boolean A = A(cls);
        f6623c = A;
        boolean A2 = A(Integer.TYPE);
        o6 o6Var3 = null;
        if (l10 != null) {
            if (A) {
                o6Var3 = new n6(l10);
            } else if (A2) {
                o6Var3 = new m6(l10);
            }
        }
        f6624d = o6Var3;
        if (o6Var3 != null) {
            try {
                Class<?> cls2 = o6Var3.f6607a.getClass();
                cls2.getMethod("objectFieldOffset", Field.class);
                cls2.getMethod("getLong", Object.class, cls);
            } catch (Throwable th) {
                m(th);
            }
            if (b() != null) {
                z9 = true;
                f6625e = z9;
                o6Var = f6624d;
                if (o6Var != null) {
                    try {
                        Class<?> cls3 = o6Var.f6607a.getClass();
                        cls3.getMethod("objectFieldOffset", Field.class);
                        cls3.getMethod("arrayBaseOffset", Class.class);
                        cls3.getMethod("arrayIndexScale", Class.class);
                        Class<?> cls4 = Long.TYPE;
                        cls3.getMethod("getInt", Object.class, cls4);
                        cls3.getMethod("putInt", Object.class, cls4, Integer.TYPE);
                        cls3.getMethod("getLong", Object.class, cls4);
                        cls3.getMethod("putLong", Object.class, cls4, cls4);
                        cls3.getMethod("getObject", Object.class, cls4);
                        cls3.getMethod("putObject", Object.class, cls4, Object.class);
                        z10 = true;
                    } catch (Throwable th2) {
                        m(th2);
                    }
                    f6626f = z10;
                    f6627g = E(byte[].class);
                    E(boolean[].class);
                    a(boolean[].class);
                    E(int[].class);
                    a(int[].class);
                    E(long[].class);
                    a(long[].class);
                    E(float[].class);
                    a(float[].class);
                    E(double[].class);
                    a(double[].class);
                    E(Object[].class);
                    a(Object[].class);
                    b10 = b();
                    if (b10 != null && (o6Var2 = f6624d) != null) {
                        o6Var2.f6607a.objectFieldOffset(b10);
                    }
                    f6628h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
                }
                z10 = false;
                f6626f = z10;
                f6627g = E(byte[].class);
                E(boolean[].class);
                a(boolean[].class);
                E(int[].class);
                a(int[].class);
                E(long[].class);
                a(long[].class);
                E(float[].class);
                a(float[].class);
                E(double[].class);
                a(double[].class);
                E(Object[].class);
                a(Object[].class);
                b10 = b();
                if (b10 != null) {
                    o6Var2.f6607a.objectFieldOffset(b10);
                }
                f6628h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
            }
        }
        z9 = false;
        f6625e = z9;
        o6Var = f6624d;
        if (o6Var != null) {
        }
        z10 = false;
        f6626f = z10;
        f6627g = E(byte[].class);
        E(boolean[].class);
        a(boolean[].class);
        E(int[].class);
        a(int[].class);
        E(long[].class);
        a(long[].class);
        E(float[].class);
        a(float[].class);
        E(double[].class);
        a(double[].class);
        E(Object[].class);
        a(Object[].class);
        b10 = b();
        if (b10 != null) {
        }
        f6628h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private p6() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean A(Class cls) {
        int i10 = q1.f6637a;
        try {
            Class cls2 = f6622b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean B(Object obj, long j10) {
        return f6624d.g(obj, j10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean C() {
        return f6626f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean D() {
        return f6625e;
    }

    private static int E(Class cls) {
        if (f6626f) {
            return f6624d.f6607a.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int a(Class cls) {
        if (f6626f) {
            return f6624d.f6607a.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field b() {
        int i10 = q1.f6637a;
        Field c10 = c(Buffer.class, "effectiveDirectAddress");
        if (c10 == null) {
            Field c11 = c(Buffer.class, "address");
            if (c11 == null || c11.getType() != Long.TYPE) {
                return null;
            }
            return c11;
        }
        return c10;
    }

    private static Field c(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Object obj, long j10, byte b10) {
        o6 o6Var = f6624d;
        long j11 = (-4) & j10;
        int i10 = o6Var.f6607a.getInt(obj, j11);
        int i11 = ((~((int) j10)) & 3) << 3;
        o6Var.f6607a.putInt(obj, j11, ((255 & b10) << i11) | (i10 & (~(255 << i11))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Object obj, long j10, byte b10) {
        o6 o6Var = f6624d;
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        o6Var.f6607a.putInt(obj, j11, ((255 & b10) << i10) | (o6Var.f6607a.getInt(obj, j11) & (~(255 << i10))));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static double f(Object obj, long j10) {
        return f6624d.a(obj, j10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static float g(Object obj, long j10) {
        return f6624d.b(obj, j10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int h(Object obj, long j10) {
        return f6624d.f6607a.getInt(obj, j10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long i(Object obj, long j10) {
        return f6624d.f6607a.getLong(obj, j10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object j(Class cls) {
        try {
            return f6621a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object k(Object obj, long j10) {
        return f6624d.f6607a.getObject(obj, j10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Unsafe l() {
        try {
            return (Unsafe) AccessController.doPrivileged(new l6());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* bridge */ /* synthetic */ void m(Throwable th) {
        Logger.getLogger(p6.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void r(Object obj, long j10, boolean z9) {
        f6624d.c(obj, j10, z9);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void s(byte[] bArr, long j10, byte b10) {
        f6624d.d(bArr, f6627g + j10, b10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void t(Object obj, long j10, double d10) {
        f6624d.e(obj, j10, d10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void u(Object obj, long j10, float f10) {
        f6624d.f(obj, j10, f10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void v(Object obj, long j10, int i10) {
        f6624d.f6607a.putInt(obj, j10, i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void w(Object obj, long j10, long j11) {
        f6624d.f6607a.putLong(obj, j10, j11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void x(Object obj, long j10, Object obj2) {
        f6624d.f6607a.putObject(obj, j10, obj2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ boolean y(Object obj, long j10) {
        return ((byte) ((f6624d.f6607a.getInt(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ boolean z(Object obj, long j10) {
        return ((byte) ((f6624d.f6607a.getInt(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255)) != 0;
    }
}
