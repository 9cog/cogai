.class public final synthetic Ljiv;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljix;

.field public final synthetic b:Ljjn;

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(Ljix;Ljjn;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljiv;->a:Ljix;

    .line 5
    .line 6
    iput-object p2, p0, Ljiv;->b:Ljjn;

    .line 7
    .line 8
    iput-wide p3, p0, Ljiv;->c:J

    .line 9
    .line 10
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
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
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 26

    move-object/from16 v0, p0

    iget-object v1, v0, Ljiv;->b:Ljjn;

    move-object/from16 v2, p1

    check-cast v2, Lmsn;

    .line 1
    invoke-interface {v1}, Ljjn;->b()Ljjs;

    move-result-object v1

    .line 2
    sget-object v3, Lmsn;->a:Lmsn;

    invoke-virtual {v2, v3}, Lmnz;->equals(Ljava/lang/Object;)Z

    move-result v3

    const/4 v4, 0x4

    if-nez v3, :cond_2

    iget-object v3, v1, Ljjs;->g:Lmns;

    .line 3
    sget-object v5, Lmsp;->b:Lmnx;

    iget-object v6, v3, Lmns;->b:Lmnz;

    .line 4
    check-cast v6, Lbjj;

    iget-object v6, v6, Lbjj;->e:Lbjk;

    if-nez v6, :cond_0

    .line 5
    sget-object v6, Lbjk;->a:Lbjk;

    .line 6
    :cond_0
    invoke-virtual {v6}, Lmnz;->toBuilder()Lmns;

    move-result-object v6

    check-cast v6, Lmnu;

    invoke-virtual {v6, v5, v2}, Lmnu;->as(Lmic;Ljava/lang/Object;)V

    iget-object v2, v3, Lmns;->b:Lmnz;

    .line 7
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    move-result v2

    if-nez v2, :cond_1

    .line 8
    invoke-virtual {v3}, Lmns;->o()V

    :cond_1
    iget-object v2, v3, Lmns;->b:Lmnz;

    .line 9
    check-cast v2, Lbjj;

    invoke-virtual {v6}, Lmns;->j()Lmnz;

    move-result-object v3

    check-cast v3, Lbjk;

    .line 10
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v3, v2, Lbjj;->e:Lbjk;

    iget v3, v2, Lbjj;->b:I

    or-int/2addr v3, v4

    iput v3, v2, Lbjj;->b:I

    :cond_2
    iget-wide v2, v0, Ljiv;->c:J

    iget-object v5, v1, Ljjs;->f:Lkzi;

    .line 11
    invoke-virtual {v5}, Lkzi;->e()Z

    move-result v5

    if-eqz v5, :cond_3

    iget-object v5, v1, Ljjs;->f:Lkzi;

    .line 12
    sget-object v6, Lj$/time/Duration;->ZERO:Lj$/time/Duration;

    invoke-virtual {v5, v6}, Lkzi;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lj$/time/Duration;

    .line 13
    invoke-virtual {v5}, Lj$/time/Duration;->toNanos()J

    move-result-wide v5

    cmp-long v5, v5, v2

    if-lez v5, :cond_3

    .line 14
    invoke-static {v2, v3}, Lj$/time/Duration;->ofNanos(J)Lj$/time/Duration;

    move-result-object v5

    .line 15
    invoke-static {v5}, Lkzi;->h(Ljava/lang/Object;)Lkzi;

    move-result-object v5

    iput-object v5, v1, Ljjs;->f:Lkzi;

    .line 16
    :cond_3
    sget-object v5, Ljjp;->a:Ljava/util/concurrent/atomic/AtomicLong;

    new-instance v5, Ljjo;

    const/4 v6, 0x0

    invoke-direct {v5, v6}, Ljjo;-><init>([B)V

    sget-object v7, Ljjp;->a:Ljava/util/concurrent/atomic/AtomicLong;

    .line 17
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    move-result-wide v7

    iput-wide v7, v5, Ljjo;->a:J

    iget-byte v7, v5, Ljjo;->h:B

    const/4 v8, 0x1

    or-int/2addr v7, v8

    int-to-byte v7, v7

    iput-byte v7, v5, Ljjo;->h:B

    sget-object v7, Llmh;->a:Llgy;

    iput-object v7, v5, Ljjo;->f:Llgy;

    .line 18
    sget-object v7, Llmi;->a:Llmi;

    .line 19
    invoke-virtual {v5, v7}, Ljjo;->a(Ljava/util/Set;)V

    iget-object v7, v1, Ljjs;->g:Lmns;

    .line 20
    invoke-virtual {v7}, Lmns;->j()Lmnz;

    move-result-object v7

    check-cast v7, Lbjj;

    sget-object v9, Lbjj;->a:Lbjj;

    .line 21
    invoke-virtual {v9, v7}, Lmnz;->createBuilder(Lmnz;)Lmns;

    move-result-object v7

    new-instance v9, Llgu;

    .line 22
    invoke-direct {v9}, Llgu;-><init>()V

    iget-object v10, v1, Ljjs;->b:Ljava/util/Map;

    .line 23
    invoke-interface {v10}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v10

    invoke-interface {v10}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_0
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_4

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/Map$Entry;

    .line 24
    invoke-interface {v11}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    invoke-interface {v11}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/Collection;

    invoke-static {v11}, Llhz;->G(Ljava/util/Collection;)Llhz;

    move-result-object v11

    invoke-virtual {v9, v12, v11}, Llgu;->h(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    .line 25
    :cond_4
    invoke-virtual {v9}, Llgu;->d()Llgy;

    move-result-object v9

    iput-object v9, v5, Ljjo;->f:Llgy;

    iget-object v9, v1, Ljjs;->a:Ljje;

    iput-object v9, v5, Ljjo;->e:Ljje;

    iget-object v9, v1, Ljjs;->c:Ljava/util/Set;

    .line 26
    invoke-virtual {v5, v9}, Ljjo;->a(Ljava/util/Set;)V

    .line 27
    sget-object v9, Lbjn;->a:Lbjn;

    .line 28
    invoke-virtual {v9}, Lmnz;->createBuilder()Lmns;

    move-result-object v9

    .line 29
    sget-object v10, Lbjl;->a:Lbjl;

    .line 30
    invoke-virtual {v10}, Lmnz;->createBuilder()Lmns;

    move-result-object v10

    iget-object v11, v1, Ljjs;->a:Ljje;

    invoke-virtual {v11}, Ljje;->a()I

    move-result v11

    iget-object v12, v10, Lmns;->b:Lmnz;

    .line 31
    invoke-virtual {v12}, Lmnz;->isMutable()Z

    move-result v12

    if-nez v12, :cond_5

    .line 32
    invoke-virtual {v10}, Lmns;->o()V

    :cond_5
    iget-object v12, v10, Lmns;->b:Lmnz;

    .line 33
    check-cast v12, Lbjl;

    iget v13, v12, Lbjl;->b:I

    or-int/lit8 v13, v13, 0x2

    iput v13, v12, Lbjl;->b:I

    iput v11, v12, Lbjl;->c:I

    iget-object v11, v9, Lmns;->b:Lmnz;

    .line 34
    invoke-virtual {v11}, Lmnz;->isMutable()Z

    move-result v11

    if-nez v11, :cond_6

    .line 35
    invoke-virtual {v9}, Lmns;->o()V

    :cond_6
    iget-object v11, v9, Lmns;->b:Lmnz;

    .line 36
    check-cast v11, Lbjn;

    invoke-virtual {v10}, Lmns;->j()Lmnz;

    move-result-object v10

    check-cast v10, Lbjl;

    .line 37
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v10, v11, Lbjn;->d:Lbjl;

    iget v10, v11, Lbjn;->b:I

    or-int/lit8 v10, v10, 0x8

    iput v10, v11, Lbjn;->b:I

    iget-object v10, v9, Lmns;->b:Lmnz;

    .line 38
    invoke-virtual {v10}, Lmnz;->isMutable()Z

    move-result v10

    if-nez v10, :cond_7

    .line 39
    invoke-virtual {v9}, Lmns;->o()V

    :cond_7
    iget-object v10, v9, Lmns;->b:Lmnz;

    .line 40
    check-cast v10, Lbjn;

    iput v8, v10, Lbjn;->c:I

    iget v11, v10, Lbjn;->b:I

    or-int/2addr v11, v8

    iput v11, v10, Lbjn;->b:I

    iget-object v10, v7, Lmns;->b:Lmnz;

    .line 41
    invoke-virtual {v10}, Lmnz;->isMutable()Z

    move-result v10

    if-nez v10, :cond_8

    .line 42
    invoke-virtual {v7}, Lmns;->o()V

    :cond_8
    iget-object v10, v7, Lmns;->b:Lmnz;

    .line 43
    check-cast v10, Lbjj;

    invoke-virtual {v9}, Lmns;->j()Lmnz;

    move-result-object v9

    check-cast v9, Lbjn;

    .line 44
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v9, v10, Lbjj;->c:Lbjn;

    iget v9, v10, Lbjj;->b:I

    or-int/2addr v9, v8

    iput v9, v10, Lbjj;->b:I

    iget-object v9, v1, Ljjs;->d:Lkzi;

    .line 45
    invoke-virtual {v9}, Lkzi;->e()Z

    move-result v9

    if-eqz v9, :cond_c

    .line 46
    sget-object v9, Lmxh;->a:Lmxh;

    .line 47
    invoke-virtual {v9}, Lmnz;->createBuilder()Lmns;

    move-result-object v9

    iget-object v10, v1, Ljjs;->d:Lkzi;

    .line 48
    invoke-virtual {v10}, Lkzi;->b()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Integer;

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v10

    iget-object v11, v9, Lmns;->b:Lmnz;

    .line 49
    invoke-virtual {v11}, Lmnz;->isMutable()Z

    move-result v11

    if-nez v11, :cond_9

    .line 50
    invoke-virtual {v9}, Lmns;->o()V

    :cond_9
    iget-object v11, v9, Lmns;->b:Lmnz;

    .line 51
    check-cast v11, Lmxh;

    iget v12, v11, Lmxh;->b:I

    or-int/2addr v12, v8

    iput v12, v11, Lmxh;->b:I

    iput v10, v11, Lmxh;->c:I

    .line 52
    sget-object v10, Lmxi;->a:Lmxi;

    .line 53
    invoke-virtual {v10}, Lmnz;->createBuilder()Lmns;

    move-result-object v10

    check-cast v10, Lmnu;

    iget-object v11, v10, Lmns;->b:Lmnz;

    .line 54
    invoke-virtual {v11}, Lmnz;->isMutable()Z

    move-result v11

    if-nez v11, :cond_a

    .line 55
    invoke-virtual {v10}, Lmns;->o()V

    :cond_a
    iget-object v11, v10, Lmnu;->b:Lmnz;

    .line 56
    check-cast v11, Lmxi;

    invoke-virtual {v9}, Lmns;->j()Lmnz;

    move-result-object v9

    check-cast v9, Lmxh;

    .line 57
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v9, v11, Lmxi;->d:Lmxh;

    iget v9, v11, Lmxi;->b:I

    or-int/lit8 v9, v9, 0x2

    iput v9, v11, Lmxi;->b:I

    iget-object v9, v7, Lmns;->b:Lmnz;

    .line 58
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    move-result v9

    if-nez v9, :cond_b

    .line 59
    invoke-virtual {v7}, Lmns;->o()V

    :cond_b
    iget-object v9, v7, Lmns;->b:Lmnz;

    .line 60
    check-cast v9, Lbjj;

    invoke-virtual {v10}, Lmns;->j()Lmnz;

    move-result-object v10

    check-cast v10, Lmxi;

    .line 61
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v10, v9, Lbjj;->d:Lmxi;

    iget v10, v9, Lbjj;->b:I

    or-int/lit8 v10, v10, 0x2

    iput v10, v9, Lbjj;->b:I

    :cond_c
    iget-byte v9, v5, Ljjo;->h:B

    or-int/lit8 v9, v9, 0x2

    int-to-byte v9, v9

    iput-byte v9, v5, Ljjo;->h:B

    iget-object v9, v1, Ljjs;->f:Lkzi;

    .line 62
    invoke-virtual {v9}, Lkzi;->e()Z

    move-result v9

    if-eqz v9, :cond_e

    iget-object v9, v1, Ljjs;->f:Lkzi;

    .line 63
    invoke-virtual {v9}, Lkzi;->b()Ljava/lang/Object;

    move-result-object v9

    .line 64
    invoke-static {v9}, Lkzi;->h(Ljava/lang/Object;)Lkzi;

    move-result-object v9

    iput-object v9, v5, Ljjo;->c:Lkzi;

    .line 65
    sget-object v9, Lmxi;->a:Lmxi;

    .line 66
    invoke-virtual {v9}, Lmnz;->createBuilder()Lmns;

    move-result-object v9

    check-cast v9, Lmnu;

    iget-object v10, v1, Ljjs;->f:Lkzi;

    .line 67
    invoke-virtual {v10}, Lkzi;->b()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lj$/time/Duration;

    invoke-virtual {v10}, Lj$/time/Duration;->toNanos()J

    move-result-wide v10

    invoke-static {v10, v11}, Lmrc;->c(J)Lmqg;

    move-result-object v10

    iget-object v11, v9, Lmns;->b:Lmnz;

    .line 68
    invoke-virtual {v11}, Lmnz;->isMutable()Z

    move-result v11

    if-nez v11, :cond_d

    .line 69
    invoke-virtual {v9}, Lmns;->o()V

    :cond_d
    iget-object v11, v9, Lmnu;->b:Lmnz;

    .line 70
    check-cast v11, Lmxi;

    .line 71
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v10, v11, Lmxi;->c:Lmqg;

    iget v10, v11, Lmxi;->b:I

    or-int/2addr v10, v8

    iput v10, v11, Lmxi;->b:I

    .line 72
    invoke-virtual {v9}, Lmns;->j()Lmnz;

    move-result-object v9

    check-cast v9, Lmxi;

    .line 73
    invoke-virtual {v7, v9}, Lmns;->s(Lmxi;)V

    :cond_e
    iput-object v7, v5, Ljjo;->i:Lmns;

    iget-object v1, v1, Ljjs;->e:Lkzi;

    if-eqz v1, :cond_51

    .line 74
    iput-object v1, v5, Ljjo;->b:Lkzi;

    iget-byte v1, v5, Ljjo;->h:B

    const/4 v7, 0x3

    if-ne v1, v7, :cond_4a

    iget-object v15, v5, Ljjo;->e:Ljje;

    if-eqz v15, :cond_4a

    iget-object v1, v5, Ljjo;->i:Lmns;

    if-eqz v1, :cond_4a

    iget-object v14, v5, Ljjo;->f:Llgy;

    if-eqz v14, :cond_4a

    iget-object v13, v5, Ljjo;->g:Llhz;

    if-nez v13, :cond_f

    goto/16 :goto_13

    .line 75
    :cond_f
    new-instance v12, Ljjp;

    iget-wide v10, v5, Ljjo;->a:J

    iget-object v9, v5, Ljjo;->b:Lkzi;

    iget-object v6, v5, Ljjo;->c:Lkzi;

    iget-object v5, v5, Ljjo;->d:Lkzi;

    move-object/from16 v16, v9

    move-object v9, v12

    move-object v7, v12

    move-object/from16 v12, v16

    move-object/from16 v18, v13

    move-object v13, v6

    move-object v6, v14

    move-object v14, v5

    move-object/from16 v16, v1

    move-object/from16 v17, v6

    invoke-direct/range {v9 .. v18}, Ljjp;-><init>(JLkzi;Lkzi;Lkzi;Ljje;Lmns;Llgy;Llhz;)V

    iget-object v1, v7, Ljjp;->c:Lkzi;

    .line 76
    invoke-virtual {v1}, Lkzi;->e()Z

    move-result v1

    if-nez v1, :cond_11

    iget-object v1, v7, Ljjp;->h:Lmns;

    .line 77
    sget-object v5, Lmxi;->a:Lmxi;

    .line 78
    invoke-virtual {v5}, Lmnz;->createBuilder()Lmns;

    move-result-object v5

    check-cast v5, Lmnu;

    .line 79
    invoke-static {v2, v3}, Lmrc;->c(J)Lmqg;

    move-result-object v2

    iget-object v3, v5, Lmns;->b:Lmnz;

    .line 80
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_10

    .line 81
    invoke-virtual {v5}, Lmns;->o()V

    :cond_10
    iget-object v3, v5, Lmnu;->b:Lmnz;

    .line 82
    check-cast v3, Lmxi;

    .line 83
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v2, v3, Lmxi;->c:Lmqg;

    iget v2, v3, Lmxi;->b:I

    or-int/2addr v2, v8

    iput v2, v3, Lmxi;->b:I

    .line 84
    invoke-virtual {v5}, Lmns;->j()Lmnz;

    move-result-object v2

    check-cast v2, Lmxi;

    .line 85
    invoke-virtual {v1, v2}, Lmns;->s(Lmxi;)V

    :cond_11
    iget-object v0, v0, Ljiv;->a:Ljix;

    new-instance v1, Ljava/util/HashSet;

    .line 86
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    iget-object v2, v0, Ljix;->b:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iget-object v3, v0, Ljix;->e:Ljjb;

    iget-object v3, v3, Ljjb;->d:Llhz;

    .line 87
    invoke-virtual {v3}, Llhz;->br()Llnq;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_12

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljjm;

    .line 88
    invoke-interface {v5}, Ljjm;->a()V

    goto :goto_1

    :cond_12
    iget-object v3, v0, Ljix;->d:Llhz;

    .line 89
    invoke-virtual {v3}, Llhz;->br()Llnq;

    move-result-object v3

    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_13

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljjl;

    .line 90
    invoke-interface {v5}, Ljjl;->a()V

    goto :goto_2

    .line 91
    :cond_13
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    iget-object v2, v0, Ljix;->g:Ljis;

    move-object v3, v2

    check-cast v3, Ljja;

    iget-object v5, v3, Ljja;->e:Ljjw;

    .line 92
    invoke-virtual {v5, v7}, Ljjw;->a(Ljjp;)Lkzi;

    move-result-object v5

    invoke-virtual {v5}, Lkzi;->e()Z

    move-result v6

    if-nez v6, :cond_14

    sget-object v2, Llmi;->a:Llmi;

    move-object/from16 v19, v0

    move-object/from16 v20, v1

    goto/16 :goto_e

    .line 93
    :cond_14
    invoke-virtual {v5}, Lkzi;->b()Ljava/lang/Object;

    move-result-object v5

    new-instance v6, Llgl;

    .line 94
    invoke-direct {v6}, Llgl;-><init>()V

    new-instance v7, Ljjy;

    invoke-direct {v7}, Ljjy;-><init>()V

    .line 95
    sget v9, Llgq;->d:I

    .line 96
    sget-object v9, Llmc;->a:Llgq;

    .line 97
    invoke-virtual {v7, v9}, Ljjy;->a(Llgq;)V

    const/4 v9, 0x0

    iput-boolean v9, v7, Ljjy;->a:Z

    iput-byte v8, v7, Ljjy;->b:B

    sget-object v10, Llmi;->a:Llmi;

    .line 98
    invoke-virtual {v7, v10}, Ljjy;->b(Ljava/util/Set;)V

    .line 99
    sget-object v10, Losl;->a:Losl;

    .line 100
    invoke-virtual {v10}, Lmnz;->createBuilder()Lmns;

    move-result-object v10

    .line 101
    check-cast v5, Ljjv;

    .line 102
    invoke-static {v5}, Ljja;->a(Ljjv;)Ljjj;

    .line 103
    invoke-static {v5}, Ljja;->a(Ljjv;)Ljjj;

    move-result-object v11

    iget v11, v11, Ljjj;->a:I

    if-eq v11, v8, :cond_18

    .line 104
    sget-object v12, Losk;->a:Losk;

    .line 105
    invoke-virtual {v12}, Lmnz;->createBuilder()Lmns;

    move-result-object v12

    iget v13, v3, Ljja;->d:I

    iget-object v14, v12, Lmns;->b:Lmnz;

    .line 106
    invoke-virtual {v14}, Lmnz;->isMutable()Z

    move-result v14

    if-nez v14, :cond_15

    .line 107
    invoke-virtual {v12}, Lmns;->o()V

    :cond_15
    iget-object v14, v12, Lmns;->b:Lmnz;

    .line 108
    move-object v15, v14

    check-cast v15, Losk;

    iget v9, v15, Losk;->b:I

    or-int/2addr v9, v8

    iput v9, v15, Losk;->b:I

    iput v13, v15, Losk;->c:I

    .line 109
    invoke-virtual {v14}, Lmnz;->isMutable()Z

    move-result v9

    if-nez v9, :cond_16

    .line 110
    invoke-virtual {v12}, Lmns;->o()V

    :cond_16
    iget-object v9, v12, Lmns;->b:Lmnz;

    .line 111
    check-cast v9, Losk;

    add-int/lit8 v13, v11, -0x1

    iput v13, v9, Losk;->d:I

    iget v13, v9, Losk;->b:I

    or-int/lit8 v13, v13, 0x2

    iput v13, v9, Losk;->b:I

    iget-object v9, v10, Lmns;->b:Lmnz;

    .line 112
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    move-result v9

    if-nez v9, :cond_17

    .line 113
    invoke-virtual {v10}, Lmns;->o()V

    :cond_17
    iget-object v9, v10, Lmns;->b:Lmnz;

    .line 114
    check-cast v9, Losl;

    invoke-virtual {v12}, Lmns;->j()Lmnz;

    move-result-object v12

    check-cast v12, Losk;

    .line 115
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v12, v9, Losl;->j:Losk;

    iget v12, v9, Losl;->b:I

    or-int/lit8 v12, v12, 0x40

    iput v12, v9, Losl;->b:I

    goto :goto_3

    .line 116
    :cond_18
    iget-object v9, v10, Lmns;->b:Lmnz;

    .line 117
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    move-result v9

    if-nez v9, :cond_19

    .line 118
    invoke-virtual {v10}, Lmns;->o()V

    :cond_19
    iget-object v9, v10, Lmns;->b:Lmnz;

    .line 119
    check-cast v9, Losl;

    iget v12, v9, Losl;->b:I

    or-int/2addr v12, v4

    iput v12, v9, Losl;->b:I

    const/16 v12, 0x689

    iput v12, v9, Losl;->f:I

    .line 120
    :goto_3
    iget-object v9, v5, Ljjv;->a:Llgq;

    new-instance v12, Ljava/util/HashSet;

    .line 121
    invoke-direct {v12}, Ljava/util/HashSet;-><init>()V

    new-instance v13, Ljava/util/HashMap;

    .line 122
    invoke-direct {v13}, Ljava/util/HashMap;-><init>()V

    .line 123
    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v14

    const/4 v15, 0x0

    :goto_4
    if-ge v15, v14, :cond_29

    invoke-interface {v9, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v16

    .line 124
    move-object/from16 v4, v16

    check-cast v4, Ljjp;

    iget-object v8, v4, Ljjp;->b:Lkzi;

    .line 125
    invoke-virtual {v4}, Ljjp;->a()Ljji;

    iget-object v8, v4, Ljjp;->h:Lmns;

    .line 126
    invoke-virtual {v8}, Lmns;->j()Lmnz;

    move-result-object v8

    check-cast v8, Lbjj;

    move/from16 v18, v14

    sget-object v14, Lbjj;->a:Lbjj;

    .line 127
    invoke-virtual {v14, v8}, Lmnz;->createBuilder(Lmnz;)Lmns;

    move-result-object v8

    sget-object v14, Lbjl;->a:Lbjl;

    .line 128
    invoke-virtual {v14}, Lmnz;->createBuilder()Lmns;

    move-result-object v14

    .line 129
    invoke-virtual {v4}, Ljjp;->a()Ljji;

    move-result-object v19

    move-object/from16 v20, v1

    invoke-virtual/range {v19 .. v19}, Ljji;->a()I

    move-result v1

    move-object/from16 v19, v0

    const/4 v0, 0x1

    if-eq v1, v0, :cond_1b

    if-eq v11, v1, :cond_1b

    iget-object v0, v14, Lmns;->b:Lmnz;

    .line 130
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    move-result v0

    if-nez v0, :cond_1a

    .line 131
    invoke-virtual {v14}, Lmns;->o()V

    :cond_1a
    iget-object v0, v14, Lmns;->b:Lmnz;

    .line 132
    check-cast v0, Lbjl;

    add-int/lit8 v1, v1, -0x1

    iput v1, v0, Lbjl;->d:I

    iget v1, v0, Lbjl;->b:I

    const/16 v17, 0x4

    or-int/lit8 v1, v1, 0x4

    iput v1, v0, Lbjl;->b:I

    :cond_1b
    iget-object v0, v4, Ljjp;->f:Llgy;

    .line 133
    invoke-virtual {v0}, Llgy;->p()Llhz;

    move-result-object v0

    invoke-virtual {v0}, Llhz;->br()Llnq;

    move-result-object v0

    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_20

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    move-object/from16 v21, v0

    iget-object v0, v4, Ljjp;->f:Llgy;

    .line 134
    invoke-virtual {v0, v1}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Set;

    if-eqz v0, :cond_1f

    .line 135
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v22

    if-eqz v22, :cond_1f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v22

    move-object/from16 v23, v0

    move-object/from16 v0, v22

    check-cast v0, Ljava/lang/String;

    move/from16 v22, v11

    new-instance v11, Ljiz;

    .line 136
    invoke-direct {v11, v1, v0}, Ljiz;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 137
    invoke-interface {v13, v11}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1c

    .line 138
    invoke-interface {v13}, Ljava/util/Map;->size()I

    move-result v0

    const/16 v16, 0x1

    add-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {v13, v11, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    :cond_1c
    invoke-interface {v13, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iget-object v11, v14, Lmns;->b:Lmnz;

    .line 140
    invoke-virtual {v11}, Lmnz;->isMutable()Z

    move-result v11

    if-nez v11, :cond_1d

    .line 141
    invoke-virtual {v14}, Lmns;->o()V

    :cond_1d
    iget-object v11, v14, Lmns;->b:Lmnz;

    .line 142
    check-cast v11, Lbjl;

    move-object/from16 v24, v1

    iget-object v1, v11, Lbjl;->e:Lmof;

    .line 143
    invoke-interface {v1}, Lmof;->c()Z

    move-result v25

    if-nez v25, :cond_1e

    .line 144
    invoke-static {v1}, Lmnz;->mutableCopy(Lmof;)Lmof;

    move-result-object v1

    iput-object v1, v11, Lbjl;->e:Lmof;

    :cond_1e
    iget-object v1, v11, Lbjl;->e:Lmof;

    .line 145
    invoke-interface {v1, v0}, Lmof;->g(I)V

    move/from16 v11, v22

    move-object/from16 v0, v23

    move-object/from16 v1, v24

    goto :goto_6

    :cond_1f
    move-object/from16 v0, v21

    goto :goto_5

    :cond_20
    move/from16 v22, v11

    iget-object v0, v14, Lmns;->b:Lmnz;

    .line 146
    check-cast v0, Lbjl;

    iget v0, v0, Lbjl;->b:I

    and-int/lit8 v1, v0, 0x1

    if-eqz v1, :cond_21

    goto :goto_7

    :cond_21
    and-int/lit8 v0, v0, 0x4

    if-nez v0, :cond_22

    .line 147
    iget-object v0, v4, Ljjp;->f:Llgy;

    .line 148
    invoke-virtual {v0}, Llgy;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_26

    .line 149
    :cond_22
    :goto_7
    sget-object v0, Lbjn;->a:Lbjn;

    .line 150
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    move-result-object v0

    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 151
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    move-result v1

    if-nez v1, :cond_23

    .line 152
    invoke-virtual {v0}, Lmns;->o()V

    :cond_23
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 153
    check-cast v1, Lbjn;

    invoke-virtual {v14}, Lmns;->j()Lmnz;

    move-result-object v11

    check-cast v11, Lbjl;

    .line 154
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v11, v1, Lbjn;->d:Lbjl;

    iget v11, v1, Lbjn;->b:I

    or-int/lit8 v11, v11, 0x8

    iput v11, v1, Lbjn;->b:I

    .line 155
    invoke-virtual {v0}, Lmns;->k()Lmnz;

    move-result-object v0

    check-cast v0, Lbjn;

    iget-object v1, v8, Lmns;->b:Lmnz;

    .line 156
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    move-result v1

    if-nez v1, :cond_24

    .line 157
    invoke-virtual {v8}, Lmns;->o()V

    :cond_24
    iget-object v1, v8, Lmns;->b:Lmnz;

    .line 158
    check-cast v1, Lbjj;

    .line 159
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v11, v1, Lbjj;->c:Lbjn;

    if-eqz v11, :cond_25

    sget-object v14, Lbjn;->a:Lbjn;

    if-eq v11, v14, :cond_25

    .line 160
    invoke-virtual {v14, v11}, Lmnz;->createBuilder(Lmnz;)Lmns;

    move-result-object v11

    .line 161
    invoke-virtual {v11, v0}, Lmns;->q(Lmnz;)V

    invoke-virtual {v11}, Lmns;->k()Lmnz;

    move-result-object v0

    check-cast v0, Lbjn;

    iput-object v0, v1, Lbjj;->c:Lbjn;

    goto :goto_8

    .line 162
    :cond_25
    iput-object v0, v1, Lbjj;->c:Lbjn;

    .line 163
    :goto_8
    iget v0, v1, Lbjj;->b:I

    const/4 v11, 0x1

    or-int/2addr v0, v11

    iput v0, v1, Lbjj;->b:I

    :cond_26
    iget-object v0, v4, Ljjp;->d:Lkzi;

    .line 164
    invoke-virtual {v8}, Lmns;->j()Lmnz;

    move-result-object v0

    check-cast v0, Lbjj;

    iget-object v1, v10, Lmns;->b:Lmnz;

    .line 165
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    move-result v1

    if-nez v1, :cond_27

    .line 166
    invoke-virtual {v10}, Lmns;->o()V

    :cond_27
    iget-object v1, v10, Lmns;->b:Lmnz;

    .line 167
    check-cast v1, Losl;

    .line 168
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v8, v1, Losl;->d:Lmoo;

    .line 169
    invoke-interface {v8}, Lmoo;->c()Z

    move-result v11

    if-nez v11, :cond_28

    .line 170
    invoke-static {v8}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    move-result-object v8

    iput-object v8, v1, Losl;->d:Lmoo;

    :cond_28
    iget-object v1, v1, Losl;->d:Lmoo;

    .line 171
    invoke-interface {v1, v0}, Lmoo;->add(Ljava/lang/Object;)Z

    iget-object v0, v4, Ljjp;->g:Llhz;

    .line 172
    invoke-interface {v12, v0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    add-int/lit8 v15, v15, 0x1

    move/from16 v14, v18

    move-object/from16 v0, v19

    move-object/from16 v1, v20

    move/from16 v11, v22

    const/4 v4, 0x4

    const/4 v8, 0x1

    goto/16 :goto_4

    :cond_29
    move-object/from16 v19, v0

    move-object/from16 v20, v1

    .line 173
    iget v0, v5, Ljjv;->b:I

    iget-object v1, v10, Lmns;->b:Lmnz;

    .line 174
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    move-result v1

    if-nez v1, :cond_2a

    .line 175
    invoke-virtual {v10}, Lmns;->o()V

    :cond_2a
    iget-object v1, v10, Lmns;->b:Lmnz;

    .line 176
    check-cast v1, Losl;

    add-int/lit8 v4, v0, -0x1

    if-eqz v0, :cond_49

    iput v4, v1, Losl;->c:I

    iget v0, v1, Losl;->b:I

    const/4 v4, 0x1

    or-int/2addr v0, v4

    iput v0, v1, Losl;->b:I

    const/4 v0, 0x0

    .line 177
    invoke-virtual {v9, v0}, Llgq;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljjp;

    .line 178
    invoke-static {v9}, Lhgz;->v(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljjp;

    .line 179
    invoke-virtual {v0}, Ljjp;->b()Ljjk;

    move-result-object v4

    move-object v8, v4

    check-cast v8, Ljjd;

    iget v9, v8, Ljjd;->s:I

    .line 180
    iget v9, v5, Ljjv;->b:I

    const/4 v11, 0x3

    if-eq v9, v11, :cond_2c

    iget-object v9, v1, Ljjp;->h:Lmns;

    .line 181
    invoke-virtual {v9}, Lmns;->j()Lmnz;

    move-result-object v9

    check-cast v9, Lbjj;

    iget-object v11, v10, Lmns;->b:Lmnz;

    .line 182
    invoke-virtual {v11}, Lmnz;->isMutable()Z

    move-result v11

    if-nez v11, :cond_2b

    .line 183
    invoke-virtual {v10}, Lmns;->o()V

    :cond_2b
    iget-object v11, v10, Lmns;->b:Lmnz;

    .line 184
    check-cast v11, Losl;

    .line 185
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v9, v11, Losl;->g:Lbjj;

    iget v9, v11, Losl;->b:I

    or-int/lit8 v9, v9, 0x8

    iput v9, v11, Losl;->b:I

    .line 186
    :cond_2c
    iget v9, v5, Ljjv;->b:I

    const/4 v11, 0x4

    if-eq v9, v11, :cond_2f

    iget-object v9, v0, Ljjp;->h:Lmns;

    .line 187
    invoke-virtual {v9}, Lmns;->j()Lmnz;

    move-result-object v9

    check-cast v9, Lbjj;

    iget-object v11, v10, Lmns;->b:Lmnz;

    .line 188
    invoke-virtual {v11}, Lmnz;->isMutable()Z

    move-result v11

    if-nez v11, :cond_2d

    .line 189
    invoke-virtual {v10}, Lmns;->o()V

    :cond_2d
    iget-object v11, v10, Lmns;->b:Lmnz;

    .line 190
    move-object v13, v11

    check-cast v13, Losl;

    .line 191
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v9, v13, Losl;->h:Lbjj;

    iget v9, v13, Losl;->b:I

    or-int/lit8 v9, v9, 0x10

    iput v9, v13, Losl;->b:I

    .line 192
    iget v8, v8, Ljjd;->s:I

    .line 193
    invoke-virtual {v11}, Lmnz;->isMutable()Z

    move-result v9

    if-nez v9, :cond_2e

    .line 194
    invoke-virtual {v10}, Lmns;->o()V

    :cond_2e
    iget-object v9, v10, Lmns;->b:Lmnz;

    .line 195
    check-cast v9, Losl;

    iget v11, v9, Losl;->b:I

    or-int/lit8 v11, v11, 0x2

    iput v11, v9, Losl;->b:I

    iput v8, v9, Losl;->e:I

    goto :goto_9

    .line 196
    :cond_2f
    invoke-virtual {v1}, Ljjp;->d()Z

    move-result v8

    if-nez v8, :cond_31

    .line 197
    invoke-virtual {v1}, Ljjp;->b()Ljjk;

    move-result-object v4

    move-object v8, v4

    check-cast v8, Ljjd;

    iget v8, v8, Ljjd;->s:I

    iget-object v9, v10, Lmns;->b:Lmnz;

    .line 198
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    move-result v9

    if-nez v9, :cond_30

    .line 199
    invoke-virtual {v10}, Lmns;->o()V

    :cond_30
    iget-object v9, v10, Lmns;->b:Lmnz;

    .line 200
    check-cast v9, Losl;

    iget v11, v9, Losl;->b:I

    or-int/lit8 v11, v11, 0x2

    iput v11, v9, Losl;->b:I

    iput v8, v9, Losl;->e:I

    goto :goto_9

    :cond_31
    iget-object v8, v10, Lmns;->b:Lmnz;

    .line 201
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    move-result v8

    if-nez v8, :cond_32

    .line 202
    invoke-virtual {v10}, Lmns;->o()V

    :cond_32
    iget-object v8, v10, Lmns;->b:Lmnz;

    .line 203
    check-cast v8, Losl;

    iget v9, v8, Losl;->b:I

    or-int/lit8 v9, v9, 0x2

    iput v9, v8, Losl;->b:I

    const/4 v9, 0x1

    iput v9, v8, Losl;->e:I

    :goto_9
    if-eqz v4, :cond_48

    .line 204
    iput-object v4, v7, Ljjy;->e:Ljava/lang/Object;

    .line 205
    iget v4, v5, Ljjv;->b:I

    const/4 v5, 0x3

    if-eq v4, v5, :cond_39

    const/4 v5, 0x4

    if-eq v4, v5, :cond_39

    iget-object v1, v1, Ljjp;->h:Lmns;

    iget-object v1, v1, Lmns;->b:Lmnz;

    .line 206
    check-cast v1, Lbjj;

    iget-object v1, v1, Lbjj;->d:Lmxi;

    if-nez v1, :cond_33

    .line 207
    sget-object v1, Lmxi;->a:Lmxi;

    :cond_33
    iget-object v1, v1, Lmxi;->c:Lmqg;

    if-nez v1, :cond_34

    .line 208
    sget-object v1, Lmqg;->a:Lmqg;

    :cond_34
    iget-object v0, v0, Ljjp;->h:Lmns;

    iget-object v0, v0, Lmns;->b:Lmnz;

    .line 209
    check-cast v0, Lbjj;

    iget-object v0, v0, Lbjj;->d:Lmxi;

    if-nez v0, :cond_35

    sget-object v0, Lmxi;->a:Lmxi;

    :cond_35
    iget-object v0, v0, Lmxi;->c:Lmqg;

    if-nez v0, :cond_36

    sget-object v0, Lmqg;->a:Lmqg;

    .line 210
    :cond_36
    invoke-static {v1}, Lmrc;->e(Lmqg;)V

    .line 211
    invoke-static {v0}, Lmrc;->e(Lmqg;)V

    iget-wide v4, v0, Lmqg;->b:J

    iget-wide v8, v1, Lmqg;->b:J

    .line 212
    invoke-static {v4, v5, v8, v9}, Lmgb;->ai(JJ)J

    move-result-wide v4

    iget v0, v0, Lmqg;->c:I

    iget v1, v1, Lmqg;->c:I

    int-to-long v8, v0

    int-to-long v13, v1

    sub-long/2addr v8, v13

    long-to-int v11, v8

    int-to-long v13, v11

    cmp-long v8, v8, v13

    if-nez v8, :cond_38

    .line 213
    invoke-static {v4, v5, v11}, Lmra;->b(JI)Lmnj;

    move-result-object v0

    iget-object v1, v10, Lmns;->b:Lmnz;

    .line 214
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    move-result v1

    if-nez v1, :cond_37

    .line 215
    invoke-virtual {v10}, Lmns;->o()V

    :cond_37
    iget-object v1, v10, Lmns;->b:Lmnz;

    .line 216
    check-cast v1, Losl;

    .line 217
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v0, v1, Losl;->i:Lmnj;

    iget v0, v1, Losl;->b:I

    or-int/lit8 v0, v0, 0x20

    iput v0, v1, Losl;->b:I

    goto :goto_a

    .line 218
    :cond_38
    new-instance v2, Ljava/lang/ArithmeticException;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "overflow: checkedSubtract("

    .line 219
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", "

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/ArithmeticException;-><init>(Ljava/lang/String;)V

    throw v2

    .line 220
    :cond_39
    :goto_a
    invoke-virtual {v10}, Lmns;->j()Lmnz;

    move-result-object v0

    check-cast v0, Losl;

    if-eqz v0, :cond_47

    .line 221
    iput-object v0, v7, Ljjy;->c:Ljava/lang/Object;

    .line 222
    invoke-virtual {v7, v12}, Ljjy;->b(Ljava/util/Set;)V

    .line 223
    invoke-virtual {v6}, Llgl;->g()Llgq;

    move-result-object v0

    invoke-virtual {v7, v0}, Ljjy;->a(Llgq;)V

    iget-byte v0, v7, Ljjy;->b:B

    const/4 v1, 0x1

    if-ne v0, v1, :cond_41

    iget-object v0, v7, Ljjy;->c:Ljava/lang/Object;

    if-eqz v0, :cond_41

    iget-object v1, v7, Ljjy;->d:Ljava/lang/Object;

    if-eqz v1, :cond_41

    iget-object v11, v7, Ljjy;->e:Ljava/lang/Object;

    if-eqz v11, :cond_41

    iget-object v4, v7, Ljjy;->f:Llgh;

    if-nez v4, :cond_3a

    goto/16 :goto_12

    .line 224
    :cond_3a
    new-instance v5, Ljjz;

    move-object v13, v4

    check-cast v13, Llgq;

    move-object v10, v1

    check-cast v10, Llhz;

    move-object v9, v0

    check-cast v9, Losl;

    const/4 v12, 0x0

    move-object v8, v5

    invoke-direct/range {v8 .. v13}, Ljjz;-><init>(Losl;Llhz;Ljjk;ZLlgq;)V

    .line 225
    invoke-static {v0}, Lkzi;->h(Ljava/lang/Object;)Lkzi;

    const-string v0, "AppFlow not set."

    const/4 v1, 0x1

    .line 226
    invoke-static {v1, v0}, Lhgz;->an(ZLjava/lang/Object;)V

    iget-object v1, v3, Ljja;->b:Ljava/util/Deque;

    monitor-enter v1

    .line 227
    :try_start_1
    invoke-static {}, Lhqu;->a()J

    move-result-wide v3

    .line 228
    invoke-static {}, Lhnd;->K()Lj$/time/Instant;

    move-result-object v0

    invoke-virtual {v0}, Lj$/time/Instant;->toEpochMilli()J

    move-result-wide v6

    move-object v0, v2

    check-cast v0, Ljja;

    iget-object v0, v0, Ljja;->b:Ljava/util/Deque;

    iget-object v8, v5, Ljjz;->a:Losl;

    new-instance v9, Ljjt;

    .line 229
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-static {v6}, Lkzi;->h(Ljava/lang/Object;)Lkzi;

    move-result-object v6

    const/4 v7, 0x0

    invoke-direct {v9, v8, v6, v7}, Ljjt;-><init>(Losl;Lkzi;Z)V

    new-instance v6, Ljiy;

    invoke-direct {v6, v9, v3, v4}, Ljiy;-><init>(Ljjt;J)V

    .line 230
    invoke-interface {v0, v6}, Ljava/util/Deque;->addLast(Ljava/lang/Object;)V

    move-object v0, v2

    check-cast v0, Ljja;

    iget-object v0, v0, Ljja;->b:Ljava/util/Deque;

    .line 231
    invoke-interface {v0}, Ljava/util/Deque;->size()I

    move-result v0

    const/16 v6, 0xa

    if-le v0, v6, :cond_3d

    :goto_b
    move-object v0, v2

    check-cast v0, Ljja;

    iget-object v0, v0, Ljja;->b:Ljava/util/Deque;

    .line 232
    invoke-interface {v0}, Ljava/util/Deque;->size()I

    move-result v0

    const/16 v7, 0x1e

    if-gt v0, v7, :cond_3c

    move-object v0, v2

    check-cast v0, Ljja;

    iget-object v0, v0, Ljja;->b:Ljava/util/Deque;

    .line 233
    invoke-interface {v0}, Ljava/util/Deque;->size()I

    move-result v0

    if-le v0, v6, :cond_3b

    move-object v0, v2

    check-cast v0, Ljja;

    iget-object v0, v0, Ljja;->b:Ljava/util/Deque;

    .line 234
    invoke-interface {v0}, Ljava/util/Deque;->getFirst()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljiy;

    iget-wide v7, v0, Ljiy;->a:J

    sget-wide v9, Ljja;->a:J

    add-long/2addr v7, v9

    cmp-long v0, v3, v7

    if-lez v0, :cond_3b

    goto :goto_c

    .line 235
    :cond_3b
    monitor-exit v1

    goto :goto_d

    .line 236
    :cond_3c
    :goto_c
    move-object v0, v2

    check-cast v0, Ljja;

    iget-object v0, v0, Ljja;->b:Ljava/util/Deque;

    .line 237
    invoke-interface {v0}, Ljava/util/Deque;->removeFirst()Ljava/lang/Object;

    goto :goto_b

    .line 238
    :cond_3d
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 239
    :goto_d
    new-instance v2, Llmy;

    .line 240
    invoke-direct {v2, v5}, Llmy;-><init>(Ljava/lang/Object;)V

    .line 241
    :goto_e
    invoke-virtual {v2}, Llhz;->br()Llnq;

    move-result-object v0

    :goto_f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_40

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljjz;

    iget-boolean v2, v1, Ljjz;->b:Z

    iget-object v2, v1, Ljjz;->a:Losl;

    move-object/from16 v2, v19

    iget-object v3, v2, Ljix;->b:Ljava/lang/Object;

    monitor-enter v3

    :try_start_2
    iget-object v4, v2, Ljix;->e:Ljjb;

    iget-object v4, v4, Ljjb;->d:Llhz;

    .line 242
    invoke-virtual {v4}, Llhz;->br()Llnq;

    move-result-object v4

    :goto_10
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3e

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljjm;

    .line 243
    invoke-interface {v5}, Ljjm;->b()V

    goto :goto_10

    :cond_3e
    iget-object v4, v2, Ljix;->d:Llhz;

    .line 244
    invoke-virtual {v4}, Llhz;->br()Llnq;

    move-result-object v4

    :goto_11
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3f

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljjl;

    .line 245
    invoke-interface {v5}, Ljjl;->b()V

    goto :goto_11

    .line 246
    :cond_3f
    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    new-instance v3, Ljiu;

    invoke-direct {v3, v2, v1}, Ljiu;-><init>(Ljix;Ljjz;)V

    iget-object v1, v2, Ljix;->f:Ljava/util/concurrent/Executor;

    .line 247
    invoke-static {v3, v1}, Lknj;->B(Llzb;Ljava/util/concurrent/Executor;)Lman;

    move-result-object v1

    move-object/from16 v4, v20

    .line 248
    invoke-virtual {v4, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-object/from16 v19, v2

    goto :goto_f

    :catchall_0
    move-exception v0

    .line 249
    :try_start_3
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v0

    :cond_40
    move-object/from16 v2, v19

    move-object/from16 v4, v20

    .line 250
    invoke-static {v4}, Lknj;->K(Ljava/lang/Iterable;)Lbdy;

    move-result-object v0

    new-instance v1, Ljit;

    invoke-direct {v1}, Ljit;-><init>()V

    iget-object v2, v2, Ljix;->h:Ljjf;

    iget-object v2, v2, Ljjf;->b:Ljava/util/concurrent/ExecutorService;

    .line 251
    invoke-virtual {v0, v1, v2}, Lbdy;->m(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    move-result-object v0

    return-object v0

    :catchall_1
    move-exception v0

    .line 252
    :try_start_4
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    throw v0

    .line 253
    :cond_41
    :goto_12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 254
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, v7, Ljjy;->c:Ljava/lang/Object;

    if-nez v1, :cond_42

    const-string v1, " appFlow"

    .line 255
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_42
    iget-object v1, v7, Ljjy;->d:Ljava/lang/Object;

    if-nez v1, :cond_43

    const-string v1, " testCodes"

    .line 256
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_43
    iget-object v1, v7, Ljjy;->e:Ljava/lang/Object;

    if-nez v1, :cond_44

    const-string v1, " appFlowType"

    .line 257
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_44
    iget-byte v1, v7, Ljjy;->b:B

    if-nez v1, :cond_45

    const-string v1, " sampledOut"

    .line 258
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_45
    iget-object v1, v7, Ljjy;->f:Llgh;

    if-nez v1, :cond_46

    const-string v1, " globalMetadata"

    .line 259
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_46
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "Missing required properties:"

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 260
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 261
    :cond_47
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "Null appFlow"

    .line 262
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 263
    :cond_48
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "Null appFlowType"

    .line 264
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_49
    const/4 v0, 0x0

    .line 265
    throw v0

    :catchall_2
    move-exception v0

    .line 266
    :try_start_5
    monitor-exit v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    throw v0

    .line 267
    :cond_4a
    :goto_13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 268
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-byte v1, v5, Ljjo;->h:B

    const/4 v2, 0x1

    and-int/2addr v1, v2

    if-nez v1, :cond_4b

    const-string v1, " sequenceNo"

    .line 269
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_4b
    iget-byte v1, v5, Ljjo;->h:B

    and-int/lit8 v1, v1, 0x2

    if-nez v1, :cond_4c

    const-string v1, " traceMarkerRequested"

    .line 270
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_4c
    iget-object v1, v5, Ljjo;->e:Ljje;

    if-nez v1, :cond_4d

    const-string v1, " event"

    .line 271
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_4d
    iget-object v1, v5, Ljjo;->i:Lmns;

    if-nez v1, :cond_4e

    const-string v1, " appEventBuilder"

    .line 272
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_4e
    iget-object v1, v5, Ljjo;->f:Llgy;

    if-nez v1, :cond_4f

    const-string v1, " tags"

    .line 273
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_4f
    iget-object v1, v5, Ljjo;->g:Llhz;

    if-nez v1, :cond_50

    const-string v1, " testCodes"

    .line 274
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_50
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "Missing required properties:"

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 275
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 276
    :cond_51
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "Null globalMetadata"

    .line 277
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
