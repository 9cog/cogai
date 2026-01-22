package com.google.android.apps.miphone.aiai.actions.service;

import android.app.job.JobParameters;
import android.content.Context;
import j$.time.Duration;
import java.util.Calendar;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class ActionRankingDataTtlService extends bnq implements okh {
    public static final Duration a;
    public static final lph b;
    private static final okh e;
    public bma c;
    public Context d;
    private final /* synthetic */ okh f;

    static {
        Duration ofHours = Duration.ofHours(24L);
        ogo.d(ofHours, "ofHours(...)");
        a = ofHours;
        lph lphVar = fmf.a;
        ogo.d(lphVar, "textClassifier(...)");
        b = lphVar;
        oms omsVar = efh.a;
        e = ogy.U(efh.i.plus(new okg("AppUsageStatsTrackerImpl")));
    }

    public ActionRankingDataTtlService() {
        oms omsVar = efh.a;
        this.f = ogy.U(efh.i);
    }

    public final bma a() {
        bma bmaVar = this.c;
        if (bmaVar != null) {
            return bmaVar;
        }
        ogo.h("actionInvocationDataManager");
        return null;
    }

    @Override // defpackage.okh
    public final oeo bJ() {
        return ((oqt) this.f).a;
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        ogo.e(jobParameters, "params");
        b.l().t("ActionRankingDataTtl - onStart [jobId=%d]", jobParameters.getJobId());
        ogv ogvVar = new ogv();
        ogvVar.a = Calendar.getInstance().getTimeInMillis() - 2592000000L;
        ogl.s(e, null, null, new bnp(this, ogvVar, jobParameters, null), 3);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        ogo.e(jobParameters, "params");
        b.l().t("ActionRankingDataTtlService - onStopJob [jobId=%d]", jobParameters.getJobId());
        return true;
    }
}
