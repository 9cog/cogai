package q3;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class b2 extends n1 {

    /* renamed from: g  reason: collision with root package name */
    private final transient m1 f12849g;

    /* renamed from: h  reason: collision with root package name */
    private final transient Object[] f12850h;

    /* renamed from: i  reason: collision with root package name */
    private final transient int f12851i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b2(m1 m1Var, Object[] objArr, int i10, int i11) {
        this.f12849g = m1Var;
        this.f12850h = objArr;
        this.f12851i = i11;
    }

    @Override // q3.f1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f12849g.get(key))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // q3.f1
    public final int g(Object[] objArr, int i10) {
        return v().g(objArr, i10);
    }

    @Override // q3.f1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return v().listIterator(0);
    }

    @Override // q3.f1
    public final i2 s() {
        return v().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f12851i;
    }

    @Override // q3.n1
    final k1 w() {
        return new a2(this);
    }
}
