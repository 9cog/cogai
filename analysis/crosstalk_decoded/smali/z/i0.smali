.class Lz/i0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz/n0;


# instance fields
.field private final a:Lz/v0;

.field private final b:Lz/v0$a;

.field private final c:Lb5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Lb5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field private e:Landroidx/concurrent/futures/c$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/concurrent/futures/c$a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field private f:Landroidx/concurrent/futures/c$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/concurrent/futures/c$a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field private g:Z

.field private h:Lb5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lz/v0;Lz/v0$a;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lz/i0;->g:Z

    iput-object p1, p0, Lz/i0;->a:Lz/v0;

    iput-object p2, p0, Lz/i0;->b:Lz/v0$a;

    new-instance p1, Lz/g0;

    invoke-direct {p1, p0}, Lz/g0;-><init>(Lz/i0;)V

    invoke-static {p1}, Landroidx/concurrent/futures/c;->a(Landroidx/concurrent/futures/c$c;)Lb5/a;

    move-result-object p1

    iput-object p1, p0, Lz/i0;->c:Lb5/a;

    new-instance p1, Lz/h0;

    invoke-direct {p1, p0}, Lz/h0;-><init>(Lz/i0;)V

    invoke-static {p1}, Landroidx/concurrent/futures/c;->a(Landroidx/concurrent/futures/c$c;)Lb5/a;

    move-result-object p1

    iput-object p1, p0, Lz/i0;->d:Lb5/a;

    return-void
.end method

