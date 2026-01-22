.class public final Lq3/di;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static a:Lq3/ci;


# direct methods
.method public static declared-synchronized a(Lq3/jh;)Lq3/rh;
    .locals 3

    const-class v0, Lq3/di;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lq3/di;->a:Lq3/ci;

    if-nez v1, :cond_0

    new-instance v1, Lq3/ci;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lq3/ci;-><init>(Lq3/bi;)V

    sput-object v1, Lq3/di;->a:Lq3/ci;

    :cond_0
    sget-object v1, Lq3/di;->a:Lq3/ci;

    invoke-virtual {v1, p0}, Lx5/e;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lq3/rh;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p0

    :catchall_0
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static declared-synchronized b(Ljava/lang/String;)Lq3/rh;
    .locals 1

    const-class v0, Lq3/di;

    monitor-enter v0

    :try_start_0
    invoke-static {p0}, Lq3/jh;->d(Ljava/lang/String;)Lq3/ih;

    move-result-object p0

    invoke-virtual {p0}, Lq3/ih;->c()Lq3/jh;

    move-result-object p0

    invoke-static {p0}, Lq3/di;->a(Lq3/jh;)Lq3/rh;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p0

    :catchall_0
    move-exception p0

    monitor-exit v0

    throw p0
.end method
