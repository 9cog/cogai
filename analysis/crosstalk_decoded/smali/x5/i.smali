.class public Lx5/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final b:Ljava/lang/Object;

.field private static c:Lx5/i;


# instance fields
.field private a:Lc5/m;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lx5/i;->b:Ljava/lang/Object;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static c()Lx5/i;
    .locals 3

    sget-object v0, Lx5/i;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lx5/i;->c:Lx5/i;

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const-string v2, "MlKitContext has not been initialized"

    invoke-static {v1, v2}, Lb3/r;->o(ZLjava/lang/Object;)V

    sget-object v1, Lx5/i;->c:Lx5/i;

    invoke-static {v1}, Lb3/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lx5/i;

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public static d(Landroid/content/Context;)Lx5/i;
    .locals 7

    sget-object v0, Lx5/i;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lx5/i;->c:Lx5/i;

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-nez v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const-string v4, "MlKitContext is already initialized"

    invoke-static {v1, v4}, Lb3/r;->o(ZLjava/lang/Object;)V

    new-instance v1, Lx5/i;

    invoke-direct {v1}, Lx5/i;-><init>()V

    sput-object v1, Lx5/i;->c:Lx5/i;

    invoke-static {p0}, Lx5/i;->e(Landroid/content/Context;)Landroid/content/Context;

    move-result-object p0

    const-class v4, Lcom/google/mlkit/common/internal/MlKitComponentDiscoveryService;

    invoke-static {p0, v4}, Lc5/f;->b(Landroid/content/Context;Ljava/lang/Class;)Lc5/f;

    move-result-object v4

    invoke-virtual {v4}, Lc5/f;->a()Ljava/util/List;

    move-result-object v4

    sget-object v5, Lw3/n;->a:Ljava/util/concurrent/Executor;

    invoke-static {v5}, Lc5/m;->e(Ljava/util/concurrent/Executor;)Lc5/m$b;

    move-result-object v5

    invoke-virtual {v5, v4}, Lc5/m$b;->b(Ljava/util/Collection;)Lc5/m$b;

    move-result-object v4

    const-class v5, Landroid/content/Context;

    new-array v6, v3, [Ljava/lang/Class;

    invoke-static {p0, v5, v6}, Lc5/c;->l(Ljava/lang/Object;Ljava/lang/Class;[Ljava/lang/Class;)Lc5/c;

    move-result-object p0

    invoke-virtual {v4, p0}, Lc5/m$b;->a(Lc5/c;)Lc5/m$b;

    move-result-object p0

    const-class v4, Lx5/i;

    new-array v3, v3, [Ljava/lang/Class;

    invoke-static {v1, v4, v3}, Lc5/c;->l(Ljava/lang/Object;Ljava/lang/Class;[Ljava/lang/Class;)Lc5/c;

    move-result-object v3

    invoke-virtual {p0, v3}, Lc5/m$b;->a(Lc5/c;)Lc5/m$b;

    move-result-object p0

    invoke-virtual {p0}, Lc5/m$b;->c()Lc5/m;

    move-result-object p0

    iput-object p0, v1, Lx5/i;->a:Lc5/m;

    invoke-virtual {p0, v2}, Lc5/m;->h(Z)V

    sget-object p0, Lx5/i;->c:Lx5/i;

    monitor-exit v0

    return-object p0

    :catchall_0
    move-exception p0

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0
.end method

.method private static e(Landroid/content/Context;)Landroid/content/Context;
    .locals 1

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    return-object p0
.end method


# virtual methods
.method public a(Ljava/lang/Class;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    sget-object v0, Lx5/i;->c:Lx5/i;

    if-ne v0, p0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string v1, "MlKitContext has been deleted"

    invoke-static {v0, v1}, Lb3/r;->o(ZLjava/lang/Object;)V

    iget-object v0, p0, Lx5/i;->a:Lc5/m;

    invoke-static {v0}, Lb3/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lx5/i;->a:Lc5/m;

    invoke-virtual {v0, p1}, Lc5/m;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public b()Landroid/content/Context;
    .locals 1

    const-class v0, Landroid/content/Context;

    invoke-virtual {p0, v0}, Lx5/i;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    return-object v0
.end method
