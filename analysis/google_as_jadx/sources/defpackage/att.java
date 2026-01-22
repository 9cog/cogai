package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.util.Log;
import java.util.List;
/* compiled from: PG */
/* renamed from: att  reason: default package */
/* loaded from: classes.dex */
public final class att {
    public static final /* synthetic */ int a = 0;
    private static final String b = apt.a("SystemJobScheduler");

    public static final JobScheduler a(Context context) {
        ogo.e(context, "<this>");
        Object systemService = context.getSystemService("jobscheduler");
        ogo.c(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        JobScheduler jobScheduler = (JobScheduler) systemService;
        ogo.e(jobScheduler, "jobScheduler");
        JobScheduler forNamespace = jobScheduler.forNamespace("androidx.work.systemjobscheduler");
        ogo.d(forNamespace, "jobScheduler.forNamespace(WORKMANAGER_NAMESPACE)");
        return forNamespace;
    }

    public static final List b(JobScheduler jobScheduler) {
        ogo.e(jobScheduler, "<this>");
        try {
            ogo.e(jobScheduler, "jobScheduler");
            List<JobInfo> allPendingJobs = jobScheduler.getAllPendingJobs();
            ogo.d(allPendingJobs, "jobScheduler.allPendingJobs");
            return allPendingJobs;
        } catch (Throwable th) {
            String str = b;
            apt.b();
            Log.e(str, "getAllPendingJobs() is not reliable on this device.", th);
            return null;
        }
    }
}
