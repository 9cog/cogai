.class public final Li8/o;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Li8/l;Li8/x0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li8/l<",
            "*>;",
            "Li8/x0;",
            ")V"
        }
    .end annotation

    new-instance v0, Li8/y0;

    invoke-direct {v0, p1}, Li8/y0;-><init>(Li8/x0;)V

    invoke-interface {p0, v0}, Li8/l;->j(Ly7/l;)V

    return-void
.end method

.method public static final b(Lq7/d;)Li8/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lq7/d<",
            "-TT;>;)",
            "Li8/m<",
            "TT;>;"
        }
    .end annotation

    instance-of v0, p0, Ln8/j;

    if-nez v0, :cond_0

    new-instance v0, Li8/m;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Li8/m;-><init>(Lq7/d;I)V

    return-object v0

    :cond_0
    move-object v0, p0

    check-cast v0, Ln8/j;

    invoke-virtual {v0}, Ln8/j;->m()Li8/m;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Li8/m;->J()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    return-object v0

    :cond_3
    :goto_1
    new-instance v0, Li8/m;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Li8/m;-><init>(Lq7/d;I)V

    return-object v0
.end method
