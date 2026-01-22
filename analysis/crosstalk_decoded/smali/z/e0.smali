.class public Lz/e0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz/e0$a;,
        Lz/e0$b;
    }
.end annotation


# instance fields
.field final a:Ljava/util/concurrent/Executor;

.field final b:Lh0/z;

.field private c:Lz/e0$a;

.field private d:Lh0/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh0/b0<",
            "Lz/e0$b;",
            "Lh0/c0<",
            "Landroidx/camera/core/o;",
            ">;>;"
        }
    .end annotation
.end field

.field private e:Lh0/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh0/b0<",
            "Lz/p$a;",
            "Lh0/c0<",
            "[B>;>;"
        }
    .end annotation
.end field

.field private f:Lh0/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh0/b0<",
            "Lz/h$a;",
            "Lh0/c0<",
            "[B>;>;"
        }
    .end annotation
.end field

.field private g:Lh0/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh0/b0<",
            "Lz/t$a;",
            "Landroidx/camera/core/n$h;",
            ">;"
        }
    .end annotation
.end field

.field private h:Lh0/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh0/b0<",
            "Lh0/c0<",
            "[B>;",
            "Lh0/c0<",
            "Landroid/graphics/Bitmap;",
            ">;>;"
        }
    .end annotation
.end field

.field private i:Lh0/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh0/b0<",
            "Lh0/c0<",
            "Landroidx/camera/core/o;",
            ">;",
            "Landroidx/camera/core/o;",
            ">;"
        }
    .end annotation
.end field

.field private j:Lh0/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh0/b0<",
            "Lh0/c0<",
            "[B>;",
            "Lh0/c0<",
            "Landroidx/camera/core/o;",
            ">;>;"
        }
    .end annotation
.end field

.field private k:Lh0/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh0/b0<",
            "Lh0/c0<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Lh0/c0<",
            "Landroid/graphics/Bitmap;",
            ">;>;"
        }
    .end annotation
.end field

.field private final l:Landroidx/camera/core/impl/b2;

.field private final m:Z


# direct methods
.method constructor <init>(Ljava/util/concurrent/Executor;Lh0/z;)V
    .locals 1

    invoke-static {}, Le0/b;->b()Landroidx/camera/core/impl/b2;

    move-result-object v0

    invoke-direct {p0, p1, p2, v0}, Lz/e0;-><init>(Ljava/util/concurrent/Executor;Lh0/z;Landroidx/camera/core/impl/b2;)V

    return-void
.end method

