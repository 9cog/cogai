.class final Lh0/r0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx/a1;


# instance fields
.field private final e:Ljava/lang/Object;

.field private final f:Landroid/view/Surface;

.field private final g:I

.field private final h:I

.field private final i:Landroid/util/Size;

.field private final j:Landroid/util/Size;

.field private final k:Landroid/graphics/Rect;

.field private final l:I

.field private final m:Z

.field private final n:[F

.field private final o:[F

.field private p:Lw0/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lw0/a<",
            "Lx/a1$a;",
            ">;"
        }
    .end annotation
.end field

.field private q:Ljava/util/concurrent/Executor;

.field private r:Z

.field private s:Z

.field private final t:Lb5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field private u:Landroidx/concurrent/futures/c$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/concurrent/futures/c$a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field private v:Landroidx/camera/core/impl/h0;

.field private w:Landroid/graphics/Matrix;


# direct methods
.method constructor <init>(Landroid/view/Surface;IILandroid/util/Size;Landroid/util/Size;Landroid/graphics/Rect;IZLandroidx/camera/core/impl/h0;Landroid/graphics/Matrix;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lh0/r0;->e:Ljava/lang/Object;

    const/16 v0, 0x10

    new-array v1, v0, [F

    iput-object v1, p0, Lh0/r0;->n:[F

    new-array v0, v0, [F

    iput-object v0, p0, Lh0/r0;->o:[F

    const/4 v0, 0x0

    iput-boolean v0, p0, Lh0/r0;->r:Z

    iput-boolean v0, p0, Lh0/r0;->s:Z

    iput-object p1, p0, Lh0/r0;->f:Landroid/view/Surface;

    iput p2, p0, Lh0/r0;->g:I

    iput p3, p0, Lh0/r0;->h:I

    iput-object p4, p0, Lh0/r0;->i:Landroid/util/Size;

    iput-object p5, p0, Lh0/r0;->j:Landroid/util/Size;

    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1, p6}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    iput-object p1, p0, Lh0/r0;->k:Landroid/graphics/Rect;

    iput-boolean p8, p0, Lh0/r0;->m:Z

    iput p7, p0, Lh0/r0;->l:I

    iput-object p9, p0, Lh0/r0;->v:Landroidx/camera/core/impl/h0;

    iput-object p10, p0, Lh0/r0;->w:Landroid/graphics/Matrix;

    invoke-direct {p0}, Lh0/r0;->c()V

    new-instance p1, Lh0/p0;

    invoke-direct {p1, p0}, Lh0/p0;-><init>(Lh0/r0;)V

    invoke-static {p1}, Landroidx/concurrent/futures/c;->a(Landroidx/concurrent/futures/c$c;)Lb5/a;

    move-result-object p1

    iput-object p1, p0, Lh0/r0;->t:Lb5/a;

    return-void
.end method

.method public static synthetic a(Lh0/r0;Ljava/util/concurrent/atomic/AtomicReference;)V
    .locals 0

    invoke-direct {p0, p1}, Lh0/r0;->l(Ljava/util/concurrent/atomic/AtomicReference;)V

    return-void
.end method

.method public static synthetic b(Lh0/r0;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lh0/r0;->i(Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private c()V
    .locals 14

    iget-object v0, p0, Lh0/r0;->n:[F

    const/4 v1, 0x0

    invoke-static {v0, v1}, Landroid/opengl/Matrix;->setIdentityM([FI)V

    iget-object v0, p0, Lh0/r0;->n:[F

    const/high16 v2, 0x3f000000    # 0.5f

    invoke-static {v0, v2}, Landroidx/camera/core/impl/utils/o;->d([FF)V

    iget-object v0, p0, Lh0/r0;->n:[F

    iget v3, p0, Lh0/r0;->l:I

    int-to-float v3, v3

    invoke-static {v0, v3, v2, v2}, Landroidx/camera/core/impl/utils/o;->c([FFFF)V

    iget-boolean v0, p0, Lh0/r0;->m:Z

    const/4 v2, 0x0

    const/high16 v3, 0x3f800000    # 1.0f

    if-eqz v0, :cond_0

    iget-object v0, p0, Lh0/r0;->n:[F

    invoke-static {v0, v1, v3, v2, v2}, Landroid/opengl/Matrix;->translateM([FIFFF)V

    iget-object v0, p0, Lh0/r0;->n:[F

    const/high16 v4, -0x40800000    # -1.0f

    invoke-static {v0, v1, v4, v3, v3}, Landroid/opengl/Matrix;->scaleM([FIFFF)V

    :cond_0
    iget-object v0, p0, Lh0/r0;->j:Landroid/util/Size;

    iget v4, p0, Lh0/r0;->l:I

    invoke-static {v0, v4}, Landroidx/camera/core/impl/utils/r;->k(Landroid/util/Size;I)Landroid/util/Size;

    move-result-object v0

    iget-object v4, p0, Lh0/r0;->j:Landroid/util/Size;

    invoke-static {v4}, Landroidx/camera/core/impl/utils/r;->n(Landroid/util/Size;)Landroid/graphics/RectF;

    move-result-object v4

    invoke-static {v0}, Landroidx/camera/core/impl/utils/r;->n(Landroid/util/Size;)Landroid/graphics/RectF;

    move-result-object v5

    iget v6, p0, Lh0/r0;->l:I

    iget-boolean v7, p0, Lh0/r0;->m:Z

    invoke-static {v4, v5, v6, v7}, Landroidx/camera/core/impl/utils/r;->c(Landroid/graphics/RectF;Landroid/graphics/RectF;IZ)Landroid/graphics/Matrix;

    move-result-object v4

    new-instance v5, Landroid/graphics/RectF;

    iget-object v6, p0, Lh0/r0;->k:Landroid/graphics/Rect;

    invoke-direct {v5, v6}, Landroid/graphics/RectF;-><init>(Landroid/graphics/Rect;)V

    invoke-virtual {v4, v5}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    iget v4, v5, Landroid/graphics/RectF;->left:F

    invoke-virtual {v0}, Landroid/util/Size;->getWidth()I

    move-result v6

    int-to-float v6, v6

    div-float/2addr v4, v6

    invoke-virtual {v0}, Landroid/util/Size;->getHeight()I

    move-result v6

    int-to-float v6, v6

    invoke-virtual {v5}, Landroid/graphics/RectF;->height()F

    move-result v7

    sub-float/2addr v6, v7

    iget v7, v5, Landroid/graphics/RectF;->top:F

    sub-float/2addr v6, v7

    invoke-virtual {v0}, Landroid/util/Size;->getHeight()I

    move-result v7

    int-to-float v7, v7

    div-float/2addr v6, v7

    invoke-virtual {v5}, Landroid/graphics/RectF;->width()F

    move-result v7

    invoke-virtual {v0}, Landroid/util/Size;->getWidth()I

    move-result v8

    int-to-float v8, v8

    div-float/2addr v7, v8

    invoke-virtual {v5}, Landroid/graphics/RectF;->height()F

    move-result v5

    invoke-virtual {v0}, Landroid/util/Size;->getHeight()I

    move-result v0

    int-to-float v0, v0

    div-float/2addr v5, v0

    iget-object v0, p0, Lh0/r0;->n:[F

    invoke-static {v0, v1, v4, v6, v2}, Landroid/opengl/Matrix;->translateM([FIFFF)V

    iget-object v0, p0, Lh0/r0;->n:[F

    invoke-static {v0, v1, v7, v5, v3}, Landroid/opengl/Matrix;->scaleM([FIFFF)V

    invoke-direct {p0}, Lh0/r0;->g()V

    iget-object v12, p0, Lh0/r0;->n:[F

    const/4 v9, 0x0

    iget-object v10, p0, Lh0/r0;->o:[F

    const/4 v11, 0x0

    const/4 v13, 0x0

    move-object v8, v12

    invoke-static/range {v8 .. v13}, Landroid/opengl/Matrix;->multiplyMM([FI[FI[FI)V

    return-void
.end method

.method private g()V
    .locals 4

    iget-object v0, p0, Lh0/r0;->o:[F

    const/4 v1, 0x0

    invoke-static {v0, v1}, Landroid/opengl/Matrix;->setIdentityM([FI)V

    iget-object v0, p0, Lh0/r0;->o:[F

    const/high16 v2, 0x3f000000    # 0.5f

    invoke-static {v0, v2}, Landroidx/camera/core/impl/utils/o;->d([FF)V

    iget-object v0, p0, Lh0/r0;->v:Landroidx/camera/core/impl/h0;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Landroidx/camera/core/impl/h0;->m()Z

    move-result v0

    const-string v3, "Camera has no transform."

    invoke-static {v0, v3}, Lw0/h;->n(ZLjava/lang/String;)V

    iget-object v0, p0, Lh0/r0;->o:[F

    iget-object v3, p0, Lh0/r0;->v:Landroidx/camera/core/impl/h0;

    invoke-interface {v3}, Landroidx/camera/core/impl/h0;->a()Lx/p;

    move-result-object v3

    invoke-interface {v3}, Lx/p;->a()I

    move-result v3

    int-to-float v3, v3

    invoke-static {v0, v3, v2, v2}, Landroidx/camera/core/impl/utils/o;->c([FFFF)V

    iget-object v0, p0, Lh0/r0;->v:Landroidx/camera/core/impl/h0;

    invoke-interface {v0}, Landroidx/camera/core/impl/h0;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lh0/r0;->o:[F

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v3, 0x0

    invoke-static {v0, v1, v2, v3, v3}, Landroid/opengl/Matrix;->translateM([FIFFF)V

    iget-object v0, p0, Lh0/r0;->o:[F

    const/high16 v3, -0x40800000    # -1.0f

    invoke-static {v0, v1, v3, v2, v2}, Landroid/opengl/Matrix;->scaleM([FIFFF)V

    :cond_0
    iget-object v0, p0, Lh0/r0;->o:[F

    invoke-static {v0, v1, v0, v1}, Landroid/opengl/Matrix;->invertM([FI[FI)Z

    return-void
.end method

.method private synthetic i(Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    iput-object p1, p0, Lh0/r0;->u:Landroidx/concurrent/futures/c$a;

    const-string p1, "SurfaceOutputImpl close future complete"

    return-object p1
.end method

.method private synthetic l(Ljava/util/concurrent/atomic/AtomicReference;)V
    .locals 1

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lw0/a;

    const/4 v0, 0x0

    invoke-static {v0, p0}, Lx/a1$a;->c(ILx/a1;)Lx/a1$a;

    move-result-object v0

    invoke-interface {p1, v0}, Lw0/a;->accept(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public H(Ljava/util/concurrent/Executor;Lw0/a;)Landroid/view/Surface;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            "Lw0/a<",
            "Lx/a1$a;",
            ">;)",
            "Landroid/view/Surface;"
        }
    .end annotation

    iget-object v0, p0, Lh0/r0;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iput-object p1, p0, Lh0/r0;->q:Ljava/util/concurrent/Executor;

    iput-object p2, p0, Lh0/r0;->p:Lw0/a;

    iget-boolean p1, p0, Lh0/r0;->r:Z

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Lh0/r0;->n()V

    :cond_0
    iget-object p1, p0, Lh0/r0;->f:Landroid/view/Surface;

    return-object p1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public M()Landroid/util/Size;
    .locals 1

    iget-object v0, p0, Lh0/r0;->i:Landroid/util/Size;

    return-object v0
.end method

.method public close()V
    .locals 2

    iget-object v0, p0, Lh0/r0;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lh0/r0;->s:Z

    if-nez v1, :cond_0

    const/4 v1, 0x1

    iput-boolean v1, p0, Lh0/r0;->s:Z

    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, p0, Lh0/r0;->u:Landroidx/concurrent/futures/c$a;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/concurrent/futures/c$a;->c(Ljava/lang/Object;)Z

    return-void

    :catchall_0
    move-exception v1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method public getFormat()I
    .locals 1

    iget v0, p0, Lh0/r0;->h:I

    return v0
.end method

.method public h()Lb5/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lh0/r0;->t:Lb5/a;

    return-object v0
.end method

.method public j([F[F)V
    .locals 6

    iget-object v4, p0, Lh0/r0;->n:[F

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    move-object v0, p1

    move-object v2, p2

    invoke-static/range {v0 .. v5}, Landroid/opengl/Matrix;->multiplyMM([FI[FI[FI)V

    return-void
.end method

.method public n()V
    .locals 4

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iget-object v1, p0, Lh0/r0;->e:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, Lh0/r0;->q:Ljava/util/concurrent/Executor;

    if-eqz v2, :cond_1

    iget-object v2, p0, Lh0/r0;->p:Lw0/a;

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    iget-boolean v3, p0, Lh0/r0;->s:Z

    if-nez v3, :cond_2

    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    iget-object v2, p0, Lh0/r0;->q:Ljava/util/concurrent/Executor;

    const/4 v3, 0x0

    iput-boolean v3, p0, Lh0/r0;->r:Z

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v2, 0x1

    iput-boolean v2, p0, Lh0/r0;->r:Z

    :cond_2
    const/4 v2, 0x0

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v2, :cond_3

    :try_start_1
    new-instance v1, Lh0/q0;

    invoke-direct {v1, p0, v0}, Lh0/q0;-><init>(Lh0/r0;Ljava/util/concurrent/atomic/AtomicReference;)V

    invoke-interface {v2, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_1
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    const-string v1, "SurfaceOutputImpl"

    const-string v2, "Processor executor closed. Close request not posted."

    invoke-static {v1, v2, v0}, Lx/r0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_3
    :goto_2
    return-void

    :catchall_0
    move-exception v0

    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method
