package k5;

import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class m extends j {

    /* renamed from: e  reason: collision with root package name */
    private final m5.h<String, j> f11211e = new m5.h<>(false);

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof m) && ((m) obj).f11211e.equals(this.f11211e));
    }

    public int hashCode() {
        return this.f11211e.hashCode();
    }

    public void x(String str, j jVar) {
        m5.h<String, j> hVar = this.f11211e;
        if (jVar == null) {
            jVar = l.f11210e;
        }
        hVar.put(str, jVar);
    }

    public Set<Map.Entry<String, j>> y() {
        return this.f11211e.entrySet();
    }
}
