package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.g0;
import androidx.camera.camera2.internal.compat.x0;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class f1 implements x0.b {

    /* renamed from: a  reason: collision with root package name */
    final CameraManager f1670a;

    /* renamed from: b  reason: collision with root package name */
    final Object f1671b;

    /* loaded from: classes.dex */
    static final class a {

        /* renamed from: a  reason: collision with root package name */
        final Map<CameraManager.AvailabilityCallback, x0.a> f1672a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        final Handler f1673b;

        a(Handler handler) {
            this.f1673b = handler;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f1(Context context, Object obj) {
        this.f1670a = (CameraManager) context.getSystemService("camera");
        this.f1671b = obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static f1 g(Context context, Handler handler) {
        return new f1(context, new a(handler));
    }

    @Override // androidx.camera.camera2.internal.compat.x0.b
    public void a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        if (executor == null) {
            throw new IllegalArgumentException("executor was null");
        }
        x0.a aVar = null;
        a aVar2 = (a) this.f1671b;
        if (availabilityCallback != null) {
            synchronized (aVar2.f1672a) {
                aVar = aVar2.f1672a.get(availabilityCallback);
                if (aVar == null) {
                    aVar = new x0.a(executor, availabilityCallback);
                    aVar2.f1672a.put(availabilityCallback, aVar);
                }
            }
        }
        this.f1670a.registerAvailabilityCallback(aVar, aVar2.f1673b);
    }

    @Override // androidx.camera.camera2.internal.compat.x0.b
    public void b(CameraManager.AvailabilityCallback availabilityCallback) {
        x0.a aVar;
        if (availabilityCallback != null) {
            a aVar2 = (a) this.f1671b;
            synchronized (aVar2.f1672a) {
                aVar = aVar2.f1672a.remove(availabilityCallback);
            }
        } else {
            aVar = null;
        }
        if (aVar != null) {
            aVar.g();
        }
        this.f1670a.unregisterAvailabilityCallback(aVar);
    }

    @Override // androidx.camera.camera2.internal.compat.x0.b
    public CameraCharacteristics c(String str) {
        try {
            return this.f1670a.getCameraCharacteristics(str);
        } catch (CameraAccessException e10) {
            throw j.e(e10);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.x0.b
    public Set<Set<String>> d() {
        return Collections.emptySet();
    }

    @Override // androidx.camera.camera2.internal.compat.x0.b
    public void e(String str, Executor executor, CameraDevice.StateCallback stateCallback) {
        w0.h.k(executor);
        w0.h.k(stateCallback);
        try {
            this.f1670a.openCamera(str, new g0.b(executor, stateCallback), ((a) this.f1671b).f1673b);
        } catch (CameraAccessException e10) {
            throw j.e(e10);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.x0.b
    public String[] f() {
        try {
            return this.f1670a.getCameraIdList();
        } catch (CameraAccessException e10) {
            throw j.e(e10);
        }
    }
}
