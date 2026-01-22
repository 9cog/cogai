.class public final Litp;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lirk;


# static fields
.field public static final a:Litl;

.field public static final b:Litl;

.field private static final d:Liht;


# instance fields
.field public final c:Lmen;

.field private final e:Z

.field private final f:Lmep;

.field private final g:Ljava/lang/String;

.field private final h:Litk;

.field private final i:Ljava/util/Map;

.field private final j:Lilm;

.field private final k:Lggp;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lito;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lito;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Litp;->a:Litl;

    .line 8
    .line 9
    new-instance v0, Lito;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, v1}, Lito;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Litp;->b:Litl;

    .line 16
    .line 17
    new-instance v0, Litf;

    .line 18
    .line 19
    invoke-direct {v0}, Litf;-><init>()V

    .line 20
    .line 21
    .line 22
    sput-object v0, Litp;->d:Liht;

    .line 23
    .line 24
    return-void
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
.end method

.method public constructor <init>(Litj;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Litp;->i:Ljava/util/Map;

    .line 10
    .line 11
    sget-object v0, Llzj;->a:Llzj;

    .line 12
    .line 13
    new-instance v1, Lilm;

    .line 14
    .line 15
    invoke-direct {v1, v0}, Lilm;-><init>(Ljava/util/concurrent/Executor;)V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Litp;->j:Lilm;

    .line 19
    .line 20
    iget-boolean v0, p1, Litj;->a:Z

    .line 21
    .line 22
    iput-boolean v0, p0, Litp;->e:Z

    .line 23
    .line 24
    iget-object v0, p1, Litj;->e:Lmep;

    .line 25
    .line 26
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Litp;->f:Lmep;

    .line 30
    .line 31
    iget-object v0, p1, Litj;->g:Lmen;

    .line 32
    .line 33
    iput-object v0, p0, Litp;->c:Lmen;

    .line 34
    .line 35
    iget-object v0, p1, Litj;->h:Lggp;

    .line 36
    .line 37
    iput-object v0, p0, Litp;->k:Lggp;

    .line 38
    .line 39
    iget-object v0, p1, Litj;->d:Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, Litp;->g:Ljava/lang/String;

    .line 45
    .line 46
    iget-object v0, p1, Litj;->f:Litl;

    .line 47
    .line 48
    iget-object v2, p1, Litj;->b:Landroid/content/Context;

    .line 49
    .line 50
    iget-object p1, p1, Litj;->c:Ljava/util/concurrent/Executor;

    .line 51
    .line 52
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-interface {v0, v2, p1, v1}, Litl;->a(Landroid/content/Context;Ljava/util/concurrent/Executor;Lilm;)Litk;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Litp;->h:Litk;

    .line 60
    .line 61
    return-void
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method private static g(Lmer;)Lman;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lmer;->a()Lman;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Lite;

    .line 6
    .line 7
    invoke-direct {v0}, Lite;-><init>()V

    .line 8
    .line 9
    .line 10
    sget-object v1, Llzj;->a:Llzj;

    .line 11
    .line 12
    invoke-static {p0, v0, v1}, Llys;->g(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final a()Lilk;
    .locals 0

    .line 1
    iget-object p0, p0, Litp;->j:Lilm;

    .line 2
    .line 3
    return-object p0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final declared-synchronized b(Ljava/io/File;)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Litp;->i:Ljava/util/Map;

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lmer;

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    sget-object v0, Lilj;->a:Llph;

    .line 17
    .line 18
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "PirDownloadProtocol.java"

    .line 23
    .line 24
    const-string v2, "com/google/android/libraries/micore/superpacks/packs/pir/PirDownloadProtocol"

    .line 25
    .line 26
    const-string v3, "cancel"

    .line 27
    .line 28
    const/16 v4, 0x176

    .line 29
    .line 30
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Llpe;

    .line 35
    .line 36
    const-string v1, "Attempted to cancel unknown request: %s"

    .line 37
    .line 38
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    .line 41
    monitor-exit p0

    .line 42
    return-void

    .line 43
    :cond_0
    :try_start_1
    invoke-virtual {v0}, Lmer;->b()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    .line 45
    .line 46
    monitor-exit p0

    .line 47
    return-void

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 50
    throw p1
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
.end method

.method public final c(Ljava/lang/String;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Litp;->e:Z

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-static {p1}, Lmgb;->k(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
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
.end method

.method public final d()Z
    .locals 0

    .line 1
    iget-object p0, p0, Litp;->h:Litk;

    .line 2
    .line 3
    invoke-interface {p0}, Litk;->c()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final e(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;Linh;Lkbj;)Lman;
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v9, p2

    move-object/from16 v10, p3

    move-object/from16 v0, p4

    move-object/from16 v11, p5

    const-string v2, "Invalid PIR url: "

    iget-object v3, v1, Litp;->k:Lggp;

    iget-object v3, v3, Lggp;->a:Ljava/lang/Object;

    check-cast v3, Ljava/security/SecureRandom;

    .line 1
    invoke-virtual {v3}, Ljava/security/SecureRandom;->nextLong()J

    move-result-wide v12

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, Linh;->j(Z)Z

    move-result v14

    .line 2
    invoke-static {}, Limf;->e()Lime;

    move-result-object v4

    .line 3
    invoke-virtual {v4, v14}, Lime;->e(Z)V

    invoke-virtual {v0, v3}, Linh;->h(Z)Z

    move-result v5

    .line 4
    invoke-virtual {v4, v5}, Lime;->c(Z)V

    invoke-virtual {v0, v3}, Linh;->i(Z)Z

    move-result v5

    .line 5
    invoke-virtual {v4, v5}, Lime;->d(Z)V

    invoke-virtual {v0, v3}, Linh;->g(Z)Z

    move-result v0

    .line 6
    invoke-virtual {v4, v0}, Lime;->b(Z)V

    .line 7
    invoke-virtual {v4}, Lime;->a()Limf;

    move-result-object v0

    .line 8
    invoke-virtual {v11, v9, v0}, Lkbj;->f(Ljava/lang/String;Limf;)V

    .line 9
    invoke-virtual/range {p3 .. p3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    :try_start_0
    iget-boolean v4, v1, Litp;->e:Z

    if-eqz v4, :cond_e

    .line 10
    invoke-static/range {p2 .. p2}, Lmgb;->k(Ljava/lang/String;)Z

    move-result v4

    const/4 v5, 0x4

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-nez v4, :cond_9

    sget-object v0, Llwf;->d:Llwf;

    iget-object v1, v1, Litp;->c:Lmen;

    if-eqz v1, :cond_8

    .line 11
    sget-object v3, Llwl;->a:Llwl;

    .line 12
    invoke-virtual {v3}, Lmnz;->createBuilder()Lmns;

    move-result-object v3

    .line 13
    sget-object v4, Llwk;->a:Llwk;

    .line 14
    invoke-virtual {v4}, Lmnz;->createBuilder()Lmns;

    move-result-object v4

    iget-object v8, v4, Lmns;->b:Lmnz;

    .line 15
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    move-result v8

    if-nez v8, :cond_0

    .line 16
    invoke-virtual {v4}, Lmns;->o()V

    :cond_0
    iget-object v8, v4, Lmns;->b:Lmnz;

    .line 17
    move-object v14, v8

    check-cast v14, Llwk;

    iget v15, v14, Llwk;->b:I

    or-int/2addr v5, v15

    iput v5, v14, Llwk;->b:I

    iput-wide v12, v14, Llwk;->g:J

    .line 18
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    move-result v5

    if-nez v5, :cond_1

    .line 19
    invoke-virtual {v4}, Lmns;->o()V

    :cond_1
    iget-object v5, v4, Lmns;->b:Lmnz;

    .line 20
    move-object v8, v5

    check-cast v8, Llwk;

    iget v12, v8, Llwk;->b:I

    or-int/lit8 v12, v12, 0x8

    iput v12, v8, Llwk;->b:I

    const-wide/16 v12, 0x0

    iput-wide v12, v8, Llwk;->h:J

    .line 21
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    move-result v5

    if-nez v5, :cond_2

    .line 22
    invoke-virtual {v4}, Lmns;->o()V

    :cond_2
    iget-object v5, v4, Lmns;->b:Lmnz;

    .line 23
    check-cast v5, Llwk;

    iget v8, v5, Llwk;->b:I

    or-int/lit8 v8, v8, 0x10

    iput v8, v5, Llwk;->b:I

    iput-wide v12, v5, Llwk;->i:J

    .line 24
    sget-object v5, Llwi;->a:Llwi;

    .line 25
    invoke-virtual {v5}, Lmnz;->createBuilder()Lmns;

    move-result-object v5

    .line 26
    sget-object v8, Llwg;->a:Llwg;

    .line 27
    invoke-virtual {v8}, Lmnz;->createBuilder()Lmns;

    move-result-object v8

    iget-object v12, v8, Lmns;->b:Lmnz;

    .line 28
    invoke-virtual {v12}, Lmnz;->isMutable()Z

    move-result v12

    if-nez v12, :cond_3

    .line 29
    invoke-virtual {v8}, Lmns;->o()V

    :cond_3
    iget-object v12, v8, Lmns;->b:Lmnz;

    .line 30
    move-object v13, v12

    check-cast v13, Llwg;

    iget v0, v0, Llwf;->x:I

    iput v0, v13, Llwg;->d:I

    iget v0, v13, Llwg;->b:I

    or-int/2addr v0, v6

    iput v0, v13, Llwg;->b:I

    sget-object v0, Llwb;->b:Llwb;

    .line 31
    invoke-virtual {v12}, Lmnz;->isMutable()Z

    move-result v12

    if-nez v12, :cond_4

    .line 32
    invoke-virtual {v8}, Lmns;->o()V

    :cond_4
    iget-object v12, v8, Lmns;->b:Lmnz;

    .line 33
    check-cast v12, Llwg;

    iget v0, v0, Llwb;->k:I

    iput v0, v12, Llwg;->c:I

    iget v0, v12, Llwg;->b:I

    or-int/2addr v0, v7

    iput v0, v12, Llwg;->b:I

    iget-object v0, v5, Lmns;->b:Lmnz;

    .line 34
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    move-result v0

    if-nez v0, :cond_5

    .line 35
    invoke-virtual {v5}, Lmns;->o()V

    :cond_5
    iget-object v0, v5, Lmns;->b:Lmnz;

    .line 36
    check-cast v0, Llwi;

    invoke-virtual {v8}, Lmns;->j()Lmnz;

    move-result-object v8

    check-cast v8, Llwg;

    .line 37
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v8, v0, Llwi;->c:Ljava/lang/Object;

    iput v6, v0, Llwi;->b:I

    iget-object v0, v4, Lmns;->b:Lmnz;

    .line 38
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    move-result v0

    if-nez v0, :cond_6

    .line 39
    invoke-virtual {v4}, Lmns;->o()V

    :cond_6
    iget-object v0, v4, Lmns;->b:Lmnz;

    .line 40
    check-cast v0, Llwk;

    invoke-virtual {v5}, Lmns;->j()Lmnz;

    move-result-object v5

    check-cast v5, Llwi;

    .line 41
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v5, v0, Llwk;->d:Ljava/lang/Object;

    const/4 v5, 0x7

    iput v5, v0, Llwk;->c:I

    iget-object v0, v3, Lmns;->b:Lmnz;

    .line 42
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    move-result v0

    if-nez v0, :cond_7

    .line 43
    invoke-virtual {v3}, Lmns;->o()V

    :cond_7
    iget-object v0, v3, Lmns;->b:Lmnz;

    .line 44
    check-cast v0, Llwl;

    invoke-virtual {v4}, Lmns;->j()Lmnz;

    move-result-object v4

    check-cast v4, Llwk;

    .line 45
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v4, v0, Llwl;->c:Ljava/lang/Object;

    iput v7, v0, Llwl;->b:I

    .line 46
    invoke-virtual {v3}, Lmns;->j()Lmnz;

    move-result-object v0

    check-cast v0, Llwl;

    .line 47
    invoke-interface {v1, v0}, Lmen;->c(Llwl;)V

    .line 48
    :cond_8
    new-instance v0, Lnqj;

    invoke-direct {v0}, Lnqj;-><init>()V

    .line 49
    invoke-static/range {p2 .. p2}, Lmgb;->j(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lnqj;->a:Ljava/lang/Object;

    sget-object v1, Llwf;->d:Llwf;

    iput-object v1, v0, Lnqj;->c:Ljava/lang/Object;

    new-instance v1, Lmel;

    .line 50
    invoke-direct {v1, v0}, Lmel;-><init>(Lnqj;)V

    .line 51
    throw v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2

    .line 52
    :cond_9
    :try_start_1
    invoke-static/range {p2 .. p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v2

    .line 53
    invoke-virtual {v2}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lhgz;->at(Ljava/lang/Object;)V

    .line 54
    invoke-virtual {v2}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Lhgz;->at(Ljava/lang/Object;)V

    .line 55
    invoke-virtual {v2}, Landroid/net/Uri;->getPort()I

    move-result v15

    .line 56
    invoke-virtual {v2}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lhgz;->at(Ljava/lang/Object;)V

    const-string v6, "/"

    .line 57
    invoke-virtual {v2, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_d

    .line 58
    invoke-virtual {v2, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    const-string v6, "/"

    invoke-virtual {v2, v6, v5}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v2

    .line 59
    array-length v5, v2

    const/4 v6, 0x3

    if-lt v5, v6, :cond_c

    .line 60
    aget-object v6, v2, v3

    .line 61
    aget-object v7, v2, v7

    const/4 v3, 0x2

    .line 62
    aget-object v2, v2, v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 63
    :try_start_2
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v16
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    move-object/from16 v2, p2

    move-object v3, v4

    move-object v4, v8

    move v5, v15

    move/from16 v8, v16

    .line 64
    :try_start_3
    invoke-static/range {v2 .. v8}, Lmeu;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)Lmeu;

    move-result-object v2

    .line 65
    invoke-virtual {v2}, Lmeu;->b()Ljava/lang/String;

    move-result-object v3
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    if-nez v3, :cond_b

    :try_start_4
    monitor-enter p0
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2

    :try_start_5
    iget-object v3, v1, Litp;->i:Ljava/util/Map;

    .line 66
    invoke-interface {v3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lmer;

    if-eqz v3, :cond_a

    .line 67
    sget-object v2, Lilj;->a:Llph;

    invoke-virtual {v2}, Llpf;->l()Lloq;

    move-result-object v2

    const-string v4, "com/google/android/libraries/micore/superpacks/packs/pir/PirDownloadProtocol"

    const-string v5, "download"

    const-string v6, "PirDownloadProtocol.java"

    const/16 v7, 0xb6

    invoke-interface {v2, v4, v5, v7, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v2

    check-cast v2, Llpe;

    const-string v4, "Request is already being executed for key: %s"

    invoke-interface {v2, v4, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 68
    invoke-static {v3}, Litp;->g(Lmer;)Lman;

    move-result-object v0

    monitor-exit p0

    return-object v0

    :cond_a
    iget-object v3, v1, Litp;->f:Lmep;

    .line 69
    invoke-interface {v3}, Lmep;->a()Lmeq;

    move-result-object v3

    iget-object v4, v1, Litp;->g:Ljava/lang/String;

    iput-object v4, v3, Lmeq;->d:Ljava/lang/String;

    iput-object v2, v3, Lmeq;->e:Lmeu;

    new-instance v2, Lnzl;

    const/4 v4, 0x0

    invoke-direct {v2, v10, v4}, Lnzl;-><init>(Ljava/lang/Object;[B)V

    iput-object v2, v3, Lmeq;->k:Lnzl;

    const/16 v2, 0x64

    iput v2, v3, Lmeq;->h:I

    iput-wide v12, v3, Lmeq;->g:J

    new-instance v2, Litg;

    invoke-direct {v2, v1, v0, v11, v10}, Litg;-><init>(Litp;Ljava/lang/String;Lkbj;Ljava/io/File;)V

    iput-object v2, v3, Lmeq;->f:Lmen;

    sget-object v2, Litp;->d:Liht;

    iput-object v2, v3, Lmeq;->i:Liht;

    iget-object v2, v1, Litp;->h:Litk;

    .line 70
    invoke-interface {v2, v3, v14}, Litk;->b(Lmeq;Z)V

    .line 71
    invoke-virtual {v3}, Lmeq;->a()Lmer;

    move-result-object v2

    iget-object v3, v1, Litp;->i:Ljava/util/Map;

    .line 72
    invoke-interface {v3, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 74
    sget-object v0, Lilj;->a:Llph;

    invoke-virtual {v0}, Llpf;->l()Lloq;

    move-result-object v0

    const-string v3, "PirDownloadProtocol.java"

    const-string v4, "com/google/android/libraries/micore/superpacks/packs/pir/PirDownloadProtocol"

    const-string v5, "download"

    const/16 v6, 0xf1

    invoke-interface {v0, v4, v5, v6, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v0

    check-cast v0, Llpe;

    const-string v3, "Scheduling task %s"

    invoke-interface {v0, v3, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, v1, Litp;->h:Litk;

    .line 75
    invoke-interface {v0, v2}, Litk;->a(Lmer;)V

    .line 76
    invoke-static {v2}, Litp;->g(Lmer;)Lman;

    move-result-object v0

    return-object v0

    :catchall_0
    move-exception v0

    .line 77
    :try_start_6
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :try_start_7
    throw v0
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_2

    .line 78
    :cond_b
    :try_start_8
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 79
    invoke-direct {v0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :catch_0
    move-exception v0

    move-object v1, v0

    .line 80
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v2, "PIR Uri had non-integer entry index"

    .line 81
    invoke-direct {v0, v2, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    .line 82
    :cond_c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "PIR Uri lacked valid database name/version/entry"

    .line 83
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 84
    :cond_d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "PIR Uri path did not start with /"

    .line 85
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_1

    :catch_1
    move-exception v0

    .line 86
    :try_start_9
    const-string v1, "Exception while attempting to parse URL"

    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 87
    invoke-direct {v2, v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2

    .line 88
    :cond_e
    new-instance v0, Lnqj;

    invoke-direct {v0}, Lnqj;-><init>()V

    const-string v1, "Attempted download, but protocol was disabled."

    iput-object v1, v0, Lnqj;->a:Ljava/lang/Object;

    sget-object v1, Llwf;->c:Llwf;

    iput-object v1, v0, Lnqj;->c:Ljava/lang/Object;

    new-instance v1, Lmel;

    .line 89
    invoke-direct {v1, v0}, Lmel;-><init>(Lnqj;)V

    .line 90
    throw v1
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_2

    :catch_2
    move-exception v0

    .line 91
    invoke-virtual {v11, v9, v10, v0}, Lkbj;->d(Ljava/lang/String;Ljava/io/File;Ljava/lang/Exception;)V

    .line 92
    invoke-static {v0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    move-result-object v0

    return-object v0
.end method

.method public final declared-synchronized f(Ljava/lang/String;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Litp;->i:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 11
    throw p1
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
.end method
