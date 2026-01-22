package defpackage;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: iuj  reason: default package */
/* loaded from: classes.dex */
public class iuj extends JobService {
    private iuf jZ;

    private static imh a(JobParameters jobParameters) {
        img c = imh.c();
        c.a = iuw.b(jobParameters.getJobId());
        c.b(false);
        return c.a();
    }

    protected mar d() {
        return imk.a;
    }

    protected List e() {
        iry iryVar = new iry();
        iryVar.a = getApplicationContext();
        iryVar.b = iml.a;
        return lgq.m(iryVar.a());
    }

    protected ivr i(Context context) {
        int i = iva.a;
        iuz iuzVar = new iuz();
        iuzVar.b = context;
        iuzVar.c = getClass();
        return iuzVar.a();
    }

    final iuf j() {
        if (this.jZ == null) {
            this.jZ = new iuf(k(), new iui(this));
        }
        return this.jZ;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final iuh k() {
        Context applicationContext = getApplicationContext();
        ArrayList arrayList = new ArrayList();
        mar d = d();
        hgz.o(e(), arrayList);
        iri n = hgz.n(d, arrayList);
        n.d.a(new iuu(ivl.a));
        oto otoVar = new oto((byte[]) null);
        otoVar.a = new idq(ipi.b(applicationContext));
        otoVar.f(d());
        otoVar.c = ivc.a;
        otoVar.g(i(applicationContext));
        otoVar.d = n;
        return otoVar.e();
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        j().b(a(jobParameters), iuw.c(jobParameters.getJobId()), jobParameters);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        j().c(a(jobParameters));
        return false;
    }
}
