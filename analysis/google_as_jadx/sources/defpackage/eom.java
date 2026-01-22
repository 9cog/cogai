package defpackage;

import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* renamed from: eom  reason: default package */
/* loaded from: classes.dex */
public abstract class eom extends eon {
    public mar a;

    protected abstract JobScheduler a();

    @Override // defpackage.iuj
    protected final mar d() {
        return this.a;
    }

    @Override // defpackage.iuj
    protected final List e() {
        return eor.a(this, f());
    }

    protected abstract Set f();

    @Override // defpackage.iuj, android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        int jobId = jobParameters.getJobId();
        if (jobId >= 16384 && jobId <= 32767) {
            super.onStartJob(jobParameters);
            return true;
        }
        ((lpe) ((lpe) fme.a.f()).j("com/google/android/apps/miphone/aiai/common/superpacks/AbstractAiAiDownloadJobService", "onStartJob", 40, "AbstractAiAiDownloadJobService.java")).t("Descheduling a Job with ID = %s belonging to an old Job ID range", jobId);
        a().cancel(jobId);
        return false;
    }
}
