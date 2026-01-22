package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: iva  reason: default package */
/* loaded from: classes.dex */
public final class iva implements ivr {
    public static final int a = (int) TimeUnit.HOURS.toMillis(4);
    public static final int b = (int) TimeUnit.HOURS.toMillis(1);
    public static final ggp c = new ggp(TimeUnit.MINUTES.toMillis(5), new ihn() { // from class: iuy
        @Override // defpackage.ihn
        public final void a(Object obj) {
            int i = iva.a;
            ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/JobTaskScheduler", "<init>", 110, "JobTaskScheduler.java")).v("Buffered schedule call removed for %s", (imf) obj);
        }
    });
    private final iuw d;
    private final JobScheduler e;
    private final Context f;
    private final Class g;
    private final int h;
    private final int i;

    public iva(iuz iuzVar) {
        this.d = new iuw(iuzVar.f, iuzVar.g);
        JobScheduler jobScheduler = iuzVar.a;
        hgz.at(jobScheduler);
        this.e = jobScheduler;
        Context context = iuzVar.b;
        hgz.at(context);
        this.f = context;
        this.g = iuzVar.c;
        this.h = iuzVar.d;
        this.i = iuzVar.e;
    }

    @Override // defpackage.ivr
    public final void a(imh imhVar) {
        if (imhVar.b()) {
            return;
        }
        c.k(imhVar.a());
        this.e.cancel(this.d.a(imhVar.a(), 0));
        this.e.cancel(this.d.a(imhVar.a(), 1));
        this.e.cancel(this.d.a(imhVar.a(), 2));
    }

    @Override // defpackage.ivr
    public final void c(imh imhVar, int i) {
        if (!imhVar.b()) {
            imf a2 = imhVar.a();
            if (i == 0) {
                ggp ggpVar = c;
                if (!ggpVar.l(a2, new iux(this, a2))) {
                    ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/JobTaskScheduler", "schedule", 148, "JobTaskScheduler.java")).E("Dropped schedule call for %s (dropped so far: %d)", a2, ggpVar.j(a2));
                }
            } else {
                e(a2, i);
            }
            int i2 = 2;
            ikt iktVar = (ikt) a2;
            JobInfo.Builder requiresCharging = new JobInfo.Builder(this.d.a(a2, 2), new ComponentName(this.f, this.g)).setRequiresCharging(iktVar.b);
            if (true != iktVar.a) {
                i2 = 1;
            }
            JobInfo.Builder persisted = requiresCharging.setRequiredNetworkType(i2).setRequiresDeviceIdle(iktVar.c).setPersisted(true);
            persisted.setPeriodic(this.h, this.i);
            persisted.setRequiresBatteryNotLow(iktVar.d);
            if (this.e.schedule(persisted.build()) == 1) {
                return;
            }
            throw new ivb();
        }
        throw new UnsupportedOperationException("This scheduler does not support running in foreground");
    }

    @Override // defpackage.ivr
    public final boolean d(imh imhVar) {
        if (!imhVar.b()) {
            return true;
        }
        return false;
    }

    public final void e(imf imfVar, int i) {
        int i2;
        int i3;
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/JobTaskScheduler", "doScheduleOneOff", 227, "JobTaskScheduler.java")).E("Scheduling one-off job for %s with delay: %s", imfVar, i);
        if (i == 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        ikt iktVar = (ikt) imfVar;
        JobInfo.Builder requiresDeviceIdle = new JobInfo.Builder(this.d.a(imfVar, i2), new ComponentName(this.f, this.g)).setMinimumLatency(i * 1000).setRequiresCharging(iktVar.b).setRequiresDeviceIdle(iktVar.c);
        if (true != iktVar.a) {
            i3 = 1;
        } else {
            i3 = 2;
        }
        JobInfo.Builder persisted = requiresDeviceIdle.setRequiredNetworkType(i3).setPersisted(true);
        persisted.setRequiresBatteryNotLow(iktVar.d);
        if (this.e.schedule(persisted.build()) == 1) {
            ilh.a();
            img c2 = imh.c();
            c2.a = imfVar;
            c2.b(false);
            c2.a().toString();
            return;
        }
        throw new ivb();
    }

    @Override // defpackage.ivr
    public final /* synthetic */ void b(imh imhVar) {
    }
}
