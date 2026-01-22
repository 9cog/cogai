package p3;

import java.util.Set;
/* loaded from: classes.dex */
public abstract class r extends k implements Set {

    /* renamed from: f  reason: collision with root package name */
    private transient n f12570f;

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
        return z.a(this);
    }

    public final n u() {
        n nVar = this.f12570f;
        if (nVar == null) {
            n v9 = v();
            this.f12570f = v9;
            return v9;
        }
        return nVar;
    }

    n v() {
        Object[] array = toArray();
        int i10 = n.f12546g;
        return n.v(array, array.length);
    }
}
