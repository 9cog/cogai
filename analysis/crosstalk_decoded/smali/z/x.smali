.class public Lz/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/camera/core/impl/o1;


# instance fields
.field private final a:Landroidx/camera/core/impl/o1;

.field private b:Lz/f0;


# direct methods
.method constructor <init>(Landroidx/camera/core/impl/o1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lz/x;->a:Landroidx/camera/core/impl/o1;

    return-void
.end method

.method public static synthetic a(Lz/x;Landroidx/camera/core/impl/o1$a;Landroidx/camera/core/impl/o1;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lz/x;->i(Landroidx/camera/core/impl/o1$a;Landroidx/camera/core/impl/o1;)V

    return-void
.end method

.method private h(Landroidx/camera/core/o;)Landroidx/camera/core/o;
    .locals 7

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return-object v0

    :cond_0
    iget-object v1, p0, Lz/x;->b:Lz/f0;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    const/4 v1, 0x1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    const-string v3, "Pending request should not be null"

    invoke-static {v1, v3}, Lw0/h;->n(ZLjava/lang/String;)V

    new-instance v1, Landroid/util/Pair;

    iget-object v3, p0, Lz/x;->b:Lz/f0;

    invoke-virtual {v3}, Lz/f0;->h()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Lz/x;->b:Lz/f0;

    invoke-virtual {v4}, Lz/f0;->g()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-direct {v1, v3, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v1}, Landroidx/camera/core/impl/o2;->a(Landroid/util/Pair;)Landroidx/camera/core/impl/o2;

    move-result-object v1

    iput-object v0, p0, Lz/x;->b:Lz/f0;

    new-instance v0, Landroidx/camera/core/u;

    new-instance v2, Landroid/util/Size;

    invoke-interface {p1}, Landroidx/camera/core/o;->getWidth()I

    move-result v3

    invoke-interface {p1}, Landroidx/camera/core/o;->getHeight()I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/util/Size;-><init>(II)V

    new-instance v3, Lc0/b;

    new-instance v4, Lj0/h;

    invoke-interface {p1}, Landroidx/camera/core/o;->x()Lx/k0;

    move-result-object v5

    invoke-interface {v5}, Lx/k0;->c()J

    move-result-wide v5

    invoke-direct {v4, v1, v5, v6}, Lj0/h;-><init>(Landroidx/camera/core/impl/o2;J)V

    invoke-direct {v3, v4}, Lc0/b;-><init>(Landroidx/camera/core/impl/t;)V

    invoke-direct {v0, p1, v2, v3}, Landroidx/camera/core/u;-><init>(Landroidx/camera/core/o;Landroid/util/Size;Lx/k0;)V

    return-object v0
.end method

.method private synthetic i(Landroidx/camera/core/impl/o1$a;Landroidx/camera/core/impl/o1;)V
    .locals 0

    invoke-interface {p1, p0}, Landroidx/camera/core/impl/o1$a;->a(Landroidx/camera/core/impl/o1;)V

    return-void
.end method


# virtual methods
.method public acquireLatestImage()Landroidx/camera/core/o;
    .locals 1

    iget-object v0, p0, Lz/x;->a:Landroidx/camera/core/impl/o1;

    invoke-interface {v0}, Landroidx/camera/core/impl/o1;->acquireLatestImage()Landroidx/camera/core/o;

    move-result-object v0

    invoke-direct {p0, v0}, Lz/x;->h(Landroidx/camera/core/o;)Landroidx/camera/core/o;

    move-result-object v0

    return-object v0
.end method

.method public b()I
    .locals 1

    iget-object v0, p0, Lz/x;->a:Landroidx/camera/core/impl/o1;

    invoke-interface {v0}, Landroidx/camera/core/impl/o1;->b()I

    move-result v0

    return v0
.end method

.method public c()V
    .locals 1

    iget-object v0, p0, Lz/x;->a:Landroidx/camera/core/impl/o1;

    invoke-interface {v0}, Landroidx/camera/core/impl/o1;->c()V

    return-void
.end method

.method public close()V
    .locals 1

    iget-object v0, p0, Lz/x;->a:Landroidx/camera/core/impl/o1;

    invoke-interface {v0}, Landroidx/camera/core/impl/o1;->close()V

    return-void
.end method

.method public d()I
    .locals 1

    iget-object v0, p0, Lz/x;->a:Landroidx/camera/core/impl/o1;

    invoke-interface {v0}, Landroidx/camera/core/impl/o1;->d()I

    move-result v0

    return v0
.end method

.method public e()Landroidx/camera/core/o;
    .locals 1

    iget-object v0, p0, Lz/x;->a:Landroidx/camera/core/impl/o1;

    invoke-interface {v0}, Landroidx/camera/core/impl/o1;->e()Landroidx/camera/core/o;

    move-result-object v0

    invoke-direct {p0, v0}, Lz/x;->h(Landroidx/camera/core/o;)Landroidx/camera/core/o;

    move-result-object v0

    return-object v0
.end method

.method public f(Landroidx/camera/core/impl/o1$a;Ljava/util/concurrent/Executor;)V
    .locals 2

    iget-object v0, p0, Lz/x;->a:Landroidx/camera/core/impl/o1;

    new-instance v1, Lz/w;

    invoke-direct {v1, p0, p1}, Lz/w;-><init>(Lz/x;Landroidx/camera/core/impl/o1$a;)V

    invoke-interface {v0, v1, p2}, Landroidx/camera/core/impl/o1;->f(Landroidx/camera/core/impl/o1$a;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method g(Lz/f0;)V
    .locals 2

    iget-object v0, p0, Lz/x;->b:Lz/f0;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string v1, "Pending request should be null"

    invoke-static {v0, v1}, Lw0/h;->n(ZLjava/lang/String;)V

    iput-object p1, p0, Lz/x;->b:Lz/f0;

    return-void
.end method

.method public getHeight()I
    .locals 1

    iget-object v0, p0, Lz/x;->a:Landroidx/camera/core/impl/o1;

    invoke-interface {v0}, Landroidx/camera/core/impl/o1;->getHeight()I

    move-result v0

    return v0
.end method

.method public getSurface()Landroid/view/Surface;
    .locals 1

    iget-object v0, p0, Lz/x;->a:Landroidx/camera/core/impl/o1;

    invoke-interface {v0}, Landroidx/camera/core/impl/o1;->getSurface()Landroid/view/Surface;

    move-result-object v0

    return-object v0
.end method

.method public getWidth()I
    .locals 1

    iget-object v0, p0, Lz/x;->a:Landroidx/camera/core/impl/o1;

    invoke-interface {v0}, Landroidx/camera/core/impl/o1;->getWidth()I

    move-result v0

    return v0
.end method
