package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class e1 extends c1 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public e1(Context context) {
        super(context);
    }

    @Override // androidx.camera.camera2.internal.compat.f1, androidx.camera.camera2.internal.compat.x0.b
    public Set<Set<String>> d() {
        Set<Set<String>> concurrentCameraIds;
        try {
            concurrentCameraIds = this.f1670a.getConcurrentCameraIds();
            return concurrentCameraIds;
        } catch (CameraAccessException e10) {
            throw j.e(e10);
        }
    }
}
