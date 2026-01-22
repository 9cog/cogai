.class public Lp0/f;
.super Lp0/m;
.source "SourceFile"


# instance fields
.field private A0:Z

.field protected B0:Lo0/d;

.field C0:I

.field D0:I

.field E0:I

.field F0:I

.field G0:I

.field H0:I

.field I0:[Lp0/c;

.field J0:[Lp0/c;

.field public K0:Z

.field public L0:Z

.field public M0:Z

.field public N0:I

.field public O0:I

.field private P0:I

.field public Q0:Z

.field private R0:Z

.field private S0:Z

.field T0:I

.field x0:Lq0/b;

.field public y0:Lq0/e;

.field protected z0:Lq0/b$b;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Lp0/m;-><init>()V

    new-instance v0, Lq0/b;

    invoke-direct {v0, p0}, Lq0/b;-><init>(Lp0/f;)V

    iput-object v0, p0, Lp0/f;->x0:Lq0/b;

    new-instance v0, Lq0/e;

    invoke-direct {v0, p0}, Lq0/e;-><init>(Lp0/f;)V

    iput-object v0, p0, Lp0/f;->y0:Lq0/e;

    const/4 v0, 0x0

    iput-object v0, p0, Lp0/f;->z0:Lq0/b$b;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lp0/f;->A0:Z

    new-instance v1, Lo0/d;

    invoke-direct {v1}, Lo0/d;-><init>()V

    iput-object v1, p0, Lp0/f;->B0:Lo0/d;

    iput v0, p0, Lp0/f;->G0:I

    iput v0, p0, Lp0/f;->H0:I

    const/4 v1, 0x4

    new-array v2, v1, [Lp0/c;

    iput-object v2, p0, Lp0/f;->I0:[Lp0/c;

    new-array v1, v1, [Lp0/c;

    iput-object v1, p0, Lp0/f;->J0:[Lp0/c;

    iput-boolean v0, p0, Lp0/f;->K0:Z

    iput-boolean v0, p0, Lp0/f;->L0:Z

    iput-boolean v0, p0, Lp0/f;->M0:Z

    iput v0, p0, Lp0/f;->N0:I

    iput v0, p0, Lp0/f;->O0:I

    const/16 v1, 0x107

    iput v1, p0, Lp0/f;->P0:I

    iput-boolean v0, p0, Lp0/f;->Q0:Z

    iput-boolean v0, p0, Lp0/f;->R0:Z

    iput-boolean v0, p0, Lp0/f;->S0:Z

    iput v0, p0, Lp0/f;->T0:I

    return-void
.end method

.method private P0(Lp0/e;)V
    .locals 5

    iget v0, p0, Lp0/f;->G0:I

    add-int/lit8 v0, v0, 0x1

    iget-object v1, p0, Lp0/f;->J0:[Lp0/c;

    array-length v2, v1

    if-lt v0, v2, :cond_0

    array-length v0, v1

    mul-int/lit8 v0, v0, 0x2

    invoke-static {v1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lp0/c;

    iput-object v0, p0, Lp0/f;->J0:[Lp0/c;

    :cond_0
    iget-object v0, p0, Lp0/f;->J0:[Lp0/c;

    iget v1, p0, Lp0/f;->G0:I

    new-instance v2, Lp0/c;

    const/4 v3, 0x0

    invoke-virtual {p0}, Lp0/f;->a1()Z

    move-result v4

    invoke-direct {v2, p1, v3, v4}, Lp0/c;-><init>(Lp0/e;IZ)V

    aput-object v2, v0, v1

    iget p1, p0, Lp0/f;->G0:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lp0/f;->G0:I

    return-void
.end method

.method private Q0(Lp0/e;)V
    .locals 5

    iget v0, p0, Lp0/f;->H0:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iget-object v2, p0, Lp0/f;->I0:[Lp0/c;

    array-length v3, v2

    if-lt v0, v3, :cond_0

    array-length v0, v2

    mul-int/lit8 v0, v0, 0x2

    invoke-static {v2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lp0/c;

    iput-object v0, p0, Lp0/f;->I0:[Lp0/c;

    :cond_0
    iget-object v0, p0, Lp0/f;->I0:[Lp0/c;

    iget v2, p0, Lp0/f;->H0:I

    new-instance v3, Lp0/c;

    invoke-virtual {p0}, Lp0/f;->a1()Z

    move-result v4

    invoke-direct {v3, p1, v1, v4}, Lp0/c;-><init>(Lp0/e;IZ)V

    aput-object v3, v0, v2

    iget p1, p0, Lp0/f;->H0:I

    add-int/2addr p1, v1

    iput p1, p0, Lp0/f;->H0:I

    return-void
.end method

.method private e1()V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lp0/f;->G0:I

    iput v0, p0, Lp0/f;->H0:I

    return-void
.end method


# virtual methods
.method public I0(ZZ)V
    .locals 3

    invoke-super {p0, p1, p2}, Lp0/e;->I0(ZZ)V

    iget-object v0, p0, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    iget-object v2, p0, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp0/e;

    invoke-virtual {v2, p1, p2}, Lp0/e;->I0(ZZ)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public K0()V
    .locals 17

    move-object/from16 v1, p0

    const/4 v2, 0x0

    iput v2, v1, Lp0/e;->S:I

    iput v2, v1, Lp0/e;->T:I

    invoke-virtual/range {p0 .. p0}, Lp0/e;->P()I

    move-result v0

    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    move-result v3

    invoke-virtual/range {p0 .. p0}, Lp0/e;->v()I

    move-result v0

    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    move-result v4

    iput-boolean v2, v1, Lp0/f;->R0:Z

    iput-boolean v2, v1, Lp0/f;->S0:Z

    const/16 v0, 0x40

    invoke-virtual {v1, v0}, Lp0/f;->d1(I)Z

    move-result v0

    const/4 v5, 0x1

    if-nez v0, :cond_1

    const/16 v0, 0x80

    invoke-virtual {v1, v0}, Lp0/f;->d1(I)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    iget-object v6, v1, Lp0/f;->B0:Lo0/d;

    iput-boolean v2, v6, Lo0/d;->g:Z

    iput-boolean v2, v6, Lo0/d;->h:Z

    iget v7, v1, Lp0/f;->P0:I

    if-eqz v7, :cond_2

    if-eqz v0, :cond_2

    iput-boolean v5, v6, Lo0/d;->h:Z

    :cond_2
    iget-object v0, v1, Lp0/e;->M:[Lp0/e$b;

    aget-object v6, v0, v5

    aget-object v7, v0, v2

    iget-object v8, v1, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual/range {p0 .. p0}, Lp0/e;->y()Lp0/e$b;

    move-result-object v0

    sget-object v9, Lp0/e$b;->WRAP_CONTENT:Lp0/e$b;

    if-eq v0, v9, :cond_4

    invoke-virtual/range {p0 .. p0}, Lp0/e;->M()Lp0/e$b;

    move-result-object v0

    if-ne v0, v9, :cond_3

    goto :goto_2

    :cond_3
    const/4 v9, 0x0

    goto :goto_3

    :cond_4
    :goto_2
    const/4 v9, 0x1

    :goto_3
    invoke-direct/range {p0 .. p0}, Lp0/f;->e1()V

    iget-object v0, v1, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v10

    const/4 v0, 0x0

    :goto_4
    if-ge v0, v10, :cond_6

    iget-object v11, v1, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual {v11, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lp0/e;

    instance-of v12, v11, Lp0/m;

    if-eqz v12, :cond_5

    check-cast v11, Lp0/m;

    invoke-virtual {v11}, Lp0/m;->K0()V

    :cond_5
    add-int/lit8 v0, v0, 0x1

    goto :goto_4

    :cond_6
    const/4 v0, 0x0

    const/4 v11, 0x1

    const/4 v12, 0x0

    :goto_5
    if-eqz v11, :cond_13

    add-int/lit8 v13, v0, 0x1

    :try_start_0
    iget-object v0, v1, Lp0/f;->B0:Lo0/d;

    invoke-virtual {v0}, Lo0/d;->D()V

    invoke-direct/range {p0 .. p0}, Lp0/f;->e1()V

    iget-object v0, v1, Lp0/f;->B0:Lo0/d;

    invoke-virtual {v1, v0}, Lp0/e;->l(Lo0/d;)V

    const/4 v0, 0x0

    :goto_6
    if-ge v0, v10, :cond_7

    iget-object v14, v1, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual {v14, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lp0/e;

    iget-object v15, v1, Lp0/f;->B0:Lo0/d;

    invoke-virtual {v14, v15}, Lp0/e;->l(Lo0/d;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_6

    :cond_7
    iget-object v0, v1, Lp0/f;->B0:Lo0/d;

    invoke-virtual {v1, v0}, Lp0/f;->O0(Lo0/d;)Z

    move-result v11

    if-eqz v11, :cond_8

    iget-object v0, v1, Lp0/f;->B0:Lo0/d;

    invoke-virtual {v0}, Lo0/d;->z()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_7

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    sget-object v14, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "EXCEPTION : "

    invoke-virtual {v15, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v14, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    :cond_8
    :goto_7
    iget-object v0, v1, Lp0/f;->B0:Lo0/d;

    if-eqz v11, :cond_9

    sget-object v5, Lp0/k;->a:[Z

    invoke-virtual {v1, v0, v5}, Lp0/f;->i1(Lo0/d;[Z)V

    goto :goto_9

    :cond_9
    invoke-virtual {v1, v0}, Lp0/e;->J0(Lo0/d;)V

    const/4 v0, 0x0

    :goto_8
    if-ge v0, v10, :cond_a

    iget-object v5, v1, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp0/e;

    iget-object v11, v1, Lp0/f;->B0:Lo0/d;

    invoke-virtual {v5, v11}, Lp0/e;->J0(Lo0/d;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_8

    :cond_a
    :goto_9
    if-eqz v9, :cond_d

    const/16 v0, 0x8

    if-ge v13, v0, :cond_d

    sget-object v0, Lp0/k;->a:[Z

    const/4 v5, 0x2

    aget-boolean v0, v0, v5

    if-eqz v0, :cond_d

    const/4 v0, 0x0

    const/4 v5, 0x0

    const/4 v11, 0x0

    :goto_a
    if-ge v0, v10, :cond_b

    iget-object v14, v1, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual {v14, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lp0/e;

    iget v15, v14, Lp0/e;->S:I

    invoke-virtual {v14}, Lp0/e;->P()I

    move-result v16

    add-int v15, v15, v16

    invoke-static {v5, v15}, Ljava/lang/Math;->max(II)I

    move-result v5

    iget v15, v14, Lp0/e;->T:I

    invoke-virtual {v14}, Lp0/e;->v()I

    move-result v14

    add-int/2addr v15, v14

    invoke-static {v11, v15}, Ljava/lang/Math;->max(II)I

    move-result v11

    add-int/lit8 v0, v0, 0x1

    goto :goto_a

    :cond_b
    iget v0, v1, Lp0/e;->Z:I

    invoke-static {v0, v5}, Ljava/lang/Math;->max(II)I

    move-result v0

    iget v5, v1, Lp0/e;->a0:I

    invoke-static {v5, v11}, Ljava/lang/Math;->max(II)I

    move-result v5

    sget-object v11, Lp0/e$b;->WRAP_CONTENT:Lp0/e$b;

    if-ne v7, v11, :cond_c

    invoke-virtual/range {p0 .. p0}, Lp0/e;->P()I

    move-result v14

    if-ge v14, v0, :cond_c

    invoke-virtual {v1, v0}, Lp0/e;->E0(I)V

    iget-object v0, v1, Lp0/e;->M:[Lp0/e$b;

    aput-object v11, v0, v2

    const/4 v0, 0x1

    const/4 v12, 0x1

    goto :goto_b

    :cond_c
    const/4 v0, 0x0

    :goto_b
    if-ne v6, v11, :cond_e

    invoke-virtual/range {p0 .. p0}, Lp0/e;->v()I

    move-result v14

    if-ge v14, v5, :cond_e

    invoke-virtual {v1, v5}, Lp0/e;->h0(I)V

    iget-object v0, v1, Lp0/e;->M:[Lp0/e$b;

    const/4 v5, 0x1

    aput-object v11, v0, v5

    const/4 v0, 0x1

    const/4 v12, 0x1

    goto :goto_c

    :cond_d
    const/4 v0, 0x0

    :cond_e
    :goto_c
    iget v5, v1, Lp0/e;->Z:I

    invoke-virtual/range {p0 .. p0}, Lp0/e;->P()I

    move-result v11

    invoke-static {v5, v11}, Ljava/lang/Math;->max(II)I

    move-result v5

    invoke-virtual/range {p0 .. p0}, Lp0/e;->P()I

    move-result v11

    if-le v5, v11, :cond_f

    invoke-virtual {v1, v5}, Lp0/e;->E0(I)V

    iget-object v0, v1, Lp0/e;->M:[Lp0/e$b;

    sget-object v5, Lp0/e$b;->FIXED:Lp0/e$b;

    aput-object v5, v0, v2

    const/4 v0, 0x1

    const/4 v12, 0x1

    :cond_f
    iget v5, v1, Lp0/e;->a0:I

    invoke-virtual/range {p0 .. p0}, Lp0/e;->v()I

    move-result v11

    invoke-static {v5, v11}, Ljava/lang/Math;->max(II)I

    move-result v5

    invoke-virtual/range {p0 .. p0}, Lp0/e;->v()I

    move-result v11

    if-le v5, v11, :cond_10

    invoke-virtual {v1, v5}, Lp0/e;->h0(I)V

    iget-object v0, v1, Lp0/e;->M:[Lp0/e$b;

    sget-object v5, Lp0/e$b;->FIXED:Lp0/e$b;

    const/4 v11, 0x1

    aput-object v5, v0, v11

    const/4 v0, 0x1

    const/4 v5, 0x1

    goto :goto_d

    :cond_10
    const/4 v11, 0x1

    move v5, v12

    :goto_d
    if-nez v5, :cond_12

    iget-object v12, v1, Lp0/e;->M:[Lp0/e$b;

    aget-object v12, v12, v2

    sget-object v14, Lp0/e$b;->WRAP_CONTENT:Lp0/e$b;

    if-ne v12, v14, :cond_11

    if-lez v3, :cond_11

    invoke-virtual/range {p0 .. p0}, Lp0/e;->P()I

    move-result v12

    if-le v12, v3, :cond_11

    iput-boolean v11, v1, Lp0/f;->R0:Z

    iget-object v0, v1, Lp0/e;->M:[Lp0/e$b;

    sget-object v5, Lp0/e$b;->FIXED:Lp0/e$b;

    aput-object v5, v0, v2

    invoke-virtual {v1, v3}, Lp0/e;->E0(I)V

    const/4 v0, 0x1

    const/4 v5, 0x1

    :cond_11
    iget-object v12, v1, Lp0/e;->M:[Lp0/e$b;

    aget-object v12, v12, v11

    if-ne v12, v14, :cond_12

    if-lez v4, :cond_12

    invoke-virtual/range {p0 .. p0}, Lp0/e;->v()I

    move-result v12

    if-le v12, v4, :cond_12

    iput-boolean v11, v1, Lp0/f;->S0:Z

    iget-object v0, v1, Lp0/e;->M:[Lp0/e$b;

    sget-object v5, Lp0/e$b;->FIXED:Lp0/e$b;

    aput-object v5, v0, v11

    invoke-virtual {v1, v4}, Lp0/e;->h0(I)V

    const/4 v11, 0x1

    const/4 v12, 0x1

    goto :goto_e

    :cond_12
    move v11, v0

    move v12, v5

    :goto_e
    move v0, v13

    const/4 v5, 0x1

    goto/16 :goto_5

    :cond_13
    iput-object v8, v1, Lp0/m;->w0:Ljava/util/ArrayList;

    if-eqz v12, :cond_14

    iget-object v0, v1, Lp0/e;->M:[Lp0/e$b;

    aput-object v7, v0, v2

    const/4 v2, 0x1

    aput-object v6, v0, v2

    :cond_14
    iget-object v0, v1, Lp0/f;->B0:Lo0/d;

    invoke-virtual {v0}, Lo0/d;->v()Lo0/c;

    move-result-object v0

    invoke-virtual {v1, v0}, Lp0/m;->a0(Lo0/c;)V

    return-void
.end method

.method N0(Lp0/e;I)V
    .locals 1

    if-nez p2, :cond_0

    invoke-direct {p0, p1}, Lp0/f;->P0(Lp0/e;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-ne p2, v0, :cond_1

    invoke-direct {p0, p1}, Lp0/f;->Q0(Lp0/e;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public O0(Lo0/d;)Z
    .locals 9

    invoke-virtual {p0, p1}, Lp0/e;->f(Lo0/d;)V

    iget-object v0, p0, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    const/4 v4, 0x1

    if-ge v2, v0, :cond_1

    iget-object v5, p0, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp0/e;

    invoke-virtual {v5, v1, v1}, Lp0/e;->o0(IZ)V

    invoke-virtual {v5, v4, v1}, Lp0/e;->o0(IZ)V

    instance-of v5, v5, Lp0/a;

    if-eqz v5, :cond_0

    const/4 v3, 0x1

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    if-eqz v3, :cond_3

    const/4 v2, 0x0

    :goto_1
    if-ge v2, v0, :cond_3

    iget-object v3, p0, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp0/e;

    instance-of v5, v3, Lp0/a;

    if-eqz v5, :cond_2

    check-cast v3, Lp0/a;

    invoke-virtual {v3}, Lp0/a;->N0()V

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_3
    const/4 v2, 0x0

    :goto_2
    if-ge v2, v0, :cond_5

    iget-object v3, p0, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp0/e;

    invoke-virtual {v3}, Lp0/e;->e()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-virtual {v3, p1}, Lp0/e;->f(Lo0/d;)V

    :cond_4
    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_5
    const/4 v2, 0x0

    :goto_3
    if-ge v2, v0, :cond_b

    iget-object v3, p0, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp0/e;

    instance-of v5, v3, Lp0/f;

    if-eqz v5, :cond_9

    iget-object v5, v3, Lp0/e;->M:[Lp0/e$b;

    aget-object v6, v5, v1

    aget-object v5, v5, v4

    sget-object v7, Lp0/e$b;->WRAP_CONTENT:Lp0/e$b;

    if-ne v6, v7, :cond_6

    sget-object v8, Lp0/e$b;->FIXED:Lp0/e$b;

    invoke-virtual {v3, v8}, Lp0/e;->l0(Lp0/e$b;)V

    :cond_6
    if-ne v5, v7, :cond_7

    sget-object v8, Lp0/e$b;->FIXED:Lp0/e$b;

    invoke-virtual {v3, v8}, Lp0/e;->A0(Lp0/e$b;)V

    :cond_7
    invoke-virtual {v3, p1}, Lp0/e;->f(Lo0/d;)V

    if-ne v6, v7, :cond_8

    invoke-virtual {v3, v6}, Lp0/e;->l0(Lp0/e$b;)V

    :cond_8
    if-ne v5, v7, :cond_a

    invoke-virtual {v3, v5}, Lp0/e;->A0(Lp0/e$b;)V

    goto :goto_4

    :cond_9
    invoke-static {p0, p1, v3}, Lp0/k;->a(Lp0/f;Lo0/d;Lp0/e;)V

    invoke-virtual {v3}, Lp0/e;->e()Z

    move-result v5

    if-nez v5, :cond_a

    invoke-virtual {v3, p1}, Lp0/e;->f(Lo0/d;)V

    :cond_a
    :goto_4
    add-int/lit8 v2, v2, 0x1

    goto :goto_3

    :cond_b
    iget v0, p0, Lp0/f;->G0:I

    if-lez v0, :cond_c

    invoke-static {p0, p1, v1}, Lp0/b;->a(Lp0/f;Lo0/d;I)V

    :cond_c
    iget v0, p0, Lp0/f;->H0:I

    if-lez v0, :cond_d

    invoke-static {p0, p1, v4}, Lp0/b;->a(Lp0/f;Lo0/d;I)V

    :cond_d
    return v4
.end method

.method public R0(Z)Z
    .locals 1

    iget-object v0, p0, Lp0/f;->y0:Lq0/e;

    invoke-virtual {v0, p1}, Lq0/e;->f(Z)Z

    move-result p1

    return p1
.end method

.method public S0(Z)Z
    .locals 1

    iget-object v0, p0, Lp0/f;->y0:Lq0/e;

    invoke-virtual {v0, p1}, Lq0/e;->g(Z)Z

    move-result p1

    return p1
.end method

.method public T0(ZI)Z
    .locals 1

    iget-object v0, p0, Lp0/f;->y0:Lq0/e;

    invoke-virtual {v0, p1, p2}, Lq0/e;->h(ZI)Z

    move-result p1

    return p1
.end method

.method public U0()Lq0/b$b;
    .locals 1

    iget-object v0, p0, Lp0/f;->z0:Lq0/b$b;

    return-object v0
.end method

.method public V0()I
    .locals 1

    iget v0, p0, Lp0/f;->P0:I

    return v0
.end method

.method public W0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public X0()V
    .locals 1

    iget-object v0, p0, Lp0/f;->y0:Lq0/e;

    invoke-virtual {v0}, Lq0/e;->j()V

    return-void
.end method

.method public Y()V
    .locals 1

    iget-object v0, p0, Lp0/f;->B0:Lo0/d;

    invoke-virtual {v0}, Lo0/d;->D()V

    const/4 v0, 0x0

    iput v0, p0, Lp0/f;->C0:I

    iput v0, p0, Lp0/f;->E0:I

    iput v0, p0, Lp0/f;->D0:I

    iput v0, p0, Lp0/f;->F0:I

    iput-boolean v0, p0, Lp0/f;->Q0:Z

    invoke-super {p0}, Lp0/m;->Y()V

    return-void
.end method

.method public Y0()V
    .locals 1

    iget-object v0, p0, Lp0/f;->y0:Lq0/e;

    invoke-virtual {v0}, Lq0/e;->k()V

    return-void
.end method

.method public Z0()Z
    .locals 1

    iget-boolean v0, p0, Lp0/f;->S0:Z

    return v0
.end method

.method public a1()Z
    .locals 1

    iget-boolean v0, p0, Lp0/f;->A0:Z

    return v0
.end method

.method public b1()Z
    .locals 1

    iget-boolean v0, p0, Lp0/f;->R0:Z

    return v0
.end method

.method public c1(IIIIIIIII)J
    .locals 12

    move-object v11, p0

    move/from16 v3, p8

    iput v3, v11, Lp0/f;->C0:I

    move/from16 v4, p9

    iput v4, v11, Lp0/f;->D0:I

    iget-object v0, v11, Lp0/f;->x0:Lq0/b;

    move-object v1, p0

    move v2, p1

    move v5, p2

    move v6, p3

    move/from16 v7, p4

    move/from16 v8, p5

    move/from16 v9, p6

    move/from16 v10, p7

    invoke-virtual/range {v0 .. v10}, Lq0/b;->d(Lp0/f;IIIIIIIII)J

    move-result-wide v0

    return-wide v0
.end method

.method public d1(I)Z
    .locals 1

    iget v0, p0, Lp0/f;->P0:I

    and-int/2addr v0, p1

    if-ne v0, p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public f1(Lq0/b$b;)V
    .locals 1

    iput-object p1, p0, Lp0/f;->z0:Lq0/b$b;

    iget-object v0, p0, Lp0/f;->y0:Lq0/e;

    invoke-virtual {v0, p1}, Lq0/e;->n(Lq0/b$b;)V

    return-void
.end method

.method public g1(I)V
    .locals 1

    iput p1, p0, Lp0/f;->P0:I

    const/16 v0, 0x100

    invoke-static {p1, v0}, Lp0/k;->b(II)Z

    move-result p1

    sput-boolean p1, Lo0/d;->r:Z

    return-void
.end method

.method public h1(Z)V
    .locals 0

    iput-boolean p1, p0, Lp0/f;->A0:Z

    return-void
.end method

.method public i1(Lo0/d;[Z)V
    .locals 2

    const/4 v0, 0x2

    const/4 v1, 0x0

    aput-boolean v1, p2, v0

    invoke-virtual {p0, p1}, Lp0/e;->J0(Lo0/d;)V

    iget-object p2, p0, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    :goto_0
    if-ge v1, p2, :cond_0

    iget-object v0, p0, Lp0/m;->w0:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp0/e;

    invoke-virtual {v0, p1}, Lp0/e;->J0(Lo0/d;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public j1()V
    .locals 1

    iget-object v0, p0, Lp0/f;->x0:Lq0/b;

    invoke-virtual {v0, p0}, Lq0/b;->e(Lp0/f;)V

    return-void
.end method
