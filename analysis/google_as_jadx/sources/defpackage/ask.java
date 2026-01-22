package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Trace;
import androidx.work.impl.WorkDatabase;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ask  reason: default package */
/* loaded from: classes.dex */
public final class ask extends aqi {
    public static final Object a;
    private static ask l;
    private static ask m;
    public Context b;
    public aot c;
    public WorkDatabase d;
    public List e;
    public arh f;
    public boolean g = false;
    public BroadcastReceiver.PendingResult h;
    public bdx i;
    public anm j;
    public final osh k;
    private final okh n;

    static {
        apt.a("WorkManagerImpl");
        l = null;
        m = null;
        a = new Object();
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v2, types: [oeo, java.lang.Object] */
    public ask(Context context, final aot aotVar, anm anmVar, WorkDatabase workDatabase, final List list, arh arhVar, osh oshVar) {
        Context applicationContext = context.getApplicationContext();
        if (!applicationContext.isDeviceProtectedStorage()) {
            apt aptVar = new apt();
            synchronized (apt.a) {
                if (apt.b == null) {
                    apt.b = aptVar;
                }
            }
            this.b = applicationContext;
            this.j = anmVar;
            this.d = workDatabase;
            this.f = arhVar;
            this.k = oshVar;
            this.c = aotVar;
            this.e = list;
            ogo.e(anmVar, "taskExecutor");
            ?? r14 = anmVar.c;
            ogo.d(r14, "taskExecutor.taskCoroutineDispatcher");
            okh U = ogy.U(r14);
            this.n = U;
            final WorkDatabase workDatabase2 = this.d;
            this.i = new bdx((Object) workDatabase2, (byte[]) null);
            arh arhVar2 = this.f;
            final ?? r11 = anmVar.d;
            int i = arm.a;
            arhVar2.a(new aqt() { // from class: ark
                @Override // defpackage.aqt
                public final void a(final awe aweVar, boolean z) {
                    int i2 = arm.a;
                    final aot aotVar2 = aotVar;
                    final List list2 = list;
                    final WorkDatabase workDatabase3 = workDatabase2;
                    r11.execute(new Runnable() { // from class: arl
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i3 = arm.a;
                            List<arj> list3 = list2;
                            for (arj arjVar : list3) {
                                arjVar.b(aweVar.a);
                            }
                            arm.a(aotVar2, workDatabase3, list3);
                        }
                    });
                }
            });
            this.j.n(new axs(applicationContext, this));
            Context context2 = this.b;
            String str = art.a;
            ogo.e(context2, "appContext");
            ogo.e(workDatabase, "db");
            if (axx.a(context2, aotVar)) {
                awq E = workDatabase.E();
                agx a2 = agx.a("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
                axj axjVar = (axj) E;
                agp agpVar = axjVar.a;
                afm afmVar = new afm(new axb(axjVar, a2));
                agc b = agpVar.b();
                String[] strArr = (String[]) Arrays.copyOf(new String[]{"workspec"}, 1);
                ogo.e(strArr, "tables");
                aht ahtVar = b.b;
                ogo.e(strArr, "names");
                ody odyVar = new ody();
                for (String str2 : strArr) {
                    Map map = ahtVar.b;
                    String lowerCase = str2.toLowerCase(Locale.ROOT);
                    ogo.d(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    Set set = (Set) map.get(lowerCase);
                    if (set != null) {
                        odyVar.addAll(set);
                    } else {
                        odyVar.add(str2);
                    }
                }
                String[] strArr2 = (String[]) obr.x(odyVar).toArray(new String[0]);
                int length = strArr2.length;
                int[] iArr = new int[length];
                for (int i2 = 0; i2 < length; i2++) {
                    String str3 = strArr2[i2];
                    Map map2 = ahtVar.c;
                    String lowerCase2 = str3.toLowerCase(Locale.ROOT);
                    ogo.d(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    Integer num = (Integer) map2.get(lowerCase2);
                    if (num != null) {
                        iArr[i2] = num.intValue();
                    } else {
                        throw new IllegalArgumentException("There is no table with name ".concat(String.valueOf(str3)));
                    }
                }
                ocb ocbVar = new ocb(strArr2, iArr);
                String[] strArr3 = (String[]) ocbVar.a;
                int[] iArr2 = (int[]) ocbVar.b;
                aht ahtVar2 = b.b;
                ogo.e(strArr3, "resolvedTableNames");
                ogo.e(iArr2, "tableIds");
                ont ontVar = new ont(new ahk(ahtVar2, iArr2, strArr3, null));
                ws wsVar = b.h;
                ogo.w(new oos(ooi.a(ogy.an(new oon(new ahx(ogy.an(ontVar), agpVar, afmVar), new arr(null)))), new ars(context2, null)), U);
                return;
            }
            return;
        }
        throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
    }

    public static ask c(Context context) {
        ask askVar;
        Object obj = a;
        synchronized (obj) {
            synchronized (obj) {
                askVar = l;
                if (askVar == null) {
                    askVar = m;
                }
            }
            return askVar;
        }
        if (askVar == null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof aos) {
                d(applicationContext, ((aos) applicationContext).a());
                askVar = c(applicationContext);
            } else {
                throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
            }
        }
        return askVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0018, code lost:
        r8 = r20.getApplicationContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x001e, code lost:
        if (defpackage.ask.m != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0020, code lost:
        defpackage.ogo.e(r8, "context");
        r10 = new defpackage.anm(r21.c);
        r1 = r8.getApplicationContext();
        defpackage.ogo.d(r1, "context.applicationContext");
        r2 = r10.d;
        defpackage.ogo.d(r2, "workTaskExecutor.serialTaskExecutor");
        r3 = r8.getResources().getBoolean(com.google.android.as.R.bool.workmanager_test_configuration);
        defpackage.ogo.e(r1, "context");
        defpackage.ogo.e(r2, "queryExecutor");
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0052, code lost:
        if (r3 == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
        defpackage.ogo.e(r1, "context");
        r4 = new defpackage.agm(r1, androidx.work.impl.WorkDatabase.class, null);
        r4.d = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0064, code lost:
        r4 = defpackage.xf.f(r1, androidx.work.impl.WorkDatabase.class, "androidx.work.workdb");
        r4.c = new defpackage.arw(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0073, code lost:
        defpackage.ogo.e(r2, "executor");
        r4.b = r2;
        r4.a.add(new defpackage.aqs());
        r4.b(defpackage.aqy.c);
        r4.b(new defpackage.ari(r1, 2, 3));
        r4.b(defpackage.aqz.c);
        r4.b(defpackage.ara.c);
        r4.b(new defpackage.ari(r1, 5, 6));
        r4.b(defpackage.arb.c);
        r4.b(defpackage.arc.c);
        r4.b(defpackage.ard.c);
        r4.b(new defpackage.asl(r1));
        r4.b(new defpackage.ari(r1, 10, 11));
        r4.b(defpackage.aqu.c);
        r4.b(defpackage.aqv.c);
        r4.b(defpackage.aqw.c);
        r4.b(defpackage.aqx.c);
        r4.b(new defpackage.ari(r1, 21, 22));
        r4.c();
        r12 = (androidx.work.impl.WorkDatabase) r4.a();
        r14 = r8.getApplicationContext();
        defpackage.ogo.d(r14, "context.applicationContext");
        r1 = r14.getApplicationContext();
        defpackage.ogo.d(r1, "context.applicationContext");
        r15 = new defpackage.auy(r1, r10);
        r2 = r14.getApplicationContext();
        defpackage.ogo.d(r2, "context.applicationContext");
        r1 = new defpackage.ava(r2, r10);
        r2 = r14.getApplicationContext();
        defpackage.ogo.d(r2, "context.applicationContext");
        r3 = defpackage.avk.a;
        defpackage.ogo.e(r2, "context");
        r3 = new defpackage.avj(r2, r10);
        r4 = r14.getApplicationContext();
        defpackage.ogo.d(r4, "context.applicationContext");
        r19 = new defpackage.osh(r14, r15, r1, r3, new defpackage.avl(r4, r10));
        r13 = new defpackage.arh(r8.getApplicationContext(), r21, r10, r12);
        defpackage.ogo.e(r8, "context");
        defpackage.ogo.e(r12, "workDatabase");
        defpackage.ogo.e(r8, "p0");
        defpackage.ogo.e(r12, "p3");
        r1 = defpackage.arm.a;
        r1 = new defpackage.atv(r8, r12, r21);
        defpackage.axw.a(r8, androidx.work.impl.background.systemjob.SystemJobService.class, true);
        defpackage.apt.b();
        defpackage.ask.m = new defpackage.ask(r8.getApplicationContext(), r21, r10, r12, defpackage.obr.P(r1, new defpackage.ate(r8, r21, r19, r13, new defpackage.csx(r13, r10), r10)), r13, r19);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x01e1, code lost:
        defpackage.ask.l = defpackage.ask.m;
     */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.concurrent.Executor, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(Context context, aot aotVar) {
        synchronized (a) {
            ask askVar = l;
            if (askVar != null && m != null) {
                throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.concurrent.Executor, java.lang.Object] */
    @Override // defpackage.aqi
    public final apz a(String str) {
        xm xmVar = this.c.i;
        ?? r1 = this.j.d;
        ogo.d(r1, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
        return aaw.f(xmVar, "CancelWorkByTag_".concat(str), r1, new axp(this, str, 2));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.concurrent.Executor, java.lang.Object] */
    @Override // defpackage.aqi
    public final apz b(String str, int i, nzn nznVar) {
        apg apgVar;
        if (i != 3) {
            if (i == 2) {
                apgVar = apg.KEEP;
            } else {
                apgVar = apg.REPLACE;
            }
            return new arv(this, str, apgVar, Collections.singletonList(nznVar)).h();
        }
        xm xmVar = this.c.i;
        ?? r0 = this.j.d;
        ogo.d(r0, "workTaskExecutor.serialTaskExecutor");
        return aaw.f(xmVar, "enqueueUniquePeriodic_".concat(str), r0, new aso(this, str, nznVar, 0));
    }

    public final void e() {
        synchronized (a) {
            this.g = true;
            BroadcastReceiver.PendingResult pendingResult = this.h;
            if (pendingResult != null) {
                pendingResult.finish();
                this.h = null;
            }
        }
    }

    public final void f() {
        xm xmVar = this.c.i;
        ofi ofiVar = new ofi() { // from class: asj
            @Override // defpackage.ofi
            public final Object a() {
                ask askVar = ask.this;
                Context context = askVar.b;
                int i = atv.a;
                att.a(context).cancelAll();
                JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
                List<JobInfo> e = atv.e(context, jobScheduler);
                if (e != null && !e.isEmpty()) {
                    for (JobInfo jobInfo : e) {
                        atv.f(jobScheduler, jobInfo.getId());
                    }
                }
                awq E = askVar.d.E();
                axj axjVar = (axj) E;
                axjVar.a.o();
                akg d = axjVar.h.d();
                try {
                    ((axj) E).a.p();
                    d.a();
                    ((axj) E).a.s();
                    ((axj) E).a.q();
                    axjVar.h.f(d);
                    arm.a(askVar.c, askVar.d, askVar.e);
                    return ocn.a;
                } catch (Throwable th) {
                    axjVar.h.f(d);
                    throw th;
                }
            }
        };
        boolean isEnabled = Trace.isEnabled();
        if (isEnabled) {
            try {
                wr.l("ReschedulingWork");
            } catch (Throwable th) {
                if (isEnabled) {
                    Trace.endSection();
                }
                throw th;
            }
        }
        ofiVar.a();
        if (isEnabled) {
            Trace.endSection();
        }
    }

    public final void g(awe aweVar, int i) {
        this.j.n(new ayc(this.f, new bdx(aweVar), true, i));
    }
}
