.class public Lz/r;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field static final g:Lf0/b;


# instance fields
.field private final a:Landroidx/camera/core/impl/j1;

.field private final b:Landroidx/camera/core/impl/q0;

.field private final c:Lz/o;

.field private final d:Lz/m0;

.field private final e:Lz/e0;

.field private final f:Lz/o$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lf0/b;

    invoke-direct {v0}, Lf0/b;-><init>()V

    sput-object v0, Lz/r;->g:Lf0/b;

    return-void
.end method

.method public constructor <init>(Landroidx/camera/core/impl/j1;Landroid/util/Size;Lx/k;Z)V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iput-object p1, p0, Lz/r;->a:Landroidx/camera/core/impl/j1;

    invoke-static {p1}, Landroidx/camera/core/impl/q0$a;->j(Landroidx/camera/core/impl/u2;)Landroidx/camera/core/impl/q0$a;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/camera/core/impl/q0$a;->h()Landroidx/camera/core/impl/q0;

    move-result-object v0

    iput-object v0, p0, Lz/r;->b:Landroidx/camera/core/impl/q0;

    new-instance v0, Lz/o;

    invoke-direct {v0}, Lz/o;-><init>()V

    iput-object v0, p0, Lz/r;->c:Lz/o;

    new-instance v1, Lz/m0;

    invoke-direct {v1}, Lz/m0;-><init>()V

    iput-object v1, p0, Lz/r;->d:Lz/m0;

    new-instance v2, Lz/e0;

    invoke-static {}, La0/a;->c()Ljava/util/concurrent/Executor;

    move-result-object v3

    invoke-virtual {p1, v3}, Landroidx/camera/core/impl/j1;->W(Ljava/util/concurrent/Executor;)Ljava/util/concurrent/Executor;

    move-result-object v3

    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/Executor;

    if-eqz p3, :cond_0

    new-instance v4, Lh0/z;

    invoke-direct {v4, p3}, Lh0/z;-><init>(Lx/k;)V

    goto :goto_0

    :cond_0
    const/4 v4, 0x0

    :goto_0
    invoke-direct {v2, v3, v4}, Lz/e0;-><init>(Ljava/util/concurrent/Executor;Lh0/z;)V

    iput-object v2, p0, Lz/r;->e:Lz/e0;

    invoke-virtual {p1}, Landroidx/camera/core/impl/j1;->l()I

    move-result p3

    invoke-direct {p0}, Lz/r;->i()I

    move-result v3

    invoke-virtual {p1}, Landroidx/camera/core/impl/j1;->V()Lx/o0;

    move-result-object p1

    invoke-static {p2, p3, v3, p4, p1}, Lz/o$b;->j(Landroid/util/Size;IIZLx/o0;)Lz/o$b;

    move-result-object p1

    iput-object p1, p0, Lz/r;->f:Lz/o$b;

    invoke-virtual {v0, p1}, Lz/o;->n(Lz/o$b;)Lz/o$c;

    move-result-object p1

    invoke-virtual {v1, p1}, Lz/m0;->f(Lz/o$c;)Lz/e0$a;

    move-result-object p1

    invoke-virtual {v2, p1}, Lz/e0;->q(Lz/e0$a;)Ljava/lang/Void;

    return-void
.end method

