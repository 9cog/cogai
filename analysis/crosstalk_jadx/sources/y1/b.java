package y1;

import android.annotation.SuppressLint;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static long f16431a;

    /* renamed from: b  reason: collision with root package name */
    private static Method f16432b;

    /* renamed from: c  reason: collision with root package name */
    private static Method f16433c;

    /* renamed from: d  reason: collision with root package name */
    private static Method f16434d;

    @SuppressLint({"NewApi"})
    public static void a(String str, int i10) {
        try {
            if (f16433c == null) {
                f.a(str, i10);
                return;
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        b(str, i10);
    }

    private static void b(String str, int i10) {
        try {
            if (f16433c == null) {
                f16433c = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            f16433c.invoke(null, Long.valueOf(f16431a), str, Integer.valueOf(i10));
        } catch (Exception e10) {
            g("asyncTraceBegin", e10);
        }
    }

    public static void c(String str) {
        c.a(str);
    }

    @SuppressLint({"NewApi"})
    public static void d(String str, int i10) {
        try {
            if (f16434d == null) {
                f.b(str, i10);
                return;
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        e(str, i10);
    }

    private static void e(String str, int i10) {
        try {
            if (f16434d == null) {
                f16434d = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            f16434d.invoke(null, Long.valueOf(f16431a), str, Integer.valueOf(i10));
        } catch (Exception e10) {
            g("asyncTraceEnd", e10);
        }
    }

    public static void f() {
        c.b();
    }

    private static void g(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    @SuppressLint({"NewApi"})
    public static boolean h() {
        boolean isEnabled;
        try {
            if (f16432b == null) {
                isEnabled = Trace.isEnabled();
                return isEnabled;
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        return i();
    }

    private static boolean i() {
        try {
            if (f16432b == null) {
                f16431a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f16432b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f16432b.invoke(null, Long.valueOf(f16431a))).booleanValue();
        } catch (Exception e10) {
            g("isTagEnabled", e10);
            return false;
        }
    }
}
