package com.google.android.gms.internal.play_billing;

import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class i extends j {

    /* renamed from: h  reason: collision with root package name */
    final transient int f6819h;

    /* renamed from: i  reason: collision with root package name */
    final transient int f6820i;

    /* renamed from: j  reason: collision with root package name */
    final /* synthetic */ j f6821j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(j jVar, int i10, int i11) {
        this.f6821j = jVar;
        this.f6819h = i10;
        this.f6820i = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        b.a(i10, this.f6820i, "index");
        return this.f6821j.get(i10 + this.f6819h);
    }

    @Override // com.google.android.gms.internal.play_billing.g
    final int m() {
        return this.f6821j.o() + this.f6819h + this.f6820i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.g
    public final int o() {
        return this.f6821j.o() + this.f6819h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6820i;
    }

    @Override // com.google.android.gms.internal.play_billing.j, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.g
    public final boolean v() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.g
    public final Object[] w() {
        return this.f6821j.w();
    }

    @Override // com.google.android.gms.internal.play_billing.j
    public final j x(int i10, int i11) {
        b.d(i10, i11, this.f6820i);
        int i12 = this.f6819h;
        return this.f6821j.subList(i10 + i12, i11 + i12);
    }
}
