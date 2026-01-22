package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Objects;
/* loaded from: classes.dex */
final class r extends j {

    /* renamed from: h  reason: collision with root package name */
    final /* synthetic */ s f6904h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(s sVar) {
        this.f6904h = sVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        int i11;
        Object[] objArr;
        Object[] objArr2;
        i11 = this.f6904h.f6916i;
        b.a(i10, i11, "index");
        objArr = this.f6904h.f6915h;
        int i12 = i10 + i10;
        Object obj = objArr[i12];
        Objects.requireNonNull(obj);
        objArr2 = this.f6904h.f6915h;
        Object obj2 = objArr2[i12 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i10;
        i10 = this.f6904h.f6916i;
        return i10;
    }

    @Override // com.google.android.gms.internal.play_billing.g
    public final boolean v() {
        return true;
    }
}
