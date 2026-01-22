package r3;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class tc extends pc {

    /* renamed from: g  reason: collision with root package name */
    private final transient oc f14794g;

    /* renamed from: h  reason: collision with root package name */
    private final transient Object[] f14795h;

    /* renamed from: i  reason: collision with root package name */
    private final transient int f14796i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public tc(oc ocVar, Object[] objArr, int i10, int i11) {
        this.f14794g = ocVar;
        this.f14795h = objArr;
        this.f14796i = i11;
    }

    @Override // r3.la, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f14794g.get(key))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // r3.la
    public final int g(Object[] objArr, int i10) {
        return u().g(objArr, 0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return u().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f14796i;
    }

    @Override // r3.pc
    final mc v() {
        return new sc(this);
    }
}
