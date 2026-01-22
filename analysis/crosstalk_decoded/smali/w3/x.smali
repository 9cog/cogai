.class final Lw3/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw3/g0;


# instance fields
.field private final a:Ljava/util/concurrent/Executor;

.field private final b:Ljava/lang/Object;

.field private c:Lw3/e;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;Lw3/e;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lw3/x;->b:Ljava/lang/Object;

    iput-object p1, p0, Lw3/x;->a:Ljava/util/concurrent/Executor;

    iput-object p2, p0, Lw3/x;->c:Lw3/e;

    return-void
.end method

.method static bridge synthetic a(Lw3/x;)Lw3/e;
    .locals 0

    iget-object p0, p0, Lw3/x;->c:Lw3/e;

    return-object p0
.end method

.method static bridge synthetic b(Lw3/x;)Ljava/lang/Object;
    .locals 0

    iget-object p0, p0, Lw3/x;->b:Ljava/lang/Object;

    return-object p0
.end method


# virtual methods
.method public final c(Lw3/l;)V
    .locals 1

    invoke-virtual {p1}, Lw3/l;->k()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Lw3/x;->b:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    iget-object v0, p0, Lw3/x;->c:Lw3/e;

    if-nez v0, :cond_0

    monitor-exit p1

    return-void

    :cond_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lw3/x;->a:Ljava/util/concurrent/Executor;

    new-instance v0, Lw3/w;

    invoke-direct {v0, p0}, Lw3/w;-><init>(Lw3/x;)V

    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :cond_1
    return-void
.end method
