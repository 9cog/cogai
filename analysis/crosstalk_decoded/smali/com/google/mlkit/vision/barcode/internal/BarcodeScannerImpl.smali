.class public Lcom/google/mlkit/vision/barcode/internal/BarcodeScannerImpl;
.super Lcom/google/mlkit/vision/common/internal/MobileVisionBase;
.source "SourceFile"

# interfaces
.implements Lz5/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/mlkit/vision/common/internal/MobileVisionBase<",
        "Ljava/util/List<",
        "Lb6/a;",
        ">;>;",
        "Lz5/a;"
    }
.end annotation


# static fields
.field private static final q:Lz5/b;


# instance fields
.field private final l:Z

.field private final m:Lz5/b;

.field final n:Lq3/gi;

.field private o:I

.field private p:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lz5/b$a;

    invoke-direct {v0}, Lz5/b$a;-><init>()V

    invoke-virtual {v0}, Lz5/b$a;->a()Lz5/b;

    move-result-object v0

    sput-object v0, Lcom/google/mlkit/vision/barcode/internal/BarcodeScannerImpl;->q:Lz5/b;

    return-void
.end method

.method constructor <init>(Lz5/b;Lcom/google/mlkit/vision/barcode/internal/i;Ljava/util/concurrent/Executor;Lq3/rh;Lx5/i;)V
    .locals 0

    invoke-virtual {p1}, Lz5/b;->b()Lz5/d;

    const/4 p5, 0x0

    invoke-direct {p0, p2, p3}, Lcom/google/mlkit/vision/common/internal/MobileVisionBase;-><init>(Lx5/f;Ljava/util/concurrent/Executor;)V

    iput-object p1, p0, Lcom/google/mlkit/vision/barcode/internal/BarcodeScannerImpl;->m:Lz5/b;

    invoke-static {}, Lcom/google/mlkit/vision/barcode/internal/b;->f()Z

    move-result p2

    iput-boolean p2, p0, Lcom/google/mlkit/vision/barcode/internal/BarcodeScannerImpl;->l:Z

    new-instance p3, Lq3/rd;

    invoke-direct {p3}, Lq3/rd;-><init>()V

    invoke-static {p1}, Lcom/google/mlkit/vision/barcode/internal/b;->c(Lz5/b;)Lq3/bh;

    move-result-object p1

    invoke-virtual {p3, p1}, Lq3/rd;->i(Lq3/bh;)Lq3/rd;

    invoke-virtual {p3}, Lq3/rd;->j()Lq3/td;

    move-result-object p1

    new-instance p3, Lq3/fd;

    invoke-direct {p3}, Lq3/fd;-><init>()V

    if-eqz p2, :cond_0

    sget-object p2, Lq3/cd;->zzc:Lq3/cd;

    goto :goto_0

    :cond_0
    sget-object p2, Lq3/cd;->zzb:Lq3/cd;

    :goto_0
    invoke-virtual {p3, p2}, Lq3/fd;->e(Lq3/cd;)Lq3/fd;

    invoke-virtual {p3, p1}, Lq3/fd;->g(Lq3/td;)Lq3/fd;

    const/4 p1, 0x1

    invoke-static {p3, p1}, Lq3/vh;->f(Lq3/fd;I)Lq3/gh;

    move-result-object p1

    sget-object p2, Lq3/ed;->zzk:Lq3/ed;

    invoke-virtual {p4, p1, p2}, Lq3/rh;->d(Lq3/gh;Lq3/ed;)V

    iput-object p5, p0, Lcom/google/mlkit/vision/barcode/internal/BarcodeScannerImpl;->n:Lq3/gi;

    return-void
.end method

.method static bridge synthetic n()Lz5/b;
    .locals 1

    sget-object v0, Lcom/google/mlkit/vision/barcode/internal/BarcodeScannerImpl;->q:Lz5/b;

    return-object v0
.end method

.method private final p(Lw3/l;II)Lw3/l;
    .locals 1

    new-instance v0, Lcom/google/mlkit/vision/barcode/internal/d;

    invoke-direct {v0, p0, p2, p3}, Lcom/google/mlkit/vision/barcode/internal/d;-><init>(Lcom/google/mlkit/vision/barcode/internal/BarcodeScannerImpl;II)V

    invoke-virtual {p1, v0}, Lw3/l;->n(Lw3/k;)Lw3/l;

    move-result-object p1

    return-object p1
.end method


