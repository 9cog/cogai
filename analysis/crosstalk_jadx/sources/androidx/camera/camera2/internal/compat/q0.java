package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.k;
import androidx.camera.camera2.internal.compat.t0;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class q0 extends n0 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public q0(CameraDevice cameraDevice, Object obj) {
        super(cameraDevice, obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static q0 h(CameraDevice cameraDevice, Handler handler) {
        return new q0(cameraDevice, new t0.a(handler));
    }

    @Override // androidx.camera.camera2.internal.compat.n0, androidx.camera.camera2.internal.compat.t0, androidx.camera.camera2.internal.compat.g0.a
    public void a(s.p pVar) {
        t0.c(this.f1734a, pVar);
        k.c cVar = new k.c(pVar.a(), pVar.e());
        List<s.f> c10 = pVar.c();
        Handler handler = ((t0.a) w0.h.k((t0.a) this.f1735b)).f1736a;
        s.e b10 = pVar.b();
        try {
            if (b10 != null) {
                InputConfiguration inputConfiguration = (InputConfiguration) b10.a();
                w0.h.k(inputConfiguration);
                this.f1734a.createReprocessableCaptureSessionByConfigurations(inputConfiguration, s.p.h(c10), cVar, handler);
            } else if (pVar.d() == 1) {
                this.f1734a.createConstrainedHighSpeedCaptureSession(t0.f(c10), cVar, handler);
            } else {
                this.f1734a.createCaptureSessionByOutputConfigurations(s.p.h(c10), cVar, handler);
            }
        } catch (CameraAccessException e10) {
            throw j.e(e10);
        }
    }
}
