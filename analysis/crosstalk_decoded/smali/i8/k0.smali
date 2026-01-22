.class public final Li8/k0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Lq7/g;)Li8/j0;
    .locals 3

    new-instance v0, Ln8/f;

    sget-object v1, Li8/q1;->b:Li8/q1$b;

    invoke-interface {p0, v1}, Lq7/g;->b(Lq7/g$c;)Lq7/g$b;

    move-result-object v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-static {v2, v1, v2}, Li8/u1;->b(Li8/q1;ILjava/lang/Object;)Li8/x;

    move-result-object v1

    invoke-interface {p0, v1}, Lq7/g;->l(Lq7/g;)Lq7/g;

    move-result-object p0

    :goto_0
    invoke-direct {v0, p0}, Ln8/f;-><init>(Lq7/g;)V

    return-object v0
.end method

.method public static final b(Li8/j0;)V
    .locals 0

    invoke-interface {p0}, Li8/j0;->e()Lq7/g;

    move-result-object p0

    invoke-static {p0}, Li8/u1;->f(Lq7/g;)V

    return-void
.end method
