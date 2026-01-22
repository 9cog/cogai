package q3;

import java.util.Set;
/* loaded from: classes.dex */
public abstract class n1 extends f1 implements Set {

    /* renamed from: f  reason: collision with root package name */
    private transient k1 f13326f;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return g2.b(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return g2.a(this);
    }

    public final k1 v() {
        k1 k1Var = this.f13326f;
        if (k1Var == null) {
            k1 w9 = w();
            this.f13326f = w9;
            return w9;
        }
        return k1Var;
    }

    k1 w() {
        Object[] array = toArray();
        int i10 = k1.f13213g;
        return k1.w(array, array.length);
    }
}
