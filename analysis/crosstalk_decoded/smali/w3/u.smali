.class final Lw3/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic e:Lw3/l;

.field final synthetic f:Lw3/v;


# direct methods
.method constructor <init>(Lw3/v;Lw3/l;)V
    .locals 0

    iput-object p1, p0, Lw3/u;->f:Lw3/v;

    iput-object p2, p0, Lw3/u;->e:Lw3/l;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lw3/u;->e:Lw3/l;

    invoke-virtual {v0}, Lw3/l;->k()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lw3/u;->f:Lw3/v;

    invoke-static {v0}, Lw3/v;->b(Lw3/v;)Lw3/l0;

    move-result-object v0

    invoke-virtual {v0}, Lw3/l0;->q()Z

    return-void

    :cond_0
    :try_start_0
    iget-object v0, p0, Lw3/u;->f:Lw3/v;

    invoke-static {v0}, Lw3/v;->a(Lw3/v;)Lw3/c;

    move-result-object v0

    iget-object v1, p0, Lw3/u;->e:Lw3/l;

    invoke-interface {v0, v1}, Lw3/c;->a(Lw3/l;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catch Lw3/j; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    iget-object v1, p0, Lw3/u;->f:Lw3/v;

    invoke-static {v1}, Lw3/v;->b(Lw3/v;)Lw3/l0;

    move-result-object v1

    invoke-virtual {v1, v0}, Lw3/l0;->p(Ljava/lang/Object;)V

    return-void

    :catch_0
    move-exception v0

    iget-object v1, p0, Lw3/u;->f:Lw3/v;

    invoke-static {v1}, Lw3/v;->b(Lw3/v;)Lw3/l0;

    move-result-object v1

    invoke-virtual {v1, v0}, Lw3/l0;->o(Ljava/lang/Exception;)V

    return-void

    :catch_1
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    instance-of v1, v1, Ljava/lang/Exception;

    if-eqz v1, :cond_1

    iget-object v1, p0, Lw3/u;->f:Lw3/v;

    invoke-static {v1}, Lw3/v;->b(Lw3/v;)Lw3/l0;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    check-cast v0, Ljava/lang/Exception;

    invoke-virtual {v1, v0}, Lw3/l0;->o(Ljava/lang/Exception;)V

    return-void

    :cond_1
    iget-object v1, p0, Lw3/u;->f:Lw3/v;

    invoke-static {v1}, Lw3/v;->b(Lw3/v;)Lw3/l0;

    move-result-object v1

    invoke-virtual {v1, v0}, Lw3/l0;->o(Ljava/lang/Exception;)V

    return-void
.end method