.method public static synthetic g(Lz/i0;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lz/i0;->p(Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic h(Lz/i0;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lz/i0;->o(Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private i(Lx/j0;)V
    .locals 2

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lz/i0;->g:Z

    iget-object v1, p0, Lz/i0;->h:Lb5/a;

    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v1, Lb5/a;

    invoke-interface {v1, v0}, Ljava/util/concurrent/Future;->cancel(Z)Z

    iget-object v0, p0, Lz/i0;->e:Landroidx/concurrent/futures/c$a;

    invoke-virtual {v0, p1}, Landroidx/concurrent/futures/c$a;->f(Ljava/lang/Throwable;)Z

    iget-object p1, p0, Lz/i0;->f:Landroidx/concurrent/futures/c$a;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/concurrent/futures/c$a;->c(Ljava/lang/Object;)Z

    return-void
.end method

.method private l()V
    .locals 2

    iget-object v0, p0, Lz/i0;->c:Lb5/a;

    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    move-result v0

    const-string v1, "onImageCaptured() must be called before onFinalResult()"

    invoke-static {v0, v1}, Lw0/h;->n(ZLjava/lang/String;)V

    return-void
.end method

.method private synthetic o(Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    iput-object p1, p0, Lz/i0;->e:Landroidx/concurrent/futures/c$a;

    const-string p1, "CaptureCompleteFuture"

    return-object p1
.end method

.method private synthetic p(Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    iput-object p1, p0, Lz/i0;->f:Landroidx/concurrent/futures/c$a;

    const-string p1, "RequestCompleteFuture"

    return-object p1
.end method

.method private q()V
    .locals 2

    iget-object v0, p0, Lz/i0;->d:Lb5/a;

    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    const-string v1, "The callback can only complete once."

    invoke-static {v0, v1}, Lw0/h;->n(ZLjava/lang/String;)V

    iget-object v0, p0, Lz/i0;->f:Landroidx/concurrent/futures/c$a;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/concurrent/futures/c$a;->c(Ljava/lang/Object;)Z

    return-void
.end method

.method private r(Lx/j0;)V
    .locals 1

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-object v0, p0, Lz/i0;->a:Lz/v0;

    invoke-virtual {v0, p1}, Lz/v0;->r(Lx/j0;)V

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    iget-boolean v0, p0, Lz/i0;->g:Z

    return v0
.end method

.method public b(Lx/j0;)V
    .locals 2

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-boolean v0, p0, Lz/i0;->g:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lz/i0;->a:Lz/v0;

    invoke-virtual {v0}, Lz/v0;->d()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-direct {p0, p1}, Lz/i0;->r(Lx/j0;)V

    :cond_1
    invoke-direct {p0}, Lz/i0;->q()V

    iget-object v1, p0, Lz/i0;->e:Landroidx/concurrent/futures/c$a;

    invoke-virtual {v1, p1}, Landroidx/concurrent/futures/c$a;->f(Ljava/lang/Throwable;)Z

    if-eqz v0, :cond_2

    iget-object p1, p0, Lz/i0;->b:Lz/v0$a;

    iget-object v0, p0, Lz/i0;->a:Lz/v0;

    invoke-interface {p1, v0}, Lz/v0$a;->b(Lz/v0;)V

    :cond_2
    return-void
.end method

.method public c(Lx/j0;)V
    .locals 1

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-boolean v0, p0, Lz/i0;->g:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-direct {p0}, Lz/i0;->l()V

    invoke-direct {p0}, Lz/i0;->q()V

    invoke-direct {p0, p1}, Lz/i0;->r(Lx/j0;)V

    return-void
.end method

.method public d()V
    .locals 2

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-boolean v0, p0, Lz/i0;->g:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lz/i0;->e:Landroidx/concurrent/futures/c$a;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/concurrent/futures/c$a;->c(Ljava/lang/Object;)Z

    return-void
.end method

.method public e(Landroidx/camera/core/n$h;)V
    .locals 1

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-boolean v0, p0, Lz/i0;->g:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-direct {p0}, Lz/i0;->l()V

    invoke-direct {p0}, Lz/i0;->q()V

    iget-object v0, p0, Lz/i0;->a:Lz/v0;

    invoke-virtual {v0, p1}, Lz/v0;->s(Landroidx/camera/core/n$h;)V

    return-void
.end method

.method public f(Landroidx/camera/core/o;)V
    .locals 1

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-boolean v0, p0, Lz/i0;->g:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-direct {p0}, Lz/i0;->l()V

    invoke-direct {p0}, Lz/i0;->q()V

    iget-object v0, p0, Lz/i0;->a:Lz/v0;

    invoke-virtual {v0, p1}, Lz/v0;->t(Landroidx/camera/core/o;)V

    return-void
.end method

.method j(Lx/j0;)V
    .locals 1

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-object v0, p0, Lz/i0;->d:Lb5/a;

    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-direct {p0, p1}, Lz/i0;->i(Lx/j0;)V

    invoke-direct {p0, p1}, Lz/i0;->r(Lx/j0;)V

    return-void
.end method

.method k()V
    .locals 4

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-object v0, p0, Lz/i0;->d:Lb5/a;

    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Lx/j0;

    const/4 v1, 0x3

    const/4 v2, 0x0

    const-string v3, "The request is aborted silently and retried."

    invoke-direct {v0, v1, v3, v2}, Lx/j0;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    invoke-direct {p0, v0}, Lz/i0;->i(Lx/j0;)V

    iget-object v0, p0, Lz/i0;->b:Lz/v0$a;

    iget-object v1, p0, Lz/i0;->a:Lz/v0;

    invoke-interface {v0, v1}, Lz/v0$a;->b(Lz/v0;)V

    return-void
.end method

.method m()Lb5/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-object v0, p0, Lz/i0;->c:Lb5/a;

    return-object v0
.end method

.method n()Lb5/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-object v0, p0, Lz/i0;->d:Lb5/a;

    return-object v0
.end method

.method public s(Lb5/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;)V"
        }
    .end annotation

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-object v0, p0, Lz/i0;->h:Lb5/a;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string v1, "CaptureRequestFuture can only be set once."

    invoke-static {v0, v1}, Lw0/h;->n(ZLjava/lang/String;)V

    iput-object p1, p0, Lz/i0;->h:Lb5/a;

    return-void
.end method
