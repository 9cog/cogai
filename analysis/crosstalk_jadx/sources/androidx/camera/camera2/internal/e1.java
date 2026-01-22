package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.view.Surface;
import androidx.camera.core.impl.t0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import w.j;
/* loaded from: classes.dex */
class e1 {

    /* loaded from: classes.dex */
    static class a {
        static CaptureRequest.Builder a(CameraDevice cameraDevice, TotalCaptureResult totalCaptureResult) {
            CaptureRequest.Builder createReprocessCaptureRequest;
            createReprocessCaptureRequest = cameraDevice.createReprocessCaptureRequest(totalCaptureResult);
            return createReprocessCaptureRequest;
        }
    }

    private static void a(androidx.camera.core.impl.q0 q0Var, CaptureRequest.Builder builder) {
        if (j.a.e(q0Var.e()).d().b(r.a.R(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE)) || q0Var.d().equals(androidx.camera.core.impl.k2.f2344a)) {
            return;
        }
        builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, q0Var.d());
    }

    private static void b(CaptureRequest.Builder builder, androidx.camera.core.impl.t0 t0Var) {
        w.j d10 = j.a.e(t0Var).d();
        for (t0.a aVar : d10.c()) {
            CaptureRequest.Key key = (CaptureRequest.Key) aVar.d();
            try {
                builder.set(key, d10.a(aVar));
            } catch (IllegalArgumentException unused) {
                x.r0.c("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + key);
            }
        }
    }

    public static CaptureRequest c(androidx.camera.core.impl.q0 q0Var, CameraDevice cameraDevice, Map<androidx.camera.core.impl.x0, Surface> map) {
        CaptureRequest.Builder createCaptureRequest;
        if (cameraDevice == null) {
            return null;
        }
        List<Surface> e10 = e(q0Var.f(), map);
        if (e10.isEmpty()) {
            return null;
        }
        androidx.camera.core.impl.t c10 = q0Var.c();
        if (Build.VERSION.SDK_INT < 23 || q0Var.h() != 5 || c10 == null || !(c10.g() instanceof TotalCaptureResult)) {
            x.r0.a("Camera2CaptureRequestBuilder", "createCaptureRequest");
            createCaptureRequest = cameraDevice.createCaptureRequest(q0Var.h());
        } else {
            x.r0.a("Camera2CaptureRequestBuilder", "createReprocessCaptureRequest");
            createCaptureRequest = a.a(cameraDevice, (TotalCaptureResult) c10.g());
        }
        b(createCaptureRequest, q0Var.e());
        a(q0Var, createCaptureRequest);
        androidx.camera.core.impl.t0 e11 = q0Var.e();
        t0.a<Integer> aVar = androidx.camera.core.impl.q0.f2374i;
        if (e11.b(aVar)) {
            createCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) q0Var.e().a(aVar));
        }
        androidx.camera.core.impl.t0 e12 = q0Var.e();
        t0.a<Integer> aVar2 = androidx.camera.core.impl.q0.f2375j;
        if (e12.b(aVar2)) {
            createCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) q0Var.e().a(aVar2)).byteValue()));
        }
        for (Surface surface : e10) {
            createCaptureRequest.addTarget(surface);
        }
        createCaptureRequest.setTag(q0Var.g());
        return createCaptureRequest.build();
    }

    public static CaptureRequest d(androidx.camera.core.impl.q0 q0Var, CameraDevice cameraDevice) {
        if (cameraDevice == null) {
            return null;
        }
        CaptureRequest.Builder createCaptureRequest = cameraDevice.createCaptureRequest(q0Var.h());
        b(createCaptureRequest, q0Var.e());
        return createCaptureRequest.build();
    }

    private static List<Surface> e(List<androidx.camera.core.impl.x0> list, Map<androidx.camera.core.impl.x0, Surface> map) {
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.core.impl.x0 x0Var : list) {
            Surface surface = map.get(x0Var);
            if (surface == null) {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
            arrayList.add(surface);
        }
        return arrayList;
    }
}
