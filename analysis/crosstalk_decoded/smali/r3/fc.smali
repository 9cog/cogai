.class public final Lr3/fc;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static a:Lr3/ec;


# direct methods
.method public static declared-synchronized a(Lr3/rb;)Lr3/wb;
    .locals 3

    const-class v0, Lr3/fc;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lr3/fc;->a:Lr3/ec;

    if-nez v1, :cond_0

    new-instance v1, Lr3/ec;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lr3/ec;-><init>(Lr3/dc;)V

    sput-object v1, Lr3/fc;->a:Lr3/ec;

    :cond_0
    sget-object v1, Lr3/fc;->a:Lr3/ec;

    invoke-virtual {v1, p0}, Lx5/e;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lr3/wb;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p0

    :catchall_0
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static declared-synchronized b(Ljava/lang/String;)Lr3/wb;
    .locals 1

    const-class p0, Lr3/fc;

    monitor-enter p0

    :try_start_0
    const-string v0, "vision-common"

    invoke-static {v0}, Lr3/rb;->d(Ljava/lang/String;)Lr3/qb;

    move-result-object v0

    invoke-virtual {v0}, Lr3/qb;->c()Lr3/rb;

    move-result-object v0

    invoke-static {v0}, Lr3/fc;->a(Lr3/rb;)Lr3/wb;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method
