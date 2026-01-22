package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
/* loaded from: classes.dex */
final class t extends n {

    /* renamed from: g  reason: collision with root package name */
    private final transient m f6928g;

    /* renamed from: h  reason: collision with root package name */
    private final transient j f6929h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(m mVar, j jVar) {
        this.f6928g = mVar;
        this.f6929h = jVar;
    }

    @Override // com.google.android.gms.internal.play_billing.g, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f6928g.get(obj) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.g
    public final int g(Object[] objArr, int i10) {
        return this.f6929h.g(objArr, 0);
    }

    @Override // com.google.android.gms.internal.play_billing.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return this.f6929h.listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.n, com.google.android.gms.internal.play_billing.g
    public final j s() {
        return this.f6929h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f6928g.size();
    }

    @Override // com.google.android.gms.internal.play_billing.g
    public final x u() {
        return this.f6929h.listIterator(0);
    }
}
