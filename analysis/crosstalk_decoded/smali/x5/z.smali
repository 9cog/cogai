.class public final synthetic Lx5/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Executor;


# instance fields
.field public final synthetic e:Ljava/util/concurrent/Executor;

.field public final synthetic f:Lw3/a;

.field public final synthetic g:Lw3/b;

.field public final synthetic h:Lw3/m;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/Executor;Lw3/a;Lw3/b;Lw3/m;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx5/z;->e:Ljava/util/concurrent/Executor;

    iput-object p2, p0, Lx5/z;->f:Lw3/a;

    iput-object p3, p0, Lx5/z;->g:Lw3/b;

    iput-object p4, p0, Lx5/z;->h:Lw3/m;

    return-void
.end method


# virtual methods
.method public final execute(Ljava/lang/Runnable;)V
    .locals 4

    iget-object v0, p0, Lx5/z;->e:Ljava/util/concurrent/Executor;

    iget-object v1, p0, Lx5/z;->f:Lw3/a;

    iget-object v2, p0, Lx5/z;->g:Lw3/b;

    iget-object v3, p0, Lx5/z;->h:Lw3/m;

    :try_start_0
    invoke-interface {v0, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    invoke-virtual {v1}, Lw3/a;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {v2}, Lw3/b;->a()V

    goto :goto_0

    :cond_0
    invoke-virtual {v3, p1}, Lw3/m;->b(Ljava/lang/Exception;)V

    :goto_0
    throw p1
.end method
