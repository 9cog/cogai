package com.google.frameworks.client.data.android.server.aiai;

import android.content.Intent;
import android.os.IBinder;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class MainProcessEndpointService extends mcd {
    public mbx a;
    public nkv b;

    @Override // defpackage.abe, android.app.Service
    public final IBinder onBind(Intent intent) {
        super.onBind(intent);
        IBinder iBinder = this.a.d.a;
        hgz.at(iBinder);
        return iBinder;
    }

    @Override // defpackage.mcd, defpackage.abe, android.app.Service
    public final void onCreate() {
        super.onCreate();
        HashMap hashMap = new HashMap();
        mbx mbxVar = this.a;
        par parVar = new par(lgy.h(hashMap));
        nkv nkvVar = this.b;
        hud.a();
        nks nksVar = new nks(nko.b(mbxVar.a), mbxVar.d);
        nlg nlgVar = nksVar.b;
        nlgVar.e = parVar;
        a.x(nkvVar, "inboundParcelablePolicy");
        nlgVar.f = nkvVar;
        nksVar.b(mbxVar.b);
        ScheduledExecutorService scheduledExecutorService = mbxVar.b;
        nlg nlgVar2 = nksVar.b;
        a.x(scheduledExecutorService, "scheduledExecutorService");
        nlgVar2.d = new nqu(scheduledExecutorService);
        nksVar.c(mbxVar.c);
        ngx ngxVar = new ngx();
        nxd nxdVar = nksVar.a;
        nxdVar.j = ngxVar;
        nxdVar.k = ngg.a();
        nju a = nksVar.a();
        try {
            ((nxa) a).e();
            nxl.p(mbxVar.a.J(), a);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to start Server for Endpoint Service ".concat(String.valueOf(String.valueOf(mbxVar.a.getClass()))), e);
        }
    }
}
