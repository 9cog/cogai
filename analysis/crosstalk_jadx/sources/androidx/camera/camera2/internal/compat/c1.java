package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c1 extends b1 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public c1(Context context) {
        super(context);
    }

    @Override // androidx.camera.camera2.internal.compat.b1, androidx.camera.camera2.internal.compat.f1, androidx.camera.camera2.internal.compat.x0.b
    public CameraCharacteristics c(String str) {
        try {
            return this.f1670a.getCameraCharacteristics(str);
        } catch (CameraAccessException e10) {
            throw j.e(e10);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.b1, androidx.camera.camera2.internal.compat.f1, androidx.camera.camera2.internal.compat.x0.b
    public void e(String str, Executor executor, CameraDevice.StateCallback stateCallback) {
        try {
            this.f1670a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e10) {
            throw j.e(e10);
        }
    }
}