.method private b(Landroidx/camera/core/impl/p0;Lz/v0;Lz/n0;)Lz/j;
    .locals 6

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1}, Landroidx/camera/core/impl/p0;->a()Ljava/util/List;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast p1, Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/camera/core/impl/r0;

    new-instance v3, Landroidx/camera/core/impl/q0$a;

    invoke-direct {v3}, Landroidx/camera/core/impl/q0$a;-><init>()V

    iget-object v4, p0, Lz/r;->b:Landroidx/camera/core/impl/q0;

    invoke-virtual {v4}, Landroidx/camera/core/impl/q0;->h()I

    move-result v4

    invoke-virtual {v3, v4}, Landroidx/camera/core/impl/q0$a;->r(I)V

    iget-object v4, p0, Lz/r;->b:Landroidx/camera/core/impl/q0;

    invoke-virtual {v4}, Landroidx/camera/core/impl/q0;->e()Landroidx/camera/core/impl/t0;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroidx/camera/core/impl/q0$a;->e(Landroidx/camera/core/impl/t0;)V

    invoke-virtual {p2}, Lz/v0;->n()Ljava/util/List;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroidx/camera/core/impl/q0$a;->a(Ljava/util/Collection;)V

    iget-object v4, p0, Lz/r;->f:Lz/o$b;

    invoke-virtual {v4}, Lz/o$b;->h()Landroidx/camera/core/impl/x0;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroidx/camera/core/impl/q0$a;->f(Landroidx/camera/core/impl/x0;)V

    iget-object v4, p0, Lz/r;->f:Lz/o$b;

    invoke-virtual {v4}, Lz/o$b;->d()I

    move-result v4

    const/16 v5, 0x100

    if-ne v4, v5, :cond_1

    sget-object v4, Lz/r;->g:Lf0/b;

    invoke-virtual {v4}, Lf0/b;->a()Z

    move-result v4

    if-eqz v4, :cond_0

    sget-object v4, Landroidx/camera/core/impl/q0;->i:Landroidx/camera/core/impl/t0$a;

    invoke-virtual {p2}, Lz/v0;->l()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v3, v4, v5}, Landroidx/camera/core/impl/q0$a;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    :cond_0
    sget-object v4, Landroidx/camera/core/impl/q0;->j:Landroidx/camera/core/impl/t0$a;

    invoke-virtual {p0, p2}, Lz/r;->g(Lz/v0;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v3, v4, v5}, Landroidx/camera/core/impl/q0$a;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    :cond_1
    invoke-interface {v2}, Landroidx/camera/core/impl/r0;->a()Landroidx/camera/core/impl/q0;

    move-result-object v4

    invoke-virtual {v4}, Landroidx/camera/core/impl/q0;->e()Landroidx/camera/core/impl/t0;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroidx/camera/core/impl/q0$a;->e(Landroidx/camera/core/impl/t0;)V

    invoke-interface {v2}, Landroidx/camera/core/impl/r0;->getId()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v3, v1, v2}, Landroidx/camera/core/impl/q0$a;->g(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v2, p0, Lz/r;->f:Lz/o$b;

    invoke-virtual {v2}, Lz/o$b;->a()Landroidx/camera/core/impl/k;

    move-result-object v2

    invoke-virtual {v3, v2}, Landroidx/camera/core/impl/q0$a;->c(Landroidx/camera/core/impl/k;)V

    invoke-virtual {v3}, Landroidx/camera/core/impl/q0$a;->h()Landroidx/camera/core/impl/q0;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    :cond_2
    new-instance p1, Lz/j;

    invoke-direct {p1, v0, p3}, Lz/j;-><init>(Ljava/util/List;Lz/n0;)V

    return-object p1
.end method

.method private c()Landroidx/camera/core/impl/p0;
    .locals 2

    iget-object v0, p0, Lz/r;->a:Landroidx/camera/core/impl/j1;

    invoke-static {}, Lx/y;->b()Landroidx/camera/core/impl/p0;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/camera/core/impl/j1;->R(Landroidx/camera/core/impl/p0;)Landroidx/camera/core/impl/p0;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, Landroidx/camera/core/impl/p0;

    return-object v0
.end method

.method private d(Landroidx/camera/core/impl/p0;Lz/v0;Lz/n0;Lb5/a;)Lz/f0;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/p0;",
            "Lz/v0;",
            "Lz/n0;",
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lz/f0;"
        }
    .end annotation

    new-instance v9, Lz/f0;

    invoke-virtual {p2}, Lz/v0;->k()Landroidx/camera/core/n$g;

    move-result-object v2

    invoke-virtual {p2}, Lz/v0;->g()Landroid/graphics/Rect;

    move-result-object v3

    invoke-virtual {p2}, Lz/v0;->l()I

    move-result v4

    invoke-virtual {p2}, Lz/v0;->i()I

    move-result v5

    invoke-virtual {p2}, Lz/v0;->m()Landroid/graphics/Matrix;

    move-result-object v6

    move-object v0, v9

    move-object v1, p1

    move-object v7, p3

    move-object v8, p4

    invoke-direct/range {v0 .. v8}, Lz/f0;-><init>(Landroidx/camera/core/impl/p0;Landroidx/camera/core/n$g;Landroid/graphics/Rect;IILandroid/graphics/Matrix;Lz/n0;Lb5/a;)V

    return-object v9
.end method

.method private i()I
    .locals 3

    iget-object v0, p0, Lz/r;->a:Landroidx/camera/core/impl/j1;

    sget-object v1, Landroidx/camera/core/impl/j1;->K:Landroidx/camera/core/impl/t0$a;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroidx/camera/core/impl/j1;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    return v0

    :cond_0
    const/16 v0, 0x100

    return v0
