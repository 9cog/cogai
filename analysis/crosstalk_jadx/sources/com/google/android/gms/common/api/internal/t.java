package com.google.android.gms.common.api.internal;

import android.util.Log;
import java.util.Map;
import z2.a;
/* loaded from: classes.dex */
final class t implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ y2.a f6441e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ u f6442f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(u uVar, y2.a aVar) {
        this.f6442f = uVar;
        this.f6441e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map map;
        a3.b bVar;
        a.f fVar;
        a.f fVar2;
        a.f fVar3;
        a.f fVar4;
        u uVar = this.f6442f;
        map = uVar.f6448f.f6361j;
        bVar = uVar.f6444b;
        r rVar = (r) map.get(bVar);
        if (rVar == null) {
            return;
        }
        if (!this.f6441e.f()) {
            rVar.I(this.f6441e, null);
            return;
        }
        this.f6442f.f6447e = true;
        fVar = this.f6442f.f6443a;
        if (fVar.o()) {
            this.f6442f.i();
            return;
        }
        try {
            u uVar2 = this.f6442f;
            fVar3 = uVar2.f6443a;
            fVar4 = uVar2.f6443a;
            fVar3.i(null, fVar4.a());
        } catch (SecurityException e10) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e10);
            fVar2 = this.f6442f.f6443a;
            fVar2.b("Failed to get service from broker.");
            rVar.I(new y2.a(10), null);
        }
    }
}
