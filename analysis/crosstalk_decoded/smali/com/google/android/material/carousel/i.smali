.class public final Lcom/google/android/material/carousel/i;
.super Lcom/google/android/material/carousel/d;
.source "SourceFile"


# static fields
.field private static final b:[I

.field private static final c:[I


# instance fields
.field private a:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/4 v0, 0x1

    new-array v1, v0, [I

    const/4 v2, 0x0

    aput v0, v1, v2

    sput-object v1, Lcom/google/android/material/carousel/i;->b:[I

    const/4 v0, 0x2

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, Lcom/google/android/material/carousel/i;->c:[I

    return-void

    nop

    :array_0
    .array-data 4
        0x1
        0x0
    .end array-data
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/android/material/carousel/d;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lcom/google/android/material/carousel/i;->a:I

    return-void
.end method


# virtual methods
.method d(Lcom/google/android/material/carousel/b;Landroid/view/View;)Lcom/google/android/material/carousel/f;
    .locals 20

    move-object/from16 v0, p0

    invoke-interface/range {p1 .. p1}, Lcom/google/android/material/carousel/b;->b()I

    move-result v1

    int-to-float v1, v1

    invoke-interface/range {p1 .. p1}, Lcom/google/android/material/carousel/b;->f()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface/range {p1 .. p1}, Lcom/google/android/material/carousel/b;->a()I

    move-result v1

    int-to-float v1, v1

    :cond_0
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v2

    check-cast v2, Landroidx/recyclerview/widget/RecyclerView$p;

    iget v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget v4, v2, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    add-int/2addr v3, v4

    int-to-float v3, v3

    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getMeasuredHeight()I

    move-result v4

    int-to-float v4, v4

    invoke-interface/range {p1 .. p1}, Lcom/google/android/material/carousel/b;->f()Z

    move-result v5

    if-eqz v5, :cond_1

    iget v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iget v2, v2, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    add-int/2addr v3, v2

    int-to-float v3, v3

    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getMeasuredWidth()I

    move-result v2

    int-to-float v4, v2

    :cond_1
    move v11, v3

    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, Lcom/google/android/material/carousel/e;->h(Landroid/content/Context;)F

    move-result v2

    add-float v12, v2, v11

    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, Lcom/google/android/material/carousel/e;->g(Landroid/content/Context;)F

    move-result v2

    add-float v13, v2, v11

    add-float v2, v4, v11

    invoke-static {v2, v1}, Ljava/lang/Math;->min(FF)F

    move-result v14

    const/high16 v2, 0x40400000    # 3.0f

    div-float/2addr v4, v2

    add-float/2addr v4, v11

    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, Lcom/google/android/material/carousel/e;->h(Landroid/content/Context;)F

    move-result v2

    add-float/2addr v2, v11

    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3}, Lcom/google/android/material/carousel/e;->g(Landroid/content/Context;)F

    move-result v3

    add-float/2addr v3, v11

    invoke-static {v4, v2, v3}, Lu0/a;->b(FFF)F

    move-result v15

    add-float v2, v14, v15

    const/high16 v3, 0x40000000    # 2.0f

    div-float v16, v2, v3

    sget-object v2, Lcom/google/android/material/carousel/i;->b:[I

    mul-float v3, v3, v12

    const/16 v17, 0x0

    const/4 v10, 0x1

    cmpg-float v3, v1, v3

    if-gez v3, :cond_2

    new-array v2, v10, [I

    aput v17, v2, v17

    :cond_2
    sget-object v3, Lcom/google/android/material/carousel/i;->c:[I

    invoke-interface/range {p1 .. p1}, Lcom/google/android/material/carousel/b;->d()I

    move-result v4

    if-ne v4, v10, :cond_3

    invoke-static {v2}, Lcom/google/android/material/carousel/d;->a([I)[I

    move-result-object v2

    invoke-static {v3}, Lcom/google/android/material/carousel/d;->a([I)[I

    move-result-object v3

    :cond_3
    move-object v6, v2

    move-object v8, v3

    invoke-static {v8}, Lcom/google/android/material/carousel/e;->i([I)I

    move-result v2

    int-to-float v2, v2

    mul-float v2, v2, v16

    sub-float v2, v1, v2

    invoke-static {v6}, Lcom/google/android/material/carousel/e;->i([I)I

    move-result v3

    int-to-float v3, v3

    mul-float v3, v3, v13

    sub-float/2addr v2, v3

    const-wide/high16 v3, 0x3ff0000000000000L    # 1.0

    div-float/2addr v2, v14

    move/from16 v18, v11

    float-to-double v10, v2

    invoke-static {v10, v11}, Ljava/lang/Math;->floor(D)D

    move-result-wide v9

    invoke-static {v3, v4, v9, v10}, Ljava/lang/Math;->max(DD)D

    move-result-wide v2

    double-to-int v2, v2

    div-float v3, v1, v14

    float-to-double v3, v3

    invoke-static {v3, v4}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v3

    double-to-int v3, v3

    sub-int v2, v3, v2

    const/4 v10, 0x1

    add-int/2addr v2, v10

    new-array v11, v2, [I

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v2, :cond_4

    sub-int v5, v3, v4

    aput v5, v11, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_4
    move v2, v1

    move v3, v15

    move v4, v12

    move v5, v13

    move/from16 v7, v16

    move v9, v14

    move/from16 v19, v14

    const/4 v14, 0x1

    move-object v10, v11

    invoke-static/range {v2 .. v10}, Lcom/google/android/material/carousel/a;->c(FFFF[IF[IF[I)Lcom/google/android/material/carousel/a;

    move-result-object v2

    invoke-virtual {v2}, Lcom/google/android/material/carousel/a;->e()I

    move-result v3

    iput v3, v0, Lcom/google/android/material/carousel/i;->a:I

    invoke-interface/range {p1 .. p1}, Lcom/google/android/material/carousel/b;->e()I

    move-result v3

    invoke-virtual {v0, v2, v3}, Lcom/google/android/material/carousel/i;->f(Lcom/google/android/material/carousel/a;I)Z

    move-result v3

    if-eqz v3, :cond_5

    new-array v6, v14, [I

    iget v3, v2, Lcom/google/android/material/carousel/a;->c:I

    aput v3, v6, v17

    new-array v8, v14, [I

    iget v3, v2, Lcom/google/android/material/carousel/a;->d:I

    aput v3, v8, v17

    new-array v10, v14, [I

    iget v2, v2, Lcom/google/android/material/carousel/a;->g:I

    aput v2, v10, v17

    move v2, v1

    move v3, v15

    move v4, v12

    move v5, v13

    move/from16 v7, v16

    move/from16 v9, v19

    invoke-static/range {v2 .. v10}, Lcom/google/android/material/carousel/a;->c(FFFF[IF[IF[I)Lcom/google/android/material/carousel/a;

    move-result-object v2

    :cond_5
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-interface/range {p1 .. p1}, Lcom/google/android/material/carousel/b;->d()I

    move-result v4

    move/from16 v5, v18

    invoke-static {v3, v5, v1, v2, v4}, Lcom/google/android/material/carousel/e;->d(Landroid/content/Context;FFLcom/google/android/material/carousel/a;I)Lcom/google/android/material/carousel/f;

    move-result-object v1

    return-object v1
.end method

.method e(Lcom/google/android/material/carousel/b;I)Z
    .locals 2

    iget v0, p0, Lcom/google/android/material/carousel/i;->a:I

    if-ge p2, v0, :cond_0

    invoke-interface {p1}, Lcom/google/android/material/carousel/b;->e()I

    move-result v0

    iget v1, p0, Lcom/google/android/material/carousel/i;->a:I

    if-ge v0, v1, :cond_1

    :cond_0
    iget v0, p0, Lcom/google/android/material/carousel/i;->a:I

    if-lt p2, v0, :cond_2

    invoke-interface {p1}, Lcom/google/android/material/carousel/b;->e()I

    move-result p1

    iget p2, p0, Lcom/google/android/material/carousel/i;->a:I

    if-ge p1, p2, :cond_2

    :cond_1
    const/4 p1, 0x1

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method f(Lcom/google/android/material/carousel/a;I)Z
    .locals 3

    invoke-virtual {p1}, Lcom/google/android/material/carousel/a;->e()I

    move-result v0

    sub-int/2addr v0, p2

    const/4 p2, 0x1

    if-lez v0, :cond_1

    iget v1, p1, Lcom/google/android/material/carousel/a;->c:I

    if-gtz v1, :cond_0

    iget v1, p1, Lcom/google/android/material/carousel/a;->d:I

    if-le v1, p2, :cond_1

    :cond_0
    const/4 v1, 0x1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    if-lez v0, :cond_4

    iget v2, p1, Lcom/google/android/material/carousel/a;->c:I

    if-lez v2, :cond_2

    add-int/lit8 v2, v2, -0x1

    iput v2, p1, Lcom/google/android/material/carousel/a;->c:I

    goto :goto_1

    :cond_2
    iget v2, p1, Lcom/google/android/material/carousel/a;->d:I

    if-le v2, p2, :cond_3

    add-int/lit8 v2, v2, -0x1

    iput v2, p1, Lcom/google/android/material/carousel/a;->d:I

    :cond_3
    :goto_1
    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_4
    return v1
.end method
