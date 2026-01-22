package com.google.android.apps.miphone.aiai.common.settings.service;

import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* loaded from: classes.dex */
public class ClearDataService extends eld {
    public static final lph a = fly.a;
    public nco b;
    public eqg c;
    public Executor d;
    private final elj e = new elj(this);

    public static final void d(int i, boolean z, elh elhVar) {
        try {
            elhVar.e(i, z);
        } catch (RemoteException e) {
            ((lpe) ((lpe) ((lpe) a.h()).i(e)).j("com/google/android/apps/miphone/aiai/common/settings/service/ClearDataService", "reportResult", (char) 131, "ClearDataService.java")).s("Could not report clear data result to supplied callback");
        }
    }

    public final void a(man manVar, int i, elh elhVar) {
        mgb.Q(manVar, new elc(i, elhVar), this.d);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.e;
    }
}
