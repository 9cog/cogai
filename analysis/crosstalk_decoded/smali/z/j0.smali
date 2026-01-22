.class public final Lz/j0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/camera/core/o;


# instance fields
.field private final e:Ljava/lang/Object;

.field private final f:I

.field private final g:I

.field private final h:Landroid/graphics/Rect;

.field i:[Landroidx/camera/core/o$a;

.field private final j:Lx/k0;


# direct methods
.method public constructor <init>(Landroid/graphics/Bitmap;Landroid/graphics/Rect;ILandroid/graphics/Matrix;J)V
    .locals 10

    invoke-static {p1}, Lg0/b;->b(Landroid/graphics/Bitmap;)Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v3

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v4

    const/4 v2, 0x4

    move-object v0, p0

    move-object v5, p2

    move v6, p3

    move-object v7, p4

    move-wide v8, p5

    invoke-direct/range {v0 .. v9}, Lz/j0;-><init>(Ljava/nio/ByteBuffer;IIILandroid/graphics/Rect;ILandroid/graphics/Matrix;J)V

    return-void
.end method

.method public constructor <init>(Lh0/c0;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh0/c0<",
            "Landroid/graphics/Bitmap;",
            ">;)V"
        }
    .end annotation

    invoke-virtual {p1}, Lh0/c0;->c()Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Landroid/graphics/Bitmap;

    invoke-virtual {p1}, Lh0/c0;->b()Landroid/graphics/Rect;

    move-result-object v3

    invoke-virtual {p1}, Lh0/c0;->f()I

    move-result v4

    invoke-virtual {p1}, Lh0/c0;->g()Landroid/graphics/Matrix;

    move-result-object v5

    invoke-virtual {p1}, Lh0/c0;->a()Landroidx/camera/core/impl/t;

    move-result-object p1

    invoke-interface {p1}, Landroidx/camera/core/impl/t;->c()J

    move-result-wide v6

    move-object v1, p0

    invoke-direct/range {v1 .. v7}, Lz/j0;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Rect;ILandroid/graphics/Matrix;J)V

    return-void
.end method

.method public constructor <init>(Ljava/nio/ByteBuffer;IIILandroid/graphics/Rect;ILandroid/graphics/Matrix;J)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lz/j0;->e:Ljava/lang/Object;

    iput p3, p0, Lz/j0;->f:I

    iput p4, p0, Lz/j0;->g:I

    iput-object p5, p0, Lz/j0;->h:Landroid/graphics/Rect;

    invoke-static {p8, p9, p6, p7}, Lz/j0;->b(JILandroid/graphics/Matrix;)Lx/k0;

    move-result-object p4

    iput-object p4, p0, Lz/j0;->j:Lx/k0;

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    const/4 p4, 0x1

    new-array p4, p4, [Landroidx/camera/core/o$a;

    mul-int p3, p3, p2

    invoke-static {p1, p3, p2}, Lz/j0;->c(Ljava/nio/ByteBuffer;II)Landroidx/camera/core/o$a;

    move-result-object p1

    const/4 p2, 0x0

    aput-object p1, p4, p2

    iput-object p4, p0, Lz/j0;->i:[Landroidx/camera/core/o$a;

    return-void
.end method

.method private a()V
    .locals 3

    iget-object v0, p0, Lz/j0;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lz/j0;->i:[Landroidx/camera/core/o$a;

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const-string v2, "The image is closed."

    invoke-static {v1, v2}, Lw0/h;->n(ZLjava/lang/String;)V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method private static b(JILandroid/graphics/Matrix;)Lx/k0;
    .locals 1

    new-instance v0, Lz/j0$b;

    invoke-direct {v0, p0, p1, p2, p3}, Lz/j0$b;-><init>(JILandroid/graphics/Matrix;)V

    return-object v0
.end method

.method private static c(Ljava/nio/ByteBuffer;II)Landroidx/camera/core/o$a;
    .locals 1

    new-instance v0, Lz/j0$a;

    invoke-direct {v0, p1, p2, p0}, Lz/j0$a;-><init>(IILjava/nio/ByteBuffer;)V

    return-object v0
.end method


# virtual methods
.method public E()Landroid/media/Image;
    .locals 2

    iget-object v0, p0, Lz/j0;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-direct {p0}, Lz/j0;->a()V

    const/4 v1, 0x0

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public close()V
    .locals 2

    iget-object v0, p0, Lz/j0;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-direct {p0}, Lz/j0;->a()V

    const/4 v1, 0x0

    iput-object v1, p0, Lz/j0;->i:[Landroidx/camera/core/o$a;

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public e()[Landroidx/camera/core/o$a;
    .locals 2

    iget-object v0, p0, Lz/j0;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-direct {p0}, Lz/j0;->a()V

    iget-object v1, p0, Lz/j0;->i:[Landroidx/camera/core/o$a;

    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v1, [Landroidx/camera/core/o$a;

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public getFormat()I
    .locals 2

    iget-object v0, p0, Lz/j0;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-direct {p0}, Lz/j0;->a()V

    const/4 v1, 0x1

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public getHeight()I
    .locals 2

    iget-object v0, p0, Lz/j0;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-direct {p0}, Lz/j0;->a()V

    iget v1, p0, Lz/j0;->g:I

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public getWidth()I
    .locals 2

    iget-object v0, p0, Lz/j0;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-direct {p0}, Lz/j0;->a()V

    iget v1, p0, Lz/j0;->f:I

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public w(Landroid/graphics/Rect;)V
    .locals 2

    iget-object v0, p0, Lz/j0;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-direct {p0}, Lz/j0;->a()V

    if-eqz p1, :cond_0

    iget-object v1, p0, Lz/j0;->h:Landroid/graphics/Rect;

    invoke-virtual {v1, p1}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    :cond_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public x()Lx/k0;
    .locals 2

    iget-object v0, p0, Lz/j0;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-direct {p0}, Lz/j0;->a()V

    iget-object v1, p0, Lz/j0;->j:Lx/k0;

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
