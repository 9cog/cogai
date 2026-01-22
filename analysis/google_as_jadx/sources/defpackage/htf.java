package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.util.Range;
import android.util.SizeF;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: htf  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class htf {
    static {
        lph lphVar = htn.a;
    }

    public static int a(CameraManager cameraManager, htj htjVar) {
        String str;
        try {
            if (htjVar == htj.FRONT_IR_FALLBACK_RGB) {
                if (d(cameraManager)) {
                    str = htj.FRONT_IR_FLOOD.e;
                } else {
                    str = htj.FRONT_RGB.e;
                }
            } else {
                str = htjVar.e;
            }
            Integer num = (Integer) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.SENSOR_ORIENTATION);
            ((lpe) ((lpe) htn.a.f()).j("com/google/android/libraries/gaze/camera/CameraCapturer", "getCameraSensorOrientation", 533, "CameraCapturer.java")).v("sensorOrientation=%s", num);
            if (num == null) {
                return 0;
            }
            return num.intValue();
        } catch (CameraAccessException | IllegalArgumentException e) {
            ((lpe) ((lpe) ((lpe) htn.a.g()).i(e)).j("com/google/android/libraries/gaze/camera/CameraCapturer", "getCameraSensorOrientation", (char) 536, "CameraCapturer.java")).s("Could not retrieve camera's characteristics!");
            return 0;
        }
    }

    public static hti b(Context context, htj htjVar) {
        CameraManager cameraManager = (CameraManager) context.getSystemService(CameraManager.class);
        if (cameraManager == null) {
            return null;
        }
        try {
            String str = htjVar.e;
            if (htjVar == htj.FRONT_IR_FALLBACK_RGB) {
                if (d(cameraManager)) {
                    str = htj.FRONT_IR_FLOOD.e;
                } else {
                    str = htj.FRONT_RGB.e;
                }
            }
            CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
            Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            lgq c = c(cameraManager, str);
            Range range = (Range) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_EXPOSURE_TIME_RANGE);
            Range range2 = (Range) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_SENSITIVITY_RANGE);
            int a = a(cameraManager, htjVar);
            lgq l = lgq.l((Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES));
            if (l != null) {
                return new hti(rect, c, range, range2, a, l);
            }
            throw new NullPointerException("Null availableAutoExposureFpsRanges");
        } catch (CameraAccessException unused) {
            ((lpe) ((lpe) htn.a.h()).j("com/google/android/libraries/gaze/camera/CameraCapturer", "getCameraSpecs", 512, "CameraCapturer.java")).v("Failed to get sensor info of camera %s", htjVar.e);
            return null;
        }
    }

    public static lgq c(CameraManager cameraManager, String str) {
        try {
            CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
            float[] fArr = (float[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INTRINSIC_CALIBRATION);
            Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_PRE_CORRECTION_ACTIVE_ARRAY_SIZE);
            SizeF sizeF = (SizeF) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE);
            if (fArr == null || sizeF == null || rect == null) {
                return null;
            }
            float f = rect.right - rect.left;
            float f2 = fArr[0] / f;
            fArr[0] = f2;
            fArr[2] = fArr[2] / f;
            float f3 = rect.bottom - rect.top;
            fArr[1] = fArr[1] / f3;
            fArr[3] = fArr[3] / f3;
            return lgq.q(Float.valueOf(f2), Float.valueOf(fArr[1]), Float.valueOf(fArr[2]), Float.valueOf(fArr[3]), Float.valueOf(fArr[4]));
        } catch (CameraAccessException | IllegalArgumentException e) {
            ((lpe) ((lpe) ((lpe) htn.a.g()).i(e)).j("com/google/android/libraries/gaze/camera/CameraCapturer", "getLensIntrinsicCalibration", (char) 466, "CameraCapturer.java")).s("Could not retrieve camera's characteristics!");
            return null;
        }
    }

    public static boolean d(CameraManager cameraManager) {
        try {
            if (!Arrays.asList(cameraManager.getCameraIdList()).contains(htj.FRONT_IR_FLOOD.e)) {
                return false;
            }
            if (Build.DEVICE.equals("flame")) {
                return true;
            }
            if (!Build.DEVICE.equals("coral")) {
                return false;
            }
            return true;
        } catch (CameraAccessException unused) {
            return false;
        }
    }
}
