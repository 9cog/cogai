.class public final Lo8/a;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method private static final a(Lq7/d;Ljava/lang/Throwable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/d<",
            "*>;",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    sget-object v0, Lo7/k;->e:Lo7/k$a;

    invoke-static {p1}, Lo7/l;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lo7/k;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p0, v0}, Lq7/d;->resumeWith(Ljava/lang/Object;)V

    throw p1
.end method

.method public static final b(Lq7/d;Lq7/d;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/d<",
            "-",
            "Lo7/r;",
            ">;",
            "Lq7/d<",
            "*>;)V"
        }
    .end annotation

    :try_start_0
    invoke-static {p0}, Lr7/b;->b(Lq7/d;)Lq7/d;

    move-result-object p0

    sget-object v0, Lo7/k;->e:Lo7/k$a;

    sget-object v0, Lo7/r;->a:Lo7/r;

    invoke-static {v0}, Lo7/k;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-static {p0, v0, v2, v1, v2}, Ln8/k;->c(Lq7/d;Ljava/lang/Object;Ly7/l;ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    invoke-static {p1, p0}, Lo8/a;->a(Lq7/d;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public static final c(Ly7/p;Ljava/lang/Object;Lq7/d;Ly7/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            "T:",
            "Ljava/lang/Object;",
            ">(",
            "Ly7/p<",
            "-TR;-",
            "Lq7/d<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;TR;",
            "Lq7/d<",
            "-TT;>;",
            "Ly7/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;)V"
        }
    .end annotation

    :try_start_0
    invoke-static {p0, p1, p2}, Lr7/b;->a(Ly7/p;Ljava/lang/Object;Lq7/d;)Lq7/d;

    move-result-object p0

    invoke-static {p0}, Lr7/b;->b(Lq7/d;)Lq7/d;

    move-result-object p0

    sget-object p1, Lo7/k;->e:Lo7/k$a;

    sget-object p1, Lo7/r;->a:Lo7/r;

    invoke-static {p1}, Lo7/k;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p0, p1, p3}, Ln8/k;->b(Lq7/d;Ljava/lang/Object;Ly7/l;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    invoke-static {p2, p0}, Lo8/a;->a(Lq7/d;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public static synthetic d(Ly7/p;Ljava/lang/Object;Lq7/d;Ly7/l;ILjava/lang/Object;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    :cond_0
    invoke-static {p0, p1, p2, p3}, Lo8/a;->c(Ly7/p;Ljava/lang/Object;Lq7/d;Ly7/l;)V

    return-void
.end method
