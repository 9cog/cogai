.class public final Lq3/rh;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static k:Lq3/k1;

.field private static final l:Lq3/m1;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ljava/lang/String;

.field private final c:Lq3/hh;

.field private final d:Lx5/n;

.field private final e:Lw3/l;

.field private final f:Lw3/l;

.field private final g:Ljava/lang/String;

.field private final h:I

.field private final i:Ljava/util/Map;

.field private final j:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "optional-module-barcode"

    const-string v1, "com.google.android.gms.vision.barcode"

    invoke-static {v0, v1}, Lq3/m1;->c(Ljava/lang/Object;Ljava/lang/Object;)Lq3/m1;

    move-result-object v0

    sput-object v0, Lq3/rh;->l:Lq3/m1;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lx5/n;Lq3/hh;Ljava/lang/String;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lq3/rh;->i:Ljava/util/Map;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lq3/rh;->j:Ljava/util/Map;

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lq3/rh;->a:Ljava/lang/String;

    invoke-static {p1}, Lx5/c;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lq3/rh;->b:Ljava/lang/String;

    iput-object p2, p0, Lq3/rh;->d:Lx5/n;

    iput-object p3, p0, Lq3/rh;->c:Lq3/hh;

    invoke-static {}, Lq3/ei;->a()Lq3/ei;

    iput-object p4, p0, Lq3/rh;->g:Ljava/lang/String;

    invoke-static {}, Lx5/g;->a()Lx5/g;

    move-result-object p3

    new-instance v0, Lq3/lh;

    invoke-direct {v0, p0}, Lq3/lh;-><init>(Lq3/rh;)V

    invoke-virtual {p3, v0}, Lx5/g;->b(Ljava/util/concurrent/Callable;)Lw3/l;

    move-result-object p3

    iput-object p3, p0, Lq3/rh;->e:Lw3/l;

    invoke-static {}, Lx5/g;->a()Lx5/g;

    move-result-object p3

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lq3/mh;

    invoke-direct {v0, p2}, Lq3/mh;-><init>(Lx5/n;)V

    invoke-virtual {p3, v0}, Lx5/g;->b(Ljava/util/concurrent/Callable;)Lw3/l;

    move-result-object p2

    iput-object p2, p0, Lq3/rh;->f:Lw3/l;

    sget-object p2, Lq3/rh;->l:Lq3/m1;

    invoke-virtual {p2, p4}, Lq3/m1;->containsKey(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_0

    invoke-virtual {p2, p4}, Lq3/m1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-static {p1, p2}, Lcom/google/android/gms/dynamite/DynamiteModule;->b(Landroid/content/Context;Ljava/lang/String;)I

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, -0x1

    :goto_0
    iput p1, p0, Lq3/rh;->h:I

    return-void
.end method

.method static a(Ljava/util/List;D)J
    .locals 4

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    int-to-double v0, v0

    const-wide/high16 v2, 0x4059000000000000L    # 100.0

    div-double/2addr p1, v2

    mul-double p1, p1, v0

    invoke-static {p1, p2}, Ljava/lang/Math;->ceil(D)D

    move-result-wide p1

    double-to-int p1, p1

    add-int/lit8 p1, p1, -0x1

    const/4 p2, 0x0

    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    move-result p1

    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Long;

    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    move-result-wide p0

    return-wide p0
.end method

.method private static declared-synchronized i()Lq3/k1;
    .locals 5

    const-class v0, Lq3/rh;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lq3/rh;->k:Lq3/k1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    monitor-exit v0

    return-object v1

    :cond_0
    :try_start_1
    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v1

    invoke-static {v1}, Landroidx/core/os/f;->a(Landroid/content/res/Configuration;)Landroidx/core/os/j;

    move-result-object v1

    new-instance v2, Lq3/h1;

    invoke-direct {v2}, Lq3/h1;-><init>()V

    const/4 v3, 0x0

    :goto_0
    invoke-virtual {v1}, Landroidx/core/os/j;->g()I

    move-result v4

    if-ge v3, v4, :cond_1

    invoke-virtual {v1, v3}, Landroidx/core/os/j;->d(I)Ljava/util/Locale;

    move-result-object v4

    invoke-static {v4}, Lx5/c;->b(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Lq3/h1;->e(Ljava/lang/Object;)Lq3/h1;

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v2}, Lq3/h1;->g()Lq3/k1;

    move-result-object v1

    sput-object v1, Lq3/rh;->k:Lq3/k1;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method private final j()Ljava/lang/String;
    .locals 2

    iget-object v0, p0, Lq3/rh;->e:Lw3/l;

    invoke-virtual {v0}, Lw3/l;->m()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lq3/rh;->e:Lw3/l;

    invoke-virtual {v0}, Lw3/l;->j()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0

    :cond_0
    invoke-static {}, Lb3/o;->a()Lb3/o;

    move-result-object v0

    iget-object v1, p0, Lq3/rh;->g:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lb3/o;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private final k(Lq3/ed;JJ)Z
    .locals 2

    iget-object p4, p0, Lq3/rh;->i:Ljava/util/Map;

    invoke-interface {p4, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    const/4 p5, 0x1

    if-nez p4, :cond_0

    return p5

    :cond_0
    iget-object p4, p0, Lq3/rh;->i:Ljava/util/Map;

    invoke-interface {p4, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    sub-long/2addr p2, v0

    sget-object p1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v0, 0x1e

    invoke-virtual {p1, v0, v1}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v0

    cmp-long p1, p2, v0

    if-lez p1, :cond_1

    return p5

    :cond_1
    const/4 p1, 0x0

    return p1
.end method


# virtual methods
.method final synthetic b()Ljava/lang/String;
    .locals 2

    invoke-static {}, Lb3/o;->a()Lb3/o;

    move-result-object v0

    iget-object v1, p0, Lq3/rh;->g:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lb3/o;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method final synthetic c(Lq3/gh;Lq3/ed;Ljava/lang/String;)V
    .locals 2

    invoke-interface {p1, p2}, Lq3/gh;->a(Lq3/ed;)Lq3/gh;

    invoke-interface {p1}, Lq3/gh;->c()Ljava/lang/String;

    move-result-object p2

    new-instance v0, Lq3/cg;

    invoke-direct {v0}, Lq3/cg;-><init>()V

    iget-object v1, p0, Lq3/rh;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lq3/cg;->b(Ljava/lang/String;)Lq3/cg;

    iget-object v1, p0, Lq3/rh;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lq3/cg;->c(Ljava/lang/String;)Lq3/cg;

    invoke-static {}, Lq3/rh;->i()Lq3/k1;

    move-result-object v1

    invoke-virtual {v0, v1}, Lq3/cg;->h(Lq3/k1;)Lq3/cg;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lq3/cg;->g(Ljava/lang/Boolean;)Lq3/cg;

    invoke-virtual {v0, p2}, Lq3/cg;->l(Ljava/lang/String;)Lq3/cg;

    invoke-virtual {v0, p3}, Lq3/cg;->j(Ljava/lang/String;)Lq3/cg;

    iget-object p2, p0, Lq3/rh;->f:Lw3/l;

    invoke-virtual {p2}, Lw3/l;->m()Z

    move-result p2

    if-eqz p2, :cond_0

    iget-object p2, p0, Lq3/rh;->f:Lw3/l;

    invoke-virtual {p2}, Lw3/l;->j()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    goto :goto_0

    :cond_0
    iget-object p2, p0, Lq3/rh;->d:Lx5/n;

    invoke-virtual {p2}, Lx5/n;->a()Ljava/lang/String;

    move-result-object p2

    :goto_0
    invoke-virtual {v0, p2}, Lq3/cg;->i(Ljava/lang/String;)Lq3/cg;

    const/16 p2, 0xa

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {v0, p2}, Lq3/cg;->d(Ljava/lang/Integer;)Lq3/cg;

    iget p2, p0, Lq3/rh;->h:I

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {v0, p2}, Lq3/cg;->k(Ljava/lang/Integer;)Lq3/cg;

    invoke-interface {p1, v0}, Lq3/gh;->b(Lq3/cg;)Lq3/gh;

    iget-object p2, p0, Lq3/rh;->c:Lq3/hh;

    invoke-interface {p2, p1}, Lq3/hh;->a(Lq3/gh;)V

    return-void
.end method

.method public final d(Lq3/gh;Lq3/ed;)V
    .locals 1

    invoke-direct {p0}, Lq3/rh;->j()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, p1, p2, v0}, Lq3/rh;->e(Lq3/gh;Lq3/ed;Ljava/lang/String;)V

    return-void
.end method

.method public final e(Lq3/gh;Lq3/ed;Ljava/lang/String;)V
    .locals 2

    invoke-static {}, Lx5/g;->d()Ljava/util/concurrent/Executor;

    move-result-object v0

    new-instance v1, Lq3/nh;

    invoke-direct {v1, p0, p1, p2, p3}, Lq3/nh;-><init>(Lq3/rh;Lq3/gh;Lq3/ed;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final f(Lq3/qh;Lq3/ed;)V
    .locals 8

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v6

    const-wide/16 v4, 0x1e

    move-object v0, p0

    move-object v1, p2

    move-wide v2, v6

    invoke-direct/range {v0 .. v5}, Lq3/rh;->k(Lq3/ed;JJ)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lq3/rh;->i:Ljava/util/Map;

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-interface {v0, p2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {p1}, Lq3/qh;->zza()Lq3/gh;

    move-result-object p1

    invoke-direct {p0}, Lq3/rh;->j()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, p1, p2, v0}, Lq3/rh;->e(Lq3/gh;Lq3/ed;Ljava/lang/String;)V

    return-void
.end method

.method final synthetic g(Lq3/ed;Lcom/google/mlkit/vision/barcode/internal/h;)V
    .locals 10

    iget-object v0, p0, Lq3/rh;->j:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq3/p1;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Lq3/w1;->c()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    new-instance v3, Ljava/util/ArrayList;

    invoke-interface {v0, v2}, Lq3/p1;->b(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-static {v3}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    new-instance v4, Lq3/cc;

    invoke-direct {v4}, Lq3/cc;-><init>()V

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    const-wide/16 v6, 0x0

    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_0

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Long;

    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    move-result-wide v8

    add-long/2addr v6, v8

    goto :goto_1

    :cond_0
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    int-to-long v8, v5

    div-long/2addr v6, v8

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v4, v5}, Lq3/cc;->a(Ljava/lang/Long;)Lq3/cc;

    const-wide/high16 v5, 0x4059000000000000L    # 100.0

    invoke-static {v3, v5, v6}, Lq3/rh;->a(Ljava/util/List;D)J

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v4, v5}, Lq3/cc;->c(Ljava/lang/Long;)Lq3/cc;

    const-wide v5, 0x4052c00000000000L    # 75.0

    invoke-static {v3, v5, v6}, Lq3/rh;->a(Ljava/util/List;D)J

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v4, v5}, Lq3/cc;->f(Ljava/lang/Long;)Lq3/cc;

    const-wide/high16 v5, 0x4049000000000000L    # 50.0

    invoke-static {v3, v5, v6}, Lq3/rh;->a(Ljava/util/List;D)J

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v4, v5}, Lq3/cc;->d(Ljava/lang/Long;)Lq3/cc;

    const-wide/high16 v5, 0x4039000000000000L    # 25.0

    invoke-static {v3, v5, v6}, Lq3/rh;->a(Ljava/util/List;D)J

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v4, v5}, Lq3/cc;->b(Ljava/lang/Long;)Lq3/cc;

    const-wide/16 v5, 0x0

    invoke-static {v3, v5, v6}, Lq3/rh;->a(Ljava/util/List;D)J

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v4, v5}, Lq3/cc;->e(Ljava/lang/Long;)Lq3/cc;

    invoke-virtual {v4}, Lq3/cc;->g()Lq3/ec;

    move-result-object v4

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    invoke-virtual {p2, v2, v3, v4}, Lcom/google/mlkit/vision/barcode/internal/h;->a(Ljava/lang/Object;ILq3/ec;)Lq3/gh;

    move-result-object v2

    invoke-direct {p0}, Lq3/rh;->j()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v2, p1, v3}, Lq3/rh;->e(Lq3/gh;Lq3/ed;Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_1
    iget-object p2, p0, Lq3/rh;->j:Ljava/util/Map;

    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    return-void
.end method

.method final synthetic h(Lq3/ed;Ljava/lang/Object;JLcom/google/mlkit/vision/barcode/internal/h;)V
    .locals 7

    iget-object v0, p0, Lq3/rh;->j:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lq3/rh;->j:Ljava/util/Map;

    invoke-static {}, Lq3/n0;->p()Lq3/n0;

    move-result-object v1

    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    iget-object v0, p0, Lq3/rh;->j:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq3/p1;

    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p3

    invoke-interface {v0, p2, p3}, Lq3/w1;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide p2

    const-wide/16 v5, 0x1e

    move-object v1, p0

    move-object v2, p1

    move-wide v3, p2

    invoke-direct/range {v1 .. v6}, Lq3/rh;->k(Lq3/ed;JJ)Z

    move-result p4

    if-nez p4, :cond_1

    return-void

    :cond_1
    iget-object p4, p0, Lq3/rh;->i:Ljava/util/Map;

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    invoke-interface {p4, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lx5/g;->d()Ljava/util/concurrent/Executor;

    move-result-object p2

    new-instance p3, Lq3/ph;

    invoke-direct {p3, p0, p1, p5}, Lq3/ph;-><init>(Lq3/rh;Lq3/ed;Lcom/google/mlkit/vision/barcode/internal/h;)V

    invoke-interface {p2, p3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
