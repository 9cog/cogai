.class public abstract Lx5/k;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected final a:Lx5/o;

.field private final b:Ljava/util/concurrent/atomic/AtomicInteger;

.field private final c:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    iput-object v0, p0, Lx5/k;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lx5/k;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v0, Lx5/o;

    invoke-direct {v0}, Lx5/o;-><init>()V

    iput-object v0, p0, Lx5/k;->a:Lx5/o;

    return-void
.end method


# virtual methods
.method public a(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Callable;Lw3/a;)Lw3/l;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Executor;",
            "Ljava/util/concurrent/Callable<",
            "TT;>;",
            "Lw3/a;",
            ")",
            "Lw3/l<",
            "TT;>;"
        }
    .end annotation

    iget-object v0, p0, Lx5/k;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    if-lez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Lb3/r;->n(Z)V

    invoke-virtual {p3}, Lw3/a;->a()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {}, Lw3/o;->b()Lw3/l;

    move-result-object p1

    return-object p1

    :cond_1
    new-instance v3, Lw3/b;

    invoke-direct {v3}, Lw3/b;-><init>()V

    new-instance v6, Lw3/m;

    invoke-virtual {v3}, Lw3/b;->b()Lw3/a;

    move-result-object v0

    invoke-direct {v6, v0}, Lw3/m;-><init>(Lw3/a;)V

    new-instance v7, Lx5/z;

    invoke-direct {v7, p1, p3, v3, v6}, Lx5/z;-><init>(Ljava/util/concurrent/Executor;Lw3/a;Lw3/b;Lw3/m;)V

    iget-object p1, p0, Lx5/k;->a:Lx5/o;

    new-instance v8, Lx5/a0;

    move-object v0, v8

    move-object v1, p0

    move-object v2, p3

    move-object v4, p2

    move-object v5, v6

    invoke-direct/range {v0 .. v5}, Lx5/a0;-><init>(Lx5/k;Lw3/a;Lw3/b;Ljava/util/concurrent/Callable;Lw3/m;)V

    invoke-virtual {p1, v7, v8}, Lx5/o;->a(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V

    invoke-virtual {v6}, Lw3/m;->a()Lw3/l;

    move-result-object p1

    return-object p1
.end method

.method public abstract b()V
.end method

.method public c()V
    .locals 1

    iget-object v0, p0, Lx5/k;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    return-void
.end method

.method protected abstract d()V
.end method

.method public e(Ljava/util/concurrent/Executor;)V
    .locals 0

    invoke-virtual {p0, p1}, Lx5/k;->f(Ljava/util/concurrent/Executor;)Lw3/l;

    return-void
.end method

.method public f(Ljava/util/concurrent/Executor;)Lw3/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            ")",
            "Lw3/l<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lx5/k;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    if-lez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Lb3/r;->n(Z)V

    new-instance v0, Lw3/m;

    invoke-direct {v0}, Lw3/m;-><init>()V

    iget-object v1, p0, Lx5/k;->a:Lx5/o;

    new-instance v2, Lx5/y;

    invoke-direct {v2, p0, v0}, Lx5/y;-><init>(Lx5/k;Lw3/m;)V

    invoke-virtual {v1, p1, v2}, Lx5/o;->a(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V

    invoke-virtual {v0}, Lw3/m;->a()Lw3/l;

    move-result-object p1

    return-object p1
.end method

.method final synthetic g(Lw3/a;Lw3/b;Ljava/util/concurrent/Callable;Lw3/m;)V
    .locals 3

    invoke-virtual {p1}, Lw3/a;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p2}, Lw3/b;->a()V

    return-void

    :cond_0
    :try_start_0
    iget-object v0, p0, Lx5/k;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lx5/k;->b()V

    iget-object v0, p0, Lx5/k;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :cond_1
    invoke-virtual {p1}, Lw3/a;->a()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p2}, Lw3/b;->a()V

    return-void

    :cond_2
    invoke-interface {p3}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object p3
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-virtual {p1}, Lw3/a;->a()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p2}, Lw3/b;->a()V

    return-void

    :cond_3
    invoke-virtual {p4, p3}, Lw3/m;->c(Ljava/lang/Object;)V

    return-void

    :catch_0
    move-exception p3

    goto :goto_0

    :catch_1
    move-exception p3

    new-instance v0, Lt5/a;

    const-string v1, "Internal error has occurred when executing ML Kit tasks"

    const/16 v2, 0xd

    invoke-direct {v0, v1, v2, p3}, Lt5/a;-><init>(Ljava/lang/String;ILjava/lang/Throwable;)V

    throw v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :goto_0
    invoke-virtual {p1}, Lw3/a;->a()Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-virtual {p2}, Lw3/b;->a()V

    return-void

    :cond_4
    invoke-virtual {p4, p3}, Lw3/m;->b(Ljava/lang/Exception;)V

    return-void
.end method

.method final synthetic h(Lw3/m;)V
    .locals 3

    iget-object v0, p0, Lx5/k;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    move-result v0

    const/4 v1, 0x0

    if-ltz v0, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    invoke-static {v2}, Lb3/r;->n(Z)V

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lx5/k;->d()V

    iget-object v0, p0, Lx5/k;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :cond_1
    invoke-static {}, Lp3/e0;->a()V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lw3/m;->c(Ljava/lang/Object;)V

    return-void
.end method
