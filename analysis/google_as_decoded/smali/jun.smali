.class final Ljun;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lhpw;


# instance fields
.field final a:Lkzi;

.field final synthetic b:Ljuo;


# direct methods
.method public constructor <init>(Ljuo;Lkzi;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ljun;->b:Ljuo;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Lkzi;->e()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p2}, Lkzi;->b()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ljtx;

    .line 17
    .line 18
    invoke-interface {p1}, Ljtx;->e()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_1

    .line 23
    .line 24
    :cond_0
    sget-object p2, Lkyi;->a:Lkyi;

    .line 25
    .line 26
    :cond_1
    iput-object p2, p0, Ljun;->a:Lkzi;

    .line 27
    .line 28
    return-void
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
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object p0, p0, Ljun;->a:Lkzi;

    .line 2
    .line 3
    invoke-virtual {p0}, Lkzi;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lkzi;->b()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Ljtx;

    .line 14
    .line 15
    invoke-interface {p0}, Ljtx;->a()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final b(Lnaa;)V
    .locals 21

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    .line 1
    const-string v3, "onEndOfSpeech"

    const-string v4, "onStartOfSpeech"

    const-string v5, "onLangIdEvent"

    const-string v6, "handleFinalResult"

    const-string v7, "onResults"

    const-string v8, "SodaSpeechRecognizer.java"

    const-string v9, "com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer$SodaCallbackImpl"

    iget-object v10, v1, Ljun;->b:Ljuo;

    iget-object v10, v10, Ljuo;->z:Lpar;

    const-string v11, "handleSodaEvent"

    invoke-virtual {v10, v11}, Lpar;->p(Ljava/lang/String;)Lkvz;

    move-result-object v10

    :try_start_0
    sget-object v12, Ljuo;->a:Llob;

    invoke-virtual {v12}, Llns;->c()Lloq;

    move-result-object v12

    .line 2
    check-cast v12, Llnz;

    const/16 v13, 0x325

    invoke-interface {v12, v9, v11, v13, v8}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v11

    check-cast v11, Llnz;

    const-string v12, "#handleSodaEvent: %s"

    invoke-interface {v11, v12, v2}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    iget v11, v2, Lnaa;->b:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    and-int/lit8 v12, v11, 0x2

    const-string v13, "com/google/android/libraries/speech/transcription/recognition/RecognitionClient$SpeechAndMicrophoneListener"

    const-string v14, "RecognitionClient.java"

    const/4 v15, 0x1

    if-eqz v12, :cond_36

    :try_start_1
    iget-object v3, v2, Lnaa;->d:Lmzz;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    if-nez v3, :cond_0

    .line 3
    :try_start_2
    sget-object v3, Lmzz;->a:Lmzz;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object v1, v0

    move-object/from16 v16, v10

    goto/16 :goto_1a

    :cond_0
    :goto_0
    :try_start_3
    iget v4, v3, Lmzz;->b:I

    if-ne v4, v15, :cond_31

    iget-object v4, v3, Lmzz;->c:Ljava/lang/Object;

    .line 4
    check-cast v4, Lmzk;

    sget-object v11, Ljuo;->a:Llob;

    invoke-virtual {v11}, Llns;->f()Lloq;

    move-result-object v11

    .line 5
    check-cast v11, Llnz;

    const/16 v12, 0x38f

    invoke-interface {v11, v9, v6, v12, v8}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v11

    check-cast v11, Llnz;

    const-string v12, "#handleFinalResult: %d hyp"

    iget-object v5, v4, Lmzk;->c:Lmoo;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    invoke-interface {v11, v12, v5}, Llnz;->t(Ljava/lang/String;I)V

    .line 6
    sget-object v5, Ljsz;->a:Ljsz;

    .line 7
    invoke-virtual {v5}, Lmnz;->createBuilder()Lmns;

    move-result-object v5

    iget-object v3, v3, Lmzz;->f:Ljava/lang/String;

    iget-object v11, v5, Lmns;->b:Lmnz;

    .line 8
    invoke-virtual {v11}, Lmnz;->isMutable()Z

    move-result v11
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    if-nez v11, :cond_1

    .line 9
    :try_start_4
    invoke-virtual {v5}, Lmns;->o()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :cond_1
    :try_start_5
    iget-object v11, v5, Lmns;->b:Lmnz;

    .line 10
    move-object v12, v11

    check-cast v12, Ljsz;

    .line 11
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    move-object/from16 v16, v10

    :try_start_6
    iget v10, v12, Ljsz;->b:I

    or-int/2addr v10, v15

    iput v10, v12, Ljsz;->b:I

    iput-object v3, v12, Ljsz;->f:Ljava/lang/String;

    iget-object v3, v4, Lmzk;->c:Lmoo;

    .line 12
    invoke-virtual {v11}, Lmnz;->isMutable()Z

    move-result v10

    if-nez v10, :cond_2

    .line 13
    invoke-virtual {v5}, Lmns;->o()V

    :cond_2
    iget-object v10, v5, Lmns;->b:Lmnz;

    .line 14
    check-cast v10, Ljsz;

    iget-object v11, v10, Ljsz;->c:Lmoo;

    .line 15
    invoke-interface {v11}, Lmoo;->c()Z

    move-result v12

    if-nez v12, :cond_3

    .line 16
    invoke-static {v11}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    move-result-object v11

    iput-object v11, v10, Ljsz;->c:Lmoo;

    :cond_3
    iget-object v10, v10, Ljsz;->c:Lmoo;

    .line 17
    invoke-static {v3, v10}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    iget-object v3, v4, Lmzk;->c:Lmoo;

    .line 18
    invoke-interface {v3}, Lmoo;->size()I

    move-result v3

    .line 19
    new-array v10, v3, [F

    if-nez v3, :cond_4

    .line 20
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v3

    goto :goto_1

    .line 21
    :cond_4
    new-instance v11, Llxn;

    const/4 v12, 0x0

    .line 22
    invoke-direct {v11, v10, v12, v3}, Llxn;-><init>([FII)V

    move-object v3, v11

    .line 23
    :goto_1
    iget-object v10, v5, Lmns;->b:Lmnz;

    .line 24
    invoke-virtual {v10}, Lmnz;->isMutable()Z

    move-result v10

    if-nez v10, :cond_5

    .line 25
    invoke-virtual {v5}, Lmns;->o()V

    :cond_5
    iget-object v10, v5, Lmns;->b:Lmnz;

    .line 26
    check-cast v10, Ljsz;

    iget-object v11, v10, Ljsz;->d:Lmoe;

    .line 27
    invoke-interface {v11}, Lmoe;->c()Z

    move-result v12

    if-nez v12, :cond_6

    .line 28
    invoke-static {v11}, Lmnz;->mutableCopy(Lmoe;)Lmoe;

    move-result-object v11

    iput-object v11, v10, Ljsz;->d:Lmoe;

    :cond_6
    iget-object v10, v10, Ljsz;->d:Lmoe;

    .line 29
    invoke-static {v3, v10}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 30
    sget-object v3, Lmxr;->b:Lmnx;

    .line 31
    invoke-virtual {v4, v3}, Lmnv;->c(Lmnx;)V

    iget-object v10, v4, Lmnv;->i:Lmnn;

    .line 32
    iget-object v3, v3, Lmnx;->d:Lmnw;

    iget-boolean v11, v3, Lmnw;->c:Z

    if-eqz v11, :cond_30

    .line 33
    invoke-virtual {v10, v3}, Lmnn;->k(Lmnw;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_7

    goto :goto_3

    .line 34
    :cond_7
    check-cast v3, Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-eqz v3, :cond_b

    sget-object v3, Lmxr;->b:Lmnx;

    .line 35
    invoke-virtual {v4, v3}, Lmnv;->c(Lmnx;)V

    iget-object v10, v4, Lmnv;->i:Lmnn;

    .line 36
    iget-object v11, v3, Lmnx;->d:Lmnw;

    invoke-virtual {v10, v11}, Lmnn;->k(Lmnw;)Ljava/lang/Object;

    move-result-object v10

    if-nez v10, :cond_8

    .line 37
    iget-object v3, v3, Lmnx;->b:Ljava/lang/Object;

    goto :goto_2

    .line 38
    :cond_8
    invoke-virtual {v3, v10}, Lmnx;->ae(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    .line 39
    :goto_2
    check-cast v3, Ljava/lang/Iterable;

    iget-object v10, v5, Lmns;->b:Lmnz;

    .line 40
    invoke-virtual {v10}, Lmnz;->isMutable()Z

    move-result v10

    if-nez v10, :cond_9

    .line 41
    invoke-virtual {v5}, Lmns;->o()V

    :cond_9
    iget-object v10, v5, Lmns;->b:Lmnz;

    .line 42
    check-cast v10, Ljsz;

    iget-object v11, v10, Ljsz;->e:Lmoo;

    .line 43
    invoke-interface {v11}, Lmoo;->c()Z

    move-result v12

    if-nez v12, :cond_a

    .line 44
    invoke-static {v11}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    move-result-object v11

    iput-object v11, v10, Ljsz;->e:Lmoo;

    :cond_a
    iget-object v10, v10, Ljsz;->e:Lmoo;

    .line 45
    invoke-static {v3, v10}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 46
    :cond_b
    :goto_3
    iget-object v3, v1, Ljun;->b:Ljuo;

    iget-object v3, v3, Ljuo;->k:Ljut;

    iget-boolean v10, v3, Ljut;->v:Z

    if-nez v10, :cond_c

    iget-boolean v10, v3, Ljut;->w:Z

    if-nez v10, :cond_c

    iget-object v3, v3, Ljut;->p:Lj$/util/Optional;

    .line 47
    invoke-virtual {v3}, Lj$/util/Optional;->isPresent()Z

    move-result v3

    if-eqz v3, :cond_26

    :cond_c
    iget-object v3, v4, Lmzk;->d:Lmoo;

    .line 48
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_26

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lmzq;

    .line 49
    sget-object v11, Ljtq;->a:Ljtq;

    .line 50
    invoke-virtual {v11}, Lmnz;->createBuilder()Lmns;

    move-result-object v11

    iget-object v12, v10, Lmzq;->c:Lmoo;

    iget-object v15, v11, Lmns;->b:Lmnz;

    .line 51
    invoke-virtual {v15}, Lmnz;->isMutable()Z

    move-result v15

    if-nez v15, :cond_d

    .line 52
    invoke-virtual {v11}, Lmns;->o()V

    :cond_d
    iget-object v15, v11, Lmns;->b:Lmnz;

    .line 53
    check-cast v15, Ljtq;

    move-object/from16 v18, v3

    iget-object v3, v15, Ljtq;->c:Lmoo;

    .line 54
    invoke-interface {v3}, Lmoo;->c()Z

    move-result v19

    if-nez v19, :cond_e

    .line 55
    invoke-static {v3}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    move-result-object v3

    iput-object v3, v15, Ljtq;->c:Lmoo;

    :cond_e
    iget-object v3, v15, Ljtq;->c:Lmoo;

    .line 56
    invoke-static {v12, v3}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    iget-object v3, v1, Ljun;->b:Ljuo;

    iget-object v3, v3, Ljuo;->k:Ljut;

    iget-boolean v3, v3, Ljut;->v:Z

    if-eqz v3, :cond_11

    iget-object v3, v4, Lmzk;->f:Lnaf;

    if-nez v3, :cond_f

    .line 57
    sget-object v3, Lnaf;->a:Lnaf;

    :cond_f
    move-object v12, v4

    iget-wide v3, v3, Lnaf;->c:J

    const-wide/16 v19, 0x3e8

    div-long v3, v3, v19

    move-object/from16 v19, v12

    move-object v15, v13

    iget-wide v12, v10, Lmzq;->d:J

    add-long/2addr v12, v3

    iget-object v3, v11, Lmns;->b:Lmnz;

    .line 58
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_10

    .line 59
    invoke-virtual {v11}, Lmns;->o()V

    :cond_10
    iget-object v3, v11, Lmns;->b:Lmnz;

    .line 60
    check-cast v3, Ljtq;

    iget v4, v3, Ljtq;->b:I

    const/16 v17, 0x1

    or-int/lit8 v4, v4, 0x1

    iput v4, v3, Ljtq;->b:I

    iput-wide v12, v3, Ljtq;->d:J

    goto :goto_5

    :cond_11
    move-object/from16 v19, v4

    move-object v15, v13

    :goto_5
    iget-object v3, v1, Ljun;->b:Ljuo;

    iget v4, v3, Ljuo;->i:I

    if-eqz v4, :cond_1c

    iget-object v3, v3, Ljuo;->k:Ljut;

    iget-boolean v3, v3, Ljut;->w:Z

    if-eqz v3, :cond_1c

    iget-object v3, v10, Lmzq;->f:Lmoo;

    .line 61
    invoke-interface {v3}, Lmoo;->size()I

    move-result v3

    if-eqz v3, :cond_1c

    iget-object v3, v10, Lmzq;->f:Lmoo;

    .line 62
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_12
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1a

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lnag;

    iget v12, v4, Lnag;->b:I

    iget-object v13, v1, Ljun;->b:Ljuo;

    iget v13, v13, Ljuo;->i:I

    if-ne v12, v13, :cond_12

    iget v3, v4, Lnag;->c:I

    invoke-static {v3}, La;->B(I)I

    move-result v3

    if-nez v3, :cond_13

    const/4 v3, 0x1

    :cond_13
    add-int/lit8 v3, v3, -0x1

    if-eqz v3, :cond_18

    const/4 v4, 0x1

    if-eq v3, v4, :cond_17

    const/4 v4, 0x2

    if-eq v3, v4, :cond_16

    const/4 v4, 0x3

    if-eq v3, v4, :cond_15

    const/4 v4, 0x4

    if-eq v3, v4, :cond_14

    const/4 v3, 0x6

    goto :goto_6

    :cond_14
    const/4 v3, 0x5

    goto :goto_6

    :cond_15
    const/4 v3, 0x4

    goto :goto_6

    :cond_16
    const/4 v3, 0x3

    goto :goto_6

    :cond_17
    const/4 v3, 0x2

    goto :goto_6

    :cond_18
    const/4 v3, 0x1

    :goto_6
    iget-object v4, v11, Lmns;->b:Lmnz;

    .line 63
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    move-result v4

    if-nez v4, :cond_19

    .line 64
    invoke-virtual {v11}, Lmns;->o()V

    :cond_19
    iget-object v4, v11, Lmns;->b:Lmnz;

    .line 65
    check-cast v4, Ljtq;

    add-int/lit8 v3, v3, -0x1

    iput v3, v4, Ljtq;->e:I

    iget v3, v4, Ljtq;->b:I

    const/4 v12, 0x2

    or-int/2addr v3, v12

    iput v3, v4, Ljtq;->b:I

    goto :goto_7

    .line 66
    :cond_1a
    iget-object v3, v11, Lmns;->b:Lmnz;

    .line 67
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_1b

    .line 68
    invoke-virtual {v11}, Lmns;->o()V

    :cond_1b
    iget-object v3, v11, Lmns;->b:Lmnz;

    .line 69
    check-cast v3, Ljtq;

    const/4 v4, 0x0

    iput v4, v3, Ljtq;->e:I

    iget v4, v3, Ljtq;->b:I

    const/4 v12, 0x2

    or-int/2addr v4, v12

    iput v4, v3, Ljtq;->b:I

    .line 70
    :cond_1c
    :goto_7
    iget v3, v10, Lmzq;->b:I

    const/4 v4, 0x2

    and-int/2addr v3, v4

    if-eqz v3, :cond_23

    iget-object v3, v1, Ljun;->b:Ljuo;

    iget-object v3, v3, Ljuo;->k:Ljut;

    iget-object v3, v3, Ljut;->p:Lj$/util/Optional;

    .line 71
    invoke-virtual {v3}, Lj$/util/Optional;->isPresent()Z

    move-result v3

    if-eqz v3, :cond_23

    iget-object v3, v1, Ljun;->b:Ljuo;

    iget-object v3, v3, Ljuo;->k:Ljut;

    iget-object v3, v3, Ljut;->p:Lj$/util/Optional;

    .line 72
    invoke-virtual {v3}, Lj$/util/Optional;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lmyq;

    iget v3, v3, Lmyq;->c:I

    invoke-static {v3}, La;->C(I)I

    move-result v3

    if-nez v3, :cond_1d

    goto/16 :goto_8

    :cond_1d
    const/4 v4, 0x1

    if-eq v3, v4, :cond_23

    .line 73
    sget-object v3, Ljuo;->a:Llob;

    invoke-virtual {v3}, Llns;->f()Lloq;

    move-result-object v3

    .line 74
    check-cast v3, Llnz;

    const/16 v4, 0x3b7

    invoke-interface {v3, v9, v6, v4, v8}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v3

    check-cast v3, Llnz;

    const-string v4, "Setting diarization info in soda response"

    invoke-interface {v3, v4}, Llnz;->s(Ljava/lang/String;)V

    .line 75
    sget-object v3, Ljsy;->a:Ljsy;

    .line 76
    invoke-virtual {v3}, Lmnz;->createBuilder()Lmns;

    move-result-object v3

    iget-object v4, v10, Lmzq;->e:Lmzi;

    if-nez v4, :cond_1e

    .line 77
    sget-object v4, Lmzi;->a:Lmzi;

    :cond_1e
    iget-object v4, v4, Lmzi;->b:Ljava/lang/String;

    iget-object v12, v3, Lmns;->b:Lmnz;

    .line 78
    invoke-virtual {v12}, Lmnz;->isMutable()Z

    move-result v12

    if-nez v12, :cond_1f

    .line 79
    invoke-virtual {v3}, Lmns;->o()V

    :cond_1f
    iget-object v12, v3, Lmns;->b:Lmnz;

    .line 80
    move-object v13, v12

    check-cast v13, Ljsy;

    .line 81
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v20, v6

    iget v6, v13, Ljsy;->b:I

    const/16 v17, 0x1

    or-int/lit8 v6, v6, 0x1

    iput v6, v13, Ljsy;->b:I

    iput-object v4, v13, Ljsy;->c:Ljava/lang/String;

    iget-object v4, v10, Lmzq;->e:Lmzi;

    if-nez v4, :cond_20

    sget-object v4, Lmzi;->a:Lmzi;

    :cond_20
    iget-boolean v4, v4, Lmzi;->c:Z

    .line 82
    invoke-virtual {v12}, Lmnz;->isMutable()Z

    move-result v6

    if-nez v6, :cond_21

    .line 83
    invoke-virtual {v3}, Lmns;->o()V

    :cond_21
    iget-object v6, v3, Lmns;->b:Lmnz;

    .line 84
    check-cast v6, Ljsy;

    iget v10, v6, Ljsy;->b:I

    const/4 v12, 0x2

    or-int/2addr v10, v12

    iput v10, v6, Ljsy;->b:I

    iput-boolean v4, v6, Ljsy;->d:Z

    .line 85
    invoke-virtual {v3}, Lmns;->j()Lmnz;

    move-result-object v3

    check-cast v3, Ljsy;

    iget-object v4, v11, Lmns;->b:Lmnz;

    .line 86
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    move-result v4

    if-nez v4, :cond_22

    .line 87
    invoke-virtual {v11}, Lmns;->o()V

    :cond_22
    iget-object v4, v11, Lmns;->b:Lmnz;

    .line 88
    check-cast v4, Ljtq;

    .line 89
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v3, v4, Ljtq;->f:Ljsy;

    iget v3, v4, Ljtq;->b:I

    const/4 v6, 0x4

    or-int/2addr v3, v6

    iput v3, v4, Ljtq;->b:I

    goto :goto_9

    :cond_23
    :goto_8
    move-object/from16 v20, v6

    .line 90
    :goto_9
    invoke-virtual {v11}, Lmns;->j()Lmnz;

    move-result-object v3

    check-cast v3, Ljtq;

    iget-object v4, v5, Lmns;->b:Lmnz;

    .line 91
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    move-result v4

    if-nez v4, :cond_24

    .line 92
    invoke-virtual {v5}, Lmns;->o()V

    :cond_24
    iget-object v4, v5, Lmns;->b:Lmnz;

    .line 93
    check-cast v4, Ljsz;

    .line 94
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v6, v4, Ljsz;->g:Lmoo;

    .line 95
    invoke-interface {v6}, Lmoo;->c()Z

    move-result v10

    if-nez v10, :cond_25

    .line 96
    invoke-static {v6}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    move-result-object v6

    iput-object v6, v4, Ljsz;->g:Lmoo;

    :cond_25
    iget-object v4, v4, Ljsz;->g:Lmoo;

    .line 97
    invoke-interface {v4, v3}, Lmoo;->add(Ljava/lang/Object;)Z

    move-object v13, v15

    move-object/from16 v3, v18

    move-object/from16 v4, v19

    move-object/from16 v6, v20

    const/4 v15, 0x1

    goto/16 :goto_4

    :cond_26
    move-object v15, v13

    .line 98
    iget-object v3, v1, Ljun;->b:Ljuo;

    iget-object v3, v3, Ljuo;->l:Ljur;

    .line 99
    invoke-virtual {v5}, Lmns;->j()Lmnz;

    move-result-object v4

    check-cast v4, Ljsz;

    sget-object v5, Ljto;->a:Llob;

    invoke-virtual {v5}, Llns;->c()Lloq;

    move-result-object v5

    .line 100
    check-cast v5, Llnz;

    move-object v10, v15

    const/16 v6, 0xed

    invoke-interface {v5, v10, v7, v6, v14}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v5

    check-cast v5, Llnz;

    const-string v6, "#onResults: %s"

    invoke-interface {v5, v6, v4}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    move-object v5, v3

    check-cast v5, Ljtn;

    iget-object v5, v5, Ljtn;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 101
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v5

    if-eqz v5, :cond_27

    sget-object v3, Ljto;->a:Llob;

    invoke-virtual {v3}, Llns;->h()Lloq;

    move-result-object v3

    .line 102
    check-cast v3, Llnz;

    const/16 v4, 0xef

    invoke-interface {v3, v10, v7, v4, v14}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v3

    check-cast v3, Llnz;

    const-string v4, "#onResults already finished - ignoring"

    invoke-interface {v3, v4}, Llnz;->s(Ljava/lang/String;)V

    goto/16 :goto_17

    .line 103
    :cond_27
    invoke-static {v4}, Ljto;->b(Ljsz;)Z

    move-result v5

    if-nez v5, :cond_28

    move-object v5, v3

    check-cast v5, Ljtn;

    iget-object v5, v5, Ljtn;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v6, 0x1

    .line 104
    invoke-virtual {v5, v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    goto :goto_a

    .line 105
    :cond_28
    sget-object v5, Ljto;->a:Llob;

    invoke-virtual {v5}, Llns;->f()Lloq;

    move-result-object v5

    .line 106
    check-cast v5, Llnz;

    const/16 v6, 0xf6

    invoke-interface {v5, v10, v7, v6, v14}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v5

    check-cast v5, Llnz;

    const-string v6, "#onResults empty final recognition results"

    invoke-interface {v5, v6}, Llnz;->s(Ljava/lang/String;)V

    .line 107
    :goto_a
    invoke-static {v4}, Ljto;->b(Ljsz;)Z

    move-result v5

    if-eqz v5, :cond_29

    move-object v5, v3

    check-cast v5, Ljtn;

    iget-object v5, v5, Ljtn;->f:Ljto;

    iget-object v5, v5, Ljto;->c:Ljut;

    iget-boolean v5, v5, Ljut;->i:Z

    if-eqz v5, :cond_5b

    :cond_29
    sget-object v5, Ljto;->a:Llob;

    invoke-virtual {v5}, Llns;->f()Lloq;

    move-result-object v5

    .line 108
    check-cast v5, Llnz;

    const/16 v6, 0xfb

    invoke-interface {v5, v10, v7, v6, v14}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v5

    check-cast v5, Llnz;

    move-object v6, v3

    check-cast v6, Ljtn;

    iget-object v6, v6, Ljtn;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v6

    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    const-string v7, "#onResults withSpeech: %b"

    invoke-interface {v5, v7, v6}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v3, Ljtn;

    iget-object v3, v3, Ljtn;->f:Ljto;

    iget-object v3, v3, Ljto;->e:Ljur;

    new-instance v5, Landroid/os/Bundle;

    .line 109
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    new-instance v6, Ljava/util/ArrayList;

    iget-object v7, v4, Ljsz;->c:Lmoo;

    .line 110
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    const-string v7, "results_recognition"

    .line 111
    invoke-virtual {v5, v7, v6}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    iget-object v6, v4, Ljsz;->f:Ljava/lang/String;

    const-string v7, "current_locale"

    .line 112
    invoke-virtual {v5, v7, v6}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v6, v4, Ljsz;->e:Lmoo;

    .line 113
    invoke-interface {v6}, Lmoo;->size()I

    move-result v6

    if-lez v6, :cond_2a

    iget-object v6, v4, Ljsz;->e:Lmoo;

    .line 114
    invoke-static {v6}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    move-result-object v6

    new-instance v7, Ljvb;

    const/4 v8, 0x0

    invoke-direct {v7, v8}, Ljvb;-><init>(I)V

    .line 115
    invoke-interface {v6, v7}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    move-result-object v6

    new-instance v7, Ljvc;

    invoke-direct {v7}, Ljvc;-><init>()V

    .line 116
    invoke-static {v7}, Lj$/util/stream/Collectors;->toCollection(Ljava/util/function/Supplier;)Lj$/util/stream/Collector;

    move-result-object v7

    invoke-interface {v6, v7}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/ArrayList;

    const-string v7, "results_alternatives"

    .line 117
    invoke-virtual {v5, v7, v6}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    :cond_2a
    iget-object v6, v4, Ljsz;->d:Lmoe;

    .line 118
    invoke-interface {v6}, Lmoe;->size()I

    move-result v6

    if-lez v6, :cond_2c

    iget-object v6, v4, Ljsz;->d:Lmoe;

    .line 119
    invoke-interface {v6}, Ljava/util/Collection;->toArray()[Ljava/lang/Object;

    move-result-object v6

    .line 120
    array-length v7, v6

    new-array v8, v7, [F

    const/4 v15, 0x0

    :goto_b
    if-ge v15, v7, :cond_2b

    .line 121
    aget-object v9, v6, v15

    invoke-static {v9}, Lhgz;->at(Ljava/lang/Object;)V

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    move-result v9

    aput v9, v8, v15

    add-int/lit8 v15, v15, 0x1

    goto :goto_b

    :cond_2b
    const-string v6, "confidence_scores"

    .line 122
    invoke-virtual {v5, v6, v8}, Landroid/os/Bundle;->putFloatArray(Ljava/lang/String;[F)V

    .line 123
    :cond_2c
    sget v6, Lus;->a:I

    iget-object v6, v4, Ljsz;->g:Lmoo;

    .line 124
    invoke-interface {v6}, Lmoo;->size()I

    move-result v6

    if-lez v6, :cond_2d

    iget-object v6, v4, Ljsz;->g:Lmoo;

    .line 125
    invoke-static {v6}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    move-result-object v6

    new-instance v7, Ljvd;

    invoke-direct {v7}, Ljvd;-><init>()V

    .line 126
    invoke-interface {v6, v7}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    move-result-object v6

    new-instance v7, Ljvb;

    const/4 v8, 0x2

    invoke-direct {v7, v8}, Ljvb;-><init>(I)V

    .line 127
    invoke-interface {v6, v7}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    move-result-object v6

    new-instance v7, Ljvc;

    invoke-direct {v7}, Ljvc;-><init>()V

    .line 128
    invoke-static {v7}, Lj$/util/stream/Collectors;->toCollection(Ljava/util/function/Supplier;)Lj$/util/stream/Collector;

    move-result-object v7

    invoke-interface {v6, v7}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/ArrayList;

    const-string v7, "recognition_parts"

    .line 129
    invoke-virtual {v5, v7, v6}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    :cond_2d
    move-object v6, v3

    check-cast v6, Ljvl;

    iget-object v6, v6, Ljvl;->b:Ljut;

    iget-boolean v6, v6, Ljut;->i:Z

    if-eqz v6, :cond_2f

    move-object v6, v3

    check-cast v6, Ljvl;

    iget-object v6, v6, Ljvl;->d:Lkbj;

    iget-object v7, v6, Lkbj;->b:Ljava/lang/Object;

    check-cast v7, Ljvv;

    .line 130
    invoke-virtual {v7}, Ljvv;->a()V

    iget-object v7, v6, Lkbj;->c:Ljava/lang/Object;

    check-cast v7, Landroid/content/Intent;

    .line 131
    invoke-static {v7}, Ljtd;->c(Landroid/content/Intent;)Ljava/lang/String;

    move-result-object v7

    if-nez v7, :cond_2e

    const-string v7, "final_result"

    const/4 v8, 0x1

    .line 132
    invoke-virtual {v5, v7, v8}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    iget-object v6, v6, Lkbj;->a:Ljava/lang/Object;

    new-instance v7, Ljvs;

    check-cast v6, Landroid/speech/RecognitionService$Callback;

    const/4 v8, 0x4

    invoke-direct {v7, v6, v5, v8}, Ljvs;-><init>(Landroid/speech/RecognitionService$Callback;Landroid/os/Bundle;I)V

    .line 133
    invoke-static {v7}, Lkbj;->c(Ljvu;)V

    goto :goto_c

    .line 134
    :cond_2e
    iget-object v6, v6, Lkbj;->a:Ljava/lang/Object;

    new-instance v7, Ljvs;

    check-cast v6, Landroid/speech/RecognitionService$Callback;

    const/4 v8, 0x5

    invoke-direct {v7, v6, v5, v8}, Ljvs;-><init>(Landroid/speech/RecognitionService$Callback;Landroid/os/Bundle;I)V

    .line 135
    invoke-static {v7}, Lkbj;->c(Ljvu;)V

    goto :goto_c

    :cond_2f
    move-object v6, v3

    check-cast v6, Ljvl;

    iget-object v6, v6, Ljvl;->d:Lkbj;

    iget-object v7, v6, Lkbj;->b:Ljava/lang/Object;

    check-cast v7, Ljvv;

    .line 136
    invoke-virtual {v7}, Ljvv;->a()V

    iget-object v7, v6, Lkbj;->a:Ljava/lang/Object;

    new-instance v8, Ljvs;

    check-cast v7, Landroid/speech/RecognitionService$Callback;

    const/4 v9, 0x6

    invoke-direct {v8, v7, v5, v9}, Ljvs;-><init>(Landroid/speech/RecognitionService$Callback;Landroid/os/Bundle;I)V

    .line 137
    invoke-static {v8}, Lkbj;->c(Ljvu;)V

    iget-object v5, v6, Lkbj;->b:Ljava/lang/Object;

    check-cast v5, Ljvv;

    iget-object v5, v5, Ljvv;->b:Lj$/util/concurrent/ConcurrentHashMap;

    iget-object v6, v6, Lkbj;->a:Ljava/lang/Object;

    .line 138
    invoke-virtual {v5, v6}, Lj$/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    :goto_c
    move-object v5, v3

    check-cast v5, Ljvl;

    iget-object v5, v5, Ljvl;->c:Ljvm;

    iget-object v5, v5, Ljvm;->e:Lj$/util/Optional;

    check-cast v3, Ljvl;

    iget-object v3, v3, Ljvl;->a:Ljava/lang/String;

    .line 140
    new-instance v6, Ljvg;

    const/4 v7, 0x2

    invoke-direct {v6, v3, v4, v7}, Ljvg;-><init>(Ljava/lang/String;Ljava/lang/Object;I)V

    invoke-virtual {v5, v6}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    goto/16 :goto_17

    .line 141
    :cond_30
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "getRepeatedField() can only be called on repeated fields."

    .line 142
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_31
    move-object/from16 v16, v10

    move-object v10, v13

    const/4 v5, 0x2

    if-ne v4, v5, :cond_5b

    .line 143
    sget-object v4, Ljuo;->a:Llob;

    invoke-virtual {v4}, Llns;->f()Lloq;

    move-result-object v4

    .line 144
    check-cast v4, Llnz;

    sget-object v5, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const/4 v6, 0x5

    invoke-interface {v4, v6, v5}, Llnz;->g(ILjava/util/concurrent/TimeUnit;)Lloq;

    move-result-object v4

    check-cast v4, Llnz;

    const-string v5, "handlePartialResult"

    const/16 v6, 0x3e7

    invoke-interface {v4, v9, v5, v6, v8}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v4

    check-cast v4, Llnz;

    const-string v5, "#handlePartialResult"

    invoke-interface {v4, v5}, Llnz;->s(Ljava/lang/String;)V

    iget v4, v3, Lmzz;->b:I

    const/4 v5, 0x2

    if-ne v4, v5, :cond_32

    iget-object v4, v3, Lmzz;->c:Ljava/lang/Object;

    .line 145
    check-cast v4, Lmzw;

    goto :goto_d

    .line 146
    :cond_32
    sget-object v4, Lmzw;->a:Lmzw;

    .line 147
    :goto_d
    sget-object v5, Ljtv;->a:Ljtv;

    .line 148
    invoke-virtual {v5}, Lmnz;->createBuilder()Lmns;

    move-result-object v5

    iget-object v4, v4, Lmzw;->c:Lmoo;

    const/4 v6, 0x0

    .line 149
    invoke-interface {v4, v6}, Lmoo;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    iget-object v6, v5, Lmns;->b:Lmnz;

    .line 150
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    move-result v6

    if-nez v6, :cond_33

    .line 151
    invoke-virtual {v5}, Lmns;->o()V

    :cond_33
    iget-object v6, v5, Lmns;->b:Lmnz;

    .line 152
    move-object v7, v6

    check-cast v7, Ljtv;

    .line 153
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v8, v7, Ljtv;->b:I

    const/4 v9, 0x1

    or-int/2addr v8, v9

    iput v8, v7, Ljtv;->b:I

    iput-object v4, v7, Ljtv;->c:Ljava/lang/String;

    iget-object v3, v3, Lmzz;->f:Ljava/lang/String;

    .line 154
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    move-result v4

    if-nez v4, :cond_34

    .line 155
    invoke-virtual {v5}, Lmns;->o()V

    :cond_34
    iget-object v4, v5, Lmns;->b:Lmnz;

    .line 156
    check-cast v4, Ljtv;

    .line 157
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v6, v4, Ljtv;->b:I

    const/4 v7, 0x4

    or-int/2addr v6, v7

    iput v6, v4, Ljtv;->b:I

    iput-object v3, v4, Ljtv;->e:Ljava/lang/String;

    .line 158
    invoke-virtual {v5}, Lmns;->j()Lmnz;

    move-result-object v3

    check-cast v3, Ljtv;

    iget-object v4, v1, Ljun;->b:Ljuo;

    iget-object v4, v4, Ljuo;->l:Ljur;

    sget-object v5, Ljto;->a:Llob;

    invoke-virtual {v5}, Llns;->c()Lloq;

    move-result-object v5

    .line 159
    check-cast v5, Llnz;

    const-string v6, "onPartialResults"

    const/16 v7, 0x102

    invoke-interface {v5, v10, v6, v7, v14}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v5

    check-cast v5, Llnz;

    const-string v6, "#onPartialResults: %s"

    invoke-interface {v5, v6, v3}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    move-object v5, v4

    check-cast v5, Ljtn;

    iget-object v5, v5, Ljtn;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 160
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v5

    if-eqz v5, :cond_35

    sget-object v3, Ljto;->a:Llob;

    invoke-virtual {v3}, Llns;->h()Lloq;

    move-result-object v3

    .line 161
    check-cast v3, Llnz;

    const-string v4, "onPartialResults"

    const/16 v5, 0x104

    invoke-interface {v3, v10, v4, v5, v14}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v3

    check-cast v3, Llnz;

    const-string v4, "#onPartialResults already finished - ignoring"

    invoke-interface {v3, v4}, Llnz;->s(Ljava/lang/String;)V

    goto/16 :goto_17

    :cond_35
    check-cast v4, Ljtn;

    iget-object v4, v4, Ljtn;->f:Ljto;

    iget-object v4, v4, Ljto;->e:Ljur;

    new-instance v5, Landroid/os/Bundle;

    .line 162
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    iget-object v6, v3, Ljtv;->c:Ljava/lang/String;

    filled-new-array {v6}, [Ljava/lang/String;

    move-result-object v6

    .line 163
    invoke-static {v6}, Lhie;->P([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v6

    const-string v7, "results_recognition"

    .line 164
    invoke-virtual {v5, v7, v6}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    iget-object v6, v3, Ljtv;->d:Ljava/lang/String;

    filled-new-array {v6}, [Ljava/lang/String;

    move-result-object v6

    .line 165
    invoke-static {v6}, Lhie;->P([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v6

    const-string v7, "android.speech.extra.UNSTABLE_TEXT"

    .line 166
    invoke-virtual {v5, v7, v6}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    iget-object v6, v3, Ljtv;->e:Ljava/lang/String;

    const-string v7, "current_locale"

    .line 167
    invoke-virtual {v5, v7, v6}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    move-object v6, v4

    check-cast v6, Ljvl;

    iget-object v6, v6, Ljvl;->c:Ljvm;

    iget-object v6, v6, Ljvm;->e:Lj$/util/Optional;

    move-object v7, v4

    check-cast v7, Ljvl;

    iget-object v7, v7, Ljvl;->a:Ljava/lang/String;

    .line 168
    new-instance v8, Ljvg;

    const/4 v9, 0x0

    invoke-direct {v8, v7, v3, v9}, Ljvg;-><init>(Ljava/lang/String;Ljava/lang/Object;I)V

    invoke-virtual {v6, v8}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    check-cast v4, Ljvl;

    iget-object v3, v4, Ljvl;->d:Lkbj;

    .line 169
    invoke-virtual {v3, v5}, Lkbj;->b(Landroid/os/Bundle;)V

    goto/16 :goto_17

    :cond_36
    move-object/from16 v16, v10

    move-object v10, v13

    and-int/lit8 v6, v11, 0x8

    if-eqz v6, :cond_3e

    .line 170
    iget-object v5, v2, Lnaa;->e:Lmzj;

    if-nez v5, :cond_37

    .line 171
    sget-object v5, Lmzj;->a:Lmzj;

    :cond_37
    iget v5, v5, Lmzj;->b:I

    const/4 v6, 0x1

    and-int/2addr v5, v6

    if-eqz v5, :cond_5b

    iget-object v5, v2, Lnaa;->e:Lmzj;

    if-nez v5, :cond_38

    sget-object v5, Lmzj;->a:Lmzj;

    :cond_38
    iget v5, v5, Lmzj;->c:I

    invoke-static {v5}, Ldor;->B(I)I

    move-result v5
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    if-nez v5, :cond_39

    const/4 v5, 0x1

    :cond_39
    const-string v6, "com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceImpl$2"

    const-string v7, "RecognitionServiceImpl.java"

    const/4 v8, 0x1

    if-ne v5, v8, :cond_3a

    :try_start_7
    iget-object v3, v1, Ljun;->b:Ljuo;

    iget-object v3, v3, Ljuo;->l:Ljur;

    sget-object v5, Ljto;->a:Llob;

    invoke-virtual {v5}, Llns;->f()Lloq;

    move-result-object v5

    .line 172
    check-cast v5, Llnz;

    const/16 v8, 0xae

    invoke-interface {v5, v10, v4, v8, v14}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v5

    check-cast v5, Llnz;

    const-string v8, "#onStartOfSpeech"

    invoke-interface {v5, v8}, Llnz;->s(Ljava/lang/String;)V

    move-object v5, v3

    check-cast v5, Ljtn;

    iget-object v5, v5, Ljtn;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v8, 0x1

    .line 173
    invoke-virtual {v5, v8}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    move-object v5, v3

    check-cast v5, Ljtn;

    iget-object v5, v5, Ljtn;->f:Ljto;

    iget-object v5, v5, Ljto;->e:Ljur;

    sget-object v8, Ljvm;->a:Llob;

    invoke-virtual {v8}, Llns;->f()Lloq;

    move-result-object v8

    .line 174
    check-cast v8, Llnz;

    const/16 v9, 0xed

    invoke-interface {v8, v6, v4, v9, v7}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v4

    check-cast v4, Llnz;

    const-string v6, "RecognitionService#onStartOfSpeech"

    invoke-interface {v4, v6}, Llnz;->s(Ljava/lang/String;)V

    move-object v4, v5

    check-cast v4, Ljvl;

    iget-object v4, v4, Ljvl;->d:Lkbj;

    iget-object v4, v4, Lkbj;->a:Ljava/lang/Object;

    .line 175
    invoke-static {v4}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v6, Ljvt;

    check-cast v4, Landroid/speech/RecognitionService$Callback;

    const/4 v7, 0x2

    invoke-direct {v6, v4, v7}, Ljvt;-><init>(Landroid/speech/RecognitionService$Callback;I)V

    invoke-static {v6}, Lkbj;->c(Ljvu;)V

    move-object v4, v5

    check-cast v4, Ljvl;

    iget-object v4, v4, Ljvl;->c:Ljvm;

    iget-object v4, v4, Ljvm;->e:Lj$/util/Optional;

    check-cast v5, Ljvl;

    iget-object v5, v5, Ljvl;->a:Ljava/lang/String;

    .line 176
    new-instance v6, Ljvi;

    const/4 v7, 0x0

    invoke-direct {v6, v5, v7}, Ljvi;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v4, v6}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    move-object v4, v3

    check-cast v4, Ljtn;

    iget-object v4, v4, Ljtn;->f:Ljto;

    iget-object v4, v4, Ljto;->c:Ljut;

    iget v4, v4, Ljut;->g:I

    if-lez v4, :cond_5b

    check-cast v3, Ljtn;

    iget-object v3, v3, Ljtn;->d:Ljava/util/concurrent/atomic/AtomicReference;

    .line 177
    new-instance v4, Ljtj;

    invoke-direct {v4}, Ljtj;-><init>()V

    .line 178
    invoke-static {v3, v4}, Lj$/util/concurrent/atomic/DesugarAtomicReference;->getAndUpdate(Ljava/util/concurrent/atomic/AtomicReference;Ljava/util/function/UnaryOperator;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lmap;

    goto/16 :goto_17

    :cond_3a
    const/4 v4, 0x2

    if-eq v5, v4, :cond_3b

    const/4 v4, 0x4

    if-ne v5, v4, :cond_5b

    :cond_3b
    iget-object v4, v1, Ljun;->b:Ljuo;

    iget-object v4, v4, Ljuo;->l:Ljur;

    sget-object v5, Ljto;->a:Llob;

    invoke-virtual {v5}, Llns;->f()Lloq;

    move-result-object v5

    .line 179
    check-cast v5, Llnz;

    const/16 v8, 0xc0

    invoke-interface {v5, v10, v3, v8, v14}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v5

    check-cast v5, Llnz;

    const-string v8, "#onEndOfSpeech"

    invoke-interface {v5, v8}, Llnz;->s(Ljava/lang/String;)V

    move-object v5, v4

    check-cast v5, Ljtn;

    iget-object v5, v5, Ljtn;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v8, 0x0

    .line 180
    invoke-virtual {v5, v8}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    move-object v5, v4

    check-cast v5, Ljtn;

    iget-object v5, v5, Ljtn;->f:Ljto;

    iget-object v5, v5, Ljto;->e:Ljur;

    sget-object v8, Ljvm;->a:Llob;

    invoke-virtual {v8}, Llns;->f()Lloq;

    move-result-object v8

    .line 181
    check-cast v8, Llnz;

    const/16 v9, 0xf4

    invoke-interface {v8, v6, v3, v9, v7}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v3

    check-cast v3, Llnz;

    const-string v6, "RecognitionService#onEndOfSpeech"

    invoke-interface {v3, v6}, Llnz;->s(Ljava/lang/String;)V

    move-object v3, v5

    check-cast v3, Ljvl;

    iget-object v3, v3, Ljvl;->d:Lkbj;

    iget-object v3, v3, Lkbj;->a:Ljava/lang/Object;

    .line 182
    invoke-static {v3}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v6, Ljvt;

    check-cast v3, Landroid/speech/RecognitionService$Callback;

    const/4 v7, 0x3

    invoke-direct {v6, v3, v7}, Ljvt;-><init>(Landroid/speech/RecognitionService$Callback;I)V

    invoke-static {v6}, Lkbj;->c(Ljvu;)V

    move-object v3, v5

    check-cast v3, Ljvl;

    iget-object v3, v3, Ljvl;->c:Ljvm;

    iget-object v3, v3, Ljvm;->e:Lj$/util/Optional;

    check-cast v5, Ljvl;

    iget-object v5, v5, Ljvl;->a:Ljava/lang/String;

    .line 183
    new-instance v6, Ljvi;

    const/4 v7, 0x2

    invoke-direct {v6, v5, v7}, Ljvi;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v3, v6}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 184
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v5

    move-object v3, v4

    check-cast v3, Ljtn;

    iget-wide v7, v3, Ljtn;->e:J

    move-object v3, v4

    check-cast v3, Ljtn;

    iget-object v3, v3, Ljtn;->f:Ljto;

    iget-object v9, v3, Ljto;->c:Ljut;

    iget v11, v9, Ljut;->f:I

    int-to-long v12, v11

    add-long/2addr v7, v12

    cmp-long v5, v5, v7

    if-ltz v5, :cond_3d

    if-gtz v11, :cond_3c

    iget-boolean v5, v9, Ljut;->i:Z

    if-nez v5, :cond_3d

    :cond_3c
    iget-object v3, v3, Ljto;->f:Ljuu;

    .line 185
    invoke-interface {v3}, Ljuu;->d()V

    :cond_3d
    move-object v3, v4

    check-cast v3, Ljtn;

    iget-object v3, v3, Ljtn;->f:Ljto;

    iget-object v3, v3, Ljto;->c:Ljut;

    iget v5, v3, Ljut;->g:I

    if-lez v5, :cond_5b

    iget-boolean v3, v3, Ljut;->i:Z

    if-eqz v3, :cond_5b

    check-cast v4, Ljtn;

    .line 186
    invoke-virtual {v4, v5}, Ljtn;->f(I)V

    goto/16 :goto_17

    :catchall_1
    move-exception v0

    goto/16 :goto_19

    :cond_3e
    const/high16 v3, 0x1000000

    and-int/2addr v3, v11

    if-eqz v3, :cond_5b

    iget-object v3, v2, Lnaa;->j:Lmzs;

    if-nez v3, :cond_3f

    .line 187
    sget-object v3, Lmzs;->a:Lmzs;

    :cond_3f
    if-eqz v3, :cond_5b

    iget-object v4, v3, Lmzs;->c:Lmoo;

    .line 188
    invoke-interface {v4}, Lmoo;->size()I

    move-result v4

    if-lez v4, :cond_5b

    iget-object v4, v1, Ljun;->b:Ljuo;

    iget-object v4, v4, Ljuo;->l:Ljur;

    sget-object v6, Ljto;->a:Llob;

    invoke-virtual {v6}, Llns;->c()Lloq;

    move-result-object v6

    .line 189
    check-cast v6, Llnz;

    const/16 v7, 0x10c

    invoke-interface {v6, v10, v5, v7, v14}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v6

    check-cast v6, Llnz;

    const-string v7, "#onLangIdEvent: %s"

    invoke-interface {v6, v7, v3}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    move-object v6, v4

    check-cast v6, Ljtn;

    iget-object v6, v6, Ljtn;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 190
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v6

    if-eqz v6, :cond_40

    sget-object v3, Ljto;->a:Llob;

    invoke-virtual {v3}, Llns;->h()Lloq;

    move-result-object v3

    .line 191
    check-cast v3, Llnz;

    const/16 v4, 0x10e

    invoke-interface {v3, v10, v5, v4, v14}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v3

    check-cast v3, Llnz;

    const-string v4, "#onLangIdEvent already finished - ignoring"

    invoke-interface {v3, v4}, Llnz;->s(Ljava/lang/String;)V

    goto/16 :goto_17

    :cond_40
    check-cast v4, Ljtn;

    iget-object v4, v4, Ljtn;->f:Ljto;

    iget-object v4, v4, Ljto;->e:Ljur;

    move-object v5, v4

    check-cast v5, Ljvl;

    iget-object v5, v5, Ljvl;->d:Lkbj;

    iget v6, v3, Lmzs;->f:I

    invoke-static {v6}, Ldor;->B(I)I

    move-result v6

    if-nez v6, :cond_41

    goto :goto_e

    :cond_41
    const/4 v7, 0x2

    if-ne v6, v7, :cond_42

    .line 192
    iget-object v6, v3, Lmzs;->c:Lmoo;

    .line 193
    invoke-interface {v6}, Lmoo;->size()I

    move-result v6

    if-lez v6, :cond_42

    sget-object v6, Ljvv;->a:Llob;

    invoke-virtual {v6}, Llns;->f()Lloq;

    move-result-object v6

    .line 194
    check-cast v6, Llnz;

    const-string v7, "RecognitionServiceWrapper.java"

    const-string v8, "languageDetection"

    const-string v9, "com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceWrapper$1"

    const/16 v11, 0xa1

    invoke-interface {v6, v9, v8, v11, v7}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v6

    check-cast v6, Llnz;

    iget-object v7, v3, Lmzs;->c:Lmoo;

    const/4 v8, 0x0

    .line 195
    invoke-interface {v7, v8}, Lmoo;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lmzt;

    iget-object v7, v7, Lmzt;->c:Ljava/lang/String;

    const-string v8, "ASR successfully switched locale to [%s]"

    .line 196
    invoke-interface {v6, v8, v7}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 197
    :cond_42
    :goto_e
    iget-object v6, v5, Lkbj;->c:Ljava/lang/Object;

    .line 198
    sget v7, Lus;->a:I

    const-string v7, "android.speech.extra.ENABLE_LANGUAGE_DETECTION"

    move-object v8, v6

    check-cast v8, Landroid/content/Intent;

    .line 199
    invoke-virtual {v8, v7}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    move-result v7

    if-nez v7, :cond_44

    const-string v7, "android.speech.extra.ENABLE_LANGUAGE_SWITCH"

    check-cast v6, Landroid/content/Intent;

    .line 200
    invoke-virtual {v6, v7}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_43

    goto :goto_f

    :cond_43
    const/4 v12, 0x0

    goto :goto_10

    :cond_44
    :goto_f
    const/4 v12, 0x1

    :goto_10
    new-instance v6, Landroid/os/Bundle;

    .line 201
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    iget-object v7, v3, Lmzs;->c:Lmoo;

    const/4 v8, 0x0

    .line 202
    invoke-interface {v7, v8}, Lmoo;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lmzt;

    iget-object v7, v7, Lmzt;->c:Ljava/lang/String;

    const-string v8, "detected_language"

    .line 203
    invoke-virtual {v6, v8, v7}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v12, :cond_4d

    iget v7, v3, Lmzs;->d:I

    invoke-static {v7}, Ldor;->B(I)I

    move-result v7

    if-nez v7, :cond_45

    const/4 v7, 0x1

    :cond_45
    add-int/lit8 v7, v7, -0x1

    if-eqz v7, :cond_48

    const/4 v8, 0x1

    if-eq v7, v8, :cond_47

    const/4 v8, 0x2

    if-eq v7, v8, :cond_46

    const/4 v7, 0x3

    goto :goto_11

    :cond_46
    const/4 v7, 0x2

    goto :goto_11

    :cond_47
    const/4 v7, 0x1

    goto :goto_11

    :cond_48
    const/4 v7, 0x0

    :goto_11
    const-string v8, "language_detection_confidence_level"

    .line 204
    invoke-virtual {v6, v8, v7}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    iget-object v7, v3, Lmzs;->e:Lmoo;

    .line 205
    invoke-static {v7}, Lhie;->N(Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v7

    const-string v8, "top_locale_alternatives"

    .line 206
    invoke-virtual {v6, v8, v7}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    iget v3, v3, Lmzs;->f:I

    invoke-static {v3}, Ldor;->B(I)I

    move-result v3

    if-nez v3, :cond_49

    const/4 v3, 0x1

    :cond_49
    add-int/lit8 v3, v3, -0x1

    if-eqz v3, :cond_4c

    const/4 v7, 0x1

    if-eq v3, v7, :cond_4b

    const/4 v7, 0x2

    if-eq v3, v7, :cond_4a

    const/4 v3, 0x3

    goto :goto_12

    :cond_4a
    const/4 v3, 0x2

    goto :goto_12

    :cond_4b
    const/4 v3, 0x1

    goto :goto_12

    :cond_4c
    const/4 v3, 0x0

    :goto_12
    const-string v7, "language_switch_result"

    .line 207
    invoke-virtual {v6, v7, v3}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    iget-object v3, v5, Lkbj;->a:Ljava/lang/Object;

    new-instance v5, Ljvs;

    check-cast v3, Landroid/speech/RecognitionService$Callback;

    const/4 v7, 0x1

    invoke-direct {v5, v3, v6, v7}, Ljvs;-><init>(Landroid/speech/RecognitionService$Callback;Landroid/os/Bundle;I)V

    .line 208
    invoke-static {v5}, Lkbj;->c(Ljvu;)V

    goto/16 :goto_16

    .line 209
    :cond_4d
    iget v7, v3, Lmzs;->d:I

    invoke-static {v7}, Ldor;->B(I)I

    move-result v7

    if-nez v7, :cond_4e

    const/4 v7, 0x1

    :cond_4e
    add-int/lit8 v7, v7, -0x1

    if-eqz v7, :cond_51

    const/4 v8, 0x1

    if-eq v7, v8, :cond_50

    const/4 v8, 0x2

    if-eq v7, v8, :cond_4f

    const-string v7, "highly_confident"

    goto :goto_13

    .line 210
    :cond_4f
    const-string v7, "confident"

    goto :goto_13

    :cond_50
    const-string v7, "not_confident"

    goto :goto_13

    :cond_51
    const-string v7, "unknown_confidence"

    .line 211
    :goto_13
    const-string v8, "language_detection_confidence_level"

    .line 212
    invoke-virtual {v6, v8, v7}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v7, v3, Lmzs;->e:Lmoo;

    .line 213
    invoke-static {v7}, Lhie;->N(Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v7

    const-string v8, "alternate_top_locales"

    .line 214
    invoke-virtual {v6, v8, v7}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    iget v7, v3, Lmzs;->f:I

    invoke-static {v7}, Ldor;->B(I)I

    move-result v7

    if-nez v7, :cond_52

    const/4 v7, 0x1

    :cond_52
    add-int/lit8 v7, v7, -0x1

    if-eqz v7, :cond_55

    const/4 v8, 0x1

    if-eq v7, v8, :cond_54

    const/4 v8, 0x2

    if-eq v7, v8, :cond_53

    const-string v7, "switch_skipped_no_model"

    goto :goto_14

    .line 215
    :cond_53
    const-string v7, "switch_failed"

    goto :goto_14

    :cond_54
    const-string v7, "switch_succeeded"

    goto :goto_14

    :cond_55
    const-string v7, "no_switch"

    .line 216
    :goto_14
    const-string v8, "language_switch_result"

    .line 217
    invoke-virtual {v6, v8, v7}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget v3, v3, Lmzs;->g:I

    invoke-static {v3}, La;->E(I)I

    move-result v3

    if-nez v3, :cond_56

    const/4 v3, 0x1

    :cond_56
    add-int/lit8 v3, v3, -0x1

    if-eqz v3, :cond_5a

    const/4 v7, 0x1

    if-eq v3, v7, :cond_59

    const/4 v7, 0x2

    if-eq v3, v7, :cond_58

    const/4 v7, 0x3

    if-eq v3, v7, :cond_57

    const-string v3, "switch_current_language_confirmed"

    goto :goto_15

    .line 218
    :cond_57
    const-string v3, "switch_reached_time_limit"

    goto :goto_15

    :cond_58
    const-string v3, "switch_reached_max_number"

    goto :goto_15

    :cond_59
    const-string v3, "switch_disabled_by_config"

    goto :goto_15

    :cond_5a
    const-string v3, "ready_to_switch"

    .line 219
    :goto_15
    const-string v7, "language_switch_readiness"

    .line 220
    invoke-virtual {v6, v7, v3}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v3, v5, Lkbj;->a:Ljava/lang/Object;

    new-instance v5, Ljvs;

    check-cast v3, Landroid/speech/RecognitionService$Callback;

    const/4 v7, 0x0

    invoke-direct {v5, v3, v6, v7}, Ljvs;-><init>(Landroid/speech/RecognitionService$Callback;Landroid/os/Bundle;I)V

    .line 221
    invoke-static {v5}, Lkbj;->c(Ljvu;)V

    .line 222
    :goto_16
    check-cast v4, Ljvl;

    iget-object v3, v4, Ljvl;->c:Ljvm;

    iget-object v3, v3, Ljvm;->e:Lj$/util/Optional;

    .line 223
    new-instance v4, Ljve;

    const/4 v5, 0x3

    invoke-direct {v4, v5}, Ljve;-><init>(I)V

    invoke-virtual {v3, v4}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 224
    :cond_5b
    :goto_17
    iget v3, v2, Lnaa;->b:I

    const/high16 v4, 0x100000

    and-int/2addr v3, v4

    const/16 v4, 0x20

    if-eqz v3, :cond_5d

    iget-object v3, v2, Lnaa;->h:Lmyc;

    if-nez v3, :cond_5c

    .line 225
    sget-object v3, Lmyc;->a:Lmyc;

    :cond_5c
    sget-object v5, Lgmy;->a:Llob;

    invoke-virtual {v5}, Llns;->f()Lloq;

    move-result-object v5

    .line 226
    check-cast v5, Llnz;

    const-string v6, "AiAiSodaSpeechRecognizerModule.java"

    const-string v7, "logBatchMetricsEvent"

    const-string v8, "com/google/android/apps/miphone/aiai/speech/modules/AiAiSodaSpeechRecognizerModule$SodaMetricsLoggerWestworld"

    invoke-interface {v5, v8, v7, v4, v6}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v5

    check-cast v5, Llnz;

    const-string v6, "[AiAi RecognitionService] batch metrics event received: %s"

    invoke-interface {v5, v6, v3}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_5d
    iget-object v3, v1, Ljun;->b:Ljuo;

    iget-object v5, v3, Ljuo;->k:Ljut;

    iget-boolean v5, v5, Ljut;->j:Z

    if-eqz v5, :cond_60

    iget v5, v2, Lnaa;->b:I

    and-int/lit8 v6, v5, 0x2

    if-eqz v6, :cond_5e

    goto :goto_18

    :cond_5e
    and-int/lit8 v6, v5, 0x8

    if-nez v6, :cond_5f

    const v6, 0x8000

    and-int/2addr v6, v5

    if-nez v6, :cond_5f

    const/high16 v6, 0x4000000

    and-int/2addr v5, v6

    if-eqz v5, :cond_60

    :cond_5f
    :goto_18
    iget-object v3, v3, Ljuo;->l:Ljur;

    sget-object v5, Ljto;->a:Llob;

    invoke-virtual {v5}, Llns;->c()Lloq;

    move-result-object v5

    .line 227
    check-cast v5, Llnz;

    const-string v6, "onSodaEvent"

    const/16 v7, 0x116

    invoke-interface {v5, v10, v6, v7, v14}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v5

    check-cast v5, Llnz;

    const-string v6, "#onSodaEvent: %s"

    invoke-interface {v5, v6, v2}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v3, Ljtn;

    iget-object v3, v3, Ljtn;->f:Ljto;

    iget-object v3, v3, Ljto;->e:Ljur;

    new-instance v5, Landroid/os/Bundle;

    .line 228
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    new-instance v6, Landroid/os/Bundle;

    .line 229
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    new-instance v7, Lcom/google/protobuf/contrib/android/ProtoParsers$InternalDontUse;

    const/4 v8, 0x0

    .line 230
    invoke-direct {v7, v8, v2}, Lcom/google/protobuf/contrib/android/ProtoParsers$InternalDontUse;-><init>([BLmpk;)V

    const-string v8, "protoparsers"

    .line 231
    invoke-virtual {v6, v8, v7}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    const-string v7, "soda_event"

    .line 232
    invoke-virtual {v5, v7, v6}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    check-cast v3, Ljvl;

    iget-object v3, v3, Ljvl;->d:Lkbj;

    .line 233
    invoke-virtual {v3, v5}, Lkbj;->b(Landroid/os/Bundle;)V

    :cond_60
    iget-object v3, v1, Ljun;->b:Ljuo;

    iget-object v3, v3, Ljuo;->k:Ljut;

    iget-object v3, v3, Ljut;->h:Lj$/util/Optional;

    .line 234
    invoke-virtual {v3}, Lj$/util/Optional;->isPresent()Z

    move-result v3

    if-eqz v3, :cond_62

    iget v3, v2, Lnaa;->b:I

    and-int/2addr v3, v4

    if-eqz v3, :cond_62

    iget-object v3, v2, Lnaa;->f:Lmzh;

    if-nez v3, :cond_61

    .line 235
    sget-object v3, Lmzh;->a:Lmzh;

    :cond_61
    iget v3, v3, Lmzh;->b:F

    const/high16 v5, 0x42c80000    # 100.0f

    mul-float/2addr v3, v5

    iget-object v5, v1, Ljun;->b:Ljuo;

    iget-object v5, v5, Ljuo;->s:Ljtg;

    float-to-int v3, v3

    .line 236
    invoke-interface {v5, v3}, Ljtg;->d(I)V

    :cond_62
    iget-object v1, v1, Ljun;->a:Lkzi;

    invoke-virtual {v1}, Lkzi;->e()Z

    move-result v3

    if-eqz v3, :cond_63

    iget v3, v2, Lnaa;->b:I

    and-int/2addr v3, v4

    if-nez v3, :cond_63

    .line 237
    invoke-virtual {v1}, Lkzi;->b()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljtx;

    invoke-interface {v1, v2}, Ljtx;->b(Lnaa;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 238
    :cond_63
    invoke-interface/range {v16 .. v16}, Lkvz;->close()V

    return-void

    :catchall_2
    move-exception v0

    move-object/from16 v16, v10

    :goto_19
    move-object v1, v0

    .line 239
    :goto_1a
    :try_start_8
    invoke-interface/range {v16 .. v16}, Lkvz;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    goto :goto_1b

    :catchall_3
    move-exception v0

    move-object v2, v0

    invoke-virtual {v1, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_1b
    throw v1
.end method

.method public final c()V
    .locals 5

    .line 1
    iget-object v0, p0, Ljun;->b:Ljuo;

    .line 2
    .line 3
    iget-object v0, v0, Ljuo;->z:Lpar;

    .line 4
    .line 5
    const-string v1, "handleStart"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lpar;->p(Ljava/lang/String;)Lkvz;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :try_start_0
    iget-object v1, p0, Ljun;->b:Ljuo;

    .line 12
    .line 13
    iget-object v2, v1, Ljuo;->y:Lbdy;

    .line 14
    .line 15
    new-instance v3, Ljum;

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    invoke-direct {v3, p0, v4}, Ljum;-><init>(Ljava/lang/Object;I)V

    .line 19
    .line 20
    .line 21
    iget-object p0, v1, Ljuo;->d:Lmar;

    .line 22
    .line 23
    invoke-virtual {v2, v3, p0}, Lbdy;->o(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const-string v1, "Failed call #handleStart"

    .line 28
    .line 29
    new-array v2, v4, [Ljava/lang/Object;

    .line 30
    .line 31
    invoke-static {p0, v1, v2}, Ljuo;->b(Lman;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    invoke-interface {v0}, Lkvz;->close()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :catchall_0
    move-exception p0

    .line 39
    :try_start_1
    invoke-interface {v0}, Lkvz;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_1
    move-exception v0

    .line 44
    invoke-virtual {p0, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    :goto_0
    throw p0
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

.method public final d(Lhqk;)V
    .locals 4

    .line 1
    iget-object v0, p0, Ljun;->b:Ljuo;

    .line 2
    .line 3
    iget-object v0, v0, Ljuo;->z:Lpar;

    .line 4
    .line 5
    const-string v1, "handleStop"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lpar;->p(Ljava/lang/String;)Lkvz;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :try_start_0
    iget-object v1, p0, Ljun;->b:Ljuo;

    .line 12
    .line 13
    iget-object v2, v1, Ljuo;->y:Lbdy;

    .line 14
    .line 15
    new-instance v3, Ljul;

    .line 16
    .line 17
    invoke-direct {v3, p0, p1}, Ljul;-><init>(Ljun;Lhqk;)V

    .line 18
    .line 19
    .line 20
    iget-object p0, v1, Ljuo;->d:Lmar;

    .line 21
    .line 22
    invoke-virtual {v2, v3, p0}, Lbdy;->o(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const-string p1, "Failed call #handleStop"

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    new-array v1, v1, [Ljava/lang/Object;

    .line 30
    .line 31
    invoke-static {p0, p1, v1}, Ljuo;->b(Lman;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    invoke-interface {v0}, Lkvz;->close()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :catchall_0
    move-exception p0

    .line 39
    :try_start_1
    invoke-interface {v0}, Lkvz;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_1
    move-exception p1

    .line 44
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    :goto_0
    throw p0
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
.end method
