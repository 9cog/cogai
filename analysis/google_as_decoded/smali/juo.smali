.class public final Ljuo;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljuq;


# static fields
.field public static final a:Llob;


# instance fields
.field public final b:Ljtf;

.field public final c:Lmar;

.field public final d:Lmar;

.field public final e:Lhqe;

.field public final f:Lkzi;

.field public final g:Lmnj;

.field public final h:Z

.field public final i:I

.field public final j:Lmxk;

.field public final k:Ljut;

.field public final l:Ljur;

.field public final m:Llhz;

.field public final n:Lkzi;

.field public final o:Lkzi;

.field public final p:Lkzi;

.field public final q:Lkzi;

.field public final r:Lkzi;

.field public final s:Ljtg;

.field public final t:Landroid/content/Context;

.field public u:I

.field public final v:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public w:Lhqd;

.field public final x:Lggp;

.field public final y:Lbdy;

.field public final z:Lpar;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer"

    .line 2
    .line 3
    invoke-static {v0}, Llob;->m(Ljava/lang/String;)Llob;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Ljuo;->a:Llob;

    .line 8
    .line 9
    const-wide/16 v0, 0xa

    .line 10
    .line 11
    invoke-static {v0, v1}, Lmra;->a(J)Lmnj;

    .line 12
    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(Landroid/content/Context;Lggp;Ljtf;Lmar;Lmar;Lhqe;Lkzi;Lpar;Ljava/util/Map;Ljava/util/Map;Lkzi;Lkzi;Lkzi;Lkzi;Ljut;Ljur;Ljtg;)V
    .locals 8

    move-object v0, p0

    move-object v1, p2

    move-object/from16 v2, p15

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v3, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v4, 0x0

    invoke-direct {v3, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v3, v0, Ljuo;->v:Ljava/util/concurrent/atomic/AtomicBoolean;

    move-object v3, p1

    iput-object v3, v0, Ljuo;->t:Landroid/content/Context;

    iput-object v1, v0, Ljuo;->x:Lggp;

    iget-object v3, v1, Lggp;->a:Ljava/lang/Object;

    .line 2
    invoke-interface {v3}, Lhdy;->f()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lgit;

    iget-boolean v3, v3, Lgit;->k:Z

    iput-boolean v3, v0, Ljuo;->h:Z

    .line 3
    sget-object v3, Lmnj;->a:Lmnj;

    .line 4
    invoke-virtual {v3}, Lmnz;->createBuilder()Lmns;

    move-result-object v3

    iget-object v5, v1, Lggp;->a:Ljava/lang/Object;

    .line 5
    invoke-interface {v5}, Lhdy;->f()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lgit;

    iget v5, v5, Lgit;->j:I

    int-to-long v5, v5

    iget-object v7, v3, Lmns;->b:Lmnz;

    .line 6
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    move-result v7

    if-nez v7, :cond_0

    .line 7
    invoke-virtual {v3}, Lmns;->o()V

    :cond_0
    iget-object v7, v3, Lmns;->b:Lmnz;

    .line 8
    check-cast v7, Lmnj;

    iput-wide v5, v7, Lmnj;->b:J

    .line 9
    invoke-virtual {v3}, Lmns;->j()Lmnz;

    move-result-object v3

    check-cast v3, Lmnj;

    iput-object v3, v0, Ljuo;->g:Lmnj;

    iget-object v3, v1, Lggp;->a:Ljava/lang/Object;

    .line 10
    invoke-interface {v3}, Lhdy;->f()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lgit;

    iget v3, v3, Lgit;->t:I

    iput v3, v0, Ljuo;->i:I

    iget-object v1, v1, Lggp;->a:Ljava/lang/Object;

    .line 11
    invoke-interface {v1}, Lhdy;->f()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lgit;

    iget-object v1, v1, Lgit;->m:Lmxk;

    iput-object v1, v0, Ljuo;->j:Lmxk;

    move-object v1, p3

    iput-object v1, v0, Ljuo;->b:Ljtf;

    new-instance v1, Lbdy;

    const/4 v3, 0x0

    .line 12
    invoke-direct {v1, v3, v3}, Lbdy;-><init>([C[B)V

    iput-object v1, v0, Ljuo;->y:Lbdy;

    move-object v1, p4

    iput-object v1, v0, Ljuo;->c:Lmar;

    move-object v1, p5

    iput-object v1, v0, Ljuo;->d:Lmar;

    move-object v1, p6

    iput-object v1, v0, Ljuo;->e:Lhqe;

    move-object v1, p7

    iput-object v1, v0, Ljuo;->f:Lkzi;

    move-object/from16 v1, p8

    iput-object v1, v0, Ljuo;->z:Lpar;

    iget-boolean v1, v2, Ljut;->s:Z

    if-nez v1, :cond_2

    .line 13
    invoke-static/range {p15 .. p15}, Ljuo;->c(Ljut;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    .line 14
    :cond_1
    sget-object v1, Llmi;->a:Llmi;

    goto :goto_1

    .line 15
    :cond_2
    :goto_0
    invoke-interface/range {p9 .. p9}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v1

    invoke-static {v1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    move-result-object v1

    new-instance v3, Ljud;

    invoke-direct {v3, v4}, Ljud;-><init>(I)V

    .line 16
    invoke-interface {v1, v3}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    move-result-object v1

    .line 17
    sget-object v3, Lled;->b:Lj$/util/stream/Collector;

    .line 18
    invoke-interface {v1, v3}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Llhz;

    :goto_1
    iput-object v1, v0, Ljuo;->m:Llhz;

    .line 19
    invoke-static/range {p15 .. p15}, Ljuo;->c(Ljut;)Z

    move-result v1

    if-eqz v1, :cond_3

    const-string v1, "smart_dictation"

    :goto_2
    move-object/from16 v3, p10

    goto :goto_3

    .line 20
    :cond_3
    iget-boolean v1, v2, Ljut;->s:Z

    if-eqz v1, :cond_4

    const-string v1, "ANDROID_SPEECH_API"

    goto :goto_2

    :cond_4
    const-string v1, ""

    goto :goto_2

    :goto_3
    invoke-interface {v3, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lobt;

    invoke-static {v1}, Lkzi;->g(Ljava/lang/Object;)Lkzi;

    move-result-object v1

    new-instance v3, Ljue;

    invoke-direct {v3, v4}, Ljue;-><init>(I)V

    invoke-virtual {v1, v3}, Lkzi;->a(Lkza;)Lkzi;

    move-result-object v1

    iput-object v1, v0, Ljuo;->n:Lkzi;

    move-object/from16 v1, p11

    iput-object v1, v0, Ljuo;->o:Lkzi;

    move-object/from16 v1, p12

    iput-object v1, v0, Ljuo;->p:Lkzi;

    move-object/from16 v1, p13

    iput-object v1, v0, Ljuo;->q:Lkzi;

    move-object/from16 v1, p14

    iput-object v1, v0, Ljuo;->r:Lkzi;

    iput-object v2, v0, Ljuo;->k:Ljut;

    move-object/from16 v1, p16

    iput-object v1, v0, Ljuo;->l:Ljur;

    move-object/from16 v1, p17

    iput-object v1, v0, Ljuo;->s:Ljtg;

    return-void
.end method

.method static synthetic a(Lman;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 4

    .line 1
    :try_start_0
    invoke-static {p0}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    :catch_0
    return-void

    .line 5
    :catch_1
    move-exception p0

    .line 6
    sget-object v0, Ljuo;->a:Llob;

    .line 7
    .line 8
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Llnz;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/util/concurrent/ExecutionException;->getCause()Ljava/lang/Throwable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-interface {v0, p0}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Llnz;

    .line 23
    .line 24
    const-string v0, "logFutureOnFailure"

    .line 25
    .line 26
    const/16 v1, 0x40e

    .line 27
    .line 28
    const-string v2, "com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer"

    .line 29
    .line 30
    const-string v3, "SodaSpeechRecognizer.java"

    .line 31
    .line 32
    invoke-interface {p0, v2, v0, v1, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Llnz;

    .line 37
    .line 38
    invoke-interface {p0, p1, p2}, Llnz;->R(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-void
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

.method public static varargs b(Lman;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 1

    .line 1
    new-instance v0, Ljtz;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Ljtz;-><init>(Lman;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Llzj;->a:Llzj;

    .line 7
    .line 8
    invoke-interface {p0, v0, p1}, Lman;->c(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 9
    .line 10
    .line 11
    return-void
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

.method public static c(Ljut;)Z
    .locals 1

    .line 1
    invoke-static {p0}, Ljuo;->d(Ljut;)I

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Ljut;->q:Ljava/lang/String;

    .line 5
    .line 6
    const-string v0, "smart_dictation"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x1

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public static d(Ljut;)I
    .locals 0

    .line 1
    iget p0, p0, Ljut;->A:I

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 p0, 0x15

    .line 6
    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    throw p0
    .line 10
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
.end method
