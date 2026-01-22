package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.Face;
/* compiled from: PG */
/* renamed from: htq  reason: default package */
/* loaded from: classes.dex */
final class htq extends CameraCaptureSession.CaptureCallback {
    final /* synthetic */ hts a;

    public htq(hts htsVar) {
        this.a = htsVar;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        Face[] faceArr = (Face[]) totalCaptureResult.get(CaptureResult.STATISTICS_FACES);
        Face face = null;
        if (faceArr != null && (r2 = faceArr.length) != 0) {
            lph lphVar = hts.g;
            double d = 0.0d;
            for (Face face2 : faceArr) {
                if (face2.getRightEyePosition() != null && face2.getLeftEyePosition() != null) {
                    double hypot = Math.hypot(face2.getRightEyePosition().x - face2.getLeftEyePosition().x, face2.getRightEyePosition().y - face2.getLeftEyePosition().y);
                    if (hypot > d) {
                        face = face2;
                        d = hypot;
                    }
                }
            }
            this.a.o.c(face);
            ((lpe) hts.g.l().j("com/google/android/libraries/gaze/camera/CameraCapturerImpl$FaceDetectionCaptureCallback", "onCaptureCompleted", 305, "CameraCapturerImpl.java")).x("left-eye: %d , %d", face.getLeftEyePosition().x, face.getLeftEyePosition().y);
            ((lpe) hts.g.l().j("com/google/android/libraries/gaze/camera/CameraCapturerImpl$FaceDetectionCaptureCallback", "onCaptureCompleted", 307, "CameraCapturerImpl.java")).x("right-eye: %d , %d", face.getRightEyePosition().x, face.getRightEyePosition().y);
            return;
        }
        this.a.o.c(null);
        ((lpe) hts.g.l().j("com/google/android/libraries/gaze/camera/CameraCapturerImpl$FaceDetectionCaptureCallback", "onCaptureCompleted", 311, "CameraCapturerImpl.java")).s("No face detected");
    }
}
