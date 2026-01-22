.class public final Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;
.super Lfhd;
.source "PG"


# static fields
.field public static final a:Lfha;

.field public static final b:Llph;

.field public static final c:Ljava/util/Map;


# instance fields
.field public d:Leyu;

.field public e:Lfjk;

.field public f:Ljava/util/Set;

.field public g:Lehd;

.field public h:Lfil;

.field public i:Lhdy;

.field public j:Lhdy;

.field public k:Lhdy;

.field public l:Lokh;

.field public m:Lj$/util/Optional;

.field public n:Lfhq;

.field public o:Lj$/util/Optional;

.field public p:Lj$/util/Optional;

.field public q:Leqg;

.field public r:Lj$/util/Optional;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lfha;

    .line 2
    .line 3
    invoke-direct {v0}, Lfha;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->a:Lfha;

    .line 7
    .line 8
    sget-object v1, Lfli;->a:Llph;

    .line 9
    .line 10
    sput-object v1, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->b:Llph;

    .line 11
    .line 12
    const/4 v1, 0x6

    .line 13
    new-array v1, v1, [Locb;

    .line 14
    .line 15
    const v2, 0x1281aa7d

    .line 16
    .line 17
    .line 18
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    new-instance v3, Lfgz;

    .line 23
    .line 24
    const/4 v4, 0x1

    .line 25
    const/4 v5, 0x0

    .line 26
    invoke-direct {v3, v0, v4, v5}, Lfgz;-><init>(Ljava/lang/Object;I[B)V

    .line 27
    .line 28
    .line 29
    new-instance v6, Locb;

    .line 30
    .line 31
    invoke-direct {v6, v2, v3}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    aput-object v6, v1, v2

    .line 36
    .line 37
    const v3, 0x12d4c4ae

    .line 38
    .line 39
    .line 40
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    new-instance v6, Lfgz;

    .line 45
    .line 46
    invoke-direct {v6, v0, v2}, Lfgz;-><init>(Ljava/lang/Object;I)V

    .line 47
    .line 48
    .line 49
    new-instance v2, Locb;

    .line 50
    .line 51
    invoke-direct {v2, v3, v6}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    aput-object v2, v1, v4

    .line 55
    .line 56
    const v2, 0x183223e2

    .line 57
    .line 58
    .line 59
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    new-instance v3, Lfgz;

    .line 64
    .line 65
    const/4 v4, 0x2

    .line 66
    invoke-direct {v3, v0, v4, v5}, Lfgz;-><init>(Ljava/lang/Object;I[C)V

    .line 67
    .line 68
    .line 69
    new-instance v6, Locb;

    .line 70
    .line 71
    invoke-direct {v6, v2, v3}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    aput-object v6, v1, v4

    .line 75
    .line 76
    const v2, 0x1a4e1735

    .line 77
    .line 78
    .line 79
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    new-instance v3, Lfgz;

    .line 84
    .line 85
    const/4 v4, 0x3

    .line 86
    invoke-direct {v3, v0, v4, v5}, Lfgz;-><init>(Ljava/lang/Object;I[S)V

    .line 87
    .line 88
    .line 89
    new-instance v6, Locb;

    .line 90
    .line 91
    invoke-direct {v6, v2, v3}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    aput-object v6, v1, v4

    .line 95
    .line 96
    const v2, 0x1af755a3

    .line 97
    .line 98
    .line 99
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    new-instance v3, Lfgz;

    .line 104
    .line 105
    const/4 v4, 0x4

    .line 106
    invoke-direct {v3, v0, v4, v5}, Lfgz;-><init>(Ljava/lang/Object;I[I)V

    .line 107
    .line 108
    .line 109
    new-instance v6, Locb;

    .line 110
    .line 111
    invoke-direct {v6, v2, v3}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    aput-object v6, v1, v4

    .line 115
    .line 116
    const v2, 0x1cfb1509

    .line 117
    .line 118
    .line 119
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    new-instance v3, Lfgz;

    .line 124
    .line 125
    const/4 v4, 0x5

    .line 126
    invoke-direct {v3, v0, v4, v5}, Lfgz;-><init>(Ljava/lang/Object;I[Z)V

    .line 127
    .line 128
    .line 129
    new-instance v0, Locb;

    .line 130
    .line 131
    invoke-direct {v0, v2, v3}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    aput-object v0, v1, v4

    .line 135
    .line 136
    invoke-static {v1}, Lobr;->D([Locb;)Ljava/util/Map;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    sput-object v0, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->c:Ljava/util/Map;

    .line 141
    .line 142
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
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lfhd;-><init>()V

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
.end method


# virtual methods
.method public final a()Leqg;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->q:Leqg;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "tracer"

    .line 7
    .line 8
    invoke-static {p0}, Logo;->h(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final d()Leyu;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->d:Leyu;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "eventBuffer"

    .line 7
    .line 8
    invoke-static {p0}, Logo;->h(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final e()Lfil;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->h:Lfil;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "echoSettingRepository"

    .line 7
    .line 8
    invoke-static {p0}, Logo;->h(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final f()Lhdy;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->k:Lhdy;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "avatarConfigReader"

    .line 7
    .line 8
    invoke-static {p0}, Logo;->h(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final g(Loei;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p1, Lfhc;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lfhc;

    .line 7
    .line 8
    iget v1, v0, Lfhc;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lfhc;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lfhc;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lfhc;-><init>(Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;Loei;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lfhc;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Loeq;->a:Loeq;

    .line 28
    .line 29
    iget v2, v0, Lfhc;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v3, :cond_2

    .line 36
    .line 37
    const/4 p0, 0x2

    .line 38
    if-ne v2, p0, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, Lfhc;->e:Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;

    .line 41
    .line 42
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_2

    .line 46
    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    iget-object p0, v0, Lfhc;->a:Ljava/lang/Object;

    .line 56
    .line 57
    iget-object v2, v0, Lfhc;->e:Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;

    .line 58
    .line 59
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->d()Leyu;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-interface {p1}, Leyu;->i()V

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->e:Lfjk;

    .line 74
    .line 75
    if-nez p1, :cond_4

    .line 76
    .line 77
    const-string p1, "sharesheetManager"

    .line 78
    .line 79
    invoke-static {p1}, Logo;->h(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    move-object p1, v4

    .line 83
    :cond_4
    sget-object v2, Lfli;->a:Llph;

    .line 84
    .line 85
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    const-string v5, "cleanStaleSharesheetEvents"

    .line 90
    .line 91
    invoke-interface {v2, v5}, Llpe;->s(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget-object v2, p1, Lfjk;->m:Llxu;

    .line 95
    .line 96
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    const-string v5, "instant(...)"

    .line 101
    .line 102
    invoke-static {v2, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    sget-object v5, Lfjk;->a:Lj$/time/Duration;

    .line 106
    .line 107
    invoke-virtual {v2, v5}, Lj$/time/Instant;->minus(Lj$/time/temporal/TemporalAmount;)Lj$/time/Instant;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    const-string v5, "minus(...)"

    .line 112
    .line 113
    invoke-static {v2, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    iget-object v5, p1, Lfjk;->g:Lokh;

    .line 117
    .line 118
    new-instance v6, Lfjh;

    .line 119
    .line 120
    invoke-direct {v6, p1, v2, v4}, Lfjh;-><init>(Lfjk;Lj$/time/Instant;Loei;)V

    .line 121
    .line 122
    .line 123
    const/4 p1, 0x3

    .line 124
    invoke-static {v5, v4, v4, v6, p1}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 125
    .line 126
    .line 127
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->f:Ljava/util/Set;

    .line 128
    .line 129
    if-nez p1, :cond_5

    .line 130
    .line 131
    const-string p1, "privacyDelegateSet"

    .line 132
    .line 133
    invoke-static {p1}, Logo;->h(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    move-object p1, v4

    .line 137
    :cond_5
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    move-object v2, p0

    .line 142
    move-object p0, p1

    .line 143
    :cond_6
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    if-eqz p1, :cond_7

    .line 148
    .line 149
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    check-cast p1, Lewy;

    .line 154
    .line 155
    iput-object v2, v0, Lfhc;->e:Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;

    .line 156
    .line 157
    iput-object p0, v0, Lfhc;->a:Ljava/lang/Object;

    .line 158
    .line 159
    iput v3, v0, Lfhc;->d:I

    .line 160
    .line 161
    invoke-interface {p1, v0}, Lewy;->i(Loei;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    if-ne p1, v1, :cond_6

    .line 166
    .line 167
    return-object v1

    .line 168
    :cond_7
    invoke-virtual {v2}, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->f()Lhdy;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    invoke-interface {p0}, Lhdy;->f()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    check-cast p0, Lfka;

    .line 177
    .line 178
    iget-boolean p0, p0, Lfka;->b:Z

    .line 179
    .line 180
    if-eqz p0, :cond_9

    .line 181
    .line 182
    invoke-virtual {v2}, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->f()Lhdy;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    invoke-interface {p0}, Lhdy;->f()Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    check-cast p0, Lfka;

    .line 191
    .line 192
    iget-boolean p0, p0, Lfka;->a:Z

    .line 193
    .line 194
    if-eqz p0, :cond_9

    .line 195
    .line 196
    iget-object p0, v2, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->p:Lj$/util/Optional;

    .line 197
    .line 198
    if-nez p0, :cond_8

    .line 199
    .line 200
    const-string p0, "avatarIngressOptional"

    .line 201
    .line 202
    invoke-static {p0}, Logo;->h(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    move-object p0, v4

    .line 206
    :cond_8
    invoke-virtual {p0}, Lj$/util/Optional;->isPresent()Z

    .line 207
    .line 208
    .line 209
    :cond_9
    move-object p0, v2

    .line 210
    :goto_2
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->r:Lj$/util/Optional;

    .line 211
    .line 212
    if-nez p0, :cond_a

    .line 213
    .line 214
    const-string p0, "memorySchedulerOptional"

    .line 215
    .line 216
    invoke-static {p0}, Logo;->h(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    goto :goto_3

    .line 220
    :cond_a
    move-object v4, p0

    .line 221
    :goto_3
    invoke-static {v4}, Logy;->e(Lj$/util/Optional;)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    check-cast p0, Lfan;

    .line 226
    .line 227
    if-eqz p0, :cond_b

    .line 228
    .line 229
    invoke-interface {p0}, Lfan;->a()V

    .line 230
    .line 231
    .line 232
    :cond_b
    sget-object p0, Locn;->a:Locn;

    .line 233
    .line 234
    return-object p0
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
.end method

.method public final onStartJob(Landroid/app/job/JobParameters;)Z
    .locals 3

    .line 1
    const-string v0, "jobParameters"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->b:Llph;

    .line 7
    .line 8
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "EchoJobService onStartJob called"

    .line 13
    .line 14
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->l:Lokh;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    const-string v0, "echoCoroutineScope"

    .line 23
    .line 24
    invoke-static {v0}, Logo;->h(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    move-object v0, v1

    .line 28
    :cond_0
    new-instance v2, Lfhb;

    .line 29
    .line 30
    invoke-direct {v2, p0, p1, v1}, Lfhb;-><init>(Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;Landroid/app/job/JobParameters;Loei;)V

    .line 31
    .line 32
    .line 33
    const/4 p0, 0x3

    .line 34
    invoke-static {v0, v1, v1, v2, p0}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 35
    .line 36
    .line 37
    const/4 p0, 0x1

    .line 38
    return p0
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

.method public final onStopJob(Landroid/app/job/JobParameters;)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
