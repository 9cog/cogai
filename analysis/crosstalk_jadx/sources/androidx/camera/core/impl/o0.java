package androidx.camera.core.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
/* loaded from: classes.dex */
public final class o0 {

    /* loaded from: classes.dex */
    public static class a extends Exception {
        public a(String str, Throwable th) {
            super(str, th);
        }
    }

    public static void a(Context context, j0 j0Var, x.q qVar) {
        Integer d10;
        if (qVar != null) {
            try {
                d10 = qVar.d();
                if (d10 == null) {
                    x.r0.k("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e10) {
                x.r0.d("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e10);
                return;
            }
        } else {
            d10 = null;
        }
        x.r0.a("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + d10);
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (qVar == null || d10.intValue() == 1)) {
                x.q.f16007c.e(j0Var.a());
            }
            if (packageManager.hasSystemFeature("android.hardware.camera.front")) {
                if (qVar == null || d10.intValue() == 0) {
                    x.q.f16006b.e(j0Var.a());
                }
            }
        } catch (IllegalArgumentException e11) {
            x.r0.c("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + j0Var.a());
            throw new a("Expected camera missing from device.", e11);
        }
    }
}
