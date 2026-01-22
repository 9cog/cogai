package h3;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.apps.common.proguard.SideEffectFree;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private static Boolean f9569a;

    /* renamed from: b  reason: collision with root package name */
    private static Boolean f9570b;

    /* renamed from: c  reason: collision with root package name */
    private static Boolean f9571c;

    /* renamed from: d  reason: collision with root package name */
    private static Boolean f9572d;

    public static boolean a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f9572d == null) {
            boolean z9 = false;
            if (g.f() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z9 = true;
            }
            f9572d = Boolean.valueOf(z9);
        }
        return f9572d.booleanValue();
    }

    @SideEffectFree
    @TargetApi(20)
    public static boolean b(Context context) {
        return f(context.getPackageManager());
    }

    @TargetApi(26)
    public static boolean c(Context context) {
        if (!b(context) || g.e()) {
            if (d(context)) {
                return !g.f() || g.i();
            }
            return false;
        }
        return true;
    }

    @TargetApi(21)
    public static boolean d(Context context) {
        if (f9570b == null) {
            boolean z9 = false;
            if (g.d() && context.getPackageManager().hasSystemFeature("cn.google")) {
                z9 = true;
            }
            f9570b = Boolean.valueOf(z9);
        }
        return f9570b.booleanValue();
    }

    public static boolean e(Context context) {
        if (f9571c == null) {
            boolean z9 = true;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.iot") && !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                z9 = false;
            }
            f9571c = Boolean.valueOf(z9);
        }
        return f9571c.booleanValue();
    }

    @SideEffectFree
    @TargetApi(20)
    public static boolean f(PackageManager packageManager) {
        if (f9569a == null) {
            boolean z9 = false;
            if (g.c() && packageManager.hasSystemFeature("android.hardware.type.watch")) {
                z9 = true;
            }
            f9569a = Boolean.valueOf(z9);
        }
        return f9569a.booleanValue();
    }
}
