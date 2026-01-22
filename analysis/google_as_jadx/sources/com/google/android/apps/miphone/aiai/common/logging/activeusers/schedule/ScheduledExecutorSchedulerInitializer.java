package com.google.android.apps.miphone.aiai.common.logging.activeusers.schedule;

import android.app.job.JobScheduler;
import android.content.Context;
import android.os.UserManager;
import com.google.android.apps.miphone.aiai.common.logging.activeusers.schedule.ScheduledExecutorSchedulerInitializer;
/* compiled from: PG */
/* loaded from: classes.dex */
public class ScheduledExecutorSchedulerInitializer implements bnt {
    private static final lph a = fmc.a;
    private final Context b;
    private final ehs c;
    private final hdy d;
    private final UserManager e;

    public ScheduledExecutorSchedulerInitializer(Context context, ehs ehsVar, hdy hdyVar) {
        this.b = context;
        this.c = ehsVar;
        this.d = hdyVar;
        this.e = (UserManager) context.getSystemService("user");
    }

    public static boolean c(egu eguVar) {
        if (eguVar.b && eguVar.c) {
            return true;
        }
        return false;
    }

    public final void b() {
        if (c((egu) this.d.f())) {
            JobScheduler jobScheduler = (JobScheduler) this.b.getSystemService("jobscheduler");
            if (jobScheduler != null && jobScheduler.getPendingJob(312120540) != null) {
                ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/common/logging/activeusers/schedule/ScheduledExecutorSchedulerInitializer", "cancelJobSchedulerIfRunning", 70, "ScheduledExecutorSchedulerInitializer.java")).s("JobScheduler already running... now cancelling.");
                jobScheduler.cancel(312120540);
            }
            this.c.b();
            return;
        }
        this.c.a();
    }

    @Override // defpackage.bnt
    public final void k() {
        if (!this.e.isSystemUser()) {
            return;
        }
        this.d.g(new hel() { // from class: eht
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                if (ScheduledExecutorSchedulerInitializer.c((egu) obj) != ScheduledExecutorSchedulerInitializer.c((egu) obj2)) {
                    ScheduledExecutorSchedulerInitializer.this.b();
                }
            }
        });
        b();
    }
}
