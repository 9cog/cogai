.class public Lh0/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh0/s0;
.implements Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh0/u$b;,
        Lh0/u$a;
    }
.end annotation


# instance fields
.field private final a:Lh0/a0;

.field final b:Landroid/os/HandlerThread;

.field private final c:Ljava/util/concurrent/Executor;

.field final d:Landroid/os/Handler;

.field private final e:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final f:[F

.field private final g:[F

.field final h:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lx/a1;",
            "Landroid/view/Surface;",
            ">;"
        }
    .end annotation
.end field

.field private i:I

.field private j:Z

.field private final k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lh0/u$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lx/z;)V
    .locals 1

    sget-object v0, Lh0/e0;->a:Lh0/e0;

    invoke-direct {p0, p1, v0}, Lh0/u;-><init>(Lx/z;Lh0/e0;)V

    return-void
.end method

.method constructor <init>(Lx/z;Lh0/e0;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lh0/u;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/16 v0, 0x10

    new-array v2, v0, [F

    iput-object v2, p0, Lh0/u;->f:[F

    new-array v0, v0, [F

    iput-object v0, p0, Lh0/u;->g:[F

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lh0/u;->h:Ljava/util/Map;

    iput v1, p0, Lh0/u;->i:I

    iput-boolean v1, p0, Lh0/u;->j:Z

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lh0/u;->k:Ljava/util/List;

    new-instance v0, Landroid/os/HandlerThread;

    const-string v1, "GL Thread"

    invoke-direct {v0, v1}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lh0/u;->b:Landroid/os/HandlerThread;

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    new-instance v1, Landroid/os/Handler;

    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {v1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v1, p0, Lh0/u;->d:Landroid/os/Handler;

    invoke-static {v1}, La0/a;->e(Landroid/os/Handler;)Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object v0

    iput-object v0, p0, Lh0/u;->c:Ljava/util/concurrent/Executor;

    new-instance v0, Lh0/a0;

    invoke-direct {v0}, Lh0/a0;-><init>()V

    iput-object v0, p0, Lh0/u;->a:Lh0/a0;

    :try_start_0
    invoke-direct {p0, p1, p2}, Lh0/u;->u(Lx/z;Lh0/e0;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    invoke-virtual {p0}, Lh0/u;->release()V

    throw p1
.end method

.method private synthetic A(Lx/l1;)V
    .locals 4

    iget v0, p0, Lh0/u;->i:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lh0/u;->i:I

    new-instance v0, Landroid/graphics/SurfaceTexture;

    iget-object v1, p0, Lh0/u;->a:Lh0/a0;

    invoke-virtual {v1}, Lh0/a0;->v()I

    move-result v1

    invoke-direct {v0, v1}, Landroid/graphics/SurfaceTexture;-><init>(I)V

    invoke-virtual {p1}, Lx/l1;->k()Landroid/util/Size;

    move-result-object v1

    invoke-virtual {v1}, Landroid/util/Size;->getWidth()I

    move-result v1

    invoke-virtual {p1}, Lx/l1;->k()Landroid/util/Size;

    move-result-object v2

    invoke-virtual {v2}, Landroid/util/Size;->getHeight()I

    move-result v2

    invoke-virtual {v0, v1, v2}, Landroid/graphics/SurfaceTexture;->setDefaultBufferSize(II)V

    new-instance v1, Landroid/view/Surface;

    invoke-direct {v1, v0}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    iget-object v2, p0, Lh0/u;->c:Ljava/util/concurrent/Executor;

    new-instance v3, Lh0/g;

    invoke-direct {v3, p0, v0, v1}, Lh0/g;-><init>(Lh0/u;Landroid/graphics/SurfaceTexture;Landroid/view/Surface;)V

    invoke-virtual {p1, v1, v2, v3}, Lx/l1;->v(Landroid/view/Surface;Ljava/util/concurrent/Executor;Lw0/a;)V

    iget-object p1, p0, Lh0/u;->d:Landroid/os/Handler;

    invoke-virtual {v0, p0, p1}, Landroid/graphics/SurfaceTexture;->setOnFrameAvailableListener(Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;Landroid/os/Handler;)V

    return-void
.end method

.method private synthetic B(Lx/a1;Lx/a1$a;)V
    .locals 0

    invoke-interface {p1}, Lx/a1;->close()V

    iget-object p2, p0, Lh0/u;->h:Ljava/util/Map;

    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/Surface;

    if-eqz p1, :cond_0

    iget-object p2, p0, Lh0/u;->a:Lh0/a0;

    invoke-virtual {p2, p1}, Lh0/a0;->J(Landroid/view/Surface;)V

    :cond_0
    return-void
.end method

.method private synthetic C(Lx/a1;)V
    .locals 2

    iget-object v0, p0, Lh0/u;->c:Ljava/util/concurrent/Executor;

    new-instance v1, Lh0/s;

    invoke-direct {v1, p0, p1}, Lh0/s;-><init>(Lh0/u;Lx/a1;)V

    invoke-interface {p1, v0, v1}, Lx/a1;->H(Ljava/util/concurrent/Executor;Lw0/a;)Landroid/view/Surface;

    move-result-object v0

    iget-object v1, p0, Lh0/u;->a:Lh0/a0;

    invoke-virtual {v1, v0}, Lh0/a0;->C(Landroid/view/Surface;)V

    iget-object v1, p0, Lh0/u;->h:Ljava/util/Map;

    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private synthetic D()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lh0/u;->j:Z

    invoke-direct {p0}, Lh0/u;->p()V

    return-void
.end method

.method private synthetic E(Lh0/u$b;)V
    .locals 1

    iget-object v0, p0, Lh0/u;->k:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method private static synthetic F(Landroidx/concurrent/futures/c$a;)V
    .locals 2

    new-instance v0, Ljava/lang/Exception;

    const-string v1, "Failed to snapshot: OpenGLRenderer not ready."

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Landroidx/concurrent/futures/c$a;->f(Ljava/lang/Throwable;)Z

    return-void
.end method

.method private synthetic G(IILandroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    invoke-static {p1, p2, p3}, Lh0/u$b;->d(IILandroidx/concurrent/futures/c$a;)Lh0/a;

    move-result-object p1

    new-instance p2, Lh0/i;

    invoke-direct {p2, p0, p1}, Lh0/i;-><init>(Lh0/u;Lh0/u$b;)V

    new-instance p1, Lh0/j;

    invoke-direct {p1, p3}, Lh0/j;-><init>(Landroidx/concurrent/futures/c$a;)V

    invoke-direct {p0, p2, p1}, Lh0/u;->r(Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    const-string p1, "DefaultSurfaceProcessor#snapshot"

    return-object p1
.end method

.method private H(Lo7/n;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo7/n<",
            "Landroid/view/Surface;",
            "Landroid/util/Size;",
            "[F>;)V"
        }
    .end annotation

    iget-object v0, p0, Lh0/u;->k:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    if-nez p1, :cond_1

    new-instance p1, Ljava/lang/Exception;

    const-string v0, "Failed to snapshot: no JPEG Surface."

    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lh0/u;->s(Ljava/lang/Throwable;)V

    return-void

    :cond_1
    :try_start_0
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    iget-object v1, p0, Lh0/u;->k:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v2, -0x1

    const/4 v3, 0x0

    move-object v5, v3

    move-object v7, v5

    const/4 v4, -0x1

    const/4 v6, -0x1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_6

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lh0/u$b;

    invoke-virtual {v8}, Lh0/u$b;->c()I

    move-result v9

    if-ne v4, v9, :cond_2

    if-nez v5, :cond_4

    :cond_2
    invoke-virtual {v8}, Lh0/u$b;->c()I

    move-result v4

    if-eqz v5, :cond_3

    invoke-virtual {v5}, Landroid/graphics/Bitmap;->recycle()V

    :cond_3
    invoke-virtual {p1}, Lo7/n;->b()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/util/Size;

    invoke-virtual {p1}, Lo7/n;->c()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, [F

    invoke-direct {p0, v5, v6, v4}, Lh0/u;->t(Landroid/util/Size;[FI)Landroid/graphics/Bitmap;

    move-result-object v5

    const/4 v6, -0x1

    :cond_4
    invoke-virtual {v8}, Lh0/u$b;->b()I

    move-result v9

    if-eq v6, v9, :cond_5

    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->reset()V

    invoke-virtual {v8}, Lh0/u$b;->b()I

    move-result v6

    sget-object v7, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    invoke-virtual {v5, v7, v6, v0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v7

    :cond_5
    invoke-virtual {p1}, Lo7/n;->a()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Landroid/view/Surface;

    invoke-static {v7}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-object v10, v7

    check-cast v10, [B

    invoke-static {v9, v10}, Landroidx/camera/core/ImageProcessingUtil;->p(Landroid/view/Surface;[B)Z

    invoke-virtual {v8}, Lh0/u$b;->a()Landroidx/concurrent/futures/c$a;

    move-result-object v8

    invoke-virtual {v8, v3}, Landroidx/concurrent/futures/c$a;->c(Ljava/lang/Object;)Z

    invoke-interface {v1}, Ljava/util/Iterator;->remove()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :cond_6
    :try_start_2
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_2

    :catchall_0
    move-exception p1

    :try_start_3
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    :try_start_4
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_1
    throw p1
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    :catch_0
    move-exception p1

    invoke-direct {p0, p1}, Lh0/u;->s(Ljava/lang/Throwable;)V

    :goto_2
    return-void
.end method

.method public static synthetic d(Landroidx/concurrent/futures/c$a;)V
    .locals 0

    invoke-static {p0}, Lh0/u;->F(Landroidx/concurrent/futures/c$a;)V

    return-void
.end method

.method public static synthetic e(Lh0/u;IILandroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lh0/u;->G(IILandroidx/concurrent/futures/c$a;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic f(Lh0/u;Lx/a1;)V
    .locals 0

    invoke-direct {p0, p1}, Lh0/u;->C(Lx/a1;)V

    return-void
.end method

.method public static synthetic g(Lh0/u;Lx/l1;)V
    .locals 0

    invoke-direct {p0, p1}, Lh0/u;->A(Lx/l1;)V

    return-void
.end method

.method public static synthetic h(Lh0/u;Lx/z;Lh0/e0;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lh0/u;->y(Lx/z;Lh0/e0;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic i()V
    .locals 0

    invoke-static {}, Lh0/u;->v()V

    return-void
.end method

.method public static synthetic j(Lh0/u;Landroid/graphics/SurfaceTexture;Landroid/view/Surface;Lx/l1$g;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lh0/u;->z(Landroid/graphics/SurfaceTexture;Landroid/view/Surface;Lx/l1$g;)V

    return-void
.end method

.method public static synthetic k(Lh0/u;Lh0/u$b;)V
    .locals 0

    invoke-direct {p0, p1}, Lh0/u;->E(Lh0/u$b;)V

    return-void
.end method

.method public static synthetic l(Lh0/u;Lx/a1;Lx/a1$a;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lh0/u;->B(Lx/a1;Lx/a1$a;)V

    return-void
.end method

.method public static synthetic m(Lh0/u;Ljava/lang/Runnable;Ljava/lang/Runnable;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lh0/u;->w(Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    return-void
.end method

.method public static synthetic n(Lh0/u;Lx/z;Lh0/e0;Landroidx/concurrent/futures/c$a;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lh0/u;->x(Lx/z;Lh0/e0;Landroidx/concurrent/futures/c$a;)V

    return-void
.end method

.method public static synthetic o(Lh0/u;)V
    .locals 0

    invoke-direct {p0}, Lh0/u;->D()V

    return-void
.end method

.method private p()V
    .locals 4

    iget-boolean v0, p0, Lh0/u;->j:Z

    if-eqz v0, :cond_2

    iget v0, p0, Lh0/u;->i:I

    if-nez v0, :cond_2

    iget-object v0, p0, Lh0/u;->h:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lx/a1;

    invoke-interface {v1}, Lx/a1;->close()V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lh0/u;->k:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lh0/u$b;

    invoke-virtual {v1}, Lh0/u$b;->a()Landroidx/concurrent/futures/c$a;

    move-result-object v1

    new-instance v2, Ljava/lang/Exception;

    const-string v3, "Failed to snapshot: DefaultSurfaceProcessor is released."

    invoke-direct {v2, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Landroidx/concurrent/futures/c$a;->f(Ljava/lang/Throwable;)Z

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lh0/u;->h:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    iget-object v0, p0, Lh0/u;->a:Lh0/a0;

    invoke-virtual {v0}, Lh0/a0;->D()V

    iget-object v0, p0, Lh0/u;->b:Landroid/os/HandlerThread;

    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    :cond_2
    return-void
.end method

.method private q(Ljava/lang/Runnable;)V
    .locals 1

    new-instance v0, Lh0/r;

    invoke-direct {v0}, Lh0/r;-><init>()V

    invoke-direct {p0, p1, v0}, Lh0/u;->r(Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    return-void
.end method

.method private r(Ljava/lang/Runnable;Ljava/lang/Runnable;)V
    .locals 2

    :try_start_0
    iget-object v0, p0, Lh0/u;->c:Ljava/util/concurrent/Executor;

    new-instance v1, Lh0/q;

    invoke-direct {v1, p0, p2, p1}, Lh0/q;-><init>(Lh0/u;Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    const-string v0, "DefaultSurfaceProcessor"

    const-string v1, "Unable to executor runnable"

    invoke-static {v0, v1, p1}, Lx/r0;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-interface {p2}, Ljava/lang/Runnable;->run()V

    :goto_0
    return-void
.end method

.method private s(Ljava/lang/Throwable;)V
    .locals 2

    iget-object v0, p0, Lh0/u;->k:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lh0/u$b;

    invoke-virtual {v1}, Lh0/u$b;->a()Landroidx/concurrent/futures/c$a;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroidx/concurrent/futures/c$a;->f(Ljava/lang/Throwable;)Z

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lh0/u;->k:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->clear()V

    return-void
.end method

.method private t(Landroid/util/Size;[FI)Landroid/graphics/Bitmap;
    .locals 7

    const/16 v0, 0x10

    new-array v0, v0, [F

    const/4 v1, 0x0

    invoke-static {v0, v1}, Landroid/opengl/Matrix;->setIdentityM([FI)V

    const/high16 v1, 0x3f000000    # 0.5f

    invoke-static {v0, v1}, Landroidx/camera/core/impl/utils/o;->d([FF)V

    int-to-float v2, p3

    invoke-static {v0, v2, v1, v1}, Landroidx/camera/core/impl/utils/o;->c([FFFF)V

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    move-object v1, v0

    move-object v3, v0

    move-object v5, p2

    invoke-static/range {v1 .. v6}, Landroid/opengl/Matrix;->multiplyMM([FI[FI[FI)V

    invoke-static {p1, p3}, Landroidx/camera/core/impl/utils/r;->k(Landroid/util/Size;I)Landroid/util/Size;

    move-result-object p1

    iget-object p2, p0, Lh0/u;->a:Lh0/a0;

    invoke-virtual {p2, p1, v0}, Lh0/a0;->H(Landroid/util/Size;[F)Landroid/graphics/Bitmap;

    move-result-object p1

    return-object p1
.end method

.method private u(Lx/z;Lh0/e0;)V
    .locals 1

    new-instance v0, Lh0/o;

    invoke-direct {v0, p0, p1, p2}, Lh0/o;-><init>(Lh0/u;Lx/z;Lh0/e0;)V

    invoke-static {v0}, Landroidx/concurrent/futures/c;->a(Landroidx/concurrent/futures/c$c;)Lb5/a;

    move-result-object p1

    :try_start_0
    invoke-interface {p1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    move-exception p1

    :goto_0
    instance-of p2, p1, Ljava/util/concurrent/ExecutionException;

    if-eqz p2, :cond_0

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    :cond_0
    instance-of p2, p1, Ljava/lang/RuntimeException;

    if-eqz p2, :cond_1

    check-cast p1, Ljava/lang/RuntimeException;

    throw p1

    :cond_1
    new-instance p2, Ljava/lang/IllegalStateException;

    const-string v0, "Failed to create DefaultSurfaceProcessor"

    invoke-direct {p2, v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2
.end method

.method private static synthetic v()V
    .locals 0

    return-void
.end method

.method private synthetic w(Ljava/lang/Runnable;Ljava/lang/Runnable;)V
    .locals 1

    iget-boolean v0, p0, Lh0/u;->j:Z

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    goto :goto_0

    :cond_0
    invoke-interface {p2}, Ljava/lang/Runnable;->run()V

    :goto_0
    return-void
.end method

.method private synthetic x(Lx/z;Lh0/e0;Landroidx/concurrent/futures/c$a;)V
    .locals 1

    :try_start_0
    iget-object v0, p0, Lh0/u;->a:Lh0/a0;

    invoke-virtual {v0, p1, p2}, Lh0/a0;->w(Lx/z;Lh0/e0;)V

    const/4 p1, 0x0

    invoke-virtual {p3, p1}, Landroidx/concurrent/futures/c$a;->c(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p3, p1}, Landroidx/concurrent/futures/c$a;->f(Ljava/lang/Throwable;)Z

    :goto_0
    return-void
.end method

.method private synthetic y(Lx/z;Lh0/e0;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 1

    new-instance v0, Lh0/p;

    invoke-direct {v0, p0, p1, p2, p3}, Lh0/p;-><init>(Lh0/u;Lx/z;Lh0/e0;Landroidx/concurrent/futures/c$a;)V

    invoke-direct {p0, v0}, Lh0/u;->q(Ljava/lang/Runnable;)V

    const-string p1, "Init GlRenderer"

    return-object p1
.end method

.method private synthetic z(Landroid/graphics/SurfaceTexture;Landroid/view/Surface;Lx/l1$g;)V
    .locals 0

    const/4 p3, 0x0

    invoke-virtual {p1, p3}, Landroid/graphics/SurfaceTexture;->setOnFrameAvailableListener(Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;)V

    invoke-virtual {p1}, Landroid/graphics/SurfaceTexture;->release()V

    invoke-virtual {p2}, Landroid/view/Surface;->release()V

    iget p1, p0, Lh0/u;->i:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lh0/u;->i:I

    invoke-direct {p0}, Lh0/u;->p()V

    return-void
.end method


# virtual methods
.method public a(Lx/a1;)V
    .locals 2

    iget-object v0, p0, Lh0/u;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Lx/a1;->close()V

    return-void

    :cond_0
    new-instance v0, Lh0/f;

    invoke-direct {v0, p0, p1}, Lh0/f;-><init>(Lh0/u;Lx/a1;)V

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Lh0/k;

    invoke-direct {v1, p1}, Lh0/k;-><init>(Lx/a1;)V

    invoke-direct {p0, v0, v1}, Lh0/u;->r(Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    return-void
.end method

.method public b(Lx/l1;)V
    .locals 2

    iget-object v0, p0, Lh0/u;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lx/l1;->y()Z

    return-void

    :cond_0
    new-instance v0, Lh0/l;

    invoke-direct {v0, p0, p1}, Lh0/l;-><init>(Lh0/u;Lx/l1;)V

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Lh0/m;

    invoke-direct {v1, p1}, Lh0/m;-><init>(Lx/l1;)V

    invoke-direct {p0, v0, v1}, Lh0/u;->r(Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    return-void
.end method

.method public c(II)Lb5/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    new-instance v0, Lh0/h;

    invoke-direct {v0, p0, p1, p2}, Lh0/h;-><init>(Lh0/u;II)V

    invoke-static {v0}, Landroidx/concurrent/futures/c;->a(Landroidx/concurrent/futures/c$c;)Lb5/a;

    move-result-object p1

    invoke-static {p1}, Lb0/f;->j(Lb5/a;)Lb5/a;

    move-result-object p1

    return-object p1
.end method

.method public onFrameAvailable(Landroid/graphics/SurfaceTexture;)V
    .locals 9

    iget-object v0, p0, Lh0/u;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p1}, Landroid/graphics/SurfaceTexture;->updateTexImage()V

    iget-object v0, p0, Lh0/u;->f:[F

    invoke-virtual {p1, v0}, Landroid/graphics/SurfaceTexture;->getTransformMatrix([F)V

    const/4 v0, 0x0

    iget-object v1, p0, Lh0/u;->h:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/Surface;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lx/a1;

    iget-object v4, p0, Lh0/u;->g:[F

    iget-object v5, p0, Lh0/u;->f:[F

    invoke-interface {v2, v4, v5}, Lx/a1;->j([F[F)V

    invoke-interface {v2}, Lx/a1;->getFormat()I

    move-result v4

    const/16 v5, 0x22

    if-ne v4, v5, :cond_1

    :try_start_0
    iget-object v2, p0, Lh0/u;->a:Lh0/a0;

    invoke-virtual {p1}, Landroid/graphics/SurfaceTexture;->getTimestamp()J

    move-result-wide v4

    iget-object v6, p0, Lh0/u;->g:[F

    invoke-virtual {v2, v4, v5, v6, v3}, Lh0/a0;->G(J[FLandroid/view/Surface;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v2

    const-string v3, "DefaultSurfaceProcessor"

    const-string v4, "Failed to render with OpenGL."

    invoke-static {v3, v4, v2}, Lx/r0;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_1
    invoke-interface {v2}, Lx/a1;->getFormat()I

    move-result v4

    const/16 v5, 0x100

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-ne v4, v5, :cond_2

    const/4 v4, 0x1

    goto :goto_1

    :cond_2
    const/4 v4, 0x0

    :goto_1
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "Unsupported format: "

    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v2}, Lx/a1;->getFormat()I

    move-result v8

    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Lw0/h;->n(ZLjava/lang/String;)V

    if-nez v0, :cond_3

    goto :goto_2

    :cond_3
    const/4 v6, 0x0

    :goto_2
    const-string v0, "Only one JPEG output is supported."

    invoke-static {v6, v0}, Lw0/h;->n(ZLjava/lang/String;)V

    new-instance v0, Lo7/n;

    invoke-interface {v2}, Lx/a1;->M()Landroid/util/Size;

    move-result-object v2

    iget-object v4, p0, Lh0/u;->g:[F

    invoke-virtual {v4}, [F->clone()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [F

    invoke-direct {v0, v3, v2, v4}, Lo7/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_4
    :try_start_1
    invoke-direct {p0, v0}, Lh0/u;->H(Lo7/n;)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_3

    :catch_1
    move-exception p1

    invoke-direct {p0, p1}, Lh0/u;->s(Ljava/lang/Throwable;)V

    :goto_3
    return-void
.end method

.method public release()V
    .locals 2

    iget-object v0, p0, Lh0/u;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Lh0/n;

    invoke-direct {v0, p0}, Lh0/n;-><init>(Lh0/u;)V

    invoke-direct {p0, v0}, Lh0/u;->q(Ljava/lang/Runnable;)V

    return-void
.end method
