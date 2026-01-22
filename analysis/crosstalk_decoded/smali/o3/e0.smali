.class public final Lo3/e0;
.super Lb3/h;
.source "SourceFile"


# instance fields
.field private final I:Ll0/g;

.field private final J:Ll0/g;

.field private final K:Ll0/g;

.field private final L:Ll0/g;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;Lb3/e;La3/c;La3/h;)V
    .locals 7

    const/16 v3, 0x17

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v0 .. v6}, Lb3/h;-><init>(Landroid/content/Context;Landroid/os/Looper;ILb3/e;La3/c;La3/h;)V

    new-instance p1, Ll0/g;

    invoke-direct {p1}, Ll0/g;-><init>()V

    iput-object p1, p0, Lo3/e0;->I:Ll0/g;

    new-instance p1, Ll0/g;

    invoke-direct {p1}, Ll0/g;-><init>()V

    iput-object p1, p0, Lo3/e0;->J:Ll0/g;

    new-instance p1, Ll0/g;

    invoke-direct {p1}, Ll0/g;-><init>()V

    iput-object p1, p0, Lo3/e0;->K:Ll0/g;

    new-instance p1, Ll0/g;

    invoke-direct {p1}, Ll0/g;-><init>()V

    iput-object p1, p0, Lo3/e0;->L:Ll0/g;

    return-void
.end method

.method private final j0(Ly2/c;)Z
    .locals 6

    invoke-virtual {p0}, Lb3/c;->m()[Ly2/c;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    const/4 v2, 0x0

    :goto_0
    array-length v3, v0

    if-ge v2, v3, :cond_1

    aget-object v3, v0, v2

    invoke-virtual {p1}, Ly2/c;->b()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3}, Ly2/c;->b()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    const/4 v3, 0x0

    :goto_1
    if-nez v3, :cond_2

    return v1

    :cond_2
    invoke-virtual {v3}, Ly2/c;->c()J

    move-result-wide v2

    invoke-virtual {p1}, Ly2/c;->c()J

    move-result-wide v4

    cmp-long p1, v2, v4

    if-ltz p1, :cond_3

    const/4 p1, 0x1

    return p1

    :cond_3
    return v1
.end method


# virtual methods
.method protected final D()Ljava/lang/String;
    .locals 1

    const-string v0, "com.google.android.gms.location.internal.IGoogleLocationManagerService"

    return-object v0
.end method

.method protected final E()Ljava/lang/String;
    .locals 1

    const-string v0, "com.google.android.location.internal.GoogleLocationManagerService.START"

    return-object v0
.end method

.method public final L(I)V
    .locals 1

    invoke-super {p0, p1}, Lb3/c;->L(I)V

    iget-object p1, p0, Lo3/e0;->I:Ll0/g;

    monitor-enter p1

    :try_start_0
    iget-object v0, p0, Lo3/e0;->I:Ll0/g;

    invoke-virtual {v0}, Ll0/g;->clear()V

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    iget-object v0, p0, Lo3/e0;->J:Ll0/g;

    monitor-enter v0

    :try_start_1
    iget-object p1, p0, Lo3/e0;->J:Ll0/g;

    invoke-virtual {p1}, Ll0/g;->clear()V

    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    iget-object p1, p0, Lo3/e0;->K:Ll0/g;

    monitor-enter p1

    :try_start_2
    iget-object v0, p0, Lo3/e0;->K:Ll0/g;

    invoke-virtual {v0}, Ll0/g;->clear()V

    monitor-exit p1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0

    :catchall_1
    move-exception p1

    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw p1

    :catchall_2
    move-exception v0

    :try_start_4
    monitor-exit p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    throw v0
.end method

.method public final Q()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final k()I
    .locals 1

    const v0, 0xb2c988

    return v0
.end method

