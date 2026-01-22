package defpackage;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import com.google.android.apps.miphone.aiai.echo.scheduler.EchoJobService;
/* compiled from: PG */
/* renamed from: fgz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class fgz extends ogn implements oft {
    private final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fgz(Object obj, int i) {
        super(1, obj, fha.class, "createFalseClicksCleanupJobInfo", "createFalseClicksCleanupJobInfo(Landroid/content/Context;)Landroid/app/job/JobInfo;");
        this.a = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            Context context = (Context) obj;
                            ogo.e(context, "p0");
                            fha fhaVar = (fha) this.c;
                            JobInfo build = new JobInfo.Builder(486216969, new ComponentName(context, EchoJobService.class)).setRequiresDeviceIdle(true).setPeriodic(ewd.g.toMillis()).setPersisted(false).build();
                            ogo.d(build, "build(...)");
                            return build;
                        }
                        Context context2 = (Context) obj;
                        ogo.e(context2, "p0");
                        fha fhaVar2 = (fha) this.c;
                        JobInfo build2 = new JobInfo.Builder(452416931, new ComponentName(context2, EchoJobService.class)).setRequiresDeviceIdle(true).setPeriodic(ewd.f.toMillis()).setPersisted(false).build();
                        ogo.d(build2, "build(...)");
                        return build2;
                    }
                    Context context3 = (Context) obj;
                    ogo.e(context3, "p0");
                    fha fhaVar3 = (fha) this.c;
                    JobInfo build3 = new JobInfo.Builder(441325365, new ComponentName(context3, EchoJobService.class)).setRequiresDeviceIdle(true).setPeriodic(ewd.e.toMillis()).setPersisted(false).build();
                    ogo.d(build3, "build(...)");
                    return build3;
                }
                Context context4 = (Context) obj;
                ogo.e(context4, "p0");
                fha fhaVar4 = (fha) this.c;
                JobInfo build4 = new JobInfo.Builder(405939170, new ComponentName(context4, EchoJobService.class)).setRequiresDeviceIdle(true).setPeriodic(ewd.d.toMillis()).setPersisted(false).build();
                ogo.d(build4, "build(...)");
                return build4;
            }
            Context context5 = (Context) obj;
            ogo.e(context5, "p0");
            fha fhaVar5 = (fha) this.c;
            JobInfo.Builder builder = new JobInfo.Builder(310487677, new ComponentName(context5, EchoJobService.class));
            builder.setPeriodic(ewd.b.toMillis());
            builder.setPersisted(false);
            JobInfo build5 = builder.build();
            ogo.d(build5, "build(...)");
            return build5;
        }
        Context context6 = (Context) obj;
        ogo.e(context6, "p0");
        fha fhaVar6 = (fha) this.c;
        JobInfo build6 = new JobInfo.Builder(315933870, new ComponentName(context6, EchoJobService.class)).setRequiresDeviceIdle(true).setPeriodic(ewd.c.toMillis()).setPersisted(false).build();
        ogo.d(build6, "build(...)");
        return build6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fgz(Object obj, int i, byte[] bArr) {
        super(1, obj, fha.class, "createPeriodicJob6HrJobInfo", "createPeriodicJob6HrJobInfo(Landroid/content/Context;)Landroid/app/job/JobInfo;");
        this.a = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fgz(Object obj, int i, char[] cArr) {
        super(1, obj, fha.class, "createEchoSettingsJobInfo", "createEchoSettingsJobInfo(Landroid/content/Context;)Landroid/app/job/JobInfo;");
        this.a = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fgz(Object obj, int i, int[] iArr) {
        super(1, obj, fha.class, "createAppUsageStatUpdateJobInfo", "createAppUsageStatUpdateJobInfo(Landroid/content/Context;)Landroid/app/job/JobInfo;");
        this.a = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fgz(Object obj, int i, short[] sArr) {
        super(1, obj, fha.class, "createMddFilesRefreshJobInfo", "createMddFilesRefreshJobInfo(Landroid/content/Context;)Landroid/app/job/JobInfo;");
        this.a = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fgz(Object obj, int i, boolean[] zArr) {
        super(1, obj, fha.class, "createPnbAggregateJobInfo", "createPnbAggregateJobInfo(Landroid/content/Context;)Landroid/app/job/JobInfo;");
        this.a = i;
    }
}
