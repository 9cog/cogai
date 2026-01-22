package com.google.android.apps.miphone.aiai.echo.initializer;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.LauncherApps;
import android.os.Build;
import android.os.UserManager;
import com.google.android.apps.miphone.aiai.echo.scheduler.EchoJobService;
import java.util.Map;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class EchoInitializer implements bnt {
    public final ikf a;
    private final Context b;
    private final faj c;
    private final fam d;
    private final okh e;
    private final UserManager f;
    private final hdy g;

    public EchoInitializer(Context context, faj fajVar, fam famVar, ikf ikfVar, okh okhVar, UserManager userManager, hdy hdyVar) {
        ogo.e(context, "context");
        ogo.e(fajVar, "echoBroadcastReceiver");
        ogo.e(famVar, "onPackageChangedListener");
        ogo.e(ikfVar, "superpacks");
        ogo.e(okhVar, "echoCoroutineScope");
        ogo.e(hdyVar, "configReader");
        this.b = context;
        this.c = fajVar;
        this.d = famVar;
        this.a = ikfVar;
        this.e = okhVar;
        this.f = userManager;
        this.g = hdyVar;
    }

    @Override // defpackage.bnt
    public final void k() {
        boolean z = ((exb) this.g.f()).a;
        boolean z2 = ((exb) this.g.f()).b;
        UserManager userManager = this.f;
        if (!userManager.isSystemUser()) {
            if (!userManager.isDemoUser()) {
                if (!userManager.isManagedProfile()) {
                    z = z2;
                } else {
                    return;
                }
            }
            if (!z) {
                return;
            }
        }
        Object systemService = this.b.getSystemService("launcherapps");
        ogo.c(systemService, "null cannot be cast to non-null type android.content.pm.LauncherApps");
        ((LauncherApps) systemService).registerCallback(this.d);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.MANAGED_PROFILE_AVAILABLE");
        IntentFilter intentFilter2 = new IntentFilter("android.intent.action.MANAGED_PROFILE_UNAVAILABLE");
        IntentFilter intentFilter3 = new IntentFilter("android.intent.action.MANAGED_PROFILE_REMOVED");
        this.b.registerReceiver(this.c, intentFilter);
        this.b.registerReceiver(this.c, intentFilter2);
        this.b.registerReceiver(this.c, intentFilter3);
        if (Build.VERSION.SDK_INT >= 35) {
            this.b.registerReceiver(this.c, new IntentFilter("android.intent.action.PROFILE_AVAILABLE"), 4);
            this.b.registerReceiver(this.c, new IntentFilter("android.intent.action.PROFILE_UNAVAILABLE"), 4);
        }
        IntentFilter intentFilter4 = new IntentFilter("android.intent.action.SCREEN_ON");
        IntentFilter intentFilter5 = new IntentFilter("android.intent.action.SCREEN_OFF");
        this.b.registerReceiver(this.c, intentFilter4);
        this.b.registerReceiver(this.c, intentFilter5);
        IntentFilter intentFilter6 = new IntentFilter("android.intent.action.HEADSET_PLUG");
        intentFilter6.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter6.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        this.b.registerReceiver(this.c, intentFilter6);
        IntentFilter intentFilter7 = new IntentFilter("android.net.wifi.STATE_CHANGE");
        IntentFilter intentFilter8 = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        this.b.registerReceiver(this.c, intentFilter7);
        this.b.registerReceiver(this.c, intentFilter8);
        this.b.registerReceiver(this.c, new IntentFilter("android.intent.action.LOCALE_CHANGED"));
        Context context = this.b;
        fha fhaVar = EchoJobService.a;
        ogo.e(context, "context");
        EchoJobService.b.l().s("EchoJobService Scheduling Job for Echo");
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler == null) {
            EchoJobService.b.l().s("EchoJobService no jobs to schedule.");
        } else {
            for (Map.Entry entry : EchoJobService.c.entrySet()) {
                int intValue = ((Number) entry.getKey()).intValue();
                ohp ohpVar = (ohp) entry.getValue();
                if (jobScheduler.getPendingJob(intValue) != null) {
                    EchoJobService.b.l().t("EchoJobService already pending storage job %d.", intValue);
                } else {
                    int schedule = jobScheduler.schedule((JobInfo) ((oft) ohpVar).a(context));
                    if (schedule != 1) {
                        EchoJobService.b.l().x("EchoJobService unable to schedule the job %d with result %d", intValue, schedule);
                    } else {
                        EchoJobService.b.l().t("EchoJobService scheduled job %d.", intValue);
                    }
                }
            }
        }
        ogl.s(this.e, null, null, new fak(this, null), 3);
    }
}
