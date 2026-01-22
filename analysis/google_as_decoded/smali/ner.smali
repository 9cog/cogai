.class public final Lner;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljio;


# instance fields
.field private final a:Ljin;

.field private b:Lnes;


# direct methods
.method public constructor <init>(Ljin;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lnes;

    .line 5
    .line 6
    invoke-direct {v0}, Lnes;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lner;->b:Lnes;

    .line 10
    .line 11
    iput-object p1, p0, Lner;->a:Ljin;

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
    iget-object v0, p0, Lner;->b:Lnes;

    .line 2
    .line 3
    new-instance v1, Lnes;

    .line 4
    .line 5
    invoke-direct {v1}, Lnes;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object v1, p0, Lner;->b:Lnes;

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
    const-string p0, "Feedback"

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
    .locals 2

    .line 1
    const-string p0, "Feedback__enable_uncaught_exception_counter"

    .line 2
    .line 3
    const-string v0, "Feedback__silent_feedback_crash_rate_percent"

    .line 4
    .line 5
    const-string v1, "Feedback__enable_debug_hprof_dumps"

    .line 6
    .line 7
    filled-new-array {v1, p0, v0}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final bridge synthetic d()V
    .locals 4

    .line 1
    iget-object v0, p0, Lner;->a:Ljin;

    .line 2
    .line 3
    iget-object v1, p0, Lner;->b:Lnes;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const-string v3, "Feedback__enable_debug_hprof_dumps"

    .line 7
    .line 8
    invoke-interface {v0, v3, v2}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iput-boolean v0, v1, Lnes;->a:Z

    .line 13
    .line 14
    iget-object v0, p0, Lner;->a:Ljin;

    .line 15
    .line 16
    iget-object v1, p0, Lner;->b:Lnes;

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    const-string v3, "Feedback__enable_uncaught_exception_counter"

    .line 20
    .line 21
    invoke-interface {v0, v3, v2}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iput-boolean v0, v1, Lnes;->b:Z

    .line 26
    .line 27
    iget-object v0, p0, Lner;->a:Ljin;

    .line 28
    .line 29
    iget-object p0, p0, Lner;->b:Lnes;

    .line 30
    .line 31
    const-wide/16 v1, 0x1

    .line 32
    .line 33
    const-string v3, "Feedback__silent_feedback_crash_rate_percent"

    .line 34
    .line 35
    invoke-interface {v0, v3, v1, v2}, Ljin;->d(Ljava/lang/String;J)J

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    iput-wide v0, p0, Lnes;->c:J

    .line 40
    .line 41
    return-void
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
.end method
