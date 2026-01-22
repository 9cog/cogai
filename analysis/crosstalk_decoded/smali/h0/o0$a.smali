.class Lh0/o0$a;
.super Landroidx/camera/core/impl/x0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh0/o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "a"
.end annotation


# instance fields
.field final o:Lb5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb5/a<",
            "Landroid/view/Surface;",
            ">;"
        }
    .end annotation
.end field

.field p:Landroidx/concurrent/futures/c$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/concurrent/futures/c$a<",
            "Landroid/view/Surface;",
            ">;"
        }
    .end annotation
.end field

.field private q:Landroidx/camera/core/impl/x0;


# direct methods
.method constructor <init>(Landroid/util/Size;I)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/camera/core/impl/x0;-><init>(Landroid/util/Size;I)V

    new-instance p1, Lh0/m0;

    invoke-direct {p1, p0}, Lh0/m0;-><init>(Lh0/o0$a;)V

    invoke-static {p1}, Landroidx/concurrent/futures/c;->a(Landroidx/concurrent/futures/c$c;)Lb5/a;

    move-result-object p1

    iput-object p1, p0, Lh0/o0$a;->o:Lb5/a;

    return-void
.end method

.method private synthetic n(Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lh0/o0$a;->p:Landroidx/concurrent/futures/c$a;

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "SettableFuture hashCode: "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public static synthetic t(Lh0/o0$a;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lh0/o0$a;->n(Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method protected r()Lb5/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lb5/a<",
            "Landroid/view/Surface;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lh0/o0$a;->o:Lb5/a;

    return-object v0
.end method

.method u()Z
    .locals 1

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-object v0, p0, Lh0/o0$a;->q:Landroidx/camera/core/impl/x0;

    if-nez v0, :cond_0

    invoke-virtual {p0}, Landroidx/camera/core/impl/x0;->m()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public v(Landroidx/camera/core/impl/x0;Ljava/lang/Runnable;)Z
    .locals 4

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    invoke-static {p1}, Lw0/h;->k(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lh0/o0$a;->q:Landroidx/camera/core/impl/x0;

    const/4 v1, 0x0

    if-ne v0, p1, :cond_0

    return v1

    :cond_0
    const/4 v2, 0x1

    if-nez v0, :cond_1

    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    const-string v3, "A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider"

    invoke-static {v0, v3}, Lw0/h;->n(ZLjava/lang/String;)V

    invoke-virtual {p0}, Landroidx/camera/core/impl/x0;->h()Landroid/util/Size;

    move-result-object v0

    invoke-virtual {p1}, Landroidx/camera/core/impl/x0;->h()Landroid/util/Size;

    move-result-object v3

    invoke-virtual {v0, v3}, Landroid/util/Size;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v3, "The provider\'s size must match the parent"

    invoke-static {v0, v3}, Lw0/h;->b(ZLjava/lang/Object;)V

    invoke-virtual {p0}, Landroidx/camera/core/impl/x0;->i()I

    move-result v0

    invoke-virtual {p1}, Landroidx/camera/core/impl/x0;->i()I

    move-result v3

    if-ne v0, v3, :cond_2

    const/4 v1, 0x1

    :cond_2
    const-string v0, "The provider\'s format must match the parent"

    invoke-static {v1, v0}, Lw0/h;->b(ZLjava/lang/Object;)V

    invoke-virtual {p0}, Landroidx/camera/core/impl/x0;->m()Z

    move-result v0

    xor-int/2addr v0, v2

    const-string v1, "The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider."

    invoke-static {v0, v1}, Lw0/h;->n(ZLjava/lang/String;)V

    iput-object p1, p0, Lh0/o0$a;->q:Landroidx/camera/core/impl/x0;

    invoke-virtual {p1}, Landroidx/camera/core/impl/x0;->j()Lb5/a;

    move-result-object v0

    iget-object v1, p0, Lh0/o0$a;->p:Landroidx/concurrent/futures/c$a;

    invoke-static {v0, v1}, Lb0/f;->k(Lb5/a;Landroidx/concurrent/futures/c$a;)V

    invoke-virtual {p1}, Landroidx/camera/core/impl/x0;->l()V

    invoke-virtual {p0}, Landroidx/camera/core/impl/x0;->k()Lb5/a;

    move-result-object v0

    new-instance v1, Lh0/n0;

    invoke-direct {v1, p1}, Lh0/n0;-><init>(Landroidx/camera/core/impl/x0;)V

    invoke-static {}, La0/a;->a()Ljava/util/concurrent/Executor;

    move-result-object v3

    invoke-interface {v0, v1, v3}, Lb5/a;->g(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    invoke-virtual {p1}, Landroidx/camera/core/impl/x0;->f()Lb5/a;

    move-result-object p1

    invoke-static {}, La0/a;->d()Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object v0

    invoke-interface {p1, p2, v0}, Lb5/a;->g(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return v2
.end method
