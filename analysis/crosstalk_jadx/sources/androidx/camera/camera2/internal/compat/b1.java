package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class b1 extends f1 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public b1(Context context) {
        super(context, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static b1 h(Context context) {
        return new b1(context);
    }

    private boolean i(Throwable th) {
        return Build.VERSION.SDK_INT == 28 && j(th);
    }

    private static boolean j(Throwable th) {
        StackTraceElement[] stackTrace;
        if (!th.getClass().equals(RuntimeException.class) || (stackTrace = th.getStackTrace()) == null || stackTrace.length < 0) {
            return false;
        }
        return "_enableShutterSound".equals(stackTrace[0].getMethodName());
    }

    private void k(Throwable th) {
        throw new j(10001, th);
    }

    @Override // androidx.camera.camera2.internal.compat.f1, androidx.camera.camera2.internal.compat.x0.b
    public void a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.f1670a.registerAvailabilityCallback(executor, availabilityCallback);
    }

    @Override // androidx.camera.camera2.internal.compat.f1, androidx.camera.camera2.internal.compat.x0.b
    public void b(CameraManager.AvailabilityCallback availabilityCallback) {
        this.f1670a.unregisterAvailabilityCallback(availabilityCallback);
    }

    @Override // androidx.camera.camera2.internal.compat.f1, androidx.camera.camera2.internal.compat.x0.b
    public CameraCharacteristics c(String str) {
        try {
            return super.c(str);
        } catch (RuntimeException e10) {
            if (i(e10)) {
                k(e10);
            }
            throw e10;
        }
    }

    @Override // androidx.camera.camera2.internal.compat.f1, androidx.camera.camera2.internal.compat.x0.b
    public void e(String str, Executor executor, CameraDevice.StateCallback stateCallback) {
        try {
            this.f1670a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e10) {
            throw j.e(e10);
        } catch (IllegalArgumentException e11) {
            throw e11;
        } catch (SecurityException e12) {
        } catch (RuntimeException e13) {
            if (i(e13)) {
                k(e13);
            }
            throw e13;
        }
    }
}
