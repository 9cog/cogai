.class public final Lp3/w0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static a:Lp3/v0;


# direct methods
.method public static declared-synchronized a(Lp3/k0;)Lp3/o0;
    .locals 3

    const-class v0, Lp3/w0;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lp3/w0;->a:Lp3/v0;

    if-nez v1, :cond_0

    new-instance v1, Lp3/v0;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lp3/v0;-><init>(Lp3/u0;)V

    sput-object v1, Lp3/w0;->a:Lp3/v0;

    :cond_0
    sget-object v1, Lp3/w0;->a:Lp3/v0;

    invoke-virtual {v1, p0}, Lx5/e;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lp3/o0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p0

    :catchall_0
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static declared-synchronized b(Ljava/lang/String;)Lp3/o0;
    .locals 1

    const-class p0, Lp3/w0;

    monitor-enter p0

    :try_start_0
    const-string v0, "common"

    invoke-static {v0}, Lp3/k0;->d(Ljava/lang/String;)Lp3/j0;

    move-result-object v0

    invoke-virtual {v0}, Lp3/j0;->c()Lp3/k0;

    move-result-object v0

    invoke-static {v0}, Lp3/w0;->a(Lp3/k0;)Lp3/o0;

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
