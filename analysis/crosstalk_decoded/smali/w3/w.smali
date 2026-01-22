.class final Lw3/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic e:Lw3/x;


# direct methods
.method constructor <init>(Lw3/x;)V
    .locals 0

    iput-object p1, p0, Lw3/w;->e:Lw3/x;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lw3/w;->e:Lw3/x;

    invoke-static {v0}, Lw3/x;->b(Lw3/x;)Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lw3/w;->e:Lw3/x;

    invoke-static {v1}, Lw3/x;->a(Lw3/x;)Lw3/e;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-static {v1}, Lw3/x;->a(Lw3/x;)Lw3/e;

    move-result-object v1

    invoke-interface {v1}, Lw3/e;->b()V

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
