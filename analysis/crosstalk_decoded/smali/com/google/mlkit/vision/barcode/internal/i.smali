.class public final Lcom/google/mlkit/vision/barcode/internal/i;
.super Lx5/f;
.source "SourceFile"


# static fields
.field private static final j:Lf6/d;

.field static k:Z


# instance fields
.field private final d:Lz5/b;

.field private final e:Lcom/google/mlkit/vision/barcode/internal/j;

.field private final f:Lq3/rh;

.field private final g:Lq3/th;

.field private final h:Lf6/a;

.field private i:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    invoke-static {}, Lf6/d;->b()Lf6/d;

    move-result-object v0

    sput-object v0, Lcom/google/mlkit/vision/barcode/internal/i;->j:Lf6/d;

    const/4 v0, 0x1

    sput-boolean v0, Lcom/google/mlkit/vision/barcode/internal/i;->k:Z

    return-void
.end method

.method public constructor <init>(Lx5/i;Lz5/b;Lcom/google/mlkit/vision/barcode/internal/j;Lq3/rh;)V
    .locals 1

    invoke-direct {p0}, Lx5/f;-><init>()V

    new-instance v0, Lf6/a;

    invoke-direct {v0}, Lf6/a;-><init>()V

    iput-object v0, p0, Lcom/google/mlkit/vision/barcode/internal/i;->h:Lf6/a;

    const-string v0, "MlKitContext can not be null"

    invoke-static {p1, v0}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "BarcodeScannerOptions can not be null"

    invoke-static {p2, v0}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p2, p0, Lcom/google/mlkit/vision/barcode/internal/i;->d:Lz5/b;

    iput-object p3, p0, Lcom/google/mlkit/vision/barcode/internal/i;->e:Lcom/google/mlkit/vision/barcode/internal/j;

    iput-object p4, p0, Lcom/google/mlkit/vision/barcode/internal/i;->f:Lq3/rh;

    invoke-virtual {p1}, Lx5/i;->b()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lq3/th;->a(Landroid/content/Context;)Lq3/th;

    move-result-object p1

    iput-object p1, p0, Lcom/google/mlkit/vision/barcode/internal/i;->g:Lq3/th;

    return-void
.end method

