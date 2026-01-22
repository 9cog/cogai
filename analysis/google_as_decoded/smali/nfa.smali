.class public final Lnfa;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljio;


# instance fields
.field private final a:Ljin;

.field private b:Lnfb;


# direct methods
.method public constructor <init>(Ljin;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lnfb;

    .line 5
    .line 6
    invoke-direct {v0}, Lnfb;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lnfa;->b:Lnfb;

    .line 10
    .line 11
    iput-object p1, p0, Lnfa;->a:Ljin;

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
    iget-object v0, p0, Lnfa;->b:Lnfb;

    .line 2
    .line 3
    new-instance v1, Lnfb;

    .line 4
    .line 5
    invoke-direct {v1}, Lnfb;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object v1, p0, Lnfa;->b:Lnfb;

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
    const-string p0, "PccStorageStats"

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
    const-string p0, "PccStorageStats__enable_pcc_storage_stats"

    .line 2
    .line 3
    const-string v0, "PccStorageStats__worker_repeat_interval_minutes"

    .line 4
    .line 5
    const-string v1, "PccStorageStats__directory_report_known_directory_names"

    .line 6
    .line 7
    const-string v2, "PccStorageStats__directory_report_search_depth"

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
    .locals 5

    .line 1
    iget-object v0, p0, Lnfa;->a:Ljin;

    .line 2
    .line 3
    iget-object v1, p0, Lnfa;->b:Lnfb;

    .line 4
    .line 5
    const-string v2, "PccStorageStats__directory_report_known_directory_names"

    .line 6
    .line 7
    const-string v3, ""

    .line 8
    .line 9
    invoke-interface {v0, v2, v3}, Ljin;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, v1, Lnfb;->a:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v0, v1, Lnfb;->a:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v0, p0, Lnfa;->a:Ljin;

    .line 18
    .line 19
    iget-object v1, p0, Lnfa;->b:Lnfb;

    .line 20
    .line 21
    const-wide/16 v2, 0xa

    .line 22
    .line 23
    const-string v4, "PccStorageStats__directory_report_search_depth"

    .line 24
    .line 25
    invoke-interface {v0, v4, v2, v3}, Ljin;->d(Ljava/lang/String;J)J

    .line 26
    .line 27
    .line 28
    move-result-wide v2

    .line 29
    iput-wide v2, v1, Lnfb;->b:J

    .line 30
    .line 31
    iget-object v0, p0, Lnfa;->a:Ljin;

    .line 32
    .line 33
    iget-object v1, p0, Lnfa;->b:Lnfb;

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    const-string v3, "PccStorageStats__enable_pcc_storage_stats"

    .line 37
    .line 38
    invoke-interface {v0, v3, v2}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    iput-boolean v0, v1, Lnfb;->c:Z

    .line 43
    .line 44
    iget-object v0, p0, Lnfa;->a:Ljin;

    .line 45
    .line 46
    iget-object p0, p0, Lnfa;->b:Lnfb;

    .line 47
    .line 48
    const-wide/16 v1, 0x5a0

    .line 49
    .line 50
    const-string v3, "PccStorageStats__worker_repeat_interval_minutes"

    .line 51
    .line 52
    invoke-interface {v0, v3, v1, v2}, Ljin;->d(Ljava/lang/String;J)J

    .line 53
    .line 54
    .line 55
    move-result-wide v0

    .line 56
    iput-wide v0, p0, Lnfb;->d:J

    .line 57
    .line 58
    return-void
    .line 59
.end method
