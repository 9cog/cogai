package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cio  reason: default package */
/* loaded from: classes.dex */
public final class cio {
    private static final lph a = flc.a;

    public static void a(Context context, cnt cntVar, boolean z, Optional optional, ComponentName componentName, boolean z2) {
        String className = componentName.getClassName();
        if (z) {
            String str = (String) optional.orElse("unknown");
            if (!c(context, componentName)) {
                ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/components/utils/ComponentsManagerUtils", "handleUpdatingComponent", 43, "ComponentsManagerUtils.java")).G("Would disable %s (reason: %s) but already disabled", className, str);
                return;
            }
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/components/utils/ComponentsManagerUtils", "handleUpdatingComponent", 47, "ComponentsManagerUtils.java")).G("Disable %s (reason: %s)", className, str);
            b(context, componentName, 2);
            if (z2) {
                cntVar.e();
            }
        } else if (c(context, componentName)) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/components/utils/ComponentsManagerUtils", "handleUpdatingComponent", 56, "ComponentsManagerUtils.java")).v("Would enable %s but already enabled", className);
        } else {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/components/utils/ComponentsManagerUtils", "handleUpdatingComponent", 58, "ComponentsManagerUtils.java")).v("Enable %s", className);
            b(context, componentName, 1);
            if (z2) {
                cntVar.f();
            }
        }
    }

    public static void b(Context context, ComponentName componentName, int i) {
        PackageManager packageManager = context.getPackageManager();
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/components/utils/ComponentsManagerUtils", "updateComponent", 75, "ComponentsManagerUtils.java")).E("updateComponents(): Setting %s enabled setting to %d", componentName.getClassName(), i);
        packageManager.setComponentEnabledSetting(componentName, i, 1);
    }

    public static boolean c(Context context, ComponentName componentName) {
        if (context.getPackageManager().getComponentEnabledSetting(componentName) == 1) {
            return true;
        }
        return false;
    }

    public static boolean d(Context context, String str) {
        return c(context, new ComponentName(context, str));
    }
}
