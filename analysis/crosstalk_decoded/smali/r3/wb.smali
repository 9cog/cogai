.class public final Lr3/wb;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static k:Lr3/mc;

.field private static final l:Lr3/oc;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ljava/lang/String;

.field private final c:Lr3/pb;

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

    invoke-static {v0, v1}, Lr3/oc;->c(Ljava/lang/Object;Ljava/lang/Object;)Lr3/oc;

    move-result-object v0

    sput-object v0, Lr3/wb;->l:Lr3/oc;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lx5/n;Lr3/pb;Ljava/lang/String;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lr3/wb;->i:Ljava/util/Map;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lr3/wb;->j:Ljava/util/Map;

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lr3/wb;->a:Ljava/lang/String;

    invoke-static {p1}, Lx5/c;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lr3/wb;->b:Ljava/lang/String;

    iput-object p2, p0, Lr3/wb;->d:Lx5/n;

    iput-object p3, p0, Lr3/wb;->c:Lr3/pb;

    invoke-static {}, Lr3/jc;->a()Lr3/jc;

    iput-object p4, p0, Lr3/wb;->g:Ljava/lang/String;

    invoke-static {}, Lx5/g;->a()Lx5/g;

    move-result-object p3

    new-instance v0, Lr3/tb;

    invoke-direct {v0, p0}, Lr3/tb;-><init>(Lr3/wb;)V

    invoke-virtual {p3, v0}, Lx5/g;->b(Ljava/util/concurrent/Callable;)Lw3/l;

    move-result-object p3

    iput-object p3, p0, Lr3/wb;->e:Lw3/l;

    invoke-static {}, Lx5/g;->a()Lx5/g;

    move-result-object p3

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lr3/ub;

    invoke-direct {v0, p2}, Lr3/ub;-><init>(Lx5/n;)V

    invoke-virtual {p3, v0}, Lx5/g;->b(Ljava/util/concurrent/Callable;)Lw3/l;

    move-result-object p2

    iput-object p2, p0, Lr3/wb;->f:Lw3/l;

    sget-object p2, Lr3/wb;->l:Lr3/oc;

    invoke-virtual {p2, p4}, Lr3/oc;->containsKey(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_0

    invoke-virtual {p2, p4}, Lr3/oc;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-static {p1, p2}, Lcom/google/android/gms/dynamite/DynamiteModule;->b(Landroid/content/Context;Ljava/lang/String;)I

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, -0x1

    :goto_0
    iput p1, p0, Lr3/wb;->h:I

    return-void
.end method

.method private static declared-synchronized d()Lr3/mc;
    .locals 5

    const-class v0, Lr3/wb;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lr3/wb;->k:Lr3/mc;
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

    new-instance v2, Lr3/mb;

    invoke-direct {v2}, Lr3/mb;-><init>()V

    const/4 v3, 0x0

    :goto_0
    invoke-virtual {v1}, Landroidx/core/os/j;->g()I

    move-result v4

    if-ge v3, v4, :cond_1

    invoke-virtual {v1, v3}, Landroidx/core/os/j;->d(I)Ljava/util/Locale;

    move-result-object v4

    invoke-static {v4}, Lx5/c;->b(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Lr3/mb;->c(Ljava/lang/Object;)Lr3/mb;

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v2}, Lr3/mb;->d()Lr3/mc;

    move-result-object v1

    sput-object v1, Lr3/wb;->k:Lr3/mc;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method


# virtual methods
.method final synthetic a()Ljava/lang/String;
    .locals 2

    invoke-static {}, Lb3/o;->a()Lb3/o;

    move-result-object v0

    iget-object v1, p0, Lr3/wb;->g:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lb3/o;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method final synthetic b(Lr3/ob;Lr3/e8;Ljava/lang/String;)V
    .locals 2

    invoke-interface {p1, p2}, Lr3/ob;->b(Lr3/e8;)Lr3/ob;

    invoke-interface {p1}, Lr3/ob;->a()Ljava/lang/String;

    move-result-object p2

    new-instance v0, Lr3/ja;

    invoke-direct {v0}, Lr3/ja;-><init>()V

    iget-object v1, p0, Lr3/wb;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lr3/ja;->b(Ljava/lang/String;)Lr3/ja;

    iget-object v1, p0, Lr3/wb;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lr3/ja;->c(Ljava/lang/String;)Lr3/ja;

    invoke-static {}, Lr3/wb;->d()Lr3/mc;

    move-result-object v1

    invoke-virtual {v0, v1}, Lr3/ja;->h(Lr3/mc;)Lr3/ja;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lr3/ja;->g(Ljava/lang/Boolean;)Lr3/ja;

    invoke-virtual {v0, p2}, Lr3/ja;->l(Ljava/lang/String;)Lr3/ja;

    invoke-virtual {v0, p3}, Lr3/ja;->j(Ljava/lang/String;)Lr3/ja;

    iget-object p2, p0, Lr3/wb;->f:Lw3/l;

    invoke-virtual {p2}, Lw3/l;->m()Z

    move-result p2

    if-eqz p2, :cond_0

    iget-object p2, p0, Lr3/wb;->f:Lw3/l;

    invoke-virtual {p2}, Lw3/l;->j()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    goto :goto_0

    :cond_0
    iget-object p2, p0, Lr3/wb;->d:Lx5/n;

    invoke-virtual {p2}, Lx5/n;->a()Ljava/lang/String;

    move-result-object p2

    :goto_0
    invoke-virtual {v0, p2}, Lr3/ja;->i(Ljava/lang/String;)Lr3/ja;

    const/16 p2, 0xa

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {v0, p2}, Lr3/ja;->d(Ljava/lang/Integer;)Lr3/ja;

    iget p2, p0, Lr3/wb;->h:I

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {v0, p2}, Lr3/ja;->k(Ljava/lang/Integer;)Lr3/ja;

    invoke-interface {p1, v0}, Lr3/ob;->c(Lr3/ja;)Lr3/ob;

    iget-object p2, p0, Lr3/wb;->c:Lr3/pb;

    invoke-interface {p2, p1}, Lr3/pb;->a(Lr3/ob;)V

    return-void
.end method

.method public final c(Lr3/gc;Lr3/e8;)V
    .locals 9

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    iget-object v2, p0, Lr3/wb;->i:Ljava/util/Map;

    invoke-interface {v2, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    iget-object v2, p0, Lr3/wb;->i:Ljava/util/Map;

    invoke-interface {v2, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Long;

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    sub-long v2, v0, v2

    sget-object v4, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v5, 0x1e

    invoke-virtual {v4, v5, v6}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v4

    cmp-long v6, v2, v4

    if-gtz v6, :cond_1

    return-void

    :cond_1
    :goto_0
    iget-object v2, p0, Lr3/wb;->i:Ljava/util/Map;

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {v2, p2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget v0, p1, Lr3/gc;->a:I

    iget v1, p1, Lr3/gc;->b:I

    iget v2, p1, Lr3/gc;->c:I

    iget v3, p1, Lr3/gc;->d:I

    iget v4, p1, Lr3/gc;->e:I

    iget-wide v5, p1, Lr3/gc;->f:J

    iget p1, p1, Lr3/gc;->g:I

    new-instance v7, Lr3/w7;

    invoke-direct {v7}, Lr3/w7;-><init>()V

    const/4 v8, -0x1

    if-eq v0, v8, :cond_6

    const/16 v8, 0x23

    if-eq v0, v8, :cond_5

    const v8, 0x32315659

    if-eq v0, v8, :cond_4

    const/16 v8, 0x10

    if-eq v0, v8, :cond_3

    const/16 v8, 0x11

    if-eq v0, v8, :cond_2

    sget-object v0, Lr3/r7;->zza:Lr3/r7;

    goto :goto_1

    :cond_2
    sget-object v0, Lr3/r7;->zzc:Lr3/r7;

    goto :goto_1

    :cond_3
    sget-object v0, Lr3/r7;->zzb:Lr3/r7;

    goto :goto_1

    :cond_4
    sget-object v0, Lr3/r7;->zzd:Lr3/r7;

    goto :goto_1

    :cond_5
    sget-object v0, Lr3/r7;->zze:Lr3/r7;

    goto :goto_1

    :cond_6
    sget-object v0, Lr3/r7;->zzg:Lr3/r7;

    :goto_1
    invoke-virtual {v7, v0}, Lr3/w7;->d(Lr3/r7;)Lr3/w7;

    const/4 v0, 0x1

    if-eq v1, v0, :cond_a

    const/4 v0, 0x2

    if-eq v1, v0, :cond_9

    const/4 v0, 0x3

    if-eq v1, v0, :cond_8

    const/4 v0, 0x4

    if-eq v1, v0, :cond_7

    sget-object v0, Lr3/x7;->zzf:Lr3/x7;

    goto :goto_2

    :cond_7
    sget-object v0, Lr3/x7;->zze:Lr3/x7;

    goto :goto_2

    :cond_8
    sget-object v0, Lr3/x7;->zzd:Lr3/x7;

    goto :goto_2

    :cond_9
    sget-object v0, Lr3/x7;->zzc:Lr3/x7;

    goto :goto_2

    :cond_a
    sget-object v0, Lr3/x7;->zzb:Lr3/x7;

    :goto_2
    invoke-virtual {v7, v0}, Lr3/w7;->f(Lr3/x7;)Lr3/w7;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, Lr3/w7;->c(Ljava/lang/Integer;)Lr3/w7;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, Lr3/w7;->e(Ljava/lang/Integer;)Lr3/w7;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, Lr3/w7;->g(Ljava/lang/Integer;)Lr3/w7;

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v7, v0}, Lr3/w7;->b(Ljava/lang/Long;)Lr3/w7;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v7, p1}, Lr3/w7;->h(Ljava/lang/Integer;)Lr3/w7;

    invoke-virtual {v7}, Lr3/w7;->j()Lr3/z7;

    move-result-object p1

    new-instance v0, Lr3/f8;

    invoke-direct {v0}, Lr3/f8;-><init>()V

    invoke-virtual {v0, p1}, Lr3/f8;->d(Lr3/z7;)Lr3/f8;

    invoke-static {v0}, Lr3/xb;->e(Lr3/f8;)Lr3/ob;

    move-result-object p1

    iget-object v0, p0, Lr3/wb;->e:Lw3/l;

    invoke-virtual {v0}, Lw3/l;->m()Z

    move-result v0

    if-eqz v0, :cond_b

    iget-object v0, p0, Lr3/wb;->e:Lw3/l;

    invoke-virtual {v0}, Lw3/l;->j()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    goto :goto_3

    :cond_b
    invoke-static {}, Lb3/o;->a()Lb3/o;

    move-result-object v0

    iget-object v1, p0, Lr3/wb;->g:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lb3/o;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :goto_3
    invoke-static {}, Lx5/g;->d()Ljava/util/concurrent/Executor;

    move-result-object v1

    new-instance v2, Lr3/vb;

    invoke-direct {v2, p0, p1, p2, v0}, Lr3/vb;-><init>(Lr3/wb;Lr3/ob;Lr3/e8;Ljava/lang/String;)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
