package t;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.core.impl.a2;
/* loaded from: classes.dex */
public class b implements a2 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(androidx.camera.camera2.internal.compat.f0 f0Var) {
        return Build.BRAND.equalsIgnoreCase("SAMSUNG") && Build.VERSION.SDK_INT < 33 && ((Integer) f0Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
