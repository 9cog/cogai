.class public final Li1/g;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Lf1/f;Ly7/p;Lq7/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf1/f<",
            "Li1/d;",
            ">;",
            "Ly7/p<",
            "-",
            "Li1/a;",
            "-",
            "Lq7/d<",
            "-",
            "Lo7/r;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lq7/d<",
            "-",
            "Li1/d;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Li1/g$a;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Li1/g$a;-><init>(Ly7/p;Lq7/d;)V

    invoke-interface {p0, v0, p2}, Lf1/f;->a(Ly7/p;Lq7/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
