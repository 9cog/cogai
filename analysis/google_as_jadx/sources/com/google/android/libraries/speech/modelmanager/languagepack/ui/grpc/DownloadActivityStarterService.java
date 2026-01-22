package com.google.android.libraries.speech.modelmanager.languagepack.ui.grpc;

import android.content.Intent;
import android.os.IBinder;
import java.util.HashMap;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class DownloadActivityStarterService extends jrr {
    public jrq a;
    private final nkt b = new nkt();

    @Override // defpackage.abe, android.app.Service
    public final IBinder onBind(Intent intent) {
        super.onBind(intent);
        IBinder iBinder = this.b.a;
        hgz.at(iBinder);
        return iBinder;
    }

    @Override // defpackage.jrr, defpackage.abe, android.app.Service
    public final void onCreate() {
        super.onCreate();
        nks nksVar = new nks(nko.b(this), this.b);
        nxd nxdVar = nksVar.a;
        jrq jrqVar = this.a;
        a.x(jrqVar, "bindableService");
        par q = jro.q(jrqVar);
        ((HashMap) nxdVar.r.a).put(((njz) q.b).a, q);
        new mbv(nksVar.a(), this.b, this).a();
    }
}