.method public final k0(Lt3/d;Lw3/m;)V
    .locals 2

    sget-object v0, Lt3/v;->j:Ly2/c;

    invoke-direct {p0, v0}, Lo3/e0;->j0(Ly2/c;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lb3/c;->C()Landroid/os/IInterface;

    move-result-object v0

    check-cast v0, Lo3/g1;

    new-instance v1, Lo3/x;

    invoke-direct {v1, p2}, Lo3/x;-><init>(Lw3/m;)V

    invoke-static {v1}, Lo3/g0;->c(Lo3/i1;)Lo3/g0;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lo3/g1;->M0(Lt3/d;Lo3/g0;)V

    return-void

    :cond_0
    sget-object v0, Lt3/v;->f:Ly2/c;

    invoke-direct {p0, v0}, Lo3/e0;->j0(Ly2/c;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lb3/c;->C()Landroid/os/IInterface;

    move-result-object v0

    check-cast v0, Lo3/g1;

    new-instance v1, Lo3/x;

    invoke-direct {v1, p2}, Lo3/x;-><init>(Lw3/m;)V

    invoke-interface {v0, p1, v1}, Lo3/g1;->C(Lt3/d;Lo3/i1;)V

    return-void

    :cond_1
    invoke-virtual {p0}, Lb3/c;->C()Landroid/os/IInterface;

    move-result-object p1

    check-cast p1, Lo3/g1;

    invoke-interface {p1}, Lo3/g1;->p1()Landroid/location/Location;

    move-result-object p1

    invoke-virtual {p2, p1}, Lw3/m;->c(Ljava/lang/Object;)V

    return-void
.end method

.method public final l0(Lo3/z;Lcom/google/android/gms/location/LocationRequest;Lw3/m;)V
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    move-object/from16 v2, p3

    invoke-interface/range {p1 .. p1}, Lo3/z;->zza()Lcom/google/android/gms/common/api/internal/c;

    move-result-object v3

    invoke-virtual {v3}, Lcom/google/android/gms/common/api/internal/c;->b()Lcom/google/android/gms/common/api/internal/c$a;

    move-result-object v4

    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v5, Lt3/v;->j:Ly2/c;

    invoke-direct {v1, v5}, Lo3/e0;->j0(Ly2/c;)Z

    move-result v5

    iget-object v6, v1, Lo3/e0;->J:Ll0/g;

    monitor-enter v6

    :try_start_0
    iget-object v7, v1, Lo3/e0;->J:Ll0/g;

    invoke-virtual {v7, v4}, Ll0/g;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lo3/d0;

    const/4 v8, 0x0

    if-eqz v7, :cond_1

    if-eqz v5, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v7, v3}, Lo3/d0;->l(Lcom/google/android/gms/common/api/internal/c;)Lo3/d0;

    move-object v13, v7

    move-object v7, v8

    goto :goto_1

    :cond_1
    :goto_0
    new-instance v3, Lo3/d0;

    move-object/from16 v9, p1

    invoke-direct {v3, v9}, Lo3/d0;-><init>(Lo3/z;)V

    iget-object v9, v1, Lo3/e0;->J:Ll0/g;

    invoke-virtual {v9, v4, v3}, Ll0/g;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v13, v3

    :goto_1
    if-eqz v5, :cond_2

    invoke-virtual/range {p0 .. p0}, Lb3/c;->C()Landroid/os/IInterface;

    move-result-object v3

    check-cast v3, Lo3/g1;

    invoke-virtual {v4}, Lcom/google/android/gms/common/api/internal/c$a;->a()Ljava/lang/String;

    move-result-object v4

    invoke-static {v7, v13, v4}, Lo3/g0;->b(Landroid/os/IInterface;Lt3/z;Ljava/lang/String;)Lo3/g0;

    move-result-object v4

    new-instance v5, Lo3/w;

    invoke-direct {v5, v8, v2}, Lo3/w;-><init>(Ljava/lang/Object;Lw3/m;)V

    invoke-interface {v3, v4, v0, v5}, Lo3/g1;->W0(Lo3/g0;Lcom/google/android/gms/location/LocationRequest;La3/d;)V

    goto :goto_2

    :cond_2
    invoke-virtual/range {p0 .. p0}, Lb3/c;->C()Landroid/os/IInterface;

    move-result-object v3

    check-cast v3, Lo3/g1;

    invoke-static {v8, v0}, Lo3/i0;->b(Ljava/lang/String;Lcom/google/android/gms/location/LocationRequest;)Lo3/i0;

    move-result-object v11

    new-instance v15, Lo3/u;

    invoke-direct {v15, v2, v13}, Lo3/u;-><init>(Lw3/m;Lt3/z;)V

    invoke-virtual {v4}, Lcom/google/android/gms/common/api/internal/c$a;->a()Ljava/lang/String;

    move-result-object v16

    new-instance v0, Lo3/k0;

    const/4 v10, 0x1

    const/4 v12, 0x0

    const/4 v14, 0x0

    move-object v9, v0

    invoke-direct/range {v9 .. v16}, Lo3/k0;-><init>(ILo3/i0;Landroid/os/IBinder;Landroid/os/IBinder;Landroid/app/PendingIntent;Landroid/os/IBinder;Ljava/lang/String;)V

    invoke-interface {v3, v0}, Lo3/g1;->V(Lo3/k0;)V

    :goto_2
    monitor-exit v6

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final m0(Lcom/google/android/gms/common/api/internal/c$a;ZLw3/m;)V
    .locals 9

    iget-object v0, p0, Lo3/e0;->J:Ll0/g;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lo3/e0;->J:Ll0/g;

    invoke-virtual {v1, p1}, Ll0/g;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v5, p1

    check-cast v5, Lo3/d0;

    if-nez v5, :cond_0

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p3, p1}, Lw3/m;->c(Ljava/lang/Object;)V

    monitor-exit v0

    return-void

    :cond_0
    invoke-virtual {v5}, Lo3/d0;->G1()V

    if-eqz p2, :cond_2

    sget-object p1, Lt3/v;->j:Ly2/c;

    invoke-direct {p0, p1}, Lo3/e0;->j0(Ly2/c;)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Lb3/c;->C()Landroid/os/IInterface;

    move-result-object p1

    check-cast p1, Lo3/g1;

    const-string p2, "ILocationCallback@"

    invoke-static {v5}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    add-int/lit8 v2, v2, 0x12

    const/4 v3, 0x0

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {v3, v5, p2}, Lo3/g0;->b(Landroid/os/IInterface;Lt3/z;Ljava/lang/String;)Lo3/g0;

    move-result-object p2

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    new-instance v2, Lo3/w;

    invoke-direct {v2, v1, p3}, Lo3/w;-><init>(Ljava/lang/Object;Lw3/m;)V

    invoke-interface {p1, p2, v2}, Lo3/g1;->o0(Lo3/g0;La3/d;)V

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lb3/c;->C()Landroid/os/IInterface;

    move-result-object p1

    check-cast p1, Lo3/g1;

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    new-instance v7, Lo3/y;

    invoke-direct {v7, p2, p3}, Lo3/y;-><init>(Ljava/lang/Object;Lw3/m;)V

    new-instance p2, Lo3/k0;

    const/4 v2, 0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    move-object v1, p2

    invoke-direct/range {v1 .. v8}, Lo3/k0;-><init>(ILo3/i0;Landroid/os/IBinder;Landroid/os/IBinder;Landroid/app/PendingIntent;Landroid/os/IBinder;Ljava/lang/String;)V

    invoke-interface {p1, p2}, Lo3/g1;->V(Lo3/k0;)V

    goto :goto_0

    :cond_2
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p3, p1}, Lw3/m;->c(Ljava/lang/Object;)V

    :goto_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method protected final synthetic r(Landroid/os/IBinder;)Landroid/os/IInterface;
    .locals 2

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    const-string v0, "com.google.android.gms.location.internal.IGoogleLocationManagerService"

    invoke-interface {p1, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    instance-of v1, v0, Lo3/g1;

    if-eqz v1, :cond_1

    move-object p1, v0

    check-cast p1, Lo3/g1;

    goto :goto_0

    :cond_1
    new-instance v0, Lo3/f1;

    invoke-direct {v0, p1}, Lo3/f1;-><init>(Landroid/os/IBinder;)V

    move-object p1, v0

    :goto_0
    return-object p1
.end method

.method public final u()[Ly2/c;
    .locals 1

    sget-object v0, Lt3/v;->p:[Ly2/c;

    return-object v0
.end method