.method private final m(Lq3/dd;JLe6/a;Ljava/util/List;)V
    .locals 27

    move-object/from16 v8, p0

    new-instance v9, Lq3/h1;

    invoke-direct {v9}, Lq3/h1;-><init>()V

    new-instance v10, Lq3/h1;

    invoke-direct {v10}, Lq3/h1;-><init>()V

    if-eqz p5, :cond_0

    invoke-interface/range {p5 .. p5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb6/a;

    invoke-virtual {v1}, Lb6/a;->h()I

    move-result v2

    invoke-static {v2}, Lcom/google/mlkit/vision/barcode/internal/b;->a(I)Lq3/pd;

    move-result-object v2

    invoke-virtual {v9, v2}, Lq3/h1;->e(Ljava/lang/Object;)Lq3/h1;

    invoke-virtual {v1}, Lb6/a;->o()I

    move-result v1

    invoke-static {v1}, Lcom/google/mlkit/vision/barcode/internal/b;->b(I)Lq3/qd;

    move-result-object v1

    invoke-virtual {v10, v1}, Lq3/h1;->e(Ljava/lang/Object;)Lq3/h1;

    goto :goto_0

    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    sub-long v18, v0, p2

    new-instance v11, Lcom/google/mlkit/vision/barcode/internal/g;

    move-object v0, v11

    move-object/from16 v1, p0

    move-wide/from16 v2, v18

    move-object/from16 v4, p1

    move-object v5, v9

    move-object v6, v10

    move-object/from16 v7, p4

    invoke-direct/range {v0 .. v7}, Lcom/google/mlkit/vision/barcode/internal/g;-><init>(Lcom/google/mlkit/vision/barcode/internal/i;JLq3/dd;Lq3/h1;Lq3/h1;Le6/a;)V

    iget-object v0, v8, Lcom/google/mlkit/vision/barcode/internal/i;->f:Lq3/rh;

    sget-object v1, Lq3/ed;->zzj:Lq3/ed;

    invoke-virtual {v0, v11, v1}, Lq3/rh;->f(Lq3/qh;Lq3/ed;)V

    new-instance v0, Lq3/e3;

    invoke-direct {v0}, Lq3/e3;-><init>()V

    move-object/from16 v1, p1

    invoke-virtual {v0, v1}, Lq3/e3;->e(Lq3/dd;)Lq3/e3;

    sget-boolean v2, Lcom/google/mlkit/vision/barcode/internal/i;->k:Z

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v0, v2}, Lq3/e3;->f(Ljava/lang/Boolean;)Lq3/e3;

    iget-object v2, v8, Lcom/google/mlkit/vision/barcode/internal/i;->d:Lz5/b;

    invoke-static {v2}, Lcom/google/mlkit/vision/barcode/internal/b;->c(Lz5/b;)Lq3/bh;

    move-result-object v2

    invoke-virtual {v0, v2}, Lq3/e3;->g(Lq3/bh;)Lq3/e3;

    invoke-virtual {v9}, Lq3/h1;->g()Lq3/k1;

    move-result-object v2

    invoke-virtual {v0, v2}, Lq3/e3;->c(Lq3/k1;)Lq3/e3;

    invoke-virtual {v10}, Lq3/h1;->g()Lq3/k1;

    move-result-object v2

    invoke-virtual {v0, v2}, Lq3/e3;->d(Lq3/k1;)Lq3/e3;

    invoke-virtual {v0}, Lq3/e3;->h()Lq3/g3;

    move-result-object v14

    new-instance v0, Lcom/google/mlkit/vision/barcode/internal/h;

    invoke-direct {v0, v8}, Lcom/google/mlkit/vision/barcode/internal/h;-><init>(Lcom/google/mlkit/vision/barcode/internal/i;)V

    iget-object v12, v8, Lcom/google/mlkit/vision/barcode/internal/i;->f:Lq3/rh;

    sget-object v13, Lq3/ed;->zzbe:Lq3/ed;

    invoke-static {}, Lx5/g;->d()Ljava/util/concurrent/Executor;

    move-result-object v2

    new-instance v3, Lq3/oh;

    move-object v11, v3

    move-wide/from16 v15, v18

    move-object/from16 v17, v0

    invoke-direct/range {v11 .. v17}, Lq3/oh;-><init>(Lq3/rh;Lq3/ed;Ljava/lang/Object;JLcom/google/mlkit/vision/barcode/internal/h;)V

    invoke-interface {v2, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v25

    const/4 v0, 0x1

    iget-boolean v2, v8, Lcom/google/mlkit/vision/barcode/internal/i;->i:Z

    sub-long v23, v25, v18

    iget-object v3, v8, Lcom/google/mlkit/vision/barcode/internal/i;->g:Lq3/th;

    if-eq v0, v2, :cond_1

    const/16 v0, 0x5eed

    const/16 v21, 0x5eed

    goto :goto_1

    :cond_1
    const/16 v0, 0x5eee

    const/16 v21, 0x5eee

    :goto_1
    invoke-virtual/range {p1 .. p1}, Lq3/dd;->zza()I

    move-result v22

    move-object/from16 v20, v3

    invoke-virtual/range {v20 .. v26}, Lq3/th;->c(IIJJ)V

    return-void
.end method


# virtual methods
.method public final declared-synchronized b()V
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/google/mlkit/vision/barcode/internal/i;->e:Lcom/google/mlkit/vision/barcode/internal/j;

    invoke-interface {v0}, Lcom/google/mlkit/vision/barcode/internal/j;->a()Z

    move-result v0

    iput-boolean v0, p0, Lcom/google/mlkit/vision/barcode/internal/i;->i:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized d()V
    .locals 4

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/google/mlkit/vision/barcode/internal/i;->e:Lcom/google/mlkit/vision/barcode/internal/j;

    invoke-interface {v0}, Lcom/google/mlkit/vision/barcode/internal/j;->zzb()V

    const/4 v0, 0x1

    sput-boolean v0, Lcom/google/mlkit/vision/barcode/internal/i;->k:Z

    iget-object v0, p0, Lcom/google/mlkit/vision/barcode/internal/i;->f:Lq3/rh;

    new-instance v1, Lq3/fd;

    invoke-direct {v1}, Lq3/fd;-><init>()V

    iget-boolean v2, p0, Lcom/google/mlkit/vision/barcode/internal/i;->i:Z

    if-eqz v2, :cond_0

    sget-object v2, Lq3/cd;->zzc:Lq3/cd;

    goto :goto_0

    :cond_0
    sget-object v2, Lq3/cd;->zzb:Lq3/cd;

    :goto_0
    invoke-virtual {v1, v2}, Lq3/fd;->e(Lq3/cd;)Lq3/fd;

    new-instance v2, Lq3/rd;

    invoke-direct {v2}, Lq3/rd;-><init>()V

    iget-object v3, p0, Lcom/google/mlkit/vision/barcode/internal/i;->d:Lz5/b;

    invoke-static {v3}, Lcom/google/mlkit/vision/barcode/internal/b;->c(Lz5/b;)Lq3/bh;

    move-result-object v3

    invoke-virtual {v2, v3}, Lq3/rd;->i(Lq3/bh;)Lq3/rd;

    invoke-virtual {v2}, Lq3/rd;->j()Lq3/td;

    move-result-object v2

    invoke-virtual {v1, v2}, Lq3/fd;->g(Lq3/td;)Lq3/fd;

    invoke-static {v1}, Lq3/vh;->e(Lq3/fd;)Lq3/gh;

    move-result-object v1

    sget-object v2, Lq3/ed;->zzl:Lq3/ed;

    invoke-virtual {v0, v1, v2}, Lq3/rh;->d(Lq3/gh;Lq3/ed;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final bridge synthetic i(Lx5/h;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Le6/a;

    invoke-virtual {p0, p1}, Lcom/google/mlkit/vision/barcode/internal/i;->l(Le6/a;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method final synthetic j(JLq3/dd;Lq3/h1;Lq3/h1;Le6/a;)Lq3/gh;
    .locals 2

    new-instance v0, Lq3/rd;

    invoke-direct {v0}, Lq3/rd;-><init>()V

    new-instance v1, Lq3/pc;

    invoke-direct {v1}, Lq3/pc;-><init>()V

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    invoke-virtual {v1, p1}, Lq3/pc;->c(Ljava/lang/Long;)Lq3/pc;

    invoke-virtual {v1, p3}, Lq3/pc;->d(Lq3/dd;)Lq3/pc;

    sget-boolean p1, Lcom/google/mlkit/vision/barcode/internal/i;->k:Z

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {v1, p1}, Lq3/pc;->e(Ljava/lang/Boolean;)Lq3/pc;

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v1, p1}, Lq3/pc;->a(Ljava/lang/Boolean;)Lq3/pc;

    invoke-virtual {v1, p1}, Lq3/pc;->b(Ljava/lang/Boolean;)Lq3/pc;

    invoke-virtual {v1}, Lq3/pc;->f()Lq3/rc;

    move-result-object p1

    invoke-virtual {v0, p1}, Lq3/rd;->h(Lq3/rc;)Lq3/rd;

    iget-object p1, p0, Lcom/google/mlkit/vision/barcode/internal/i;->d:Lz5/b;

    invoke-static {p1}, Lcom/google/mlkit/vision/barcode/internal/b;->c(Lz5/b;)Lq3/bh;

    move-result-object p1

    invoke-virtual {v0, p1}, Lq3/rd;->i(Lq3/bh;)Lq3/rd;

    invoke-virtual {p4}, Lq3/h1;->g()Lq3/k1;

    move-result-object p1

    invoke-virtual {v0, p1}, Lq3/rd;->e(Lq3/k1;)Lq3/rd;

    invoke-virtual {p5}, Lq3/h1;->g()Lq3/k1;

    move-result-object p1

    invoke-virtual {v0, p1}, Lq3/rd;->f(Lq3/k1;)Lq3/rd;

    invoke-virtual {p6}, Le6/a;->f()I

    move-result p1

    sget-object p2, Lcom/google/mlkit/vision/barcode/internal/i;->j:Lf6/d;

    invoke-virtual {p2, p6}, Lf6/d;->c(Le6/a;)I

    move-result p2

    new-instance p3, Lq3/ic;

    invoke-direct {p3}, Lq3/ic;-><init>()V

    const/4 p4, -0x1

    if-eq p1, p4, :cond_4

    const/16 p4, 0x23

    if-eq p1, p4, :cond_3

    const p4, 0x32315659

    if-eq p1, p4, :cond_2

    const/16 p4, 0x10

    if-eq p1, p4, :cond_1

    const/16 p4, 0x11

    if-eq p1, p4, :cond_0

    sget-object p1, Lq3/jc;->zza:Lq3/jc;

    goto :goto_0

    :cond_0
    sget-object p1, Lq3/jc;->zzc:Lq3/jc;

    goto :goto_0

    :cond_1
    sget-object p1, Lq3/jc;->zzb:Lq3/jc;

    goto :goto_0

    :cond_2
    sget-object p1, Lq3/jc;->zzd:Lq3/jc;

    goto :goto_0

    :cond_3
    sget-object p1, Lq3/jc;->zze:Lq3/jc;

    goto :goto_0

    :cond_4
    sget-object p1, Lq3/jc;->zzg:Lq3/jc;

    :goto_0
    invoke-virtual {p3, p1}, Lq3/ic;->a(Lq3/jc;)Lq3/ic;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p3, p1}, Lq3/ic;->b(Ljava/lang/Integer;)Lq3/ic;

    invoke-virtual {p3}, Lq3/ic;->d()Lq3/lc;

    move-result-object p1

    invoke-virtual {v0, p1}, Lq3/rd;->g(Lq3/lc;)Lq3/rd;

    new-instance p1, Lq3/fd;

    invoke-direct {p1}, Lq3/fd;-><init>()V

    iget-boolean p2, p0, Lcom/google/mlkit/vision/barcode/internal/i;->i:Z

    if-eqz p2, :cond_5

    sget-object p2, Lq3/cd;->zzc:Lq3/cd;

    goto :goto_1

    :cond_5
    sget-object p2, Lq3/cd;->zzb:Lq3/cd;

    :goto_1
    invoke-virtual {p1, p2}, Lq3/fd;->e(Lq3/cd;)Lq3/fd;

    invoke-virtual {v0}, Lq3/rd;->j()Lq3/td;

    move-result-object p2

    invoke-virtual {p1, p2}, Lq3/fd;->g(Lq3/td;)Lq3/fd;

    invoke-static {p1}, Lq3/vh;->e(Lq3/fd;)Lq3/gh;

    move-result-object p1

    return-object p1
.end method

.method final synthetic k(Lq3/g3;ILq3/ec;)Lq3/gh;
    .locals 2

    new-instance v0, Lq3/fd;

    invoke-direct {v0}, Lq3/fd;-><init>()V

    iget-boolean v1, p0, Lcom/google/mlkit/vision/barcode/internal/i;->i:Z

    if-eqz v1, :cond_0

    sget-object v1, Lq3/cd;->zzc:Lq3/cd;

    goto :goto_0

    :cond_0
    sget-object v1, Lq3/cd;->zzb:Lq3/cd;

    :goto_0
    invoke-virtual {v0, v1}, Lq3/fd;->e(Lq3/cd;)Lq3/fd;

    new-instance v1, Lq3/d3;

    invoke-direct {v1}, Lq3/d3;-><init>()V

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {v1, p2}, Lq3/d3;->a(Ljava/lang/Integer;)Lq3/d3;

    invoke-virtual {v1, p1}, Lq3/d3;->c(Lq3/g3;)Lq3/d3;

    invoke-virtual {v1, p3}, Lq3/d3;->b(Lq3/ec;)Lq3/d3;

    invoke-virtual {v1}, Lq3/d3;->e()Lq3/i3;

    move-result-object p1

    invoke-virtual {v0, p1}, Lq3/fd;->d(Lq3/i3;)Lq3/fd;

    invoke-static {v0}, Lq3/vh;->e(Lq3/fd;)Lq3/gh;

    move-result-object p1

    return-object p1
.end method

.method public final declared-synchronized l(Le6/a;)Ljava/util/List;
    .locals 9

    monitor-enter p0

    :try_start_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v6

    iget-object v0, p0, Lcom/google/mlkit/vision/barcode/internal/i;->h:Lf6/a;

    invoke-virtual {v0, p1}, Lf6/a;->a(Le6/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v0, p0, Lcom/google/mlkit/vision/barcode/internal/i;->e:Lcom/google/mlkit/vision/barcode/internal/j;

    invoke-interface {v0, p1}, Lcom/google/mlkit/vision/barcode/internal/j;->b(Le6/a;)Ljava/util/List;

    move-result-object v8

    sget-object v1, Lq3/dd;->zza:Lq3/dd;

    move-object v0, p0

    move-wide v2, v6

    move-object v4, p1

    move-object v5, v8

    invoke-direct/range {v0 .. v5}, Lcom/google/mlkit/vision/barcode/internal/i;->m(Lq3/dd;JLe6/a;Ljava/util/List;)V

    const/4 v0, 0x0

    sput-boolean v0, Lcom/google/mlkit/vision/barcode/internal/i;->k:Z
    :try_end_1
    .catch Lt5/a; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-object v8

    :catch_0
    move-exception v0

    move-object v8, v0

    :try_start_2
    invoke-virtual {v8}, Lt5/a;->a()I

    move-result v0

    const/16 v1, 0xe

    if-ne v0, v1, :cond_0

    sget-object v0, Lq3/dd;->zzk:Lq3/dd;

    goto :goto_0

    :cond_0
    sget-object v0, Lq3/dd;->zzX:Lq3/dd;

    :goto_0
    move-object v1, v0

    const/4 v5, 0x0

    move-object v0, p0

    move-wide v2, v6

    move-object v4, p1

    invoke-direct/range {v0 .. v5}, Lcom/google/mlkit/vision/barcode/internal/i;->m(Lq3/dd;JLe6/a;Ljava/util/List;)V

    throw v8
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method