# virtual methods
.method public final a()[Ly2/c;
    .locals 3

    iget-boolean v0, p0, Lcom/google/mlkit/vision/barcode/internal/BarcodeScannerImpl;->l:Z

    if-eqz v0, :cond_0

    sget-object v0, Lx5/m;->a:[Ly2/c;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    new-array v0, v0, [Ly2/c;

    const/4 v1, 0x0

    sget-object v2, Lx5/m;->b:Ly2/c;

    aput-object v2, v0, v1

    :goto_0
    return-object v0
.end method

.method public final declared-synchronized close()V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/google/mlkit/vision/barcode/internal/BarcodeScannerImpl;->n:Lq3/gi;

    if-eqz v0, :cond_0

    iget-boolean v1, p0, Lcom/google/mlkit/vision/barcode/internal/BarcodeScannerImpl;->p:Z

    invoke-virtual {v0, v1}, Lq3/gi;->c(Z)V

    iget-object v0, p0, Lcom/google/mlkit/vision/barcode/internal/BarcodeScannerImpl;->n:Lq3/gi;

    invoke-virtual {v0}, Lq3/gi;->b()V

    :cond_0
    invoke-super {p0}, Lcom/google/mlkit/vision/common/internal/MobileVisionBase;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method final synthetic l(IILjava/util/List;)Lw3/l;
    .locals 16

    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/google/mlkit/vision/barcode/internal/BarcodeScannerImpl;->n:Lq3/gi;

    if-nez v1, :cond_0

    invoke-static/range {p3 .. p3}, Lw3/o;->d(Ljava/lang/Object;)Lw3/l;

    move-result-object v1

    return-object v1

    :cond_0
    iget v1, v0, Lcom/google/mlkit/vision/barcode/internal/BarcodeScannerImpl;->o:I

    const/4 v2, 0x1

    add-int/2addr v1, v2

    iput v1, v0, Lcom/google/mlkit/vision/barcode/internal/BarcodeScannerImpl;->o:I

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface/range {p3 .. p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lb6/a;

    invoke-virtual {v5}, Lb6/a;->h()I

    move-result v6

    const/4 v7, -0x1

    if-ne v6, v7, :cond_1

    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v4

    const/4 v6, 0x0

    :goto_1
    if-ge v6, v4, :cond_6

    invoke-interface {v3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lb6/a;

    invoke-virtual {v7}, Lb6/a;->d()[Landroid/graphics/Point;

    move-result-object v7

    if-eqz v7, :cond_4

    iget-object v8, v0, Lcom/google/mlkit/vision/barcode/internal/BarcodeScannerImpl;->n:Lq3/gi;

    iget v9, v0, Lcom/google/mlkit/vision/barcode/internal/BarcodeScannerImpl;->o:I

    invoke-static {v7}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    move/from16 v10, p1

    move/from16 v11, p2

    const/4 v12, 0x0

    const/4 v13, 0x0

    :goto_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_3

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Landroid/graphics/Point;

    iget v15, v14, Landroid/graphics/Point;->x:I

    invoke-static {v10, v15}, Ljava/lang/Math;->min(II)I

    move-result v10

    iget v15, v14, Landroid/graphics/Point;->y:I

    invoke-static {v11, v15}, Ljava/lang/Math;->min(II)I

    move-result v11

    iget v15, v14, Landroid/graphics/Point;->x:I

    invoke-static {v12, v15}, Ljava/lang/Math;->max(II)I

    move-result v12

    iget v14, v14, Landroid/graphics/Point;->y:I

    invoke-static {v13, v14}, Ljava/lang/Math;->max(II)I

    move-result v13

    goto :goto_2

    :cond_3
    int-to-float v7, v10

    const/4 v10, 0x0

    add-float/2addr v7, v10

    move/from16 v14, p1

    int-to-float v15, v14

    int-to-float v11, v11

    add-float/2addr v11, v10

    move/from16 v5, p2

    int-to-float v2, v5

    int-to-float v12, v12

    int-to-float v13, v13

    div-float/2addr v7, v15

    div-float/2addr v11, v2

    add-float/2addr v12, v10

    div-float/2addr v12, v15

    add-float/2addr v13, v10

    div-float/2addr v13, v2

    invoke-static {v7, v11, v12, v13, v10}, Lq3/hi;->f(FFFFF)Lq3/hi;

    move-result-object v2

    invoke-virtual {v8, v9, v2}, Lq3/gi;->a(ILq3/hi;)V

    goto :goto_3

    :cond_4
    move/from16 v14, p1

    move/from16 v5, p2

    :goto_3
    add-int/lit8 v6, v6, 0x1

    const/4 v2, 0x1

    goto :goto_1

    :cond_5
    iput-boolean v2, v0, Lcom/google/mlkit/vision/barcode/internal/BarcodeScannerImpl;->p:Z

    :cond_6
    iget-object v3, v0, Lcom/google/mlkit/vision/barcode/internal/BarcodeScannerImpl;->m:Lz5/b;

    invoke-virtual {v3}, Lz5/b;->d()Z

    move-result v3

    if-eq v2, v3, :cond_7

    goto :goto_4

    :cond_7
    move-object/from16 v1, p3

    :goto_4
    invoke-static {v1}, Lw3/o;->d(Ljava/lang/Object;)Lw3/l;

    move-result-object v1

    return-object v1
.end method

.method public final o(Le6/a;)Lw3/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Le6/a;",
            ")",
            "Lw3/l<",
            "Ljava/util/List<",
            "Lb6/a;",
            ">;>;"
        }
    .end annotation

    invoke-super {p0, p1}, Lcom/google/mlkit/vision/common/internal/MobileVisionBase;->c(Le6/a;)Lw3/l;

    move-result-object v0

    invoke-virtual {p1}, Le6/a;->k()I

    move-result v1

    invoke-virtual {p1}, Le6/a;->g()I

    move-result p1

    invoke-direct {p0, v0, v1, p1}, Lcom/google/mlkit/vision/barcode/internal/BarcodeScannerImpl;->p(Lw3/l;II)Lw3/l;

    move-result-object p1

    return-object p1
.end method
