package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
import java.util.List;
/* loaded from: classes.dex */
public interface w2 {

    /* loaded from: classes.dex */
    public static abstract class a {
        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(w2 w2Var) {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void o(w2 w2Var) {
        }

        public void p(w2 w2Var) {
        }

        public void q(w2 w2Var) {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void r(w2 w2Var) {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void s(w2 w2Var) {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void t(w2 w2Var) {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void u(w2 w2Var, Surface surface) {
        }
    }

    a c();

    void close();

    void d();

    void e();

    int f(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback);

    androidx.camera.camera2.internal.compat.k g();

    void h();

    CameraDevice i();

    int j(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback);

    b5.a<Void> m();
}
