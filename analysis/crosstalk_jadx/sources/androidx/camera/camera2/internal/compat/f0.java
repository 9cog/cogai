package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class f0 {

    /* renamed from: b  reason: collision with root package name */
    private final a f1667b;

    /* renamed from: c  reason: collision with root package name */
    private final String f1668c;

    /* renamed from: a  reason: collision with root package name */
    private final Map<CameraCharacteristics.Key<?>, Object> f1666a = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private g1 f1669d = null;

    /* loaded from: classes.dex */
    public interface a {
        <T> T a(CameraCharacteristics.Key<T> key);
    }

    private f0(CameraCharacteristics cameraCharacteristics, String str) {
        this.f1667b = Build.VERSION.SDK_INT >= 28 ? new d0(cameraCharacteristics) : new e0(cameraCharacteristics);
        this.f1668c = str;
    }

    private boolean c(CameraCharacteristics.Key<?> key) {
        return key.equals(CameraCharacteristics.SENSOR_ORIENTATION);
    }

    public static f0 d(CameraCharacteristics cameraCharacteristics, String str) {
        return new f0(cameraCharacteristics, str);
    }

    public <T> T a(CameraCharacteristics.Key<T> key) {
        if (c(key)) {
            return (T) this.f1667b.a(key);
        }
        synchronized (this) {
            T t9 = (T) this.f1666a.get(key);
            if (t9 != null) {
                return t9;
            }
            T t10 = (T) this.f1667b.a(key);
            if (t10 != null) {
                this.f1666a.put(key, t10);
            }
            return t10;
        }
    }

    public g1 b() {
        if (this.f1669d == null) {
            try {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                if (streamConfigurationMap == null) {
                    throw new IllegalArgumentException("StreamConfigurationMap is null!");
                }
                this.f1669d = g1.d(streamConfigurationMap, new u.m(this.f1668c));
            } catch (AssertionError e10) {
                throw new IllegalArgumentException(e10.getMessage());
            }
        }
        return this.f1669d;
    }
}
