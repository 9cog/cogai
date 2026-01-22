.class Landroidx/camera/camera2/internal/m2$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/camera/core/impl/u2;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/camera/camera2/internal/m2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/camera/core/impl/u2<",
        "Landroidx/camera/core/w;",
        ">;"
    }
.end annotation


# instance fields
.field private final G:Landroidx/camera/core/impl/t0;


# direct methods
.method constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Landroidx/camera/core/impl/u1;->V()Landroidx/camera/core/impl/u1;

    move-result-object v0

    sget-object v1, Landroidx/camera/core/impl/u2;->t:Landroidx/camera/core/impl/t0$a;

    new-instance v2, Landroidx/camera/camera2/internal/i1;

    invoke-direct {v2}, Landroidx/camera/camera2/internal/i1;-><init>()V

    invoke-virtual {v0, v1, v2}, Landroidx/camera/core/impl/u1;->v(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    iput-object v0, p0, Landroidx/camera/camera2/internal/m2$b;->G:Landroidx/camera/core/impl/t0;

    return-void
.end method


# virtual methods
.method public synthetic B(Landroidx/camera/core/impl/t0$a;)Landroidx/camera/core/impl/t0$c;
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/c2;->c(Landroidx/camera/core/impl/d2;Landroidx/camera/core/impl/t0$a;)Landroidx/camera/core/impl/t0$c;

    move-result-object p1

    return-object p1
.end method

.method public synthetic C(Landroidx/camera/core/impl/t0$a;)Ljava/util/Set;
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/c2;->d(Landroidx/camera/core/impl/d2;Landroidx/camera/core/impl/t0$a;)Ljava/util/Set;

    move-result-object p1

    return-object p1
.end method

.method public D()Landroidx/camera/core/impl/v2$b;
    .locals 1

    sget-object v0, Landroidx/camera/core/impl/v2$b;->METERING_REPEATING:Landroidx/camera/core/impl/v2$b;

    return-object v0
.end method

.method public synthetic E(Landroid/util/Range;)Landroid/util/Range;
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/t2;->i(Landroidx/camera/core/impl/u2;Landroid/util/Range;)Landroid/util/Range;

    move-result-object p1

    return-object p1
.end method

.method public synthetic G()Ljava/lang/String;
    .locals 1

    invoke-static {p0}, Lc0/j;->a(Lc0/k;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public synthetic I(I)I
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/t2;->h(Landroidx/camera/core/impl/u2;I)I

    move-result p1

    return p1
.end method

.method public synthetic K(Lx/q;)Lx/q;
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/t2;->a(Landroidx/camera/core/impl/u2;Lx/q;)Lx/q;

    move-result-object p1

    return-object p1
.end method

.method public synthetic M(Landroidx/camera/core/w$b;)Landroidx/camera/core/w$b;
    .locals 0

    invoke-static {p0, p1}, Lc0/n;->a(Lc0/o;Landroidx/camera/core/w$b;)Landroidx/camera/core/w$b;

    move-result-object p1

    return-object p1
.end method

.method public synthetic N(Landroidx/camera/core/impl/h2$d;)Landroidx/camera/core/impl/h2$d;
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/t2;->f(Landroidx/camera/core/impl/u2;Landroidx/camera/core/impl/h2$d;)Landroidx/camera/core/impl/h2$d;

    move-result-object p1

    return-object p1
.end method

.method public synthetic a(Landroidx/camera/core/impl/t0$a;)Ljava/lang/Object;
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/c2;->f(Landroidx/camera/core/impl/d2;Landroidx/camera/core/impl/t0$a;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public synthetic b(Landroidx/camera/core/impl/t0$a;)Z
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/c2;->a(Landroidx/camera/core/impl/d2;Landroidx/camera/core/impl/t0$a;)Z

    move-result p1

    return p1
.end method

.method public synthetic c()Ljava/util/Set;
    .locals 1

    invoke-static {p0}, Landroidx/camera/core/impl/c2;->e(Landroidx/camera/core/impl/d2;)Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public synthetic d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-static {p0, p1, p2}, Landroidx/camera/core/impl/c2;->g(Landroidx/camera/core/impl/d2;Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public synthetic g()Lx/z;
    .locals 1

    invoke-static {p0}, Landroidx/camera/core/impl/k1;->a(Landroidx/camera/core/impl/l1;)Lx/z;

    move-result-object v0

    return-object v0
.end method

.method public j()Landroidx/camera/core/impl/t0;
    .locals 1

    iget-object v0, p0, Landroidx/camera/camera2/internal/m2$b;->G:Landroidx/camera/core/impl/t0;

    return-object v0
.end method

.method public synthetic l()I
    .locals 1

    invoke-static {p0}, Landroidx/camera/core/impl/k1;->b(Landroidx/camera/core/impl/l1;)I

    move-result v0

    return v0
.end method

.method public synthetic m(Z)Z
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/t2;->j(Landroidx/camera/core/impl/u2;Z)Z

    move-result p1

    return p1
.end method

.method public synthetic n(Landroidx/camera/core/impl/h2;)Landroidx/camera/core/impl/h2;
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/t2;->e(Landroidx/camera/core/impl/u2;Landroidx/camera/core/impl/h2;)Landroidx/camera/core/impl/h2;

    move-result-object p1

    return-object p1
.end method

.method public synthetic p(Ljava/lang/String;Landroidx/camera/core/impl/t0$b;)V
    .locals 0

    invoke-static {p0, p1, p2}, Landroidx/camera/core/impl/c2;->b(Landroidx/camera/core/impl/d2;Ljava/lang/String;Landroidx/camera/core/impl/t0$b;)V

    return-void
.end method

.method public synthetic q(Landroidx/camera/core/impl/t0$a;Landroidx/camera/core/impl/t0$c;)Ljava/lang/Object;
    .locals 0

    invoke-static {p0, p1, p2}, Landroidx/camera/core/impl/c2;->h(Landroidx/camera/core/impl/d2;Landroidx/camera/core/impl/t0$a;Landroidx/camera/core/impl/t0$c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public synthetic r(Landroidx/camera/core/impl/q0$b;)Landroidx/camera/core/impl/q0$b;
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/t2;->b(Landroidx/camera/core/impl/u2;Landroidx/camera/core/impl/q0$b;)Landroidx/camera/core/impl/q0$b;

    move-result-object p1

    return-object p1
.end method

.method public synthetic t(Z)Z
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/t2;->k(Landroidx/camera/core/impl/u2;Z)Z

    move-result p1

    return p1
.end method

.method public synthetic u()I
    .locals 1

    invoke-static {p0}, Landroidx/camera/core/impl/t2;->g(Landroidx/camera/core/impl/u2;)I

    move-result v0

    return v0
.end method

.method public synthetic w(Landroidx/camera/core/impl/q0;)Landroidx/camera/core/impl/q0;
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/t2;->d(Landroidx/camera/core/impl/u2;Landroidx/camera/core/impl/q0;)Landroidx/camera/core/impl/q0;

    move-result-object p1

    return-object p1
.end method

.method public synthetic z(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    invoke-static {p0, p1}, Lc0/j;->b(Lc0/k;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
