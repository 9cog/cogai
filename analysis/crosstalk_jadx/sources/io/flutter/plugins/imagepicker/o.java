package io.flutter.plugins.imagepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.MediaStore;
import com.google.android.libraries.barhopper.RecognitionOptions;
import io.flutter.plugins.imagepicker.q;
import java.util.Arrays;
/* loaded from: classes.dex */
final class o {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(q.e eVar) {
        Long c10 = eVar.c();
        int b10 = b();
        return (c10 == null || c10.longValue() >= ((long) b10)) ? b10 : n.a(c10.longValue());
    }

    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    static int b() {
        if (g.d.f()) {
            return MediaStore.getPickImagesMaxLimit();
        }
        return Integer.MAX_VALUE;
    }

    private static PackageInfo c(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, RecognitionOptions.AZTEC);
    }

    private static boolean d(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            return Arrays.asList((Build.VERSION.SDK_INT >= 33 ? packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(4096L)) : c(packageManager, context.getPackageName())).requestedPermissions).contains(str);
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean e(Context context) {
        return (Build.VERSION.SDK_INT >= 23) && d(context, "android.permission.CAMERA");
    }
}
