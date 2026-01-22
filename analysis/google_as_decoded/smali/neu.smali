.class public final Lneu;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljio;


# instance fields
.field private final a:Ljin;

.field private b:Lnev;


# direct methods
.method public constructor <init>(Ljin;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lnev;

    .line 5
    .line 6
    invoke-direct {v0}, Lnev;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lneu;->b:Lnev;

    .line 10
    .line 11
    iput-object p1, p0, Lneu;->a:Ljin;

    .line 12
    .line 13
    return-void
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


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lneu;->b:Lnev;

    .line 2
    .line 3
    new-instance v1, Lnev;

    .line 4
    .line 5
    invoke-direct {v1}, Lnev;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object v1, p0, Lneu;->b:Lnev;

    .line 9
    .line 10
    return-object v0
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final b()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "MobileDataDownload"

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

.method public final c()[Ljava/lang/String;
    .locals 3

    .line 1
    const-string p0, "MobileDataDownload__group_stats_log_sample_interval"

    .line 2
    .line 3
    const-string v0, "MobileDataDownload__storage_stats_log_sample_interval"

    .line 4
    .line 5
    const-string v1, "MobileDataDownload__default_log_sample_interval"

    .line 6
    .line 7
    const-string v2, "MobileDataDownload__enable_scheduled_tasks"

    .line 8
    .line 9
    filled-new-array {v1, v2, p0, v0}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final bridge synthetic d()V
    .locals 7

    .line 1
    iget-object v0, p0, Lneu;->a:Ljin;

    .line 2
    .line 3
    iget-object v1, p0, Lneu;->b:Lnev;

    .line 4
    .line 5
    const-string v2, "MobileDataDownload__default_log_sample_interval"

    .line 6
    .line 7
    const-wide/16 v3, 0x0

    .line 8
    .line 9
    invoke-interface {v0, v2, v3, v4}, Ljin;->d(Ljava/lang/String;J)J

    .line 10
    .line 11
    .line 12
    move-result-wide v5

    .line 13
    iput-wide v5, v1, Lnev;->a:J

    .line 14
    .line 15
    iget-object v0, p0, Lneu;->a:Ljin;

    .line 16
    .line 17
    iget-object v1, p0, Lneu;->b:Lnev;

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    const-string v5, "MobileDataDownload__enable_scheduled_tasks"

    .line 21
    .line 22
    invoke-interface {v0, v5, v2}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    iput-boolean v0, v1, Lnev;->b:Z

    .line 27
    .line 28
    iget-object v0, p0, Lneu;->a:Ljin;

    .line 29
    .line 30
    iget-object v1, p0, Lneu;->b:Lnev;

    .line 31
    .line 32
    const-string v2, "MobileDataDownload__group_stats_log_sample_interval"

    .line 33
    .line 34
    invoke-interface {v0, v2, v3, v4}, Ljin;->d(Ljava/lang/String;J)J

    .line 35
    .line 36
    .line 37
    move-result-wide v5

    .line 38
    iput-wide v5, v1, Lnev;->c:J

    .line 39
    .line 40
    iget-object v0, p0, Lneu;->a:Ljin;

    .line 41
    .line 42
    iget-object p0, p0, Lneu;->b:Lnev;

    .line 43
    .line 44
    const-string v1, "MobileDataDownload__storage_stats_log_sample_interval"

    .line 45
    .line 46
    invoke-interface {v0, v1, v3, v4}, Ljin;->d(Ljava/lang/String;J)J

    .line 47
    .line 48
    .line 49
    move-result-wide v0

    .line 50
    iput-wide v0, p0, Lnev;->d:J

    .line 51
    .line 52
    return-void
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
