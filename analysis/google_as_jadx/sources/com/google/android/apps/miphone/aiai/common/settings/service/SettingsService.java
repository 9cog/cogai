package com.google.android.apps.miphone.aiai.common.settings.service;

import android.content.Intent;
import android.os.IBinder;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class SettingsService extends ele implements okh {
    public nco a;
    private final /* synthetic */ okh b;

    public SettingsService() {
        oms omsVar = efh.a;
        this.b = ogy.U(efh.i);
    }

    @Override // defpackage.okh
    public final oeo bJ() {
        return ((oqt) this.b).a;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        ogo.e(intent, "intent");
        nco ncoVar = this.a;
        if (ncoVar == null) {
            ogo.h("settingsServiceStub");
            ncoVar = null;
        }
        elp elpVar = (elp) ncoVar.a();
        elpVar.a = this;
        return elpVar;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        ogy.V(this, null);
    }
}
