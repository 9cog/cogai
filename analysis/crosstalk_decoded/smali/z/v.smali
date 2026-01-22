.class public Lz/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh0/b0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lh0/b0<",
        "Lh0/c0<",
        "Landroidx/camera/core/o;",
        ">;",
        "Landroidx/camera/core/o;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lh0/c0;)Landroidx/camera/core/o;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh0/c0<",
            "Landroidx/camera/core/o;",
            ">;)",
            "Landroidx/camera/core/o;"
        }
    .end annotation

    invoke-virtual {p1}, Lh0/c0;->c()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/camera/core/o;

    invoke-interface {v0}, Landroidx/camera/core/o;->x()Lx/k0;

    move-result-object v1

    invoke-interface {v1}, Lx/k0;->a()Landroidx/camera/core/impl/o2;

    move-result-object v1

    invoke-interface {v0}, Landroidx/camera/core/o;->x()Lx/k0;

    move-result-object v2

    invoke-interface {v2}, Lx/k0;->c()J

    move-result-wide v2

    invoke-virtual {p1}, Lh0/c0;->f()I

    move-result v4

    invoke-virtual {p1}, Lh0/c0;->g()Landroid/graphics/Matrix;

    move-result-object v5

    invoke-static {v1, v2, v3, v4, v5}, Lx/p0;->e(Landroidx/camera/core/impl/o2;JILandroid/graphics/Matrix;)Lx/k0;

    move-result-object v1

    new-instance v2, Landroidx/camera/core/u;

    invoke-virtual {p1}, Lh0/c0;->h()Landroid/util/Size;

    move-result-object v3

    invoke-direct {v2, v0, v3, v1}, Landroidx/camera/core/u;-><init>(Landroidx/camera/core/o;Landroid/util/Size;Lx/k0;)V

    invoke-virtual {p1}, Lh0/c0;->b()Landroid/graphics/Rect;

    move-result-object p1

    invoke-interface {v2, p1}, Landroidx/camera/core/o;->w(Landroid/graphics/Rect;)V

    return-object v2
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lh0/c0;

    invoke-virtual {p0, p1}, Lz/v;->a(Lh0/c0;)Landroidx/camera/core/o;

    move-result-object p1

    return-object p1
.end method
