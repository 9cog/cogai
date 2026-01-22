package r3;

import java.util.Iterator;
/* loaded from: classes.dex */
final class uc extends pc {

    /* renamed from: g  reason: collision with root package name */
    private final transient oc f14827g;

    /* renamed from: h  reason: collision with root package name */
    private final transient mc f14828h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public uc(oc ocVar, mc mcVar) {
        this.f14827g = ocVar;
        this.f14828h = mcVar;
    }

    @Override // r3.la, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f14827g.get(obj) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // r3.la
    public final int g(Object[] objArr, int i10) {
        return this.f14828h.g(objArr, 0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f14828h.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f14827g.size();
    }
}
