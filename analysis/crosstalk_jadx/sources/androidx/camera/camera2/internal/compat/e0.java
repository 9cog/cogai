package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCharacteristics;
import androidx.camera.camera2.internal.compat.f0;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class e0 implements f0.a {

    /* renamed from: a  reason: collision with root package name */
    protected final CameraCharacteristics f1665a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e0(CameraCharacteristics cameraCharacteristics) {
        this.f1665a = cameraCharacteristics;
    }

    @Override // androidx.camera.camera2.internal.compat.f0.a
    public <T> T a(CameraCharacteristics.Key<T> key) {
        return (T) this.f1665a.get(key);
    }
}
