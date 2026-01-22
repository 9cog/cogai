.class final Lcxb;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcul;


# static fields
.field public static final a:Llph;


# instance fields
.field private final A:Lcwr;

.field public final b:Lcpc;

.field public final c:Lcji;

.field public final d:Ldzd;

.field public final e:Lj$/util/Optional;

.field public final f:Lcrk;

.field public final g:Lcuh;

.field public final h:Ljava/lang/Object;

.field public final i:Ljava/util/concurrent/ExecutorService;

.field public final j:Lj$/util/Optional;

.field public k:Lclw;

.field public l:Lcxa;

.field public m:Ldze;

.field public n:Lcuf;

.field public o:Lj$/util/Optional;

.field public p:I

.field private final q:Ldch;

.field private final r:Lchv;

.field private final s:Lceg;

.field private final t:Ljava/lang/Object;

.field private u:Z

.field private v:Lcxa;

.field private w:Lceh;

.field private final x:I

.field private final y:I

.field private final z:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcxb;->a:Llph;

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

.method public constructor <init>(Lcji;Llxu;Lcpc;Ldch;Lchv;Ldzd;Lj$/util/Optional;Lceg;Lcuh;Lcrk;Lj$/util/Optional;Lj$/util/Optional;Lcqm;Lj$/util/Optional;Lj$/util/Optional;Landroid/content/Context;Ljava/util/concurrent/Executor;Ljava/util/concurrent/ExecutorService;Lmar;)V
    .locals 14

    move-object v0, p0

    move-object/from16 v12, p11

    .line 1
    new-instance v13, Lcwr;

    move-object v1, v13

    move-object/from16 v2, p16

    move-object v3, p1

    move-object/from16 v4, p9

    move-object/from16 v5, p19

    move-object/from16 v6, p13

    move-object/from16 v7, p15

    move-object/from16 v8, p14

    move-object/from16 v9, p11

    move-object/from16 v10, p12

    move-object/from16 v11, p17

    invoke-direct/range {v1 .. v11}, Lcwr;-><init>(Landroid/content/Context;Lcji;Lcuh;Lmar;Lcqm;Lj$/util/Optional;Lj$/util/Optional;Lj$/util/Optional;Lj$/util/Optional;Ljava/util/concurrent/Executor;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, Lcxb;->t:Ljava/lang/Object;

    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, Lcxb;->h:Ljava/lang/Object;

    const/4 v1, 0x1

    iput-boolean v1, v0, Lcxb;->u:Z

    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    move-result-object v2

    iput-object v2, v0, Lcxb;->o:Lj$/util/Optional;

    const/4 v2, 0x0

    iput v2, v0, Lcxb;->p:I

    iput-object v3, v0, Lcxb;->c:Lcji;

    move-object/from16 v3, p3

    iput-object v3, v0, Lcxb;->b:Lcpc;

    move-object/from16 v3, p4

    iput-object v3, v0, Lcxb;->q:Ldch;

    move-object/from16 v3, p5

    iput-object v3, v0, Lcxb;->r:Lchv;

    move-object/from16 v3, p6

    iput-object v3, v0, Lcxb;->d:Ldzd;

    move-object/from16 v3, p7

    iput-object v3, v0, Lcxb;->e:Lj$/util/Optional;

    move-object/from16 v3, p8

    iput-object v3, v0, Lcxb;->s:Lceg;

    move-object/from16 v3, p9

    iput-object v3, v0, Lcxb;->g:Lcuh;

    move-object/from16 v3, p10

    iput-object v3, v0, Lcxb;->f:Lcrk;

    iput-object v12, v0, Lcxb;->j:Lj$/util/Optional;

    iput-object v13, v0, Lcxb;->A:Lcwr;

    move-object/from16 v3, p18

    iput-object v3, v0, Lcxb;->i:Ljava/util/concurrent/ExecutorService;

    .line 2
    new-instance v3, Lcwo;

    invoke-direct {v3, v1}, Lcwo;-><init>(I)V

    .line 3
    invoke-virtual {v12, v3}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    move-result-object v1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iput v1, v0, Lcxb;->x:I

    .line 4
    new-instance v1, Lcwo;

    const/4 v3, 0x3

    invoke-direct {v1, v3}, Lcwo;-><init>(I)V

    .line 5
    invoke-virtual {v12, v1}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    move-result-object v1

    invoke-virtual {v1, v2}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iput v1, v0, Lcxb;->y:I

    .line 6
    new-instance v1, Lcwo;

    const/4 v3, 0x4

    invoke-direct {v1, v3}, Lcwo;-><init>(I)V

    .line 7
    invoke-virtual {v12, v1}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    move-result-object v1

    invoke-virtual {v1, v2}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iput v1, v0, Lcxb;->z:I

    return-void
.end method

.method public static F()Lcwy;
    .locals 7

    .line 1
    new-instance v0, Ljava/io/PipedInputStream;

    .line 2
    .line 3
    const/16 v1, 0x5000

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/io/PipedInputStream;-><init>(I)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    new-instance v1, Ljava/io/PipedOutputStream;

    .line 9
    .line 10
    invoke-direct {v1, v0}, Ljava/io/PipedOutputStream;-><init>(Ljava/io/PipedInputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    sget-object v2, Lcxb;->a:Llph;

    .line 14
    .line 15
    invoke-virtual {v2}, Llns;->e()Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Llpe;

    .line 20
    .line 21
    const-string v3, "createConnectedPipedInputAndOutputStreams"

    .line 22
    .line 23
    const/16 v4, 0x320

    .line 24
    .line 25
    const-string v5, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl"

    .line 26
    .line 27
    const-string v6, "CaptionsSessionImpl.java"

    .line 28
    .line 29
    invoke-interface {v2, v5, v3, v4, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Llpe;

    .line 34
    .line 35
    const-string v3, "createConnectedPipedInputAndOutputStreams(): Successfully set up pipe"

    .line 36
    .line 37
    invoke-interface {v2, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    new-instance v2, Lcwy;

    .line 41
    .line 42
    invoke-direct {v2, v0, v1}, Lcwy;-><init>(Ljava/io/PipedInputStream;Ljava/io/PipedOutputStream;)V

    .line 43
    .line 44
    .line 45
    return-object v2

    .line 46
    :catch_0
    move-exception v0

    .line 47
    new-instance v1, Lcug;

    .line 48
    .line 49
    const-string v2, "Failed to set up pipe"

    .line 50
    .line 51
    const/16 v3, 0x21

    .line 52
    .line 53
    invoke-direct {v1, v2, v0, v3}, Lcug;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 54
    .line 55
    .line 56
    throw v1
    .line 57
    .line 58
    .line 59
.end method

.method public static L(Lcji;)V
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

.method private final M(Ljava/io/Closeable;Lcxa;ZLjava/lang/String;)Z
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
    iget-object p1, p2, Lcxa;->a:Ljava/lang/Object;

    .line 13
    .line 14
    monitor-enter p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    :try_start_1
    iput-boolean v0, p2, Lcxa;->c:Z

    .line 16
    .line 17
    iget-object v1, p2, Lcxa;->b:Lcwy;

    .line 18
    .line 19
    iget-object v1, v1, Lcwy;->b:Ljava/io/PipedOutputStream;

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
    invoke-static {}, Lcxb;->F()Lcwy;

    .line 27
    .line 28
    .line 29
    move-result-object p3

    .line 30
    iput-object p3, p2, Lcxa;->b:Lcwy;
    :try_end_2
    .catch Lcug; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :catch_1
    move-exception p2

    .line 34
    move-object v7, p2

    .line 35
    :try_start_3
    sget-object p2, Lcxb;->a:Llph;

    .line 36
    .line 37
    invoke-virtual {p2}, Llns;->g()Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const-string v3, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl$RecoverableBufferingConnectedPipedStream"

    .line 42
    .line 43
    const-string v4, "closeStreams"

    .line 44
    .line 45
    const-string v6, "CaptionsSessionImpl.java"

    .line 46
    .line 47
    const-string v2, "closeStreamsAndRecreate(): Failed to create new streams."

    .line 48
    .line 49
    const/16 v5, 0x348

    .line 50
    .line 51
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    :goto_1
    monitor-exit p1

    .line 55
    goto :goto_3

    .line 56
    :catchall_0
    move-exception p2

    .line 57
    monitor-exit p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 58
    :try_start_4
    throw p2
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 59
    :goto_2
    iget-object p0, p0, Lcxb;->g:Lcuh;

    .line 60
    .line 61
    const-string p2, "Failed to disable "

    .line 62
    .line 63
    invoke-virtual {p2, p4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    new-instance p3, Lcug;

    .line 68
    .line 69
    const/16 p4, 0x1f

    .line 70
    .line 71
    invoke-direct {p3, p2, p1, p4}, Lcug;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 72
    .line 73
    .line 74
    invoke-interface {p0, p3}, Lcuh;->b(Lcug;)V

    .line 75
    .line 76
    .line 77
    return v0

    .line 78
    :cond_2
    :goto_3
    const/4 p0, 0x1

    .line 79
    return p0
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

.method private final N()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcxb;->n:Lcuf;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lcww;

    .line 6
    .line 7
    invoke-direct {v1, p0, v0}, Lcww;-><init>(Lcxb;Lcuf;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, Lcwe;

    .line 11
    .line 12
    iget-object p0, v0, Lcwe;->c:Lcwj;

    .line 13
    .line 14
    iget-object p0, p0, Lcwj;->e:Lcwh;

    .line 15
    .line 16
    iget-object p0, p0, Lcwh;->b:Ljava/util/concurrent/atomic/AtomicReference;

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
    new-instance v0, Lcwo;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, v1}, Lcwo;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcxb;->j:Lj$/util/Optional;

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
    iget-boolean v0, p0, Lcxb;->u:Z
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
    sget-object v0, Lcxb;->a:Llph;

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
    const-string v2, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl"

    .line 13
    .line 14
    const-string v3, "enableAsr"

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
    const-string v1, "enableAsr(): Enabling ASR engine..."

    .line 25
    .line 26
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0}, Lcxb;->N()V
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

.method public final G(Z)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcxb;->h:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcxb;->m:Ldze;

    .line 5
    .line 6
    iget-object v2, p0, Lcxb;->l:Lcxa;

    .line 7
    .line 8
    const-string v3, "asr"

    .line 9
    .line 10
    invoke-direct {p0, v1, v2, p1, v3}, Lcxb;->M(Ljava/io/Closeable;Lcxa;ZLjava/lang/String;)Z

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
    iput-object p1, p0, Lcxb;->m:Ldze;

    .line 18
    .line 19
    iget-object p0, p0, Lcxb;->n:Lcuf;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    move-object p1, p0

    .line 24
    check-cast p1, Lcwe;

    .line 25
    .line 26
    iget-object p1, p1, Lcwe;->s:Lj$/util/Optional;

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
    check-cast p1, Lcwe;

    .line 36
    .line 37
    iget-object p1, p1, Lcwe;->s:Lj$/util/Optional;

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
    check-cast p0, Lcwe;

    .line 51
    .line 52
    iput-object p1, p0, Lcwe;->s:Lj$/util/Optional;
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
    sget-object p0, Lcwe;->a:Llph;

    .line 58
    .line 59
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    const-string v3, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl"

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
    const/16 v5, 0x243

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

.method public final H(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcxb;->t:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcxb;->w:Lceh;

    .line 5
    .line 6
    iget-object v2, p0, Lcxb;->v:Lcxa;

    .line 7
    .line 8
    const-string v3, "sound recognition"

    .line 9
    .line 10
    invoke-direct {p0, v1, v2, p1, v3}, Lcxb;->M(Ljava/io/Closeable;Lcxa;ZLjava/lang/String;)Z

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
    iput-object p1, p0, Lcxb;->w:Lceh;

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

.method public final I(Lcuf;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcxb;->t:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcxb;->w:Lceh;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcxb;->B()Z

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
    iget-object v1, p0, Lcxb;->s:Lceg;

    .line 15
    .line 16
    iget-object v2, p0, Lcxb;->v:Lcxa;

    .line 17
    .line 18
    invoke-virtual {v2}, Lcxa;->a()Ljava/io/InputStream;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iget-object v3, p0, Lcxb;->f:Lcrk;

    .line 23
    .line 24
    invoke-interface {v1, v2, p1, v3}, Lceg;->a(Ljava/io/InputStream;Lcef;Lcrk;)Lceh;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lcxb;->w:Lceh;

    .line 29
    .line 30
    iget-object p1, p0, Lcxb;->v:Lcxa;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcxa;->b()V
    :try_end_1
    .catch Lceb; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catch_0
    move-exception p1

    .line 37
    :try_start_2
    iget-object p0, p0, Lcxb;->g:Lcuh;

    .line 38
    .line 39
    new-instance v1, Lcug;

    .line 40
    .line 41
    const-string v2, "Failed to enable sound recognition"

    .line 42
    .line 43
    const/16 v3, 0x15

    .line 44
    .line 45
    invoke-direct {v1, v2, p1, v3}, Lcug;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p0, v1}, Lcuh;->b(Lcug;)V

    .line 49
    .line 50
    .line 51
    :cond_0
    :goto_0
    monitor-exit v0

    .line 52
    return-void

    .line 53
    :catchall_0
    move-exception p0

    .line 54
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 55
    throw p0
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

.method public final declared-synchronized J(ZLjava/util/Locale;Z)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    sget-object v0, Lcxb;->a:Llph;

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
    const-string v4, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl"

    .line 15
    .line 16
    const-string v5, "startRecognitionStreams"

    .line 17
    .line 18
    const/16 v6, 0x10e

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
    new-instance v8, Lcws;

    .line 32
    .line 33
    invoke-direct {v8, v1}, Lcws;-><init>(Lcxb;)V

    .line 34
    .line 35
    .line 36
    iget-object v2, v1, Lcxb;->A:Lcwr;

    .line 37
    .line 38
    iget-object v3, v1, Lcxb;->b:Lcpc;

    .line 39
    .line 40
    invoke-interface {v3}, Lcpc;->J()Z

    .line 41
    .line 42
    .line 43
    move-result v11

    .line 44
    new-instance v3, Lcwe;

    .line 45
    .line 46
    new-instance v9, Lcwj;

    .line 47
    .line 48
    iget-object v6, v2, Lcwr;->b:Lcji;

    .line 49
    .line 50
    iget-object v15, v2, Lcwr;->d:Lmar;

    .line 51
    .line 52
    invoke-direct {v9, v6, v15}, Lcwj;-><init>(Lcji;Lmar;)V

    .line 53
    .line 54
    .line 55
    new-instance v10, Lchy;

    .line 56
    .line 57
    invoke-direct {v10}, Lchy;-><init>()V

    .line 58
    .line 59
    .line 60
    iget-object v12, v2, Lcwr;->e:Lcqm;

    .line 61
    .line 62
    iget-object v13, v2, Lcwr;->f:Lj$/util/Optional;

    .line 63
    .line 64
    iget-object v14, v2, Lcwr;->g:Lj$/util/Optional;

    .line 65
    .line 66
    iget-object v7, v2, Lcwr;->h:Lj$/util/Optional;

    .line 67
    .line 68
    iget-object v5, v2, Lcwr;->a:Landroid/content/Context;

    .line 69
    .line 70
    iget-object v4, v2, Lcwr;->c:Lcuh;

    .line 71
    .line 72
    iget-object v2, v2, Lcwr;->i:Lj$/util/Optional;

    .line 73
    .line 74
    move-object/from16 v16, v4

    .line 75
    .line 76
    move-object v4, v3

    .line 77
    move-object/from16 v17, v7

    .line 78
    .line 79
    move-object/from16 v7, v16

    .line 80
    .line 81
    move-object/from16 v18, v15

    .line 82
    .line 83
    move-object/from16 v15, v17

    .line 84
    .line 85
    move-object/from16 v16, v2

    .line 86
    .line 87
    move-object/from16 v17, v18

    .line 88
    .line 89
    invoke-direct/range {v4 .. v17}, Lcwe;-><init>(Landroid/content/Context;Lcji;Lcuh;Lcue;Lcwj;Lchy;ZLcqm;Lj$/util/Optional;Lj$/util/Optional;Lj$/util/Optional;Lj$/util/Optional;Lmaq;)V

    .line 90
    .line 91
    .line 92
    iput-object v3, v1, Lcxb;->n:Lcuf;

    .line 93
    .line 94
    move-object/from16 v2, p2

    .line 95
    .line 96
    invoke-interface {v3, v2}, Lcuf;->i(Ljava/util/Locale;)V

    .line 97
    .line 98
    .line 99
    iget-object v2, v1, Lcxb;->c:Lcji;

    .line 100
    .line 101
    invoke-interface {v2}, Lcji;->S()Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-eqz v2, :cond_0

    .line 106
    .line 107
    iget-object v2, v1, Lcxb;->j:Lj$/util/Optional;

    .line 108
    .line 109
    new-instance v3, Lcwt;

    .line 110
    .line 111
    invoke-direct {v3}, Lcwt;-><init>()V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2, v3}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 115
    .line 116
    .line 117
    :cond_0
    iget-object v2, v1, Lcxb;->c:Lcji;

    .line 118
    .line 119
    invoke-interface {v2}, Lcji;->T()Z

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    if-eqz v2, :cond_1

    .line 124
    .line 125
    new-instance v2, Lcwz;

    .line 126
    .line 127
    invoke-direct {v2, v1}, Lcwz;-><init>(Lcxb;)V

    .line 128
    .line 129
    .line 130
    iput-object v2, v1, Lcxb;->k:Lclw;

    .line 131
    .line 132
    iget-object v3, v1, Lcxb;->j:Lj$/util/Optional;

    .line 133
    .line 134
    new-instance v4, Lcwu;

    .line 135
    .line 136
    const/4 v5, 0x0

    .line 137
    invoke-direct {v4, v2, v5}, Lcwu;-><init>(Ljava/lang/Object;I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v3, v4}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 141
    .line 142
    .line 143
    :cond_1
    iget-object v2, v1, Lcxb;->n:Lcuf;

    .line 144
    .line 145
    if-eqz v2, :cond_2

    .line 146
    .line 147
    new-instance v3, Lcwv;

    .line 148
    .line 149
    invoke-direct {v3, v1}, Lcwv;-><init>(Lcxb;)V

    .line 150
    .line 151
    .line 152
    move-object v4, v2

    .line 153
    check-cast v4, Lcwe;

    .line 154
    .line 155
    iget-object v4, v4, Lcwe;->c:Lcwj;

    .line 156
    .line 157
    iput-object v3, v4, Lcwj;->d:Lcud;

    .line 158
    .line 159
    new-instance v3, Lcwa;

    .line 160
    .line 161
    const/4 v4, 0x1

    .line 162
    invoke-direct {v3, v4}, Lcwa;-><init>(I)V

    .line 163
    .line 164
    .line 165
    check-cast v2, Lcwe;

    .line 166
    .line 167
    iget-object v2, v2, Lcwe;->d:Lj$/util/Optional;

    .line 168
    .line 169
    invoke-virtual {v2, v3}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 170
    .line 171
    .line 172
    :cond_2
    if-eqz p1, :cond_3

    .line 173
    .line 174
    invoke-direct/range {p0 .. p0}, Lcxb;->N()V

    .line 175
    .line 176
    .line 177
    :cond_3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    check-cast v2, Llpe;

    .line 182
    .line 183
    const-string v3, "CaptionsSessionImpl.java"

    .line 184
    .line 185
    const-string v4, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl"

    .line 186
    .line 187
    const-string v5, "startRecognitionStreams"

    .line 188
    .line 189
    const/16 v6, 0x139

    .line 190
    .line 191
    invoke-interface {v2, v4, v5, v6, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 192
    .line 193
    .line 194
    move-result-object v2

    .line 195
    check-cast v2, Llpe;

    .line 196
    .line 197
    const-string v3, "before enabling sound recognition for the first time"

    .line 198
    .line 199
    invoke-interface {v2, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    iget-object v2, v1, Lcxb;->n:Lcuf;

    .line 203
    .line 204
    if-eqz v2, :cond_4

    .line 205
    .line 206
    invoke-virtual {v1, v2}, Lcxb;->I(Lcuf;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    check-cast v0, Llpe;

    .line 214
    .line 215
    const-string v2, "CaptionsSessionImpl.java"

    .line 216
    .line 217
    const-string v3, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl"

    .line 218
    .line 219
    const-string v4, "startRecognitionStreams"

    .line 220
    .line 221
    const/16 v5, 0x13d

    .line 222
    .line 223
    invoke-interface {v0, v3, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    check-cast v0, Llpe;

    .line 228
    .line 229
    const-string v2, "startRecognitionStreams(): Running Sound Recognition on piped audio"

    .line 230
    .line 231
    invoke-interface {v0, v2}, Llpe;->s(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 232
    .line 233
    .line 234
    monitor-exit p0

    .line 235
    return-void

    .line 236
    :cond_4
    :try_start_1
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    check-cast v0, Llpe;

    .line 241
    .line 242
    const-string v2, "CaptionsSessionImpl.java"

    .line 243
    .line 244
    const-string v3, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl"

    .line 245
    .line 246
    const-string v4, "startRecognitionStreams"

    .line 247
    .line 248
    const/16 v5, 0x13f

    .line 249
    .line 250
    invoke-interface {v0, v3, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    check-cast v0, Llpe;

    .line 255
    .line 256
    const-string v2, "startRecognitionStreams(): Failed to start sound recognition, fuser is not set"

    .line 257
    .line 258
    invoke-interface {v0, v2}, Llpe;->s(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 259
    .line 260
    .line 261
    monitor-exit p0

    .line 262
    return-void

    .line 263
    :catchall_0
    move-exception v0

    .line 264
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 265
    throw v0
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

.method public final K()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcxb;->c:Lcji;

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
    iget-object v0, p0, Lcxb;->r:Lchv;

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
    iget-object v0, p0, Lcxb;->j:Lj$/util/Optional;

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
    iget-object v0, p0, Lcxb;->j:Lj$/util/Optional;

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
    iget-object p0, p0, Lcxb;->b:Lcpc;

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
    iget-object p0, p0, Lcxb;->n:Lcuf;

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
    check-cast p0, Lcwe;

    .line 8
    .line 9
    iget p0, p0, Lcwe;->o:I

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

.method public final synthetic b()I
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

.method public final c()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcxb;->c:Lcji;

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
    iget-boolean v0, p0, Lcxb;->u:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sget-object v0, Lcxb;->a:Llph;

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
    const-string v2, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl"

    .line 17
    .line 18
    const-string v3, "close"

    .line 19
    .line 20
    const/16 v4, 0x147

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
    sget-object v0, Lcxb;->a:Llph;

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
    const-string v3, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl"

    .line 46
    .line 47
    const-string v4, "close"

    .line 48
    .line 49
    const/16 v5, 0x14b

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
    invoke-virtual {p0, v1}, Lcxb;->G(Z)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v1}, Lcxb;->H(Z)V

    .line 67
    .line 68
    .line 69
    iget-object v1, p0, Lcxb;->c:Lcji;

    .line 70
    .line 71
    invoke-interface {v1}, Lcji;->T()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    const/4 v2, 0x1

    .line 76
    if-eqz v1, :cond_1

    .line 77
    .line 78
    iget-object v1, p0, Lcxb;->j:Lj$/util/Optional;

    .line 79
    .line 80
    new-instance v3, Lcwu;

    .line 81
    .line 82
    invoke-direct {v3, p0, v2}, Lcwu;-><init>(Ljava/lang/Object;I)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v3}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 86
    .line 87
    .line 88
    :cond_1
    iget-object v1, p0, Lcxb;->n:Lcuf;

    .line 89
    .line 90
    if-eqz v1, :cond_2

    .line 91
    .line 92
    invoke-interface {v1}, Lcuf;->close()V

    .line 93
    .line 94
    .line 95
    const/4 v1, 0x0

    .line 96
    iput-object v1, p0, Lcxb;->n:Lcuf;

    .line 97
    .line 98
    :cond_2
    iget-object v1, p0, Lcxb;->j:Lj$/util/Optional;

    .line 99
    .line 100
    new-instance v3, Lcwt;

    .line 101
    .line 102
    invoke-direct {v3}, Lcwt;-><init>()V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, v3}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 106
    .line 107
    .line 108
    iget-object v1, p0, Lcxb;->q:Ldch;

    .line 109
    .line 110
    invoke-interface {v1}, Ldch;->b()V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Llpe;

    .line 118
    .line 119
    const-string v1, "CaptionsSessionImpl.java"

    .line 120
    .line 121
    const-string v3, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl"

    .line 122
    .line 123
    const-string v4, "close"

    .line 124
    .line 125
    const/16 v5, 0x161

    .line 126
    .line 127
    invoke-interface {v0, v3, v4, v5, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    check-cast v0, Llpe;

    .line 132
    .line 133
    const-string v1, "close(): Stopped teeing system audio"

    .line 134
    .line 135
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    iput-boolean v2, p0, Lcxb;->u:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 139
    .line 140
    monitor-exit p0

    .line 141
    return-void

    .line 142
    :catchall_0
    move-exception v0

    .line 143
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 144
    throw v0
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

.method public final d()I
    .locals 3

    .line 1
    new-instance v0, Lcwo;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcwo;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v2, p0, Lcxb;->j:Lj$/util/Optional;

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
    iget p0, p0, Lcxb;->z:I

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

.method public final e()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcxb;->n:Lcuf;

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
    check-cast p0, Lcwe;

    .line 8
    .line 9
    iget p0, p0, Lcwe;->n:I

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
    .locals 2

    .line 1
    new-instance v0, Lcwo;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lcwo;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcxb;->j:Lj$/util/Optional;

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
    iget p0, p0, Lcxb;->x:I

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

.method public final g()I
    .locals 2

    .line 1
    new-instance v0, Lcwo;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, Lcwo;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcxb;->j:Lj$/util/Optional;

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
    iget p0, p0, Lcxb;->y:I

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

.method public final synthetic h()I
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

.method public final i()J
    .locals 5

    .line 1
    iget-object p0, p0, Lcxb;->n:Lcuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    check-cast p0, Lcwe;

    .line 7
    .line 8
    iget v0, p0, Lcwe;->p:I

    .line 9
    .line 10
    if-lez v0, :cond_1

    .line 11
    .line 12
    iget-wide v1, p0, Lcwe;->q:J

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
    iget-object p0, p0, Lcxb;->c:Lcji;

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
    iget-object v0, p0, Lcxb;->n:Lcuf;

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
    iget-object p0, p0, Lcxb;->n:Lcuf;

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
    iget-object v0, p0, Lcxb;->n:Lcuf;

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
    iget-object p0, p0, Lcxb;->n:Lcuf;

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
    iget-object v0, p0, Lcxb;->n:Lcuf;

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
    iget-object p0, p0, Lcxb;->n:Lcuf;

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
    iget-object v0, p0, Lcxb;->n:Lcuf;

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
    iget-object p0, p0, Lcxb;->n:Lcuf;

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
    iget-object v0, p0, Lcxb;->n:Lcuf;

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
    iget-object p0, p0, Lcxb;->n:Lcuf;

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
    iget-object v0, p0, Lcxb;->n:Lcuf;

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
    iget-object p0, p0, Lcxb;->n:Lcuf;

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
    iget-object v0, p0, Lcxb;->n:Lcuf;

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
    iget-object p0, p0, Lcxb;->n:Lcuf;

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
    iget-object v0, p0, Lcxb;->n:Lcuf;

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
    iget-object p0, p0, Lcxb;->n:Lcuf;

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
    iget-object p0, p0, Lcxb;->n:Lcuf;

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
    check-cast p0, Lcwe;

    .line 9
    .line 10
    iget-object p0, p0, Lcwe;->l:Ljava/util/HashSet;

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
    sget-object v0, Lcxb;->a:Llph;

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
    const-string v2, "com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsSessionImpl"

    .line 13
    .line 14
    const-string v3, "start"

    .line 15
    .line 16
    const/16 v4, 0xe8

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
    iput-boolean v0, p0, Lcxb;->u:Z

    .line 35
    .line 36
    invoke-static {}, Lcxb;->F()Lcwy;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    new-instance v2, Lcxa;

    .line 41
    .line 42
    const/4 v3, 0x1

    .line 43
    invoke-direct {v2, v1, v3}, Lcxa;-><init>(Lcwy;Z)V

    .line 44
    .line 45
    .line 46
    iput-object v2, p0, Lcxb;->l:Lcxa;

    .line 47
    .line 48
    invoke-static {}, Lcxb;->F()Lcwy;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    new-instance v2, Lcxa;

    .line 53
    .line 54
    invoke-direct {v2, v1, v0}, Lcxa;-><init>(Lcwy;Z)V

    .line 55
    .line 56
    .line 57
    iput-object v2, p0, Lcxb;->v:Lcxa;

    .line 58
    .line 59
    new-instance v0, Llgl;

    .line 60
    .line 61
    invoke-direct {v0}, Llgl;-><init>()V

    .line 62
    .line 63
    .line 64
    iget-object v1, p0, Lcxb;->l:Lcxa;

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Llgl;->h(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    iget-object v1, p0, Lcxb;->v:Lcxa;

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Llgl;->h(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Llgl;->g()Llgq;

    .line 75
    .line 76
    .line 77
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    :try_start_1
    iget-object v1, p0, Lcxb;->q:Ldch;

    .line 79
    .line 80
    new-instance v2, Lcwq;

    .line 81
    .line 82
    invoke-direct {v2, p0, p1, p2, p3}, Lcwq;-><init>(Lcxb;ZLjava/util/Locale;Z)V

    .line 83
    .line 84
    .line 85
    invoke-interface {v1, v0, v2}, Ldch;->a(Llgq;Ldcg;)V
    :try_end_1
    .catch Ldcj; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 86
    .line 87
    .line 88
    monitor-exit p0

    .line 89
    return-void

    .line 90
    :catch_0
    move-exception p1

    .line 91
    :try_start_2
    new-instance p2, Lcug;

    .line 92
    .line 93
    const-string p3, "Failed to start teeing system audio"

    .line 94
    .line 95
    const/16 v0, 0x20

    .line 96
    .line 97
    invoke-direct {p2, p3, p1, v0}, Lcug;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 98
    .line 99
    .line 100
    throw p2

    .line 101
    :catchall_0
    move-exception p1

    .line 102
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 103
    throw p1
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

.method public final synthetic y()Z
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

.method public final z()Z
    .locals 4

    .line 1
    iget-object p0, p0, Lcxb;->n:Lcuf;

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
