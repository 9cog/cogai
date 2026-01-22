.class public final Lcom/google/android/apps/miphone/aiai/actions/service/ActionRankingDataTtlService;
.super Lbnq;
.source "PG"

# interfaces
.implements Lokh;


# static fields
.field public static final a:Lj$/time/Duration;

.field public static final b:Llph;

.field private static final e:Lokh;


# instance fields
.field public c:Lbma;

.field public d:Landroid/content/Context;

.field private final synthetic f:Lokh;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-wide/16 v0, 0x18

    .line 2
    .line 3
    invoke-static {v0, v1}, Lj$/time/Duration;->ofHours(J)Lj$/time/Duration;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "ofHours(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lcom/google/android/apps/miphone/aiai/actions/service/ActionRankingDataTtlService;->a:Lj$/time/Duration;

    .line 13
    .line 14
    sget-object v0, Lfmf;->a:Llph;

    .line 15
    .line 16
    const-string v1, "textClassifier(...)"

    .line 17
    .line 18
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lcom/google/android/apps/miphone/aiai/actions/service/ActionRankingDataTtlService;->b:Llph;

    .line 22
    .line 23
    sget-object v0, Lefh;->a:Loms;

    .line 24
    .line 25
    sget-object v0, Lefh;->i:Lold;

    .line 26
    .line 27
    new-instance v1, Lokg;

    .line 28
    .line 29
    const-string v2, "AppUsageStatsTrackerImpl"

    .line 30
    .line 31
    invoke-direct {v1, v2}, Lokg;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Loec;->plus(Loeo;)Loeo;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0}, Logy;->U(Loeo;)Lokh;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    sput-object v0, Lcom/google/android/apps/miphone/aiai/actions/service/ActionRankingDataTtlService;->e:Lokh;

    .line 43
    .line 44
    return-void
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lbnq;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lefh;->a:Loms;

    .line 5
    .line 6
    sget-object v0, Lefh;->i:Lold;

    .line 7
    .line 8
    invoke-static {v0}, Logy;->U(Loeo;)Lokh;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/actions/service/ActionRankingDataTtlService;->f:Lokh;

    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final a()Lbma;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/actions/service/ActionRankingDataTtlService;->c:Lbma;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "actionInvocationDataManager"

    .line 7
    .line 8
    invoke-static {p0}, Logo;->h(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final bJ()Loeo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/actions/service/ActionRankingDataTtlService;->f:Lokh;

    .line 2
    .line 3
    check-cast p0, Loqt;

    .line 4
    .line 5
    iget-object p0, p0, Loqt;->a:Loeo;

    .line 6
    .line 7
    return-object p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final onStartJob(Landroid/app/job/JobParameters;)Z
    .locals 5

    .line 1
    const-string v0, "params"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/google/android/apps/miphone/aiai/actions/service/ActionRankingDataTtlService;->b:Llph;

    .line 7
    .line 8
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "ActionRankingDataTtl - onStart [jobId=%d]"

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/app/job/JobParameters;->getJobId()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    invoke-interface {v0, v1, v2}, Llpe;->t(Ljava/lang/String;I)V

    .line 19
    .line 20
    .line 21
    new-instance v0, Logv;

    .line 22
    .line 23
    invoke-direct {v0}, Logv;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    const-wide v3, -0x9a7ec800L

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    add-long/2addr v1, v3

    .line 40
    iput-wide v1, v0, Logv;->a:J

    .line 41
    .line 42
    sget-object v1, Lcom/google/android/apps/miphone/aiai/actions/service/ActionRankingDataTtlService;->e:Lokh;

    .line 43
    .line 44
    new-instance v2, Lbnp;

    .line 45
    .line 46
    const/4 v3, 0x0

    .line 47
    invoke-direct {v2, p0, v0, p1, v3}, Lbnp;-><init>(Lcom/google/android/apps/miphone/aiai/actions/service/ActionRankingDataTtlService;Logv;Landroid/app/job/JobParameters;Loei;)V

    .line 48
    .line 49
    .line 50
    const/4 p0, 0x3

    .line 51
    invoke-static {v1, v3, v3, v2, p0}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 52
    .line 53
    .line 54
    const/4 p0, 0x1

    .line 55
    return p0
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final onStopJob(Landroid/app/job/JobParameters;)Z
    .locals 1

    .line 1
    const-string p0, "params"

    .line 2
    .line 3
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/google/android/apps/miphone/aiai/actions/service/ActionRankingDataTtlService;->b:Llph;

    .line 7
    .line 8
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string v0, "ActionRankingDataTtlService - onStopJob [jobId=%d]"

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/app/job/JobParameters;->getJobId()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    invoke-interface {p0, v0, p1}, Llpe;->t(Ljava/lang/String;I)V

    .line 19
    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0
    .line 23
    .line 24
    .line 25
.end method
