.class final synthetic Ll8/f;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Ll8/c;Ll8/b;Lq7/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ll8/c<",
            "-TT;>;",
            "Ll8/b<",
            "+TT;>;",
            "Lq7/d<",
            "-",
            "Lo7/r;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-static {p0}, Ll8/d;->c(Ll8/c;)V

    invoke-interface {p1, p0, p2}, Ll8/b;->a(Ll8/c;Lq7/d;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {}, Lr7/b;->c()Ljava/lang/Object;

    move-result-object p1

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, Lo7/r;->a:Lo7/r;

    return-object p0
.end method
