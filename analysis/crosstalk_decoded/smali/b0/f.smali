.class public final Lb0/f;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb0/f$e;
    }
.end annotation


# static fields
.field private static final a:Ln/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln/a<",
            "**>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lb0/f$b;

    invoke-direct {v0}, Lb0/f$b;-><init>()V

    sput-object v0, Lb0/f;->a:Ln/a;

    return-void
.end method

.method public static synthetic a(Lb5/a;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    invoke-static {p0, p1}, Lb0/f;->i(Lb5/a;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static b(Lb5/a;Lb0/c;Ljava/util/concurrent/Executor;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Lb5/a<",
            "TV;>;",
            "Lb0/c<",
            "-TV;>;",
            "Ljava/util/concurrent/Executor;",
            ")V"
        }
    .end annotation

    invoke-static {p1}, Lw0/h;->k(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lb0/f$e;

    invoke-direct {v0, p0, p1}, Lb0/f$e;-><init>(Ljava/util/concurrent/Future;Lb0/c;)V

    invoke-interface {p0, v0, p2}, Lb5/a;->g(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public static c(Ljava/util/Collection;)Lb5/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Collection<",
            "+",
            "Lb5/a<",
            "+TV;>;>;)",
            "Lb5/a<",
            "Ljava/util/List<",
            "TV;>;>;"
        }
    .end annotation

    new-instance v0, Lb0/h;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-static {}, La0/a;->a()Ljava/util/concurrent/Executor;

    move-result-object p0

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2, p0}, Lb0/h;-><init>(Ljava/util/List;ZLjava/util/concurrent/Executor;)V

    return-object v0
.end method

.method public static d(Ljava/util/concurrent/Future;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "TV;>;)TV;"
        }
    .end annotation

    invoke-interface {p0}, Ljava/util/concurrent/Future;->isDone()Z

    move-result v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Future was expected to be done, "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lw0/h;->n(ZLjava/lang/String;)V

    invoke-static {p0}, Lb0/f;->e(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static e(Ljava/util/concurrent/Future;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "TV;>;)TV;"
        }
    .end annotation

    const/4 v0, 0x0

    :goto_0
    :try_start_0
    invoke-interface {p0}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_0
    return-object p0

    :catchall_0
    move-exception p0

    if-eqz v0, :cond_1

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_1
    throw p0

    :catch_0
    const/4 v0, 0x1

    goto :goto_0
.end method

.method public static f(Ljava/lang/Throwable;)Lb5/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Throwable;",
            ")",
            "Lb5/a<",
            "TV;>;"
        }
    .end annotation

    new-instance v0, Lb0/g$a;

    invoke-direct {v0, p0}, Lb0/g$a;-><init>(Ljava/lang/Throwable;)V

    return-object v0
.end method

.method public static g(Ljava/lang/Throwable;)Ljava/util/concurrent/ScheduledFuture;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Throwable;",
            ")",
            "Ljava/util/concurrent/ScheduledFuture<",
            "TV;>;"
        }
    .end annotation

    new-instance v0, Lb0/g$b;

    invoke-direct {v0, p0}, Lb0/g$b;-><init>(Ljava/lang/Throwable;)V

    return-object v0
.end method

.method public static h(Ljava/lang/Object;)Lb5/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(TV;)",
            "Lb5/a<",
            "TV;>;"
        }
    .end annotation

    if-nez p0, :cond_0

    invoke-static {}, Lb0/g;->i()Lb5/a;

    move-result-object p0

    return-object p0

    :cond_0
    new-instance v0, Lb0/g$c;

    invoke-direct {v0, p0}, Lb0/g$c;-><init>(Ljava/lang/Object;)V

    return-object v0
.end method

