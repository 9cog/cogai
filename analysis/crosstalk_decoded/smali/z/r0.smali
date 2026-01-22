.class public Lz/r0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/camera/core/e$a;
.implements Lz/v0$a;


# instance fields
.field final a:Ljava/util/Deque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Deque<",
            "Lz/v0;",
            ">;"
        }
    .end annotation
.end field

.field final b:Lz/q;

.field c:Lz/r;

.field private d:Lz/i0;

.field private final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz/i0;",
            ">;"
        }
    .end annotation
.end field

.field f:Z


# direct methods
.method public constructor <init>(Lz/q;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayDeque;

    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    iput-object v0, p0, Lz/r0;->a:Ljava/util/Deque;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lz/r0;->f:Z

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iput-object p1, p0, Lz/r0;->b:Lz/q;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lz/r0;->e:Ljava/util/List;

    return-void
.end method

.method public static synthetic c(Lz/r0;Lz/i0;)V
    .locals 0

    invoke-direct {p0, p1}, Lz/r0;->i(Lz/i0;)V

    return-void
.end method

.method public static synthetic d(Lz/r0;)V
    .locals 0

    invoke-direct {p0}, Lz/r0;->h()V

    return-void
.end method

.method private synthetic h()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, Lz/r0;->d:Lz/i0;

    invoke-virtual {p0}, Lz/r0;->g()V

    return-void
.end method

.method private synthetic i(Lz/i0;)V
    .locals 1

    iget-object v0, p0, Lz/r0;->e:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method private m(Lz/j;)Lb5/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz/j;",
            ")",
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-object v0, p0, Lz/r0;->b:Lz/q;

    invoke-interface {v0}, Lz/q;->b()V

    iget-object v0, p0, Lz/r0;->b:Lz/q;

    invoke-virtual {p1}, Lz/j;->a()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Lz/q;->a(Ljava/util/List;)Lb5/a;

    move-result-object v0

    new-instance v1, Lz/r0$a;

    invoke-direct {v1, p0, p1}, Lz/r0$a;-><init>(Lz/r0;Lz/j;)V

    invoke-static {}, La0/a;->d()Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object p1

    invoke-static {v0, v1, p1}, Lb0/f;->b(Lb5/a;Lb0/c;Ljava/util/concurrent/Executor;)V

    return-object v0
.end method

.method private n(Lz/i0;)V
    .locals 3

    invoke-virtual {p0}, Lz/r0;->f()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Lw0/h;->m(Z)V

    iput-object p1, p0, Lz/r0;->d:Lz/i0;

    invoke-virtual {p1}, Lz/i0;->m()Lb5/a;

    move-result-object v0

    new-instance v1, Lz/o0;

    invoke-direct {v1, p0}, Lz/o0;-><init>(Lz/r0;)V

    invoke-static {}, La0/a;->a()Ljava/util/concurrent/Executor;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lb5/a;->g(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    iget-object v0, p0, Lz/r0;->e:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {p1}, Lz/i0;->n()Lb5/a;

    move-result-object v0

    new-instance v1, Lz/p0;

    invoke-direct {v1, p0, p1}, Lz/p0;-><init>(Lz/r0;Lz/i0;)V

    invoke-static {}, La0/a;->a()Ljava/util/concurrent/Executor;

    move-result-object p1

    invoke-interface {v0, v1, p1}, Lb5/a;->g(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void
.end method


# virtual methods
.method public a(Landroidx/camera/core/o;)V
    .locals 1

    invoke-static {}, La0/a;->d()Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object p1

    new-instance v0, Lz/q0;

    invoke-direct {v0, p0}, Lz/q0;-><init>(Lz/r0;)V

    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public b(Lz/v0;)V
    .locals 2

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    const-string v0, "TakePictureManager"

    const-string v1, "Add a new request for retrying."

    invoke-static {v0, v1}, Lx/r0;->a(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, Lz/r0;->a:Ljava/util/Deque;

    invoke-interface {v0, p1}, Ljava/util/Deque;->addFirst(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lz/r0;->g()V

    return-void
.end method

.method public e()V
    .locals 4

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    new-instance v0, Lx/j0;

    const/4 v1, 0x3

    const-string v2, "Camera is closed."

    const/4 v3, 0x0

    invoke-direct {v0, v1, v2, v3}, Lx/j0;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    iget-object v1, p0, Lz/r0;->a:Ljava/util/Deque;

    invoke-interface {v1}, Ljava/util/Deque;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lz/v0;

    invoke-virtual {v2, v0}, Lz/v0;->r(Lx/j0;)V

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lz/r0;->a:Ljava/util/Deque;

    invoke-interface {v1}, Ljava/util/Collection;->clear()V

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lz/r0;->e:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lz/i0;

    invoke-virtual {v2, v0}, Lz/i0;->j(Lx/j0;)V

    goto :goto_1

    :cond_1
    return-void
.end method

.method f()Z
    .locals 1

    iget-object v0, p0, Lz/r0;->d:Lz/i0;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method g()V
    .locals 4

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    const-string v0, "TakePictureManager"

    const-string v1, "Issue the next TakePictureRequest."

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p0}, Lz/r0;->f()Z

    move-result v1

    if-eqz v1, :cond_0

    const-string v1, "There is already a request in-flight."

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    iget-boolean v1, p0, Lz/r0;->f:Z

    if-eqz v1, :cond_1

    const-string v1, "The class is paused."

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_1
    iget-object v1, p0, Lz/r0;->c:Lz/r;

    invoke-virtual {v1}, Lz/r;->h()I

    move-result v1

    if-nez v1, :cond_2

    const-string v1, "Too many acquire images. Close image to be able to process next."

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_2
    iget-object v1, p0, Lz/r0;->a:Ljava/util/Deque;

    invoke-interface {v1}, Ljava/util/Deque;->poll()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lz/v0;

    if-nez v1, :cond_3

    const-string v1, "No new request."

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_3
    new-instance v0, Lz/i0;

    invoke-direct {v0, v1, p0}, Lz/i0;-><init>(Lz/v0;Lz/v0$a;)V

    invoke-direct {p0, v0}, Lz/r0;->n(Lz/i0;)V

    iget-object v2, p0, Lz/r0;->c:Lz/r;

    invoke-virtual {v0}, Lz/i0;->m()Lb5/a;

    move-result-object v3

    invoke-virtual {v2, v1, v0, v3}, Lz/r;->e(Lz/v0;Lz/n0;Lb5/a;)Lw0/d;

    move-result-object v1

    iget-object v2, v1, Lw0/d;->a:Ljava/lang/Object;

    check-cast v2, Lz/j;

    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v1, Lw0/d;->b:Ljava/lang/Object;

    check-cast v1, Lz/f0;

    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, p0, Lz/r0;->c:Lz/r;

    invoke-virtual {v3, v1}, Lz/r;->l(Lz/f0;)V

    invoke-direct {p0, v2}, Lz/r0;->m(Lz/j;)Lb5/a;

    move-result-object v1

    invoke-virtual {v0, v1}, Lz/i0;->s(Lb5/a;)V

    return-void
.end method

.method public j()V
    .locals 1

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lz/r0;->f:Z

    iget-object v0, p0, Lz/r0;->d:Lz/i0;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lz/i0;->k()V

    :cond_0
    return-void
.end method

.method public k()V
    .locals 1

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lz/r0;->f:Z

    invoke-virtual {p0}, Lz/r0;->g()V

    return-void
.end method

.method public l(Lz/r;)V
    .locals 0

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iput-object p1, p0, Lz/r0;->c:Lz/r;

    invoke-virtual {p1, p0}, Lz/r;->k(Landroidx/camera/core/e$a;)V

    return-void
.end method
