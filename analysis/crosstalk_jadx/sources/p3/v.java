package p3;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class v extends r {

    /* renamed from: g  reason: collision with root package name */
    private final transient q f12580g;

    /* renamed from: h  reason: collision with root package name */
    private final transient Object[] f12581h;

    /* renamed from: i  reason: collision with root package name */
    private final transient int f12582i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(q qVar, Object[] objArr, int i10, int i11) {
        this.f12580g = qVar;
        this.f12581h = objArr;
        this.f12582i = i11;
    }

    @Override // p3.k, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f12580g.get(key))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p3.k
    public final int g(Object[] objArr, int i10) {
        return u().g(objArr, 0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return u().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f12582i;
    }

    @Override // p3.r
    final n v() {
        return new u(this);
    }
}
