.class public final Landroidx/camera/lifecycle/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final h:Landroidx/camera/lifecycle/e;


# instance fields
.field private final a:Ljava/lang/Object;

.field private b:Lx/x$b;

.field private c:Lb5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb5/a<",
            "Lx/w;",
            ">;"
        }
    .end annotation
.end field

.field private d:Lb5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb5/a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Landroidx/camera/lifecycle/LifecycleCameraRepository;

.field private f:Lx/w;

.field private g:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/camera/lifecycle/e;

    invoke-direct {v0}, Landroidx/camera/lifecycle/e;-><init>()V

    sput-object v0, Landroidx/camera/lifecycle/e;->h:Landroidx/camera/lifecycle/e;

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Landroidx/camera/lifecycle/e;->a:Ljava/lang/Object;

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/camera/lifecycle/e;->b:Lx/x$b;

    invoke-static {v0}, Lb0/f;->h(Ljava/lang/Object;)Lb5/a;

    move-result-object v0

    iput-object v0, p0, Landroidx/camera/lifecycle/e;->d:Lb5/a;

    new-instance v0, Landroidx/camera/lifecycle/LifecycleCameraRepository;

    invoke-direct {v0}, Landroidx/camera/lifecycle/LifecycleCameraRepository;-><init>()V

    iput-object v0, p0, Landroidx/camera/lifecycle/e;->e:Landroidx/camera/lifecycle/LifecycleCameraRepository;

    return-void
.end method

