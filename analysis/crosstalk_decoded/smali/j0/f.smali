.class public Lj0/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/camera/core/impl/u2;
.implements Landroidx/camera/core/impl/n1;
.implements Lc0/m;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/camera/core/impl/u2<",
        "Lj0/d;",
        ">;",
        "Landroidx/camera/core/impl/n1;",
        "Lc0/m;"
    }
.end annotation


# static fields
.field static final H:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/v2$b;",
            ">;>;"
        }
    .end annotation
.end field


# instance fields
.field private final G:Landroidx/camera/core/impl/x1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-class v0, Ljava/util/List;

    const-string v1, "camerax.core.streamSharing.captureTypes"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Lj0/f;->H:Landroidx/camera/core/impl/t0$a;

    return-void
.end method

.method constructor <init>(Landroidx/camera/core/impl/x1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj0/f;->G:Landroidx/camera/core/impl/x1;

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

.method public synthetic D()Landroidx/camera/core/impl/v2$b;
    .locals 1

    invoke-static {p0}, Landroidx/camera/core/impl/t2;->c(Landroidx/camera/core/impl/u2;)Landroidx/camera/core/impl/v2$b;

    move-result-object v0

    return-object v0
.end method

.method public synthetic E(Landroid/util/Range;)Landroid/util/Range;
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/t2;->i(Landroidx/camera/core/impl/u2;Landroid/util/Range;)Landroid/util/Range;

    move-result-object p1

    return-object p1
.end method

.method public synthetic F(Li0/c;)Li0/c;
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/m1;->g(Landroidx/camera/core/impl/n1;Li0/c;)Li0/c;

    move-result-object p1

    return-object p1
.end method

.method public synthetic G()Ljava/lang/String;
    .locals 1

    invoke-static {p0}, Lc0/j;->a(Lc0/k;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public synthetic H()Z
    .locals 1

    invoke-static {p0}, Landroidx/camera/core/impl/m1;->l(Landroidx/camera/core/impl/n1;)Z

    move-result v0

    return v0
.end method

.method public synthetic I(I)I
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/t2;->h(Landroidx/camera/core/impl/u2;I)I

    move-result p1

    return p1
.end method

.method public synthetic J()I
    .locals 1

    invoke-static {p0}, Landroidx/camera/core/impl/m1;->i(Landroidx/camera/core/impl/n1;)I

    move-result v0

    return v0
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

.method public synthetic O(I)I
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/m1;->k(Landroidx/camera/core/impl/n1;I)I

    move-result p1

    return p1
.end method

.method public synthetic P(I)I
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/m1;->e(Landroidx/camera/core/impl/n1;I)I

    move-result p1

    return p1
.end method

.method public R()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/v2$b;",
            ">;"
        }
    .end annotation

    sget-object v0, Lj0/f;->H:Landroidx/camera/core/impl/t0$a;

    invoke-virtual {p0, v0}, Lj0/f;->a(Landroidx/camera/core/impl/t0$a;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0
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

.method public synthetic e(Landroid/util/Size;)Landroid/util/Size;
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/m1;->d(Landroidx/camera/core/impl/n1;Landroid/util/Size;)Landroid/util/Size;

    move-result-object p1

    return-object p1
.end method

.method public synthetic g()Lx/z;
    .locals 1

    invoke-static {p0}, Landroidx/camera/core/impl/k1;->a(Landroidx/camera/core/impl/l1;)Lx/z;

    move-result-object v0

    return-object v0
.end method

.method public synthetic h(Ljava/util/List;)Ljava/util/List;
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/m1;->h(Landroidx/camera/core/impl/n1;Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public synthetic i()Li0/c;
    .locals 1

    invoke-static {p0}, Landroidx/camera/core/impl/m1;->f(Landroidx/camera/core/impl/n1;)Li0/c;

    move-result-object v0

    return-object v0
.end method

.method public j()Landroidx/camera/core/impl/t0;
    .locals 1

    iget-object v0, p0, Lj0/f;->G:Landroidx/camera/core/impl/x1;

    return-object v0
.end method

.method public synthetic k(Ljava/util/List;)Ljava/util/List;
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/m1;->b(Landroidx/camera/core/impl/n1;Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    return-object p1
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

.method public synthetic s(Landroid/util/Size;)Landroid/util/Size;
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/m1;->c(Landroidx/camera/core/impl/n1;Landroid/util/Size;)Landroid/util/Size;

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

.method public synthetic x(Landroid/util/Size;)Landroid/util/Size;
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/m1;->j(Landroidx/camera/core/impl/n1;Landroid/util/Size;)Landroid/util/Size;

    move-result-object p1

    return-object p1
.end method

.method public synthetic y(I)I
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/m1;->a(Landroidx/camera/core/impl/n1;I)I

    move-result p1

    return p1
.end method

.method public synthetic z(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    invoke-static {p0, p1}, Lc0/j;->b(Lc0/k;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
