package com.google.android.apps.miphone.aiai.captions;

import android.content.Intent;
import android.os.IBinder;
/* compiled from: PG */
/* loaded from: classes.dex */
public class SystemCaptionsManagerService extends ccs {
    private static final lph a = flc.a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/SystemCaptionsManagerService", "onBind", 92, "SystemCaptionsManagerService.java")).s("SystemCaptionsManagerService::onBind()");
        return null;
    }

    @Override // defpackage.ccs, android.app.Service
    public final void onCreate() {
        super.onCreate();
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/SystemCaptionsManagerService", "onCreate", 81, "SystemCaptionsManagerService.java")).s("SystemCaptionsManagerService::onCreate()");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/SystemCaptionsManagerService", "onDestroy", 87, "SystemCaptionsManagerService.java")).s("SystemCaptionsManagerService::onDestroy()");
    }
}
