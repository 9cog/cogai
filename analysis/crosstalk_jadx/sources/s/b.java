package s;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import androidx.camera.camera2.internal.compat.f0;
import java.util.Set;
import x.z;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final a f15198a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface a {
        DynamicRangeProfiles a();

        Set<z> b();

        Set<z> c(z zVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a aVar) {
        this.f15198a = aVar;
    }

    public static b a(f0 f0Var) {
        b e10 = Build.VERSION.SDK_INT >= 33 ? e((DynamicRangeProfiles) f0Var.a(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES)) : null;
        return e10 == null ? d.f15200a : e10;
    }

    public static b e(DynamicRangeProfiles dynamicRangeProfiles) {
        if (dynamicRangeProfiles == null) {
            return null;
        }
        w0.h.n(Build.VERSION.SDK_INT >= 33, "DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.");
        return new b(new c(dynamicRangeProfiles));
    }

    public Set<z> b(z zVar) {
        return this.f15198a.c(zVar);
    }

    public Set<z> c() {
        return this.f15198a.b();
    }

    public DynamicRangeProfiles d() {
        w0.h.n(Build.VERSION.SDK_INT >= 33, "DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.");
        return this.f15198a.a();
    }
}
