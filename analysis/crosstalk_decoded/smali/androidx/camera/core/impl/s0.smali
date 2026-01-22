.class public final synthetic Landroidx/camera/core/impl/s0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Landroidx/camera/core/impl/t0$c;Landroidx/camera/core/impl/t0$c;)Z
    .locals 2

    sget-object v0, Landroidx/camera/core/impl/t0$c;->ALWAYS_OVERRIDE:Landroidx/camera/core/impl/t0$c;

    const/4 v1, 0x1

    if-ne p0, v0, :cond_0

    if-ne p1, v0, :cond_0

    return v1

    :cond_0
    sget-object v0, Landroidx/camera/core/impl/t0$c;->REQUIRED:Landroidx/camera/core/impl/t0$c;

    if-ne p0, v0, :cond_1

    if-ne p1, v0, :cond_1

    return v1

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method public static b(Landroidx/camera/core/impl/t0;Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/t0;
    .locals 3

    if-nez p0, :cond_0

    if-nez p1, :cond_0

    invoke-static {}, Landroidx/camera/core/impl/x1;->S()Landroidx/camera/core/impl/x1;

    move-result-object p0

    return-object p0

    :cond_0
    if-eqz p1, :cond_1

    invoke-static {p1}, Landroidx/camera/core/impl/u1;->W(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/u1;

    move-result-object v0

    goto :goto_0

    :cond_1
    invoke-static {}, Landroidx/camera/core/impl/u1;->V()Landroidx/camera/core/impl/u1;

    move-result-object v0

    :goto_0
    if-eqz p0, :cond_2

    invoke-interface {p0}, Landroidx/camera/core/impl/t0;->c()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/camera/core/impl/t0$a;

    invoke-static {v0, p1, p0, v2}, Landroidx/camera/core/impl/s0;->c(Landroidx/camera/core/impl/u1;Landroidx/camera/core/impl/t0;Landroidx/camera/core/impl/t0;Landroidx/camera/core/impl/t0$a;)V

    goto :goto_1

    :cond_2
    invoke-static {v0}, Landroidx/camera/core/impl/x1;->T(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/x1;

    move-result-object p0

    return-object p0
.end method

.method public static c(Landroidx/camera/core/impl/u1;Landroidx/camera/core/impl/t0;Landroidx/camera/core/impl/t0;Landroidx/camera/core/impl/t0$a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/u1;",
            "Landroidx/camera/core/impl/t0;",
            "Landroidx/camera/core/impl/t0;",
            "Landroidx/camera/core/impl/t0$a<",
            "*>;)V"
        }
    .end annotation

    sget-object v0, Landroidx/camera/core/impl/n1;->p:Landroidx/camera/core/impl/t0$a;

    invoke-static {p3, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    invoke-interface {p2, p3, v0}, Landroidx/camera/core/impl/t0;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Li0/c;

    invoke-interface {p1, p3, v0}, Landroidx/camera/core/impl/t0;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Li0/c;

    invoke-interface {p2, p3}, Landroidx/camera/core/impl/t0;->B(Landroidx/camera/core/impl/t0$a;)Landroidx/camera/core/impl/t0$c;

    move-result-object p2

    invoke-static {p1, v1}, Landroidx/camera/core/impl/utils/p;->a(Li0/c;Li0/c;)Li0/c;

    move-result-object p1

    invoke-virtual {p0, p3, p2, p1}, Landroidx/camera/core/impl/u1;->o(Landroidx/camera/core/impl/t0$a;Landroidx/camera/core/impl/t0$c;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    invoke-interface {p2, p3}, Landroidx/camera/core/impl/t0;->B(Landroidx/camera/core/impl/t0$a;)Landroidx/camera/core/impl/t0$c;

    move-result-object p1

    invoke-interface {p2, p3}, Landroidx/camera/core/impl/t0;->a(Landroidx/camera/core/impl/t0$a;)Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p0, p3, p1, p2}, Landroidx/camera/core/impl/u1;->o(Landroidx/camera/core/impl/t0$a;Landroidx/camera/core/impl/t0$c;Ljava/lang/Object;)V

    :goto_0
    return-void
.end method
