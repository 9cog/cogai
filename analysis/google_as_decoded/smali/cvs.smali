.class final Lcvs;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcul;


# static fields
.field public static final a:Llph;


# instance fields
.field private final A:Ljava/lang/Object;

.field private B:Z

.field private C:Lcvr;

.field private D:Lcvr;

.field private E:Lceh;

.field private F:Lcdr;

.field private G:Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;

.field private H:Z

.field private final I:I

.field private final J:I

.field private final K:I

.field private final L:I

.field private final M:Lcwr;

.field public final b:Lcpc;

.field public final c:Lcji;

.field public final d:Ldzd;

.field public final e:Lj$/util/Optional;

.field public final f:Lcrk;

.field public final g:Lcuh;

.field public final h:Ljava/lang/Object;

.field public final i:Ljava/util/concurrent/ExecutorService;

.field public final j:Lj$/util/Optional;

.field public final k:Ljava/lang/String;

.field public final l:Ljava/lang/String;

.field public final m:Ljava/lang/String;

.field public n:Lclw;

.field public o:Lcvr;

.field public p:Ldze;

.field public q:Lcuf;

.field public r:Lcvx;

.field public s:Ljava/util/Locale;

.field public t:Lj$/util/Optional;

.field public u:I

.field private final v:Ldch;

.field private final w:Lj$/util/Optional;

.field private final x:Lchv;

.field private final y:Lceg;

.field private final z:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcvs;->a:Llph;

    .line 4
    .line 5
    return-void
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

