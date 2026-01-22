.class final Lw3/l0;
.super Lw3/l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<TResult:",
        "Ljava/lang/Object;",
        ">",
        "Lw3/l<",
        "TTResult;>;"
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/Object;

.field private final b:Lw3/h0;

.field private c:Z

.field private volatile d:Z

.field private e:Ljava/lang/Object;

.field private f:Ljava/lang/Exception;


# direct methods
.method constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lw3/l;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lw3/l0;->a:Ljava/lang/Object;

    new-instance v0, Lw3/h0;

    invoke-direct {v0}, Lw3/h0;-><init>()V

    iput-object v0, p0, Lw3/l0;->b:Lw3/h0;

    return-void
.end method

.method private final t()V
    .locals 2

    iget-boolean v0, p0, Lw3/l0;->c:Z

    const-string v1, "Task is not yet complete"

    invoke-static {v0, v1}, Lb3/r;->o(ZLjava/lang/Object;)V

    return-void
.end method

.method private final u()V
    .locals 2

    iget-boolean v0, p0, Lw3/l0;->d:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/util/concurrent/CancellationException;

    const-string v1, "Task is already canceled."

    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private final v()V
    .locals 1

    iget-boolean v0, p0, Lw3/l0;->c:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-static {p0}, Lw3/d;->a(Lw3/l;)Ljava/lang/IllegalStateException;

    move-result-object v0

    throw v0
.end method

.method private final w()V
    .locals 2

    iget-object v0, p0, Lw3/l0;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lw3/l0;->c:Z

    if-nez v1, :cond_0

    monitor-exit v0

    return-void

    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, p0, Lw3/l0;->b:Lw3/h0;

    invoke-virtual {v0, p0}, Lw3/h0;->b(Lw3/l;)V

    return-void

    :catchall_0
    move-exception v1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method


# virtual methods
.method public final a(Ljava/util/concurrent/Executor;Lw3/e;)Lw3/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            "Lw3/e;",
            ")",
            "Lw3/l<",
            "TTResult;>;"
        }
    .end annotation

    new-instance v0, Lw3/x;

    invoke-direct {v0, p1, p2}, Lw3/x;-><init>(Ljava/util/concurrent/Executor;Lw3/e;)V

    iget-object p1, p0, Lw3/l0;->b:Lw3/h0;

    invoke-virtual {p1, v0}, Lw3/h0;->a(Lw3/g0;)V

    invoke-direct {p0}, Lw3/l0;->w()V

    return-object p0
.end method

.method public final b(Ljava/util/concurrent/Executor;Lw3/f;)Lw3/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            "Lw3/f<",
            "TTResult;>;)",
            "Lw3/l<",
            "TTResult;>;"
        }
    .end annotation

    new-instance v0, Lw3/z;

    invoke-direct {v0, p1, p2}, Lw3/z;-><init>(Ljava/util/concurrent/Executor;Lw3/f;)V

    iget-object p1, p0, Lw3/l0;->b:Lw3/h0;

    invoke-virtual {p1, v0}, Lw3/h0;->a(Lw3/g0;)V

    invoke-direct {p0}, Lw3/l0;->w()V

    return-object p0
.end method

.method public final c(Lw3/f;)Lw3/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw3/f<",
            "TTResult;>;)",
            "Lw3/l<",
            "TTResult;>;"
        }
    .end annotation

    sget-object v0, Lw3/n;->a:Ljava/util/concurrent/Executor;

    new-instance v1, Lw3/z;

    invoke-direct {v1, v0, p1}, Lw3/z;-><init>(Ljava/util/concurrent/Executor;Lw3/f;)V

    iget-object p1, p0, Lw3/l0;->b:Lw3/h0;

    invoke-virtual {p1, v1}, Lw3/h0;->a(Lw3/g0;)V

    invoke-direct {p0}, Lw3/l0;->w()V

    return-object p0
.end method

