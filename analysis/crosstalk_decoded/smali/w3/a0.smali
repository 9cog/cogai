.class final Lw3/a0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic e:Lw3/l;

.field final synthetic f:Lw3/b0;


# direct methods
.method constructor <init>(Lw3/b0;Lw3/l;)V
    .locals 0

    iput-object p1, p0, Lw3/a0;->f:Lw3/b0;

    iput-object p2, p0, Lw3/a0;->e:Lw3/l;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lw3/a0;->f:Lw3/b0;

    invoke-static {v0}, Lw3/b0;->b(Lw3/b0;)Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lw3/a0;->f:Lw3/b0;

    invoke-static {v1}, Lw3/b0;->a(Lw3/b0;)Lw3/g;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-static {v1}, Lw3/b0;->a(Lw3/b0;)Lw3/g;

    move-result-object v1

    iget-object v2, p0, Lw3/a0;->e:Lw3/l;

    invoke-virtual {v2}, Lw3/l;->i()Ljava/lang/Exception;

    move-result-object v2

    invoke-static {v2}, Lb3/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Exception;

    invoke-interface {v1, v2}, Lw3/g;->d(Ljava/lang/Exception;)V

    :cond_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
