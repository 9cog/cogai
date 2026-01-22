package com.google.android.apps.miphone.aiai.captions;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.IBinder;
import com.google.android.apps.miphone.aiai.captions.CaptionsOnboardingService;
/* compiled from: PG */
/* loaded from: classes.dex */
public class CaptionsOnboardingService extends ccq implements cos {
    public static final lph a = flc.a;
    public eqg b;
    public cot c;
    public dla d;

    @Override // defpackage.cos
    public final void a(boolean z) {
        if (!this.c.e()) {
            stopSelf();
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        dkz dkzVar = this.d.c;
        dkzVar.b.setOnDismissListener(null);
        dkzVar.b.dismiss();
        dkzVar.a();
    }

    @Override // defpackage.ccq, android.app.Service
    public final void onCreate() {
        super.onCreate();
        eqg eqgVar = this.b;
        eqgVar.a("CaptionsOnboardingService", "onCreate");
        eqgVar.h(new ccm(this, 1));
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        eqg eqgVar = this.b;
        eqgVar.a("CaptionsOnboardingService", "onDestroy");
        eqgVar.h(new ccm(this, 0));
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        eqg eqgVar = this.b;
        eqgVar.a("CaptionsOnboardingService", "onStartCommand");
        ofi ofiVar = new ofi() { // from class: ccn
            @Override // defpackage.ofi
            public final Object a() {
                dla dlaVar = CaptionsOnboardingService.this.d;
                dlaVar.c = new dkz(dlaVar.a.b(0), dlaVar.b);
                dlaVar.d.d(dlaVar.c, 1);
                return 2;
            }
        };
        ogo.e(eqgVar, "<this>");
        eqgVar.e();
        try {
            Object a2 = ofiVar.a();
            eqgVar.b();
            ((Integer) a2).intValue();
            return 2;
        } catch (Throwable th) {
            eqgVar.b();
            throw th;
        }
    }

    public final void onTimeout(int i) {
        ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/captions/CaptionsOnboardingService", "onTimeout", 208, "CaptionsOnboardingService.java")).s("Timeout, need to stop service!");
        stopSelf();
    }
}
