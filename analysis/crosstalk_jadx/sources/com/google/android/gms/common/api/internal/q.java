package com.google.android.gms.common.api.internal;

import android.os.Handler;
import b3.c;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class q implements c.e {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ r f6425a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(r rVar) {
        this.f6425a = rVar;
    }

    @Override // b3.c.e
    public final void a() {
        Handler handler;
        handler = this.f6425a.f6438r.f6365n;
        handler.post(new p(this));
    }
}
