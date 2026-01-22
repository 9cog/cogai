package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Size;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class g1 {

    /* renamed from: a  reason: collision with root package name */
    private final a f1677a;

    /* renamed from: b  reason: collision with root package name */
    private final u.m f1678b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<Integer, Size[]> f1679c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Map<Integer, Size[]> f1680d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private final Map<Class<?>, Size[]> f1681e = new HashMap();

    /* loaded from: classes.dex */
    interface a {
        StreamConfigurationMap a();

        Size[] b(int i10);

        Size[] c(int i10);
    }

    private g1(StreamConfigurationMap streamConfigurationMap, u.m mVar) {
        this.f1677a = Build.VERSION.SDK_INT >= 23 ? new h1(streamConfigurationMap) : new i1(streamConfigurationMap);
        this.f1678b = mVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static g1 d(StreamConfigurationMap streamConfigurationMap, u.m mVar) {
        return new g1(streamConfigurationMap, mVar);
    }

    public Size[] a(int i10) {
        if (this.f1680d.containsKey(Integer.valueOf(i10))) {
            if (this.f1680d.get(Integer.valueOf(i10)) == null) {
                return null;
            }
            return (Size[]) this.f1680d.get(Integer.valueOf(i10)).clone();
        }
        Size[] b10 = this.f1677a.b(i10);
        if (b10 != null && b10.length > 0) {
            b10 = this.f1678b.b(b10, i10);
        }
        this.f1680d.put(Integer.valueOf(i10), b10);
        if (b10 != null) {
            return (Size[]) b10.clone();
        }
        return null;
    }

    public Size[] b(int i10) {
        if (this.f1679c.containsKey(Integer.valueOf(i10))) {
            if (this.f1679c.get(Integer.valueOf(i10)) == null) {
                return null;
            }
            return (Size[]) this.f1679c.get(Integer.valueOf(i10)).clone();
        }
        Size[] c10 = this.f1677a.c(i10);
        if (c10 != null && c10.length != 0) {
            Size[] b10 = this.f1678b.b(c10, i10);
            this.f1679c.put(Integer.valueOf(i10), b10);
            return (Size[]) b10.clone();
        }
        x.r0.k("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for format " + i10);
        return c10;
    }

    public StreamConfigurationMap c() {
        return this.f1677a.a();
    }
}
