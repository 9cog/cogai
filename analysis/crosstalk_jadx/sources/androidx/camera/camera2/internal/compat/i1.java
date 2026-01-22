package androidx.camera.camera2.internal.compat;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Size;
import androidx.camera.camera2.internal.compat.g1;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class i1 implements g1.a {

    /* renamed from: a  reason: collision with root package name */
    final StreamConfigurationMap f1686a;

    /* loaded from: classes.dex */
    static class a {
        static Size[] a(StreamConfigurationMap streamConfigurationMap, int i10) {
            Size[] highResolutionOutputSizes;
            highResolutionOutputSizes = streamConfigurationMap.getHighResolutionOutputSizes(i10);
            return highResolutionOutputSizes;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i1(StreamConfigurationMap streamConfigurationMap) {
        this.f1686a = streamConfigurationMap;
    }

    @Override // androidx.camera.camera2.internal.compat.g1.a
    public StreamConfigurationMap a() {
        return this.f1686a;
    }

    @Override // androidx.camera.camera2.internal.compat.g1.a
    public Size[] b(int i10) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.a(this.f1686a, i10);
        }
        return null;
    }

    @Override // androidx.camera.camera2.internal.compat.g1.a
    public Size[] c(int i10) {
        return i10 == 34 ? this.f1686a.getOutputSizes(SurfaceTexture.class) : this.f1686a.getOutputSizes(i10);
    }
}
