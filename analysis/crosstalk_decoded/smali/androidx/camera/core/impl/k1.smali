.class public final synthetic Landroidx/camera/core/impl/k1;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Landroidx/camera/core/impl/l1;)Lx/z;
    .locals 2

    sget-object v0, Landroidx/camera/core/impl/l1;->g:Landroidx/camera/core/impl/t0$a;

    sget-object v1, Lx/z;->c:Lx/z;

    invoke-interface {p0, v0, v1}, Landroidx/camera/core/impl/d2;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lx/z;

    invoke-static {p0}, Lw0/h;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lx/z;

    return-object p0
.end method

.method public static b(Landroidx/camera/core/impl/l1;)I
    .locals 1

    sget-object v0, Landroidx/camera/core/impl/l1;->f:Landroidx/camera/core/impl/t0$a;

    invoke-interface {p0, v0}, Landroidx/camera/core/impl/d2;->a(Landroidx/camera/core/impl/t0$a;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Integer;

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    return p0
.end method