.end method


# virtual methods
.method public a()V
    .locals 1

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-object v0, p0, Lz/r;->c:Lz/o;

    invoke-virtual {v0}, Lz/o;->j()V

    iget-object v0, p0, Lz/r;->d:Lz/m0;

    invoke-virtual {v0}, Lz/m0;->d()V

    iget-object v0, p0, Lz/r;->e:Lz/e0;

    invoke-virtual {v0}, Lz/e0;->o()V

    return-void
.end method

.method e(Lz/v0;Lz/n0;Lb5/a;)Lw0/d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz/v0;",
            "Lz/n0;",
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lw0/d<",
            "Lz/j;",
            "Lz/f0;",
            ">;"
        }
    .end annotation

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    invoke-direct {p0}, Lz/r;->c()Landroidx/camera/core/impl/p0;

    move-result-object v0

    new-instance v1, Lw0/d;

    invoke-direct {p0, v0, p1, p2}, Lz/r;->b(Landroidx/camera/core/impl/p0;Lz/v0;Lz/n0;)Lz/j;

    move-result-object v2

    invoke-direct {p0, v0, p1, p2, p3}, Lz/r;->d(Landroidx/camera/core/impl/p0;Lz/v0;Lz/n0;Lb5/a;)Lz/f0;

    move-result-object p1

    invoke-direct {v1, v2, p1}, Lw0/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v1
.end method

.method public f(Landroid/util/Size;)Landroidx/camera/core/impl/h2$b;
    .locals 1

    iget-object v0, p0, Lz/r;->a:Landroidx/camera/core/impl/j1;

    invoke-static {v0, p1}, Landroidx/camera/core/impl/h2$b;->p(Landroidx/camera/core/impl/u2;Landroid/util/Size;)Landroidx/camera/core/impl/h2$b;

    move-result-object p1

    iget-object v0, p0, Lz/r;->f:Lz/o$b;

    invoke-virtual {v0}, Lz/o$b;->h()Landroidx/camera/core/impl/x0;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroidx/camera/core/impl/h2$b;->h(Landroidx/camera/core/impl/x0;)Landroidx/camera/core/impl/h2$b;

    return-object p1
.end method

.method g(Lz/v0;)I
    .locals 3

    invoke-virtual {p1}, Lz/v0;->j()Landroidx/camera/core/n$f;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p1}, Lz/v0;->g()Landroid/graphics/Rect;

    move-result-object v1

    iget-object v2, p0, Lz/r;->f:Lz/o$b;

    invoke-virtual {v2}, Lz/o$b;->g()Landroid/util/Size;

    move-result-object v2

    invoke-static {v1, v2}, Landroidx/camera/core/impl/utils/r;->e(Landroid/graphics/Rect;Landroid/util/Size;)Z

    move-result v1

    if-eqz v0, :cond_2

    if-eqz v1, :cond_2

    invoke-virtual {p1}, Lz/v0;->f()I

    move-result p1

    if-nez p1, :cond_1

    const/16 p1, 0x64

    return p1

    :cond_1
    const/16 p1, 0x5f

    return p1

    :cond_2
    invoke-virtual {p1}, Lz/v0;->i()I

    move-result p1

    return p1
.end method

.method public h()I
    .locals 1

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-object v0, p0, Lz/r;->c:Lz/o;

    invoke-virtual {v0}, Lz/o;->d()I

    move-result v0

    return v0
.end method

.method j(Lx/j0;)V
    .locals 1

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-object v0, p0, Lz/r;->f:Lz/o$b;

    invoke-virtual {v0}, Lz/o$b;->b()Lh0/v;

    move-result-object v0

    invoke-virtual {v0, p1}, Lh0/v;->accept(Ljava/lang/Object;)V

    return-void
.end method

.method public k(Landroidx/camera/core/e$a;)V
    .locals 1

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-object v0, p0, Lz/r;->c:Lz/o;

    invoke-virtual {v0, p1}, Lz/o;->m(Landroidx/camera/core/e$a;)V

    return-void
.end method

.method l(Lz/f0;)V
    .locals 1

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-object v0, p0, Lz/r;->f:Lz/o$b;

    invoke-virtual {v0}, Lz/o$b;->f()Lh0/v;

    move-result-object v0

    invoke-virtual {v0, p1}, Lh0/v;->accept(Ljava/lang/Object;)V

    return-void
.end method
