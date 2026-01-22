package t;

import android.hardware.camera2.CameraCharacteristics;
import androidx.camera.core.impl.a2;
/* loaded from: classes.dex */
public class b0 implements a2 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(androidx.camera.camera2.internal.compat.f0 f0Var) {
        Integer num = (Integer) f0Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }
}
