.class public final synthetic Lgde;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lgdf;


# direct methods
.method public synthetic constructor <init>(Lgdf;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgde;->a:Lgdf;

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object p0, p0, Lgde;->a:Lgdf;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    iget-wide v2, p0, Lgdf;->b:J

    .line 9
    .line 10
    cmp-long v0, v0, v2

    .line 11
    .line 12
    if-ltz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lgdf;->b()V

    .line 15
    .line 16
    .line 17
    sget-object v0, Lgdf;->a:Llph;

    .line 18
    .line 19
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Llpe;

    .line 24
    .line 25
    const-string v1, "com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/BitmapInfoCache"

    .line 26
    .line 27
    const-string v2, "<init>"

    .line 28
    .line 29
    const-string v3, "BitmapInfoCache.java"

    .line 30
    .line 31
    const/16 v4, 0xb0

    .line 32
    .line 33
    invoke-interface {v0, v1, v2, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Llpe;

    .line 38
    .line 39
    const-string v1, "Evicting the bitmap at evictionTimeStampMs: %d"

    .line 40
    .line 41
    iget-wide v2, p0, Lgdf;->b:J

    .line 42
    .line 43
    invoke-interface {v0, v1, v2, v3}, Llpe;->u(Ljava/lang/String;J)V

    .line 44
    .line 45
    .line 46
    :cond_0
    const/4 v0, 0x0

    .line 47
    iput-object v0, p0, Lgdf;->c:Ljava/util/concurrent/ScheduledFuture;

    .line 48
    .line 49
    monitor-exit p0

    .line 50
    return-void

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    throw v0
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
