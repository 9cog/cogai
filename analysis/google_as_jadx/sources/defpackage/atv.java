package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: atv  reason: default package */
/* loaded from: classes.dex */
public final class atv implements arj {
    public static final /* synthetic */ int a = 0;
    private static final String b = apt.a("SystemJobScheduler");
    private final Context c;
    private final JobScheduler d;
    private final atu e;
    private final WorkDatabase f;
    private final aot g;

    public atv(Context context, WorkDatabase workDatabase, aot aotVar) {
        JobScheduler a2 = att.a(context);
        atu atuVar = new atu(context);
        this.c = context;
        this.d = a2;
        this.e = atuVar;
        this.f = workDatabase;
        this.g = aotVar;
    }

    public static awe a(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras != null) {
            try {
                if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                    return new awe(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
                }
                return null;
            } catch (NullPointerException unused) {
                return null;
            }
        }
        return null;
    }

    public static List e(Context context, JobScheduler jobScheduler) {
        List<JobInfo> b2 = att.b(jobScheduler);
        if (b2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(b2.size());
        ComponentName componentName = new ComponentName(context, SystemJobService.class);
        for (JobInfo jobInfo : b2) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static void f(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable th) {
            apt.b();
            Log.e(b, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i)), th);
        }
    }

    @Override // defpackage.arj
    public final void b(String str) {
        ArrayList<Integer> arrayList;
        List<JobInfo> e = e(this.c, this.d);
        if (e == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            for (JobInfo jobInfo : e) {
                awe a2 = a(jobInfo);
                if (a2 != null && str.equals(a2.a)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            for (Integer num : arrayList) {
                f(this.d, num.intValue());
            }
            avz B = this.f.B();
            awd awdVar = (awd) B;
            awdVar.a.o();
            akg d = awdVar.c.d();
            d.g(1, str);
            try {
                ((awd) B).a.p();
                d.a();
                ((awd) B).a.s();
                ((awd) B).a.q();
            } finally {
                awdVar.c.f(d);
            }
        }
    }

    @Override // defpackage.arj
    public final void c(awp... awpVarArr) {
        int intValue;
        WorkDatabase workDatabase;
        final bdx bdxVar = new bdx(this.f, (byte[]) null);
        for (awp awpVar : awpVarArr) {
            this.f.p();
            try {
                awp b2 = this.f.E().b(awpVar.a);
                if (b2 == null) {
                    apt.b();
                    Log.w(b, "Skipping scheduling " + awpVar.a + " because it's no longer in the DB");
                    this.f.s();
                    workDatabase = this.f;
                } else if (b2.b != aqg.ENQUEUED) {
                    apt.b();
                    Log.w(b, "Skipping scheduling " + awpVar.a + " because it is no longer enqueued");
                    this.f.s();
                    workDatabase = this.f;
                } else {
                    awe P = wn.P(awpVar);
                    avy h = ann.h(this.f.B(), P);
                    if (h != null) {
                        intValue = h.c;
                    } else {
                        final int i = this.g.e;
                        Object f = ((agp) bdxVar.a).f(new Callable() { // from class: axu
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                bdx bdxVar2 = bdx.this;
                                int s = wo.s((WorkDatabase) bdxVar2.a, "next_job_scheduler_id");
                                if (s < 0 || s > i) {
                                    wo.t((WorkDatabase) bdxVar2.a, "next_job_scheduler_id", 1);
                                    s = 0;
                                }
                                return Integer.valueOf(s);
                            }
                        });
                        ogo.d(f, "workDatabase.runInTransa…d\n            }\n        )");
                        intValue = ((Number) f).intValue();
                    }
                    if (h == null) {
                        this.f.B().a(ann.g(P, intValue));
                    }
                    g(awpVar, intValue);
                    this.f.s();
                    workDatabase = this.f;
                }
                workDatabase.q();
            } catch (Throwable th) {
                this.f.q();
                throw th;
            }
        }
    }

    @Override // defpackage.arj
    public final boolean d() {
        return true;
    }

    public final void g(awp awpVar, int i) {
        int i2;
        String str;
        int i3;
        String str2;
        String str3;
        int i4;
        aow aowVar = awpVar.j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", awpVar.a);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", awpVar.t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", awpVar.e());
        JobInfo.Builder extras = new JobInfo.Builder(i, this.e.a).setRequiresCharging(aowVar.d).setRequiresDeviceIdle(aowVar.e).setExtras(persistableBundle);
        NetworkRequest a2 = aowVar.a();
        int i5 = 0;
        if (a2 != null) {
            ogo.e(extras, "builder");
            extras.setRequiredNetwork(a2);
        } else {
            apu apuVar = aowVar.b;
            if (apuVar == apu.TEMPORARILY_UNMETERED) {
                extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
            } else {
                int ordinal = apuVar.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        i2 = 2;
                        if (ordinal != 2) {
                            i2 = 3;
                            if (ordinal != 3) {
                                i2 = 4;
                                if (ordinal != 4) {
                                    apt.b();
                                    Objects.toString(apuVar);
                                }
                            }
                        }
                    }
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                extras.setRequiredNetworkType(i2);
            }
        }
        if (!aowVar.e) {
            if (awpVar.l == aor.LINEAR) {
                i4 = 0;
            } else {
                i4 = 1;
            }
            extras.setBackoffCriteria(awpVar.m, i4);
        }
        long max = Math.max(awpVar.a() - System.currentTimeMillis(), 0L);
        int i6 = (max > 0L ? 1 : (max == 0L ? 0 : -1));
        if (i6 > 0) {
            extras.setMinimumLatency(max);
        } else if (!awpVar.q) {
            extras.setImportantWhileForeground(true);
        }
        if (aowVar.b()) {
            for (aov aovVar : aowVar.j) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(aovVar.a, aovVar.b ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(aowVar.h);
            extras.setTriggerContentMaxDelay(aowVar.i);
        }
        extras.setPersisted(false);
        extras.setRequiresBatteryNotLow(aowVar.f);
        extras.setRequiresStorageNotLow(aowVar.g);
        int i7 = awpVar.k;
        if (awpVar.q && i7 <= 0 && i6 <= 0) {
            extras.setExpedited(true);
        }
        if (Build.VERSION.SDK_INT >= 35 && (str3 = awpVar.x) != null) {
            extras.setTraceTag(str3);
        }
        JobInfo build = extras.build();
        apt.b();
        String str4 = awpVar.a;
        try {
            if (this.d.schedule(build) == 0) {
                apt.b();
                Log.w(b, "Unable to schedule work ID " + awpVar.a);
                if (awpVar.q && awpVar.r == aqd.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    awpVar.q = false;
                    String.format("Scheduling a non-expedited job (work ID %s)", awpVar.a);
                    apt.b();
                    g(awpVar, i);
                }
            }
        } catch (IllegalStateException e) {
            Context context = this.c;
            WorkDatabase workDatabase = this.f;
            int i8 = att.a;
            ogo.e(context, "context");
            ogo.e(workDatabase, "workDatabase");
            int size = workDatabase.E().d().size();
            JobScheduler a3 = att.a(context);
            List b2 = att.b(a3);
            if (b2 != null) {
                List e2 = e(context, a3);
                if (e2 != null) {
                    i3 = b2.size() - e2.size();
                } else {
                    i3 = 0;
                }
                String str5 = null;
                if (i3 == 0) {
                    str2 = null;
                } else {
                    str2 = i3 + " of which are not owned by WorkManager";
                }
                Object systemService = context.getSystemService("jobscheduler");
                ogo.c(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
                List e3 = e(context, (JobScheduler) systemService);
                if (e3 != null) {
                    i5 = e3.size();
                }
                if (i5 != 0) {
                    str5 = i5 + " from WorkManager in the default namespace";
                }
                str = obr.aE(obr.aT(new String[]{b2.size() + " jobs in \"androidx.work.systemjobscheduler\" namespace", str2, str5}), ",\n", null, null, 0, null, null, 62);
            } else {
                str = "<faulty JobScheduler failed to getPendingJobs>";
            }
            String str6 = "JobScheduler 150 job limit exceeded.\nIn JobScheduler there are " + str + ".\nThere are " + size + " jobs tracked by WorkManager's database;\nthe Configuration limit is 20.";
            apt.b();
            Log.e(b, str6);
            throw new IllegalStateException(str6, e);
        } catch (Throwable th) {
            apt.b();
            String str7 = b;
            Objects.toString(awpVar);
            Log.e(str7, "Unable to schedule ".concat(String.valueOf(awpVar)), th);
        }
    }
}
