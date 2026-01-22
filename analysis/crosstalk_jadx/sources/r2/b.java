package r2;

import java.util.Map;
import r2.f;
/* loaded from: classes.dex */
final class b extends f {

    /* renamed from: a  reason: collision with root package name */
    private final u2.a f14108a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<i2.d, f.b> f14109b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(u2.a aVar, Map<i2.d, f.b> map) {
        if (aVar == null) {
            throw new NullPointerException("Null clock");
        }
        this.f14108a = aVar;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f14109b = map;
    }

    @Override // r2.f
    u2.a e() {
        return this.f14108a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            return this.f14108a.equals(fVar.e()) && this.f14109b.equals(fVar.h());
        }
        return false;
    }

    @Override // r2.f
    Map<i2.d, f.b> h() {
        return this.f14109b;
    }

    public int hashCode() {
        return ((this.f14108a.hashCode() ^ 1000003) * 1000003) ^ this.f14109b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f14108a + ", values=" + this.f14109b + "}";
    }
}
