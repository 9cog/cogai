package r3;

import java.util.Set;
/* loaded from: classes.dex */
public abstract class pc extends la implements Set {

    /* renamed from: f  reason: collision with root package name */
    private transient mc f14654f;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    if (containsAll(set)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return b.a(this);
    }

    public final mc u() {
        mc mcVar = this.f14654f;
        if (mcVar == null) {
            mc v9 = v();
            this.f14654f = v9;
            return v9;
        }
        return mcVar;
    }

    mc v() {
        return mc.v(toArray());
    }
}
