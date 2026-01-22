package com.google.android.apps.miphone.aiai.common.superpacks.impl;

import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
/* compiled from: PG */
/* loaded from: classes.dex */
public class AiAiSuperpacksService extends epd {
    public nco a;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.iws
    public final ikf a() {
        return (ikf) this.a.a();
    }

    @Override // defpackage.iws, android.app.Service
    public final IBinder onBind(Intent intent) {
        ikf a = a();
        a.j("captions_v1", 419430400L);
        a.i("captions_v1", 2);
        a.h("captions_v1", new iko(200, 0));
        iko ikoVar = new iko(100, 0);
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/Superpacks", "setBaseGcPriority", 331, "Superpacks.java")).G("Setting base GC priority for %s to %s", "captions_v1", ikoVar);
        ips ipsVar = a.e;
        synchronized (ipsVar.b) {
            ipsVar.k.put("captions_v1", ikoVar);
        }
        a().i.a(this.d);
        this.b = new RemoteCallbackList();
        return this.c;
    }
}