.method constructor <init>(Ljava/util/concurrent/Executor;Lh0/z;Landroidx/camera/core/impl/b2;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-class v0, Le0/g;

    invoke-static {v0}, Le0/b;->a(Ljava/lang/Class;)Landroidx/camera/core/impl/a2;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    invoke-static {p1}, La0/a;->f(Ljava/util/concurrent/Executor;)Ljava/util/concurrent/Executor;

    move-result-object p1

    :cond_1
    iput-object p1, p0, Lz/e0;->a:Ljava/util/concurrent/Executor;

    iput-object p2, p0, Lz/e0;->b:Lh0/z;

    iput-object p3, p0, Lz/e0;->l:Landroidx/camera/core/impl/b2;

    const-class p1, Le0/e;

    invoke-virtual {p3, p1}, Landroidx/camera/core/impl/b2;->a(Ljava/lang/Class;)Z

    move-result p1

    iput-boolean p1, p0, Lz/e0;->m:Z

    return-void
.end method

.method public static synthetic a(Lz/e0;Lz/e0$b;)V
    .locals 0

    invoke-direct {p0, p1}, Lz/e0;->j(Lz/e0$b;)V

    return-void
.end method

.method public static synthetic b(Lz/e0;Lz/e0$b;)V
    .locals 0

    invoke-direct {p0, p1}, Lz/e0;->k(Lz/e0$b;)V

    return-void
.end method

.method public static synthetic c(Lz/f0;Landroidx/camera/core/n$h;)V
    .locals 0

    invoke-static {p0, p1}, Lz/e0;->h(Lz/f0;Landroidx/camera/core/n$h;)V

    return-void
.end method

.method public static synthetic d(Lz/f0;Landroidx/camera/core/o;)V
    .locals 0

    invoke-static {p0, p1}, Lz/e0;->g(Lz/f0;Landroidx/camera/core/o;)V

    return-void
.end method

.method public static synthetic e(Lz/f0;Lx/j0;)V
    .locals 0

    invoke-static {p0, p1}, Lz/e0;->i(Lz/f0;Lx/j0;)V

    return-void
.end method

.method private f(Lh0/c0;I)Lh0/c0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh0/c0<",
            "[B>;I)",
            "Lh0/c0<",
            "[B>;"
        }
    .end annotation

    invoke-virtual {p1}, Lh0/c0;->e()I

    move-result v0

    const/16 v1, 0x100

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Lw0/h;->m(Z)V

    iget-object v0, p0, Lz/e0;->h:Lh0/b0;

    invoke-interface {v0, p1}, Lh0/b0;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lh0/c0;

    iget-object v0, p0, Lz/e0;->k:Lh0/b0;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, Lh0/b0;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lh0/c0;

    :cond_1
    iget-object v0, p0, Lz/e0;->f:Lh0/b0;

    invoke-static {p1, p2}, Lz/h$a;->c(Lh0/c0;I)Lz/h$a;

    move-result-object p1

    invoke-interface {v0, p1}, Lh0/b0;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lh0/c0;

    return-object p1
.end method

.method private static synthetic g(Lz/f0;Landroidx/camera/core/o;)V
    .locals 0

    invoke-virtual {p0, p1}, Lz/f0;->m(Landroidx/camera/core/o;)V

    return-void
.end method

.method private static synthetic h(Lz/f0;Landroidx/camera/core/n$h;)V
    .locals 0

    invoke-virtual {p0, p1}, Lz/f0;->l(Landroidx/camera/core/n$h;)V

    return-void
.end method

.method private static synthetic i(Lz/f0;Lx/j0;)V
    .locals 0

    invoke-virtual {p0, p1}, Lz/f0;->o(Lx/j0;)V

    return-void
.end method

.method private synthetic j(Lz/e0$b;)V
    .locals 0

    invoke-virtual {p0, p1}, Lz/e0;->m(Lz/e0$b;)V

    return-void
.end method

