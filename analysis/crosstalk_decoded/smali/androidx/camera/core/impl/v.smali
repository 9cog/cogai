.class public final synthetic Landroidx/camera/core/impl/v;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Landroidx/camera/core/impl/w;Landroidx/camera/core/impl/i2;)Landroidx/camera/core/impl/i2;
    .locals 1

    sget-object v0, Landroidx/camera/core/impl/w;->d:Landroidx/camera/core/impl/t0$a;

    invoke-interface {p0, v0, p1}, Landroidx/camera/core/impl/d2;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroidx/camera/core/impl/i2;

    return-object p0
.end method

.method public static b(Landroidx/camera/core/impl/w;)I
    .locals 2

    sget-object v0, Landroidx/camera/core/impl/w;->c:Landroidx/camera/core/impl/t0$a;

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {p0, v0, v1}, Landroidx/camera/core/impl/d2;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Integer;

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    return p0
.end method

.method public static c(Landroidx/camera/core/impl/w;)Landroidx/camera/core/impl/v2;
    .locals 2

    sget-object v0, Landroidx/camera/core/impl/w;->a:Landroidx/camera/core/impl/t0$a;

    sget-object v1, Landroidx/camera/core/impl/v2;->a:Landroidx/camera/core/impl/v2;

    invoke-interface {p0, v0, v1}, Landroidx/camera/core/impl/d2;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroidx/camera/core/impl/v2;

    return-object p0
.end method