.method public static synthetic a(Lx/w;Ljava/lang/Void;)Lb5/a;
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/lifecycle/e;->k(Lx/w;Ljava/lang/Void;)Lb5/a;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic b(Landroidx/camera/lifecycle/e;Lx/w;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/camera/lifecycle/e;->l(Lx/w;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic c(Landroid/content/Context;Lx/w;)Landroidx/camera/lifecycle/e;
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/lifecycle/e;->j(Landroid/content/Context;Lx/w;)Landroidx/camera/lifecycle/e;

    move-result-object p0

    return-object p0
.end method

.method private g()I
    .locals 1

    iget-object v0, p0, Landroidx/camera/lifecycle/e;->f:Lx/w;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    invoke-virtual {v0}, Lx/w;->e()Landroidx/camera/core/impl/d0;

    move-result-object v0

    invoke-interface {v0}, Landroidx/camera/core/impl/d0;->d()Ly/a;

    move-result-object v0

    invoke-interface {v0}, Ly/a;->a()I

    move-result v0

    return v0
.end method

.method public static h(Landroid/content/Context;)Lb5/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lb5/a<",
            "Landroidx/camera/lifecycle/e;",
            ">;"
        }
    .end annotation

    invoke-static {p0}, Lw0/h;->k(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Landroidx/camera/lifecycle/e;->h:Landroidx/camera/lifecycle/e;

    invoke-direct {v0, p0}, Landroidx/camera/lifecycle/e;->i(Landroid/content/Context;)Lb5/a;

    move-result-object v0

    new-instance v1, Landroidx/camera/lifecycle/b;

    invoke-direct {v1, p0}, Landroidx/camera/lifecycle/b;-><init>(Landroid/content/Context;)V

    invoke-static {}, La0/a;->a()Ljava/util/concurrent/Executor;

    move-result-object p0

    invoke-static {v0, v1, p0}, Lb0/f;->o(Lb5/a;Ln/a;Ljava/util/concurrent/Executor;)Lb5/a;

    move-result-object p0

    return-object p0
.end method

.method private i(Landroid/content/Context;)Lb5/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lb5/a<",
            "Lx/w;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Landroidx/camera/lifecycle/e;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Landroidx/camera/lifecycle/e;->c:Lb5/a;

    if-eqz v1, :cond_0

    monitor-exit v0

    return-object v1

    :cond_0
    new-instance v1, Lx/w;

    iget-object v2, p0, Landroidx/camera/lifecycle/e;->b:Lx/x$b;

    invoke-direct {v1, p1, v2}, Lx/w;-><init>(Landroid/content/Context;Lx/x$b;)V

    new-instance p1, Landroidx/camera/lifecycle/c;

    invoke-direct {p1, p0, v1}, Landroidx/camera/lifecycle/c;-><init>(Landroidx/camera/lifecycle/e;Lx/w;)V

    invoke-static {p1}, Landroidx/concurrent/futures/c;->a(Landroidx/concurrent/futures/c$c;)Lb5/a;

    move-result-object p1

    iput-object p1, p0, Landroidx/camera/lifecycle/e;->c:Lb5/a;

    monitor-exit v0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method private static synthetic j(Landroid/content/Context;Lx/w;)Landroidx/camera/lifecycle/e;
    .locals 1

    sget-object v0, Landroidx/camera/lifecycle/e;->h:Landroidx/camera/lifecycle/e;

    invoke-direct {v0, p1}, Landroidx/camera/lifecycle/e;->n(Lx/w;)V

    invoke-static {p0}, Landroidx/camera/core/impl/utils/g;->a(Landroid/content/Context;)Landroid/content/Context;

    move-result-object p0

    invoke-direct {v0, p0}, Landroidx/camera/lifecycle/e;->o(Landroid/content/Context;)V

    return-object v0
.end method

.method private static synthetic k(Lx/w;Ljava/lang/Void;)Lb5/a;
    .locals 0

    invoke-virtual {p0}, Lx/w;->i()Lb5/a;

    move-result-object p0

    return-object p0
.end method

.method private synthetic l(Lx/w;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Landroidx/camera/lifecycle/e;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Landroidx/camera/lifecycle/e;->d:Lb5/a;

    invoke-static {v1}, Lb0/d;->a(Lb5/a;)Lb0/d;

    move-result-object v1

    new-instance v2, Landroidx/camera/lifecycle/d;

    invoke-direct {v2, p1}, Landroidx/camera/lifecycle/d;-><init>(Lx/w;)V

    invoke-static {}, La0/a;->a()Ljava/util/concurrent/Executor;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lb0/d;->e(Lb0/a;Ljava/util/concurrent/Executor;)Lb0/d;

    move-result-object v1

    new-instance v2, Landroidx/camera/lifecycle/e$a;

    invoke-direct {v2, p0, p2, p1}, Landroidx/camera/lifecycle/e$a;-><init>(Landroidx/camera/lifecycle/e;Landroidx/concurrent/futures/c$a;Lx/w;)V

    invoke-static {}, La0/a;->a()Ljava/util/concurrent/Executor;

    move-result-object p1

    invoke-static {v1, v2, p1}, Lb0/f;->b(Lb5/a;Lb0/c;Ljava/util/concurrent/Executor;)V

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string p1, "ProcessCameraProvider-initializeCameraX"

    return-object p1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method private m(I)V
    .locals 1

    iget-object v0, p0, Landroidx/camera/lifecycle/e;->f:Lx/w;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0}, Lx/w;->e()Landroidx/camera/core/impl/d0;

    move-result-object v0

    invoke-interface {v0}, Landroidx/camera/core/impl/d0;->d()Ly/a;

    move-result-object v0

    invoke-interface {v0, p1}, Ly/a;->d(I)V

    return-void
.end method

.method private n(Lx/w;)V
    .locals 0

    iput-object p1, p0, Landroidx/camera/lifecycle/e;->f:Lx/w;

    return-void
.end method

.method private o(Landroid/content/Context;)V
    .locals 0

    iput-object p1, p0, Landroidx/camera/lifecycle/e;->g:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method varargs d(Landroidx/lifecycle/l;Lx/q;Lx/m1;Ljava/util/List;[Landroidx/camera/core/w;)Lx/i;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/l;",
            "Lx/q;",
            "Lx/m1;",
            "Ljava/util/List<",
            "Lx/k;",
            ">;[",
            "Landroidx/camera/core/w;",
            ")",
            "Lx/i;"
        }
    .end annotation

    move-object v0, p0

    move-object v1, p1

    move-object/from16 v2, p5

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    invoke-static/range {p2 .. p2}, Lx/q$a;->c(Lx/q;)Lx/q$a;

    move-result-object v3

    array-length v4, v2

    const/4 v5, 0x0

    const/4 v6, 0x0

    :goto_0
    const/4 v7, 0x0

    if-ge v6, v4, :cond_1

    aget-object v8, v2, v6

    invoke-virtual {v8}, Landroidx/camera/core/w;->j()Landroidx/camera/core/impl/u2;

    move-result-object v8

    invoke-interface {v8, v7}, Landroidx/camera/core/impl/u2;->K(Lx/q;)Lx/q;

    move-result-object v7

    if-eqz v7, :cond_0

    invoke-virtual {v7}, Lx/q;->c()Ljava/util/LinkedHashSet;

    move-result-object v7

    invoke-virtual {v7}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_1
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_0

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lx/o;

    invoke-virtual {v3, v8}, Lx/q$a;->a(Lx/o;)Lx/q$a;

    goto :goto_1

    :cond_0
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v3}, Lx/q$a;->b()Lx/q;

    move-result-object v3

    iget-object v4, v0, Landroidx/camera/lifecycle/e;->f:Lx/w;

    invoke-virtual {v4}, Lx/w;->f()Landroidx/camera/core/impl/j0;

    move-result-object v4

    invoke-virtual {v4}, Landroidx/camera/core/impl/j0;->a()Ljava/util/LinkedHashSet;

    move-result-object v4

    invoke-virtual {v3, v4}, Lx/q;->a(Ljava/util/LinkedHashSet;)Ljava/util/LinkedHashSet;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_c

    invoke-static {v3}, Lc0/e;->x(Ljava/util/LinkedHashSet;)Lc0/e$b;

    move-result-object v4

    iget-object v6, v0, Landroidx/camera/lifecycle/e;->e:Landroidx/camera/lifecycle/LifecycleCameraRepository;

    invoke-virtual {v6, p1, v4}, Landroidx/camera/lifecycle/LifecycleCameraRepository;->c(Landroidx/lifecycle/l;Lc0/e$b;)Landroidx/camera/lifecycle/LifecycleCamera;

    move-result-object v4

    iget-object v6, v0, Landroidx/camera/lifecycle/e;->e:Landroidx/camera/lifecycle/LifecycleCameraRepository;

    invoke-virtual {v6}, Landroidx/camera/lifecycle/LifecycleCameraRepository;->e()Ljava/util/Collection;

    move-result-object v6

    array-length v8, v2

    const/4 v9, 0x0

    :goto_2
    if-ge v9, v8, :cond_5

    aget-object v10, v2, v9

    invoke-interface {v6}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :cond_2
    :goto_3
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_4

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Landroidx/camera/lifecycle/LifecycleCamera;

    invoke-virtual {v12, v10}, Landroidx/camera/lifecycle/LifecycleCamera;->s(Landroidx/camera/core/w;)Z

    move-result v13

    if-eqz v13, :cond_2

    if-ne v12, v4, :cond_3

    goto :goto_3

    :cond_3
    new-instance v1, Ljava/lang/IllegalStateException;

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Object;

    aput-object v10, v2, v5

    const-string v3, "Use case %s already bound to a different lifecycle."

    invoke-static {v3, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_4
    add-int/lit8 v9, v9, 0x1

    goto :goto_2

    :cond_5
    if-nez v4, :cond_6

    iget-object v4, v0, Landroidx/camera/lifecycle/e;->e:Landroidx/camera/lifecycle/LifecycleCameraRepository;

    new-instance v5, Lc0/e;

    iget-object v6, v0, Landroidx/camera/lifecycle/e;->f:Lx/w;

    invoke-virtual {v6}, Lx/w;->e()Landroidx/camera/core/impl/d0;

    move-result-object v6

    invoke-interface {v6}, Landroidx/camera/core/impl/d0;->d()Ly/a;

    move-result-object v6

    iget-object v8, v0, Landroidx/camera/lifecycle/e;->f:Lx/w;

    invoke-virtual {v8}, Lx/w;->d()Landroidx/camera/core/impl/c0;

    move-result-object v8

    iget-object v9, v0, Landroidx/camera/lifecycle/e;->f:Lx/w;

    invoke-virtual {v9}, Lx/w;->h()Landroidx/camera/core/impl/v2;

    move-result-object v9

    invoke-direct {v5, v3, v6, v8, v9}, Lc0/e;-><init>(Ljava/util/LinkedHashSet;Ly/a;Landroidx/camera/core/impl/c0;Landroidx/camera/core/impl/v2;)V

    invoke-virtual {v4, p1, v5}, Landroidx/camera/lifecycle/LifecycleCameraRepository;->b(Landroidx/lifecycle/l;Lc0/e;)Landroidx/camera/lifecycle/LifecycleCamera;

    move-result-object v4

    :cond_6
    invoke-virtual/range {p2 .. p2}, Lx/q;->c()Ljava/util/LinkedHashSet;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_7
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_a

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lx/o;

    invoke-interface {v3}, Lx/o;->a()Landroidx/camera/core/impl/h1;

    move-result-object v5

    sget-object v6, Lx/o;->a:Landroidx/camera/core/impl/h1;

    if-eq v5, v6, :cond_7

    invoke-interface {v3}, Lx/o;->a()Landroidx/camera/core/impl/h1;

    move-result-object v3

    invoke-static {v3}, Landroidx/camera/core/impl/e1;->a(Ljava/lang/Object;)Landroidx/camera/core/impl/z;

    move-result-object v3

    invoke-virtual {v4}, Landroidx/camera/lifecycle/LifecycleCamera;->a()Lx/p;

    move-result-object v5

    iget-object v6, v0, Landroidx/camera/lifecycle/e;->g:Landroid/content/Context;

    invoke-interface {v3, v5, v6}, Landroidx/camera/core/impl/z;->a(Lx/p;Landroid/content/Context;)Landroidx/camera/core/impl/w;

    move-result-object v3

    if-nez v3, :cond_8

    goto :goto_4

    :cond_8
    if-nez v7, :cond_9

    move-object v7, v3

    goto :goto_4

    :cond_9
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Cannot apply multiple extended camera configs at the same time."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_a
    invoke-virtual {v4, v7}, Landroidx/camera/lifecycle/LifecycleCamera;->f(Landroidx/camera/core/impl/w;)V

    array-length v1, v2

    if-nez v1, :cond_b

    return-object v4

    :cond_b
    iget-object v8, v0, Landroidx/camera/lifecycle/e;->e:Landroidx/camera/lifecycle/LifecycleCameraRepository;

    invoke-static/range {p5 .. p5}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    iget-object v1, v0, Landroidx/camera/lifecycle/e;->f:Lx/w;

    invoke-virtual {v1}, Lx/w;->e()Landroidx/camera/core/impl/d0;

    move-result-object v1

    invoke-interface {v1}, Landroidx/camera/core/impl/d0;->d()Ly/a;

    move-result-object v13

    move-object v9, v4

    move-object/from16 v10, p3

    move-object/from16 v11, p4

    invoke-virtual/range {v8 .. v13}, Landroidx/camera/lifecycle/LifecycleCameraRepository;->a(Landroidx/camera/lifecycle/LifecycleCamera;Lx/m1;Ljava/util/List;Ljava/util/Collection;Ly/a;)V

    return-object v4

    :cond_c
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Provided camera selector unable to resolve a camera for the given use case"

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public varargs e(Landroidx/lifecycle/l;Lx/q;[Landroidx/camera/core/w;)Lx/i;
    .locals 7

    invoke-direct {p0}, Landroidx/camera/lifecycle/e;->g()I

    move-result v0

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    invoke-direct {p0, v0}, Landroidx/camera/lifecycle/e;->m(I)V

    const/4 v4, 0x0

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v5

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v6, p3

    invoke-virtual/range {v1 .. v6}, Landroidx/camera/lifecycle/e;->d(Landroidx/lifecycle/l;Lx/q;Lx/m1;Ljava/util/List;[Landroidx/camera/core/w;)Lx/i;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public f()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lx/p;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, Landroidx/camera/lifecycle/e;->f:Lx/w;

    invoke-virtual {v1}, Lx/w;->f()Landroidx/camera/core/impl/j0;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/camera/core/impl/j0;->a()Ljava/util/LinkedHashSet;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/camera/core/impl/h0;

    invoke-interface {v2}, Landroidx/camera/core/impl/h0;->a()Lx/p;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public p()V
    .locals 1

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Landroidx/camera/lifecycle/e;->m(I)V

    iget-object v0, p0, Landroidx/camera/lifecycle/e;->e:Landroidx/camera/lifecycle/LifecycleCameraRepository;

    invoke-virtual {v0}, Landroidx/camera/lifecycle/LifecycleCameraRepository;->k()V

    return-void
.end method
