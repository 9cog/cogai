.class final Lnnh;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lnrs;


# static fields
.field public static final synthetic c:I


# instance fields
.field public final a:Ljava/util/List;

.field public final b:Lnud;

.field private final d:Ljava/net/SocketAddress;

.field private e:Lnxe;

.field private f:Z

.field private g:Ljava/util/concurrent/ScheduledExecutorService;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lj$/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Lj$/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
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

.method public constructor <init>(Lnnj;Ljava/util/List;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lnnj;->a:Ljava/net/SocketAddress;

    .line 5
    .line 6
    iput-object v0, p0, Lnnh;->d:Ljava/net/SocketAddress;

    .line 7
    .line 8
    iget-object p1, p1, Lnnj;->b:Lnud;

    .line 9
    .line 10
    iput-object p1, p0, Lnnh;->b:Lnud;

    .line 11
    .line 12
    const-string p1, "streamTracerFactories"

    .line 13
    .line 14
    invoke-static {p2, p1}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-static {p2}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lnnh;->a:Ljava/util/List;

    .line 22
    .line 23
    return-void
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
.method final declared-synchronized a(Lnnv;)Lnxi;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lnnh;->f:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    :try_start_1
    iget-object v0, p0, Lnnh;->e:Lnxe;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Lnxe;->a(Lnxh;)Lnxi;

    .line 12
    .line 13
    .line 14
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    monitor-exit p0

    .line 16
    return-object p1

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 19
    throw p1
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final b()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lnnh;->d:Ljava/net/SocketAddress;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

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

.method public final d()V
    .locals 2

    .line 1
    iget-object v0, p0, Lnnh;->d:Ljava/net/SocketAddress;

    .line 2
    .line 3
    check-cast v0, Lnnd;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lnnd;->b(Lnnh;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lnnh;->b:Lnud;

    .line 9
    .line 10
    iget-object v1, p0, Lnnh;->g:Ljava/util/concurrent/ScheduledExecutorService;

    .line 11
    .line 12
    invoke-interface {v0, v1}, Lnud;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, Lnnh;->g:Ljava/util/concurrent/ScheduledExecutorService;

    .line 17
    .line 18
    monitor-enter p0

    .line 19
    const/4 v0, 0x1

    .line 20
    :try_start_0
    iput-boolean v0, p0, Lnnh;->f:Z

    .line 21
    .line 22
    iget-object v0, p0, Lnnh;->e:Lnxe;

    .line 23
    .line 24
    invoke-interface {v0}, Lnxe;->c()V

    .line 25
    .line 26
    .line 27
    monitor-exit p0

    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    throw v0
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

.method public final e(Lnxe;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lnnh;->e:Lnxe;

    .line 2
    .line 3
    iget-object p1, p0, Lnnh;->b:Lnud;

    .line 4
    .line 5
    invoke-interface {p1}, Lnud;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ljava/util/concurrent/ScheduledExecutorService;

    .line 10
    .line 11
    iput-object p1, p0, Lnnh;->g:Ljava/util/concurrent/ScheduledExecutorService;

    .line 12
    .line 13
    iget-object p1, p0, Lnnh;->d:Ljava/net/SocketAddress;

    .line 14
    .line 15
    check-cast p1, Lnnd;

    .line 16
    .line 17
    invoke-virtual {p1, p0}, Lnnd;->c(Lnnh;)V

    .line 18
    .line 19
    .line 20
    return-void
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {p0}, Lhgz;->aA(Ljava/lang/Object;)Lkzh;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "listenAddress"

    .line 6
    .line 7
    iget-object p0, p0, Lnnh;->d:Ljava/net/SocketAddress;

    .line 8
    .line 9
    invoke-virtual {v0, v1, p0}, Lkzh;->b(Ljava/lang/String;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lkzh;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
    .line 17
    .line 18
.end method
