package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.g0;
import androidx.camera.camera2.internal.compat.k;
import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class t0 implements g0.a {

    /* renamed from: a  reason: collision with root package name */
    final CameraDevice f1734a;

    /* renamed from: b  reason: collision with root package name */
    final Object f1735b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final Handler f1736a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(Handler handler) {
            this.f1736a = handler;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t0(CameraDevice cameraDevice, Object obj) {
        this.f1734a = (CameraDevice) w0.h.k(cameraDevice);
        this.f1735b = obj;
    }

    private static void b(CameraDevice cameraDevice, List<s.f> list) {
        String id = cameraDevice.getId();
        for (s.f fVar : list) {
            String c10 = fVar.c();
            if (c10 != null && !c10.isEmpty()) {
                x.r0.k("CameraDeviceCompat", "Camera " + id + ": Camera doesn't support physicalCameraId " + c10 + ". Ignoring.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(CameraDevice cameraDevice, s.p pVar) {
        w0.h.k(cameraDevice);
        w0.h.k(pVar);
        w0.h.k(pVar.e());
        List<s.f> c10 = pVar.c();
        if (c10 == null) {
            throw new IllegalArgumentException("Invalid output configurations");
        }
        if (pVar.a() == null) {
            throw new IllegalArgumentException("Invalid executor");
        }
        b(cameraDevice, c10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t0 d(CameraDevice cameraDevice, Handler handler) {
        return new t0(cameraDevice, new a(handler));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<Surface> f(List<s.f> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (s.f fVar : list) {
            arrayList.add(fVar.d());
        }
        return arrayList;
    }

    @Override // androidx.camera.camera2.internal.compat.g0.a
    public void a(s.p pVar) {
        c(this.f1734a, pVar);
        if (pVar.b() != null) {
            throw new IllegalArgumentException("Reprocessing sessions not supported until API 23");
        }
        if (pVar.d() == 1) {
            throw new IllegalArgumentException("High speed capture sessions not supported until API 23");
        }
        k.c cVar = new k.c(pVar.a(), pVar.e());
        e(this.f1734a, f(pVar.c()), cVar, ((a) this.f1735b).f1736a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(CameraDevice cameraDevice, List<Surface> list, CameraCaptureSession.StateCallback stateCallback, Handler handler) {
        try {
            cameraDevice.createCaptureSession(list, stateCallback, handler);
        } catch (CameraAccessException e10) {
            throw j.e(e10);
        }
    }
}
