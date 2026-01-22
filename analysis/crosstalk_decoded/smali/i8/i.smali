.class final synthetic Li8/i;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Li8/j0;Lq7/g;Li8/l0;Ly7/p;)Li8/q1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li8/j0;",
            "Lq7/g;",
            "Li8/l0;",
            "Ly7/p<",
            "-",
            "Li8/j0;",
            "-",
            "Lq7/d<",
            "-",
            "Lo7/r;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "Li8/q1;"
        }
    .end annotation

    invoke-static {p0, p1}, Li8/f0;->d(Li8/j0;Lq7/g;)Lq7/g;

    move-result-object p0

    invoke-virtual {p2}, Li8/l0;->k()Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, Li8/z1;

    invoke-direct {p1, p0, p3}, Li8/z1;-><init>(Lq7/g;Ly7/p;)V

    goto :goto_0

    :cond_0
    new-instance p1, Li8/g2;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, Li8/g2;-><init>(Lq7/g;Z)V

    :goto_0
    invoke-virtual {p1, p2, p1, p3}, Li8/a;->I0(Li8/l0;Ljava/lang/Object;Ly7/p;)V

    return-object p1
.end method

.method public static synthetic b(Li8/j0;Lq7/g;Li8/l0;Ly7/p;ILjava/lang/Object;)Li8/q1;
    .locals 0

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    sget-object p1, Lq7/h;->e:Lq7/h;

    :cond_0
    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_1

    sget-object p2, Li8/l0;->DEFAULT:Li8/l0;

    :cond_1
    invoke-static {p0, p1, p2, p3}, Li8/g;->a(Li8/j0;Lq7/g;Li8/l0;Ly7/p;)Li8/q1;

    move-result-object p0

    return-object p0
.end method

.method public static final c(Lq7/g;Ly7/p;Lq7/d;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lq7/g;",
            "Ly7/p<",
            "-",
            "Li8/j0;",
            "-",
            "Lq7/d<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lq7/d<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-interface {p2}, Lq7/d;->getContext()Lq7/g;

    move-result-object v0

    invoke-static {v0, p0}, Li8/f0;->e(Lq7/g;Lq7/g;)Lq7/g;

    move-result-object p0

    invoke-static {p0}, Li8/u1;->f(Lq7/g;)V

    if-ne p0, v0, :cond_0

    new-instance v0, Ln8/d0;

    invoke-direct {v0, p0, p2}, Ln8/d0;-><init>(Lq7/g;Lq7/d;)V

    invoke-static {v0, v0, p1}, Lo8/b;->b(Ln8/d0;Ljava/lang/Object;Ly7/p;)Ljava/lang/Object;

    move-result-object p0

    goto :goto_0

    :cond_0
    sget-object v1, Lq7/e;->d:Lq7/e$b;

    invoke-interface {p0, v1}, Lq7/g;->b(Lq7/g$c;)Lq7/g$b;

    move-result-object v2

    invoke-interface {v0, v1}, Lq7/g;->b(Lq7/g$c;)Lq7/g$b;

    move-result-object v0

    invoke-static {v2, v0}, Lkotlin/jvm/internal/k;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Li8/m2;

    invoke-direct {v0, p0, p2}, Li8/m2;-><init>(Lq7/g;Lq7/d;)V

    invoke-virtual {v0}, Li8/a;->getContext()Lq7/g;

    move-result-object p0

    const/4 v1, 0x0

    invoke-static {p0, v1}, Ln8/l0;->c(Lq7/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    :try_start_0
    invoke-static {v0, v0, p1}, Lo8/b;->b(Ln8/d0;Ljava/lang/Object;Ly7/p;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {p0, v1}, Ln8/l0;->a(Lq7/g;Ljava/lang/Object;)V

    move-object p0, p1

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p0, v1}, Ln8/l0;->a(Lq7/g;Ljava/lang/Object;)V

    throw p1

    :cond_1
    new-instance v0, Li8/s0;

    invoke-direct {v0, p0, p2}, Li8/s0;-><init>(Lq7/g;Lq7/d;)V

    const/4 v5, 0x0

    const/4 v6, 0x4

    const/4 v7, 0x0

    move-object v2, p1

    move-object v3, v0

    move-object v4, v0

    invoke-static/range {v2 .. v7}, Lo8/a;->d(Ly7/p;Ljava/lang/Object;Lq7/d;Ly7/l;ILjava/lang/Object;)V

    invoke-virtual {v0}, Li8/s0;->J0()Ljava/lang/Object;

    move-result-object p0

    :goto_0
    invoke-static {}, Lr7/b;->c()Ljava/lang/Object;

    move-result-object p1

    if-ne p0, p1, :cond_2

    invoke-static {p2}, Lkotlin/coroutines/jvm/internal/h;->c(Lq7/d;)V

    :cond_2
    return-object p0
.end method
