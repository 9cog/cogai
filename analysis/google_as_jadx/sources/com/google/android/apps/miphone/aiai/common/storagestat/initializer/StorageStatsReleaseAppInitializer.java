package com.google.android.apps.miphone.aiai.common.storagestat.initializer;

import android.content.Context;
import com.google.android.apps.miphone.aiai.common.storagestat.initializer.StorageStatsReleaseAppInitializer;
import com.google.android.apps.miphone.aiai.common.storagestat.worker.StorageStatsReportWorker;
import j$.time.Duration;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class StorageStatsReleaseAppInitializer implements bnt {
    private static final lph b;
    public final Context a;
    private final hdy c;

    static {
        lph lphVar = fmd.a;
        ogo.d(lphVar, "storageStats(...)");
        b = lphVar;
    }

    public StorageStatsReleaseAppInitializer(Context context, hdy hdyVar) {
        ogo.e(context, "context");
        ogo.e(hdyVar, "configReader");
        this.a = context;
        this.c = hdyVar;
    }

    public static final void b(Context context, long j, boolean z) {
        try {
            ((lpe) b.f()).I("Register storage stats worker:\nEnable: %s\nRepeat every: %s minutes", z, j);
            if (z) {
                Duration ofMinutes = Duration.ofMinutes(j);
                ogo.d(ofMinutes, "ofMinutes(...)");
                int i = StorageStatsReportWorker.f;
                ogo.e(context, "context");
                ogo.e(ofMinutes, "repeatDuration");
                aqe aqeVar = new aqe(StorageStatsReportWorker.class, ofMinutes);
                ogo.e(ofMinutes, "duration");
                aqeVar.b.g = wo.v(ofMinutes);
                if (Long.MAX_VALUE - System.currentTimeMillis() > aqeVar.b.g) {
                    aqeVar.c(new aow(apu.NOT_REQUIRED, true, true));
                    aqeVar.b("StorageStatsReportWorker");
                    aaw.c(context).b("StorageStatsReportWorker", 3, aqeVar.d());
                    return;
                }
                throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
            }
            int i2 = StorageStatsReportWorker.f;
            ogo.e(context, "context");
            aaw.c(context).a("StorageStatsReportWorker");
        } catch (Exception e) {
            ((lpe) ((lpe) b.h()).i(e)).I("Fail to register storage stats worker:\nEnable: %s\nRepeat every: %s minutes", z, j);
        }
    }

    @Override // defpackage.bnt
    public final void k() {
        b(this.a, ((ent) this.c.f()).c, ((ent) this.c.f()).a);
        this.c.g(new hel() { // from class: enx
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                ent entVar = (ent) obj;
                boolean z = entVar.a;
                ent entVar2 = (ent) obj2;
                if (z == entVar2.a && entVar.c == entVar2.c) {
                    return;
                }
                StorageStatsReleaseAppInitializer storageStatsReleaseAppInitializer = StorageStatsReleaseAppInitializer.this;
                StorageStatsReleaseAppInitializer.b(storageStatsReleaseAppInitializer.a, entVar.c, z);
            }
        });
    }
}