.method public final d(Ljava/util/concurrent/Executor;Lw3/g;)Lw3/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            "Lw3/g;",
            ")",
            "Lw3/l<",
            "TTResult;>;"
        }
    .end annotation

    new-instance v0, Lw3/b0;

    invoke-direct {v0, p1, p2}, Lw3/b0;-><init>(Ljava/util/concurrent/Executor;Lw3/g;)V

    iget-object p1, p0, Lw3/l0;->b:Lw3/h0;

    invoke-virtual {p1, v0}, Lw3/h0;->a(Lw3/g0;)V

    invoke-direct {p0}, Lw3/l0;->w()V

    return-object p0
.end method

.method public final e(Lw3/g;)Lw3/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw3/g;",
            ")",
            "Lw3/l<",
            "TTResult;>;"
        }
    .end annotation

    sget-object v0, Lw3/n;->a:Ljava/util/concurrent/Executor;

    invoke-virtual {p0, v0, p1}, Lw3/l0;->d(Ljava/util/concurrent/Executor;Lw3/g;)Lw3/l;

    return-object p0
.end method

.method public final f(Ljava/util/concurrent/Executor;Lw3/h;)Lw3/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            "Lw3/h<",
            "-TTResult;>;)",
            "Lw3/l<",
            "TTResult;>;"
        }
    .end annotation

    new-instance v0, Lw3/d0;

    invoke-direct {v0, p1, p2}, Lw3/d0;-><init>(Ljava/util/concurrent/Executor;Lw3/h;)V

    iget-object p1, p0, Lw3/l0;->b:Lw3/h0;

    invoke-virtual {p1, v0}, Lw3/h0;->a(Lw3/g0;)V

    invoke-direct {p0}, Lw3/l0;->w()V

    return-object p0
.end method

.method public final g(Lw3/h;)Lw3/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw3/h<",
            "-TTResult;>;)",
            "Lw3/l<",
            "TTResult;>;"
        }
    .end annotation

    sget-object v0, Lw3/n;->a:Ljava/util/concurrent/Executor;

    invoke-virtual {p0, v0, p1}, Lw3/l0;->f(Ljava/util/concurrent/Executor;Lw3/h;)Lw3/l;

    return-object p0
.end method

.method public final h(Ljava/util/concurrent/Executor;Lw3/c;)Lw3/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TContinuationResult:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Executor;",
            "Lw3/c<",
            "TTResult;TTContinuationResult;>;)",
            "Lw3/l<",
            "TTContinuationResult;>;"
        }
    .end annotation

    new-instance v0, Lw3/l0;

    invoke-direct {v0}, Lw3/l0;-><init>()V

    new-instance v1, Lw3/v;

    invoke-direct {v1, p1, p2, v0}, Lw3/v;-><init>(Ljava/util/concurrent/Executor;Lw3/c;Lw3/l0;)V

    iget-object p1, p0, Lw3/l0;->b:Lw3/h0;

    invoke-virtual {p1, v1}, Lw3/h0;->a(Lw3/g0;)V

    invoke-direct {p0}, Lw3/l0;->w()V

    return-object v0
.end method

.method public final i()Ljava/lang/Exception;
    .locals 2

    iget-object v0, p0, Lw3/l0;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lw3/l0;->f:Ljava/lang/Exception;

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final j()Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TTResult;"
        }
    .end annotation

    iget-object v0, p0, Lw3/l0;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-direct {p0}, Lw3/l0;->t()V

    invoke-direct {p0}, Lw3/l0;->u()V

    iget-object v1, p0, Lw3/l0;->f:Ljava/lang/Exception;

    if-nez v1, :cond_0

    iget-object v1, p0, Lw3/l0;->e:Ljava/lang/Object;

    monitor-exit v0

    return-object v1

    :cond_0
    new-instance v2, Lw3/j;

    invoke-direct {v2, v1}, Lw3/j;-><init>(Ljava/lang/Throwable;)V

    throw v2

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final k()Z
    .locals 1

    iget-boolean v0, p0, Lw3/l0;->d:Z

    return v0
.end method