.method private static synthetic i(Lb5/a;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 3

    sget-object v0, Lb0/f;->a:Ln/a;

    invoke-static {}, La0/a;->a()Ljava/util/concurrent/Executor;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v2, p0, v0, p1, v1}, Lb0/f;->m(ZLb5/a;Ln/a;Landroidx/concurrent/futures/c$a;Ljava/util/concurrent/Executor;)V

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "nonCancellationPropagating["

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, "]"

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static j(Lb5/a;)Lb5/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Lb5/a<",
            "TV;>;)",
            "Lb5/a<",
            "TV;>;"
        }
    .end annotation

    invoke-static {p0}, Lw0/h;->k(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {p0}, Ljava/util/concurrent/Future;->isDone()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    new-instance v0, Lb0/e;

    invoke-direct {v0, p0}, Lb0/e;-><init>(Lb5/a;)V

    invoke-static {v0}, Landroidx/concurrent/futures/c;->a(Landroidx/concurrent/futures/c$c;)Lb5/a;

    move-result-object p0

    return-object p0
.end method

.method public static k(Lb5/a;Landroidx/concurrent/futures/c$a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Lb5/a<",
            "TV;>;",
            "Landroidx/concurrent/futures/c$a<",
            "TV;>;)V"
        }
    .end annotation

    sget-object v0, Lb0/f;->a:Ln/a;

    invoke-static {}, La0/a;->a()Ljava/util/concurrent/Executor;

    move-result-object v1

    invoke-static {p0, v0, p1, v1}, Lb0/f;->l(Lb5/a;Ln/a;Landroidx/concurrent/futures/c$a;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public static l(Lb5/a;Ln/a;Landroidx/concurrent/futures/c$a;Ljava/util/concurrent/Executor;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<I:",
            "Ljava/lang/Object;",
            "O:",
            "Ljava/lang/Object;",
            ">(",
            "Lb5/a<",
            "TI;>;",
            "Ln/a<",
            "-TI;+TO;>;",
            "Landroidx/concurrent/futures/c$a<",
            "TO;>;",
            "Ljava/util/concurrent/Executor;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x1

    invoke-static {v0, p0, p1, p2, p3}, Lb0/f;->m(ZLb5/a;Ln/a;Landroidx/concurrent/futures/c$a;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method private static m(ZLb5/a;Ln/a;Landroidx/concurrent/futures/c$a;Ljava/util/concurrent/Executor;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<I:",
            "Ljava/lang/Object;",
            "O:",
            "Ljava/lang/Object;",
            ">(Z",
            "Lb5/a<",
            "TI;>;",
            "Ln/a<",
            "-TI;+TO;>;",
            "Landroidx/concurrent/futures/c$a<",
            "TO;>;",
            "Ljava/util/concurrent/Executor;",
            ")V"
        }
    .end annotation

    invoke-static {p1}, Lw0/h;->k(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p2}, Lw0/h;->k(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p3}, Lw0/h;->k(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p4}, Lw0/h;->k(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lb0/f$c;

    invoke-direct {v0, p3, p2}, Lb0/f$c;-><init>(Landroidx/concurrent/futures/c$a;Ln/a;)V

    invoke-static {p1, v0, p4}, Lb0/f;->b(Lb5/a;Lb0/c;Ljava/util/concurrent/Executor;)V

    if-eqz p0, :cond_0

    new-instance p0, Lb0/f$d;

    invoke-direct {p0, p1}, Lb0/f$d;-><init>(Lb5/a;)V

    invoke-static {}, La0/a;->a()Ljava/util/concurrent/Executor;

    move-result-object p1

    invoke-virtual {p3, p0, p1}, Landroidx/concurrent/futures/c$a;->a(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    :cond_0
    return-void
.end method

.method public static n(Ljava/util/Collection;)Lb5/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Collection<",
            "+",
            "Lb5/a<",
            "+TV;>;>;)",
            "Lb5/a<",
            "Ljava/util/List<",
            "TV;>;>;"
        }
    .end annotation

    new-instance v0, Lb0/h;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-static {}, La0/a;->a()Ljava/util/concurrent/Executor;

    move-result-object p0

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, p0}, Lb0/h;-><init>(Ljava/util/List;ZLjava/util/concurrent/Executor;)V

    return-object v0
.end method

.method public static o(Lb5/a;Ln/a;Ljava/util/concurrent/Executor;)Lb5/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<I:",
            "Ljava/lang/Object;",
            "O:",
            "Ljava/lang/Object;",
            ">(",
            "Lb5/a<",
            "TI;>;",
            "Ln/a<",
            "-TI;+TO;>;",
            "Ljava/util/concurrent/Executor;",
            ")",
            "Lb5/a<",
            "TO;>;"
        }
    .end annotation

    invoke-static {p1}, Lw0/h;->k(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lb0/f$a;

    invoke-direct {v0, p1}, Lb0/f$a;-><init>(Ln/a;)V

    invoke-static {p0, v0, p2}, Lb0/f;->p(Lb5/a;Lb0/a;Ljava/util/concurrent/Executor;)Lb5/a;

    move-result-object p0

    return-object p0
.end method

.method public static p(Lb5/a;Lb0/a;Ljava/util/concurrent/Executor;)Lb5/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<I:",
            "Ljava/lang/Object;",
            "O:",
            "Ljava/lang/Object;",
            ">(",
            "Lb5/a<",
            "TI;>;",
            "Lb0/a<",
            "-TI;+TO;>;",
            "Ljava/util/concurrent/Executor;",
            ")",
            "Lb5/a<",
            "TO;>;"
        }
    .end annotation

    new-instance v0, Lb0/b;

    invoke-direct {v0, p1, p0}, Lb0/b;-><init>(Lb0/a;Lb5/a;)V

    invoke-interface {p0, v0, p2}, Lb5/a;->g(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-object v0
.end method