.method public constructor <init>(Lcji;Llxu;Lcpc;Ldch;Lchv;Ldzd;Lj$/util/Optional;Lceg;Lj$/util/Optional;Lcuh;Lcrk;Lj$/util/Optional;Lj$/util/Optional;Lcqm;Lj$/util/Optional;Lj$/util/Optional;Landroid/content/Context;Ljava/util/concurrent/Executor;Ljava/util/concurrent/ExecutorService;Lmar;)V
    .locals 15

    move-object v0, p0

    move-object/from16 v12, p12

    move-object/from16 v13, p17

    .line 1
    new-instance v14, Lcwr;

    move-object v1, v14

    move-object/from16 v2, p17

    move-object/from16 v3, p1

    move-object/from16 v4, p10

    move-object/from16 v5, p20

    move-object/from16 v6, p14

    move-object/from16 v7, p16

    move-object/from16 v8, p15

    move-object/from16 v9, p12

    move-object/from16 v10, p13

    move-object/from16 v11, p18

    invoke-direct/range {v1 .. v11}, Lcwr;-><init>(Landroid/content/Context;Lcji;Lcuh;Lmar;Lcqm;Lj$/util/Optional;Lj$/util/Optional;Lj$/util/Optional;Lj$/util/Optional;Ljava/util/concurrent/Executor;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, Lcvs;->z:Ljava/lang/Object;

    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, Lcvs;->h:Ljava/lang/Object;

    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, Lcvs;->A:Ljava/lang/Object;

    const/4 v1, 0x1

    iput-boolean v1, v0, Lcvs;->B:Z

    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    move-result-object v2

    iput-object v2, v0, Lcvs;->t:Lj$/util/Optional;

    const/4 v2, 0x0

    iput-boolean v2, v0, Lcvs;->H:Z

    iput v2, v0, Lcvs;->u:I

    iput-object v3, v0, Lcvs;->c:Lcji;

    move-object/from16 v4, p3

    iput-object v4, v0, Lcvs;->b:Lcpc;

    move-object/from16 v4, p4

    iput-object v4, v0, Lcvs;->v:Ldch;

    move-object/from16 v4, p5

    iput-object v4, v0, Lcvs;->x:Lchv;

    move-object/from16 v4, p6

    iput-object v4, v0, Lcvs;->d:Ldzd;

    move-object/from16 v4, p7

    iput-object v4, v0, Lcvs;->e:Lj$/util/Optional;

    move-object/from16 v4, p8

    iput-object v4, v0, Lcvs;->y:Lceg;

    move-object/from16 v4, p9

    iput-object v4, v0, Lcvs;->w:Lj$/util/Optional;

    move-object/from16 v4, p10

    iput-object v4, v0, Lcvs;->g:Lcuh;

    move-object/from16 v4, p11

    iput-object v4, v0, Lcvs;->f:Lcrk;

    iput-object v12, v0, Lcvs;->j:Lj$/util/Optional;

    iput-object v14, v0, Lcvs;->M:Lcwr;

    move-object/from16 v4, p19

    iput-object v4, v0, Lcvs;->i:Ljava/util/concurrent/ExecutorService;

    .line 2
    new-instance v4, Lcvh;

    const/4 v5, 0x5

    invoke-direct {v4, v5}, Lcvh;-><init>(I)V

    .line 3
    invoke-virtual {v12, v4}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    move-result-object v4

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v4, v2}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    iput v4, v0, Lcvs;->I:I

    .line 4
    new-instance v4, Lcvh;

    const/4 v5, 0x6

    invoke-direct {v4, v5}, Lcvh;-><init>(I)V

    .line 5
    invoke-virtual {v12, v4}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    move-result-object v4

    invoke-virtual {v4, v2}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    iput v4, v0, Lcvs;->J:I

    .line 6
    new-instance v4, Lcvh;

    invoke-direct {v4, v1}, Lcvh;-><init>(I)V

    .line 7
    invoke-virtual {v12, v4}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    move-result-object v1

    invoke-virtual {v1, v2}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iput v1, v0, Lcvs;->K:I

    const v1, 0x7f1300f1

    .line 8
    invoke-virtual {v13, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lcvs;->l:Ljava/lang/String;

    const v1, 0x7f1300c3

    .line 9
    invoke-virtual {v13, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lcvs;->m:Ljava/lang/String;

    const v1, 0x7f1300bd

    .line 10
    invoke-virtual {v13, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lcvs;->k:Ljava/lang/String;

    .line 11
    invoke-interface/range {p1 .. p1}, Lcji;->e()I

    move-result v1

    mul-int/lit16 v1, v1, 0x400

    iput v1, v0, Lcvs;->L:I

    return-void
.end method

.method public static F(I)Lcvp;
    .locals 6

    .line 1
    new-instance v0, Ljava/io/PipedInputStream;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/io/PipedInputStream;-><init>(I)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    new-instance p0, Ljava/io/PipedOutputStream;

    .line 7
    .line 8
    invoke-direct {p0, v0}, Ljava/io/PipedOutputStream;-><init>(Ljava/io/PipedInputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    sget-object v1, Lcvs;->a:Llph;

    .line 12
    .line 13
    invoke-virtual {v1}, Llns;->e()Lloq;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Llpe;

    .line 18
    .line 19
    const-string v2, "createConnectedPipedInputAndOutputStreams"

    .line 20
    .line 21
    const/16 v3, 0x3d7

    .line 22
    .line 23
    const-string v4, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl"

    .line 24
    .line 25
    const-string v5, "CaptionsSessionImpl.java"

    .line 26
    .line 27
    invoke-interface {v1, v4, v2, v3, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Llpe;

    .line 32
    .line 33
    const-string v2, "createConnectedPipedInputAndOutputStreams(): Successfully set up pipe"

    .line 34
    .line 35
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    new-instance v1, Lcvp;

    .line 39
    .line 40
    invoke-direct {v1, v0, p0}, Lcvp;-><init>(Ljava/io/PipedInputStream;Ljava/io/PipedOutputStream;)V

    .line 41
    .line 42
    .line 43
    return-object v1

    .line 44
    :catch_0
    move-exception p0

    .line 45
    new-instance v0, Lcug;

    .line 46
    .line 47
    const-string v1, "Failed to set up pipe"

    .line 48
    .line 49
    const/16 v2, 0x21

    .line 50
    .line 51
    invoke-direct {v0, v1, p0, v2}, Lcug;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 52
    .line 53
    .line 54
    throw v0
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

.method public static Q(Lcji;)V
    .locals 0

    .line 1
    invoke-interface {p0}, Lcji;->am()V

    .line 2
    .line 3
    .line 4
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method private final R(Ljava/io/Closeable;Lcvr;ZLjava/lang/String;)Z
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    :try_start_0
    invoke-interface {p1}, Ljava/io/Closeable;->close()V

    .line 5
    .line 6
    .line 7
    goto :goto_0

    .line 8
    :catch_0
    move-exception p1

    .line 9
    goto :goto_2

    .line 10
    :cond_0
    :goto_0
    if-eqz p2, :cond_2

    .line 11
    .line 12
    iget-object p1, p2, Lcvr;->a:Ljava/lang/Object;

    .line 13
    .line 14
    monitor-enter p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    :try_start_1
    iput-boolean v0, p2, Lcvr;->d:Z

    .line 16
    .line 17
    iget-object v1, p2, Lcvr;->c:Lcvp;

    .line 18
    .line 19
    iget-object v1, v1, Lcvp;->b:Ljava/io/PipedOutputStream;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/io/PipedOutputStream;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    .line 24
    if-eqz p3, :cond_1

    .line 25
    .line 26
    :try_start_2
    iget p3, p2, Lcvr;->b:I

    .line 27
    .line 28
    invoke-static {p3}, Lcvs;->F(I)Lcvp;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    iput-object p3, p2, Lcvr;->c:Lcvp;
    :try_end_2
    .catch Lcug; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :catch_1
    move-exception p2

    .line 36
    move-object v7, p2

    .line 37
    :try_start_3
    sget-object p2, Lcvs;->a:Llph;

    .line 38
    .line 39
    invoke-virtual {p2}, Llns;->g()Lloq;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const-string v3, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl$RecoverableBufferingConnectedPipedStream"

    .line 44
    .line 45
    const-string v4, "closeStreams"

    .line 46
    .line 47
    const-string v6, "CaptionsSessionImpl.java"

    .line 48
    .line 49
    const-string v2, "closeStreamsAndRecreate(): Failed to create new streams."

    .line 50
    .line 51
    const/16 v5, 0x402

    .line 52
    .line 53
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    :goto_1
    monitor-exit p1

    .line 57
    goto :goto_3

    .line 58
    :catchall_0
    move-exception p2

    .line 59
    monitor-exit p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 60
    :try_start_4
    throw p2
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 61
    :goto_2
    iget-object p0, p0, Lcvs;->g:Lcuh;

    .line 62
    .line 63
    const-string p2, "Failed to disable "

    .line 64
    .line 65
    invoke-virtual {p2, p4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    new-instance p3, Lcug;

    .line 70
    .line 71
    const/16 p4, 0x1f

    .line 72
    .line 73
    invoke-direct {p3, p2, p1, p4}, Lcug;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 74
    .line 75
    .line 76
    invoke-interface {p0, p3}, Lcuh;->b(Lcug;)V

    .line 77
    .line 78
    .line 79
    return v0

    .line 80
    :cond_2
    :goto_3
    const/4 p0, 0x1

    .line 81
    return p0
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
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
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
.end method

.method private final S()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcvs;->c:Lcji;

    .line 2
    .line 3
    invoke-interface {v0}, Lcji;->O()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcvs;->w:Lj$/util/Optional;

    .line 10
    .line 11
    invoke-virtual {p0}, Lj$/util/Optional;->isPresent()Z

    .line 12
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
.end method

.method private final T()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcvs;->q:Lcuf;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lcvm;

    .line 6
    .line 7
    invoke-direct {v1, p0, v0}, Lcvm;-><init>(Lcvs;Lcuf;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, Lcux;

    .line 11
    .line 12
    iget-object p0, v0, Lcux;->d:Lcvb;

    .line 13
    .line 14
    iget-object p0, p0, Lcvb;->e:Lcuz;

    .line 15
    .line 16
    iget-object p0, p0, Lcuz;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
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
.end method


# virtual methods
.method public final A()Z
    .locals 2

    .line 1
    new-instance v0, Lcvh;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1}, Lcvh;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcvs;->j:Lj$/util/Optional;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0, v0}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Ljava/lang/Boolean;

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    return p0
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

.method public final declared-synchronized B()Z
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcvs;->B:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw v0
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

.method public final C()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
    .line 3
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

.method public final declared-synchronized D()V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcvs;->a:Llph;

    .line 3
    .line 4
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Llpe;

    .line 9
    .line 10
    const-string v1, "CaptionsSessionImpl.java"

    .line 11
    .line 12
    const-string v2, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl"

    .line 13
    .line 14
    const-string v3, "enableAsr"

    .line 15
    .line 16
    const/16 v4, 0x13a

    .line 17
    .line 18
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Llpe;

    .line 23
    .line 24
    const-string v1, "enableAsr(): Enabling ASR engine..."

    .line 25
    .line 26
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0}, Lcvs;->T()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    monitor-exit p0

    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    throw v0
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

.method public final E()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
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

.method public final G()Lcvw;
    .locals 4

    .line 1
    iget-object v0, p0, Lcvs;->c:Lcji;

    .line 2
    .line 3
    invoke-interface {v0}, Lcji;->O()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcvs;->b:Lcpc;

    .line 12
    .line 13
    invoke-interface {v0}, Lcpc;->J()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcvs;->b:Lcpc;

    .line 20
    .line 21
    invoke-interface {v0}, Lcpc;->H()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    iget-object v0, p0, Lcvs;->x:Lchv;

    .line 28
    .line 29
    invoke-static {v0}, Lchv;->a(Lchv;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    move v0, v1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v0, v2

    .line 38
    :goto_0
    iget-object v3, p0, Lcvs;->c:Lcji;

    .line 39
    .line 40
    invoke-interface {v3}, Lcji;->O()Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_1

    .line 45
    .line 46
    iget-object v3, p0, Lcvs;->b:Lcpc;

    .line 47
    .line 48
    invoke-interface {v3}, Lcpc;->J()Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_1

    .line 53
    .line 54
    iget-object v3, p0, Lcvs;->b:Lcpc;

    .line 55
    .line 56
    invoke-interface {v3}, Lcpc;->H()Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    move v1, v2

    .line 64
    :goto_1
    invoke-virtual {p0}, Lcvs;->O()Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    iget-object p0, p0, Lcvs;->c:Lcji;

    .line 69
    .line 70
    invoke-interface {p0}, Lcji;->a()F

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    new-instance v3, Lcvw;

    .line 75
    .line 76
    invoke-direct {v3, v0, v1, v2, p0}, Lcvw;-><init>(ZZZF)V

    .line 77
    .line 78
    .line 79
    return-object v3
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
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method public final H(Z)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcvs;->h:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcvs;->p:Ldze;

    .line 5
    .line 6
    iget-object v2, p0, Lcvs;->o:Lcvr;

    .line 7
    .line 8
    const-string v3, "asr"

    .line 9
    .line 10
    invoke-direct {p0, v1, v2, p1, v3}, Lcvs;->R(Ljava/io/Closeable;Lcvr;ZLjava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    iput-object p1, p0, Lcvs;->p:Ldze;

    .line 18
    .line 19
    iget-object p0, p0, Lcvs;->q:Lcuf;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    move-object p1, p0

    .line 24
    check-cast p1, Lcux;

    .line 25
    .line 26
    iget-object p1, p1, Lcux;->v:Lj$/util/Optional;

    .line 27
    .line 28
    invoke-virtual {p1}, Lj$/util/Optional;->isPresent()Z

    .line 29
    .line 30
    .line 31
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    :try_start_1
    move-object p1, p0

    .line 35
    check-cast p1, Lcux;

    .line 36
    .line 37
    iget-object p1, p1, Lcux;->v:Lj$/util/Optional;

    .line 38
    .line 39
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-interface {p1}, Lcqn;->close()V

    .line 44
    .line 45
    .line 46
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p0, Lcux;

    .line 51
    .line 52
    iput-object p1, p0, Lcux;->v:Lj$/util/Optional;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :catch_0
    move-exception p0

    .line 56
    move-object v7, p0

    .line 57
    :try_start_2
    sget-object p0, Lcux;->a:Llph;

    .line 58
    .line 59
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    const-string v3, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl"

    .line 64
    .line 65
    const-string v4, "deactivateExternalPunctuations"

    .line 66
    .line 67
    const-string v6, "CaptionsEventFuserImpl.java"

    .line 68
    .line 69
    const-string v2, "deactivateExternalPunctuations(): Failed to close punctuation service"

    .line 70
    .line 71
    const/16 v5, 0x2c1

    .line 72
    .line 73
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    :cond_0
    :goto_0
    monitor-exit v0

    .line 77
    return-void

    .line 78
    :catchall_0
    move-exception p0

    .line 79
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 80
    throw p0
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
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method public final I(Z)V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcvs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcvs;->A:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter v0

    .line 11
    :try_start_0
    iget-object v1, p0, Lcvs;->F:Lcdr;

    .line 12
    .line 13
    iget-object v2, p0, Lcvs;->D:Lcvr;

    .line 14
    .line 15
    const-string v3, "emotion recognition"

    .line 16
    .line 17
    invoke-direct {p0, v1, v2, p1, v3}, Lcvs;->R(Ljava/io/Closeable;Lcvr;ZLjava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    iput-object p1, p0, Lcvs;->F:Lcdr;

    .line 25
    .line 26
    :cond_1
    monitor-exit v0

    .line 27
    return-void

    .line 28
    :catchall_0
    move-exception p0

    .line 29
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    throw p0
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
.end method

.method public final J(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcvs;->z:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcvs;->E:Lceh;

    .line 5
    .line 6
    iget-object v2, p0, Lcvs;->C:Lcvr;

    .line 7
    .line 8
    const-string v3, "sound recognition"

    .line 9
    .line 10
    invoke-direct {p0, v1, v2, p1, v3}, Lcvs;->R(Ljava/io/Closeable;Lcvr;ZLjava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    iput-object p1, p0, Lcvs;->E:Lceh;

    .line 18
    .line 19
    :cond_0
    monitor-exit v0

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p0
    .line 24
    .line 25
.end method

.method public final K(Lcuf;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcvs;->z:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcvs;->E:Lceh;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcvs;->B()Z

    .line 9
    .line 10
    .line 11
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    :try_start_1
    iget-object v1, p0, Lcvs;->y:Lceg;

    .line 15
    .line 16
    iget-object v2, p0, Lcvs;->C:Lcvr;

    .line 17
    .line 18
    invoke-virtual {v2}, Lcvr;->b()Ljava/io/InputStream;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iget-object v3, p0, Lcvs;->f:Lcrk;

    .line 23
    .line 24
    invoke-interface {v1, v2, p1, v3}, Lceg;->a(Ljava/io/InputStream;Lcef;Lcrk;)Lceh;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lcvs;->E:Lceh;

    .line 29
    .line 30
    iget-object p1, p0, Lcvs;->C:Lcvr;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcvr;->a()J

    .line 33
    .line 34
    .line 35
    move-result-wide v1

    .line 36
    sget-object p1, Lcvs;->a:Llph;

    .line 37
    .line 38
    invoke-virtual {p1}, Llns;->e()Lloq;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Llpe;

    .line 43
    .line 44
    const-string v3, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl"

    .line 45
    .line 46
    const-string v4, "enableSoundRecognition"

    .line 47
    .line 48
    const-string v5, "CaptionsSessionImpl.java"

    .line 49
    .line 50
    const/16 v6, 0x2c1

    .line 51
    .line 52
    invoke-interface {p1, v3, v4, v6, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Llpe;

    .line 57
    .line 58
    const-string v3, "enableSoundRecognition(): bytesWritten: %d"

    .line 59
    .line 60
    invoke-interface {p1, v3, v1, v2}, Llpe;->u(Ljava/lang/String;J)V
    :try_end_1
    .catch Lceb; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catch_0
    move-exception p1

    .line 65
    :try_start_2
    iget-object p0, p0, Lcvs;->g:Lcuh;

    .line 66
    .line 67
    new-instance v1, Lcug;

    .line 68
    .line 69
    const-string v2, "Failed to enable sound recognition"

    .line 70
    .line 71
    const/16 v3, 0x15

    .line 72
    .line 73
    invoke-direct {v1, v2, p1, v3}, Lcug;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 74
    .line 75
    .line 76
    invoke-interface {p0, v1}, Lcuh;->b(Lcug;)V

    .line 77
    .line 78
    .line 79
    :cond_0
    :goto_0
    monitor-exit v0

    .line 80
    return-void

    .line 81
    :catchall_0
    move-exception p0

    .line 82
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 83
    throw p0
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
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method public final L(Lcuf;Ljava/util/Locale;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcvs;->O()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    if-eqz p1, :cond_4

    .line 8
    .line 9
    if-eqz p2, :cond_4

    .line 10
    .line 11
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 12
    .line 13
    invoke-virtual {p2, v0}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-nez p2, :cond_0

    .line 18
    .line 19
    goto/16 :goto_2

    .line 20
    .line 21
    :cond_0
    iget-object p2, p0, Lcvs;->A:Ljava/lang/Object;

    .line 22
    .line 23
    monitor-enter p2

    .line 24
    :try_start_0
    iget-object v0, p0, Lcvs;->F:Lcdr;

    .line 25
    .line 26
    if-nez v0, :cond_3

    .line 27
    .line 28
    invoke-virtual {p0}, Lcvs;->B()Z

    .line 29
    .line 30
    .line 31
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/4 v0, 0x1

    .line 36
    :try_start_1
    iput-boolean v0, p0, Lcvs;->H:Z

    .line 37
    .line 38
    iget-object v0, p0, Lcvs;->w:Lj$/util/Optional;

    .line 39
    .line 40
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lcvs;->D:Lcvr;

    .line 45
    .line 46
    invoke-virtual {v1}, Lcvr;->b()Ljava/io/InputStream;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v2, p0, Lcvs;->f:Lcrk;

    .line 51
    .line 52
    invoke-interface {v0, v1, p1, v2}, Lcdq;->a(Ljava/io/InputStream;Lcdp;Lcrk;)Lcdr;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iput-object v0, p0, Lcvs;->F:Lcdr;

    .line 57
    .line 58
    iget-object v0, p0, Lcvs;->D:Lcvr;

    .line 59
    .line 60
    invoke-virtual {v0}, Lcvr;->a()J

    .line 61
    .line 62
    .line 63
    move-result-wide v0

    .line 64
    sget-object v2, Lcvs;->a:Llph;

    .line 65
    .line 66
    invoke-virtual {v2}, Llns;->e()Lloq;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    check-cast v2, Llpe;

    .line 71
    .line 72
    const-string v3, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl"

    .line 73
    .line 74
    const-string v4, "startEmotionRecognition"

    .line 75
    .line 76
    const-string v5, "CaptionsSessionImpl.java"

    .line 77
    .line 78
    const/16 v6, 0x328

    .line 79
    .line 80
    invoke-interface {v2, v3, v4, v6, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    check-cast v2, Llpe;

    .line 85
    .line 86
    const-string v3, "startEmotionRecognition(): bytesWritten: %d"

    .line 87
    .line 88
    invoke-interface {v2, v3, v0, v1}, Llpe;->u(Ljava/lang/String;J)V

    .line 89
    .line 90
    .line 91
    iget-object v2, p0, Lcvs;->r:Lcvx;

    .line 92
    .line 93
    if-eqz v2, :cond_2

    .line 94
    .line 95
    long-to-double v0, v0

    .line 96
    sget-wide v3, Lchw;->c:D

    .line 97
    .line 98
    mul-double/2addr v0, v3

    .line 99
    double-to-long v0, v0

    .line 100
    iput-wide v0, v2, Lcvx;->l:J

    .line 101
    .line 102
    invoke-static {}, Lcdo;->d()Lcdo;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    iput-object v0, v2, Lcvx;->d:Lcdo;

    .line 107
    .line 108
    :cond_2
    iget-object v0, p0, Lcvs;->F:Lcdr;

    .line 109
    .line 110
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast p1, Lcux;

    .line 118
    .line 119
    iput-object v0, p1, Lcux;->w:Lj$/util/Optional;
    :try_end_1
    .catch Lcdn; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 120
    .line 121
    goto :goto_0

    .line 122
    :catch_0
    move-exception p1

    .line 123
    :try_start_2
    iget-object p0, p0, Lcvs;->g:Lcuh;

    .line 124
    .line 125
    new-instance v0, Lcug;

    .line 126
    .line 127
    const-string v1, "Failed to enable emotion recognition"

    .line 128
    .line 129
    invoke-direct {v0, v1, p1}, Lcug;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 130
    .line 131
    .line 132
    invoke-interface {p0, v0}, Lcuh;->b(Lcug;)V

    .line 133
    .line 134
    .line 135
    :goto_0
    monitor-exit p2

    .line 136
    return-void

    .line 137
    :cond_3
    :goto_1
    monitor-exit p2

    .line 138
    return-void

    .line 139
    :catchall_0
    move-exception p0

    .line 140
    monitor-exit p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 141
    throw p0

    .line 142
    :cond_4
    :goto_2
    return-void
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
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
.end method

.method public final declared-synchronized M(ZLjava/util/Locale;Z)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    sget-object v0, Lcvs;->a:Llph;

    .line 5
    .line 6
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    check-cast v2, Llpe;

    .line 11
    .line 12
    const-string v3, "CaptionsSessionImpl.java"

    .line 13
    .line 14
    const-string v4, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl"

    .line 15
    .line 16
    const-string v5, "startRecognitionStreams"

    .line 17
    .line 18
    const/16 v6, 0x140

    .line 19
    .line 20
    invoke-interface {v2, v4, v5, v6, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Llpe;

    .line 25
    .line 26
    const-string v3, "start(): Teeing audio through pipe"

    .line 27
    .line 28
    invoke-interface {v2, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    new-instance v2, Lcvx;

    .line 32
    .line 33
    invoke-virtual/range {p0 .. p0}, Lcvs;->G()Lcvw;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-direct {v2, v3}, Lcvx;-><init>(Lcvw;)V

    .line 38
    .line 39
    .line 40
    iput-object v2, v1, Lcvs;->r:Lcvx;

    .line 41
    .line 42
    new-instance v8, Lcvi;

    .line 43
    .line 44
    invoke-direct {v8, v1}, Lcvi;-><init>(Lcvs;)V

    .line 45
    .line 46
    .line 47
    iget-object v11, v1, Lcvs;->r:Lcvx;

    .line 48
    .line 49
    invoke-static {v11}, Lhgz;->at(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object v2, v1, Lcvs;->M:Lcwr;

    .line 53
    .line 54
    new-instance v3, Lcux;

    .line 55
    .line 56
    new-instance v9, Lcvb;

    .line 57
    .line 58
    iget-object v6, v2, Lcwr;->b:Lcji;

    .line 59
    .line 60
    iget-object v15, v2, Lcwr;->d:Lmar;

    .line 61
    .line 62
    invoke-direct {v9, v6, v15}, Lcvb;-><init>(Lcji;Lmar;)V

    .line 63
    .line 64
    .line 65
    new-instance v10, Liru;

    .line 66
    .line 67
    invoke-direct {v10}, Liru;-><init>()V

    .line 68
    .line 69
    .line 70
    iget-object v12, v2, Lcwr;->e:Lcqm;

    .line 71
    .line 72
    iget-object v13, v2, Lcwr;->f:Lj$/util/Optional;

    .line 73
    .line 74
    iget-object v14, v2, Lcwr;->g:Lj$/util/Optional;

    .line 75
    .line 76
    iget-object v7, v2, Lcwr;->h:Lj$/util/Optional;

    .line 77
    .line 78
    iget-object v5, v2, Lcwr;->a:Landroid/content/Context;

    .line 79
    .line 80
    iget-object v4, v2, Lcwr;->c:Lcuh;

    .line 81
    .line 82
    iget-object v2, v2, Lcwr;->i:Lj$/util/Optional;

    .line 83
    .line 84
    move-object/from16 v16, v4

    .line 85
    .line 86
    move-object v4, v3

    .line 87
    move-object/from16 v17, v7

    .line 88
    .line 89
    move-object/from16 v7, v16

    .line 90
    .line 91
    move-object/from16 v18, v15

    .line 92
    .line 93
    move-object/from16 v15, v17

    .line 94
    .line 95
    move-object/from16 v16, v2

    .line 96
    .line 97
    move-object/from16 v17, v18

    .line 98
    .line 99
    invoke-direct/range {v4 .. v17}, Lcux;-><init>(Landroid/content/Context;Lcji;Lcuh;Lcue;Lcvb;Liru;Lcvx;Lcqm;Lj$/util/Optional;Lj$/util/Optional;Lj$/util/Optional;Lj$/util/Optional;Lmaq;)V

    .line 100
    .line 101
    .line 102
    iput-object v3, v1, Lcvs;->q:Lcuf;

    .line 103
    .line 104
    move-object/from16 v2, p2

    .line 105
    .line 106
    invoke-interface {v3, v2}, Lcuf;->i(Ljava/util/Locale;)V

    .line 107
    .line 108
    .line 109
    iget-object v2, v1, Lcvs;->c:Lcji;

    .line 110
    .line 111
    invoke-interface {v2}, Lcji;->S()Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    if-eqz v2, :cond_0

    .line 116
    .line 117
    iget-object v2, v1, Lcvs;->j:Lj$/util/Optional;

    .line 118
    .line 119
    new-instance v3, Lcvj;

    .line 120
    .line 121
    invoke-direct {v3}, Lcvj;-><init>()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v2, v3}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 125
    .line 126
    .line 127
    :cond_0
    iget-object v2, v1, Lcvs;->c:Lcji;

    .line 128
    .line 129
    invoke-interface {v2}, Lcji;->T()Z

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    const/4 v3, 0x1

    .line 134
    if-eqz v2, :cond_1

    .line 135
    .line 136
    new-instance v2, Lcvq;

    .line 137
    .line 138
    invoke-direct {v2, v1}, Lcvq;-><init>(Lcvs;)V

    .line 139
    .line 140
    .line 141
    iput-object v2, v1, Lcvs;->n:Lclw;

    .line 142
    .line 143
    iget-object v4, v1, Lcvs;->j:Lj$/util/Optional;

    .line 144
    .line 145
    new-instance v5, Lcvk;

    .line 146
    .line 147
    invoke-direct {v5, v2, v3}, Lcvk;-><init>(Ljava/lang/Object;I)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v4, v5}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 151
    .line 152
    .line 153
    :cond_1
    iget-object v2, v1, Lcvs;->q:Lcuf;

    .line 154
    .line 155
    if-eqz v2, :cond_2

    .line 156
    .line 157
    new-instance v4, Lcvl;

    .line 158
    .line 159
    invoke-direct {v4, v1}, Lcvl;-><init>(Lcvs;)V

    .line 160
    .line 161
    .line 162
    move-object v5, v2

    .line 163
    check-cast v5, Lcux;

    .line 164
    .line 165
    iget-object v5, v5, Lcux;->d:Lcvb;

    .line 166
    .line 167
    iput-object v4, v5, Lcvb;->d:Lcud;

    .line 168
    .line 169
    new-instance v4, Lcus;

    .line 170
    .line 171
    invoke-direct {v4, v3}, Lcus;-><init>(I)V

    .line 172
    .line 173
    .line 174
    check-cast v2, Lcux;

    .line 175
    .line 176
    iget-object v2, v2, Lcux;->e:Lj$/util/Optional;

    .line 177
    .line 178
    invoke-virtual {v2, v4}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 179
    .line 180
    .line 181
    :cond_2
    if-eqz p1, :cond_3

    .line 182
    .line 183
    invoke-direct/range {p0 .. p0}, Lcvs;->T()V

    .line 184
    .line 185
    .line 186
    :cond_3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    check-cast v2, Llpe;

    .line 191
    .line 192
    const-string v3, "CaptionsSessionImpl.java"

    .line 193
    .line 194
    const-string v4, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl"

    .line 195
    .line 196
    const-string v5, "startRecognitionStreams"

    .line 197
    .line 198
    const/16 v6, 0x16d

    .line 199
    .line 200
    invoke-interface {v2, v4, v5, v6, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    check-cast v2, Llpe;

    .line 205
    .line 206
    const-string v3, "before enabling sound recognition for the first time"

    .line 207
    .line 208
    invoke-interface {v2, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    iget-object v2, v1, Lcvs;->q:Lcuf;

    .line 212
    .line 213
    if-eqz v2, :cond_4

    .line 214
    .line 215
    invoke-virtual {v1, v2}, Lcvs;->K(Lcuf;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    check-cast v0, Llpe;

    .line 223
    .line 224
    const-string v2, "CaptionsSessionImpl.java"

    .line 225
    .line 226
    const-string v3, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl"

    .line 227
    .line 228
    const-string v4, "startRecognitionStreams"

    .line 229
    .line 230
    const/16 v5, 0x171

    .line 231
    .line 232
    invoke-interface {v0, v3, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    check-cast v0, Llpe;

    .line 237
    .line 238
    const-string v2, "startRecognitionStreams(): Running Sound Recognition on piped audio"

    .line 239
    .line 240
    invoke-interface {v0, v2}, Llpe;->s(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 241
    .line 242
    .line 243
    monitor-exit p0

    .line 244
    return-void

    .line 245
    :cond_4
    :try_start_1
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    check-cast v0, Llpe;

    .line 250
    .line 251
    const-string v2, "CaptionsSessionImpl.java"

    .line 252
    .line 253
    const-string v3, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl"

    .line 254
    .line 255
    const-string v4, "startRecognitionStreams"

    .line 256
    .line 257
    const/16 v5, 0x173

    .line 258
    .line 259
    invoke-interface {v0, v3, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    check-cast v0, Llpe;

    .line 264
    .line 265
    const-string v2, "startRecognitionStreams(): Failed to start sound recognition, fuser is not set"

    .line 266
    .line 267
    invoke-interface {v0, v2}, Llpe;->s(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 268
    .line 269
    .line 270
    monitor-exit p0

    .line 271
    return-void

    .line 272
    :catchall_0
    move-exception v0

    .line 273
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 274
    throw v0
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
.end method

.method public final N(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcvs;->q:Lcuf;

    .line 4
    .line 5
    iget-object v0, p0, Lcvs;->s:Ljava/util/Locale;

    .line 6
    .line 7
    invoke-virtual {p0, p1, v0}, Lcvs;->L(Lcuf;Ljava/util/Locale;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const/4 p1, 0x1

    .line 12
    invoke-virtual {p0, p1}, Lcvs;->I(Z)V

    .line 13
    .line 14
    .line 15
    return-void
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

.method public final O()Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcvs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcvs;->b:Lcpc;

    .line 8
    .line 9
    invoke-interface {v0}, Lcpc;->I()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcvs;->b:Lcpc;

    .line 16
    .line 17
    invoke-interface {v0}, Lcpc;->H()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-object p0, p0, Lcvs;->x:Lchv;

    .line 24
    .line 25
    invoke-static {p0}, Lchv;->a(Lchv;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-nez p0, :cond_0

    .line 30
    .line 31
    const/4 p0, 0x1

    .line 32
    return p0

    .line 33
    :cond_0
    const/4 p0, 0x0

    .line 34
    return p0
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

.method public final P()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcvs;->c:Lcji;

    .line 2
    .line 3
    invoke-interface {v0}, Lcji;->S()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcvs;->x:Lchv;

    .line 10
    .line 11
    invoke-static {v0}, Lchv;->a(Lchv;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcvs;->j:Lj$/util/Optional;

    .line 18
    .line 19
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, Lcvs;->j:Lj$/util/Optional;

    .line 26
    .line 27
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-interface {v0}, Lclx;->q()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    iget-object p0, p0, Lcvs;->b:Lcpc;

    .line 38
    .line 39
    invoke-interface {p0}, Lcpc;->D()Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-eqz p0, :cond_1

    .line 44
    .line 45
    const/4 p0, 0x1

    .line 46
    return p0

    .line 47
    :cond_1
    const/4 p0, 0x0

    .line 48
    return p0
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

.method public final a()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcvs;->q:Lcuf;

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
    check-cast p0, Lcux;

    .line 8
    .line 9
    iget p0, p0, Lcux;->p:I

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final b()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcvs;->q:Lcuf;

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
    check-cast p0, Lcux;

    .line 8
    .line 9
    iget p0, p0, Lcux;->r:I

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final c()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcvs;->c:Lcji;

    .line 2
    .line 3
    invoke-interface {p0}, Lcji;->f()I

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

.method public final declared-synchronized close()V
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcvs;->B:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sget-object v0, Lcvs;->a:Llph;

    .line 7
    .line 8
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Llpe;

    .line 13
    .line 14
    const-string v1, "CaptionsSessionImpl.java"

    .line 15
    .line 16
    const-string v2, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl"

    .line 17
    .line 18
    const-string v3, "close"

    .line 19
    .line 20
    const/16 v4, 0x17b

    .line 21
    .line 22
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Llpe;

    .line 27
    .line 28
    const-string v1, "close(): Is already closed, aborting"

    .line 29
    .line 30
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    .line 33
    monitor-exit p0

    .line 34
    return-void

    .line 35
    :cond_0
    :try_start_1
    sget-object v0, Lcvs;->a:Llph;

    .line 36
    .line 37
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Llpe;

    .line 42
    .line 43
    const-string v2, "CaptionsSessionImpl.java"

    .line 44
    .line 45
    const-string v3, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl"

    .line 46
    .line 47
    const-string v4, "close"

    .line 48
    .line 49
    const/16 v5, 0x17f

    .line 50
    .line 51
    invoke-interface {v1, v3, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Llpe;

    .line 56
    .line 57
    const-string v2, "close(): Shutting down caption pipeline"

    .line 58
    .line 59
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    const/4 v1, 0x0

    .line 63
    invoke-virtual {p0, v1}, Lcvs;->H(Z)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v1}, Lcvs;->I(Z)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v1}, Lcvs;->J(Z)V

    .line 70
    .line 71
    .line 72
    iget-object v2, p0, Lcvs;->c:Lcji;

    .line 73
    .line 74
    invoke-interface {v2}, Lcji;->T()Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_1

    .line 79
    .line 80
    iget-object v2, p0, Lcvs;->j:Lj$/util/Optional;

    .line 81
    .line 82
    new-instance v3, Lcvk;

    .line 83
    .line 84
    invoke-direct {v3, p0, v1}, Lcvk;-><init>(Ljava/lang/Object;I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2, v3}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 88
    .line 89
    .line 90
    :cond_1
    iget-object v1, p0, Lcvs;->G:Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;

    .line 91
    .line 92
    if-eqz v1, :cond_2

    .line 93
    .line 94
    iget-object v2, p0, Lcvs;->b:Lcpc;

    .line 95
    .line 96
    invoke-interface {v2, v1}, Lcpc;->x(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 97
    .line 98
    .line 99
    :cond_2
    iget-object v1, p0, Lcvs;->q:Lcuf;

    .line 100
    .line 101
    if-eqz v1, :cond_3

    .line 102
    .line 103
    invoke-interface {v1}, Lcuf;->close()V

    .line 104
    .line 105
    .line 106
    const/4 v1, 0x0

    .line 107
    iput-object v1, p0, Lcvs;->q:Lcuf;

    .line 108
    .line 109
    :cond_3
    iget-object v1, p0, Lcvs;->j:Lj$/util/Optional;

    .line 110
    .line 111
    new-instance v2, Lcvj;

    .line 112
    .line 113
    invoke-direct {v2}, Lcvj;-><init>()V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v1, v2}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 117
    .line 118
    .line 119
    iget-object v1, p0, Lcvs;->v:Ldch;

    .line 120
    .line 121
    invoke-interface {v1}, Ldch;->b()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    check-cast v0, Llpe;

    .line 129
    .line 130
    const-string v1, "CaptionsSessionImpl.java"

    .line 131
    .line 132
    const-string v2, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl"

    .line 133
    .line 134
    const-string v3, "close"

    .line 135
    .line 136
    const/16 v4, 0x19a

    .line 137
    .line 138
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    check-cast v0, Llpe;

    .line 143
    .line 144
    const-string v1, "close(): Stopped teeing system audio"

    .line 145
    .line 146
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    const/4 v0, 0x1

    .line 150
    iput-boolean v0, p0, Lcvs;->B:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 151
    .line 152
    monitor-exit p0

    .line 153
    return-void

    .line 154
    :catchall_0
    move-exception v0

    .line 155
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 156
    throw v0
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method public final d()I
    .locals 2

    .line 1
    new-instance v0, Lcvh;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lcvh;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcvs;->j:Lj$/util/Optional;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/lang/Integer;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget p0, p0, Lcvs;->K:I

    .line 29
    .line 30
    sub-int/2addr v0, p0

    .line 31
    return v0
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

.method public final e()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcvs;->q:Lcuf;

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
    check-cast p0, Lcux;

    .line 8
    .line 9
    iget p0, p0, Lcux;->o:I

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final f()I
    .locals 3

    .line 1
    new-instance v0, Lcvh;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcvh;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v2, p0, Lcvs;->j:Lj$/util/Optional;

    .line 8
    .line 9
    invoke-virtual {v2, v0}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/lang/Integer;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget p0, p0, Lcvs;->I:I

    .line 28
    .line 29
    sub-int/2addr v0, p0

    .line 30
    return v0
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

.method public final g()I
    .locals 2

    .line 1
    new-instance v0, Lcvh;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, Lcvh;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcvs;->j:Lj$/util/Optional;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/lang/Integer;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget p0, p0, Lcvs;->J:I

    .line 29
    .line 30
    sub-int/2addr v0, p0

    .line 31
    return v0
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

.method public final h()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcvs;->q:Lcuf;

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
    check-cast p0, Lcux;

    .line 8
    .line 9
    iget p0, p0, Lcux;->s:I

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final i()J
    .locals 5

    .line 1
    iget-object p0, p0, Lcvs;->q:Lcuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    check-cast p0, Lcux;

    .line 7
    .line 8
    iget v0, p0, Lcux;->q:I

    .line 9
    .line 10
    if-lez v0, :cond_1

    .line 11
    .line 12
    iget-wide v1, p0, Lcux;->t:J

    .line 13
    .line 14
    int-to-long v3, v0

    .line 15
    div-long/2addr v1, v3

    .line 16
    return-wide v1

    .line 17
    :cond_1
    :goto_0
    const-wide/16 v0, 0x0

    .line 18
    .line 19
    return-wide v0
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
.end method

.method public final j()Lcuk;
    .locals 0

    .line 1
    iget-object p0, p0, Lcvs;->c:Lcji;

    .line 2
    .line 3
    invoke-interface {p0}, Lcji;->al()V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcuk;->a:Lcuk;

    .line 7
    .line 8
    return-object p0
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

.method public final k()Llgq;
    .locals 8

    .line 1
    iget-object v0, p0, Lcvs;->q:Lcuf;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-interface {v0}, Lcuf;->g()Llgq;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Llgq;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    iget-object p0, p0, Lcvs;->q:Lcuf;

    .line 17
    .line 18
    invoke-interface {p0}, Lcuf;->g()Llgq;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    new-instance v0, Llgl;

    .line 23
    .line 24
    invoke-direct {v0}, Llgl;-><init>()V

    .line 25
    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    :goto_0
    invoke-virtual {p0}, Llgq;->size()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    add-int/lit8 v2, v2, -0x1

    .line 33
    .line 34
    if-ge v1, v2, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0, v1}, Llgq;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Lctz;

    .line 41
    .line 42
    iget-object v2, v2, Lctz;->a:Ljava/util/Locale;

    .line 43
    .line 44
    add-int/lit8 v3, v1, 0x1

    .line 45
    .line 46
    invoke-virtual {p0, v3}, Llgq;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    check-cast v4, Lctz;

    .line 51
    .line 52
    iget-wide v4, v4, Lctz;->b:J

    .line 53
    .line 54
    invoke-virtual {p0, v1}, Llgq;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    check-cast v1, Lctz;

    .line 59
    .line 60
    iget-wide v6, v1, Lctz;->b:J

    .line 61
    .line 62
    sub-long/2addr v4, v6

    .line 63
    new-instance v1, Lcty;

    .line 64
    .line 65
    invoke-direct {v1, v2, v4, v5}, Lcty;-><init>(Ljava/util/Locale;J)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Llgl;->h(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    move v1, v3

    .line 72
    goto :goto_0

    .line 73
    :cond_1
    invoke-static {p0}, Lhgz;->v(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, Lctz;

    .line 78
    .line 79
    iget-object v1, v1, Lctz;->a:Ljava/util/Locale;

    .line 80
    .line 81
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v2}, Lj$/time/Instant;->toEpochMilli()J

    .line 86
    .line 87
    .line 88
    move-result-wide v2

    .line 89
    invoke-static {p0}, Lhgz;->v(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    check-cast p0, Lctz;

    .line 94
    .line 95
    iget-wide v4, p0, Lctz;->b:J

    .line 96
    .line 97
    sub-long/2addr v2, v4

    .line 98
    new-instance p0, Lcty;

    .line 99
    .line 100
    invoke-direct {p0, v1, v2, v3}, Lcty;-><init>(Ljava/util/Locale;J)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, p0}, Llgl;->h(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0}, Llgl;->g()Llgq;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    return-object p0

    .line 111
    :cond_2
    :goto_1
    sget p0, Llgq;->d:I

    .line 112
    .line 113
    sget-object p0, Llmc;->a:Llgq;

    .line 114
    .line 115
    return-object p0
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method public final l()Llgq;
    .locals 10

    .line 1
    iget-object v0, p0, Lcvs;->q:Lcuf;

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    invoke-interface {v0}, Lcuf;->h()Llgq;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Llgq;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_2

    .line 16
    :cond_0
    iget-object p0, p0, Lcvs;->q:Lcuf;

    .line 17
    .line 18
    invoke-interface {p0}, Lcuf;->h()Llgq;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    new-instance v0, Llgl;

    .line 23
    .line 24
    invoke-direct {v0}, Llgl;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x0

    .line 33
    move-object v4, v2

    .line 34
    :goto_0
    if-ge v3, v1, :cond_3

    .line 35
    .line 36
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    check-cast v5, Lcun;

    .line 41
    .line 42
    if-eqz v4, :cond_1

    .line 43
    .line 44
    iget-wide v6, v5, Lcun;->d:J

    .line 45
    .line 46
    iget-wide v8, v4, Lcun;->d:J

    .line 47
    .line 48
    sub-long/2addr v6, v8

    .line 49
    const-wide/16 v8, 0x3e8

    .line 50
    .line 51
    cmp-long v8, v6, v8

    .line 52
    .line 53
    if-ltz v8, :cond_1

    .line 54
    .line 55
    iget-object v8, v4, Lcun;->a:Ljava/util/Locale;

    .line 56
    .line 57
    iget-object v4, v4, Lcun;->b:Ljava/util/Locale;

    .line 58
    .line 59
    new-instance v9, Lcum;

    .line 60
    .line 61
    invoke-direct {v9, v8, v4, v6, v7}, Lcum;-><init>(Ljava/util/Locale;Ljava/util/Locale;J)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v9}, Llgl;->h(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    :cond_1
    iget-boolean v4, v5, Lcun;->c:Z

    .line 68
    .line 69
    const/4 v6, 0x1

    .line 70
    if-eq v6, v4, :cond_2

    .line 71
    .line 72
    move-object v4, v2

    .line 73
    goto :goto_1

    .line 74
    :cond_2
    move-object v4, v5

    .line 75
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    if-eqz v4, :cond_4

    .line 79
    .line 80
    iget-wide v1, v4, Lcun;->d:J

    .line 81
    .line 82
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-virtual {p0, v1, v2}, Lj$/time/Instant;->minusMillis(J)Lj$/time/Instant;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-virtual {p0}, Lj$/time/Instant;->toEpochMilli()J

    .line 91
    .line 92
    .line 93
    move-result-wide v1

    .line 94
    iget-object p0, v4, Lcun;->b:Ljava/util/Locale;

    .line 95
    .line 96
    new-instance v3, Lcum;

    .line 97
    .line 98
    iget-object v4, v4, Lcun;->a:Ljava/util/Locale;

    .line 99
    .line 100
    invoke-direct {v3, v4, p0, v1, v2}, Lcum;-><init>(Ljava/util/Locale;Ljava/util/Locale;J)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v3}, Llgl;->h(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    :cond_4
    invoke-virtual {v0}, Llgl;->g()Llgq;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    return-object p0

    .line 111
    :cond_5
    :goto_2
    sget p0, Llgq;->d:I

    .line 112
    .line 113
    sget-object p0, Llmc;->a:Llgq;

    .line 114
    .line 115
    return-object p0
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method public final synthetic m()Lj$/util/Optional;
    .locals 0

    .line 1
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final synthetic n()Lj$/util/Optional;
    .locals 0

    .line 1
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final synthetic o()Lj$/util/Optional;
    .locals 0

    .line 1
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final synthetic p()Lj$/util/Optional;
    .locals 0

    .line 1
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final q()Ljava/util/Locale;
    .locals 1

    .line 1
    iget-object v0, p0, Lcvs;->q:Lcuf;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Lcuf;->g()Llgq;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Llgq;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p0, p0, Lcvs;->q:Lcuf;

    .line 17
    .line 18
    invoke-interface {p0}, Lcuf;->g()Llgq;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-virtual {p0, v0}, Llgq;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lctz;

    .line 28
    .line 29
    iget-object p0, p0, Lctz;->a:Ljava/util/Locale;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_1
    :goto_0
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 33
    .line 34
    return-object p0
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

.method public final r()Ljava/util/Locale;
    .locals 1

    .line 1
    iget-object v0, p0, Lcvs;->q:Lcuf;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Lcuf;->g()Llgq;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Llgq;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p0, p0, Lcvs;->q:Lcuf;

    .line 17
    .line 18
    invoke-interface {p0}, Lcuf;->g()Llgq;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {p0}, Lhgz;->v(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Lctz;

    .line 27
    .line 28
    iget-object p0, p0, Lctz;->a:Ljava/util/Locale;

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_1
    :goto_0
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 32
    .line 33
    return-object p0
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

.method public final s()Ljava/util/Locale;
    .locals 1

    .line 1
    iget-object v0, p0, Lcvs;->q:Lcuf;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Lcuf;->h()Llgq;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Llgq;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p0, p0, Lcvs;->q:Lcuf;

    .line 17
    .line 18
    invoke-interface {p0}, Lcuf;->h()Llgq;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-virtual {p0, v0}, Llgq;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lcun;

    .line 28
    .line 29
    iget-boolean v0, p0, Lcun;->c:Z

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-object p0, p0, Lcun;->a:Ljava/util/Locale;

    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_1
    :goto_0
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 37
    .line 38
    return-object p0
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

.method public final t()Ljava/util/Locale;
    .locals 1

    .line 1
    iget-object v0, p0, Lcvs;->q:Lcuf;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Lcuf;->h()Llgq;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Llgq;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p0, p0, Lcvs;->q:Lcuf;

    .line 17
    .line 18
    invoke-interface {p0}, Lcuf;->h()Llgq;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {p0}, Lhgz;->v(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Lcun;

    .line 27
    .line 28
    iget-boolean v0, p0, Lcun;->c:Z

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    iget-object p0, p0, Lcun;->a:Ljava/util/Locale;

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_1
    :goto_0
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 36
    .line 37
    return-object p0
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

.method public final u()Ljava/util/Locale;
    .locals 1

    .line 1
    iget-object v0, p0, Lcvs;->q:Lcuf;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Lcuf;->h()Llgq;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Llgq;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p0, p0, Lcvs;->q:Lcuf;

    .line 17
    .line 18
    invoke-interface {p0}, Lcuf;->h()Llgq;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-virtual {p0, v0}, Llgq;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lcun;

    .line 28
    .line 29
    iget-boolean v0, p0, Lcun;->c:Z

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-object p0, p0, Lcun;->b:Ljava/util/Locale;

    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_1
    :goto_0
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 37
    .line 38
    return-object p0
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

.method public final v()Ljava/util/Locale;
    .locals 1

    .line 1
    iget-object v0, p0, Lcvs;->q:Lcuf;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Lcuf;->h()Llgq;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Llgq;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p0, p0, Lcvs;->q:Lcuf;

    .line 17
    .line 18
    invoke-interface {p0}, Lcuf;->h()Llgq;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {p0}, Lhgz;->v(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Lcun;

    .line 27
    .line 28
    iget-boolean v0, p0, Lcun;->c:Z

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    iget-object p0, p0, Lcun;->b:Ljava/util/Locale;

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_1
    :goto_0
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 36
    .line 37
    return-object p0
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

.method public final w()Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Lcvs;->q:Lcuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    sget-object p0, Llmi;->a:Llmi;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    check-cast p0, Lcux;

    .line 9
    .line 10
    iget-object p0, p0, Lcux;->m:Ljava/util/HashSet;

    .line 11
    .line 12
    :goto_0
    return-object p0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final declared-synchronized x(ZLjava/util/Locale;Z)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcvs;->a:Llph;

    .line 3
    .line 4
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Llpe;

    .line 9
    .line 10
    const-string v1, "CaptionsSessionImpl.java"

    .line 11
    .line 12
    const-string v2, "com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl"

    .line 13
    .line 14
    const-string v3, "start"

    .line 15
    .line 16
    const/16 v4, 0x108

    .line 17
    .line 18
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Llpe;

    .line 23
    .line 24
    const-string v1, "start(): CaptionsRunner starting. Enable asr: %s"

    .line 25
    .line 26
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-interface {v0, v1, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    iput-boolean v0, p0, Lcvs;->B:Z

    .line 35
    .line 36
    iput-object p2, p0, Lcvs;->s:Ljava/util/Locale;

    .line 37
    .line 38
    iget v1, p0, Lcvs;->L:I

    .line 39
    .line 40
    invoke-static {v1}, Lcvs;->F(I)Lcvp;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    new-instance v3, Lcvr;

    .line 45
    .line 46
    const/4 v4, 0x1

    .line 47
    invoke-direct {v3, v2, v4, v1}, Lcvr;-><init>(Lcvp;ZI)V

    .line 48
    .line 49
    .line 50
    iput-object v3, p0, Lcvs;->o:Lcvr;

    .line 51
    .line 52
    iget v1, p0, Lcvs;->L:I

    .line 53
    .line 54
    invoke-static {v1}, Lcvs;->F(I)Lcvp;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    new-instance v3, Lcvr;

    .line 59
    .line 60
    invoke-direct {v3, v2, v0, v1}, Lcvr;-><init>(Lcvp;ZI)V

    .line 61
    .line 62
    .line 63
    iput-object v3, p0, Lcvs;->C:Lcvr;

    .line 64
    .line 65
    new-instance v0, Llgl;

    .line 66
    .line 67
    invoke-direct {v0}, Llgl;-><init>()V

    .line 68
    .line 69
    .line 70
    iget-object v1, p0, Lcvs;->o:Lcvr;

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Llgl;->h(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iget-object v1, p0, Lcvs;->C:Lcvr;

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Llgl;->h(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    invoke-direct {p0}, Lcvs;->S()Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-eqz v1, :cond_0

    .line 85
    .line 86
    iget v1, p0, Lcvs;->L:I

    .line 87
    .line 88
    invoke-static {v1}, Lcvs;->F(I)Lcvp;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    new-instance v3, Lcvr;

    .line 93
    .line 94
    invoke-direct {v3, v2, v4, v1}, Lcvr;-><init>(Lcvp;ZI)V

    .line 95
    .line 96
    .line 97
    iput-object v3, p0, Lcvs;->D:Lcvr;

    .line 98
    .line 99
    invoke-virtual {v0, v3}, Llgl;->h(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    :cond_0
    invoke-virtual {v0}, Llgl;->g()Llgq;

    .line 103
    .line 104
    .line 105
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 106
    :try_start_1
    iget-object v1, p0, Lcvs;->v:Ldch;

    .line 107
    .line 108
    new-instance v2, Lcvf;

    .line 109
    .line 110
    invoke-direct {v2, p0, p1, p2, p3}, Lcvf;-><init>(Lcvs;ZLjava/util/Locale;Z)V

    .line 111
    .line 112
    .line 113
    invoke-interface {v1, v0, v2}, Ldch;->a(Llgq;Ldcg;)V
    :try_end_1
    .catch Ldcj; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 114
    .line 115
    .line 116
    :try_start_2
    new-instance p1, Lcvo;

    .line 117
    .line 118
    invoke-direct {p1, p0}, Lcvo;-><init>(Lcvs;)V

    .line 119
    .line 120
    .line 121
    iput-object p1, p0, Lcvs;->G:Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;

    .line 122
    .line 123
    iget-object p2, p0, Lcvs;->b:Lcpc;

    .line 124
    .line 125
    invoke-interface {p2, p1}, Lcpc;->n(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 126
    .line 127
    .line 128
    monitor-exit p0

    .line 129
    return-void

    .line 130
    :catch_0
    move-exception p1

    .line 131
    :try_start_3
    new-instance p2, Lcug;

    .line 132
    .line 133
    const-string p3, "Failed to start teeing system audio"

    .line 134
    .line 135
    const/16 v0, 0x20

    .line 136
    .line 137
    invoke-direct {p2, p3, p1, v0}, Lcug;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 138
    .line 139
    .line 140
    throw p2

    .line 141
    :catchall_0
    move-exception p1

    .line 142
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 143
    throw p1
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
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
.end method

.method public final y()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcvs;->H:Z

    .line 2
    .line 3
    return p0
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

.method public final z()Z
    .locals 4

    .line 1
    iget-object p0, p0, Lcvs;->q:Lcuf;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    invoke-interface {p0}, Lcuf;->h()Llgq;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Llgq;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_3

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Llgq;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcun;

    .line 22
    .line 23
    iget-boolean v1, v1, Lcun;->c:Z

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    move v2, v0

    .line 33
    :cond_2
    if-ge v2, v1, :cond_3

    .line 34
    .line 35
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, Lcun;

    .line 40
    .line 41
    iget-boolean v3, v3, Lcun;->c:Z

    .line 42
    .line 43
    add-int/lit8 v2, v2, 0x1

    .line 44
    .line 45
    if-eqz v3, :cond_2

    .line 46
    .line 47
    const/4 p0, 0x1

    .line 48
    return p0

    .line 49
    :cond_3
    :goto_0
    return v0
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
