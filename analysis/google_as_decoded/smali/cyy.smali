.class public Lcyy;
.super Lace;
.source "PG"


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Labl;

.field public final c:Labl;

.field public final d:Ljava/util/concurrent/ScheduledExecutorService;

.field public e:Ljava/util/concurrent/ScheduledFuture;

.field private f:Ljava/util/function/Function;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcyy;->a:Llph;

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

.method public constructor <init>(Labs;Ljava/util/concurrent/ScheduledExecutorService;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lace;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "isModelAvailable"

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Labs;->a(Ljava/lang/String;)Labl;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcyy;->b:Labl;

    .line 11
    .line 12
    const-string v0, "isVBModelAvailable"

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Labs;->a(Ljava/lang/String;)Labl;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lcyy;->c:Labl;

    .line 19
    .line 20
    iput-object p2, p0, Lcyy;->d:Ljava/util/concurrent/ScheduledExecutorService;

    .line 21
    .line 22
    return-void
    .line 23
    .line 24
    .line 25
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


# virtual methods
.method public final declared-synchronized a()Ljava/util/function/Function;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcyy;->f:Ljava/util/function/Function;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-object v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw v0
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

.method public final b(Lcrk;Lcly;)V
    .locals 2

    .line 1
    new-instance v0, Lcja;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcja;-><init>(Lcrk;Lcly;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcja;->a()Lman;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcyu;

    .line 11
    .line 12
    invoke-direct {v1, p0, p1, p2}, Lcyu;-><init>(Lcyy;Lcrk;Lcly;)V

    .line 13
    .line 14
    .line 15
    iget-object p2, p0, Lcyy;->d:Ljava/util/concurrent/ScheduledExecutorService;

    .line 16
    .line 17
    invoke-static {v0, v1, p2}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p1}, Lcrk;->e()Lman;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    new-instance p2, Lcyv;

    .line 25
    .line 26
    invoke-direct {p2, p0}, Lcyv;-><init>(Lcyy;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lcyy;->d:Ljava/util/concurrent/ScheduledExecutorService;

    .line 30
    .line 31
    invoke-static {p1, p2, p0}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 32
    .line 33
    .line 34
    return-void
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

.method public final declared-synchronized d(Ljava/util/function/Function;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Lcyy;->f:Ljava/util/function/Function;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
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
