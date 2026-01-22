.class final Lw3/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic e:Lw3/l;

.field final synthetic f:Lw3/z;


# direct methods
.method constructor <init>(Lw3/z;Lw3/l;)V
    .locals 0

    iput-object p1, p0, Lw3/y;->f:Lw3/z;

    iput-object p2, p0, Lw3/y;->e:Lw3/l;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lw3/y;->f:Lw3/z;

    invoke-static {v0}, Lw3/z;->b(Lw3/z;)Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lw3/y;->f:Lw3/z;

    invoke-static {v1}, Lw3/z;->a(Lw3/z;)Lw3/f;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-static {v1}, Lw3/z;->a(Lw3/z;)Lw3/f;

    move-result-object v1

    iget-object v2, p0, Lw3/y;->e:Lw3/l;

    invoke-interface {v1, v2}, Lw3/f;->a(Lw3/l;)V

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