.method public final l()Z
    .locals 2

    iget-object v0, p0, Lw3/l0;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lw3/l0;->c:Z

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final m()Z
    .locals 3

    iget-object v0, p0, Lw3/l0;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lw3/l0;->c:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    iget-boolean v1, p0, Lw3/l0;->d:Z

    if-nez v1, :cond_0

    iget-object v1, p0, Lw3/l0;->f:Ljava/lang/Exception;

    if-nez v1, :cond_0

    const/4 v2, 0x1

    :cond_0
    monitor-exit v0

    return v2

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final n(Lw3/k;)Lw3/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TContinuationResult:",
            "Ljava/lang/Object;",
            ">(",
            "Lw3/k<",
            "TTResult;TTContinuationResult;>;)",
            "Lw3/l<",
            "TTContinuationResult;>;"
        }
    .end annotation

    sget-object v0, Lw3/n;->a:Ljava/util/concurrent/Executor;

    new-instance v1, Lw3/l0;

    invoke-direct {v1}, Lw3/l0;-><init>()V

    new-instance v2, Lw3/f0;

    invoke-direct {v2, v0, p1, v1}, Lw3/f0;-><init>(Ljava/util/concurrent/Executor;Lw3/k;Lw3/l0;)V

    iget-object p1, p0, Lw3/l0;->b:Lw3/h0;

    invoke-virtual {p1, v2}, Lw3/h0;->a(Lw3/g0;)V

    invoke-direct {p0}, Lw3/l0;->w()V

    return-object v1
.end method

.method public final o(Ljava/lang/Exception;)V
    .locals 2

    const-string v0, "Exception must not be null"

    invoke-static {p1, v0}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lw3/l0;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-direct {p0}, Lw3/l0;->v()V

    const/4 v1, 0x1

    iput-boolean v1, p0, Lw3/l0;->c:Z

    iput-object p1, p0, Lw3/l0;->f:Ljava/lang/Exception;

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lw3/l0;->b:Lw3/h0;

    invoke-virtual {p1, p0}, Lw3/h0;->b(Lw3/l;)V

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final p(Ljava/lang/Object;)V
    .locals 2

    iget-object v0, p0, Lw3/l0;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-direct {p0}, Lw3/l0;->v()V

    const/4 v1, 0x1

    iput-boolean v1, p0, Lw3/l0;->c:Z

    iput-object p1, p0, Lw3/l0;->e:Ljava/lang/Object;

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lw3/l0;->b:Lw3/h0;

    invoke-virtual {p1, p0}, Lw3/h0;->b(Lw3/l;)V

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final q()Z
    .locals 2

    iget-object v0, p0, Lw3/l0;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lw3/l0;->c:Z

    if-eqz v1, :cond_0

    monitor-exit v0

    const/4 v0, 0x0

    return v0

    :cond_0
    const/4 v1, 0x1

    iput-boolean v1, p0, Lw3/l0;->c:Z

    iput-boolean v1, p0, Lw3/l0;->d:Z

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, p0, Lw3/l0;->b:Lw3/h0;

    invoke-virtual {v0, p0}, Lw3/h0;->b(Lw3/l;)V

    return v1

    :catchall_0
    move-exception v1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method public final r(Ljava/lang/Exception;)Z
    .locals 2

    const-string v0, "Exception must not be null"

    invoke-static {p1, v0}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lw3/l0;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lw3/l0;->c:Z

    if-eqz v1, :cond_0

    monitor-exit v0

    const/4 p1, 0x0

    return p1

    :cond_0
    const/4 v1, 0x1

    iput-boolean v1, p0, Lw3/l0;->c:Z

    iput-object p1, p0, Lw3/l0;->f:Ljava/lang/Exception;

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lw3/l0;->b:Lw3/h0;

    invoke-virtual {p1, p0}, Lw3/h0;->b(Lw3/l;)V

    return v1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final s(Ljava/lang/Object;)Z
    .locals 2

    iget-object v0, p0, Lw3/l0;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lw3/l0;->c:Z

    if-eqz v1, :cond_0

    monitor-exit v0

    const/4 p1, 0x0

    return p1

    :cond_0
    const/4 v1, 0x1

    iput-boolean v1, p0, Lw3/l0;->c:Z

    iput-object p1, p0, Lw3/l0;->e:Ljava/lang/Object;

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lw3/l0;->b:Lw3/h0;

    invoke-virtual {p1, p0}, Lw3/h0;->b(Lw3/l;)V

    return v1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
