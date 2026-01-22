package s;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import s.b;
import x.z;
/* loaded from: classes.dex */
class c implements b.a {

    /* renamed from: a  reason: collision with root package name */
    private final DynamicRangeProfiles f15199a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Object obj) {
        this.f15199a = (DynamicRangeProfiles) obj;
    }

    private Long d(z zVar) {
        return a.a(zVar, this.f15199a);
    }

    private static Set<z> e(Set<Long> set) {
        if (set.isEmpty()) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet(set.size());
        for (Long l10 : set) {
            hashSet.add(f(l10.longValue()));
        }
        return Collections.unmodifiableSet(hashSet);
    }

    private static z f(long j10) {
        z b10 = a.b(j10);
        return (z) w0.h.l(b10, "Dynamic range profile cannot be converted to a DynamicRange object: " + j10);
    }

    @Override // s.b.a
    public DynamicRangeProfiles a() {
        return this.f15199a;
    }

    @Override // s.b.a
    public Set<z> b() {
        return e(this.f15199a.getSupportedProfiles());
    }

    @Override // s.b.a
    public Set<z> c(z zVar) {
        Long d10 = d(zVar);
        boolean z9 = d10 != null;
        w0.h.b(z9, "DynamicRange is not supported: " + zVar);
        return e(this.f15199a.getProfileCaptureRequestConstraints(d10.longValue()));
    }
}
