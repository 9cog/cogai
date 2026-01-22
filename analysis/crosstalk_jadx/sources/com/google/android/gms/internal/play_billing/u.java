package com.google.android.gms.internal.play_billing;

import java.util.Objects;
/* loaded from: classes.dex */
final class u extends j {

    /* renamed from: h  reason: collision with root package name */
    private final transient Object[] f6938h;

    /* renamed from: i  reason: collision with root package name */
    private final transient int f6939i;

    /* renamed from: j  reason: collision with root package name */
    private final transient int f6940j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(Object[] objArr, int i10, int i11) {
        this.f6938h = objArr;
        this.f6939i = i10;
        this.f6940j = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        b.a(i10, this.f6940j, "index");
        Object obj = this.f6938h[i10 + i10 + this.f6939i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6940j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.g
    public final boolean v() {
        return true;
    }
}
