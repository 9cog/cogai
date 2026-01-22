.class public final Lhmb;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Ljava/lang/Object;

.field public static b:Landroid/os/HandlerThread;

.field public static h:Lhmb;


# instance fields
.field public final c:Ljava/util/HashMap;

.field public final d:Landroid/content/Context;

.field public volatile e:Landroid/os/Handler;

.field public final f:J

.field public volatile g:Ljava/util/concurrent/Executor;

.field private final i:Lhmd;

.field private final j:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lhmb;->a:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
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
    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lhmb;->c:Ljava/util/HashMap;

    .line 3
    new-instance v0, Lhmd;

    invoke-direct {v0, p0}, Lhmd;-><init>(Lhmb;)V

    iput-object v0, p0, Lhmb;->i:Lhmd;

    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lhmb;->d:Landroid/content/Context;

    new-instance p1, Lhng;

    .line 5
    invoke-direct {p1, p2, v0}, Lhng;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    iput-object p1, p0, Lhmb;->e:Landroid/os/Handler;

    sget-object p1, Lhmz;->b:Lhmz;

    if-nez p1, :cond_1

    sget-object p1, Lhmz;->a:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    sget-object p2, Lhmz;->b:Lhmz;

    if-nez p2, :cond_0

    new-instance p2, Lhmz;

    .line 6
    invoke-direct {p2}, Lhmz;-><init>()V

    sput-object p2, Lhmz;->b:Lhmz;

    .line 7
    :cond_0
    monitor-exit p1

    goto :goto_0

    :catchall_0
    move-exception p0

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    :cond_1
    :goto_0
    sget-object p1, Lhmz;->b:Lhmz;

    .line 8
    invoke-static {p1}, Lgrx;->n(Ljava/lang/Object;)V

    const-wide/16 p1, 0x1388

    iput-wide p1, p0, Lhmb;->j:J

    const-wide/32 p1, 0x493e0

    iput-wide p1, p0, Lhmb;->f:J

    const/4 p1, 0x0

    iput-object p1, p0, Lhmb;->g:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Landroid/content/ServiceConnection;Z)V
    .locals 3

    .line 1
    new-instance p3, Lhma;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p3, p1, v0}, Lhma;-><init>(Ljava/lang/String;Z)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lhmb;->c:Ljava/util/HashMap;

    .line 8
    .line 9
    monitor-enter p1

    .line 10
    :try_start_0
    iget-object v1, p0, Lhmb;->c:Ljava/util/HashMap;

    .line 11
    .line 12
    invoke-virtual {v1, p3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lhmc;

    .line 17
    .line 18
    if-eqz v1, :cond_2

    .line 19
    .line 20
    invoke-virtual {v1, p2}, Lhmc;->a(Landroid/content/ServiceConnection;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    iget-object v2, v1, Lhmc;->a:Ljava/util/Map;

    .line 27
    .line 28
    invoke-interface {v2, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Lhmc;->b()Z

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    if-eqz p2, :cond_0

    .line 36
    .line 37
    iget-object p2, p0, Lhmb;->e:Landroid/os/Handler;

    .line 38
    .line 39
    invoke-virtual {p2, v0, p3}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    iget-object p3, p0, Lhmb;->e:Landroid/os/Handler;

    .line 44
    .line 45
    iget-wide v0, p0, Lhmb;->j:J

    .line 46
    .line 47
    invoke-virtual {p3, p2, v0, v1}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 48
    .line 49
    .line 50
    :cond_0
    monitor-exit p1

    .line 51
    return-void

    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    iget-object p2, p3, Lhma;->b:Ljava/lang/String;

    .line 55
    .line 56
    const-string p3, "Trying to unbind a GmsServiceConnection  that was not bound before.  config="

    .line 57
    .line 58
    invoke-static {p2, p3}, La;->aq(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-direct {p0, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p0

    .line 66
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 67
    .line 68
    iget-object p2, p3, Lhma;->b:Ljava/lang/String;

    .line 69
    .line 70
    const-string p3, "Nonexistent connection status for service config: "

    .line 71
    .line 72
    invoke-static {p2, p3}, La;->aq(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-direct {p0, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw p0

    .line 80
    :catchall_0
    move-exception p0

    .line 81
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    throw p0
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
