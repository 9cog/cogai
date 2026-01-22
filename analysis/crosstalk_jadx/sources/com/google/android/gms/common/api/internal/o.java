package com.google.android.gms.common.api.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class o implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ int f6422e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ r f6423f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(r rVar, int i10) {
        this.f6423f = rVar;
        this.f6422e = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6423f.k(this.f6422e);
    }
}
