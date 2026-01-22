package androidx.camera.core.impl;

import android.util.Size;
import java.util.Map;
/* loaded from: classes.dex */
final class j extends n2 {

    /* renamed from: a  reason: collision with root package name */
    private final Size f2332a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<Integer, Size> f2333b;

    /* renamed from: c  reason: collision with root package name */
    private final Size f2334c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<Integer, Size> f2335d;

    /* renamed from: e  reason: collision with root package name */
    private final Size f2336e;

    /* renamed from: f  reason: collision with root package name */
    private final Map<Integer, Size> f2337f;

    /* renamed from: g  reason: collision with root package name */
    private final Map<Integer, Size> f2338g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(Size size, Map<Integer, Size> map, Size size2, Map<Integer, Size> map2, Size size3, Map<Integer, Size> map3, Map<Integer, Size> map4) {
        if (size == null) {
            throw new NullPointerException("Null analysisSize");
        }
        this.f2332a = size;
        if (map == null) {
            throw new NullPointerException("Null s720pSizeMap");
        }
        this.f2333b = map;
        if (size2 == null) {
            throw new NullPointerException("Null previewSize");
        }
        this.f2334c = size2;
        if (map2 == null) {
            throw new NullPointerException("Null s1440pSizeMap");
        }
        this.f2335d = map2;
        if (size3 == null) {
            throw new NullPointerException("Null recordSize");
        }
        this.f2336e = size3;
        if (map3 == null) {
            throw new NullPointerException("Null maximumSizeMap");
        }
        this.f2337f = map3;
        if (map4 == null) {
            throw new NullPointerException("Null ultraMaximumSizeMap");
        }
        this.f2338g = map4;
    }

    @Override // androidx.camera.core.impl.n2
    public Size b() {
        return this.f2332a;
    }

    @Override // androidx.camera.core.impl.n2
    public Map<Integer, Size> d() {
        return this.f2337f;
    }

    @Override // androidx.camera.core.impl.n2
    public Size e() {
        return this.f2334c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n2) {
            n2 n2Var = (n2) obj;
            return this.f2332a.equals(n2Var.b()) && this.f2333b.equals(n2Var.j()) && this.f2334c.equals(n2Var.e()) && this.f2335d.equals(n2Var.h()) && this.f2336e.equals(n2Var.f()) && this.f2337f.equals(n2Var.d()) && this.f2338g.equals(n2Var.l());
        }
        return false;
    }

    @Override // androidx.camera.core.impl.n2
    public Size f() {
        return this.f2336e;
    }

    @Override // androidx.camera.core.impl.n2
    public Map<Integer, Size> h() {
        return this.f2335d;
    }

    public int hashCode() {
        return ((((((((((((this.f2332a.hashCode() ^ 1000003) * 1000003) ^ this.f2333b.hashCode()) * 1000003) ^ this.f2334c.hashCode()) * 1000003) ^ this.f2335d.hashCode()) * 1000003) ^ this.f2336e.hashCode()) * 1000003) ^ this.f2337f.hashCode()) * 1000003) ^ this.f2338g.hashCode();
    }

    @Override // androidx.camera.core.impl.n2
    public Map<Integer, Size> j() {
        return this.f2333b;
    }

    @Override // androidx.camera.core.impl.n2
    public Map<Integer, Size> l() {
        return this.f2338g;
    }

    public String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.f2332a + ", s720pSizeMap=" + this.f2333b + ", previewSize=" + this.f2334c + ", s1440pSizeMap=" + this.f2335d + ", recordSize=" + this.f2336e + ", maximumSizeMap=" + this.f2337f + ", ultraMaximumSizeMap=" + this.f2338g + "}";
    }
}
