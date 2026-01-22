.class public Lt/g;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Ljava/lang/String;Landroidx/camera/camera2/internal/compat/f0;)Landroidx/camera/core/impl/b2;
    .locals 1

    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    invoke-static {p1}, Lt/a;->c(Landroidx/camera/camera2/internal/compat/f0;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lt/a;

    invoke-direct {v0, p1}, Lt/a;-><init>(Landroidx/camera/camera2/internal/compat/f0;)V

    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_0
    invoke-static {p1}, Lt/c;->b(Landroidx/camera/camera2/internal/compat/f0;)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Lt/c;

    invoke-direct {v0}, Lt/c;-><init>()V

    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_1
    invoke-static {p1}, Lt/z;->a(Landroidx/camera/camera2/internal/compat/f0;)Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, Lt/z;

    invoke-direct {v0}, Lt/z;-><init>()V

    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_2
    invoke-static {p1}, Lt/e;->a(Landroidx/camera/camera2/internal/compat/f0;)Z

    move-result v0

    if-eqz v0, :cond_3

    new-instance v0, Lt/e;

    invoke-direct {v0, p1}, Lt/e;-><init>(Landroidx/camera/camera2/internal/compat/f0;)V

    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_3
    invoke-static {p1}, Lt/w;->a(Landroidx/camera/camera2/internal/compat/f0;)Z

    move-result v0

    if-eqz v0, :cond_4

    new-instance v0, Lt/w;

    invoke-direct {v0}, Lt/w;-><init>()V

    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_4
    invoke-static {p1}, Lt/f;->a(Landroidx/camera/camera2/internal/compat/f0;)Z

    move-result v0

    if-eqz v0, :cond_5

    new-instance v0, Lt/f;

    invoke-direct {v0}, Lt/f;-><init>()V

    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_5
    invoke-static {p1}, Lt/j0;->d(Landroidx/camera/camera2/internal/compat/f0;)Z

    move-result v0

    if-eqz v0, :cond_6

    new-instance v0, Lt/j0;

    invoke-direct {v0}, Lt/j0;-><init>()V

    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_6
    invoke-static {p1}, Lt/s;->b(Landroidx/camera/camera2/internal/compat/f0;)Z

    move-result v0

    if-eqz v0, :cond_7

    new-instance v0, Lt/s;

    invoke-direct {v0}, Lt/s;-><init>()V

    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_7
    invoke-static {p1}, Lt/b;->a(Landroidx/camera/camera2/internal/compat/f0;)Z

    move-result v0

    if-eqz v0, :cond_8

    new-instance v0, Lt/b;

    invoke-direct {v0}, Lt/b;-><init>()V

    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_8
    invoke-static {p1}, Lt/j;->a(Landroidx/camera/camera2/internal/compat/f0;)Z

    move-result v0

    if-eqz v0, :cond_9

    new-instance v0, Lt/j;

    invoke-direct {v0}, Lt/j;-><init>()V

    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_9
    invoke-static {p1}, Lt/b0;->a(Landroidx/camera/camera2/internal/compat/f0;)Z

    move-result v0

    if-eqz v0, :cond_a

    new-instance v0, Lt/b0;

    invoke-direct {v0}, Lt/b0;-><init>()V

    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_a
    invoke-static {p1}, Lt/i;->a(Landroidx/camera/camera2/internal/compat/f0;)Z

    move-result v0

    if-eqz v0, :cond_b

    new-instance v0, Lt/i;

    invoke-direct {v0}, Lt/i;-><init>()V

    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_b
    invoke-static {p1}, Lt/u;->a(Landroidx/camera/camera2/internal/compat/f0;)Z

    move-result v0

    if-eqz v0, :cond_c

    new-instance v0, Lt/u;

    invoke-direct {v0}, Lt/u;-><init>()V

    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_c
    invoke-static {p1}, Lt/x;->a(Landroidx/camera/camera2/internal/compat/f0;)Z

    move-result v0

    if-eqz v0, :cond_d

    new-instance v0, Lt/x;

    invoke-direct {v0}, Lt/x;-><init>()V

    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_d
    invoke-static {p1}, Lt/t;->a(Landroidx/camera/camera2/internal/compat/f0;)Z

    move-result p1

    if-eqz p1, :cond_e

    new-instance p1, Lt/t;

    invoke-direct {p1}, Lt/t;-><init>()V

    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_e
    new-instance p1, Landroidx/camera/core/impl/b2;

    invoke-direct {p1, p0}, Landroidx/camera/core/impl/b2;-><init>(Ljava/util/List;)V

    return-object p1
.end method
