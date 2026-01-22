.class public final Livl;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Lilm;

.field public static final b:Ljava/lang/Object;

.field public static final c:Ljava/util/Map;

.field public static final d:Ljava/util/Map;

.field public static final e:Limj;

.field public static final f:Lizc;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Llzj;->a:Llzj;

    .line 2
    .line 3
    new-instance v1, Lilm;

    .line 4
    .line 5
    invoke-direct {v1, v0}, Lilm;-><init>(Ljava/util/concurrent/Executor;)V

    .line 6
    .line 7
    .line 8
    sput-object v1, Livl;->a:Lilm;

    .line 9
    .line 10
    new-instance v0, Ljava/lang/Object;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    sput-object v0, Livl;->b:Ljava/lang/Object;

    .line 16
    .line 17
    new-instance v0, Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 20
    .line 21
    .line 22
    sput-object v0, Livl;->c:Ljava/util/Map;

    .line 23
    .line 24
    new-instance v0, Ljava/util/HashMap;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 27
    .line 28
    .line 29
    sput-object v0, Livl;->d:Ljava/util/Map;

    .line 30
    .line 31
    new-instance v0, Lizc;

    .line 32
    .line 33
    invoke-direct {v0, v1}, Lizc;-><init>(Lilm;)V

    .line 34
    .line 35
    .line 36
    sput-object v0, Livl;->f:Lizc;

    .line 37
    .line 38
    new-instance v0, Livk;

    .line 39
    .line 40
    invoke-direct {v0}, Livk;-><init>()V

    .line 41
    .line 42
    .line 43
    sput-object v0, Livl;->e:Limj;

    .line 44
    .line 45
    return-void
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method static a(Ljava/lang/Throwable;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    :goto_0
    if-eqz p0, :cond_1

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-lez v1, :cond_0

    .line 13
    .line 14
    const-string v1, " >>>> "

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, ":"

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method static b(Livr;Lidq;Livo;JLjava/lang/String;)V
    .locals 30

    move-object/from16 v1, p0

    move-object/from16 v8, p2

    const-wide/16 v2, 0x0

    cmp-long v4, p3, v2

    const/4 v6, 0x0

    if-lez v4, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    move v0, v6

    .line 1
    :goto_0
    invoke-static {v0}, Lhgz;->aa(Z)V

    sget-object v9, Livl;->b:Ljava/lang/Object;

    .line 2
    monitor-enter v9

    if-eqz v8, :cond_1

    :try_start_0
    sget-object v0, Livl;->f:Lizc;

    iget-object v0, v0, Lizc;->b:Ljava/lang/Object;

    iget-object v7, v8, Livo;->e:Limh;

    .line 3
    invoke-interface {v0, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    :cond_1
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v7

    .line 5
    invoke-static {}, Ljava/util/Collections;->emptySet()Ljava/util/Set;

    move-result-object v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_10

    move-object/from16 v0, p1

    .line 6
    :try_start_1
    invoke-virtual {v0, v6}, Lidq;->b(Z)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_f

    :try_start_2
    sget-object v0, Livl;->f:Lizc;

    iget-object v0, v0, Lizc;->d:Ljava/lang/Object;

    .line 7
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lity;

    .line 8
    invoke-virtual {v12}, Lity;->b()Z

    move-result v13

    if-nez v13, :cond_2

    iget-object v0, v12, Lity;->a:Liom;

    .line 9
    invoke-virtual {v0}, Liom;->a()I

    move-result v0

    goto :goto_1

    :cond_3
    move v0, v6

    :goto_1
    new-instance v12, Ljava/util/HashMap;

    .line 10
    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 11
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v13

    move v14, v0

    :goto_2
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_7

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Liom;

    sget-object v11, Livl;->f:Lizc;

    .line 12
    invoke-virtual {v15}, Liom;->l()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v11, v2}, Lizc;->e(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_6

    .line 13
    invoke-virtual {v15}, Liom;->a()I

    move-result v2

    if-lt v2, v14, :cond_6

    if-le v2, v14, :cond_4

    .line 14
    invoke-interface {v12}, Ljava/util/Map;->clear()V

    move v14, v2

    .line 15
    :cond_4
    invoke-static {v15}, Livp;->a(Liom;)Limh;

    move-result-object v2

    .line 16
    invoke-interface {v12, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    if-nez v3, :cond_5

    new-instance v3, Ljava/util/ArrayList;

    .line 17
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 18
    invoke-interface {v12, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    :cond_5
    invoke-interface {v3, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_6
    const-wide/16 v2, 0x0

    goto :goto_2

    :cond_7
    new-instance v2, Llhx;

    .line 20
    invoke-direct {v2}, Llhx;-><init>()V

    .line 21
    invoke-interface {v12}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_8

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/List;

    .line 22
    invoke-virtual {v2, v11}, Llhx;->i(Ljava/lang/Iterable;)V

    goto :goto_3

    .line 23
    :cond_8
    invoke-virtual {v2}, Llhx;->g()Llhz;

    move-result-object v10
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_e

    .line 24
    :try_start_3
    invoke-interface {v12}, Ljava/util/Map;->isEmpty()Z

    move-result v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_d

    if-nez v2, :cond_1d

    .line 25
    :try_start_4
    invoke-interface {v12}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Liom;

    invoke-virtual {v2}, Liom;->a()I

    move-result v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_b

    if-le v2, v0, :cond_a

    .line 26
    :try_start_5
    sget-object v11, Lilj;->a:Llph;

    invoke-virtual {v11}, Llpf;->l()Lloq;

    move-result-object v11

    const-string v13, "com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager"

    const-string v14, "schedule"

    const-string v15, "ScheduledDownloadManager.java"

    const/16 v3, 0x1e5

    .line 27
    invoke-interface {v11, v13, v14, v3, v15}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v3

    check-cast v3, Llpe;

    const-string v11, "Preempting all active downloads with lower priority of %d, incoming priority: %d"

    invoke-interface {v3, v11, v0, v2}, Llpe;->x(Ljava/lang/String;II)V

    sget-object v0, Livl;->f:Lizc;

    iget-object v2, v0, Lizc;->d:Ljava/lang/Object;

    .line 28
    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lity;

    sget-object v11, Litq;->e:Litq;

    iget-object v13, v0, Lizc;->a:Ljava/lang/Object;

    check-cast v13, Lilm;

    .line 29
    invoke-virtual {v3, v11, v13}, Lity;->a(Litq;Lilm;)V

    goto :goto_4

    :cond_9
    iget-object v0, v0, Lizc;->d:Ljava/lang/Object;

    .line 30
    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_d

    move v2, v0

    goto :goto_5

    :cond_a
    move v2, v6

    :goto_5
    :try_start_6
    sget-object v0, Livl;->f:Lizc;

    iget-object v0, v0, Lizc;->b:Ljava/lang/Object;

    .line 31
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    .line 32
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v3

    const/4 v0, 0x0

    move v11, v6

    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_16

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Livo;

    .line 33
    sget-object v14, Lilj;->a:Llph;

    invoke-virtual {v14}, Llpf;->l()Lloq;

    move-result-object v14

    const-string v15, "com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager"

    const-string v5, "downloadForActiveTasks"

    const-string v6, "ScheduledDownloadManager.java"
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_a

    move/from16 v16, v2

    const/16 v2, 0x2fa

    :try_start_7
    invoke-interface {v14, v15, v5, v2, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v2

    check-cast v2, Llpe;

    const-string v5, "Requesting downloads for params: %s"

    iget-object v6, v13, Livo;->e:Limh;

    invoke-interface {v2, v5, v6}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    if-nez v0, :cond_b

    new-instance v0, Ljava/util/ArrayList;

    .line 34
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    goto :goto_7

    .line 35
    :cond_b
    invoke-interface {v0}, Ljava/util/List;->clear()V

    :goto_7
    move-object v2, v0

    .line 36
    iget-object v5, v13, Livo;->e:Limh;

    .line 37
    invoke-interface {v12, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Ljava/util/List;

    if-eqz v6, :cond_15

    .line 38
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v14

    .line 39
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v15

    :goto_8
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_12

    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v17, v3

    move-object v3, v0

    check-cast v3, Liom;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_8

    move-object/from16 v18, v9

    :try_start_8
    iget-wide v8, v3, Liom;->e:J
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    cmp-long v0, v8, p3

    if-gtz v0, :cond_11

    :try_start_9
    sget-object v0, Lilj;->a:Llph;

    invoke-virtual {v0}, Llpf;->m()Lloq;

    move-result-object v0

    const-string v8, "com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager"

    const-string v9, "downloadForActiveTasks"

    move-object/from16 v19, v15

    const-string v15, "ScheduledDownloadManager.java"
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    move-object/from16 v20, v10

    const/16 v10, 0x30b

    .line 40
    :try_start_a
    invoke-interface {v0, v8, v9, v10, v15}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v0

    check-cast v0, Llpe;

    const-string v8, "Requested download details: %s"

    invoke-interface {v0, v8, v3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, Livl;->a:Lilm;

    new-instance v8, Livj;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    const/4 v9, 0x0

    :try_start_b
    invoke-direct {v8, v3, v9}, Livj;-><init>(Ljava/lang/Object;I)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 41
    :try_start_c
    invoke-virtual {v0, v8}, Lilm;->c(Lihn;)V

    .line 42
    invoke-virtual {v3}, Liom;->l()Ljava/lang/String;

    move-result-object v8

    iget-object v0, v13, Livo;->a:Liri;

    sget-object v9, Lilj;->a:Llph;

    invoke-virtual {v9}, Llpf;->l()Lloq;

    move-result-object v9

    const-string v10, "com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager"

    const-string v15, "addActiveDownload"
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    move-object/from16 v21, v7

    :try_start_d
    const-string v7, "ScheduledDownloadManager.java"

    move/from16 v22, v4

    const/16 v4, 0xb8

    .line 43
    invoke-interface {v9, v10, v15, v4, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v4

    check-cast v4, Llpe;

    const-string v7, "Adding download to active list: %s"

    invoke-virtual {v3}, Liom;->l()Ljava/lang/String;

    move-result-object v9

    invoke-interface {v4, v7, v9}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v4, Livl;->b:Ljava/lang/Object;

    .line 44
    monitor-enter v4
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    :try_start_e
    sget-object v7, Livl;->f:Lizc;

    new-instance v9, Lity;

    .line 45
    invoke-direct {v9, v3, v0}, Lity;-><init>(Liom;Liri;)V

    iget-object v0, v9, Lity;->b:Limh;

    iget-object v10, v7, Lizc;->b:Ljava/lang/Object;

    .line 46
    invoke-interface {v10, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    invoke-static {v0}, Lhgz;->am(Z)V

    iget-object v0, v7, Lizc;->d:Ljava/lang/Object;

    iget-object v7, v9, Lity;->a:Liom;

    .line 47
    invoke-virtual {v7}, Liom;->l()Ljava/lang/String;

    move-result-object v7

    invoke-interface {v0, v7, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    monitor-exit v4
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    :try_start_f
    iget-object v0, v13, Livo;->a:Liri;

    .line 49
    invoke-virtual {v3}, Liom;->l()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lily;->d(Ljava/lang/String;)Lily;

    move-result-object v4

    .line 50
    invoke-static {}, Lino;->p()Linn;

    move-result-object v7

    .line 51
    move-object v9, v4

    check-cast v9, Likq;

    iget-object v9, v9, Likq;->a:Ljava/lang/String;

    .line 52
    invoke-virtual {v7, v9}, Linn;->l(Ljava/lang/String;)V

    .line 53
    check-cast v4, Likq;

    iget-object v4, v4, Likq;->b:Ljava/lang/String;

    .line 54
    invoke-virtual {v7, v4}, Linn;->k(Ljava/lang/String;)V

    .line 55
    invoke-virtual {v3}, Liom;->g()Linc;

    move-result-object v4

    iput-object v4, v7, Linn;->a:Linc;

    .line 56
    invoke-virtual {v3}, Liom;->i()Llgq;

    move-result-object v4

    .line 57
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v9

    const/4 v10, 0x0

    :goto_9
    if-ge v10, v9, :cond_c

    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    .line 58
    check-cast v15, Ljava/lang/String;

    .line 59
    invoke-virtual {v7, v15}, Linn;->d(Ljava/lang/String;)V

    add-int/lit8 v10, v10, 0x1

    goto :goto_9

    .line 60
    :cond_c
    invoke-virtual {v7}, Linn;->a()Lino;

    move-result-object v4

    sget-object v24, Likz;->a:Likz;

    .line 61
    invoke-virtual {v3}, Liom;->q()Z

    move-result v7

    const/4 v9, 0x1

    if-eq v9, v7, :cond_d

    const/16 v25, 0x2

    goto :goto_a

    :cond_d
    move/from16 v25, v9

    .line 62
    :goto_a
    invoke-virtual {v3}, Liom;->o()Z

    move-result v7

    if-eq v9, v7, :cond_e

    const/16 v26, 0x2

    goto :goto_b

    :cond_e
    move/from16 v26, v9

    .line 63
    :goto_b
    invoke-virtual {v3}, Liom;->p()Z

    move-result v7

    if-eq v9, v7, :cond_f

    const/16 v27, 0x2

    goto :goto_c

    :cond_f
    move/from16 v27, v9

    .line 64
    :goto_c
    invoke-virtual {v3}, Liom;->n()Z

    move-result v7

    if-eq v9, v7, :cond_10

    const/16 v28, 0x2

    goto :goto_d

    :cond_10
    const/16 v28, 0x1

    .line 65
    :goto_d
    invoke-virtual {v3}, Liom;->b()I

    move-result v29

    new-instance v7, Lind;

    move-object/from16 v23, v7

    invoke-direct/range {v23 .. v29}, Lind;-><init>(Likz;IIIII)V

    .line 66
    invoke-virtual {v3}, Liom;->j()Ljava/io/File;

    move-result-object v9

    .line 67
    invoke-virtual {v0, v4, v7, v9}, Liri;->d(Lino;Linh;Ljava/io/File;)Lman;

    move-result-object v0
    :try_end_f
    .catch Ljava/lang/NullPointerException; {:try_start_f .. :try_end_f} :catch_0
    .catch Ljava/lang/IllegalStateException; {:try_start_f .. :try_end_f} :catch_0
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    goto :goto_e

    :catch_0
    move-exception v0

    .line 68
    :try_start_10
    invoke-static {v0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    move-result-object v0

    :goto_e
    const/4 v4, 0x1

    .line 69
    new-array v7, v4, [Lman;
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_2

    const/4 v15, 0x0

    :try_start_11
    aput-object v0, v7, v15

    .line 70
    invoke-static {v7}, Lmgb;->T([Lman;)Lngw;

    move-result-object v4

    new-instance v7, Livm;

    invoke-direct {v7, v13, v0, v8, v3}, Livm;-><init>(Livo;Lman;Ljava/lang/String;Liom;)V

    iget-object v0, v13, Livo;->c:Ljava/util/concurrent/ScheduledExecutorService;

    .line 71
    invoke-virtual {v4, v7, v0}, Lngw;->a(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    move-result-object v0

    const-class v4, Ljava/lang/Throwable;

    new-instance v7, Livn;

    invoke-direct {v7, v3}, Livn;-><init>(Liom;)V

    iget-object v8, v13, Livo;->c:Ljava/util/concurrent/ScheduledExecutorService;

    .line 72
    invoke-static {v0, v4, v7, v8}, Llxz;->h(Lman;Ljava/lang/Class;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 73
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_7

    add-int/lit8 v11, v11, 0x1

    goto :goto_11

    :catchall_0
    move-exception v0

    const/4 v15, 0x0

    .line 74
    :goto_f
    :try_start_12
    monitor-exit v4
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_1

    :try_start_13
    throw v0

    :catchall_1
    move-exception v0

    goto :goto_f

    :catchall_2
    move-exception v0

    goto :goto_10

    :catchall_3
    move-exception v0

    move-object/from16 v21, v7

    move v15, v9

    goto/16 :goto_19

    :catchall_4
    move-exception v0

    move-object/from16 v21, v7

    goto :goto_10

    :catchall_5
    move-exception v0

    move-object/from16 v21, v7

    move-object/from16 v20, v10

    :goto_10
    const/4 v15, 0x0

    goto/16 :goto_19

    :cond_11
    move/from16 v22, v4

    move-object/from16 v21, v7

    move-object/from16 v20, v10

    move-object/from16 v19, v15

    const/4 v15, 0x0

    .line 75
    sget-object v0, Lilj;->a:Llph;

    invoke-virtual {v0}, Llns;->f()Lloq;

    move-result-object v0

    .line 76
    check-cast v0, Llpe;

    const-string v4, "com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager"

    const-string v7, "downloadForActiveTasks"

    const-string v10, "ScheduledDownloadManager.java"

    const/16 v15, 0x31b

    .line 77
    invoke-interface {v0, v4, v7, v15, v10}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v0

    check-cast v0, Llpe;

    const-string v4, "Skipping download: %s, next retry: %s, now: %s"

    .line 78
    invoke-virtual {v3}, Liom;->f()Lily;

    move-result-object v3

    invoke-virtual {v3}, Lily;->e()Ljava/lang/String;

    move-result-object v3

    .line 79
    invoke-static {v8, v9}, Lina;->e(J)Ljava/lang/String;

    move-result-object v7

    .line 80
    invoke-static/range {p3 .. p4}, Lina;->e(J)Ljava/lang/String;

    move-result-object v8

    .line 81
    invoke-interface {v0, v4, v3, v7, v8}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_11
    move-object/from16 v8, p2

    move-object/from16 v3, v17

    move-object/from16 v9, v18

    move-object/from16 v15, v19

    move-object/from16 v10, v20

    move-object/from16 v7, v21

    move/from16 v4, v22

    goto/16 :goto_8

    :catchall_6
    move-exception v0

    move-object/from16 v21, v7

    goto/16 :goto_18

    :cond_12
    move-object/from16 v17, v3

    move/from16 v22, v4

    move-object/from16 v21, v7

    move-object/from16 v18, v9

    move-object/from16 v20, v10

    .line 82
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v0

    if-le v0, v14, :cond_13

    .line 83
    invoke-interface {v1, v5}, Livr;->b(Limh;)V

    .line 84
    :cond_13
    invoke-interface {v6, v2}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 85
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_14

    .line 86
    invoke-interface {v12, v5}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_7

    :cond_14
    move-object/from16 v8, p2

    move-object v0, v2

    move/from16 v2, v16

    move-object/from16 v3, v17

    move-object/from16 v9, v18

    move-object/from16 v10, v20

    move-object/from16 v7, v21

    move/from16 v4, v22

    goto :goto_12

    :catchall_7
    move-exception v0

    goto/16 :goto_19

    :cond_15
    move-object/from16 v8, p2

    move-object v0, v2

    move/from16 v2, v16

    :goto_12
    const/4 v6, 0x0

    goto/16 :goto_6

    :catchall_8
    move-exception v0

    goto/16 :goto_17

    :cond_16
    move/from16 v16, v2

    move/from16 v22, v4

    move-object/from16 v21, v7

    move-object/from16 v18, v9

    move-object/from16 v20, v10

    .line 87
    :try_start_14
    invoke-interface {v12}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v9, 0x0

    :goto_13
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1c

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Limh;

    .line 88
    invoke-interface {v1, v2}, Livr;->d(Limh;)Z

    move-result v3

    if-nez v3, :cond_17

    .line 89
    sget-object v3, Lilj;->a:Llph;

    invoke-virtual {v3}, Llpf;->l()Lloq;

    move-result-object v3

    const-string v4, "com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager"

    const-string v5, "scheduleForPending"

    const-string v6, "ScheduledDownloadManager.java"

    const/16 v7, 0x2cf

    .line 90
    invoke-interface {v3, v4, v5, v7, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v3

    check-cast v3, Llpe;

    const-string v4, "The scheduler will not schedule downloads for the unsupported scheduling parameter %s"

    invoke-interface {v3, v4, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_13

    .line 91
    :cond_17
    invoke-interface {v12, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Collection;

    if-lez v22, :cond_18

    const/4 v4, 0x1

    goto :goto_14

    :cond_18
    const/4 v4, 0x0

    .line 92
    :goto_14
    invoke-static {v4}, Lhgz;->aa(Z)V

    .line 93
    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v4

    const-wide v5, 0x7fffffffffffffffL

    :goto_15
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1a

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Liom;

    iget-wide v7, v7, Liom;->e:J

    sub-long v7, v7, p3

    cmp-long v10, v7, v5

    if-ltz v10, :cond_19

    goto :goto_15

    :cond_19
    move-wide v5, v7

    goto :goto_15

    :cond_1a
    const-wide/16 v7, 0x0

    cmp-long v4, v5, v7

    if-gez v4, :cond_1b

    move-wide v5, v7

    :cond_1b
    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 94
    invoke-virtual {v4, v5, v6}, Ljava/util/concurrent/TimeUnit;->toSeconds(J)J

    move-result-wide v4

    long-to-int v4, v4

    .line 95
    sget-object v5, Lilj;->a:Llph;

    invoke-virtual {v5}, Llns;->f()Lloq;

    move-result-object v5

    .line 96
    check-cast v5, Llpe;

    const-string v6, "com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager"

    const-string v10, "scheduleForPending"

    const-string v13, "ScheduledDownloadManager.java"

    const/16 v14, 0x2db

    .line 97
    invoke-interface {v5, v6, v10, v14, v13}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v5

    check-cast v5, Llpe;

    const-string v6, "Scheduling job with delay of %ds for %s, %d candidates"

    .line 98
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v13

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    .line 99
    invoke-interface {v5, v6, v10, v2, v13}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 100
    invoke-interface {v1, v2, v4}, Livr;->c(Limh;I)V

    .line 101
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v2
    :try_end_14
    .catch Livq; {:try_start_14 .. :try_end_14} :catch_1
    .catchall {:try_start_14 .. :try_end_14} :catchall_9

    add-int/2addr v9, v2

    goto/16 :goto_13

    :cond_1c
    move v7, v9

    move v5, v11

    move/from16 v6, v16

    goto :goto_1a

    :catchall_9
    move-exception v0

    goto :goto_16

    :catch_1
    move-exception v0

    .line 102
    :try_start_15
    sget-object v1, Livl;->a:Lilm;

    new-instance v2, Livj;

    const/4 v3, 0x1

    invoke-direct {v2, v0, v3}, Livj;-><init>(Ljava/lang/Object;I)V

    .line 103
    invoke-virtual {v1, v2}, Lilm;->c(Lihn;)V

    .line 104
    throw v0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_9

    :goto_16
    move-object/from16 v8, p2

    move v5, v11

    move/from16 v6, v16

    move-object/from16 v4, v20

    move-object/from16 v3, v21

    goto/16 :goto_20

    :catchall_a
    move-exception v0

    move/from16 v16, v2

    :goto_17
    move-object/from16 v21, v7

    move-object/from16 v18, v9

    :goto_18
    move-object/from16 v20, v10

    :goto_19
    move-object/from16 v8, p2

    move/from16 v6, v16

    move-object/from16 v4, v20

    move-object/from16 v3, v21

    const/4 v5, 0x0

    goto/16 :goto_20

    :catchall_b
    move-exception v0

    move-object/from16 v21, v7

    move-object/from16 v18, v9

    move-object/from16 v20, v10

    move-object/from16 v8, p2

    goto/16 :goto_1d

    :cond_1d
    move-object/from16 v21, v7

    move-object/from16 v18, v9

    move-object/from16 v20, v10

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    .line 105
    :goto_1a
    :try_start_16
    new-instance v0, Ljava/util/HashSet;

    .line 106
    sget-object v2, Livp;->a:Ljava/util/Set;

    invoke-direct {v0, v2}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 107
    invoke-interface/range {v21 .. v21}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1e

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Liom;

    .line 108
    invoke-static {v3}, Livp;->a(Liom;)Limh;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    goto :goto_1b

    .line 109
    :cond_1e
    sget-object v2, Lilj;->a:Llph;

    invoke-virtual {v2}, Llpf;->l()Lloq;

    move-result-object v2

    const-string v3, "com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager"

    const-string v4, "cancelTasks"

    const-string v8, "ScheduledDownloadManager.java"

    const/16 v9, 0x245

    invoke-interface {v2, v3, v4, v9, v8}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v2

    check-cast v2, Llpe;

    const-string v3, "Canceling download tasks with no pending downloads: %s"

    invoke-interface {v2, v3, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 110
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1f

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Limh;
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_c

    .line 111
    :try_start_17
    invoke-interface {v1, v3}, Livr;->a(Limh;)V
    :try_end_17
    .catch Liua; {:try_start_17 .. :try_end_17} :catch_2
    .catchall {:try_start_17 .. :try_end_17} :catchall_c

    goto :goto_1c

    :catch_2
    move-exception v0

    move-object v4, v0

    .line 112
    :try_start_18
    sget-object v0, Lilj;->a:Llph;

    invoke-virtual {v0}, Llns;->h()Lloq;

    move-result-object v0

    .line 113
    check-cast v0, Llpe;

    invoke-interface {v0, v4}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    move-result-object v0

    check-cast v0, Llpe;

    const-string v8, "com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager"

    const-string v9, "cancelTasks"

    const-string v10, "ScheduledDownloadManager.java"

    const/16 v11, 0x24a

    invoke-interface {v0, v8, v9, v11, v10}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v0

    check-cast v0, Llpe;

    const-string v8, "Failed to cancel job for params: %s"

    invoke-interface {v0, v8, v3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, Livl;->a:Lilm;

    new-instance v3, Livj;

    const/4 v8, 0x2

    invoke-direct {v3, v4, v8}, Livj;-><init>(Ljava/lang/Object;I)V

    .line 114
    invoke-virtual {v0, v3}, Lilm;->c(Lihn;)V

    goto :goto_1c

    .line 115
    :cond_1f
    invoke-interface/range {v21 .. v21}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_20

    sget-object v0, Livl;->a:Lilm;

    new-instance v1, Livi;

    invoke-direct {v1}, Livi;-><init>()V

    .line 116
    invoke-virtual {v0, v1}, Lilm;->c(Lihn;)V
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_c

    :cond_20
    move-object/from16 v1, p2

    move-object/from16 v2, p5

    move-object/from16 v3, v21

    move-object/from16 v4, v20

    .line 117
    :try_start_19
    invoke-static/range {v1 .. v7}, Livl;->c(Livo;Ljava/lang/String;Ljava/util/List;Ljava/util/Set;III)V

    sget-object v0, Lilj;->a:Llph;

    invoke-virtual {v0}, Llpf;->l()Lloq;

    move-result-object v0

    const-string v1, "com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager"

    const-string v2, "schedule"

    const-string v3, "ScheduledDownloadManager.java"

    const/16 v4, 0x1fe

    .line 118
    invoke-interface {v0, v1, v2, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v0

    check-cast v0, Llpe;

    const-string v1, "Active after scheduling: %s"

    sget-object v2, Livl;->f:Lizc;

    invoke-virtual {v2}, Lizc;->b()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v1, v3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    move-object/from16 v8, p2

    if-eqz v8, :cond_21

    .line 119
    invoke-virtual {v2, v8}, Lizc;->d(Livo;)V

    .line 120
    :cond_21
    monitor-exit v18

    return-void

    :catchall_c
    move-exception v0

    move-object/from16 v8, p2

    move-object/from16 v4, v20

    move-object/from16 v3, v21

    goto :goto_21

    :catchall_d
    move-exception v0

    move-object/from16 v21, v7

    move-object/from16 v18, v9

    move-object/from16 v20, v10

    :goto_1d
    move-object/from16 v4, v20

    goto :goto_1e

    :catchall_e
    move-exception v0

    move-object/from16 v21, v7

    move-object/from16 v18, v9

    move-object v4, v10

    :goto_1e
    move-object/from16 v3, v21

    goto :goto_1f

    :catchall_f
    move-exception v0

    move-object/from16 v18, v9

    move-object v3, v7

    move-object v4, v10

    :goto_1f
    const/4 v5, 0x0

    const/4 v6, 0x0

    :goto_20
    const/4 v7, 0x0

    :goto_21
    move-object/from16 v1, p2

    move-object/from16 v2, p5

    .line 121
    invoke-static/range {v1 .. v7}, Livl;->c(Livo;Ljava/lang/String;Ljava/util/List;Ljava/util/Set;III)V

    .line 122
    sget-object v1, Lilj;->a:Llph;

    invoke-virtual {v1}, Llpf;->l()Lloq;

    move-result-object v1

    const-string v2, "com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager"

    const-string v3, "schedule"

    const-string v4, "ScheduledDownloadManager.java"

    const/16 v5, 0x1fe

    .line 123
    invoke-interface {v1, v2, v3, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v1

    check-cast v1, Llpe;

    const-string v2, "Active after scheduling: %s"

    sget-object v3, Livl;->f:Lizc;

    invoke-virtual {v3}, Lizc;->b()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v1, v2, v4}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    if-eqz v8, :cond_22

    .line 124
    invoke-virtual {v3, v8}, Lizc;->d(Livo;)V

    .line 125
    :cond_22
    throw v0

    :catchall_10
    move-exception v0

    move-object/from16 v18, v9

    .line 126
    :goto_22
    monitor-exit v18
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_11

    throw v0

    :catchall_11
    move-exception v0

    goto :goto_22
.end method

.method private static c(Livo;Ljava/lang/String;Ljava/util/List;Ljava/util/Set;III)V
    .locals 11

    .line 1
    move-object v0, p0

    .line 2
    sget-object v1, Lilj;->a:Llph;

    .line 3
    .line 4
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    check-cast v1, Llpe;

    .line 9
    .line 10
    invoke-interface {v1}, Llpe;->S()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    goto/16 :goto_2

    .line 17
    .line 18
    :cond_0
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_6

    .line 23
    .line 24
    sget-object v1, Lilj;->a:Llph;

    .line 25
    .line 26
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Llpe;

    .line 31
    .line 32
    const-string v2, "logPendingDownloads"

    .line 33
    .line 34
    const/16 v3, 0x25f

    .line 35
    .line 36
    const-string v4, "com/google/android/libraries/micore/superpacks/scheduling/ScheduledDownloadManager"

    .line 37
    .line 38
    const-string v5, "ScheduledDownloadManager.java"

    .line 39
    .line 40
    invoke-interface {v1, v4, v2, v3, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    move-object v2, v1

    .line 45
    check-cast v2, Llpe;

    .line 46
    .line 47
    if-nez v0, :cond_1

    .line 48
    .line 49
    const-string v0, ""

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    iget-object v0, v0, Livo;->e:Limh;

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    new-instance v1, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    const-string v3, " ("

    .line 61
    .line 62
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v0, ")"

    .line 69
    .line 70
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    :goto_0
    move-object v5, v0

    .line 78
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    invoke-static/range {p5 .. p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    invoke-static/range {p6 .. p6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object v9

    .line 98
    new-instance v0, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    if-eqz v3, :cond_5

    .line 112
    .line 113
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    check-cast v3, Liom;

    .line 118
    .line 119
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    if-lez v4, :cond_2

    .line 124
    .line 125
    const-string v4, ", "

    .line 126
    .line 127
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    :cond_2
    invoke-virtual {v3}, Liom;->f()Lily;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    invoke-virtual {v4}, Lily;->e()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    sget-object v4, Livl;->f:Lizc;

    .line 142
    .line 143
    iget-object v4, v4, Lizc;->d:Ljava/lang/Object;

    .line 144
    .line 145
    invoke-virtual {v3}, Liom;->l()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v10

    .line 149
    invoke-interface {v4, v10}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v4

    .line 153
    if-eqz v4, :cond_3

    .line 154
    .line 155
    const-string v4, " @"

    .line 156
    .line 157
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    :cond_3
    move-object v4, p3

    .line 161
    invoke-interface {p3, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v10

    .line 165
    if-eqz v10, :cond_4

    .line 166
    .line 167
    const-string v10, " *"

    .line 168
    .line 169
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    :cond_4
    const-string v10, " "

    .line 173
    .line 174
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    iget-object v3, v3, Liom;->b:Lioo;

    .line 178
    .line 179
    invoke-virtual {v3}, Lioo;->m()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    goto :goto_1

    .line 187
    :cond_5
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v10

    .line 191
    const-string v3, "Scheduling: %s%s, %d started, %d paused, %d scheduled, %d pending: %s"

    .line 192
    .line 193
    move-object v4, p1

    .line 194
    invoke-interface/range {v2 .. v10}, Llpe;->O(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    :cond_6
    :goto_2
    return-void
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
.end method
