.class final synthetic Li8/h;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Lq7/g;Ly7/p;)Ljava/lang/Object;
    .locals 4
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
            ">;)TT;"
        }
    .end annotation

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    sget-object v1, Lq7/e;->d:Lq7/e$b;

    invoke-interface {p0, v1}, Lq7/g;->b(Lq7/g$c;)Lq7/g$b;

    move-result-object v1

    check-cast v1, Lq7/e;

    if-nez v1, :cond_0

    sget-object v1, Li8/k2;->a:Li8/k2;

    invoke-virtual {v1}, Li8/k2;->b()Li8/a1;

    move-result-object v1

    sget-object v2, Li8/j1;->e:Li8/j1;

    invoke-interface {p0, v1}, Lq7/g;->l(Lq7/g;)Lq7/g;

    move-result-object p0

    :goto_0
    invoke-static {v2, p0}, Li8/f0;->d(Li8/j0;Lq7/g;)Lq7/g;

    move-result-object p0

    goto :goto_4

    :cond_0
    instance-of v2, v1, Li8/a1;

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    check-cast v1, Li8/a1;

    goto :goto_1

    :cond_1
    move-object v1, v3

    :goto_1
    if-eqz v1, :cond_4

    invoke-virtual {v1}, Li8/a1;->d0()Z

    move-result v2

    if-eqz v2, :cond_2

    move-object v3, v1

    :cond_2
    if-nez v3, :cond_3

    goto :goto_2

    :cond_3
    move-object v1, v3

    goto :goto_3

    :cond_4
    :goto_2
    sget-object v1, Li8/k2;->a:Li8/k2;

    invoke-virtual {v1}, Li8/k2;->a()Li8/a1;

    move-result-object v1

    :goto_3
    sget-object v2, Li8/j1;->e:Li8/j1;

    goto :goto_0

    :goto_4
    new-instance v2, Li8/e;

    invoke-direct {v2, p0, v0, v1}, Li8/e;-><init>(Lq7/g;Ljava/lang/Thread;Li8/a1;)V

    sget-object p0, Li8/l0;->DEFAULT:Li8/l0;

    invoke-virtual {v2, p0, v2, p1}, Li8/a;->I0(Li8/l0;Ljava/lang/Object;Ly7/p;)V

    invoke-virtual {v2}, Li8/e;->J0()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic b(Lq7/g;Ly7/p;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    sget-object p0, Lq7/h;->e:Lq7/h;

    :cond_0
    invoke-static {p0, p1}, Li8/g;->c(Lq7/g;Ly7/p;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
