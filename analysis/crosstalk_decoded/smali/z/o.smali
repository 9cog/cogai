.class Lz/o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz/o$b;,
        Lz/o$c;
    }
.end annotation


# instance fields
.field private final a:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field b:Lz/f0;

.field c:Landroidx/camera/core/t;

.field private d:Lz/o$c;

.field private e:Lz/o$b;


# direct methods
.method constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lz/o;->a:Ljava/util/Set;

    const/4 v0, 0x0

    iput-object v0, p0, Lz/o;->b:Lz/f0;

    return-void
.end method

.method public static synthetic a(Lz/o;Lz/x;Lz/f0;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lz/o;->e(Lz/x;Lz/f0;)V

    return-void
.end method

.method public static synthetic b(Lz/o;Landroidx/camera/core/impl/o1;)V
    .locals 0

    invoke-direct {p0, p1}, Lz/o;->f(Landroidx/camera/core/impl/o1;)V

    return-void
.end method

.method private static c(Lx/o0;III)Landroidx/camera/core/impl/o1;
    .locals 7

    if-eqz p0, :cond_0

    const/4 v4, 0x4

    const-wide/16 v5, 0x0

    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p3

    invoke-interface/range {v0 .. v6}, Lx/o0;->a(IIIIJ)Landroidx/camera/core/impl/o1;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p0, 0x4

    invoke-static {p1, p2, p3, p0}, Landroidx/camera/core/p;->a(IIII)Landroidx/camera/core/impl/o1;

    move-result-object p0

    return-object p0
.end method

.method private synthetic e(Lz/x;Lz/f0;)V
    .locals 0

    invoke-virtual {p0, p2}, Lz/o;->i(Lz/f0;)V

    invoke-virtual {p1, p2}, Lz/x;->g(Lz/f0;)V

    return-void
.end method

.method private synthetic f(Landroidx/camera/core/impl/o1;)V
    .locals 3

    const-string v0, "Failed to acquire latest image"

    const/4 v1, 0x2

    :try_start_0
    invoke-interface {p1}, Landroidx/camera/core/impl/o1;->acquireLatestImage()Landroidx/camera/core/o;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p0, p1}, Lz/o;->h(Landroidx/camera/core/o;)V

    goto :goto_0

    :cond_0
    new-instance p1, Lx/j0;

    const/4 v2, 0x0

    invoke-direct {p1, v1, v0, v2}, Lx/j0;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {p0, p1}, Lz/o;->l(Lx/j0;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    new-instance v2, Lx/j0;

    invoke-direct {v2, v1, v0, p1}, Lx/j0;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {p0, v2}, Lz/o;->l(Lx/j0;)V

    :goto_0
    return-void
.end method

.method private g(Landroidx/camera/core/o;)V
    .locals 4

    invoke-interface {p1}, Landroidx/camera/core/o;->x()Lx/k0;

    move-result-object v0

    invoke-interface {v0}, Lx/k0;->a()Landroidx/camera/core/impl/o2;

    move-result-object v0

    iget-object v1, p0, Lz/o;->b:Lz/f0;

    invoke-virtual {v1}, Lz/f0;->h()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/camera/core/impl/o2;->d(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iget-object v1, p0, Lz/o;->a:Ljava/util/Set;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Received an unexpected stage id"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lw0/h;->n(ZLjava/lang/String;)V

    iget-object v1, p0, Lz/o;->a:Ljava/util/Set;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {v1, v0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    iget-object v0, p0, Lz/o;->d:Lz/o$c;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Lz/o$c;->a()Lh0/v;

    move-result-object v0

    invoke-virtual {v0, p1}, Lh0/v;->accept(Ljava/lang/Object;)V

    iget-object p1, p0, Lz/o;->a:Ljava/util/Set;

    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lz/o;->b:Lz/f0;

    const/4 v0, 0x0

    iput-object v0, p0, Lz/o;->b:Lz/f0;

    invoke-virtual {p1}, Lz/f0;->n()V

    :cond_0
    return-void
.end method

.method private k(Lz/o$b;Landroidx/camera/core/t;)V
    .locals 1

    invoke-virtual {p1}, Lz/o$b;->h()Landroidx/camera/core/impl/x0;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/camera/core/impl/x0;->d()V

    invoke-virtual {p1}, Lz/o$b;->h()Landroidx/camera/core/impl/x0;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/camera/core/impl/x0;->k()Lb5/a;

    move-result-object p1

    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Landroidx/camera/camera2/internal/z3;

    invoke-direct {v0, p2}, Landroidx/camera/camera2/internal/z3;-><init>(Landroidx/camera/core/t;)V

    invoke-static {}, La0/a;->d()Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object p2

    invoke-interface {p1, v0, p2}, Lb5/a;->g(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void
.end method


# virtual methods
.method public d()I
    .locals 2

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-object v0, p0, Lz/o;->c:Landroidx/camera/core/t;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string v1, "The ImageReader is not initialized."

    invoke-static {v0, v1}, Lw0/h;->n(ZLjava/lang/String;)V

    iget-object v0, p0, Lz/o;->c:Landroidx/camera/core/t;

    invoke-virtual {v0}, Landroidx/camera/core/t;->h()I

    move-result v0

    return v0
.end method

.method h(Landroidx/camera/core/o;)V
    .locals 2

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-object v0, p0, Lz/o;->b:Lz/f0;

    if-nez v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Discarding ImageProxy which was inadvertently acquired: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "CaptureNode"

    invoke-static {v1, v0}, Lx/r0;->a(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {p1}, Landroidx/camera/core/o;->close()V

    goto :goto_0

    :cond_0
    invoke-direct {p0, p1}, Lz/o;->g(Landroidx/camera/core/o;)V

    :goto_0
    return-void
.end method

.method i(Lz/f0;)V
    .locals 4

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    invoke-virtual {p0}, Lz/o;->d()I

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-lez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string v3, "Too many acquire images. Close image to be able to process next."

    invoke-static {v0, v3}, Lw0/h;->n(ZLjava/lang/String;)V

    iget-object v0, p0, Lz/o;->b:Lz/f0;

    if-eqz v0, :cond_2

    iget-object v0, p0, Lz/o;->a:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :cond_2
    :goto_1
    const-string v0, "The previous request is not complete"

    invoke-static {v1, v0}, Lw0/h;->n(ZLjava/lang/String;)V

    iput-object p1, p0, Lz/o;->b:Lz/f0;

    iget-object v0, p0, Lz/o;->a:Ljava/util/Set;

    invoke-virtual {p1}, Lz/f0;->g()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    iget-object v0, p0, Lz/o;->d:Lz/o$c;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Lz/o$c;->d()Lh0/v;

    move-result-object v0

    invoke-virtual {v0, p1}, Lh0/v;->accept(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lz/f0;->a()Lb5/a;

    move-result-object v0

    new-instance v1, Lz/o$a;

    invoke-direct {v1, p0, p1}, Lz/o$a;-><init>(Lz/o;Lz/f0;)V

    invoke-static {}, La0/a;->a()Ljava/util/concurrent/Executor;

    move-result-object p1

    invoke-static {v0, v1, p1}, Lb0/f;->b(Lb5/a;Lb0/c;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public j()V
    .locals 2

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-object v0, p0, Lz/o;->e:Lz/o$b;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lz/o;->c:Landroidx/camera/core/t;

    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-direct {p0, v0, v1}, Lz/o;->k(Lz/o$b;Landroidx/camera/core/t;)V

    return-void
.end method

.method l(Lx/j0;)V
    .locals 1

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-object v0, p0, Lz/o;->b:Lz/f0;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lz/f0;->k(Lx/j0;)V

    :cond_0
    return-void
.end method

.method public m(Landroidx/camera/core/e$a;)V
    .locals 2

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-object v0, p0, Lz/o;->c:Landroidx/camera/core/t;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string v1, "The ImageReader is not initialized."

    invoke-static {v0, v1}, Lw0/h;->n(ZLjava/lang/String;)V

    iget-object v0, p0, Lz/o;->c:Landroidx/camera/core/t;

    invoke-virtual {v0, p1}, Landroidx/camera/core/t;->l(Landroidx/camera/core/e$a;)V

    return-void
.end method

.method public n(Lz/o$b;)Lz/o$c;
    .locals 5

    iget-object v0, p0, Lz/o;->e:Lz/o$b;

    const/4 v1, 0x1

    if-nez v0, :cond_0

    iget-object v0, p0, Lz/o;->c:Landroidx/camera/core/t;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string v2, "CaptureNode does not support recreation yet."

    invoke-static {v0, v2}, Lw0/h;->n(ZLjava/lang/String;)V

    iput-object p1, p0, Lz/o;->e:Lz/o$b;

    invoke-virtual {p1}, Lz/o$b;->g()Landroid/util/Size;

    move-result-object v0

    invoke-virtual {p1}, Lz/o$b;->d()I

    move-result v2

    invoke-virtual {p1}, Lz/o$b;->i()Z

    move-result v3

    xor-int/2addr v1, v3

    if-eqz v1, :cond_1

    invoke-virtual {p1}, Lz/o$b;->c()Lx/o0;

    move-result-object v1

    if-nez v1, :cond_1

    new-instance v1, Landroidx/camera/core/q;

    invoke-virtual {v0}, Landroid/util/Size;->getWidth()I

    move-result v3

    invoke-virtual {v0}, Landroid/util/Size;->getHeight()I

    move-result v0

    const/4 v4, 0x4

    invoke-direct {v1, v3, v0, v2, v4}, Landroidx/camera/core/q;-><init>(IIII)V

    invoke-virtual {v1}, Landroidx/camera/core/q;->l()Landroidx/camera/core/impl/k;

    move-result-object v0

    invoke-virtual {p1, v0}, Lz/o$b;->k(Landroidx/camera/core/impl/k;)V

    new-instance v0, Lz/k;

    invoke-direct {v0, p0}, Lz/k;-><init>(Lz/o;)V

    goto :goto_1

    :cond_1
    new-instance v1, Lz/x;

    invoke-virtual {p1}, Lz/o$b;->c()Lx/o0;

    move-result-object v3

    invoke-virtual {v0}, Landroid/util/Size;->getWidth()I

    move-result v4

    invoke-virtual {v0}, Landroid/util/Size;->getHeight()I

    move-result v0

    invoke-static {v3, v4, v0, v2}, Lz/o;->c(Lx/o0;III)Landroidx/camera/core/impl/o1;

    move-result-object v0

    invoke-direct {v1, v0}, Lz/x;-><init>(Landroidx/camera/core/impl/o1;)V

    new-instance v0, Lz/l;

    invoke-direct {v0, p0, v1}, Lz/l;-><init>(Lz/o;Lz/x;)V

    :goto_1
    invoke-interface {v1}, Landroidx/camera/core/impl/o1;->getSurface()Landroid/view/Surface;

    move-result-object v2

    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1, v2}, Lz/o$b;->l(Landroid/view/Surface;)V

    new-instance v2, Landroidx/camera/core/t;

    invoke-direct {v2, v1}, Landroidx/camera/core/t;-><init>(Landroidx/camera/core/impl/o1;)V

    iput-object v2, p0, Lz/o;->c:Landroidx/camera/core/t;

    new-instance v2, Lz/m;

    invoke-direct {v2, p0}, Lz/m;-><init>(Lz/o;)V

    invoke-static {}, La0/a;->d()Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object v3

    invoke-interface {v1, v2, v3}, Landroidx/camera/core/impl/o1;->f(Landroidx/camera/core/impl/o1$a;Ljava/util/concurrent/Executor;)V

    invoke-virtual {p1}, Lz/o$b;->f()Lh0/v;

    move-result-object v1

    invoke-virtual {v1, v0}, Lh0/v;->a(Lw0/a;)V

    invoke-virtual {p1}, Lz/o$b;->b()Lh0/v;

    move-result-object v0

    new-instance v1, Lz/n;

    invoke-direct {v1, p0}, Lz/n;-><init>(Lz/o;)V

    invoke-virtual {v0, v1}, Lh0/v;->a(Lw0/a;)V

    invoke-virtual {p1}, Lz/o$b;->d()I

    move-result v0

    invoke-virtual {p1}, Lz/o$b;->e()I

    move-result p1

    invoke-static {v0, p1}, Lz/o$c;->e(II)Lz/o$c;

    move-result-object p1

    iput-object p1, p0, Lz/o;->d:Lz/o$c;

    return-object p1
.end method
