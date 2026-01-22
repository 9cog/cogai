.class public Lj0/d;
.super Landroidx/camera/core/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lj0/d$a;
    }
.end annotation


# instance fields
.field private final n:Lj0/f;

.field private final o:Lj0/g;

.field private p:Lh0/w0;

.field private q:Lh0/w0;

.field private r:Lh0/o0;

.field private s:Lh0/o0;

.field t:Landroidx/camera/core/impl/h2$b;


# direct methods
.method public constructor <init>(Landroidx/camera/core/impl/h0;Ljava/util/Set;Landroidx/camera/core/impl/v2;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/h0;",
            "Ljava/util/Set<",
            "Landroidx/camera/core/w;",
            ">;",
            "Landroidx/camera/core/impl/v2;",
            ")V"
        }
    .end annotation

    invoke-static {p2}, Lj0/d;->d0(Ljava/util/Set;)Lj0/f;

    move-result-object v0

    invoke-direct {p0, v0}, Landroidx/camera/core/w;-><init>(Landroidx/camera/core/impl/u2;)V

    invoke-static {p2}, Lj0/d;->d0(Ljava/util/Set;)Lj0/f;

    move-result-object v0

    iput-object v0, p0, Lj0/d;->n:Lj0/f;

    new-instance v0, Lj0/g;

    new-instance v1, Lj0/c;

    invoke-direct {v1, p0}, Lj0/c;-><init>(Lj0/d;)V

    invoke-direct {v0, p1, p2, p3, v1}, Lj0/g;-><init>(Landroidx/camera/core/impl/h0;Ljava/util/Set;Landroidx/camera/core/impl/v2;Lj0/d$a;)V

    iput-object v0, p0, Lj0/d;->o:Lj0/g;

    return-void
.end method

.method public static synthetic W(Lj0/d;II)Lb5/a;
    .locals 0

    invoke-direct {p0, p1, p2}, Lj0/d;->g0(II)Lb5/a;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic X(Lj0/d;Ljava/lang/String;Landroidx/camera/core/impl/u2;Landroidx/camera/core/impl/k2;Landroidx/camera/core/impl/h2;Landroidx/camera/core/impl/h2$f;)V
    .locals 0

    invoke-direct/range {p0 .. p5}, Lj0/d;->f0(Ljava/lang/String;Landroidx/camera/core/impl/u2;Landroidx/camera/core/impl/k2;Landroidx/camera/core/impl/h2;Landroidx/camera/core/impl/h2$f;)V

    return-void
.end method

.method private Y(Landroidx/camera/core/impl/h2$b;Ljava/lang/String;Landroidx/camera/core/impl/u2;Landroidx/camera/core/impl/k2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/h2$b;",
            "Ljava/lang/String;",
            "Landroidx/camera/core/impl/u2<",
            "*>;",
            "Landroidx/camera/core/impl/k2;",
            ")V"
        }
    .end annotation

    new-instance v0, Lj0/b;

    invoke-direct {v0, p0, p2, p3, p4}, Lj0/b;-><init>(Lj0/d;Ljava/lang/String;Landroidx/camera/core/impl/u2;Landroidx/camera/core/impl/k2;)V

    invoke-virtual {p1, v0}, Landroidx/camera/core/impl/h2$b;->f(Landroidx/camera/core/impl/h2$c;)Landroidx/camera/core/impl/h2$b;

    return-void
.end method

.method private Z()V
    .locals 2

    iget-object v0, p0, Lj0/d;->r:Lh0/o0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lh0/o0;->i()V

    iput-object v1, p0, Lj0/d;->r:Lh0/o0;

    :cond_0
    iget-object v0, p0, Lj0/d;->s:Lh0/o0;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lh0/o0;->i()V

    iput-object v1, p0, Lj0/d;->s:Lh0/o0;

    :cond_1
    iget-object v0, p0, Lj0/d;->q:Lh0/w0;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lh0/w0;->i()V

    iput-object v1, p0, Lj0/d;->q:Lh0/w0;

    :cond_2
    iget-object v0, p0, Lj0/d;->p:Lh0/w0;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lh0/w0;->i()V

    iput-object v1, p0, Lj0/d;->p:Lh0/w0;

    :cond_3
    return-void
.end method

