.class public final Lq7/f;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Ly7/p;Ljava/lang/Object;Lq7/d;)V
    .locals 1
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
            "-TT;>;)V"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "completion"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, p1, p2}, Lr7/b;->a(Ly7/p;Ljava/lang/Object;Lq7/d;)Lq7/d;

    move-result-object p0

    invoke-static {p0}, Lr7/b;->b(Lq7/d;)Lq7/d;

    move-result-object p0

    sget-object p1, Lo7/k;->e:Lo7/k$a;

    sget-object p1, Lo7/r;->a:Lo7/r;

    invoke-static {p1}, Lo7/k;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-interface {p0, p1}, Lq7/d;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method
