.class final synthetic Li8/v1;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Li8/q1;)Li8/x;
    .locals 1

    new-instance v0, Li8/t1;

    invoke-direct {v0, p0}, Li8/t1;-><init>(Li8/q1;)V

    return-object v0
.end method

.method public static synthetic b(Li8/q1;ILjava/lang/Object;)Li8/x;
    .locals 0

    and-int/lit8 p1, p1, 0x1

    if-eqz p1, :cond_0

    const/4 p0, 0x0

    :cond_0
    invoke-static {p0}, Li8/u1;->a(Li8/q1;)Li8/x;

    move-result-object p0

    return-object p0
.end method

.method public static final c(Lq7/g;Ljava/util/concurrent/CancellationException;)V
    .locals 1

    sget-object v0, Li8/q1;->b:Li8/q1$b;

    invoke-interface {p0, v0}, Lq7/g;->b(Lq7/g$c;)Lq7/g$b;

    move-result-object p0

    check-cast p0, Li8/q1;

    if-eqz p0, :cond_0

    invoke-interface {p0, p1}, Li8/q1;->K(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    return-void
.end method

.method public static synthetic d(Lq7/g;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    :cond_0
    invoke-static {p0, p1}, Li8/u1;->c(Lq7/g;Ljava/util/concurrent/CancellationException;)V

    return-void
.end method

.method public static final e(Li8/q1;)V
    .locals 1

    invoke-interface {p0}, Li8/q1;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-interface {p0}, Li8/q1;->n()Ljava/util/concurrent/CancellationException;

    move-result-object p0

    throw p0
.end method

.method public static final f(Lq7/g;)V
    .locals 1

    sget-object v0, Li8/q1;->b:Li8/q1$b;

    invoke-interface {p0, v0}, Lq7/g;->b(Lq7/g$c;)Lq7/g$b;

    move-result-object p0

    check-cast p0, Li8/q1;

    if-eqz p0, :cond_0

    invoke-static {p0}, Li8/u1;->e(Li8/q1;)V

    :cond_0
    return-void
.end method
