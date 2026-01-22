.class Lg8/g;
.super Lg8/f;
.source "SourceFile"


# direct methods
.method public static a(Ljava/util/Iterator;)Lg8/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Iterator<",
            "+TT;>;)",
            "Lg8/c<",
            "TT;>;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lg8/g$a;

    invoke-direct {v0, p0}, Lg8/g$a;-><init>(Ljava/util/Iterator;)V

    invoke-static {v0}, Lg8/g;->b(Lg8/c;)Lg8/c;

    move-result-object p0

    return-object p0
.end method

.method public static final b(Lg8/c;)Lg8/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/c<",
            "+TT;>;)",
            "Lg8/c<",
            "TT;>;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, Lg8/a;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Lg8/a;

    invoke-direct {v0, p0}, Lg8/a;-><init>(Lg8/c;)V

    move-object p0, v0

    :goto_0
    return-object p0
.end method

.method public static c(Ly7/a;)Lg8/c;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ly7/a<",
            "+TT;>;)",
            "Lg8/c<",
            "TT;>;"
        }
    .end annotation

    const-string v0, "nextFunction"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lg8/b;

    new-instance v1, Lg8/g$b;

    invoke-direct {v1, p0}, Lg8/g$b;-><init>(Ly7/a;)V

    invoke-direct {v0, p0, v1}, Lg8/b;-><init>(Ly7/a;Ly7/l;)V

    invoke-static {v0}, Lg8/g;->b(Lg8/c;)Lg8/c;

    move-result-object p0

    return-object p0
.end method
