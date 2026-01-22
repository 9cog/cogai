.class public final Landroidx/camera/camera2/Camera2Config;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/camera/camera2/Camera2Config$DefaultProvider;
    }
.end annotation


# direct methods
.method public static synthetic a(Landroid/content/Context;)Landroidx/camera/core/impl/v2;
    .locals 0

    invoke-static {p0}, Landroidx/camera/camera2/Camera2Config;->e(Landroid/content/Context;)Landroidx/camera/core/impl/v2;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic b(Landroid/content/Context;Ljava/lang/Object;Ljava/util/Set;)Landroidx/camera/core/impl/c0;
    .locals 0

    invoke-static {p0, p1, p2}, Landroidx/camera/camera2/Camera2Config;->d(Landroid/content/Context;Ljava/lang/Object;Ljava/util/Set;)Landroidx/camera/core/impl/c0;

    move-result-object p0

    return-object p0
.end method

.method public static c()Lx/x;
    .locals 4

    new-instance v0, Lq/a;

    invoke-direct {v0}, Lq/a;-><init>()V

    new-instance v1, Lq/b;

    invoke-direct {v1}, Lq/b;-><init>()V

    new-instance v2, Lq/c;

    invoke-direct {v2}, Lq/c;-><init>()V

    new-instance v3, Lx/x$a;

    invoke-direct {v3}, Lx/x$a;-><init>()V

    invoke-virtual {v3, v0}, Lx/x$a;->c(Landroidx/camera/core/impl/d0$a;)Lx/x$a;

    move-result-object v0

    invoke-virtual {v0, v1}, Lx/x$a;->d(Landroidx/camera/core/impl/c0$a;)Lx/x$a;

    move-result-object v0

    invoke-virtual {v0, v2}, Lx/x$a;->g(Landroidx/camera/core/impl/v2$c;)Lx/x$a;

    move-result-object v0

    invoke-virtual {v0}, Lx/x$a;->a()Lx/x;

    move-result-object v0

    return-object v0
.end method

.method private static synthetic d(Landroid/content/Context;Ljava/lang/Object;Ljava/util/Set;)Landroidx/camera/core/impl/c0;
    .locals 1

    :try_start_0
    new-instance v0, Landroidx/camera/camera2/internal/f1;

    invoke-direct {v0, p0, p1, p2}, Landroidx/camera/camera2/internal/f1;-><init>(Landroid/content/Context;Ljava/lang/Object;Ljava/util/Set;)V
    :try_end_0
    .catch Lx/s; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception p0

    new-instance p1, Lx/q0;

    invoke-direct {p1, p0}, Lx/q0;-><init>(Ljava/lang/Throwable;)V

    throw p1
.end method

.method private static synthetic e(Landroid/content/Context;)Landroidx/camera/core/impl/v2;
    .locals 1

    new-instance v0, Landroidx/camera/camera2/internal/j1;

    invoke-direct {v0, p0}, Landroidx/camera/camera2/internal/j1;-><init>(Landroid/content/Context;)V

    return-object v0
.end method
