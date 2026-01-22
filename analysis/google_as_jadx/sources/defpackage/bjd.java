package defpackage;

import android.content.Context;
import android.os.Build;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: bjd  reason: default package */
/* loaded from: classes.dex */
public final class bjd {
    private static int a = 1;

    public static final boolean a(Context context) {
        Object invoke;
        ogo.e(context, "context");
        int i = a;
        if (i == 1) {
            if (Build.VERSION.SDK_INT >= 35) {
                try {
                    Class<?> loadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
                    invoke = loadClass.getMethod("getBoolean", (Class[]) Arrays.copyOf(new Class[]{String.class, Boolean.TYPE}, 2)).invoke(loadClass, Arrays.copyOf(new Object[]{"is_expressive_design_enabled", false}, 2));
                    ogo.c(invoke, "null cannot be cast to non-null type kotlin.Boolean");
                } catch (IllegalArgumentException e) {
                    throw e;
                } catch (Exception unused) {
                }
                if (((Boolean) invoke).booleanValue()) {
                    i = 2;
                    a = i;
                }
            }
            i = 3;
            a = i;
        }
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            return true;
        }
        throw new Exception("need to call com.android.settingslib.widget.SettingsThemeHelper.init(Context) first.");
    }
}
