package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import j$.util.Objects;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: hts  reason: default package */
/* loaded from: classes.dex */
public final class hts implements htn {
    public static final lph g = hua.a;
    public static final boolean h = true;
    public static final boolean i;
    private static final boolean p;
    public final Executor j;
    long m;
    public CameraDevice n;
    public htt o;
    private final CameraManager q;
    private final htw r;
    private final htv s;
    private CameraDevice.StateCallback t;
    htr l = htr.CLOSED;
    public final Object k = new Object();

    static {
        int i2 = us.a;
        p = true;
        i = true;
    }

    public hts(Context context, Executor executor, htw htwVar, htv htvVar) {
        this.q = (CameraManager) Objects.requireNonNull(context.getSystemService("camera"));
        this.j = executor;
        this.r = htwVar;
        this.s = htvVar;
    }

    public static htn c(Context context, Executor executor) {
        return new hts(context, executor, new htw(context), new htv());
    }

    private final void d(htj htjVar, int i2) {
        synchronized (this.k) {
            lph lphVar = g;
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/libraries/gaze/camera/CameraCapturerImpl", "openCamera", 182, "CameraCapturerImpl.java")).v("Trying to open camera with id=%s", htjVar.e);
            this.l = htr.STARTED;
            try {
                List asList = Arrays.asList(this.q.getCameraIdList());
                if (htjVar == htj.FRONT_IR_FALLBACK_RGB) {
                    if (htf.d(this.q)) {
                        htjVar = htj.FRONT_IR_FLOOD;
                    } else {
                        htjVar = htj.FRONT_RGB;
                    }
                }
                if (!asList.contains(htjVar.e)) {
                    ((lpe) ((lpe) lphVar.g()).j("com/google/android/libraries/gaze/camera/CameraCapturerImpl", "openCamera", 198, "CameraCapturerImpl.java")).v("Selected camera id=%s is not available on this device", htjVar.e);
                }
                ((lpe) ((lpe) lphVar.f()).j("com/google/android/libraries/gaze/camera/CameraCapturerImpl", "openCamera", 202, "CameraCapturerImpl.java")).v("Selected camera id=%s", htjVar.e);
                if (h) {
                    Executor executor = this.j;
                    if (p && i2 > 0) {
                        this.q.openCamera(htjVar.e, i2, executor, this.t);
                    } else {
                        this.q.openCamera(htjVar.e, executor, this.t);
                    }
                } else {
                    this.q.openCamera(htjVar.e, this.t, (Handler) null);
                }
            } catch (CameraAccessException | IllegalArgumentException | SecurityException e) {
                if (e instanceof CameraAccessException) {
                    ((lpe) ((lpe) ((lpe) g.f()).i(e)).j("com/google/android/libraries/gaze/camera/CameraCapturerImpl", "openCamera", (char) 220, "CameraCapturerImpl.java")).s("Lost arbitration - can't open the camera.");
                } else {
                    ((lpe) ((lpe) ((lpe) g.g()).i(e)).j("com/google/android/libraries/gaze/camera/CameraCapturerImpl", "openCamera", (char) 222, "CameraCapturerImpl.java")).s("Failed to open camera.");
                }
                a();
            }
        }
    }

    @Override // defpackage.htn
    public final void a() {
        synchronized (this.k) {
            lph lphVar = g;
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/libraries/gaze/camera/CameraCapturerImpl", "close", 232, "CameraCapturerImpl.java")).s("Trying to close camera");
            if (this.l == htr.STARTED) {
                this.m = hnd.L().toMillis();
            }
            if (this.l == htr.CLOSED) {
                ((lpe) ((lpe) lphVar.h()).j("com/google/android/libraries/gaze/camera/CameraCapturerImpl", "close", 239, "CameraCapturerImpl.java")).s("There is nothing to close.");
                return;
            }
            this.l = htr.CLOSING;
            this.o.d();
            CameraDevice cameraDevice = this.n;
            if (cameraDevice != null) {
                cameraDevice.close();
            }
            this.o.b();
        }
    }

    @Override // defpackage.htn
    public final void b(htm htmVar, btl btlVar) {
        htt httVar;
        lph lphVar = g;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/libraries/gaze/camera/CameraCapturerImpl", "getFrames", 154, "CameraCapturerImpl.java")).s("getFrames()");
        long millis = hnd.L().toMillis() - this.m;
        htr htrVar = this.l;
        if (htrVar == htr.CLOSING && millis > 5000) {
            ((lpe) ((lpe) lphVar.h()).j("com/google/android/libraries/gaze/camera/CameraCapturerImpl", "getFrames", 160, "CameraCapturerImpl.java")).F("Camera has been in %s state for over %s ms, resetting to CLOSED.", this.l, millis);
            this.l = htr.CLOSED;
        } else if (htrVar != htr.CLOSED) {
            ((lpe) ((lpe) lphVar.h()).j("com/google/android/libraries/gaze/camera/CameraCapturerImpl", "getFrames", 164, "CameraCapturerImpl.java")).v("Camera is %s, we don't accept new listeners.", this.l);
            btlVar.b();
            return;
        }
        if (htmVar.j == 1) {
            httVar = this.r;
        } else {
            httVar = this.s;
        }
        this.o = httVar;
        httVar.e(btlVar, htmVar);
        this.t = new htp(this, htmVar);
        d(htmVar.h, htmVar.i);
    }
}
