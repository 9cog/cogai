package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hto  reason: default package */
/* loaded from: classes.dex */
public final class hto extends CameraCaptureSession.StateCallback {
    final /* synthetic */ hts a;
    private final CaptureRequest b;

    public hto(hts htsVar, CaptureRequest captureRequest) {
        this.a = htsVar;
        this.b = captureRequest;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        ((lpe) ((lpe) hts.g.f()).j("com/google/android/libraries/gaze/camera/CameraCapturerImpl$CameraCaptureSessionCallback", "onConfigureFailed", 293, "CameraCapturerImpl.java")).s("Camera config Failed.");
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        if (cameraCaptureSession == null) {
            ((lpe) ((lpe) hts.g.g()).j("com/google/android/libraries/gaze/camera/CameraCapturerImpl$CameraCaptureSessionCallback", "onConfigured", 273, "CameraCapturerImpl.java")).s("cameraCaptureSession is null");
            return;
        }
        try {
            htq htqVar = new htq(this.a);
            if (hts.h) {
                cameraCaptureSession.setSingleRepeatingRequest(this.b, this.a.j, htqVar);
            } else {
                cameraCaptureSession.setRepeatingRequest(this.b, htqVar, null);
            }
            ((lpe) ((lpe) hts.g.f()).j("com/google/android/libraries/gaze/camera/CameraCapturerImpl$CameraCaptureSessionCallback", "onConfigured", 285, "CameraCapturerImpl.java")).s("Created preview session.");
        } catch (CameraAccessException e) {
            ((lpe) ((lpe) ((lpe) hts.g.f()).i(e)).j("com/google/android/libraries/gaze/camera/CameraCapturerImpl$CameraCaptureSessionCallback", "onConfigured", (char) 287, "CameraCapturerImpl.java")).s("Lost arbitration - can't open the camera.");
        }
    }
}
