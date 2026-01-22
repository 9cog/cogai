package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.apps.miphone.aiai.actions.service.ActionRankingDataTtlService;
import com.google.android.libraries.barhopper.Barcode;
import j$.time.Duration;
import java.util.Calendar;
import java.util.Map;
/* compiled from: PG */
/* renamed from: bmv  reason: default package */
/* loaded from: classes.dex */
public final class bmv implements bmd {
    private static final lph d;
    public final bmc a;
    public final bma b;
    public final bme c;
    private final Context e;
    private final okh f;
    private boolean g;
    private boolean h;
    private boolean i;

    static {
        lph lphVar = fmf.a;
        ogo.d(lphVar, "textClassifier(...)");
        d = lphVar;
    }

    public bmv(PackageManager packageManager, bmc bmcVar, bma bmaVar, bme bmeVar, Context context, okh okhVar) {
        ogo.e(packageManager, "packageManager");
        ogo.e(bmcVar, "appUsageStatsDataManager");
        ogo.e(bmaVar, "actionInvocationDataManager");
        ogo.e(bmeVar, "brellaDataManager");
        ogo.e(context, "context");
        this.a = bmcVar;
        this.b = bmaVar;
        this.c = bmeVar;
        this.e = context;
        this.f = okhVar;
    }

    @Override // defpackage.bmd
    public final synchronized void a() {
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        if (this.g) {
            ogl.s(this.f, null, null, new bmu(this, timeInMillis, null, 1, null), 3);
        }
        if (this.h) {
            ogl.s(this.f, null, null, new bmu(this, timeInMillis, null, 0), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(bku bkuVar, bku bkuVar2) {
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        ogo.e(bkuVar, "current");
        loq l = d.l();
        if (bkuVar2 != null) {
            str = bkuVar2.f;
        } else {
            str = "";
        }
        l.G("AppUsageStatsTracker - action ranking strategy config change detected, from %s to %s.", str, bkuVar.f);
        Map map = bkq.a;
        bkq n = wq.n(bkuVar.f);
        if (n != null) {
            switch (n.ordinal()) {
                case 1:
                case 2:
                case 3:
                case 4:
                case Barcode.PRODUCT /* 5 */:
                case Barcode.SMS /* 6 */:
                case Barcode.TEXT /* 7 */:
                    z = true;
                    break;
            }
            if (n != null) {
                switch (n.ordinal()) {
                    case 8:
                    case Barcode.WIFI /* 9 */:
                    case Barcode.GEO /* 10 */:
                    case Barcode.CALENDAR_EVENT /* 11 */:
                        z2 = true;
                        break;
                }
                z3 = bkuVar.d;
                if (!z && (this.a.c() || this.g)) {
                    ogl.s(this.f, null, null, new bmt(this, (oei) null, 1, (byte[]) null), 3);
                }
                if (!z2 && (this.b.c() || this.h)) {
                    ogl.s(this.f, null, null, new bmt(this, null, 0), 3);
                }
                if (!z3 && (this.c.a() || this.i)) {
                    ogl.s(this.f, null, null, new bmt(this, (oei) null, 2, (char[]) null), 3);
                }
                this.g = z;
                this.h = z2;
                this.i = z3;
                a();
                if (bkuVar2 == null) {
                    Context context = this.e;
                    Duration duration = ActionRankingDataTtlService.a;
                    ogo.e(context, "context");
                    ogo.e(duration, "jobInterval");
                    Object systemService = context.getSystemService("jobscheduler");
                    ogo.c(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
                    JobScheduler jobScheduler = (JobScheduler) systemService;
                    long millis = duration.toMillis();
                    JobInfo pendingJob = jobScheduler.getPendingJob(284347269);
                    if (pendingJob != null && pendingJob.getIntervalMillis() == millis) {
                        ((lpe) ActionRankingDataTtlService.b.f()).z("ActionRankingDataTtlService - Action ranking job is already scheduled [jobId=%d, interval=%s]", 284347269, duration);
                        return;
                    }
                    ((lpe) ActionRankingDataTtlService.b.f()).z("ActionRankingDataTtlService - Scheduling action ranking job [jobId=%d, interval=%s]", 284347269, duration);
                    if (jobScheduler.schedule(new JobInfo.Builder(284347269, new ComponentName(context, ActionRankingDataTtlService.class)).setPersisted(false).setRequiresCharging(true).setPeriodic(millis).build()) != 1) {
                        ((lpe) ActionRankingDataTtlService.b.h()).s("ActionRankingDataTtlService - scheduling job failed.");
                        return;
                    }
                    return;
                }
                return;
            }
            z2 = false;
            z3 = bkuVar.d;
            if (!z) {
                ogl.s(this.f, null, null, new bmt(this, (oei) null, 1, (byte[]) null), 3);
            }
            if (!z2) {
                ogl.s(this.f, null, null, new bmt(this, null, 0), 3);
            }
            if (!z3) {
                ogl.s(this.f, null, null, new bmt(this, (oei) null, 2, (char[]) null), 3);
            }
            this.g = z;
            this.h = z2;
            this.i = z3;
            a();
            if (bkuVar2 == null) {
            }
        }
        z = false;
        if (n != null) {
        }
        z2 = false;
        z3 = bkuVar.d;
        if (!z) {
        }
        if (!z2) {
        }
        if (!z3) {
        }
        this.g = z;
        this.h = z2;
        this.i = z3;
        a();
        if (bkuVar2 == null) {
        }
    }
}
