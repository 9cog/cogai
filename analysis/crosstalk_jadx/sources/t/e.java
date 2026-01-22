package t;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import androidx.camera.camera2.internal.compat.g1;
import androidx.camera.core.impl.a2;
import java.util.List;
/* loaded from: classes.dex */
public class e implements a2 {

    /* renamed from: a  reason: collision with root package name */
    private final g1 f15440a;

    /* renamed from: b  reason: collision with root package name */
    private List<Size> f15441b = null;

    public e(androidx.camera.camera2.internal.compat.f0 f0Var) {
        this.f15440a = f0Var.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(androidx.camera.camera2.internal.compat.f0 f0Var) {
        Integer num = (Integer) f0Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }
}
