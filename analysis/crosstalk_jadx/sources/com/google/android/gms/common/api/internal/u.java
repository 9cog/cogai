package com.google.android.gms.common.api.internal;

import android.os.Handler;
import android.util.Log;
import b3.c;
import java.util.Map;
import java.util.Set;
import z2.a;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class u implements c.InterfaceC0076c, a3.b0 {

    /* renamed from: a  reason: collision with root package name */
    private final a.f f6443a;

    /* renamed from: b  reason: collision with root package name */
    private final a3.b f6444b;

    /* renamed from: c  reason: collision with root package name */
    private b3.k f6445c = null;

    /* renamed from: d  reason: collision with root package name */
    private Set f6446d = null;

    /* renamed from: e  reason: collision with root package name */
    private boolean f6447e = false;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ b f6448f;

    public u(b bVar, a.f fVar, a3.b bVar2) {
        this.f6448f = bVar;
        this.f6443a = fVar;
        this.f6444b = bVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        b3.k kVar;
        if (!this.f6447e || (kVar = this.f6445c) == null) {
            return;
        }
        this.f6443a.i(kVar, this.f6446d);
    }

    @Override // a3.b0
    public final void a(b3.k kVar, Set set) {
        if (kVar == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            d(new y2.a(4));
            return;
        }
        this.f6445c = kVar;
        this.f6446d = set;
        i();
    }

    @Override // b3.c.InterfaceC0076c
    public final void b(y2.a aVar) {
        Handler handler;
        handler = this.f6448f.f6365n;
        handler.post(new t(this, aVar));
    }

    @Override // a3.b0
    public final void c(int i10) {
        Map map;
        boolean z9;
        map = this.f6448f.f6361j;
        r rVar = (r) map.get(this.f6444b);
        if (rVar != null) {
            z9 = rVar.f6434n;
            if (z9) {
                rVar.J(new y2.a(17));
            } else {
                rVar.j(i10);
            }
        }
    }

    @Override // a3.b0
    public final void d(y2.a aVar) {
        Map map;
        map = this.f6448f.f6361j;
        r rVar = (r) map.get(this.f6444b);
        if (rVar != null) {
            rVar.J(aVar);
        }
    }
}
