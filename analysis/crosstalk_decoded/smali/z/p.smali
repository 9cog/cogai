.class final Lz/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh0/b0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz/p$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lh0/b0<",
        "Lz/p$a;",
        "Lh0/c0<",
        "[B>;>;"
    }
.end annotation


# instance fields
.field private final a:Lf0/d;


# direct methods
.method constructor <init>(Landroidx/camera/core/impl/b2;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lf0/d;

    invoke-direct {v0, p1}, Lf0/d;-><init>(Landroidx/camera/core/impl/b2;)V

    iput-object v0, p0, Lz/p;->a:Lf0/d;

    return-void
.end method

.method private static b([B)Landroidx/camera/core/impl/utils/h;
    .locals 3

    :try_start_0
    new-instance v0, Ljava/io/ByteArrayInputStream;

    invoke-direct {v0, p0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    invoke-static {v0}, Landroidx/camera/core/impl/utils/h;->h(Ljava/io/InputStream;)Landroidx/camera/core/impl/utils/h;

    move-result-object p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    new-instance v0, Lx/j0;

    const/4 v1, 0x0

    const-string v2, "Failed to extract Exif from YUV-generated JPEG"

    invoke-direct {v0, v1, v2, p0}, Lx/j0;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method private c(Lz/p$a;)Lh0/c0;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz/p$a;",
            ")",
            "Lh0/c0<",
            "[B>;"
        }
    .end annotation

    invoke-virtual {p1}, Lz/p$a;->b()Lh0/c0;

    move-result-object p1

    iget-object v0, p0, Lz/p;->a:Lf0/d;

    invoke-virtual {p1}, Lh0/c0;->c()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/camera/core/o;

    invoke-virtual {v0, v1}, Lf0/d;->a(Landroidx/camera/core/o;)[B

    move-result-object v2

    invoke-virtual {p1}, Lh0/c0;->d()Landroidx/camera/core/impl/utils/h;

    move-result-object v3

    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, Lh0/c0;->h()Landroid/util/Size;

    move-result-object v5

    invoke-virtual {p1}, Lh0/c0;->b()Landroid/graphics/Rect;

    move-result-object v6

    invoke-virtual {p1}, Lh0/c0;->f()I

    move-result v7

    invoke-virtual {p1}, Lh0/c0;->g()Landroid/graphics/Matrix;

    move-result-object v8

    invoke-virtual {p1}, Lh0/c0;->a()Landroidx/camera/core/impl/t;

    move-result-object v9

    const/16 v4, 0x100

    invoke-static/range {v2 .. v9}, Lh0/c0;->m([BLandroidx/camera/core/impl/utils/h;ILandroid/util/Size;Landroid/graphics/Rect;ILandroid/graphics/Matrix;Landroidx/camera/core/impl/t;)Lh0/c0;

    move-result-object p1

    return-object p1
.end method

.method private d(Lz/p$a;)Lh0/c0;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz/p$a;",
            ")",
            "Lh0/c0<",
            "[B>;"
        }
    .end annotation

    invoke-virtual {p1}, Lz/p$a;->b()Lh0/c0;

    move-result-object v0

    invoke-virtual {v0}, Lh0/c0;->c()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/camera/core/o;

    invoke-virtual {v0}, Lh0/c0;->b()Landroid/graphics/Rect;

    move-result-object v2

    :try_start_0
    invoke-virtual {p1}, Lz/p$a;->a()I

    move-result p1

    invoke-virtual {v0}, Lh0/c0;->f()I

    move-result v3

    invoke-static {v1, v2, p1, v3}, Lg0/b;->c(Landroidx/camera/core/o;Landroid/graphics/Rect;II)[B

    move-result-object v4
    :try_end_0
    .catch Lg0/b$a; {:try_start_0 .. :try_end_0} :catch_0

    invoke-static {v4}, Lz/p;->b([B)Landroidx/camera/core/impl/utils/h;

    move-result-object v5

    const/16 v6, 0x100

    new-instance v7, Landroid/util/Size;

    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    move-result p1

    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    move-result v1

    invoke-direct {v7, p1, v1}, Landroid/util/Size;-><init>(II)V

    new-instance v8, Landroid/graphics/Rect;

    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    move-result p1

    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    move-result v1

    const/4 v3, 0x0

    invoke-direct {v8, v3, v3, p1, v1}, Landroid/graphics/Rect;-><init>(IIII)V

    invoke-virtual {v0}, Lh0/c0;->f()I

    move-result v9

    invoke-virtual {v0}, Lh0/c0;->g()Landroid/graphics/Matrix;

    move-result-object p1

    invoke-static {p1, v2}, Landroidx/camera/core/impl/utils/r;->p(Landroid/graphics/Matrix;Landroid/graphics/Rect;)Landroid/graphics/Matrix;

    move-result-object v10

    invoke-virtual {v0}, Lh0/c0;->a()Landroidx/camera/core/impl/t;

    move-result-object v11

    invoke-static/range {v4 .. v11}, Lh0/c0;->m([BLandroidx/camera/core/impl/utils/h;ILandroid/util/Size;Landroid/graphics/Rect;ILandroid/graphics/Matrix;Landroidx/camera/core/impl/t;)Lh0/c0;

    move-result-object p1

    return-object p1

    :catch_0
    move-exception p1

    new-instance v0, Lx/j0;

    const/4 v1, 0x1

    const-string v2, "Failed to encode the image to JPEG."

    invoke-direct {v0, v1, v2, p1}, Lx/j0;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method


# virtual methods
.method public a(Lz/p$a;)Lh0/c0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz/p$a;",
            ")",
            "Lh0/c0<",
            "[B>;"
        }
    .end annotation

    :try_start_0
    invoke-virtual {p1}, Lz/p$a;->b()Lh0/c0;

    move-result-object v0

    invoke-virtual {v0}, Lh0/c0;->e()I

    move-result v0

    const/16 v1, 0x23

    if-eq v0, v1, :cond_1

    const/16 v1, 0x100

    if-ne v0, v1, :cond_0

    invoke-direct {p0, p1}, Lz/p;->c(Lz/p$a;)Lh0/c0;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    invoke-virtual {p1}, Lz/p$a;->b()Lh0/c0;

    move-result-object p1

    invoke-virtual {p1}, Lh0/c0;->c()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/camera/core/o;

    invoke-interface {p1}, Landroidx/camera/core/o;->close()V

    return-object v0

    :cond_0
    :try_start_1
    new-instance v1, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Unexpected format: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    invoke-direct {p0, p1}, Lz/p;->d(Lz/p$a;)Lh0/c0;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-virtual {p1}, Lz/p$a;->b()Lh0/c0;

    move-result-object p1

    invoke-virtual {p1}, Lh0/c0;->c()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/camera/core/o;

    invoke-interface {p1}, Landroidx/camera/core/o;->close()V

    throw v0
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lz/p$a;

    invoke-virtual {p0, p1}, Lz/p;->a(Lz/p$a;)Lh0/c0;

    move-result-object p1

    return-object p1
.end method