.method private synthetic k(Lz/e0$b;)V
    .locals 2

    invoke-virtual {p1}, Lz/e0$b;->b()Lz/f0;

    move-result-object v0

    invoke-virtual {v0}, Lz/f0;->i()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lz/e0;->a:Ljava/util/concurrent/Executor;

    new-instance v1, Lz/a0;

    invoke-direct {v1, p0, p1}, Lz/a0;-><init>(Lz/e0;Lz/e0$b;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method private static p(Lz/f0;Lx/j0;)V
    .locals 2

    invoke-static {}, La0/a;->d()Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object v0

    new-instance v1, Lz/d0;

    invoke-direct {v1, p0, p1}, Lz/d0;-><init>(Lz/f0;Lx/j0;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method


# virtual methods
.method l(Lz/e0$b;)Landroidx/camera/core/o;
    .locals 3

    invoke-virtual {p1}, Lz/e0$b;->b()Lz/f0;

    move-result-object v0

    iget-object v1, p0, Lz/e0;->d:Lh0/b0;

    invoke-interface {v1, p1}, Lh0/b0;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lh0/c0;

    invoke-virtual {p1}, Lh0/c0;->e()I

    move-result v1

    const/16 v2, 0x23

    if-eq v1, v2, :cond_0

    iget-object v1, p0, Lz/e0;->k:Lh0/b0;

    if-nez v1, :cond_0

    iget-boolean v1, p0, Lz/e0;->m:Z

    if-eqz v1, :cond_2

    :cond_0
    iget-object v1, p0, Lz/e0;->c:Lz/e0$a;

    invoke-virtual {v1}, Lz/e0$a;->c()I

    move-result v1

    const/16 v2, 0x100

    if-ne v1, v2, :cond_2

    iget-object v1, p0, Lz/e0;->e:Lh0/b0;

    invoke-virtual {v0}, Lz/f0;->c()I

    move-result v2

    invoke-static {p1, v2}, Lz/p$a;->c(Lh0/c0;I)Lz/p$a;

    move-result-object p1

    invoke-interface {v1, p1}, Lh0/b0;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lh0/c0;

    iget-object v1, p0, Lz/e0;->k:Lh0/b0;

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Lz/f0;->c()I

    move-result v0

    invoke-direct {p0, p1, v0}, Lz/e0;->f(Lh0/c0;I)Lh0/c0;

    move-result-object p1

    :cond_1
    iget-object v0, p0, Lz/e0;->j:Lh0/b0;

    invoke-interface {v0, p1}, Lh0/b0;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lh0/c0;

    :cond_2
    iget-object v0, p0, Lz/e0;->i:Lh0/b0;

    invoke-interface {v0, p1}, Lh0/b0;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/camera/core/o;

    return-object p1
.end method

.method m(Lz/e0$b;)V
    .locals 4

    invoke-virtual {p1}, Lz/e0$b;->b()Lz/f0;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    invoke-virtual {p1}, Lz/e0$b;->b()Lz/f0;

    move-result-object v2

    invoke-virtual {v2}, Lz/f0;->j()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {p0, p1}, Lz/e0;->l(Lz/e0$b;)Landroidx/camera/core/o;

    move-result-object p1

    invoke-static {}, La0/a;->d()Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object v2

    new-instance v3, Lz/b0;

    invoke-direct {v3, v0, p1}, Lz/b0;-><init>(Lz/f0;Landroidx/camera/core/o;)V

    :goto_0
    invoke-interface {v2, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    goto :goto_2

    :cond_0
    invoke-virtual {p0, p1}, Lz/e0;->n(Lz/e0$b;)Landroidx/camera/core/n$h;

    move-result-object p1

    invoke-static {}, La0/a;->d()Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object v2

    new-instance v3, Lz/c0;

    invoke-direct {v3, v0, p1}, Lz/c0;-><init>(Lz/f0;Landroidx/camera/core/n$h;)V
    :try_end_0
    .catch Lx/j0; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    new-instance v2, Lx/j0;

    const-string v3, "Processing failed."

    invoke-direct {v2, v1, v3, p1}, Lx/j0;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_1

    :catch_1
    move-exception p1

    new-instance v2, Lx/j0;

    const-string v3, "Processing failed due to low memory."

    invoke-direct {v2, v1, v3, p1}, Lx/j0;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    :goto_1
    invoke-static {v0, v2}, Lz/e0;->p(Lz/f0;Lx/j0;)V

    goto :goto_2

    :catch_2
    move-exception p1

    invoke-static {v0, p1}, Lz/e0;->p(Lz/f0;Lx/j0;)V

    :goto_2
    return-void
.end method

.method n(Lz/e0$b;)Landroidx/camera/core/n$h;
    .locals 4

    iget-object v0, p0, Lz/e0;->c:Lz/e0$a;

    invoke-virtual {v0}, Lz/e0$a;->c()I

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/16 v3, 0x100

    if-ne v0, v3, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    new-array v1, v1, [Ljava/lang/Object;

    iget-object v3, p0, Lz/e0;->c:Lz/e0$a;

    invoke-virtual {v3}, Lz/e0$a;->c()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    aput-object v3, v1, v2

    const-string v2, "On-disk capture only support JPEG output format. Output format: %s"

    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lw0/h;->b(ZLjava/lang/Object;)V

    invoke-virtual {p1}, Lz/e0$b;->b()Lz/f0;

    move-result-object v0

    iget-object v1, p0, Lz/e0;->d:Lh0/b0;

    invoke-interface {v1, p1}, Lh0/b0;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lh0/c0;

    iget-object v1, p0, Lz/e0;->e:Lh0/b0;

    invoke-virtual {v0}, Lz/f0;->c()I

    move-result v2

    invoke-static {p1, v2}, Lz/p$a;->c(Lh0/c0;I)Lz/p$a;

    move-result-object p1

    invoke-interface {v1, p1}, Lh0/b0;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lh0/c0;

    invoke-virtual {p1}, Lh0/c0;->i()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, Lz/e0;->k:Lh0/b0;

    if-eqz v1, :cond_2

    :cond_1
    invoke-virtual {v0}, Lz/f0;->c()I

    move-result v1

    invoke-direct {p0, p1, v1}, Lz/e0;->f(Lh0/c0;I)Lh0/c0;

    move-result-object p1

    :cond_2
    iget-object v1, p0, Lz/e0;->g:Lh0/b0;

    invoke-virtual {v0}, Lz/f0;->d()Landroidx/camera/core/n$g;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p1, v0}, Lz/t$a;->c(Lh0/c0;Landroidx/camera/core/n$g;)Lz/t$a;

    move-result-object p1

    invoke-interface {v1, p1}, Lh0/b0;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/camera/core/n$h;

    return-object p1
.end method

.method public o()V
    .locals 0

    return-void
.end method

.method public q(Lz/e0$a;)Ljava/lang/Void;
    .locals 2

    iput-object p1, p0, Lz/e0;->c:Lz/e0$a;

    invoke-virtual {p1}, Lz/e0$a;->a()Lh0/v;

    move-result-object v0

    new-instance v1, Lz/z;

    invoke-direct {v1, p0}, Lz/z;-><init>(Lz/e0;)V

    invoke-virtual {v0, v1}, Lh0/v;->a(Lw0/a;)V

    new-instance v0, Lz/y;

    invoke-direct {v0}, Lz/y;-><init>()V

    iput-object v0, p0, Lz/e0;->d:Lh0/b0;

    new-instance v0, Lz/p;

    iget-object v1, p0, Lz/e0;->l:Landroidx/camera/core/impl/b2;

    invoke-direct {v0, v1}, Lz/p;-><init>(Landroidx/camera/core/impl/b2;)V

    iput-object v0, p0, Lz/e0;->e:Lh0/b0;

    new-instance v0, Lz/s;

    invoke-direct {v0}, Lz/s;-><init>()V

    iput-object v0, p0, Lz/e0;->h:Lh0/b0;

    new-instance v0, Lz/h;

    invoke-direct {v0}, Lz/h;-><init>()V

    iput-object v0, p0, Lz/e0;->f:Lh0/b0;

    new-instance v0, Lz/t;

    invoke-direct {v0}, Lz/t;-><init>()V

    iput-object v0, p0, Lz/e0;->g:Lh0/b0;

    new-instance v0, Lz/v;

    invoke-direct {v0}, Lz/v;-><init>()V

    iput-object v0, p0, Lz/e0;->i:Lh0/b0;

    invoke-virtual {p1}, Lz/e0$a;->b()I

    move-result p1

    const/16 v0, 0x23

    if-eq p1, v0, :cond_0

    iget-object p1, p0, Lz/e0;->b:Lh0/z;

    if-nez p1, :cond_0

    iget-boolean p1, p0, Lz/e0;->m:Z

    if-eqz p1, :cond_1

    :cond_0
    new-instance p1, Lz/u;

    invoke-direct {p1}, Lz/u;-><init>()V

    iput-object p1, p0, Lz/e0;->j:Lh0/b0;

    :cond_1
    iget-object p1, p0, Lz/e0;->b:Lh0/z;

    if-eqz p1, :cond_2

    new-instance v0, Lz/i;

    invoke-direct {v0, p1}, Lz/i;-><init>(Lh0/z;)V

    iput-object v0, p0, Lz/e0;->k:Lh0/b0;

    :cond_2
    const/4 p1, 0x0

    return-object p1
.end method
