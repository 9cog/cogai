package r2;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;
/* loaded from: classes.dex */
public class d implements x {

    /* renamed from: a  reason: collision with root package name */
    private final Context f14116a;

    /* renamed from: b  reason: collision with root package name */
    private final s2.d f14117b;

    /* renamed from: c  reason: collision with root package name */
    private final f f14118c;

    public d(Context context, s2.d dVar, f fVar) {
        this.f14116a = context;
        this.f14117b = dVar;
        this.f14118c = fVar;
    }

    private boolean d(JobScheduler jobScheduler, int i10, int i11) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i12 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i10) {
                return i12 >= i11;
            }
        }
        return false;
    }

    @Override // r2.x
    public void a(k2.o oVar, int i10, boolean z9) {
        ComponentName componentName = new ComponentName(this.f14116a, JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f14116a.getSystemService("jobscheduler");
        int c10 = c(oVar);
        if (!z9 && d(jobScheduler, c10, i10)) {
            o2.a.b("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", oVar);
            return;
        }
        long q10 = this.f14117b.q(oVar);
        JobInfo.Builder c11 = this.f14118c.c(new JobInfo.Builder(c10, componentName), oVar.d(), q10, i10);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i10);
        persistableBundle.putString("backendName", oVar.b());
        persistableBundle.putInt("priority", v2.a.a(oVar.d()));
        if (oVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(oVar.c(), 0));
        }
        c11.setExtras(persistableBundle);
        o2.a.c("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", oVar, Integer.valueOf(c10), Long.valueOf(this.f14118c.g(oVar.d(), q10, i10)), Long.valueOf(q10), Integer.valueOf(i10));
        jobScheduler.schedule(c11.build());
    }

    @Override // r2.x
    public void b(k2.o oVar, int i10) {
        a(oVar, i10, false);
    }

    int c(k2.o oVar) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f14116a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(oVar.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(v2.a.a(oVar.d())).array());
        if (oVar.c() != null) {
            adler32.update(oVar.c());
        }
        return (int) adler32.getValue();
    }
}
