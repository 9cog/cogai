package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CaptureResult;
import android.os.Build;
import androidx.camera.core.impl.utils.j;
import java.nio.BufferUnderflowException;
/* loaded from: classes.dex */
public class e implements androidx.camera.core.impl.t {

    /* renamed from: a  reason: collision with root package name */
    private final androidx.camera.core.impl.o2 f1781a;

    /* renamed from: b  reason: collision with root package name */
    private final CaptureResult f1782b;

    public e(CaptureResult captureResult) {
        this(androidx.camera.core.impl.o2.b(), captureResult);
    }

    public e(androidx.camera.core.impl.o2 o2Var, CaptureResult captureResult) {
        this.f1781a = o2Var;
        this.f1782b = captureResult;
    }

    @Override // androidx.camera.core.impl.t
    public androidx.camera.core.impl.o2 a() {
        return this.f1781a;
    }

    @Override // androidx.camera.core.impl.t
    public void b(j.b bVar) {
        Integer num;
        androidx.camera.core.impl.s.b(this, bVar);
        Rect rect = (Rect) this.f1782b.get(CaptureResult.SCALER_CROP_REGION);
        if (rect != null) {
            bVar.j(rect.width()).i(rect.height());
        }
        try {
            Integer num2 = (Integer) this.f1782b.get(CaptureResult.JPEG_ORIENTATION);
            if (num2 != null) {
                bVar.m(num2.intValue());
            }
        } catch (BufferUnderflowException unused) {
            x.r0.k("C2CameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l10 = (Long) this.f1782b.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l10 != null) {
            bVar.f(l10.longValue());
        }
        Float f10 = (Float) this.f1782b.get(CaptureResult.LENS_APERTURE);
        if (f10 != null) {
            bVar.l(f10.floatValue());
        }
        Integer num3 = (Integer) this.f1782b.get(CaptureResult.SENSOR_SENSITIVITY);
        if (num3 != null) {
            if (Build.VERSION.SDK_INT >= 24 && (num = (Integer) this.f1782b.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST)) != null) {
                num3 = Integer.valueOf(num3.intValue() * ((int) (num.intValue() / 100.0f)));
            }
            bVar.k(num3.intValue());
        }
        Float f11 = (Float) this.f1782b.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f11 != null) {
            bVar.h(f11.floatValue());
        }
        Integer num4 = (Integer) this.f1782b.get(CaptureResult.CONTROL_AWB_MODE);
        if (num4 != null) {
            j.c cVar = j.c.AUTO;
            if (num4.intValue() == 0) {
                cVar = j.c.MANUAL;
            }
            bVar.n(cVar);
        }
    }

    @Override // androidx.camera.core.impl.t
    public long c() {
        Long l10 = (Long) this.f1782b.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l10 == null) {
            return -1L;
        }
        return l10.longValue();
    }

    @Override // androidx.camera.core.impl.t
    public androidx.camera.core.impl.q d() {
        Integer num = (Integer) this.f1782b.get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return androidx.camera.core.impl.q.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue != 0) {
            if (intValue != 1) {
                if (intValue != 2) {
                    if (intValue != 3) {
                        x.r0.c("C2CameraCaptureResult", "Undefined awb state: " + num);
                        return androidx.camera.core.impl.q.UNKNOWN;
                    }
                    return androidx.camera.core.impl.q.LOCKED;
                }
                return androidx.camera.core.impl.q.CONVERGED;
            }
            return androidx.camera.core.impl.q.METERING;
        }
        return androidx.camera.core.impl.q.INACTIVE;
    }

    @Override // androidx.camera.core.impl.t
    public androidx.camera.core.impl.r e() {
        Integer num = (Integer) this.f1782b.get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return androidx.camera.core.impl.r.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue == 0 || intValue == 1) {
            return androidx.camera.core.impl.r.NONE;
        }
        if (intValue != 2) {
            if (intValue == 3 || intValue == 4) {
                return androidx.camera.core.impl.r.FIRED;
            }
            x.r0.c("C2CameraCaptureResult", "Undefined flash state: " + num);
            return androidx.camera.core.impl.r.UNKNOWN;
        }
        return androidx.camera.core.impl.r.READY;
    }

    @Override // androidx.camera.core.impl.t
    public androidx.camera.core.impl.n f() {
        Integer num = (Integer) this.f1782b.get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return androidx.camera.core.impl.n.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue != 0) {
            if (intValue != 1) {
                if (intValue == 2) {
                    return androidx.camera.core.impl.n.CONVERGED;
                }
                if (intValue == 3) {
                    return androidx.camera.core.impl.n.LOCKED;
                }
                if (intValue == 4) {
                    return androidx.camera.core.impl.n.FLASH_REQUIRED;
                }
                if (intValue != 5) {
                    x.r0.c("C2CameraCaptureResult", "Undefined ae state: " + num);
                    return androidx.camera.core.impl.n.UNKNOWN;
                }
            }
            return androidx.camera.core.impl.n.SEARCHING;
        }
        return androidx.camera.core.impl.n.INACTIVE;
    }

    @Override // androidx.camera.core.impl.t
    public CaptureResult g() {
        return this.f1782b;
    }

    @Override // androidx.camera.core.impl.t
    public androidx.camera.core.impl.p h() {
        Integer num = (Integer) this.f1782b.get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return androidx.camera.core.impl.p.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return androidx.camera.core.impl.p.INACTIVE;
            case 1:
            case 3:
                return androidx.camera.core.impl.p.SCANNING;
            case 2:
                return androidx.camera.core.impl.p.PASSIVE_FOCUSED;
            case 4:
                return androidx.camera.core.impl.p.LOCKED_FOCUSED;
            case 5:
                return androidx.camera.core.impl.p.LOCKED_NOT_FOCUSED;
            case 6:
                return androidx.camera.core.impl.p.PASSIVE_NOT_FOCUSED;
            default:
                x.r0.c("C2CameraCaptureResult", "Undefined af state: " + num);
                return androidx.camera.core.impl.p.UNKNOWN;
        }
    }

    public androidx.camera.core.impl.o i() {
        Integer num = (Integer) this.f1782b.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return androidx.camera.core.impl.o.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue != 0) {
            if (intValue == 1 || intValue == 2) {
                return androidx.camera.core.impl.o.ON_MANUAL_AUTO;
            }
            if (intValue == 3 || intValue == 4) {
                return androidx.camera.core.impl.o.ON_CONTINUOUS_AUTO;
            }
            if (intValue != 5) {
                x.r0.c("C2CameraCaptureResult", "Undefined af mode: " + num);
                return androidx.camera.core.impl.o.UNKNOWN;
            }
        }
        return androidx.camera.core.impl.o.OFF;
    }
}
