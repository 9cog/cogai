package androidx.camera.camera2.internal;

import androidx.camera.camera2.internal.v2;
/* loaded from: classes.dex */
final class c extends v2.b {

    /* renamed from: a  reason: collision with root package name */
    private final int f1639a;

    /* renamed from: b  reason: collision with root package name */
    private final int f1640b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(int i10, int i11) {
        this.f1639a = i10;
        this.f1640b = i11;
    }

    @Override // androidx.camera.camera2.internal.v2.b
    int a() {
        return this.f1639a;
    }

    @Override // androidx.camera.camera2.internal.v2.b
    int b() {
        return this.f1640b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v2.b) {
            v2.b bVar = (v2.b) obj;
            return this.f1639a == bVar.a() && this.f1640b == bVar.b();
        }
        return false;
    }

    public int hashCode() {
        return ((this.f1639a ^ 1000003) * 1000003) ^ this.f1640b;
    }

    public String toString() {
        return "FeatureSettings{cameraMode=" + this.f1639a + ", requiredMaxBitDepth=" + this.f1640b + "}";
    }
}
