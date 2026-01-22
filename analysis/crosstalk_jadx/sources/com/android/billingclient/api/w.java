package com.android.billingclient.api;

import java.util.concurrent.Callable;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class w implements Callable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f6202a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ c2.m f6203b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ e f6204c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(e eVar, String str, c2.m mVar) {
        this.f6202a = str;
        this.f6203b = mVar;
        this.f6204c = eVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        f0 h02 = e.h0(this.f6204c, this.f6202a);
        this.f6203b.a(h02.a(), h02.b());
        return null;
    }
}
