.class final Ln6/t$d;
.super Lkotlin/jvm/internal/l;
.source "SourceFile"

# interfaces
.implements Ly7/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln6/t;-><init>(Landroid/app/Activity;Lio/flutter/view/TextureRegistry;Ly7/r;Ly7/l;Ly7/l;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/l;",
        "Ly7/l<",
        "Ljava/util/List<",
        "Lb6/a;",
        ">;",
        "Lo7/r;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic e:Ln6/t;

.field final synthetic f:Landroidx/camera/core/o;

.field final synthetic g:Landroid/media/Image;


# direct methods
.method constructor <init>(Ln6/t;Landroidx/camera/core/o;Landroid/media/Image;)V
    .locals 0

    iput-object p1, p0, Ln6/t$d;->e:Ln6/t;

    iput-object p2, p0, Ln6/t$d;->f:Landroidx/camera/core/o;

    iput-object p3, p0, Ln6/t$d;->g:Landroid/media/Image;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/l;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lb6/a;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Ln6/t$d;->e:Ln6/t;

    invoke-static {v0}, Ln6/t;->p(Ln6/t;)Lo6/b;

    move-result-object v0

    sget-object v1, Lo6/b;->NO_DUPLICATES:Lo6/b;

    if-ne v0, v1, :cond_3

    invoke-static {p1}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb6/a;

    invoke-virtual {v2}, Lb6/a;->l()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-static {v0}, Lp7/l;->B(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    iget-object v1, p0, Ln6/t$d;->e:Ln6/t;

    invoke-static {v1}, Ln6/t;->q(Ln6/t;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/jvm/internal/k;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    return-void

    :cond_2
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    if-eqz v1, :cond_3

    iget-object v1, p0, Ln6/t$d;->e:Ln6/t;

    invoke-static {v1, v0}, Ln6/t;->v(Ln6/t;Ljava/util/List;)V

    :cond_3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_4
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb6/a;

    iget-object v2, p0, Ln6/t$d;->e:Ln6/t;

    invoke-virtual {v2}, Ln6/t;->H()Ljava/util/List;

    move-result-object v2

    if-nez v2, :cond_5

    invoke-static {v1}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    :goto_2
    invoke-static {v1}, Ln6/c0;->m(Lb6/a;)Ljava/util/Map;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_5
    iget-object v2, p0, Ln6/t$d;->e:Ln6/t;

    invoke-virtual {v2}, Ln6/t;->H()Ljava/util/List;

    move-result-object v3

    invoke-static {v3}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    invoke-static {v1}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    iget-object v4, p0, Ln6/t$d;->f:Landroidx/camera/core/o;

    const-string v5, "$imageProxy"

    invoke-static {v4, v5}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, v3, v1, v4}, Ln6/t;->I(Ljava/util/List;Lb6/a;Landroidx/camera/core/o;)Z

    move-result v2

    if-eqz v2, :cond_4

    goto :goto_2

    :cond_6
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_7

    return-void

    :cond_7
    iget-object p1, p0, Ln6/t$d;->e:Ln6/t;

    invoke-static {p1}, Ln6/t;->t(Ln6/t;)Z

    move-result p1

    if-nez p1, :cond_8

    iget-object p1, p0, Ln6/t$d;->e:Ln6/t;

    invoke-static {p1}, Ln6/t;->r(Ln6/t;)Ly7/r;

    move-result-object p1

    const/4 v1, 0x0

    invoke-interface {p1, v0, v1, v1, v1}, Ly7/r;->f(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_8
    iget-object p1, p0, Ln6/t$d;->g:Landroid/media/Image;

    invoke-virtual {p1}, Landroid/media/Image;->getWidth()I

    move-result p1

    iget-object v1, p0, Ln6/t$d;->g:Landroid/media/Image;

    invoke-virtual {v1}, Landroid/media/Image;->getHeight()I

    move-result v1

    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {p1, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object p1

    const-string v1, "createBitmap(...)"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lp6/b;

    iget-object v2, p0, Ln6/t$d;->e:Ln6/t;

    invoke-static {v2}, Ln6/t;->n(Ln6/t;)Landroid/app/Activity;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    const-string v3, "getApplicationContext(...)"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, v2}, Lp6/b;-><init>(Landroid/content/Context;)V

    iget-object v2, p0, Ln6/t$d;->g:Landroid/media/Image;

    invoke-virtual {v1, v2, p1}, Lp6/b;->b(Landroid/media/Image;Landroid/graphics/Bitmap;)V

    iget-object v1, p0, Ln6/t$d;->e:Ln6/t;

    invoke-static {v1}, Ln6/t;->o(Ln6/t;)Lx/i;

    move-result-object v2

    if-eqz v2, :cond_9

    invoke-interface {v2}, Lx/i;->a()Lx/p;

    move-result-object v2

    if-eqz v2, :cond_9

    invoke-interface {v2}, Lx/p;->a()I

    move-result v2

    int-to-float v2, v2

    goto :goto_3

    :cond_9
    const/high16 v2, 0x42b40000    # 90.0f

    :goto_3
    invoke-static {v1, p1, v2}, Ln6/t;->u(Ln6/t;Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;

    move-result-object p1

    new-instance v1, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    sget-object v2, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    const/16 v3, 0x64

    invoke-virtual {p1, v2, v3, v1}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v1

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v2

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v3

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    iget-object p1, p0, Ln6/t$d;->e:Ln6/t;

    invoke-static {p1}, Ln6/t;->r(Ln6/t;)Ly7/r;

    move-result-object p1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {p1, v0, v1, v2, v3}, Ly7/r;->f(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Ln6/t$d;->a(Ljava/util/List;)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method
