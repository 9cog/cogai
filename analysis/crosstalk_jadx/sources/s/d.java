package s;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.Set;
import s.b;
import x.z;
/* loaded from: classes.dex */
class d implements b.a {

    /* renamed from: a  reason: collision with root package name */
    static final b f15200a = new b(new d());

    /* renamed from: b  reason: collision with root package name */
    private static final Set<z> f15201b = Collections.singleton(z.f16056d);

    d() {
    }

    @Override // s.b.a
    public DynamicRangeProfiles a() {
        return null;
    }

    @Override // s.b.a
    public Set<z> b() {
        return f15201b;
    }

    @Override // s.b.a
    public Set<z> c(z zVar) {
        boolean equals = z.f16056d.equals(zVar);
        w0.h.b(equals, "DynamicRange is not supported: " + zVar);
        return f15201b;
    }
}
