package com.google.android.apps.miphone.aiai.captions.tulip.audiosource.impl;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.telecom.Call;
import java.util.HashSet;
import java.util.Set;
/* compiled from: PG */
/* loaded from: classes.dex */
public class CIS extends ddo {
    public static final lph a = flc.a;
    public String c;
    public Context f;
    public ddp g;
    public eqg h;
    public final ddl b = new ddl(this);
    public final Set d = new HashSet();
    public final Set e = new HashSet();

    public CIS() {
        lph lphVar = ddm.a;
    }

    @Override // android.telecom.InCallService, android.app.Service
    public final IBinder onBind(Intent intent) {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS", "onBind", 122, "CIS.java")).s("CaptionsInCallService.onBind()");
        return super.onBind(intent);
    }

    @Override // android.telecom.InCallService
    public final void onCallAdded(Call call) {
        eqg eqgVar = this.h;
        eqgVar.a("CIS", "onCallAdded");
        eqgVar.h(new ddj(this, call, 0));
    }

    @Override // android.telecom.InCallService
    public final void onCallRemoved(Call call) {
        eqg eqgVar = this.h;
        eqgVar.a("CIS", "onCallRemoved");
        eqgVar.h(new ddj(this, call, 1));
    }

    @Override // defpackage.ddo, android.app.Service
    public final void onCreate() {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS", "onCreate", 110, "CIS.java")).s("CaptionsInCallService.onCreate()");
        super.onCreate();
        eqg eqgVar = this.h;
        eqgVar.a("CIS", "onCreate");
        eqgVar.h(new ddk(this, 0));
    }

    @Override // android.app.Service
    public final void onDestroy() {
        eqg eqgVar = this.h;
        eqgVar.a("CIS", "onDestroy");
        eqgVar.h(new ddk(this, 1));
        super.onDestroy();
    }
}
