package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class s extends n {

    /* renamed from: g  reason: collision with root package name */
    private final transient m f6914g;

    /* renamed from: h  reason: collision with root package name */
    private final transient Object[] f6915h;

    /* renamed from: i  reason: collision with root package name */
    private final transient int f6916i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(m mVar, Object[] objArr, int i10, int i11) {
        this.f6914g = mVar;
        this.f6915h = objArr;
        this.f6916i = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.g, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f6914g.get(key))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.g
    public final int g(Object[] objArr, int i10) {
        return s().g(objArr, 0);
    }

    @Override // com.google.android.gms.internal.play_billing.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return s().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f6916i;
    }

    @Override // com.google.android.gms.internal.play_billing.g
    public final x u() {
        return s().listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.n
    final j x() {
        return new r(this);
    }
}
