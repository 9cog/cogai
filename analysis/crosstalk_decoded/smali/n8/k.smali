.class public final Ln8/k;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Ln8/h0;

.field public static final b:Ln8/h0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ln8/h0;

    const-string v1, "UNDEFINED"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Ln8/k;->a:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "REUSABLE_CLAIMED"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Ln8/k;->b:Ln8/h0;

    return-void
.end method

.method public static final synthetic a()Ln8/h0;
    .locals 1

    sget-object v0, Ln8/k;->a:Ln8/h0;

    return-object v0
.end method

.method public static final b(Lq7/d;Ljava/lang/Object;Ly7/l;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lq7/d<",
            "-TT;>;",
            "Ljava/lang/Object;",
            "Ly7/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;)V"
        }
    .end annotation

    instance-of v0, p0, Ln8/j;

    if-eqz v0, :cond_8

    check-cast p0, Ln8/j;

    invoke-static {p1, p2}, Li8/d0;->c(Ljava/lang/Object;Ly7/l;)Ljava/lang/Object;

    move-result-object p2

    iget-object v0, p0, Ln8/j;->h:Li8/g0;

    invoke-virtual {p0}, Ln8/j;->getContext()Lq7/g;

    move-result-object v1

    invoke-virtual {v0, v1}, Li8/g0;->Q(Lq7/g;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iput-object p2, p0, Ln8/j;->j:Ljava/lang/Object;

    iput v1, p0, Li8/t0;->g:I

    iget-object p1, p0, Ln8/j;->h:Li8/g0;

    invoke-virtual {p0}, Ln8/j;->getContext()Lq7/g;

    move-result-object p2

    invoke-virtual {p1, p2, p0}, Li8/g0;->P(Lq7/g;Ljava/lang/Runnable;)V

    goto/16 :goto_4

    :cond_0
    sget-object v0, Li8/k2;->a:Li8/k2;

    invoke-virtual {v0}, Li8/k2;->b()Li8/a1;

    move-result-object v0

    invoke-virtual {v0}, Li8/a1;->Z()Z

    move-result v2

    if-eqz v2, :cond_1

    iput-object p2, p0, Ln8/j;->j:Ljava/lang/Object;

    iput v1, p0, Li8/t0;->g:I

    invoke-virtual {v0, p0}, Li8/a1;->V(Li8/t0;)V

    goto/16 :goto_4

    :cond_1
    invoke-virtual {v0, v1}, Li8/a1;->X(Z)V

    const/4 v2, 0x0

    :try_start_0
    invoke-virtual {p0}, Ln8/j;->getContext()Lq7/g;

    move-result-object v3

    sget-object v4, Li8/q1;->b:Li8/q1$b;

    invoke-interface {v3, v4}, Lq7/g;->b(Lq7/g$c;)Lq7/g$b;

    move-result-object v3

    check-cast v3, Li8/q1;

    if-eqz v3, :cond_2

    invoke-interface {v3}, Li8/q1;->a()Z

    move-result v4

    if-nez v4, :cond_2

    invoke-interface {v3}, Li8/q1;->n()Ljava/util/concurrent/CancellationException;

    move-result-object v3

    invoke-virtual {p0, p2, v3}, Ln8/j;->a(Ljava/lang/Object;Ljava/lang/Throwable;)V

    sget-object p2, Lo7/k;->e:Lo7/k$a;

    invoke-static {v3}, Lo7/l;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object p2

    invoke-static {p2}, Lo7/k;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    invoke-interface {p0, p2}, Lq7/d;->resumeWith(Ljava/lang/Object;)V

    const/4 p2, 0x1

    goto :goto_0

    :cond_2
    const/4 p2, 0x0

    :goto_0
    if-nez p2, :cond_7

    iget-object p2, p0, Ln8/j;->i:Lq7/d;

    iget-object v3, p0, Ln8/j;->k:Ljava/lang/Object;

    invoke-interface {p2}, Lq7/d;->getContext()Lq7/g;

    move-result-object v4

    invoke-static {v4, v3}, Ln8/l0;->c(Lq7/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    sget-object v5, Ln8/l0;->a:Ln8/h0;

    if-eq v3, v5, :cond_3

    invoke-static {p2, v4, v3}, Li8/f0;->g(Lq7/d;Lq7/g;Ljava/lang/Object;)Li8/m2;

    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    goto :goto_1

    :cond_3
    move-object p2, v2

    :goto_1
    :try_start_1
    iget-object v5, p0, Ln8/j;->i:Lq7/d;

    invoke-interface {v5, p1}, Lq7/d;->resumeWith(Ljava/lang/Object;)V

    sget-object p1, Lo7/r;->a:Lo7/r;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz p2, :cond_4

    :try_start_2
    invoke-virtual {p2}, Li8/m2;->J0()Z

    move-result p1

    if-eqz p1, :cond_7

    :cond_4
    invoke-static {v4, v3}, Ln8/l0;->a(Lq7/g;Ljava/lang/Object;)V

    goto :goto_2

    :catchall_0
    move-exception p1

    if-eqz p2, :cond_5

    invoke-virtual {p2}, Li8/m2;->J0()Z

    move-result p2

    if-eqz p2, :cond_6

    :cond_5
    invoke-static {v4, v3}, Ln8/l0;->a(Lq7/g;Ljava/lang/Object;)V

    :cond_6
    throw p1

    :cond_7
    :goto_2
    invoke-virtual {v0}, Li8/a1;->c0()Z

    move-result p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-nez p1, :cond_7

    goto :goto_3

    :catchall_1
    move-exception p1

    :try_start_3
    invoke-virtual {p0, p1, v2}, Li8/t0;->h(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :goto_3
    invoke-virtual {v0, v1}, Li8/a1;->S(Z)V

    goto :goto_4

    :catchall_2
    move-exception p0

    invoke-virtual {v0, v1}, Li8/a1;->S(Z)V

    throw p0

    :cond_8
    invoke-interface {p0, p1}, Lq7/d;->resumeWith(Ljava/lang/Object;)V

    :goto_4
    return-void
.end method

.method public static synthetic c(Lq7/d;Ljava/lang/Object;Ly7/l;ILjava/lang/Object;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    invoke-static {p0, p1, p2}, Ln8/k;->b(Lq7/d;Ljava/lang/Object;Ly7/l;)V

    return-void
.end method
