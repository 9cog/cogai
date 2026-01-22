.class public final Ll8/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll8/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ll8/c<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private final e:Ll8/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ll8/c<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final f:Ly7/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/p<",
            "Ll8/c<",
            "-TT;>;",
            "Lq7/d<",
            "-",
            "Lo7/r;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# virtual methods
.method public final a(Lq7/d;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/d<",
            "-",
            "Lo7/r;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Ll8/o$a;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Ll8/o$a;

    iget v1, v0, Ll8/o$a;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Ll8/o$a;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Ll8/o$a;

    invoke-direct {v0, p0, p1}, Ll8/o$a;-><init>(Ll8/o;Lq7/d;)V

    :goto_0
    iget-object p1, v0, Ll8/o$a;->g:Ljava/lang/Object;

    invoke-static {}, Lr7/b;->c()Ljava/lang/Object;

    move-result-object v1

    iget v2, v0, Ll8/o$a;->i:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p1}, Lo7/l;->b(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, Ll8/o$a;->f:Ljava/lang/Object;

    check-cast v2, Lm8/i;

    iget-object v4, v0, Ll8/o$a;->e:Ljava/lang/Object;

    check-cast v4, Ll8/o;

    :try_start_0
    invoke-static {p1}, Lo7/l;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :cond_3
    invoke-static {p1}, Lo7/l;->b(Ljava/lang/Object;)V

    new-instance v2, Lm8/i;

    iget-object p1, p0, Ll8/o;->e:Ll8/c;

    invoke-interface {v0}, Lq7/d;->getContext()Lq7/g;

    move-result-object v5

    invoke-direct {v2, p1, v5}, Lm8/i;-><init>(Ll8/c;Lq7/g;)V

    :try_start_1
    iget-object p1, p0, Ll8/o;->f:Ly7/p;

    iput-object p0, v0, Ll8/o$a;->e:Ljava/lang/Object;

    iput-object v2, v0, Ll8/o$a;->f:Ljava/lang/Object;

    iput v4, v0, Ll8/o$a;->i:I

    invoke-interface {p1, v2, v0}, Ly7/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    move-object v4, p0

    :goto_1
    invoke-virtual {v2}, Lm8/i;->releaseIntercepted()V

    iget-object p1, v4, Ll8/o;->e:Ll8/c;

    instance-of v2, p1, Ll8/o;

    if-eqz v2, :cond_6

    check-cast p1, Ll8/o;

    const/4 v2, 0x0

    iput-object v2, v0, Ll8/o$a;->e:Ljava/lang/Object;

    iput-object v2, v0, Ll8/o$a;->f:Ljava/lang/Object;

    iput v3, v0, Ll8/o$a;->i:I

    invoke-virtual {p1, v0}, Ll8/o;->a(Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    return-object v1

    :cond_5
    :goto_2
    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1

    :cond_6
    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1

    :catchall_0
    move-exception p1

    invoke-virtual {v2}, Lm8/i;->releaseIntercepted()V

    throw p1
.end method

.method public emit(Ljava/lang/Object;Lq7/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lq7/d<",
            "-",
            "Lo7/r;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    iget-object v0, p0, Ll8/o;->e:Ll8/c;

    invoke-interface {v0, p1, p2}, Ll8/c;->emit(Ljava/lang/Object;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
