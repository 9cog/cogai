package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Looper;
import android.os.PersistableBundle;
import android.util.Log;
import com.google.android.libraries.barhopper.Barcode;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/* compiled from: PG */
/* loaded from: classes.dex */
public class SystemJobService extends JobService implements aqt {
    private static final String a = apt.a("SystemJobService");
    private ask b;
    private final Map c = new HashMap();
    private final arn d = abo.f(false);
    private csx e;

    private static awe b(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras != null && extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return new awe(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
            }
            return null;
        } catch (NullPointerException unused) {
            return null;
        }
    }

    private static void c(String str) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(a.am(str, "Cannot invoke ", " on a background thread"));
    }

    @Override // defpackage.aqt
    public final void a(awe aweVar, boolean z) {
        c("onExecuted");
        apt.b();
        String str = aweVar.a;
        JobParameters jobParameters = (JobParameters) this.c.remove(aweVar);
        this.d.c(aweVar);
        if (jobParameters != null) {
            jobFinished(jobParameters, z);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            ask c = ask.c(getApplicationContext());
            this.b = c;
            arh arhVar = c.f;
            this.e = new csx(arhVar, c.j);
            arhVar.a(this);
        } catch (IllegalStateException e) {
            if (Application.class.equals(getApplication().getClass())) {
                apt.b();
                Log.w(a, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
                return;
            }
            throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        ask askVar = this.b;
        if (askVar != null) {
            askVar.f.b(this);
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        c("onStartJob");
        if (this.b == null) {
            apt.b();
            jobFinished(jobParameters, true);
            return false;
        }
        awe b = b(jobParameters);
        if (b == null) {
            apt.b();
            Log.e(a, "WorkSpec id not found!");
            return false;
        } else if (this.c.containsKey(b)) {
            apt.b();
            Objects.toString(b);
            b.toString();
            return false;
        } else {
            apt.b();
            Objects.toString(b);
            b.toString();
            this.c.put(b, jobParameters);
            abo aboVar = new abo(null);
            if (jobParameters.getTriggeredContentUris() != null) {
                Arrays.asList(jobParameters.getTriggeredContentUris());
            }
            if (jobParameters.getTriggeredContentAuthorities() != null) {
                Arrays.asList(jobParameters.getTriggeredContentAuthorities());
            }
            jobParameters.getNetwork();
            this.e.D(this.d.d(b), aboVar);
            return true;
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean contains;
        c("onStopJob");
        if (this.b == null) {
            apt.b();
            return true;
        }
        awe b = b(jobParameters);
        if (b == null) {
            apt.b();
            Log.e(a, "WorkSpec id not found!");
            return false;
        }
        apt.b();
        Objects.toString(b);
        b.toString();
        this.c.remove(b);
        bdx c = this.d.c(b);
        if (c != null) {
            int stopReason = jobParameters.getStopReason();
            switch (stopReason) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case Barcode.PRODUCT /* 5 */:
                case Barcode.SMS /* 6 */:
                case Barcode.TEXT /* 7 */:
                case 8:
                case Barcode.WIFI /* 9 */:
                case Barcode.GEO /* 10 */:
                case Barcode.CALENDAR_EVENT /* 11 */:
                case Barcode.DRIVER_LICENSE /* 12 */:
                case Barcode.BOARDING_PASS /* 13 */:
                case 14:
                case 15:
                    break;
                default:
                    stopReason = -512;
                    break;
            }
            this.e.C(c, stopReason);
        }
        arh arhVar = this.b.f;
        String str = b.a;
        synchronized (arhVar.f) {
            contains = arhVar.d.contains(str);
        }
        if (!contains) {
            return true;
        }
        return false;
    }
}
