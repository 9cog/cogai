package defpackage;

import android.app.job.JobParameters;
/* compiled from: PG */
/* renamed from: iui  reason: default package */
/* loaded from: classes.dex */
final class iui implements iug {
    final /* synthetic */ iuj a;

    public iui(iuj iujVar) {
        this.a = iujVar;
    }

    @Override // defpackage.iug
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        this.a.jobFinished((JobParameters) obj, false);
    }

    @Override // defpackage.iug
    public final /* synthetic */ void b(Object obj) {
        iva ivaVar;
        ivr ivrVar = this.a.k().a;
        if (ivrVar instanceof iva) {
            ivaVar = (iva) ivrVar;
        } else {
            iva ivaVar2 = null;
            if (ivrVar instanceof iuv) {
                lgq lgqVar = ((iuv) ivrVar).a;
                int i = ((lmc) lgqVar).c;
                for (int i2 = 0; i2 < i; i2++) {
                    Object obj2 = ((icq) lgqVar.get(i2)).b;
                    if (obj2 instanceof iva) {
                        ivaVar2 = (iva) obj2;
                    }
                }
            }
            ivaVar = ivaVar2;
        }
        if (ivaVar != null) {
            JobParameters jobParameters = (JobParameters) obj;
            int jobId = jobParameters.getJobId();
            if (iuw.c(jobParameters.getJobId())) {
                iva.c.k(iuw.b(jobId));
                return;
            }
            return;
        }
        throw new IllegalStateException("Could not find the job task scheduler for this service");
    }
}
