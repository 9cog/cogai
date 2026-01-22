.class public final Ld6/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# instance fields
.field private final a:Lq3/uh;


# direct methods
.method public constructor <init>(Lq3/uh;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld6/c;->a:Lq3/uh;

    return-void
.end method

.method private static o(Lq3/n6;)Lb6/a$b;
    .locals 10

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    new-instance v9, Lb6/a$b;

    iget v1, p0, Lq3/n6;->e:I

    iget v2, p0, Lq3/n6;->f:I

    iget v3, p0, Lq3/n6;->g:I

    iget v4, p0, Lq3/n6;->h:I

    iget v5, p0, Lq3/n6;->i:I

    iget v6, p0, Lq3/n6;->j:I

    iget-boolean v7, p0, Lq3/n6;->k:Z

    iget-object v8, p0, Lq3/n6;->l:Ljava/lang/String;

    move-object v0, v9

    invoke-direct/range {v0 .. v8}, Lb6/a$b;-><init>(IIIIIIZLjava/lang/String;)V

    return-object v9
.end method


# virtual methods
.method public final a()Lb6/a$i;
    .locals 3

    iget-object v0, p0, Ld6/c;->a:Lq3/uh;

    iget-object v0, v0, Lq3/uh;->k:Lq3/ud;

    if-eqz v0, :cond_0

    new-instance v1, Lb6/a$i;

    iget-object v2, v0, Lq3/ud;->f:Ljava/lang/String;

    iget v0, v0, Lq3/ud;->e:I

    invoke-direct {v1, v2, v0}, Lb6/a$i;-><init>(Ljava/lang/String;I)V

    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final b()Lb6/a$e;
    .locals 18

    move-object/from16 v0, p0

    iget-object v1, v0, Ld6/c;->a:Lq3/uh;

    iget-object v1, v1, Lq3/uh;->r:Lq3/q9;

    if-nez v1, :cond_0

    const/4 v1, 0x0

    return-object v1

    :cond_0
    new-instance v17, Lb6/a$e;

    iget-object v3, v1, Lq3/q9;->e:Ljava/lang/String;

    iget-object v4, v1, Lq3/q9;->f:Ljava/lang/String;

    iget-object v5, v1, Lq3/q9;->g:Ljava/lang/String;

    iget-object v6, v1, Lq3/q9;->h:Ljava/lang/String;

    iget-object v7, v1, Lq3/q9;->i:Ljava/lang/String;

    iget-object v8, v1, Lq3/q9;->j:Ljava/lang/String;

    iget-object v9, v1, Lq3/q9;->k:Ljava/lang/String;

    iget-object v10, v1, Lq3/q9;->l:Ljava/lang/String;

    iget-object v11, v1, Lq3/q9;->m:Ljava/lang/String;

    iget-object v12, v1, Lq3/q9;->n:Ljava/lang/String;

    iget-object v13, v1, Lq3/q9;->o:Ljava/lang/String;

    iget-object v14, v1, Lq3/q9;->p:Ljava/lang/String;

    iget-object v15, v1, Lq3/q9;->q:Ljava/lang/String;

    iget-object v1, v1, Lq3/q9;->r:Ljava/lang/String;

    move-object/from16 v2, v17

    move-object/from16 v16, v1

    invoke-direct/range {v2 .. v16}, Lb6/a$e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v17
.end method

.method public final c()Landroid/graphics/Rect;
    .locals 8

    iget-object v0, p0, Ld6/c;->a:Lq3/uh;

    iget-object v1, v0, Lq3/uh;->i:[Landroid/graphics/Point;

    if-eqz v1, :cond_1

    const/4 v1, 0x0

    const/high16 v2, -0x80000000

    const v3, 0x7fffffff

    const/high16 v3, -0x80000000

    const v4, 0x7fffffff

    const v5, 0x7fffffff

    :goto_0
    iget-object v6, v0, Lq3/uh;->i:[Landroid/graphics/Point;

    array-length v7, v6

    if-ge v1, v7, :cond_0

    aget-object v6, v6, v1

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

    iget-object v0, p0, Ld6/c;->a:Lq3/uh;

    iget-object v0, v0, Lq3/uh;->f:Ljava/lang/String;

    return-object v0
.end method

.method public final e()Lb6/a$c;
    .locals 10

    iget-object v0, p0, Ld6/c;->a:Lq3/uh;

    iget-object v0, v0, Lq3/uh;->p:Lq3/o7;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    new-instance v9, Lb6/a$c;

    iget-object v2, v0, Lq3/o7;->e:Ljava/lang/String;

    iget-object v3, v0, Lq3/o7;->f:Ljava/lang/String;

    iget-object v4, v0, Lq3/o7;->g:Ljava/lang/String;

    iget-object v5, v0, Lq3/o7;->h:Ljava/lang/String;

    iget-object v6, v0, Lq3/o7;->i:Ljava/lang/String;

    iget-object v1, v0, Lq3/o7;->j:Lq3/n6;

    invoke-static {v1}, Ld6/c;->o(Lq3/n6;)Lb6/a$b;

    move-result-object v7

    iget-object v0, v0, Lq3/o7;->k:Lq3/n6;

    invoke-static {v0}, Ld6/c;->o(Lq3/n6;)Lb6/a$b;

    move-result-object v8

    move-object v1, v9

    invoke-direct/range {v1 .. v8}, Lb6/a$c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lb6/a$b;Lb6/a$b;)V

    return-object v9
.end method

.method public final f()I
    .locals 1

    iget-object v0, p0, Ld6/c;->a:Lq3/uh;

    iget v0, v0, Lq3/uh;->h:I

    return v0
.end method

.method public final g()Lb6/a$j;
    .locals 3

    iget-object v0, p0, Ld6/c;->a:Lq3/uh;

    iget-object v0, v0, Lq3/uh;->l:Lq3/ve;

    if-eqz v0, :cond_0

    new-instance v1, Lb6/a$j;

    iget-object v2, v0, Lq3/ve;->e:Ljava/lang/String;

    iget-object v0, v0, Lq3/ve;->f:Ljava/lang/String;

    invoke-direct {v1, v2, v0}, Lb6/a$j;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final getFormat()I
    .locals 1

    iget-object v0, p0, Ld6/c;->a:Lq3/uh;

    iget v0, v0, Lq3/uh;->e:I

    return v0
.end method

.method public final getUrl()Lb6/a$k;
    .locals 3

    iget-object v0, p0, Ld6/c;->a:Lq3/uh;

    iget-object v0, v0, Lq3/uh;->n:Lq3/wf;

    if-eqz v0, :cond_0

    new-instance v1, Lb6/a$k;

    iget-object v2, v0, Lq3/wf;->e:Ljava/lang/String;

    iget-object v0, v0, Lq3/wf;->f:Ljava/lang/String;

    invoke-direct {v1, v2, v0}, Lb6/a$k;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final h()Lb6/a$d;
    .locals 20

    move-object/from16 v0, p0

    iget-object v1, v0, Ld6/c;->a:Lq3/uh;

    iget-object v1, v1, Lq3/uh;->q:Lq3/p8;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    return-object v2

    :cond_0
    new-instance v11, Lb6/a$d;

    iget-object v3, v1, Lq3/p8;->e:Lq3/tc;

    if-nez v3, :cond_1

    goto :goto_0

    :cond_1
    new-instance v2, Lb6/a$h;

    iget-object v13, v3, Lq3/tc;->e:Ljava/lang/String;

    iget-object v14, v3, Lq3/tc;->f:Ljava/lang/String;

    iget-object v15, v3, Lq3/tc;->g:Ljava/lang/String;

    iget-object v4, v3, Lq3/tc;->h:Ljava/lang/String;

    iget-object v5, v3, Lq3/tc;->i:Ljava/lang/String;

    iget-object v6, v3, Lq3/tc;->j:Ljava/lang/String;

    iget-object v3, v3, Lq3/tc;->k:Ljava/lang/String;

    move-object v12, v2

    move-object/from16 v16, v4

    move-object/from16 v17, v5

    move-object/from16 v18, v6

    move-object/from16 v19, v3

    invoke-direct/range {v12 .. v19}, Lb6/a$h;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    move-object v4, v2

    iget-object v5, v1, Lq3/p8;->f:Ljava/lang/String;

    iget-object v6, v1, Lq3/p8;->g:Ljava/lang/String;

    iget-object v2, v1, Lq3/p8;->h:[Lq3/ud;

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    const/4 v3, 0x0

    if-eqz v2, :cond_3

    const/4 v8, 0x0

    :goto_1
    array-length v9, v2

    if-ge v8, v9, :cond_3

    aget-object v9, v2, v8

    if-eqz v9, :cond_2

    new-instance v10, Lb6/a$i;

    iget-object v12, v9, Lq3/ud;->f:Ljava/lang/String;

    iget v9, v9, Lq3/ud;->e:I

    invoke-direct {v10, v12, v9}, Lb6/a$i;-><init>(Ljava/lang/String;I)V

    invoke-interface {v7, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_2
    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    :cond_3
    iget-object v2, v1, Lq3/p8;->i:[Lq3/ra;

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    if-eqz v2, :cond_5

    const/4 v9, 0x0

    :goto_2
    array-length v10, v2

    if-ge v9, v10, :cond_5

    aget-object v10, v2, v9

    if-eqz v10, :cond_4

    new-instance v12, Lb6/a$f;

    iget v13, v10, Lq3/ra;->e:I

    iget-object v14, v10, Lq3/ra;->f:Ljava/lang/String;

    iget-object v15, v10, Lq3/ra;->g:Ljava/lang/String;

    iget-object v10, v10, Lq3/ra;->h:Ljava/lang/String;

    invoke-direct {v12, v13, v14, v15, v10}, Lb6/a$f;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v8, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_4
    add-int/lit8 v9, v9, 0x1

    goto :goto_2

    :cond_5
    iget-object v2, v1, Lq3/p8;->j:[Ljava/lang/String;

    if-eqz v2, :cond_6

    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    goto :goto_3

    :cond_6
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    :goto_3
    move-object v9, v2

    iget-object v1, v1, Lq3/p8;->k:[Lq3/m5;

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    if-eqz v1, :cond_8

    :goto_4
    array-length v2, v1

    if-ge v3, v2, :cond_8

    aget-object v2, v1, v3

    if-eqz v2, :cond_7

    new-instance v12, Lb6/a$a;

    iget v13, v2, Lq3/m5;->e:I

    iget-object v2, v2, Lq3/m5;->f:[Ljava/lang/String;

    invoke-direct {v12, v13, v2}, Lb6/a$a;-><init>(I[Ljava/lang/String;)V

    invoke-interface {v10, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_7
    add-int/lit8 v3, v3, 0x1

    goto :goto_4

    :cond_8
    move-object v3, v11

    invoke-direct/range {v3 .. v10}, Lb6/a$d;-><init>(Lb6/a$h;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    return-object v11
.end method

.method public final i()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Ld6/c;->a:Lq3/uh;

    iget-object v0, v0, Lq3/uh;->g:Ljava/lang/String;

    return-object v0
.end method

.method public final j()[B
    .locals 1

    iget-object v0, p0, Ld6/c;->a:Lq3/uh;

    iget-object v0, v0, Lq3/uh;->s:[B

    return-object v0
.end method

.method public final k()[Landroid/graphics/Point;
    .locals 1

    iget-object v0, p0, Ld6/c;->a:Lq3/uh;

    iget-object v0, v0, Lq3/uh;->i:[Landroid/graphics/Point;

    return-object v0
.end method

.method public final l()Lb6/a$f;
    .locals 5

    iget-object v0, p0, Ld6/c;->a:Lq3/uh;

    iget-object v0, v0, Lq3/uh;->j:Lq3/ra;

    if-eqz v0, :cond_0

    new-instance v1, Lb6/a$f;

    iget v2, v0, Lq3/ra;->e:I

    iget-object v3, v0, Lq3/ra;->f:Ljava/lang/String;

    iget-object v4, v0, Lq3/ra;->g:Ljava/lang/String;

    iget-object v0, v0, Lq3/ra;->h:Ljava/lang/String;

    invoke-direct {v1, v2, v3, v4, v0}, Lb6/a$f;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final m()Lb6/a$g;
    .locals 6

    iget-object v0, p0, Ld6/c;->a:Lq3/uh;

    iget-object v0, v0, Lq3/uh;->o:Lq3/sb;

    if-eqz v0, :cond_0

    new-instance v1, Lb6/a$g;

    iget-wide v2, v0, Lq3/sb;->e:D

    iget-wide v4, v0, Lq3/sb;->f:D

    invoke-direct {v1, v2, v3, v4, v5}, Lb6/a$g;-><init>(DD)V

    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final n()Lb6/a$l;
    .locals 4

    iget-object v0, p0, Ld6/c;->a:Lq3/uh;

    iget-object v0, v0, Lq3/uh;->m:Lq3/tg;

    if-eqz v0, :cond_0

    new-instance v1, Lb6/a$l;

    iget-object v2, v0, Lq3/tg;->e:Ljava/lang/String;

    iget-object v3, v0, Lq3/tg;->f:Ljava/lang/String;

    iget v0, v0, Lq3/tg;->g:I

    invoke-direct {v1, v2, v3, v0}, Lb6/a$l;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method
