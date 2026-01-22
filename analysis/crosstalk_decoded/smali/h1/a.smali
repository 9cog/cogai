.class public final Lh1/a;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Ljava/lang/String;Lg1/b;Ly7/l;Li8/j0;)Lb8/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lg1/b<",
            "Li1/d;",
            ">;",
            "Ly7/l<",
            "-",
            "Landroid/content/Context;",
            "+",
            "Ljava/util/List<",
            "+",
            "Lf1/d<",
            "Li1/d;",
            ">;>;>;",
            "Li8/j0;",
            ")",
            "Lb8/a<",
            "Landroid/content/Context;",
            "Lf1/f<",
            "Li1/d;",
            ">;>;"
        }
    .end annotation

    const-string v0, "name"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "produceMigrations"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scope"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lh1/c;

    invoke-direct {v0, p0, p1, p2, p3}, Lh1/c;-><init>(Ljava/lang/String;Lg1/b;Ly7/l;Li8/j0;)V

    return-object v0
.end method

.method public static synthetic b(Ljava/lang/String;Lg1/b;Ly7/l;Li8/j0;ILjava/lang/Object;)Lb8/a;
    .locals 1

    and-int/lit8 p5, p4, 0x2

    const/4 v0, 0x0

    if-eqz p5, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p5, p4, 0x4

    if-eqz p5, :cond_1

    sget-object p2, Lh1/a$a;->e:Lh1/a$a;

    :cond_1
    and-int/lit8 p4, p4, 0x8

    if-eqz p4, :cond_2

    invoke-static {}, Li8/w0;->b()Li8/g0;

    move-result-object p3

    const/4 p4, 0x1

    invoke-static {v0, p4, v0}, Li8/i2;->b(Li8/q1;ILjava/lang/Object;)Li8/x;

    move-result-object p4

    invoke-virtual {p3, p4}, Lq7/a;->l(Lq7/g;)Lq7/g;

    move-result-object p3

    invoke-static {p3}, Li8/k0;->a(Lq7/g;)Li8/j0;

    move-result-object p3

    :cond_2
    invoke-static {p0, p1, p2, p3}, Lh1/a;->a(Ljava/lang/String;Lg1/b;Ly7/l;Li8/j0;)Lb8/a;

    move-result-object p0

    return-object p0
.end method
