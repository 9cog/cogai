.class public final synthetic Ljui;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljuo;

.field public final synthetic b:Lmxu;


# direct methods
.method public synthetic constructor <init>(Ljuo;Lmxu;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljui;->a:Ljuo;

    .line 5
    .line 6
    iput-object p2, p0, Ljui;->b:Lmxu;

    .line 7
    .line 8
    return-void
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
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 41

    move-object/from16 v0, p0

    iget-object v1, v0, Ljui;->a:Ljuo;

    iget-object v2, v1, Ljuo;->k:Ljut;

    move-object/from16 v3, p1

    check-cast v3, Llgy;

    .line 1
    iget-object v2, v2, Ljut;->a:Ljava/lang/String;

    invoke-virtual {v3, v2}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljuw;

    .line 2
    invoke-static {v2}, Lhgz;->at(Ljava/lang/Object;)V

    iget-object v4, v2, Ljuw;->d:Ljava/lang/String;

    sget-object v5, Ljuo;->a:Llob;

    invoke-virtual {v5}, Llns;->f()Lloq;

    move-result-object v5

    .line 3
    check-cast v5, Llnz;

    const-string v6, "SodaSpeechRecognizer.java"

    const-string v7, "com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer"

    const-string v8, "initializeSodaDetectionHandler"

    const/16 v9, 0x1cf

    invoke-interface {v5, v7, v8, v9, v6}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v5

    check-cast v5, Llnz;

    const-string v6, "Initialize Soda with language pack directory"

    invoke-interface {v5, v6}, Llnz;->s(Ljava/lang/String;)V

    .line 4
    sget-object v5, Lmxy;->a:Lmxy;

    .line 5
    invoke-virtual {v5}, Lmnz;->createBuilder()Lmns;

    move-result-object v5

    iget-object v6, v1, Ljuo;->k:Ljut;

    .line 6
    invoke-static {v6}, Ljuo;->d(Ljut;)I

    iget-object v6, v5, Lmns;->b:Lmnz;

    .line 7
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    move-result v6

    if-nez v6, :cond_0

    .line 8
    invoke-virtual {v5}, Lmns;->o()V

    :cond_0
    iget-object v6, v5, Lmns;->b:Lmnz;

    .line 9
    check-cast v6, Lmxy;

    const/16 v7, 0x14

    iput v7, v6, Lmxy;->c:I

    iget v7, v6, Lmxy;->b:I

    const/4 v8, 0x1

    or-int/2addr v7, v8

    iput v7, v6, Lmxy;->b:I

    iget-object v6, v1, Ljuo;->k:Ljut;

    iget v6, v6, Ljut;->A:I

    if-eqz v6, :cond_53

    add-int/lit8 v6, v6, -0x1

    const/4 v9, 0x3

    const/4 v10, 0x2

    if-eq v6, v8, :cond_2

    if-eq v6, v10, :cond_1

    sget-object v6, Ljuo;->a:Llob;

    invoke-virtual {v6}, Llns;->g()Lloq;

    move-result-object v6

    .line 10
    check-cast v6, Llnz;

    const-string v11, "SodaSpeechRecognizer.java"

    const-string v12, "com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer"

    const-string v13, "getIntegrationFlavor"

    const/16 v14, 0x25c

    invoke-interface {v6, v12, v13, v14, v11}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v6

    check-cast v6, Llnz;

    const-string v11, "Entrypoint unidentified"

    invoke-interface {v6, v11}, Llnz;->s(Ljava/lang/String;)V

    move v6, v8

    goto :goto_0

    :cond_1
    move v6, v9

    goto :goto_0

    :cond_2
    const/4 v6, 0x5

    :goto_0
    iget-object v11, v5, Lmns;->b:Lmnz;

    .line 11
    invoke-virtual {v11}, Lmnz;->isMutable()Z

    move-result v11

    if-nez v11, :cond_3

    .line 12
    invoke-virtual {v5}, Lmns;->o()V

    :cond_3
    iget-object v11, v5, Lmns;->b:Lmnz;

    .line 13
    check-cast v11, Lmxy;

    add-int/lit8 v6, v6, -0x1

    iput v6, v11, Lmxy;->d:I

    iget v6, v11, Lmxy;->b:I

    or-int/2addr v6, v10

    iput v6, v11, Lmxy;->b:I

    iget-object v6, v1, Ljuo;->k:Ljut;

    iget v11, v6, Ljut;->B:I

    add-int/lit8 v12, v11, -0x1

    if-eqz v11, :cond_52

    const/4 v11, 0x4

    if-eqz v12, :cond_5

    if-eq v12, v8, :cond_4

    if-eq v12, v10, :cond_6

    sget-object v6, Ljuo;->a:Llob;

    invoke-virtual {v6}, Llns;->g()Lloq;

    move-result-object v6

    .line 14
    check-cast v6, Llnz;

    const-string v9, "SodaSpeechRecognizer.java"

    const-string v12, "com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer"

    const-string v13, "getIntegrationPreference"

    const/16 v14, 0x272

    invoke-interface {v6, v12, v13, v14, v9}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v6

    check-cast v6, Llnz;

    const-string v9, "RecognizerMode unidentified"

    invoke-interface {v6, v9}, Llnz;->s(Ljava/lang/String;)V

    move v9, v8

    goto :goto_1

    :cond_4
    move v9, v11

    goto :goto_1

    .line 15
    :cond_5
    iget-boolean v6, v6, Ljut;->e:Z

    if-eq v8, v6, :cond_4

    .line 16
    :cond_6
    :goto_1
    iget-object v6, v5, Lmns;->b:Lmnz;

    .line 17
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    move-result v6

    if-nez v6, :cond_7

    .line 18
    invoke-virtual {v5}, Lmns;->o()V

    :cond_7
    iget-object v6, v5, Lmns;->b:Lmnz;

    .line 19
    move-object v12, v6

    check-cast v12, Lmxy;

    add-int/lit8 v9, v9, -0x1

    iput v9, v12, Lmxy;->e:I

    iget v9, v12, Lmxy;->b:I

    or-int/2addr v9, v11

    iput v9, v12, Lmxy;->b:I

    iget-object v9, v1, Ljuo;->k:Ljut;

    .line 20
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    move-result v6

    if-nez v6, :cond_8

    .line 21
    invoke-virtual {v5}, Lmns;->o()V

    :cond_8
    iget-object v6, v9, Ljut;->c:Ljava/lang/String;

    iget-object v9, v5, Lmns;->b:Lmnz;

    .line 22
    check-cast v9, Lmxy;

    .line 23
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v12, v9, Lmxy;->b:I

    or-int/lit8 v12, v12, 0x8

    iput v12, v9, Lmxy;->b:I

    iput-object v6, v9, Lmxy;->f:Ljava/lang/String;

    .line 24
    invoke-virtual {v5}, Lmns;->j()Lmnz;

    move-result-object v5

    check-cast v5, Lmxy;

    iget-object v6, v1, Ljuo;->o:Lkzi;

    invoke-virtual {v6}, Lkzi;->e()Z

    move-result v9

    if-eqz v9, :cond_9

    .line 25
    invoke-virtual {v6}, Lkzi;->b()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljtw;

    invoke-interface {v6}, Ljtw;->a()Lmxv;

    move-result-object v6

    goto :goto_2

    :cond_9
    const/4 v6, 0x0

    :goto_2
    iget v9, v2, Ljuw;->c:I

    iput v9, v1, Ljuo;->u:I

    sget-object v9, Ljuo;->a:Llob;

    invoke-virtual {v9}, Llns;->c()Lloq;

    move-result-object v9

    .line 26
    check-cast v9, Llnz;

    const-string v12, "SodaSpeechRecognizer.java"

    const-string v13, "com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer"

    const-string v14, "initializeSodaDetectionHandler"

    const/16 v15, 0x1dc

    invoke-interface {v9, v13, v14, v15, v12}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v9

    check-cast v9, Llnz;

    iget v12, v1, Ljuo;->u:I

    const-string v13, "Language pack directory: %s version: %d"

    invoke-interface {v9, v13, v4, v12}, Llnz;->E(Ljava/lang/String;Ljava/lang/Object;I)V

    iget-object v9, v1, Ljuo;->q:Lkzi;

    new-instance v12, Ljue;

    invoke-direct {v12, v8}, Ljue;-><init>(I)V

    .line 27
    invoke-virtual {v9, v12}, Lkzi;->a(Lkza;)Lkzi;

    move-result-object v9

    .line 28
    sget-object v12, Ljux;->a:Ljux;

    invoke-virtual {v9, v12}, Lkzi;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljux;

    iget v12, v9, Ljux;->b:I

    and-int/2addr v12, v10

    if-eqz v12, :cond_a

    iget-object v12, v9, Ljux;->d:Ljava/lang/String;

    goto :goto_3

    .line 29
    :cond_a
    const-string v12, ""

    .line 30
    :goto_3
    iget-object v13, v1, Ljuo;->l:Ljur;

    .line 31
    new-instance v14, Ljvj;

    check-cast v13, Ljtn;

    iget-object v13, v13, Ljtn;->f:Ljto;

    iget-object v13, v13, Ljto;->e:Ljur;

    check-cast v13, Ljvl;

    iget-object v15, v13, Ljvl;->a:Ljava/lang/String;

    invoke-direct {v14, v15, v2, v9}, Ljvj;-><init>(Ljava/lang/String;Ljuw;Ljux;)V

    iget-object v2, v13, Ljvl;->c:Ljvm;

    iget-object v2, v2, Ljvm;->f:Lj$/util/Optional;

    invoke-virtual {v2, v14}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    iget-boolean v2, v1, Ljuo;->h:Z

    .line 32
    sget-object v9, Lmyn;->a:Lmyn;

    if-eqz v2, :cond_f

    iget-object v2, v1, Ljuo;->t:Landroid/content/Context;

    new-instance v9, Ljava/io/File;

    .line 33
    invoke-virtual {v2}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v2

    const-string v13, "transcription"

    invoke-direct {v9, v2, v13}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 34
    invoke-virtual {v9}, Ljava/io/File;->exists()Z

    move-result v2

    if-nez v2, :cond_b

    invoke-virtual {v9}, Ljava/io/File;->mkdirs()Z

    move-result v2

    if-nez v2, :cond_b

    invoke-virtual {v9}, Ljava/io/File;->exists()Z

    move-result v2

    if-nez v2, :cond_b

    sget-object v2, Ljuo;->a:Llob;

    invoke-virtual {v2}, Llns;->g()Lloq;

    move-result-object v2

    .line 35
    check-cast v2, Llnz;

    const-string v13, "SodaSpeechRecognizer.java"

    const-string v14, "com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer"

    const-string v15, "createAndGetTranscriptionDir"

    const/16 v7, 0x42b

    invoke-interface {v2, v14, v15, v7, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v2

    check-cast v2, Llnz;

    const-string v7, "Transcription directory not created"

    invoke-interface {v2, v7}, Llnz;->s(Ljava/lang/String;)V

    .line 36
    :cond_b
    invoke-virtual {v9}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v2

    sget-object v7, Lmyn;->a:Lmyn;

    .line 37
    invoke-virtual {v7}, Lmnz;->createBuilder()Lmns;

    move-result-object v7

    iget-boolean v9, v1, Ljuo;->h:Z

    iget-object v13, v7, Lmns;->b:Lmnz;

    .line 38
    invoke-virtual {v13}, Lmnz;->isMutable()Z

    move-result v13

    if-nez v13, :cond_c

    .line 39
    invoke-virtual {v7}, Lmns;->o()V

    :cond_c
    iget-object v13, v7, Lmns;->b:Lmnz;

    .line 40
    move-object v14, v13

    check-cast v14, Lmyn;

    iget v15, v14, Lmyn;->b:I

    or-int/2addr v15, v8

    iput v15, v14, Lmyn;->b:I

    iput-boolean v9, v14, Lmyn;->c:Z

    .line 41
    invoke-virtual {v13}, Lmnz;->isMutable()Z

    move-result v9

    if-nez v9, :cond_d

    .line 42
    invoke-virtual {v7}, Lmns;->o()V

    :cond_d
    iget-object v9, v7, Lmns;->b:Lmnz;

    .line 43
    move-object v13, v9

    check-cast v13, Lmyn;

    .line 44
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v14, v13, Lmyn;->b:I

    or-int/2addr v14, v10

    iput v14, v13, Lmyn;->b:I

    iput-object v2, v13, Lmyn;->d:Ljava/lang/String;

    iget-object v13, v1, Ljuo;->k:Ljut;

    .line 45
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    move-result v9

    if-nez v9, :cond_e

    .line 46
    invoke-virtual {v7}, Lmns;->o()V

    :cond_e
    iget-object v9, v13, Ljut;->c:Ljava/lang/String;

    iget-object v13, v7, Lmns;->b:Lmnz;

    .line 47
    check-cast v13, Lmyn;

    iget v14, v13, Lmyn;->b:I

    or-int/2addr v14, v11

    iput v14, v13, Lmyn;->b:I

    const-string v14, "speech_service_"

    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v14, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    iput-object v9, v13, Lmyn;->e:Ljava/lang/String;

    .line 48
    invoke-virtual {v7}, Lmns;->j()Lmnz;

    move-result-object v7

    move-object v9, v7

    check-cast v9, Lmyn;

    sget-object v7, Ljuo;->a:Llob;

    invoke-virtual {v7}, Llns;->f()Lloq;

    move-result-object v7

    .line 49
    check-cast v7, Llnz;

    const-string v13, "SodaSpeechRecognizer.java"

    const-string v14, "com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer"

    const-string v15, "initializeSodaDetectionHandler"

    const/16 v10, 0x1f5

    invoke-interface {v7, v14, v15, v10, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v7

    check-cast v7, Llnz;

    const-string v10, "soda_audio_dump_to_disk_enable audio path: %s"

    invoke-interface {v7, v10, v2}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_f
    new-instance v2, Lhqb;

    invoke-direct {v2}, Lhqb;-><init>()V

    const-string v7, ""

    iput-object v7, v2, Lhqb;->b:Ljava/lang/String;

    iget v7, v2, Lhqb;->y:I

    or-int/lit8 v7, v7, 0x3f

    iput v7, v2, Lhqb;->y:I

    .line 50
    invoke-virtual {v2, v8}, Lhqb;->g(Z)V

    const/4 v7, 0x0

    .line 51
    invoke-virtual {v2, v7}, Lhqb;->c(Z)V

    sget-object v10, Lmmy;->b:Lmmy;

    if-eqz v10, :cond_51

    .line 52
    iput-object v10, v2, Lhqb;->j:Lmmy;

    .line 53
    invoke-virtual {v2, v7}, Lhqb;->e(Z)V

    iget v10, v2, Lhqb;->y:I

    or-int/lit16 v10, v10, 0x600

    iput v10, v2, Lhqb;->y:I

    sget-object v10, Lmxu;->b:Lmxu;

    .line 54
    invoke-virtual {v2, v10}, Lhqb;->a(Lmxu;)V

    iput v8, v2, Lhqb;->i:I

    iget v10, v2, Lhqb;->y:I

    or-int/lit16 v10, v10, 0x1800

    iput v10, v2, Lhqb;->y:I

    const-string v10, ""

    .line 55
    invoke-virtual {v2, v10}, Lhqb;->f(Ljava/lang/String;)V

    const-string v10, ""

    iput-object v10, v2, Lhqb;->u:Ljava/lang/String;

    iget v10, v2, Lhqb;->y:I

    or-int/lit16 v10, v10, 0x2000

    iput v10, v2, Lhqb;->y:I

    const-string v10, ""

    .line 56
    invoke-virtual {v2, v10}, Lhqb;->h(Ljava/lang/String;)V

    .line 57
    invoke-virtual {v2, v7}, Lhqb;->b(Z)V

    .line 58
    invoke-virtual {v2, v7}, Lhqb;->d(Z)V

    .line 59
    invoke-virtual {v2}, Lhqb;->i()V

    if-eqz v4, :cond_50

    .line 60
    iput-object v4, v2, Lhqb;->a:Ljava/lang/String;

    iget-object v4, v1, Ljuo;->k:Ljut;

    iget-boolean v4, v4, Ljut;->k:Z

    .line 61
    invoke-virtual {v2, v4}, Lhqb;->g(Z)V

    iget-object v4, v1, Ljuo;->k:Ljut;

    .line 62
    invoke-static {v4}, Ljuo;->c(Ljut;)Z

    move-result v10

    if-eqz v10, :cond_10

    move v4, v7

    goto :goto_4

    .line 63
    :cond_10
    iget-boolean v4, v4, Ljut;->i:Z

    .line 64
    :goto_4
    iget-object v0, v0, Ljui;->b:Lmxu;

    .line 65
    invoke-virtual {v2, v4}, Lhqb;->c(Z)V

    iget-object v4, v1, Ljuo;->k:Ljut;

    iget-object v4, v4, Ljut;->l:Lj$/util/Optional;

    const/4 v10, 0x0

    .line 66
    invoke-virtual {v4, v10}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lmyy;

    iput-object v4, v2, Lhqb;->f:Lmyy;

    iget-object v4, v1, Ljuo;->k:Ljut;

    iget-boolean v4, v4, Ljut;->m:Z

    .line 67
    invoke-virtual {v2, v4}, Lhqb;->e(Z)V

    .line 68
    invoke-virtual {v2, v0}, Lhqb;->a(Lmxu;)V

    iget-object v0, v1, Ljuo;->k:Ljut;

    iget-object v0, v0, Ljut;->a:Ljava/lang/String;

    iput-object v0, v2, Lhqb;->k:Ljava/lang/String;

    iget-object v0, v1, Ljuo;->p:Lkzi;

    new-instance v4, Ljun;

    .line 69
    invoke-direct {v4, v1, v0}, Ljun;-><init>(Ljuo;Lkzi;)V

    iput-object v4, v2, Lhqb;->l:Lhpw;

    iput-object v5, v2, Lhqb;->n:Lmxy;

    iget-object v0, v1, Ljuo;->k:Ljut;

    iget-object v0, v0, Ljut;->p:Lj$/util/Optional;

    const/4 v4, 0x0

    .line 70
    invoke-virtual {v0, v4}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lmyq;

    iput-object v0, v2, Lhqb;->o:Lmyq;

    iget-object v0, v1, Ljuo;->k:Ljut;

    iget-object v0, v0, Ljut;->t:Lj$/util/Optional;

    .line 71
    invoke-virtual {v0, v4}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lmyt;

    iput-object v0, v2, Lhqb;->p:Lmyt;

    iget-object v0, v1, Ljuo;->k:Ljut;

    iget-object v0, v0, Ljut;->u:Lj$/util/Optional;

    .line 72
    invoke-virtual {v0}, Lj$/util/Optional;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_11

    .line 73
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    move-result-object v0

    :goto_5
    const/4 v3, 0x0

    goto/16 :goto_a

    .line 74
    :cond_11
    iget-object v0, v1, Ljuo;->k:Ljut;

    iget-object v0, v0, Ljut;->u:Lj$/util/Optional;

    .line 75
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    move-result-object v0

    .line 76
    sget-object v4, Lmyx;->a:Lmyx;

    .line 77
    invoke-virtual {v4}, Lmnz;->createBuilder()Lmns;

    move-result-object v4

    .line 78
    check-cast v0, Ljth;

    iget v10, v0, Ljth;->c:I

    invoke-static {v10}, La;->C(I)I

    move-result v10

    if-nez v10, :cond_12

    move v10, v8

    :cond_12
    iget-object v13, v4, Lmns;->b:Lmnz;

    .line 79
    invoke-virtual {v13}, Lmnz;->isMutable()Z

    move-result v13

    if-nez v13, :cond_13

    .line 80
    invoke-virtual {v4}, Lmns;->o()V

    :cond_13
    iget-object v13, v4, Lmns;->b:Lmnz;

    .line 81
    move-object v14, v13

    check-cast v14, Lmyx;

    add-int/lit8 v10, v10, -0x1

    iput v10, v14, Lmyx;->f:I

    iget v10, v14, Lmyx;->b:I

    or-int/2addr v10, v11

    iput v10, v14, Lmyx;->b:I

    .line 82
    invoke-virtual {v13}, Lmnz;->isMutable()Z

    move-result v10

    if-nez v10, :cond_14

    .line 83
    invoke-virtual {v4}, Lmns;->o()V

    :cond_14
    iget-object v10, v4, Lmns;->b:Lmnz;

    .line 84
    move-object v13, v10

    check-cast v13, Lmyx;

    iget v14, v13, Lmyx;->b:I

    or-int/2addr v14, v8

    iput v14, v13, Lmyx;->b:I

    iput-boolean v8, v13, Lmyx;->d:Z

    .line 85
    iget v13, v0, Ljth;->g:I

    invoke-static {v13}, La;->A(I)I

    move-result v13

    if-nez v13, :cond_15

    move v13, v8

    .line 86
    :cond_15
    invoke-virtual {v10}, Lmnz;->isMutable()Z

    move-result v10

    if-nez v10, :cond_16

    .line 87
    invoke-virtual {v4}, Lmns;->o()V

    :cond_16
    iget-object v10, v4, Lmns;->b:Lmnz;

    .line 88
    move-object v14, v10

    check-cast v14, Lmyx;

    add-int/lit8 v13, v13, -0x1

    iput v13, v14, Lmyx;->i:I

    iget v13, v14, Lmyx;->b:I

    or-int/lit8 v13, v13, 0x20

    iput v13, v14, Lmyx;->b:I

    .line 89
    iget v13, v0, Ljth;->e:I

    if-lez v13, :cond_18

    .line 90
    invoke-virtual {v10}, Lmnz;->isMutable()Z

    move-result v10

    if-nez v10, :cond_17

    .line 91
    invoke-virtual {v4}, Lmns;->o()V

    :cond_17
    iget-object v10, v4, Lmns;->b:Lmnz;

    .line 92
    check-cast v10, Lmyx;

    iget v14, v10, Lmyx;->b:I

    or-int/lit8 v14, v14, 0x8

    iput v14, v10, Lmyx;->b:I

    iput v13, v10, Lmyx;->g:I

    .line 93
    :cond_18
    iget v10, v0, Ljth;->f:I

    if-lez v10, :cond_1a

    iget-object v13, v4, Lmns;->b:Lmnz;

    .line 94
    invoke-virtual {v13}, Lmnz;->isMutable()Z

    move-result v13

    if-nez v13, :cond_19

    .line 95
    invoke-virtual {v4}, Lmns;->o()V

    :cond_19
    iget-object v13, v4, Lmns;->b:Lmnz;

    .line 96
    check-cast v13, Lmyx;

    iget v14, v13, Lmyx;->b:I

    or-int/lit8 v14, v14, 0x10

    iput v14, v13, Lmyx;->b:I

    iput v10, v13, Lmyx;->h:I

    .line 97
    :cond_1a
    iget-boolean v0, v0, Ljth;->h:Z

    iget-object v10, v4, Lmns;->b:Lmnz;

    .line 98
    invoke-virtual {v10}, Lmnz;->isMutable()Z

    move-result v10

    if-nez v10, :cond_1b

    .line 99
    invoke-virtual {v4}, Lmns;->o()V

    :cond_1b
    iget-object v10, v4, Lmns;->b:Lmnz;

    .line 100
    check-cast v10, Lmyx;

    iget v13, v10, Lmyx;->b:I

    or-int/lit16 v13, v13, 0x80

    iput v13, v10, Lmyx;->b:I

    iput-boolean v0, v10, Lmyx;->k:Z

    iget v0, v10, Lmyx;->i:I

    invoke-static {v0}, La;->A(I)I

    move-result v0

    if-nez v0, :cond_1c

    goto :goto_6

    :cond_1c
    if-ne v0, v8, :cond_1e

    :goto_6
    iget v0, v10, Lmyx;->g:I

    if-ne v0, v8, :cond_1e

    iget-object v0, v1, Ljuo;->x:Lggp;

    iget-object v0, v0, Lggp;->a:Ljava/lang/Object;

    .line 101
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lgit;

    iget-boolean v0, v0, Lgit;->x:Z

    iget-object v10, v4, Lmns;->b:Lmnz;

    .line 102
    invoke-virtual {v10}, Lmnz;->isMutable()Z

    move-result v10

    if-nez v10, :cond_1d

    .line 103
    invoke-virtual {v4}, Lmns;->o()V

    :cond_1d
    iget-object v10, v4, Lmns;->b:Lmnz;

    .line 104
    check-cast v10, Lmyx;

    iget v13, v10, Lmyx;->b:I

    const/4 v14, 0x2

    or-int/2addr v13, v14

    iput v13, v10, Lmyx;->b:I

    iput-boolean v0, v10, Lmyx;->e:Z

    :cond_1e
    iget-object v0, v1, Ljuo;->k:Ljut;

    iget-object v0, v0, Ljut;->q:Ljava/lang/String;

    const-string v10, "smart_dictation"

    .line 105
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_24

    iget-object v0, v4, Lmns;->b:Lmnz;

    .line 106
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    move-result v0

    if-nez v0, :cond_1f

    .line 107
    invoke-virtual {v4}, Lmns;->o()V

    :cond_1f
    iget-object v0, v4, Lmns;->b:Lmnz;

    .line 108
    check-cast v0, Lmyx;

    iput v8, v0, Lmyx;->i:I

    iget v10, v0, Lmyx;->b:I

    or-int/lit8 v10, v10, 0x20

    iput v10, v0, Lmyx;->b:I

    iget-object v0, v1, Ljuo;->x:Lggp;

    iget-object v0, v0, Lggp;->a:Ljava/lang/Object;

    .line 109
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lgit;

    iget v0, v0, Lgit;->p:I

    iget-object v10, v4, Lmns;->b:Lmnz;

    .line 110
    invoke-virtual {v10}, Lmnz;->isMutable()Z

    move-result v10

    if-nez v10, :cond_20

    .line 111
    invoke-virtual {v4}, Lmns;->o()V

    :cond_20
    iget-object v10, v4, Lmns;->b:Lmnz;

    .line 112
    check-cast v10, Lmyx;

    iget v13, v10, Lmyx;->b:I

    or-int/lit8 v13, v13, 0x8

    iput v13, v10, Lmyx;->b:I

    iput v0, v10, Lmyx;->g:I

    iget-object v0, v1, Ljuo;->x:Lggp;

    iget-object v0, v0, Lggp;->a:Ljava/lang/Object;

    .line 113
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lgit;

    iget v0, v0, Lgit;->q:I

    iget-object v10, v4, Lmns;->b:Lmnz;

    .line 114
    invoke-virtual {v10}, Lmnz;->isMutable()Z

    move-result v10

    if-nez v10, :cond_21

    .line 115
    invoke-virtual {v4}, Lmns;->o()V

    :cond_21
    iget-object v10, v4, Lmns;->b:Lmnz;

    .line 116
    check-cast v10, Lmyx;

    iget v13, v10, Lmyx;->b:I

    or-int/lit8 v13, v13, 0x10

    iput v13, v10, Lmyx;->b:I

    iput v0, v10, Lmyx;->h:I

    iget-object v0, v1, Ljuo;->x:Lggp;

    iget-object v0, v0, Lggp;->a:Ljava/lang/Object;

    .line 117
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lgit;

    iget-boolean v0, v0, Lgit;->s:Z

    iget-object v10, v4, Lmns;->b:Lmnz;

    .line 118
    invoke-virtual {v10}, Lmnz;->isMutable()Z

    move-result v10

    if-nez v10, :cond_22

    .line 119
    invoke-virtual {v4}, Lmns;->o()V

    :cond_22
    iget-object v10, v4, Lmns;->b:Lmnz;

    .line 120
    check-cast v10, Lmyx;

    iget v13, v10, Lmyx;->b:I

    or-int/lit8 v13, v13, 0x40

    iput v13, v10, Lmyx;->b:I

    iput-boolean v0, v10, Lmyx;->j:Z

    iget-object v0, v1, Ljuo;->x:Lggp;

    iget-object v0, v0, Lggp;->a:Ljava/lang/Object;

    .line 121
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lgit;

    iget-boolean v0, v0, Lgit;->r:Z

    iget-object v10, v4, Lmns;->b:Lmnz;

    .line 122
    invoke-virtual {v10}, Lmnz;->isMutable()Z

    move-result v10

    if-nez v10, :cond_23

    .line 123
    invoke-virtual {v4}, Lmns;->o()V

    :cond_23
    iget-object v10, v4, Lmns;->b:Lmnz;

    .line 124
    check-cast v10, Lmyx;

    iget v13, v10, Lmyx;->b:I

    or-int/lit16 v13, v13, 0x80

    iput v13, v10, Lmyx;->b:I

    iput-boolean v0, v10, Lmyx;->k:Z

    :cond_24
    iget-object v0, v1, Ljuo;->k:Ljut;

    iget-object v0, v0, Ljut;->t:Lj$/util/Optional;

    .line 125
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lmyt;

    iget-object v0, v0, Lmyt;->d:Lmoo;

    iget-object v10, v1, Ljuo;->k:Ljut;

    iget-object v10, v10, Ljut;->u:Lj$/util/Optional;

    .line 126
    invoke-virtual {v10}, Lj$/util/Optional;->get()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljth;

    iget-object v10, v10, Ljth;->d:Lmoo;

    .line 127
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v13

    if-eqz v13, :cond_27

    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    move-result v13

    if-eqz v13, :cond_27

    .line 128
    invoke-virtual {v3}, Llgy;->o()Llhz;

    move-result-object v0

    invoke-virtual {v0}, Llhz;->br()Llnq;

    move-result-object v0

    :cond_25
    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_26

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    .line 129
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    const-string v13, "ag-AG"

    invoke-virtual {v10, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_25

    .line 130
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljuw;

    iget-object v3, v3, Ljuw;->d:Ljava/lang/String;

    .line 131
    invoke-virtual {v4, v10, v3}, Lmns;->ah(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_7

    .line 132
    :cond_26
    invoke-virtual {v4}, Lmns;->j()Lmnz;

    move-result-object v0

    check-cast v0, Lmyx;

    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    move-result-object v0

    goto/16 :goto_5

    .line 133
    :cond_27
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v13

    if-eqz v13, :cond_28

    new-instance v0, Ljava/util/HashSet;

    .line 134
    invoke-direct {v0, v10}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    goto :goto_8

    .line 135
    :cond_28
    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    move-result v13

    if-eqz v13, :cond_29

    new-instance v10, Ljava/util/HashSet;

    .line 136
    invoke-direct {v10, v0}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    move-object v0, v10

    goto :goto_8

    :cond_29
    new-instance v13, Ljava/util/HashSet;

    .line 137
    invoke-direct {v13, v0}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 138
    invoke-static {v10}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    move-result-object v0

    .line 139
    invoke-static {v13}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v10, Ljuf;

    invoke-direct {v10, v13}, Ljuf;-><init>(Ljava/util/Set;)V

    invoke-interface {v0, v10}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    move-result-object v0

    new-instance v10, Ljug;

    invoke-direct {v10}, Ljug;-><init>()V

    .line 140
    invoke-static {v10}, Lj$/util/stream/Collectors;->toCollection(Ljava/util/function/Supplier;)Lj$/util/stream/Collector;

    move-result-object v10

    invoke-interface {v0, v10}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Set;

    .line 141
    :goto_8
    iget-object v10, v1, Ljuo;->k:Ljut;

    iget-object v10, v10, Ljut;->a:Ljava/lang/String;

    .line 142
    invoke-interface {v0, v10}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 143
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2a
    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_2b

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    .line 144
    invoke-virtual {v3, v10}, Llgy;->containsKey(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_2a

    .line 145
    invoke-virtual {v3, v10}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljuw;

    invoke-static {v13}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljuw;

    iget-object v13, v13, Ljuw;->d:Ljava/lang/String;

    .line 146
    invoke-virtual {v4, v10, v13}, Lmns;->ah(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_9

    .line 147
    :cond_2b
    invoke-virtual {v4}, Lmns;->j()Lmnz;

    move-result-object v0

    check-cast v0, Lmyx;

    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    move-result-object v0

    goto/16 :goto_5

    .line 148
    :goto_a
    invoke-virtual {v0, v3}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lmyx;

    iput-object v0, v2, Lhqb;->r:Lmyx;

    iput-object v6, v2, Lhqb;->s:Lmxv;

    iget-object v0, v1, Ljuo;->k:Ljut;

    iget-object v0, v0, Ljut;->q:Ljava/lang/String;

    .line 149
    invoke-virtual {v2, v0}, Lhqb;->f(Ljava/lang/String;)V

    .line 150
    invoke-virtual {v2, v12}, Lhqb;->h(Ljava/lang/String;)V

    iput-object v9, v2, Lhqb;->q:Lmyn;

    iget-object v0, v1, Ljuo;->x:Lggp;

    .line 151
    invoke-virtual {v0}, Lggp;->a()I

    move-result v0

    if-le v0, v8, :cond_2c

    move v7, v8

    :cond_2c
    invoke-virtual {v2, v7}, Lhqb;->b(Z)V

    iget-object v0, v1, Ljuo;->k:Ljut;

    iget-boolean v0, v0, Ljut;->z:Z

    .line 152
    invoke-virtual {v2, v0}, Lhqb;->d(Z)V

    iget-object v0, v1, Ljuo;->k:Ljut;

    iget-object v0, v0, Ljut;->h:Lj$/util/Optional;

    .line 153
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    move-result v0

    if-eqz v0, :cond_2d

    iget-object v0, v1, Ljuo;->k:Ljut;

    iget-object v0, v0, Ljut;->h:Lj$/util/Optional;

    .line 154
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 155
    :cond_2d
    invoke-virtual {v2}, Lhqb;->i()V

    iget-object v0, v1, Ljuo;->r:Lkzi;

    invoke-virtual {v0}, Lkzi;->d()Ljava/lang/Object;

    move-result-object v0

    .line 156
    check-cast v0, Lhqn;

    iput-object v0, v2, Lhqb;->m:Lhqn;

    iget-object v0, v1, Ljuo;->e:Lhqe;

    iget-object v3, v2, Lhqb;->c:Ljava/lang/String;

    if-nez v3, :cond_2e

    sget-object v3, Lkyi;->a:Lkyi;

    goto :goto_b

    .line 157
    :cond_2e
    invoke-static {v3}, Lkzi;->h(Ljava/lang/Object;)Lkzi;

    move-result-object v3

    .line 158
    :goto_b
    invoke-virtual {v3}, Lkzi;->e()Z

    move-result v3

    if-nez v3, :cond_30

    iget v3, v2, Lhqb;->y:I

    const/4 v4, 0x2

    and-int/2addr v3, v4

    if-eqz v3, :cond_2f

    const-string v3, ""

    iput-object v3, v2, Lhqb;->c:Ljava/lang/String;

    goto :goto_c

    .line 159
    :cond_2f
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Property \"requireHotword\" has not been set"

    .line 160
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 161
    :cond_30
    :goto_c
    iget v3, v2, Lhqb;->y:I

    const v4, 0x1ffff

    if-ne v3, v4, :cond_36

    iget-object v3, v2, Lhqb;->a:Ljava/lang/String;

    if-eqz v3, :cond_36

    iget-object v4, v2, Lhqb;->b:Ljava/lang/String;

    if-eqz v4, :cond_36

    iget-object v6, v2, Lhqb;->c:Ljava/lang/String;

    if-eqz v6, :cond_36

    iget-object v7, v2, Lhqb;->h:Lmxu;

    if-eqz v7, :cond_36

    iget-object v9, v2, Lhqb;->j:Lmmy;

    if-eqz v9, :cond_36

    iget-object v10, v2, Lhqb;->t:Ljava/lang/String;

    if-eqz v10, :cond_36

    iget-object v12, v2, Lhqb;->u:Ljava/lang/String;

    if-eqz v12, :cond_36

    iget-object v13, v2, Lhqb;->v:Ljava/lang/String;

    if-nez v13, :cond_31

    goto/16 :goto_e

    .line 162
    :cond_31
    new-instance v8, Lhqc;

    move-object/from16 v16, v8

    iget-boolean v11, v2, Lhqb;->d:Z

    move/from16 v20, v11

    iget-boolean v11, v2, Lhqb;->e:Z

    move/from16 v21, v11

    iget-object v11, v2, Lhqb;->f:Lmyy;

    move-object/from16 v22, v11

    iget-boolean v11, v2, Lhqb;->g:Z

    move/from16 v23, v11

    iget v11, v2, Lhqb;->i:I

    move/from16 v25, v11

    iget-object v11, v2, Lhqb;->k:Ljava/lang/String;

    move-object/from16 v27, v11

    iget-object v11, v2, Lhqb;->l:Lhpw;

    move-object/from16 v28, v11

    iget-object v11, v2, Lhqb;->m:Lhqn;

    move-object/from16 v29, v11

    iget-object v11, v2, Lhqb;->n:Lmxy;

    move-object/from16 v30, v11

    iget-object v11, v2, Lhqb;->o:Lmyq;

    move-object/from16 v31, v11

    iget-object v11, v2, Lhqb;->p:Lmyt;

    move-object/from16 v32, v11

    iget-object v11, v2, Lhqb;->q:Lmyn;

    move-object/from16 v33, v11

    iget-object v11, v2, Lhqb;->r:Lmyx;

    move-object/from16 v34, v11

    iget-object v11, v2, Lhqb;->s:Lmxv;

    move-object/from16 v35, v11

    iget-boolean v11, v2, Lhqb;->w:Z

    move/from16 v39, v11

    iget-boolean v2, v2, Lhqb;->x:Z

    move/from16 v40, v2

    move-object/from16 v17, v3

    move-object/from16 v18, v4

    move-object/from16 v19, v6

    move-object/from16 v24, v7

    move-object/from16 v26, v9

    move-object/from16 v36, v10

    move-object/from16 v37, v12

    move-object/from16 v38, v13

    invoke-direct/range {v16 .. v40}, Lhqc;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLmyy;ZLmxu;ILmmy;Ljava/lang/String;Lhpw;Lhqn;Lmxy;Lmyq;Lmyt;Lmyn;Lmyx;Lmxv;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V

    sget-object v2, Lhqd;->a:Llob;

    invoke-virtual {v2}, Llns;->c()Lloq;

    move-result-object v2

    .line 163
    check-cast v2, Llnz;

    const-string v3, "SodaDetectionHandler.java"

    const-string v4, "com/google/android/libraries/assistant/soda/SodaDetectionHandler$SodaParams$Builder"

    const-string v6, "build"

    const/16 v7, 0x3ba

    invoke-interface {v2, v4, v6, v7, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v2

    check-cast v2, Llnz;

    const-string v3, "sodaParams - %s"

    invoke-interface {v2, v3, v8}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v2, v0, Lhqe;->a:Lobt;

    iget-object v3, v0, Lhqe;->b:Lobt;

    check-cast v2, Lnee;

    iget-object v2, v2, Lnee;->a:Ljava/lang/Object;

    new-instance v4, Lhqd;

    .line 164
    move-object/from16 v18, v2

    check-cast v18, Ljava/util/Map;

    check-cast v3, Lnee;

    iget-object v2, v3, Lnee;->a:Ljava/lang/Object;

    check-cast v2, Lkzi;

    iget-object v2, v0, Lhqe;->c:Lobt;

    invoke-interface {v2}, Lobt;->a()Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v19, v2

    check-cast v19, Lkzi;

    .line 165
    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v0, Lhqe;->d:Lobt;

    .line 166
    invoke-interface {v2}, Lobt;->a()Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v20, v2

    check-cast v20, Lhpp;

    .line 167
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v0, Lhqe;->e:Lobt;

    .line 168
    invoke-interface {v2}, Lobt;->a()Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v21, v2

    check-cast v21, Lmar;

    .line 169
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v0, Lhqe;->f:Lobt;

    .line 170
    invoke-interface {v0}, Lobt;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lmaq;

    .line 171
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v16, v4

    move-object/from16 v17, v8

    .line 172
    invoke-direct/range {v16 .. v21}, Lhqd;-><init>(Lhqc;Ljava/util/Map;Lkzi;Lhpp;Lmar;)V

    iget-object v0, v5, Lmxy;->f:Ljava/lang/String;

    iget-boolean v2, v4, Lhqd;->e:Z

    if-eqz v2, :cond_34

    iget-object v2, v4, Lhqd;->g:Lhpp;

    iget-object v3, v2, Lhpp;->h:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    iget-object v6, v2, Lhpp;->j:Ljava/util/Map;

    .line 173
    invoke-interface {v6, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lman;

    if-nez v6, :cond_32

    .line 174
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    move-result-object v0

    monitor-exit v3

    goto :goto_d

    .line 175
    :cond_32
    invoke-interface {v6}, Lman;->isDone()Z

    move-result v7

    if-eqz v7, :cond_33

    iget-object v6, v2, Lhpp;->k:Ljava/util/Map;

    .line 176
    invoke-interface {v6, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v2, Lhpp;->j:Ljava/util/Map;

    .line 177
    invoke-interface {v2, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lman;

    .line 178
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    move-result-object v0

    monitor-exit v3

    goto :goto_d

    .line 179
    :cond_33
    invoke-static {v6}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    move-result-object v0

    monitor-exit v3

    goto :goto_d

    :catchall_0
    move-exception v0

    .line 180
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    .line 181
    :cond_34
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    move-result-object v0

    .line 182
    :goto_d
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    move-result v2

    if-eqz v2, :cond_35

    sget-object v2, Ljuo;->a:Llob;

    invoke-virtual {v2}, Llns;->f()Lloq;

    move-result-object v2

    .line 183
    check-cast v2, Llnz;

    const-string v3, "SodaSpeechRecognizer.java"

    const-string v6, "com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer"

    const-string v7, "initializeSodaDetectionHandler"

    const/16 v8, 0x223

    invoke-interface {v2, v6, v7, v8, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v2

    check-cast v2, Llnz;

    iget-object v3, v5, Lmxy;->f:Ljava/lang/String;

    const-string v5, "#initializeSodaDetectionHandler: waiting existing soda stopped for client %s."

    invoke-interface {v2, v5, v3}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 184
    :cond_35
    sget-object v2, Lmai;->a:Lman;

    .line 185
    invoke-virtual {v0, v2}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lman;

    new-instance v2, Ljuc;

    invoke-direct {v2, v1, v4}, Ljuc;-><init>(Ljuo;Lhqd;)V

    iget-object v1, v1, Ljuo;->c:Lmar;

    .line 186
    invoke-static {v0, v2, v1}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    move-result-object v0

    return-object v0

    .line 187
    :cond_36
    :goto_e
    new-instance v0, Ljava/lang/StringBuilder;

    .line 188
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, v2, Lhqb;->a:Ljava/lang/String;

    if-nez v1, :cond_37

    const-string v1, " sodaResourcesDir"

    .line 189
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_37
    iget-object v1, v2, Lhqb;->b:Ljava/lang/String;

    if-nez v1, :cond_38

    const-string v1, " sodaCacheDir"

    .line 190
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_38
    iget-object v1, v2, Lhqb;->c:Ljava/lang/String;

    if-nez v1, :cond_39

    const-string v1, " hotwordModelPath"

    .line 191
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_39
    iget v1, v2, Lhqb;->y:I

    and-int/2addr v1, v8

    if-nez v1, :cond_3a

    const-string v1, " expectAsrAfterHotword"

    .line 192
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_3a
    iget v1, v2, Lhqb;->y:I

    const/4 v3, 0x2

    and-int/2addr v1, v3

    if-nez v1, :cond_3b

    const-string v1, " requireHotword"

    .line 193
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_3b
    iget v1, v2, Lhqb;->y:I

    and-int/2addr v1, v11

    if-nez v1, :cond_3c

    const-string v1, " addHotwordBuffer"

    .line 194
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_3c
    iget v1, v2, Lhqb;->y:I

    and-int/lit8 v1, v1, 0x8

    if-nez v1, :cond_3d

    const-string v1, " resetOnFinalResult"

    .line 195
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_3d
    iget v1, v2, Lhqb;->y:I

    and-int/lit8 v1, v1, 0x10

    if-nez v1, :cond_3e

    const-string v1, " attachQueryAudio"

    .line 196
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_3e
    iget v1, v2, Lhqb;->y:I

    and-int/lit8 v1, v1, 0x20

    if-nez v1, :cond_3f

    const-string v1, " uploadAudiosToServer"

    .line 197
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_3f
    iget v1, v2, Lhqb;->y:I

    and-int/lit8 v1, v1, 0x40

    if-nez v1, :cond_40

    const-string v1, " maskOffensiveWords"

    .line 198
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_40
    iget v1, v2, Lhqb;->y:I

    and-int/lit16 v1, v1, 0x80

    if-nez v1, :cond_41

    const-string v1, " enableLongform"

    .line 199
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_41
    iget v1, v2, Lhqb;->y:I

    and-int/lit16 v1, v1, 0x100

    if-nez v1, :cond_42

    const-string v1, " hidePartialTrailingPunctuation"

    .line 200
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_42
    iget v1, v2, Lhqb;->y:I

    and-int/lit16 v1, v1, 0x200

    if-nez v1, :cond_43

    const-string v1, " forceDisableOpenMic"

    .line 201
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_43
    iget v1, v2, Lhqb;->y:I

    and-int/lit16 v1, v1, 0x400

    if-nez v1, :cond_44

    const-string v1, " forceDisableSpeakerVerification"

    .line 202
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_44
    iget-object v1, v2, Lhqb;->h:Lmxu;

    if-nez v1, :cond_45

    const-string v1, " applicationDomain"

    .line 203
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_45
    iget v1, v2, Lhqb;->y:I

    and-int/lit16 v1, v1, 0x800

    if-nez v1, :cond_46

    const-string v1, " channelCount"

    .line 204
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_46
    iget v1, v2, Lhqb;->y:I

    and-int/lit16 v1, v1, 0x1000

    if-nez v1, :cond_47

    const-string v1, " boostRecognizerPriority"

    .line 205
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_47
    iget-object v1, v2, Lhqb;->j:Lmmy;

    if-nez v1, :cond_48

    const-string v1, " hotwordModel"

    .line 206
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_48
    iget-object v1, v2, Lhqb;->t:Ljava/lang/String;

    if-nez v1, :cond_49

    const-string v1, " languageModel"

    .line 207
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_49
    iget-object v1, v2, Lhqb;->u:Ljava/lang/String;

    if-nez v1, :cond_4a

    const-string v1, " tisidModelPath"

    .line 208
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_4a
    iget v1, v2, Lhqb;->y:I

    and-int/lit16 v1, v1, 0x2000

    if-nez v1, :cond_4b

    const-string v1, " tisidStandaloneRuntimePreferred"

    .line 209
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_4b
    iget-object v1, v2, Lhqb;->v:Ljava/lang/String;

    if-nez v1, :cond_4c

    const-string v1, " personalizedResourcesDir"

    .line 210
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_4c
    iget v1, v2, Lhqb;->y:I

    and-int/lit16 v1, v1, 0x4000

    if-nez v1, :cond_4d

    const-string v1, " enableConcurrency"

    .line 211
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_4d
    iget v1, v2, Lhqb;->y:I

    const v3, 0x8000

    and-int/2addr v1, v3

    if-nez v1, :cond_4e

    const-string v1, " enablePartialAlignments"

    .line 212
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_4e
    iget v1, v2, Lhqb;->y:I

    const/high16 v2, 0x10000

    and-int/2addr v1, v2

    if-nez v1, :cond_4f

    const-string v1, " enabledFasterAudioTranscription"

    .line 213
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_4f
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "Missing required properties:"

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 214
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 215
    :cond_50
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "Null sodaResourcesDir"

    .line 216
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 217
    :cond_51
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "Null hotwordModel"

    .line 218
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_52
    const/4 v0, 0x0

    .line 219
    throw v0

    :cond_53
    const/4 v0, 0x0

    .line 220
    throw v0
.end method
