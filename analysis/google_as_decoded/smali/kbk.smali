.class public final Lkbk;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Lkbk;

.field public static final b:Ljava/util/concurrent/atomic/AtomicBoolean;


# instance fields
.field public final c:Lkbl;

.field public d:Lkbs;

.field public e:Ljava/lang/String;

.field public f:Llgq;

.field public g:J

.field public h:Ljava/lang/String;

.field public i:J

.field public final j:Ljava/lang/String;

.field public final k:Lhnd;

.field public l:Lpac;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-string v0, "com.google.android.apps.tv.launcherx"

    .line 2
    .line 3
    const-string v1, "com.google.android.tvrecommendations"

    .line 4
    .line 5
    const-string v2, "com.google.android.surveys.testapp"

    .line 6
    .line 7
    const-string v3, "com.google.android.maps"

    .line 8
    .line 9
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    new-instance v0, Lkbk;

    .line 17
    .line 18
    invoke-direct {v0}, Lkbk;-><init>()V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lkbk;->a:Lkbk;

    .line 22
    .line 23
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lkbk;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 30
    .line 31
    return-void
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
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

.method private constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lhnd;

    .line 5
    .line 6
    invoke-direct {v0}, Lhnd;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lkbk;->k:Lhnd;

    .line 10
    .line 11
    const-string v0, "com.google.android.libraries.surveys.internal.view.SurveyActivity"

    .line 12
    .line 13
    iput-object v0, p0, Lkbk;->j:Ljava/lang/String;

    .line 14
    .line 15
    sget-object v0, Lkbl;->a:Lkbl;

    .line 16
    .line 17
    iput-object v0, p0, Lkbk;->c:Lkbl;

    .line 18
    .line 19
    new-instance v0, Lpac;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-direct {v0, p0, v1}, Lpac;-><init>(Ljava/lang/Object;[B)V

    .line 23
    .line 24
    .line 25
    sput-object v0, Lhfc;->e:Lpac;

    .line 26
    .line 27
    const-wide/16 v0, 0x0

    .line 28
    .line 29
    iput-wide v0, p0, Lkbk;->g:J

    .line 30
    .line 31
    invoke-static {}, Lhnd;->K()Lj$/time/Instant;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Lj$/time/Instant;->toEpochMilli()J

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    iput-wide v0, p0, Lkbk;->i:J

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

.method public static a()V
    .locals 3

    .line 1
    sget-object v0, Lkbk;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    const-string v1, "SurveyController"

    .line 11
    .line 12
    const-string v2, "Notified that survey was destroyed when it wasn\'t marked as running."

    .line 13
    .line 14
    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    :cond_0
    const/4 v1, 0x0

    .line 18
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 19
    .line 20
    .line 21
    monitor-exit v0

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception v1

    .line 24
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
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

.method public static b()V
    .locals 2

    .line 1
    sget-object v0, Lkbk;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x1

    .line 5
    :try_start_0
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 6
    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception v1

    .line 11
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    throw v1
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final c(Lmtw;Lkcs;Landroid/content/Context;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lkbk;->e:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkcr;->c:Lkgj;

    .line 7
    .line 8
    sget-object p0, Lkcr;->b:Landroid/content/Context;

    .line 9
    .line 10
    invoke-static {}, Lkcr;->d()V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Llzt;->e()Llzt;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    sget-object v0, Lmtz;->a:Lmtz;

    .line 18
    .line 19
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 24
    .line 25
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0}, Lmns;->o()V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 35
    .line 36
    check-cast v1, Lmtz;

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    iput-object p1, v1, Lmtz;->c:Ljava/lang/Object;

    .line 42
    .line 43
    const/4 p1, 0x4

    .line 44
    iput p1, v1, Lmtz;->b:I

    .line 45
    .line 46
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Lmtz;

    .line 51
    .line 52
    invoke-virtual {p2}, Lkcs;->b()Lmqg;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {p2}, Lkcs;->a()Lmnj;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-virtual {p0, p1, v0, p2, p3}, Llzt;->c(Lmtz;Lmqg;Lmnj;Landroid/content/Context;)V

    .line 61
    .line 62
    .line 63
    return-void
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method

.method public final d(Lkbc;Lkbs;)V
    .locals 4

    .line 1
    iget-object p0, p0, Lkbk;->l:Lpac;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p2}, Lkbs;->b()V

    .line 6
    .line 7
    .line 8
    sget-object p2, Leqe;->a:Llph;

    .line 9
    .line 10
    invoke-virtual {p2}, Llns;->e()Lloq;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    check-cast p2, Llpe;

    .line 15
    .line 16
    const-string v0, "onPresentSurveyFailed"

    .line 17
    .line 18
    const/16 v1, 0xa5

    .line 19
    .line 20
    const-string v2, "com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerImpl$3"

    .line 21
    .line 22
    const-string v3, "SurveyManagerImpl.java"

    .line 23
    .line 24
    invoke-interface {p2, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    check-cast p2, Llpe;

    .line 29
    .line 30
    const-string v0, "onPresentSurveyFailed errorType = %s"

    .line 31
    .line 32
    invoke-interface {p2, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, Lpac;->a:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p0, Leps;

    .line 38
    .line 39
    iget-object p0, p0, Leps;->b:Landroid/app/Activity;

    .line 40
    .line 41
    const/4 p1, 0x5

    .line 42
    invoke-static {p0, p1}, Leqe;->a(Landroid/app/Activity;I)V

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method

.method public final e(Lmpe;Ljava/lang/String;)Lkcj;
    .locals 3

    .line 1
    sget-object p0, Lkbi;->a:Lkbi;

    .line 2
    .line 3
    iget-object p0, p0, Lkbi;->c:Lbdy;

    .line 4
    .line 5
    iget-object v0, p1, Lmpe;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    iget-object v1, p1, Lmpe;->d:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v1, Landroid/content/Context;

    .line 12
    .line 13
    const-string v2, ""

    .line 14
    .line 15
    invoke-virtual {p0, v1, v0, v2, p2}, Lbdy;->v(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkcj;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    iget-object p1, p1, Lmpe;->a:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p1, Leqc;

    .line 22
    .line 23
    iput-object p1, p0, Lkcj;->f:Leqc;

    .line 24
    .line 25
    return-object p0
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method
