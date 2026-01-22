.class public final synthetic Landroidx/camera/camera2/internal/compat/y0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Landroid/content/Context;Landroid/os/Handler;)Landroidx/camera/camera2/internal/compat/x0$b;
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    new-instance p1, Landroidx/camera/camera2/internal/compat/e1;

    invoke-direct {p1, p0}, Landroidx/camera/camera2/internal/compat/e1;-><init>(Landroid/content/Context;)V

    return-object p1

    :cond_0
    const/16 v1, 0x1d

    if-lt v0, v1, :cond_1

    new-instance p1, Landroidx/camera/camera2/internal/compat/c1;

    invoke-direct {p1, p0}, Landroidx/camera/camera2/internal/compat/c1;-><init>(Landroid/content/Context;)V

    return-object p1

    :cond_1
    const/16 v1, 0x1c

    if-lt v0, v1, :cond_2

    invoke-static {p0}, Landroidx/camera/camera2/internal/compat/b1;->h(Landroid/content/Context;)Landroidx/camera/camera2/internal/compat/b1;

    move-result-object p0

    return-object p0

    :cond_2
    invoke-static {p0, p1}, Landroidx/camera/camera2/internal/compat/f1;->g(Landroid/content/Context;Landroid/os/Handler;)Landroidx/camera/camera2/internal/compat/f1;

    move-result-object p0

    return-object p0
.end method
