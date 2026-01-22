package com.google.android.gms.internal.play_billing;

import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class q extends j {

    /* renamed from: j  reason: collision with root package name */
    static final j f6895j = new q(new Object[0], 0);

    /* renamed from: h  reason: collision with root package name */
    final transient Object[] f6896h;

    /* renamed from: i  reason: collision with root package name */
    private final transient int f6897i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(Object[] objArr, int i10) {
        this.f6896h = objArr;
        this.f6897i = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.j, com.google.android.gms.internal.play_billing.g
    final int g(Object[] objArr, int i10) {
        System.arraycopy(this.f6896h, 0, objArr, 0, this.f6897i);
        return this.f6897i;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        b.a(i10, this.f6897i, "index");
        Object obj = this.f6896h[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.g
    final int m() {
        return this.f6897i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.g
    public final int o() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6897i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.g
    public final boolean v() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.g
    public final Object[] w() {
        return this.f6896h;
    }
}