.method private a0(Ljava/lang/String;Landroidx/camera/core/impl/u2;Landroidx/camera/core/impl/k2;)Landroidx/camera/core/impl/h2;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroidx/camera/core/impl/u2<",
            "*>;",
            "Landroidx/camera/core/impl/k2;",
            ")",
            "Landroidx/camera/core/impl/h2;"
        }
    .end annotation

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    invoke-virtual {p0}, Landroidx/camera/core/w;->g()Landroidx/camera/core/impl/h0;

    move-result-object v0

    invoke-static {v0}, Lw0/h;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/camera/core/impl/h0;

    new-instance v11, Lh0/o0;

    invoke-virtual {p0}, Landroidx/camera/core/w;->s()Landroid/graphics/Matrix;

    move-result-object v5

    invoke-interface {v0}, Landroidx/camera/core/impl/h0;->m()Z

    move-result v6

    invoke-virtual {p3}, Landroidx/camera/core/impl/k2;->e()Landroid/util/Size;

    move-result-object v1

    invoke-direct {p0, v1}, Lj0/d;->c0(Landroid/util/Size;)Landroid/graphics/Rect;

    move-result-object v7

    invoke-static {v7}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-object v1, v7

    check-cast v1, Landroid/graphics/Rect;

    invoke-virtual {p0, v0}, Landroidx/camera/core/w;->p(Landroidx/camera/core/impl/h0;)I

    move-result v8

    invoke-virtual {p0, v0}, Landroidx/camera/core/w;->A(Landroidx/camera/core/impl/h0;)Z

    move-result v10

    const/4 v2, 0x3

    const/16 v3, 0x22

    const/4 v9, -0x1

    move-object v1, v11

    move-object v4, p3

    invoke-direct/range {v1 .. v10}, Lh0/o0;-><init>(IILandroidx/camera/core/impl/k2;Landroid/graphics/Matrix;ZLandroid/graphics/Rect;IIZ)V

    iput-object v11, p0, Lj0/d;->r:Lh0/o0;

    invoke-direct {p0, v11, v0}, Lj0/d;->e0(Lh0/o0;Landroidx/camera/core/impl/h0;)Lh0/o0;

    move-result-object v1

    iput-object v1, p0, Lj0/d;->s:Lh0/o0;

    new-instance v1, Lh0/w0;

    invoke-virtual {p3}, Landroidx/camera/core/impl/k2;->b()Lx/z;

    move-result-object v2

    invoke-static {v2}, Lh0/u$a;->a(Lx/z;)Lh0/s0;

    move-result-object v2

    invoke-direct {v1, v0, v2}, Lh0/w0;-><init>(Landroidx/camera/core/impl/h0;Lh0/s0;)V

    iput-object v1, p0, Lj0/d;->q:Lh0/w0;

    iget-object v0, p0, Lj0/d;->o:Lj0/g;

    iget-object v1, p0, Lj0/d;->s:Lh0/o0;

    invoke-virtual {v0, v1}, Lj0/g;->w(Lh0/o0;)Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lj0/d;->q:Lh0/w0;

    iget-object v2, p0, Lj0/d;->s:Lh0/o0;

    new-instance v3, Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-static {v2, v3}, Lh0/w0$b;->c(Lh0/o0;Ljava/util/List;)Lh0/w0$b;

    move-result-object v2

    invoke-virtual {v1, v2}, Lh0/w0;->m(Lh0/w0$b;)Lh0/w0$c;

    move-result-object v1

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/camera/core/w;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/util/AbstractMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lh0/o0;

    invoke-interface {v2, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lj0/d;->o:Lj0/g;

    invoke-virtual {v0, v2}, Lj0/g;->G(Ljava/util/Map;)V

    invoke-virtual {p3}, Landroidx/camera/core/impl/k2;->e()Landroid/util/Size;

    move-result-object v0

    invoke-static {p2, v0}, Landroidx/camera/core/impl/h2$b;->p(Landroidx/camera/core/impl/u2;Landroid/util/Size;)Landroidx/camera/core/impl/h2$b;

    move-result-object v0

    iget-object v1, p0, Lj0/d;->r:Lh0/o0;

    invoke-virtual {v1}, Lh0/o0;->o()Landroidx/camera/core/impl/x0;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/camera/core/impl/h2$b;->l(Landroidx/camera/core/impl/x0;)Landroidx/camera/core/impl/h2$b;

    iget-object v1, p0, Lj0/d;->o:Lj0/g;

    invoke-virtual {v1}, Lj0/g;->y()Landroidx/camera/core/impl/k;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/camera/core/impl/h2$b;->j(Landroidx/camera/core/impl/k;)Landroidx/camera/core/impl/h2$b;

    invoke-virtual {p3}, Landroidx/camera/core/impl/k2;->d()Landroidx/camera/core/impl/t0;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {p3}, Landroidx/camera/core/impl/k2;->d()Landroidx/camera/core/impl/t0;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/camera/core/impl/h2$b;->g(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/h2$b;

    :cond_1
    invoke-direct {p0, v0, p1, p2, p3}, Lj0/d;->Y(Landroidx/camera/core/impl/h2$b;Ljava/lang/String;Landroidx/camera/core/impl/u2;Landroidx/camera/core/impl/k2;)V

    iput-object v0, p0, Lj0/d;->t:Landroidx/camera/core/impl/h2$b;

    invoke-virtual {v0}, Landroidx/camera/core/impl/h2$b;->o()Landroidx/camera/core/impl/h2;

    move-result-object p1

    return-object p1
.end method

.method private c0(Landroid/util/Size;)Landroid/graphics/Rect;
    .locals 3

    invoke-virtual {p0}, Landroidx/camera/core/w;->x()Landroid/graphics/Rect;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroidx/camera/core/w;->x()Landroid/graphics/Rect;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance v0, Landroid/graphics/Rect;

    invoke-virtual {p1}, Landroid/util/Size;->getWidth()I

    move-result v1

    invoke-virtual {p1}, Landroid/util/Size;->getHeight()I

    move-result p1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v2, v1, p1}, Landroid/graphics/Rect;-><init>(IIII)V

    return-object v0
.end method

.method private static d0(Ljava/util/Set;)Lj0/f;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Landroidx/camera/core/w;",
            ">;)",
            "Lj0/f;"
        }
    .end annotation

    new-instance v0, Lj0/e;

    invoke-direct {v0}, Lj0/e;-><init>()V

    invoke-virtual {v0}, Lj0/e;->a()Landroidx/camera/core/impl/t1;

    move-result-object v0

    sget-object v1, Landroidx/camera/core/impl/l1;->f:Landroidx/camera/core/impl/t0$a;

    const/16 v2, 0x22

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Landroidx/camera/core/impl/t1;->v(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    sget-object v1, Landroidx/camera/core/impl/u2;->A:Landroidx/camera/core/impl/t0$a;

    sget-object v2, Landroidx/camera/core/impl/v2$b;->STREAM_SHARING:Landroidx/camera/core/impl/v2$b;

    invoke-interface {v0, v1, v2}, Landroidx/camera/core/impl/t1;->v(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/camera/core/w;

    invoke-virtual {v2}, Landroidx/camera/core/w;->j()Landroidx/camera/core/impl/u2;

    move-result-object v3

    sget-object v4, Landroidx/camera/core/impl/u2;->A:Landroidx/camera/core/impl/t0$a;

    invoke-interface {v3, v4}, Landroidx/camera/core/impl/d2;->b(Landroidx/camera/core/impl/t0$a;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {v2}, Landroidx/camera/core/w;->j()Landroidx/camera/core/impl/u2;

    move-result-object v2

    invoke-interface {v2}, Landroidx/camera/core/impl/u2;->D()Landroidx/camera/core/impl/v2$b;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    const-string v2, "StreamSharing"

    const-string v3, "A child does not have capture type."

    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_1
    sget-object p0, Lj0/f;->H:Landroidx/camera/core/impl/t0$a;

    invoke-interface {v0, p0, v1}, Landroidx/camera/core/impl/t1;->v(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    sget-object p0, Landroidx/camera/core/impl/n1;->k:Landroidx/camera/core/impl/t0$a;

    const/4 v1, 0x2

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, p0, v1}, Landroidx/camera/core/impl/t1;->v(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    new-instance p0, Lj0/f;

    invoke-static {v0}, Landroidx/camera/core/impl/x1;->T(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/x1;

    move-result-object v0

    invoke-direct {p0, v0}, Lj0/f;-><init>(Landroidx/camera/core/impl/x1;)V

    return-object p0
.end method

.method private e0(Lh0/o0;Landroidx/camera/core/impl/h0;)Lh0/o0;
    .locals 6

    invoke-virtual {p0}, Landroidx/camera/core/w;->l()Lx/k;

    move-result-object v0

    if-nez v0, :cond_0

    return-object p1

    :cond_0
    new-instance v0, Lh0/w0;

    invoke-virtual {p0}, Landroidx/camera/core/w;->l()Lx/k;

    move-result-object v1

    invoke-virtual {v1}, Lx/k;->a()Lh0/s0;

    move-result-object v1

    invoke-direct {v0, p2, v1}, Lh0/w0;-><init>(Landroidx/camera/core/impl/h0;Lh0/s0;)V

    iput-object v0, p0, Lj0/d;->p:Lh0/w0;

    const/4 p2, 0x0

    invoke-virtual {p1}, Lh0/o0;->u()I

    move-result v0

    invoke-virtual {p1}, Lh0/o0;->p()I

    move-result v1

    invoke-virtual {p1}, Lh0/o0;->n()Landroid/graphics/Rect;

    move-result-object v2

    invoke-virtual {p1}, Lh0/o0;->n()Landroid/graphics/Rect;

    move-result-object v3

    invoke-static {v3, p2}, Landroidx/camera/core/impl/utils/r;->d(Landroid/graphics/Rect;I)Landroid/util/Size;

    move-result-object v3

    const/4 v5, 0x0

    const/4 v4, 0x0

    invoke-static/range {v0 .. v5}, Lh0/w0$d;->h(IILandroid/graphics/Rect;Landroid/util/Size;IZ)Lh0/w0$d;

    move-result-object p2

    invoke-static {p2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {p1, v0}, Lh0/w0$b;->c(Lh0/o0;Ljava/util/List;)Lh0/w0$b;

    move-result-object p1

    iget-object v0, p0, Lj0/d;->p:Lh0/w0;

    invoke-virtual {v0, p1}, Lh0/w0;->m(Lh0/w0$b;)Lh0/w0$c;

    move-result-object p1

    invoke-virtual {p1, p2}, Ljava/util/AbstractMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lh0/o0;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p1
.end method

.method private synthetic f0(Ljava/lang/String;Landroidx/camera/core/impl/u2;Landroidx/camera/core/impl/k2;Landroidx/camera/core/impl/h2;Landroidx/camera/core/impl/h2$f;)V
    .locals 0

    invoke-direct {p0}, Lj0/d;->Z()V

    invoke-virtual {p0, p1}, Landroidx/camera/core/w;->y(Ljava/lang/String;)Z

    move-result p4

    if-eqz p4, :cond_0

    invoke-direct {p0, p1, p2, p3}, Lj0/d;->a0(Ljava/lang/String;Landroidx/camera/core/impl/u2;Landroidx/camera/core/impl/k2;)Landroidx/camera/core/impl/h2;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/camera/core/w;->T(Landroidx/camera/core/impl/h2;)V

    invoke-virtual {p0}, Landroidx/camera/core/w;->E()V

    iget-object p1, p0, Lj0/d;->o:Lj0/g;

    invoke-virtual {p1}, Lj0/g;->E()V

    :cond_0
    return-void
.end method

.method private synthetic g0(II)Lb5/a;
    .locals 1

    iget-object v0, p0, Lj0/d;->q:Lh0/w0;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lh0/w0;->e()Lh0/s0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lh0/s0;->c(II)Lb5/a;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/Exception;

    const-string p2, "Failed to take picture: pipeline is not ready."

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lb0/f;->f(Ljava/lang/Throwable;)Lb5/a;

    move-result-object p1

    return-object p1
.end method


# virtual methods
.method public G()V
    .locals 1

    invoke-super {p0}, Landroidx/camera/core/w;->G()V

    iget-object v0, p0, Lj0/d;->o:Lj0/g;

    invoke-virtual {v0}, Lj0/g;->o()V

    return-void
.end method

.method protected I(Landroidx/camera/core/impl/f0;Landroidx/camera/core/impl/u2$a;)Landroidx/camera/core/impl/u2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/f0;",
            "Landroidx/camera/core/impl/u2$a<",
            "***>;)",
            "Landroidx/camera/core/impl/u2<",
            "*>;"
        }
    .end annotation

    iget-object p1, p0, Lj0/d;->o:Lj0/g;

    invoke-interface {p2}, Lx/a0;->a()Landroidx/camera/core/impl/t1;

    move-result-object v0

    invoke-virtual {p1, v0}, Lj0/g;->B(Landroidx/camera/core/impl/t1;)V

    invoke-interface {p2}, Landroidx/camera/core/impl/u2$a;->b()Landroidx/camera/core/impl/u2;

    move-result-object p1

    return-object p1
.end method

.method public J()V
    .locals 1

    invoke-super {p0}, Landroidx/camera/core/w;->J()V

    iget-object v0, p0, Lj0/d;->o:Lj0/g;

    invoke-virtual {v0}, Lj0/g;->C()V

    return-void
.end method

.method public K()V
    .locals 1

    invoke-super {p0}, Landroidx/camera/core/w;->K()V

    iget-object v0, p0, Lj0/d;->o:Lj0/g;

    invoke-virtual {v0}, Lj0/g;->D()V

    return-void
.end method

.method protected L(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/k2;
    .locals 1

    iget-object v0, p0, Lj0/d;->t:Landroidx/camera/core/impl/h2$b;

    invoke-virtual {v0, p1}, Landroidx/camera/core/impl/h2$b;->g(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/h2$b;

    iget-object v0, p0, Lj0/d;->t:Landroidx/camera/core/impl/h2$b;

    invoke-virtual {v0}, Landroidx/camera/core/impl/h2$b;->o()Landroidx/camera/core/impl/h2;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/camera/core/w;->T(Landroidx/camera/core/impl/h2;)V

    invoke-virtual {p0}, Landroidx/camera/core/w;->e()Landroidx/camera/core/impl/k2;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/camera/core/impl/k2;->f()Landroidx/camera/core/impl/k2$a;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroidx/camera/core/impl/k2$a;->d(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/k2$a;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/camera/core/impl/k2$a;->a()Landroidx/camera/core/impl/k2;

    move-result-object p1

    return-object p1
.end method

.method protected M(Landroidx/camera/core/impl/k2;)Landroidx/camera/core/impl/k2;
    .locals 2

    invoke-virtual {p0}, Landroidx/camera/core/w;->i()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Landroidx/camera/core/w;->j()Landroidx/camera/core/impl/u2;

    move-result-object v1

    invoke-direct {p0, v0, v1, p1}, Lj0/d;->a0(Ljava/lang/String;Landroidx/camera/core/impl/u2;Landroidx/camera/core/impl/k2;)Landroidx/camera/core/impl/h2;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/camera/core/w;->T(Landroidx/camera/core/impl/h2;)V

    invoke-virtual {p0}, Landroidx/camera/core/w;->C()V

    return-object p1
.end method

.method public N()V
    .locals 1

    invoke-super {p0}, Landroidx/camera/core/w;->N()V

    invoke-direct {p0}, Lj0/d;->Z()V

    iget-object v0, p0, Lj0/d;->o:Lj0/g;

    invoke-virtual {v0}, Lj0/g;->H()V

    return-void
.end method

.method public b0()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Landroidx/camera/core/w;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lj0/d;->o:Lj0/g;

    invoke-virtual {v0}, Lj0/g;->v()Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public k(ZLandroidx/camera/core/impl/v2;)Landroidx/camera/core/impl/u2;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Landroidx/camera/core/impl/v2;",
            ")",
            "Landroidx/camera/core/impl/u2<",
            "*>;"
        }
    .end annotation

    iget-object v0, p0, Lj0/d;->n:Lj0/f;

    invoke-virtual {v0}, Lj0/f;->D()Landroidx/camera/core/impl/v2$b;

    move-result-object v0

    const/4 v1, 0x1

    invoke-interface {p2, v0, v1}, Landroidx/camera/core/impl/v2;->a(Landroidx/camera/core/impl/v2$b;I)Landroidx/camera/core/impl/t0;

    move-result-object p2

    if-eqz p1, :cond_0

    iget-object p1, p0, Lj0/d;->n:Lj0/f;

    invoke-virtual {p1}, Lj0/f;->j()Landroidx/camera/core/impl/t0;

    move-result-object p1

    invoke-static {p2, p1}, Landroidx/camera/core/impl/s0;->b(Landroidx/camera/core/impl/t0;Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/t0;

    move-result-object p2

    :cond_0
    if-nez p2, :cond_1

    const/4 p1, 0x0

    goto :goto_0

    :cond_1
    invoke-virtual {p0, p2}, Lj0/d;->w(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/u2$a;

    move-result-object p1

    invoke-interface {p1}, Landroidx/camera/core/impl/u2$a;->b()Landroidx/camera/core/impl/u2;

    move-result-object p1

    :goto_0
    return-object p1
.end method

.method public u()Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    const/4 v1, 0x3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    return-object v0
.end method

.method public w(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/u2$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/t0;",
            ")",
            "Landroidx/camera/core/impl/u2$a<",
            "***>;"
        }
    .end annotation

    new-instance v0, Lj0/e;

    invoke-static {p1}, Landroidx/camera/core/impl/u1;->W(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/u1;

    move-result-object p1

    invoke-direct {v0, p1}, Lj0/e;-><init>(Landroidx/camera/core/impl/u1;)V

    return-object v0
.end method
