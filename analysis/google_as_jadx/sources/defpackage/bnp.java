package defpackage;

import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.content.Context;
import com.google.android.apps.miphone.aiai.actions.service.ActionRankingDataTtlService;
/* compiled from: PG */
/* renamed from: bnp  reason: default package */
/* loaded from: classes.dex */
public final class bnp extends ofb implements ofx {
    int a;
    final /* synthetic */ ActionRankingDataTtlService b;
    final /* synthetic */ ogv c;
    final /* synthetic */ JobParameters d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bnp(ActionRankingDataTtlService actionRankingDataTtlService, ogv ogvVar, JobParameters jobParameters, oei oeiVar) {
        super(2, oeiVar);
        this.b = actionRankingDataTtlService;
        this.c = ogvVar;
        this.d = jobParameters;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bnp) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            man e = this.b.a().e(0, 0L, this.c.a);
            ogo.d(e, "clearDataBetween(...)");
            this.a = 1;
            if (ogy.ah(e, this) == oeqVar) {
                return oeqVar;
            }
        }
        int a = this.b.a().a();
        ActionRankingDataTtlService.b.l().B("ActionRankingDataTtl - removed data from ActionRankingDataTtlService until %d, remaining record count %d.", this.c.a, a);
        if (a <= 0) {
            ActionRankingDataTtlService.b.l().t("ActionRankingDataTtl - no record found in ActionRankingDataTtlService cancelling recurring jobs [jobId=%d].", this.d.getJobId());
            ActionRankingDataTtlService actionRankingDataTtlService = this.b;
            int jobId = this.d.getJobId();
            ActionRankingDataTtlService.b.l().t("ActionRankingDataTtlService cancelling recurring jobs [jobId=%d].", jobId);
            Context context = actionRankingDataTtlService.d;
            if (context == null) {
                ogo.h("context");
                context = null;
            }
            Object systemService = context.getSystemService("jobscheduler");
            ogo.c(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
            ((JobScheduler) systemService).cancel(jobId);
        }
        this.b.jobFinished(this.d, true);
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new bnp(this.b, this.c, this.d, oeiVar);
    }
}
