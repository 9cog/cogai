.class public final Ld6/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# instance fields
.field private final a:Lq3/wi;


# direct methods
.method public constructor <init>(Lq3/wi;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld6/b;->a:Lq3/wi;

    return-void
.end method

.method private static o(Lq3/ki;)Lb6/a$b;
    .locals 10

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    new-instance v9, Lb6/a$b;

    invoke-virtual {p0}, Lq3/ki;->h()I

    move-result v1

    invoke-virtual {p0}, Lq3/ki;->e()I

    move-result v2

    invoke-virtual {p0}, Lq3/ki;->b()I

    move-result v3

    invoke-virtual {p0}, Lq3/ki;->c()I

    move-result v4

    invoke-virtual {p0}, Lq3/ki;->d()I

    move-result v5

    invoke-virtual {p0}, Lq3/ki;->f()I

    move-result v6

    invoke-virtual {p0}, Lq3/ki;->l()Z

    move-result v7

    invoke-virtual {p0}, Lq3/ki;->j()Ljava/lang/String;

    move-result-object v8

    move-object v0, v9

    invoke-direct/range {v0 .. v8}, Lb6/a$b;-><init>(IIIIIIZLjava/lang/String;)V

    return-object v9
.end method


# virtual methods
.method public final a()Lb6/a$i;
    .locals 3

    iget-object v0, p0, Ld6/b;->a:Lq3/wi;

    invoke-virtual {v0}, Lq3/wi;->l()Lq3/si;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Lb6/a$i;

    invoke-virtual {v0}, Lq3/si;->c()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, Lq3/si;->b()I

    move-result v0

    invoke-direct {v1, v2, v0}, Lb6/a$i;-><init>(Ljava/lang/String;I)V

    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final b()Lb6/a$e;
    .locals 18

    move-object/from16 v0, p0

    iget-object v1, v0, Ld6/b;->a:Lq3/wi;

    invoke-virtual {v1}, Lq3/wi;->f()Lq3/oi;

    move-result-object v1

    if-eqz v1, :cond_0

    new-instance v17, Lb6/a$e;

    invoke-virtual {v1}, Lq3/oi;->h()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1}, Lq3/oi;->l()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1}, Lq3/oi;->y()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1}, Lq3/oi;->w()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v1}, Lq3/oi;->s()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v1}, Lq3/oi;->d()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1}, Lq3/oi;->b()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v1}, Lq3/oi;->c()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v1}, Lq3/oi;->e()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v1}, Lq3/oi;->x()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v1}, Lq3/oi;->t()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v1}, Lq3/oi;->j()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v1}, Lq3/oi;->f()Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v1}, Lq3/oi;->v()Ljava/lang/String;

    move-result-object v16

    move-object/from16 v2, v17

    invoke-direct/range {v2 .. v16}, Lb6/a$e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v17

    :cond_0
    const/4 v1, 0x0

    return-object v1
.end method

.method public final c()Landroid/graphics/Rect;
    .locals 8

    iget-object v0, p0, Ld6/b;->a:Lq3/wi;

    invoke-virtual {v0}, Lq3/wi;->z()[Landroid/graphics/Point;

    move-result-object v0

    if-eqz v0, :cond_1

    const/4 v1, 0x0

    const/high16 v2, -0x80000000

    const v3, 0x7fffffff

    const/high16 v3, -0x80000000

    const v4, 0x7fffffff

    const v5, 0x7fffffff

    :goto_0
    array-length v6, v0

    if-ge v1, v6, :cond_0

    aget-object v6, v0, v1

    iget v7, v6, Landroid/graphics/Point;->x:I

    invoke-static {v4, v7}, Ljava/lang/Math;->min(II)I

    move-result v4

    iget v7, v6, Landroid/graphics/Point;->x:I

    invoke-static {v2, v7}, Ljava/lang/Math;->max(II)I

    move-result v2

    iget v7, v6, Landroid/graphics/Point;->y:I

    invoke-static {v5, v7}, Ljava/lang/Math;->min(II)I

    move-result v5

    iget v6, v6, Landroid/graphics/Point;->y:I

    invoke-static {v3, v6}, Ljava/lang/Math;->max(II)I

    move-result v3

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0, v4, v5, v2, v3}, Landroid/graphics/Rect;-><init>(IIII)V

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public final d()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Ld6/b;->a:Lq3/wi;

    invoke-virtual {v0}, Lq3/wi;->x()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final e()Lb6/a$c;
    .locals 10

    iget-object v0, p0, Ld6/b;->a:Lq3/wi;

    invoke-virtual {v0}, Lq3/wi;->d()Lq3/li;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v9, Lb6/a$c;

    invoke-virtual {v0}, Lq3/li;->j()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, Lq3/li;->d()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0}, Lq3/li;->e()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0}, Lq3/li;->f()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0}, Lq3/li;->h()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0}, Lq3/li;->c()Lq3/ki;

    move-result-object v1

    invoke-static {v1}, Ld6/b;->o(Lq3/ki;)Lb6/a$b;

    move-result-object v7

    invoke-virtual {v0}, Lq3/li;->b()Lq3/ki;

    move-result-object v0

    invoke-static {v0}, Ld6/b;->o(Lq3/ki;)Lb6/a$b;

    move-result-object v8

    move-object v1, v9

    invoke-direct/range {v1 .. v8}, Lb6/a$c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lb6/a$b;Lb6/a$b;)V

    return-object v9

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final f()I
    .locals 1

    iget-object v0, p0, Ld6/b;->a:Lq3/wi;

    invoke-virtual {v0}, Lq3/wi;->c()I

    move-result v0

    return v0
