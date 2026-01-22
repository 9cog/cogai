package q3;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;
/* loaded from: classes.dex */
abstract class u1 extends AbstractMap {

    /* renamed from: e  reason: collision with root package name */
    private transient Set f13693e;

    /* renamed from: f  reason: collision with root package name */
    private transient Collection f13694f;

    abstract Set a();

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f13693e;
        if (set == null) {
            Set a10 = a();
            this.f13693e = a10;
            return a10;
        }
        return set;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.f13694f;
        if (collection == null) {
            t1 t1Var = new t1(this);
            this.f13694f = t1Var;
            return t1Var;
        }
        return collection;
    }
}
