.class public final Lg0/e;
.super Lg0/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lg0/a<",
        "Landroidx/camera/core/o;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(ILg0/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lg0/c<",
            "Landroidx/camera/core/o;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Lg0/a;-><init>(ILg0/c;)V

    return-void
.end method

.method private e(Lx/k0;)Z
    .locals 3

    invoke-static {p1}, Landroidx/camera/core/impl/u;->a(Lx/k0;)Landroidx/camera/core/impl/t;

    move-result-object p1

    invoke-interface {p1}, Landroidx/camera/core/impl/t;->h()Landroidx/camera/core/impl/p;

    move-result-object v0

    sget-object v1, Landroidx/camera/core/impl/p;->LOCKED_FOCUSED:Landroidx/camera/core/impl/p;

    const/4 v2, 0x0

    if-eq v0, v1, :cond_0

    invoke-interface {p1}, Landroidx/camera/core/impl/t;->h()Landroidx/camera/core/impl/p;

    move-result-object v0

    sget-object v1, Landroidx/camera/core/impl/p;->PASSIVE_FOCUSED:Landroidx/camera/core/impl/p;

    if-eq v0, v1, :cond_0

    return v2

    :cond_0
    invoke-interface {p1}, Landroidx/camera/core/impl/t;->f()Landroidx/camera/core/impl/n;

    move-result-object v0

    sget-object v1, Landroidx/camera/core/impl/n;->CONVERGED:Landroidx/camera/core/impl/n;

    if-eq v0, v1, :cond_1

    return v2

    :cond_1
    invoke-interface {p1}, Landroidx/camera/core/impl/t;->d()Landroidx/camera/core/impl/q;

    move-result-object p1

    sget-object v0, Landroidx/camera/core/impl/q;->CONVERGED:Landroidx/camera/core/impl/q;

    if-eq p1, v0, :cond_2

    return v2

    :cond_2
    const/4 p1, 0x1

    return p1
.end method


# virtual methods
.method public d(Landroidx/camera/core/o;)V
    .locals 1

    invoke-interface {p1}, Landroidx/camera/core/o;->x()Lx/k0;

    move-result-object v0

    invoke-direct {p0, v0}, Lg0/e;->e(Lx/k0;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-super {p0, p1}, Lg0/a;->b(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lg0/a;->d:Lg0/c;

    invoke-interface {v0, p1}, Lg0/c;->a(Ljava/lang/Object;)V

    :goto_0
    return-void
.end method
