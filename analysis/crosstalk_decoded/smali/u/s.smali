.class public Lu/s;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Landroidx/camera/camera2/internal/compat/f0;)I
    .locals 1

    const-class v0, Lt/a0;

    invoke-static {v0}, Lt/l;->a(Ljava/lang/Class;)Landroidx/camera/core/impl/a2;

    move-result-object v0

    check-cast v0, Lt/a0;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lt/a0;->a()I

    move-result p1

    return p1

    :cond_0
    invoke-static {p1, p2}, Lt/g;->a(Ljava/lang/String;Landroidx/camera/camera2/internal/compat/f0;)Landroidx/camera/core/impl/b2;

    move-result-object p1

    const-class p2, Lt/c;

    invoke-virtual {p1, p2}, Landroidx/camera/core/impl/b2;->b(Ljava/lang/Class;)Landroidx/camera/core/impl/a2;

    move-result-object p1

    check-cast p1, Lt/c;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lt/c;->a()I

    move-result p1

    return p1

    :cond_1
    const/4 p1, 0x3

    return p1
.end method
