package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.view.Surface;
import j$.util.Objects;
/* compiled from: PG */
/* renamed from: htp  reason: default package */
/* loaded from: classes.dex */
final class htp extends CameraDevice.StateCallback {
    final htm a;
    final /* synthetic */ hts b;

    public htp(hts htsVar, htm htmVar) {
        this.b = htsVar;
        this.a = htmVar;
    }

    private final void a(CameraDevice cameraDevice) {
        try {
            CaptureRequest.Builder createCaptureRequest = cameraDevice.createCaptureRequest(1);
            Surface a = ((htt) Objects.requireNonNull(this.b.o)).a();
            createCaptureRequest.addTarget(a);
            if (this.a.b != -1) {
                createCaptureRequest.set(CaptureRequest.CONTROL_MODE, 0);
                createCaptureRequest.set(CaptureRequest.CONTROL_AE_MODE, 0);
                createCaptureRequest.set(CaptureRequest.SENSOR_EXPOSURE_TIME, Long.valueOf(this.a.b));
                createCaptureRequest.set(CaptureRequest.COLOR_CORRECTION_MODE, 1);
            }
            if (this.a.c != -1) {
                createCaptureRequest.set(CaptureRequest.CONTROL_MODE, 0);
                createCaptureRequest.set(CaptureRequest.CONTROL_AE_MODE, 0);
                createCaptureRequest.set(CaptureRequest.SENSOR_SENSITIVITY, Integer.valueOf(this.a.c));
            }
            kzi kziVar = this.a.f;
            hto htoVar = new hto(this.b, createCaptureRequest.build());
            if (hts.h) {
                OutputConfiguration outputConfiguration = new OutputConfiguration(a);
                if (hts.i && this.a.g.e()) {
                    ((Long) this.a.g.b()).longValue();
                    outputConfiguration.setStreamUseCase(0L);
                }
                cameraDevice.createCaptureSession(new SessionConfiguration(0, lgq.m(outputConfiguration), this.b.j, htoVar));
                return;
            }
            cameraDevice.createCaptureSession(lgq.m(a), htoVar, null);
        } catch (CameraAccessException e) {
            ((lpe) ((lpe) ((lpe) hts.g.f()).i(e)).j("com/google/android/libraries/gaze/camera/CameraCapturerImpl$CameraStateCallback", "createCameraPreviewSession", (char) 436, "CameraCapturerImpl.java")).s("Lost arbitration - can't open the camera.");
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        synchronized (this.b.k) {
            ((lpe) ((lpe) hts.g.f()).j("com/google/android/libraries/gaze/camera/CameraCapturerImpl$CameraStateCallback", "onClosed", 377, "CameraCapturerImpl.java")).s("Camera closed");
            hts htsVar = this.b;
            htsVar.n = null;
            htsVar.l = htr.CLOSED;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        synchronized (this.b.k) {
            ((lpe) ((lpe) hts.g.h()).j("com/google/android/libraries/gaze/camera/CameraCapturerImpl$CameraStateCallback", "onDisconnected", 354, "CameraCapturerImpl.java")).s("Camera disconnected");
            hts htsVar = this.b;
            if (htsVar.n == null) {
                cameraDevice.close();
                hts htsVar2 = this.b;
                htsVar2.l = htr.CLOSED;
                htsVar2.o.d();
            } else {
                htsVar.a();
            }
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        ((lpe) ((lpe) hts.g.g()).j("com/google/android/libraries/gaze/camera/CameraCapturerImpl$CameraStateCallback", "onError", 370, "CameraCapturerImpl.java")).t("Camera error: %d", i);
        onDisconnected(cameraDevice);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        synchronized (this.b.k) {
            ((lpe) ((lpe) hts.g.f()).j("com/google/android/libraries/gaze/camera/CameraCapturerImpl$CameraStateCallback", "onOpened", 335, "CameraCapturerImpl.java")).s("Camera opened");
            htr htrVar = this.b.l;
            if (htrVar == htr.CLOSING) {
                cameraDevice.close();
                return;
            }
            if (htrVar == htr.CLOSED) {
                ((lpe) ((lpe) hts.g.h()).j("com/google/android/libraries/gaze/camera/CameraCapturerImpl$CameraStateCallback", "onOpened", 342, "CameraCapturerImpl.java")).s("We should not be in the CLOSED state here.");
                this.b.l = htr.STARTED;
            }
            this.b.n = cameraDevice;
            a(cameraDevice);
        }
    }
}
