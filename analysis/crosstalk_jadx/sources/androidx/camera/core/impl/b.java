package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.v2;
import java.util.List;
/* loaded from: classes.dex */
final class b extends a {

    /* renamed from: a  reason: collision with root package name */
    private final m2 f2257a;

    /* renamed from: b  reason: collision with root package name */
    private final int f2258b;

    /* renamed from: c  reason: collision with root package name */
    private final Size f2259c;

    /* renamed from: d  reason: collision with root package name */
    private final x.z f2260d;

    /* renamed from: e  reason: collision with root package name */
    private final List<v2.b> f2261e;

    /* renamed from: f  reason: collision with root package name */
    private final t0 f2262f;

    /* renamed from: g  reason: collision with root package name */
    private final Range<Integer> f2263g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(m2 m2Var, int i10, Size size, x.z zVar, List<v2.b> list, t0 t0Var, Range<Integer> range) {
        if (m2Var == null) {
            throw new NullPointerException("Null surfaceConfig");
        }
        this.f2257a = m2Var;
        this.f2258b = i10;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f2259c = size;
        if (zVar == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        this.f2260d = zVar;
        if (list == null) {
            throw new NullPointerException("Null captureTypes");
        }
        this.f2261e = list;
        this.f2262f = t0Var;
        this.f2263g = range;
    }

    @Override // androidx.camera.core.impl.a
    public List<v2.b> b() {
        return this.f2261e;
    }

    @Override // androidx.camera.core.impl.a
    public x.z c() {
        return this.f2260d;
    }

    @Override // androidx.camera.core.impl.a
    public int d() {
        return this.f2258b;
    }

    @Override // androidx.camera.core.impl.a
    public t0 e() {
        return this.f2262f;
    }

    public boolean equals(Object obj) {
        t0 t0Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f2257a.equals(aVar.g()) && this.f2258b == aVar.d() && this.f2259c.equals(aVar.f()) && this.f2260d.equals(aVar.c()) && this.f2261e.equals(aVar.b()) && ((t0Var = this.f2262f) != null ? t0Var.equals(aVar.e()) : aVar.e() == null)) {
                Range<Integer> range = this.f2263g;
                Range<Integer> h10 = aVar.h();
                if (range == null) {
                    if (h10 == null) {
                        return true;
                    }
                } else if (range.equals(h10)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // androidx.camera.core.impl.a
    public Size f() {
        return this.f2259c;
    }

    @Override // androidx.camera.core.impl.a
    public m2 g() {
        return this.f2257a;
    }

    @Override // androidx.camera.core.impl.a
    public Range<Integer> h() {
        return this.f2263g;
    }

    public int hashCode() {
        int hashCode = (((((((((this.f2257a.hashCode() ^ 1000003) * 1000003) ^ this.f2258b) * 1000003) ^ this.f2259c.hashCode()) * 1000003) ^ this.f2260d.hashCode()) * 1000003) ^ this.f2261e.hashCode()) * 1000003;
        t0 t0Var = this.f2262f;
        int hashCode2 = (hashCode ^ (t0Var == null ? 0 : t0Var.hashCode())) * 1000003;
        Range<Integer> range = this.f2263g;
        return hashCode2 ^ (range != null ? range.hashCode() : 0);
    }

    public String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.f2257a + ", imageFormat=" + this.f2258b + ", size=" + this.f2259c + ", dynamicRange=" + this.f2260d + ", captureTypes=" + this.f2261e + ", implementationOptions=" + this.f2262f + ", targetFrameRate=" + this.f2263g + "}";
    }
}
