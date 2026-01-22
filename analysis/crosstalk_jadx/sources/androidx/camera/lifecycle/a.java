package androidx.camera.lifecycle;

import androidx.camera.lifecycle.LifecycleCameraRepository;
import androidx.lifecycle.l;
import c0.e;
/* loaded from: classes.dex */
final class a extends LifecycleCameraRepository.a {

    /* renamed from: a  reason: collision with root package name */
    private final l f2607a;

    /* renamed from: b  reason: collision with root package name */
    private final e.b f2608b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(l lVar, e.b bVar) {
        if (lVar == null) {
            throw new NullPointerException("Null lifecycleOwner");
        }
        this.f2607a = lVar;
        if (bVar == null) {
            throw new NullPointerException("Null cameraId");
        }
        this.f2608b = bVar;
    }

    @Override // androidx.camera.lifecycle.LifecycleCameraRepository.a
    public e.b b() {
        return this.f2608b;
    }

    @Override // androidx.camera.lifecycle.LifecycleCameraRepository.a
    public l c() {
        return this.f2607a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LifecycleCameraRepository.a) {
            LifecycleCameraRepository.a aVar = (LifecycleCameraRepository.a) obj;
            return this.f2607a.equals(aVar.c()) && this.f2608b.equals(aVar.b());
        }
        return false;
    }

    public int hashCode() {
        return ((this.f2607a.hashCode() ^ 1000003) * 1000003) ^ this.f2608b.hashCode();
    }

    public String toString() {
        return "Key{lifecycleOwner=" + this.f2607a + ", cameraId=" + this.f2608b + "}";
    }
}
