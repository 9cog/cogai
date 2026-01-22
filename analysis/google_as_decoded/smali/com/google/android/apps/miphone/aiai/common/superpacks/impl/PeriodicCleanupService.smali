.class public Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/PeriodicCleanupService;
.super Lepe;
.source "PG"


# static fields
.field private static final c:Llph;


# instance fields
.field public a:Lnco;

.field public b:Ljava/util/concurrent/Executor;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfme;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/PeriodicCleanupService;->c:Llph;

    .line 4
    .line 5
    return-void
    .line 6
    .line 7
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

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lepe;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
    .line 6
    .line 7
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


# virtual methods
.method public final onStartJob(Landroid/app/job/JobParameters;)Z
    .locals 5

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/PeriodicCleanupService;->c:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "onStartJob"

    .line 8
    .line 9
    const/16 v2, 0x21

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/common/superpacks/impl/PeriodicCleanupService"

    .line 12
    .line 13
    const-string v4, "PeriodicCleanupService.java"

    .line 14
    .line 15
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Llpe;

    .line 20
    .line 21
    const-string v1, "Starting a model clean-up job"

    .line 22
    .line 23
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance v0, Lepg;

    .line 27
    .line 28
    invoke-direct {v0, p0, p1}, Lepg;-><init>(Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/PeriodicCleanupService;Landroid/app/job/JobParameters;)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Ldwy;->a:Llph;

    .line 32
    .line 33
    sget-object p0, Ldwq;->a:Lmar;

    .line 34
    .line 35
    const-string p1, "superpacks"

    .line 36
    .line 37
    invoke-static {v0, p0, p1}, Ldwy;->c(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x1

    .line 41
    return p0
    .line 42
    .line 43
    .line 44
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
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
