.class final Lw3/c0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic e:Lw3/l;

.field final synthetic f:Lw3/d0;


# direct methods
.method constructor <init>(Lw3/d0;Lw3/l;)V
    .locals 0

    iput-object p1, p0, Lw3/c0;->f:Lw3/d0;

    iput-object p2, p0, Lw3/c0;->e:Lw3/l;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lw3/c0;->f:Lw3/d0;

    invoke-static {v0}, Lw3/d0;->b(Lw3/d0;)Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lw3/c0;->f:Lw3/d0;

    invoke-static {v1}, Lw3/d0;->a(Lw3/d0;)Lw3/h;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-static {v1}, Lw3/d0;->a(Lw3/d0;)Lw3/h;

    move-result-object v1

    iget-object v2, p0, Lw3/c0;->e:Lw3/l;

    invoke-virtual {v2}, Lw3/l;->j()Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1, v2}, Lw3/h;->a(Ljava/lang/Object;)V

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
