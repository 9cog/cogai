.class public abstract Leom;
.super Leon;
.source "PG"


# instance fields
.field public a:Lmar;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Leon;-><init>()V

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
.method protected abstract a()Landroid/app/job/JobScheduler;
.end method

.method protected final d()Lmar;
    .locals 0

    .line 1
    iget-object p0, p0, Leom;->a:Lmar;

    .line 2
    .line 3
    return-object p0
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
.end method

.method protected final e()Ljava/util/List;
    .locals 1

    .line 1
    invoke-virtual {p0}, Leom;->f()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0}, Leor;->a(Landroid/app/Service;Ljava/util/Collection;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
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

.method protected abstract f()Ljava/util/Set;
.end method

.method public final onStartJob(Landroid/app/job/JobParameters;)Z
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/app/job/JobParameters;->getJobId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x4000

    .line 6
    .line 7
    if-lt v0, v1, :cond_1

    .line 8
    .line 9
    const/16 v1, 0x7fff

    .line 10
    .line 11
    if-le v0, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-super {p0, p1}, Leon;->onStartJob(Landroid/app/job/JobParameters;)Z

    .line 15
    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_1
    :goto_0
    sget-object p1, Lfme;->a:Llph;

    .line 20
    .line 21
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Llpe;

    .line 26
    .line 27
    const-string v1, "onStartJob"

    .line 28
    .line 29
    const/16 v2, 0x28

    .line 30
    .line 31
    const-string v3, "com/google/android/apps/miphone/aiai/common/superpacks/AbstractAiAiDownloadJobService"

    .line 32
    .line 33
    const-string v4, "AbstractAiAiDownloadJobService.java"

    .line 34
    .line 35
    invoke-interface {p1, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Llpe;

    .line 40
    .line 41
    const-string v1, "Descheduling a Job with ID = %s belonging to an old Job ID range"

    .line 42
    .line 43
    invoke-interface {p1, v1, v0}, Llpe;->t(Ljava/lang/String;I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Leom;->a()Landroid/app/job/JobScheduler;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {p0, v0}, Landroid/app/job/JobScheduler;->cancel(I)V

    .line 51
    .line 52
    .line 53
    const/4 p0, 0x0

    .line 54
    return p0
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