.end method

.method public final g()Lb6/a$j;
    .locals 3

    iget-object v0, p0, Ld6/b;->a:Lq3/wi;

    invoke-virtual {v0}, Lq3/wi;->s()Lq3/ti;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Lb6/a$j;

    invoke-virtual {v0}, Lq3/ti;->b()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, Lq3/ti;->c()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v2, v0}, Lb6/a$j;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final getFormat()I
    .locals 1

    iget-object v0, p0, Ld6/b;->a:Lq3/wi;

    invoke-virtual {v0}, Lq3/wi;->b()I

    move-result v0

    return v0
.end method

.method public final getUrl()Lb6/a$k;
    .locals 3

    iget-object v0, p0, Ld6/b;->a:Lq3/wi;

    invoke-virtual {v0}, Lq3/wi;->t()Lq3/ui;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Lb6/a$k;

    invoke-virtual {v0}, Lq3/ui;->b()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, Lq3/ui;->c()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v2, v0}, Lb6/a$k;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final h()Lb6/a$d;
    .locals 20

    move-object/from16 v0, p0

    iget-object v1, v0, Ld6/b;->a:Lq3/wi;

    invoke-virtual {v1}, Lq3/wi;->e()Lq3/ni;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_8

    new-instance v11, Lb6/a$d;

    invoke-virtual {v1}, Lq3/ni;->b()Lq3/ri;

    move-result-object v3

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    new-instance v2, Lb6/a$h;

    invoke-virtual {v3}, Lq3/ri;->c()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v3}, Lq3/ri;->h()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v3}, Lq3/ri;->f()Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v3}, Lq3/ri;->b()Ljava/lang/String;

    move-result-object v16

    invoke-virtual {v3}, Lq3/ri;->e()Ljava/lang/String;

    move-result-object v17

    invoke-virtual {v3}, Lq3/ri;->d()Ljava/lang/String;

    move-result-object v18

    invoke-virtual {v3}, Lq3/ri;->j()Ljava/lang/String;

    move-result-object v19

    move-object v12, v2

    invoke-direct/range {v12 .. v19}, Lb6/a$h;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    move-object v4, v2

    invoke-virtual {v1}, Lq3/ni;->c()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1}, Lq3/ni;->d()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v1}, Lq3/ni;->h()[Lq3/si;

    move-result-object v2

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    const/4 v3, 0x0

    if-eqz v2, :cond_2

    const/4 v8, 0x0

    :goto_1
    array-length v9, v2

    if-ge v8, v9, :cond_2

    aget-object v9, v2, v8

    if-eqz v9, :cond_1

    new-instance v10, Lb6/a$i;

    invoke-virtual {v9}, Lq3/si;->c()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v9}, Lq3/si;->b()I

    move-result v9

    invoke-direct {v10, v12, v9}, Lb6/a$i;-><init>(Ljava/lang/String;I)V

    invoke-interface {v7, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_1
    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    :cond_2
    invoke-virtual {v1}, Lq3/ni;->f()[Lq3/pi;

    move-result-object v2

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    if-eqz v2, :cond_4

    const/4 v9, 0x0

    :goto_2
    array-length v10, v2

    if-ge v9, v10, :cond_4

    aget-object v10, v2, v9

    if-eqz v10, :cond_3

    new-instance v12, Lb6/a$f;

    invoke-virtual {v10}, Lq3/pi;->b()I

    move-result v13

    invoke-virtual {v10}, Lq3/pi;->c()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v10}, Lq3/pi;->e()Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v10}, Lq3/pi;->d()Ljava/lang/String;

    move-result-object v10

    invoke-direct {v12, v13, v14, v15, v10}, Lb6/a$f;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v8, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_3
    add-int/lit8 v9, v9, 0x1

    goto :goto_2

    :cond_4
    invoke-virtual {v1}, Lq3/ni;->j()[Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_5

    invoke-virtual {v1}, Lq3/ni;->j()[Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lb3/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Ljava/lang/String;

    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    goto :goto_3

    :cond_5
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    :goto_3
    move-object v9, v2

    invoke-virtual {v1}, Lq3/ni;->e()[Lq3/ji;

    move-result-object v1

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    if-eqz v1, :cond_7

    :goto_4
    array-length v2, v1

    if-ge v3, v2, :cond_7

    aget-object v2, v1, v3

    if-eqz v2, :cond_6

    new-instance v12, Lb6/a$a;

    invoke-virtual {v2}, Lq3/ji;->b()I

    move-result v13

    invoke-virtual {v2}, Lq3/ji;->c()[Ljava/lang/String;

    move-result-object v2

    invoke-direct {v12, v13, v2}, Lb6/a$a;-><init>(I[Ljava/lang/String;)V

    invoke-interface {v10, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_6
    add-int/lit8 v3, v3, 0x1

    goto :goto_4

    :cond_7
    move-object v3, v11

    invoke-direct/range {v3 .. v10}, Lb6/a$d;-><init>(Lb6/a$h;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    return-object v11

    :cond_8
    return-object v2
.end method

.method public final i()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Ld6/b;->a:Lq3/wi;

    invoke-virtual {v0}, Lq3/wi;->w()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final j()[B
    .locals 1

    iget-object v0, p0, Ld6/b;->a:Lq3/wi;

    invoke-virtual {v0}, Lq3/wi;->y()[B

    move-result-object v0

    return-object v0
.end method

.method public final k()[Landroid/graphics/Point;
    .locals 1

    iget-object v0, p0, Ld6/b;->a:Lq3/wi;

    invoke-virtual {v0}, Lq3/wi;->z()[Landroid/graphics/Point;

    move-result-object v0

    return-object v0
.end method

.method public final l()Lb6/a$f;
    .locals 5

    iget-object v0, p0, Ld6/b;->a:Lq3/wi;

    invoke-virtual {v0}, Lq3/wi;->h()Lq3/pi;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    new-instance v1, Lb6/a$f;

    invoke-virtual {v0}, Lq3/pi;->b()I

    move-result v2

    invoke-virtual {v0}, Lq3/pi;->c()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0}, Lq3/pi;->e()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0}, Lq3/pi;->d()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v2, v3, v4, v0}, Lb6/a$f;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v1
.end method

.method public final m()Lb6/a$g;
    .locals 6

    iget-object v0, p0, Ld6/b;->a:Lq3/wi;

    invoke-virtual {v0}, Lq3/wi;->j()Lq3/qi;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Lb6/a$g;

    invoke-virtual {v0}, Lq3/qi;->b()D

    move-result-wide v2

    invoke-virtual {v0}, Lq3/qi;->c()D

    move-result-wide v4

    invoke-direct {v1, v2, v3, v4, v5}, Lb6/a$g;-><init>(DD)V

    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final n()Lb6/a$l;
    .locals 4

    iget-object v0, p0, Ld6/b;->a:Lq3/wi;

    invoke-virtual {v0}, Lq3/wi;->v()Lq3/vi;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Lb6/a$l;

    invoke-virtual {v0}, Lq3/vi;->d()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, Lq3/vi;->c()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0}, Lq3/vi;->b()I

    move-result v0

    invoke-direct {v1, v2, v3, v0}, Lb6/a$l;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method
