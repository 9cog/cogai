.class final Lw3/e0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic e:Lw3/l;

.field final synthetic f:Lw3/f0;


# direct methods
.method constructor <init>(Lw3/f0;Lw3/l;)V
    .locals 0

    iput-object p1, p0, Lw3/e0;->f:Lw3/f0;

    iput-object p2, p0, Lw3/e0;->e:Lw3/l;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    :try_start_0
    iget-object v0, p0, Lw3/e0;->f:Lw3/f0;

    invoke-static {v0}, Lw3/f0;->e(Lw3/f0;)Lw3/k;

    move-result-object v0

    iget-object v1, p0, Lw3/e0;->e:Lw3/l;

    invoke-virtual {v1}, Lw3/l;->j()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v1}, Lw3/k;->a(Ljava/lang/Object;)Lw3/l;

    move-result-object v0
    :try_end_0
    .catch Lw3/j; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-nez v0, :cond_0

    iget-object v0, p0, Lw3/e0;->f:Lw3/f0;

    new-instance v1, Ljava/lang/NullPointerException;

    const-string v2, "Continuation returned null"

    invoke-direct {v1, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lw3/f0;->d(Ljava/lang/Exception;)V

    return-void

    :cond_0
    iget-object v1, p0, Lw3/e0;->f:Lw3/f0;

    sget-object v2, Lw3/n;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {v0, v2, v1}, Lw3/l;->f(Ljava/util/concurrent/Executor;Lw3/h;)Lw3/l;

    iget-object v1, p0, Lw3/e0;->f:Lw3/f0;

    invoke-virtual {v0, v2, v1}, Lw3/l;->d(Ljava/util/concurrent/Executor;Lw3/g;)Lw3/l;

    iget-object v1, p0, Lw3/e0;->f:Lw3/f0;

    invoke-virtual {v0, v2, v1}, Lw3/l;->a(Ljava/util/concurrent/Executor;Lw3/e;)Lw3/l;

    return-void

    :catch_0
    move-exception v0

    iget-object v1, p0, Lw3/e0;->f:Lw3/f0;

    invoke-virtual {v1, v0}, Lw3/f0;->d(Ljava/lang/Exception;)V

    return-void

    :catch_1
    iget-object v0, p0, Lw3/e0;->f:Lw3/f0;

    invoke-virtual {v0}, Lw3/f0;->b()V

    return-void

    :catch_2
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    instance-of v1, v1, Ljava/lang/Exception;

    if-eqz v1, :cond_1

    iget-object v1, p0, Lw3/e0;->f:Lw3/f0;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    check-cast v0, Ljava/lang/Exception;

    invoke-virtual {v1, v0}, Lw3/f0;->d(Ljava/lang/Exception;)V

    return-void

    :cond_1
    iget-object v1, p0, Lw3/e0;->f:Lw3/f0;

    invoke-virtual {v1, v0}, Lw3/f0;->d(Ljava/lang/Exception;)V

    return-void
.end method
