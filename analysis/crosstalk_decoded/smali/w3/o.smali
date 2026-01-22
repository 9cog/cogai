.class public final Lw3/o;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Lw3/l;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TResult:",
            "Ljava/lang/Object;",
            ">(",
            "Lw3/l<",
            "TTResult;>;)TTResult;"
        }
    .end annotation

    invoke-static {}, Lb3/r;->i()V

    invoke-static {}, Lb3/r;->g()V

    const-string v0, "Task must not be null"

    invoke-static {p0, v0}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, Lw3/l;->l()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, Lw3/o;->e(Lw3/l;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_0
    new-instance v0, Lw3/r;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lw3/r;-><init>(Lw3/q;)V

    invoke-static {p0, v0}, Lw3/o;->f(Lw3/l;Lw3/s;)V

    invoke-virtual {v0}, Lw3/r;->c()V

    invoke-static {p0}, Lw3/o;->e(Lw3/l;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static b()Lw3/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TResult:",
            "Ljava/lang/Object;",
            ">()",
            "Lw3/l<",
            "TTResult;>;"
        }
    .end annotation

    new-instance v0, Lw3/l0;

    invoke-direct {v0}, Lw3/l0;-><init>()V

    invoke-virtual {v0}, Lw3/l0;->q()Z

    return-object v0
.end method

.method public static c(Ljava/lang/Exception;)Lw3/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TResult:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Exception;",
            ")",
            "Lw3/l<",
            "TTResult;>;"
        }
    .end annotation

    new-instance v0, Lw3/l0;

    invoke-direct {v0}, Lw3/l0;-><init>()V

    invoke-virtual {v0, p0}, Lw3/l0;->o(Ljava/lang/Exception;)V

    return-object v0
.end method

.method public static d(Ljava/lang/Object;)Lw3/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TResult:",
            "Ljava/lang/Object;",
            ">(TTResult;)",
            "Lw3/l<",
            "TTResult;>;"
        }
    .end annotation

    new-instance v0, Lw3/l0;

    invoke-direct {v0}, Lw3/l0;-><init>()V

    invoke-virtual {v0, p0}, Lw3/l0;->p(Ljava/lang/Object;)V

    return-object v0
.end method

.method private static e(Lw3/l;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lw3/l;->m()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lw3/l;->j()Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_0
    invoke-virtual {p0}, Lw3/l;->k()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance p0, Ljava/util/concurrent/CancellationException;

    const-string v0, "Task is already canceled"

    invoke-direct {p0, v0}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    new-instance v0, Ljava/util/concurrent/ExecutionException;

    invoke-virtual {p0}, Lw3/l;->i()Ljava/lang/Exception;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/util/concurrent/ExecutionException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method private static f(Lw3/l;Lw3/s;)V
    .locals 1

    sget-object v0, Lw3/n;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p0, v0, p1}, Lw3/l;->f(Ljava/util/concurrent/Executor;Lw3/h;)Lw3/l;

    invoke-virtual {p0, v0, p1}, Lw3/l;->d(Ljava/util/concurrent/Executor;Lw3/g;)Lw3/l;

    invoke-virtual {p0, v0, p1}, Lw3/l;->a(Ljava/util/concurrent/Executor;Lw3/e;)Lw3/l;

    return-void
.end method
