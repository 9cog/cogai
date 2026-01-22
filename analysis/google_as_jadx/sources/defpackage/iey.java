package defpackage;

import android.util.Log;
import java.util.Locale;
import java.util.Random;
/* compiled from: PG */
/* renamed from: iey  reason: default package */
/* loaded from: classes.dex */
public final class iey {
    public static final /* synthetic */ int a = 0;
    private static final Random b = new Random();

    public static String a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static boolean b(long j) {
        if (b.nextLong() % j == 0) {
            return true;
        }
        return false;
    }

    public static void c(String str) {
        if (Log.isLoggable("MDD", 6)) {
            Log.e("MDD", str);
        }
    }

    public static void d(String str, Object obj) {
        if (Log.isLoggable("MDD", 6)) {
            Log.e("MDD", a(str, obj));
        }
    }

    public static void e(String str, Object obj, Object obj2) {
        if (Log.isLoggable("MDD", 6)) {
            Log.e("MDD", a(str, obj, obj2));
        }
    }

    public static void f(String str, Object... objArr) {
        if (Log.isLoggable("MDD", 6)) {
            Log.e("MDD", a(str, objArr));
        }
    }

    public static void g(Throwable th, String str, Object... objArr) {
        if (Log.isLoggable("MDD", 6)) {
            k(th, a(str, objArr));
        }
    }

    public static void h(String str, Object obj) {
        if (Log.isLoggable("MDD", 5)) {
            Log.w("MDD", a(str, obj));
        }
    }

    public static void i(String str, Object obj, Object obj2) {
        if (Log.isLoggable("MDD", 5)) {
            Log.w("MDD", a(str, obj, obj2));
        }
    }

    public static void j(Throwable th, String str, Object... objArr) {
        if (Log.isLoggable("MDD", 5)) {
            String a2 = a(str, objArr);
            String valueOf = String.valueOf(th);
            Log.w("MDD", a2 + ": " + valueOf);
        }
    }

    public static void k(Throwable th, String str) {
        if (Log.isLoggable("MDD", 6)) {
            String valueOf = String.valueOf(th);
            Log.e("MDD", str + ": " + valueOf);
        }
    }
}
