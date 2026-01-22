.class public final Ljvn;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field private static final a:Llob;

.field private static final b:Lj$/time/Duration;

.field private static final c:Lj$/time/Duration;

.field private static final d:Lj$/time/Duration;


# instance fields
.field private final e:Landroid/content/Context;

.field private final f:Lggp;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceIntentParser"

    .line 2
    .line 3
    invoke-static {v0}, Llob;->m(Ljava/lang/String;)Llob;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Ljvn;->a:Llob;

    .line 8
    .line 9
    const-wide/16 v0, 0x5

    .line 10
    .line 11
    invoke-static {v0, v1}, Lj$/time/Duration;->ofMinutes(J)Lj$/time/Duration;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    sput-object v2, Ljvn;->b:Lj$/time/Duration;

    .line 16
    .line 17
    invoke-static {v0, v1}, Lj$/time/Duration;->ofSeconds(J)Lj$/time/Duration;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Ljvn;->c:Lj$/time/Duration;

    .line 22
    .line 23
    const-wide/16 v0, 0xa

    .line 24
    .line 25
    invoke-static {v0, v1}, Lj$/time/Duration;->ofSeconds(J)Lj$/time/Duration;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Ljvn;->d:Lj$/time/Duration;

    .line 30
    .line 31
    return-void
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

.method public constructor <init>(Landroid/content/Context;Lggp;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljvn;->e:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Ljvn;->f:Lggp;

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

.method private static c(Landroid/content/Intent;)Lj$/time/Duration;
    .locals 5

    .line 1
    const-string v0, "android.speech.extras.SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    int-to-long v0, p0

    .line 9
    invoke-static {v0, v1}, Lj$/time/Duration;->ofMillis(J)Lj$/time/Duration;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object v0, Ljvn;->d:Lj$/time/Duration;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lj$/time/Duration;->compareTo(Lj$/time/Duration;)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-lez v1, :cond_0

    .line 20
    .line 21
    sget-object p0, Ljvn;->a:Llob;

    .line 22
    .line 23
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Llnz;

    .line 28
    .line 29
    const-string v1, "getInputCompleteSilenceLength"

    .line 30
    .line 31
    const/16 v2, 0x16f

    .line 32
    .line 33
    const-string v3, "com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceIntentParser"

    .line 34
    .line 35
    const-string v4, "RecognitionServiceIntentParser.java"

    .line 36
    .line 37
    invoke-interface {p0, v3, v1, v2, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    check-cast p0, Llnz;

    .line 42
    .line 43
    invoke-virtual {v0}, Lj$/time/Duration;->toSeconds()J

    .line 44
    .line 45
    .line 46
    move-result-wide v1

    .line 47
    const-string v3, "EXTRA_SPEECH_INPUT_COMPLETE_SILENCE_LENGTH is too high (max is %d), capped to max seconds"

    .line 48
    .line 49
    invoke-interface {p0, v3, v1, v2}, Llnz;->u(Ljava/lang/String;J)V

    .line 50
    .line 51
    .line 52
    return-object v0

    .line 53
    :cond_0
    return-object p0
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

.method private static d(Landroid/content/Intent;)Lj$/time/Duration;
    .locals 4

    .line 1
    const-string v0, "android.speech.extras.SPEECH_INPUT_MINIMUM_LENGTH_MILLIS"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    int-to-long v0, p0

    .line 9
    invoke-static {v0, v1}, Lj$/time/Duration;->ofMillis(J)Lj$/time/Duration;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object v0, Ljvn;->b:Lj$/time/Duration;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lj$/time/Duration;->compareTo(Lj$/time/Duration;)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-lez v0, :cond_0

    .line 20
    .line 21
    sget-object p0, Ljvn;->a:Llob;

    .line 22
    .line 23
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Llnz;

    .line 28
    .line 29
    const-string v0, "getMinSpeechLength"

    .line 30
    .line 31
    const/16 v1, 0x161

    .line 32
    .line 33
    const-string v2, "com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceIntentParser"

    .line 34
    .line 35
    const-string v3, "RecognitionServiceIntentParser.java"

    .line 36
    .line 37
    invoke-interface {p0, v2, v0, v1, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    check-cast p0, Llnz;

    .line 42
    .line 43
    const-string v0, "EXTRA_SPEECH_INPUT_MINIMUM_LENGTH_MILLIS is too high, ignored"

    .line 44
    .line 45
    invoke-interface {p0, v0}, Llnz;->s(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    sget-object p0, Lj$/time/Duration;->ZERO:Lj$/time/Duration;

    .line 49
    .line 50
    :cond_0
    return-object p0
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

.method private static e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-int/2addr v0, v1

    .line 10
    if-gez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {p0, v0, p1, v2, v1}, Ljava/lang/String;->regionMatches(ILjava/lang/String;II)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    :cond_1
    :goto_0
    return-object p0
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
.method public final a(Landroid/content/Intent;IZ)Ljus;
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    invoke-static/range {p1 .. p1}, Ljtd;->d(Landroid/content/Intent;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual/range {p0 .. p2}, Ljvn;->b(Landroid/content/Intent;I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    sget-object v4, Ljvn;->c:Lj$/time/Duration;

    .line 14
    .line 15
    invoke-virtual {v4}, Lj$/time/Duration;->toMillis()J

    .line 16
    .line 17
    .line 18
    move-result-wide v4

    .line 19
    long-to-int v4, v4

    .line 20
    new-instance v5, Ljus;

    .line 21
    .line 22
    const/4 v6, 0x0

    .line 23
    invoke-direct {v5, v6}, Ljus;-><init>([B)V

    .line 24
    .line 25
    .line 26
    const/4 v7, 0x1

    .line 27
    invoke-virtual {v5, v7}, Ljus;->n(I)V

    .line 28
    .line 29
    .line 30
    const-string v8, ""

    .line 31
    .line 32
    invoke-virtual {v5, v8}, Ljus;->m(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sget v9, Llgq;->d:I

    .line 36
    .line 37
    sget-object v9, Llmc;->a:Llgq;

    .line 38
    .line 39
    invoke-virtual {v5, v9}, Ljus;->b(Llgq;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v5, v8}, Ljus;->z(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v5, v8}, Ljus;->s(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    iput v7, v5, Ljus;->m:I

    .line 49
    .line 50
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 51
    .line 52
    .line 53
    move-result-object v9

    .line 54
    if-eqz v9, :cond_53

    .line 55
    .line 56
    iput-object v9, v5, Ljus;->a:Lj$/util/Optional;

    .line 57
    .line 58
    sget-object v9, Lmxu;->a:Lmxu;

    .line 59
    .line 60
    invoke-virtual {v5, v9}, Ljus;->c(Lmxu;)V

    .line 61
    .line 62
    .line 63
    const/4 v9, 0x3

    .line 64
    iput v9, v5, Ljus;->n:I

    .line 65
    .line 66
    const/4 v10, 0x0

    .line 67
    invoke-virtual {v5, v10}, Ljus;->t(Z)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v5, v10}, Ljus;->j(Z)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v5, v10}, Ljus;->o(I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v5, v10}, Ljus;->y(I)V

    .line 77
    .line 78
    .line 79
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 80
    .line 81
    .line 82
    move-result-object v11

    .line 83
    invoke-virtual {v5, v11}, Ljus;->d(Lj$/util/Optional;)V

    .line 84
    .line 85
    .line 86
    iget-short v11, v5, Ljus;->l:S

    .line 87
    .line 88
    or-int/lit8 v11, v11, 0x20

    .line 89
    .line 90
    int-to-short v11, v11

    .line 91
    iput-short v11, v5, Ljus;->l:S

    .line 92
    .line 93
    invoke-virtual {v5, v10}, Ljus;->p(Z)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v5, v10}, Ljus;->v(Z)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v5, v7}, Ljus;->u(Z)V

    .line 100
    .line 101
    .line 102
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 103
    .line 104
    .line 105
    move-result-object v11

    .line 106
    invoke-virtual {v5, v11}, Ljus;->h(Lj$/util/Optional;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v5, v10}, Ljus;->k(Z)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v5, v10}, Ljus;->r(Z)V

    .line 113
    .line 114
    .line 115
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 116
    .line 117
    .line 118
    move-result-object v11

    .line 119
    invoke-virtual {v5, v11}, Ljus;->f(Lj$/util/Optional;)V

    .line 120
    .line 121
    .line 122
    iput-object v8, v5, Ljus;->d:Ljava/lang/String;

    .line 123
    .line 124
    sget-object v11, Llmc;->a:Llgq;

    .line 125
    .line 126
    invoke-virtual {v5, v11}, Ljus;->e(Llgq;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v5, v10}, Ljus;->g(Z)V

    .line 130
    .line 131
    .line 132
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 133
    .line 134
    .line 135
    move-result-object v11

    .line 136
    invoke-virtual {v5, v11}, Ljus;->l(Lj$/util/Optional;)V

    .line 137
    .line 138
    .line 139
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 140
    .line 141
    .line 142
    move-result-object v11

    .line 143
    invoke-virtual {v5, v11}, Ljus;->q(Lj$/util/Optional;)V

    .line 144
    .line 145
    .line 146
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 147
    .line 148
    .line 149
    move-result-object v11

    .line 150
    if-eqz v11, :cond_52

    .line 151
    .line 152
    iput-object v11, v5, Ljus;->e:Lj$/util/Optional;

    .line 153
    .line 154
    invoke-virtual {v5, v10}, Ljus;->x(Z)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v5, v10}, Ljus;->w(Z)V

    .line 158
    .line 159
    .line 160
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 161
    .line 162
    .line 163
    move-result-object v11

    .line 164
    if-eqz v11, :cond_51

    .line 165
    .line 166
    iput-object v11, v5, Ljus;->f:Lj$/util/Optional;

    .line 167
    .line 168
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 169
    .line 170
    .line 171
    move-result-object v11

    .line 172
    if-eqz v11, :cond_50

    .line 173
    .line 174
    iput-object v11, v5, Ljus;->h:Lj$/util/Optional;

    .line 175
    .line 176
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 177
    .line 178
    .line 179
    move-result-object v11

    .line 180
    if-eqz v11, :cond_4f

    .line 181
    .line 182
    iput-object v11, v5, Ljus;->g:Lj$/util/Optional;

    .line 183
    .line 184
    sget-object v11, Llmc;->a:Llgq;

    .line 185
    .line 186
    if-eqz v11, :cond_4e

    .line 187
    .line 188
    iput-object v11, v5, Ljus;->i:Llgq;

    .line 189
    .line 190
    invoke-virtual {v5, v10}, Ljus;->i(Z)V

    .line 191
    .line 192
    .line 193
    iput-object v8, v5, Ljus;->j:Ljava/lang/String;

    .line 194
    .line 195
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 196
    .line 197
    .line 198
    move-result-object v11

    .line 199
    if-eqz v11, :cond_4d

    .line 200
    .line 201
    iput-object v11, v5, Ljus;->k:Lj$/util/Optional;

    .line 202
    .line 203
    iget-short v11, v5, Ljus;->l:S

    .line 204
    .line 205
    or-int/lit16 v11, v11, 0x4000

    .line 206
    .line 207
    int-to-short v11, v11

    .line 208
    iput-short v11, v5, Ljus;->l:S

    .line 209
    .line 210
    const-string v11, "android.speech.extra.MAX_RESULTS"

    .line 211
    .line 212
    invoke-virtual {v2, v11, v7}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 213
    .line 214
    .line 215
    move-result v11

    .line 216
    const-string v12, "com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil"

    .line 217
    .line 218
    const-string v13, "IntentParsingUtil.java"

    .line 219
    .line 220
    if-gtz v11, :cond_0

    .line 221
    .line 222
    sget-object v14, Ljtd;->a:Llob;

    .line 223
    .line 224
    invoke-virtual {v14}, Llns;->g()Lloq;

    .line 225
    .line 226
    .line 227
    move-result-object v14

    .line 228
    check-cast v14, Llnz;

    .line 229
    .line 230
    const-string v15, "getRequestedMaxResultsOrOne"

    .line 231
    .line 232
    const/16 v6, 0xf1

    .line 233
    .line 234
    invoke-interface {v14, v12, v15, v6, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 235
    .line 236
    .line 237
    move-result-object v6

    .line 238
    check-cast v6, Llnz;

    .line 239
    .line 240
    const-string v14, "Unsupported EXTRA_MAX_RESULTS %d"

    .line 241
    .line 242
    invoke-interface {v6, v14, v11}, Llnz;->t(Ljava/lang/String;I)V

    .line 243
    .line 244
    .line 245
    move v11, v7

    .line 246
    :cond_0
    invoke-virtual {v5, v11}, Ljus;->n(I)V

    .line 247
    .line 248
    .line 249
    iget-object v6, v1, Ljvn;->f:Lggp;

    .line 250
    .line 251
    iget-object v6, v6, Lggp;->a:Ljava/lang/Object;

    .line 252
    .line 253
    invoke-interface {v6}, Lhdy;->f()Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v6

    .line 257
    check-cast v6, Lgit;

    .line 258
    .line 259
    const-string v6, "android.speech.extra.LANGUAGE"

    .line 260
    .line 261
    invoke-virtual {v2, v6}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v6

    .line 265
    if-nez v6, :cond_1

    .line 266
    .line 267
    move-object v6, v8

    .line 268
    :cond_1
    sget-object v11, Ljtd;->a:Llob;

    .line 269
    .line 270
    invoke-virtual {v11}, Llns;->f()Lloq;

    .line 271
    .line 272
    .line 273
    move-result-object v11

    .line 274
    check-cast v11, Llnz;

    .line 275
    .line 276
    const/16 v14, 0x88

    .line 277
    .line 278
    const-string v15, "getRequestedLanguageOrSystemDefault"

    .line 279
    .line 280
    invoke-interface {v11, v12, v15, v14, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 281
    .line 282
    .line 283
    move-result-object v11

    .line 284
    check-cast v11, Llnz;

    .line 285
    .line 286
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 287
    .line 288
    .line 289
    move-result-object v14

    .line 290
    const-string v7, "enableLocaleValidation: %s"

    .line 291
    .line 292
    invoke-interface {v11, v7, v14}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 293
    .line 294
    .line 295
    invoke-static {v6}, Lhgz;->ay(Ljava/lang/String;)Z

    .line 296
    .line 297
    .line 298
    move-result v7

    .line 299
    if-eqz v7, :cond_2

    .line 300
    .line 301
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 302
    .line 303
    .line 304
    move-result-object v6

    .line 305
    invoke-virtual {v6}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v6

    .line 309
    sget-object v7, Ljtd;->a:Llob;

    .line 310
    .line 311
    invoke-virtual {v7}, Llns;->f()Lloq;

    .line 312
    .line 313
    .line 314
    move-result-object v7

    .line 315
    check-cast v7, Llnz;

    .line 316
    .line 317
    const/16 v11, 0x96

    .line 318
    .line 319
    invoke-interface {v7, v12, v15, v11, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 320
    .line 321
    .line 322
    move-result-object v7

    .line 323
    check-cast v7, Llnz;

    .line 324
    .line 325
    const-string v11, "Using Locale.getDefault() for recognition: %s"

    .line 326
    .line 327
    invoke-interface {v7, v11, v6}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 328
    .line 329
    .line 330
    goto :goto_0

    .line 331
    :cond_2
    sget-object v7, Ljtd;->a:Llob;

    .line 332
    .line 333
    invoke-virtual {v7}, Llns;->f()Lloq;

    .line 334
    .line 335
    .line 336
    move-result-object v7

    .line 337
    check-cast v7, Llnz;

    .line 338
    .line 339
    const/16 v11, 0x99

    .line 340
    .line 341
    invoke-interface {v7, v12, v15, v11, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 342
    .line 343
    .line 344
    move-result-object v7

    .line 345
    check-cast v7, Llnz;

    .line 346
    .line 347
    const-string v11, "Using language specified in RecognizerIntent: %s"

    .line 348
    .line 349
    invoke-interface {v7, v11, v6}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 350
    .line 351
    .line 352
    :goto_0
    invoke-virtual {v5, v6}, Ljus;->m(Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    invoke-virtual {v5, v3}, Ljus;->z(Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v5, v3}, Ljus;->s(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    iput v9, v5, Ljus;->m:I

    .line 362
    .line 363
    const/4 v6, 0x2

    .line 364
    if-eqz v0, :cond_3

    .line 365
    .line 366
    move v7, v6

    .line 367
    goto :goto_1

    .line 368
    :cond_3
    move v7, v9

    .line 369
    :goto_1
    iput v7, v5, Ljus;->n:I

    .line 370
    .line 371
    invoke-virtual {v5, v0}, Ljus;->t(Z)V

    .line 372
    .line 373
    .line 374
    invoke-virtual {v5, v4}, Ljus;->y(I)V

    .line 375
    .line 376
    .line 377
    const-string v0, "android.speech.extra.PARTIAL_RESULTS"

    .line 378
    .line 379
    invoke-virtual {v2, v0, v10}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 380
    .line 381
    .line 382
    move-result v0

    .line 383
    invoke-virtual {v5, v0}, Ljus;->j(Z)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v5, v10}, Ljus;->v(Z)V

    .line 387
    .line 388
    .line 389
    sget v0, Lus;->a:I

    .line 390
    .line 391
    const-string v0, "android.speech.extra.MASK_OFFENSIVE_WORDS"

    .line 392
    .line 393
    invoke-virtual {v2, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 394
    .line 395
    .line 396
    move-result v4

    .line 397
    if-eqz v4, :cond_4

    .line 398
    .line 399
    const/4 v4, 0x1

    .line 400
    invoke-virtual {v2, v0, v4}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 401
    .line 402
    .line 403
    move-result v0

    .line 404
    goto :goto_2

    .line 405
    :cond_4
    const/4 v4, 0x1

    .line 406
    const-string v0, "com.google.recognition.extra.MASK_OFFENSIVE_WORDS"

    .line 407
    .line 408
    invoke-virtual {v2, v0, v4}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 409
    .line 410
    .line 411
    move-result v0

    .line 412
    :goto_2
    invoke-virtual {v5, v0}, Ljus;->u(Z)V

    .line 413
    .line 414
    .line 415
    invoke-virtual {v5, v10}, Ljus;->r(Z)V

    .line 416
    .line 417
    .line 418
    const-string v0, "android.speech.extra.BIASING_STRINGS"

    .line 419
    .line 420
    invoke-virtual {v2, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 421
    .line 422
    .line 423
    move-result v4

    .line 424
    if-nez v4, :cond_5

    .line 425
    .line 426
    sget-object v0, Llmc;->a:Llgq;

    .line 427
    .line 428
    goto :goto_4

    .line 429
    :cond_5
    invoke-virtual {v2, v0}, Landroid/content/Intent;->getStringArrayListExtra(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 430
    .line 431
    .line 432
    move-result-object v0

    .line 433
    if-eqz v0, :cond_7

    .line 434
    .line 435
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 436
    .line 437
    .line 438
    move-result v4

    .line 439
    if-eqz v4, :cond_6

    .line 440
    .line 441
    goto :goto_3

    .line 442
    :cond_6
    invoke-static {v0}, Llgq;->j(Ljava/util/Collection;)Llgq;

    .line 443
    .line 444
    .line 445
    move-result-object v0

    .line 446
    goto :goto_4

    .line 447
    :cond_7
    :goto_3
    sget-object v0, Ljtd;->a:Llob;

    .line 448
    .line 449
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 450
    .line 451
    .line 452
    move-result-object v0

    .line 453
    check-cast v0, Llnz;

    .line 454
    .line 455
    const-string v4, "getBiasingStrings"

    .line 456
    .line 457
    const/16 v7, 0x209

    .line 458
    .line 459
    invoke-interface {v0, v12, v4, v7, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 460
    .line 461
    .line 462
    move-result-object v0

    .line 463
    check-cast v0, Llnz;

    .line 464
    .line 465
    const-string v4, "No valid strings passed to EXTRA_BIASING_STRINGS; ignoring it"

    .line 466
    .line 467
    invoke-interface {v0, v4}, Llnz;->s(Ljava/lang/String;)V

    .line 468
    .line 469
    .line 470
    sget-object v0, Llmc;->a:Llgq;

    .line 471
    .line 472
    :goto_4
    invoke-virtual {v5, v0}, Ljus;->e(Llgq;)V

    .line 473
    .line 474
    .line 475
    const-string v0, "android.speech.extra.ENABLE_BIASING_DEVICE_CONTEXT"

    .line 476
    .line 477
    invoke-virtual {v2, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 478
    .line 479
    .line 480
    move-result v4

    .line 481
    if-nez v4, :cond_8

    .line 482
    .line 483
    :goto_5
    move v0, v10

    .line 484
    goto :goto_6

    .line 485
    :cond_8
    invoke-static/range {p1 .. p1}, Ljtd;->d(Landroid/content/Intent;)Z

    .line 486
    .line 487
    .line 488
    move-result v4

    .line 489
    if-nez v4, :cond_9

    .line 490
    .line 491
    sget-object v0, Ljtd;->a:Llob;

    .line 492
    .line 493
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 494
    .line 495
    .line 496
    move-result-object v0

    .line 497
    check-cast v0, Llnz;

    .line 498
    .line 499
    const-string v4, "getEnableBiasingDeviceContext"

    .line 500
    .line 501
    const/16 v7, 0x215

    .line 502
    .line 503
    invoke-interface {v0, v12, v4, v7, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 504
    .line 505
    .line 506
    move-result-object v0

    .line 507
    check-cast v0, Llnz;

    .line 508
    .line 509
    const-string v4, "EXTRA_ENABLE_BIASING_DEVICE_CONTEXT can\'t be used when EXTRA_PREFER_OFFLINE is false"

    .line 510
    .line 511
    invoke-interface {v0, v4}, Llnz;->s(Ljava/lang/String;)V

    .line 512
    .line 513
    .line 514
    goto :goto_5

    .line 515
    :cond_9
    invoke-virtual {v2, v0, v10}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 516
    .line 517
    .line 518
    move-result v0

    .line 519
    :goto_6
    invoke-virtual {v5, v0}, Ljus;->g(Z)V

    .line 520
    .line 521
    .line 522
    const-string v0, "android.speech.extra.REQUEST_WORD_TIMING"

    .line 523
    .line 524
    invoke-virtual {v2, v0, v10}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 525
    .line 526
    .line 527
    move-result v0

    .line 528
    invoke-static/range {p1 .. p1}, Ljtd;->d(Landroid/content/Intent;)Z

    .line 529
    .line 530
    .line 531
    move-result v4

    .line 532
    if-nez v4, :cond_a

    .line 533
    .line 534
    if-eqz v0, :cond_a

    .line 535
    .line 536
    sget-object v0, Ljtd;->a:Llob;

    .line 537
    .line 538
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 539
    .line 540
    .line 541
    move-result-object v0

    .line 542
    check-cast v0, Llnz;

    .line 543
    .line 544
    const-string v4, "getRequestWordTiming"

    .line 545
    .line 546
    const/16 v7, 0x25d

    .line 547
    .line 548
    invoke-interface {v0, v12, v4, v7, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 549
    .line 550
    .line 551
    move-result-object v0

    .line 552
    check-cast v0, Llnz;

    .line 553
    .line 554
    const-string v4, "Word timing is not supported when EXTRA_PREFER_OFFLINE is false"

    .line 555
    .line 556
    invoke-interface {v0, v4}, Llnz;->s(Ljava/lang/String;)V

    .line 557
    .line 558
    .line 559
    move v0, v10

    .line 560
    :cond_a
    invoke-virtual {v5, v0}, Ljus;->x(Z)V

    .line 561
    .line 562
    .line 563
    const-string v0, "android.speech.extra.REQUEST_WORD_CONFIDENCE"

    .line 564
    .line 565
    invoke-virtual {v2, v0, v10}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 566
    .line 567
    .line 568
    move-result v0

    .line 569
    invoke-static/range {p1 .. p1}, Ljtd;->d(Landroid/content/Intent;)Z

    .line 570
    .line 571
    .line 572
    move-result v4

    .line 573
    if-nez v4, :cond_b

    .line 574
    .line 575
    if-eqz v0, :cond_b

    .line 576
    .line 577
    sget-object v0, Ljtd;->a:Llob;

    .line 578
    .line 579
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 580
    .line 581
    .line 582
    move-result-object v0

    .line 583
    check-cast v0, Llnz;

    .line 584
    .line 585
    const-string v4, "getRequestWordConfidence"

    .line 586
    .line 587
    const/16 v7, 0x26b

    .line 588
    .line 589
    invoke-interface {v0, v12, v4, v7, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 590
    .line 591
    .line 592
    move-result-object v0

    .line 593
    check-cast v0, Llnz;

    .line 594
    .line 595
    const-string v4, "Word confidence is not supported when EXTRA_PREFER_OFFLINE is false"

    .line 596
    .line 597
    invoke-interface {v0, v4}, Llnz;->s(Ljava/lang/String;)V

    .line 598
    .line 599
    .line 600
    move v0, v10

    .line 601
    :cond_b
    invoke-virtual {v5, v0}, Ljus;->w(Z)V

    .line 602
    .line 603
    .line 604
    const-string v0, "android.speech.extra.ENABLE_FORMATTING"

    .line 605
    .line 606
    invoke-virtual {v2, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 607
    .line 608
    .line 609
    move-result v4

    .line 610
    const-string v7, "getFormattingOptimization"

    .line 611
    .line 612
    if-eqz v4, :cond_11

    .line 613
    .line 614
    invoke-virtual {v2, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 615
    .line 616
    .line 617
    move-result-object v0

    .line 618
    if-eqz v0, :cond_12

    .line 619
    .line 620
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 621
    .line 622
    .line 623
    move-result v4

    .line 624
    const v14, -0x2c6b302

    .line 625
    .line 626
    .line 627
    if-eq v4, v14, :cond_d

    .line 628
    .line 629
    const v14, 0x26d0c0ff

    .line 630
    .line 631
    .line 632
    if-eq v4, v14, :cond_c

    .line 633
    .line 634
    goto :goto_7

    .line 635
    :cond_c
    const-string v4, "quality"

    .line 636
    .line 637
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 638
    .line 639
    .line 640
    move-result v0

    .line 641
    if-eqz v0, :cond_e

    .line 642
    .line 643
    move v0, v10

    .line 644
    goto :goto_8

    .line 645
    :cond_d
    const-string v4, "latency"

    .line 646
    .line 647
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 648
    .line 649
    .line 650
    move-result v0

    .line 651
    if-eqz v0, :cond_e

    .line 652
    .line 653
    const/4 v0, 0x1

    .line 654
    goto :goto_8

    .line 655
    :cond_e
    :goto_7
    const/4 v0, -0x1

    .line 656
    :goto_8
    if-eqz v0, :cond_10

    .line 657
    .line 658
    const/4 v4, 0x1

    .line 659
    if-eq v0, v4, :cond_f

    .line 660
    .line 661
    sget-object v0, Ljtd;->a:Llob;

    .line 662
    .line 663
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 664
    .line 665
    .line 666
    move-result-object v0

    .line 667
    check-cast v0, Llnz;

    .line 668
    .line 669
    const/16 v4, 0x1ca

    .line 670
    .line 671
    invoke-interface {v0, v12, v7, v4, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 672
    .line 673
    .line 674
    move-result-object v0

    .line 675
    check-cast v0, Llnz;

    .line 676
    .line 677
    const-string v4, "Wrong value passed to EXTRA_ENABLE_FORMATTING; ignoring it"

    .line 678
    .line 679
    invoke-interface {v0, v4}, Llnz;->s(Ljava/lang/String;)V

    .line 680
    .line 681
    .line 682
    goto :goto_9

    .line 683
    :cond_f
    sget-object v0, Lmyy;->b:Lmyy;

    .line 684
    .line 685
    goto :goto_a

    .line 686
    :cond_10
    sget-object v0, Lmyy;->a:Lmyy;

    .line 687
    .line 688
    goto :goto_a

    .line 689
    :cond_11
    const-string v0, "com.google.recognition.extra.ENABLE_TEXT_FORMATTING"

    .line 690
    .line 691
    invoke-virtual {v2, v0, v10}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 692
    .line 693
    .line 694
    move-result v0

    .line 695
    if-eqz v0, :cond_12

    .line 696
    .line 697
    sget-object v0, Lmyy;->a:Lmyy;

    .line 698
    .line 699
    goto :goto_a

    .line 700
    :cond_12
    :goto_9
    const/4 v0, 0x0

    .line 701
    :goto_a
    invoke-static/range {p1 .. p1}, Ljtd;->d(Landroid/content/Intent;)Z

    .line 702
    .line 703
    .line 704
    move-result v4

    .line 705
    if-nez v4, :cond_13

    .line 706
    .line 707
    if-eqz v0, :cond_13

    .line 708
    .line 709
    sget-object v0, Ljtd;->a:Llob;

    .line 710
    .line 711
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 712
    .line 713
    .line 714
    move-result-object v0

    .line 715
    check-cast v0, Llnz;

    .line 716
    .line 717
    const/16 v4, 0x1d7

    .line 718
    .line 719
    invoke-interface {v0, v12, v7, v4, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 720
    .line 721
    .line 722
    move-result-object v0

    .line 723
    check-cast v0, Llnz;

    .line 724
    .line 725
    const-string v4, "EXTRA_ENABLE_FORMATTING can\'t be used when EXTRA_PREFER_OFFLINE is false"

    .line 726
    .line 727
    invoke-interface {v0, v4}, Llnz;->s(Ljava/lang/String;)V

    .line 728
    .line 729
    .line 730
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 731
    .line 732
    .line 733
    move-result-object v0

    .line 734
    goto :goto_b

    .line 735
    :cond_13
    invoke-static {v0}, Lj$/util/Optional;->ofNullable(Ljava/lang/Object;)Lj$/util/Optional;

    .line 736
    .line 737
    .line 738
    move-result-object v0

    .line 739
    :goto_b
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 740
    .line 741
    .line 742
    move-result v4

    .line 743
    if-eqz v4, :cond_14

    .line 744
    .line 745
    invoke-virtual {v5, v0}, Ljus;->h(Lj$/util/Optional;)V

    .line 746
    .line 747
    .line 748
    const-string v0, "android.speech.extra.HIDE_PARTIAL_TRAILING_PUNCTUATION"

    .line 749
    .line 750
    invoke-virtual {v2, v0, v10}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 751
    .line 752
    .line 753
    move-result v0

    .line 754
    invoke-virtual {v5, v0}, Ljus;->k(Z)V

    .line 755
    .line 756
    .line 757
    :cond_14
    const-string v4, "android.speech.extra.AUDIO_SOURCE"

    .line 758
    .line 759
    invoke-virtual {v2, v4}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 760
    .line 761
    .line 762
    move-result v0

    .line 763
    if-eqz v0, :cond_1a

    .line 764
    .line 765
    invoke-static {}, Ljsx;->a()Ljsw;

    .line 766
    .line 767
    .line 768
    move-result-object v0

    .line 769
    invoke-virtual {v2, v4}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 770
    .line 771
    .line 772
    move-result-object v7

    .line 773
    instance-of v14, v7, Landroid/os/ParcelFileDescriptor;

    .line 774
    .line 775
    const-string v15, "getPublicAudioSourceParams"

    .line 776
    .line 777
    if-nez v14, :cond_15

    .line 778
    .line 779
    sget-object v0, Ljtd;->a:Llob;

    .line 780
    .line 781
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 782
    .line 783
    .line 784
    move-result-object v0

    .line 785
    check-cast v0, Llnz;

    .line 786
    .line 787
    const/16 v7, 0x144

    .line 788
    .line 789
    invoke-interface {v0, v12, v15, v7, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 790
    .line 791
    .line 792
    move-result-object v0

    .line 793
    check-cast v0, Llnz;

    .line 794
    .line 795
    const-string v7, "No valid audio source passed to EXTRA_AUDIO_SOURCE; ignoring audio source"

    .line 796
    .line 797
    invoke-interface {v0, v7}, Llnz;->s(Ljava/lang/String;)V

    .line 798
    .line 799
    .line 800
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 801
    .line 802
    .line 803
    move-result-object v0

    .line 804
    goto/16 :goto_f

    .line 805
    .line 806
    :cond_15
    check-cast v7, Landroid/os/ParcelFileDescriptor;

    .line 807
    .line 808
    :try_start_0
    invoke-virtual {v7}, Landroid/os/ParcelFileDescriptor;->dup()Landroid/os/ParcelFileDescriptor;

    .line 809
    .line 810
    .line 811
    move-result-object v7

    .line 812
    invoke-static {v7}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 813
    .line 814
    .line 815
    move-result-object v7

    .line 816
    invoke-virtual {v0, v7}, Ljsw;->e(Lj$/util/Optional;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 817
    .line 818
    .line 819
    const-string v7, "android.speech.extra.AUDIO_SOURCE_CHANNEL_COUNT"

    .line 820
    .line 821
    const/4 v14, 0x1

    .line 822
    invoke-virtual {v2, v7, v14}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 823
    .line 824
    .line 825
    move-result v7

    .line 826
    if-lez v7, :cond_19

    .line 827
    .line 828
    if-le v7, v6, :cond_16

    .line 829
    .line 830
    goto :goto_c

    .line 831
    :cond_16
    invoke-virtual {v0, v7}, Ljsw;->c(I)V

    .line 832
    .line 833
    .line 834
    const-string v7, "android.speech.extra.AUDIO_SOURCE_ENCODING"

    .line 835
    .line 836
    invoke-virtual {v2, v7, v6}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 837
    .line 838
    .line 839
    move-result v7

    .line 840
    if-gtz v7, :cond_17

    .line 841
    .line 842
    sget-object v0, Ljtd;->a:Llob;

    .line 843
    .line 844
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 845
    .line 846
    .line 847
    move-result-object v0

    .line 848
    check-cast v0, Llnz;

    .line 849
    .line 850
    const/16 v7, 0x164

    .line 851
    .line 852
    invoke-interface {v0, v12, v15, v7, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 853
    .line 854
    .line 855
    move-result-object v0

    .line 856
    check-cast v0, Llnz;

    .line 857
    .line 858
    const-string v7, "Invalid value passed to EXTRA_AUDIO_SOURCE_ENCODING; value must come from AudioFormat; ignoring audio source"

    .line 859
    .line 860
    invoke-interface {v0, v7}, Llnz;->s(Ljava/lang/String;)V

    .line 861
    .line 862
    .line 863
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 864
    .line 865
    .line 866
    move-result-object v0

    .line 867
    goto/16 :goto_f

    .line 868
    .line 869
    :cond_17
    invoke-virtual {v0, v7}, Ljsw;->d(I)V

    .line 870
    .line 871
    .line 872
    const-string v7, "android.speech.extra.AUDIO_SOURCE_SAMPLING_RATE"

    .line 873
    .line 874
    const/16 v14, 0x3e80

    .line 875
    .line 876
    invoke-virtual {v2, v7, v14}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 877
    .line 878
    .line 879
    move-result v7

    .line 880
    if-gtz v7, :cond_18

    .line 881
    .line 882
    sget-object v0, Ljtd;->a:Llob;

    .line 883
    .line 884
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 885
    .line 886
    .line 887
    move-result-object v0

    .line 888
    check-cast v0, Llnz;

    .line 889
    .line 890
    const/16 v7, 0x170

    .line 891
    .line 892
    invoke-interface {v0, v12, v15, v7, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 893
    .line 894
    .line 895
    move-result-object v0

    .line 896
    check-cast v0, Llnz;

    .line 897
    .line 898
    const-string v7, "Invalid value passed to EXTRA_AUDIO_SOURCE_SAMPLING_RATE; ignoring audio source"

    .line 899
    .line 900
    invoke-interface {v0, v7}, Llnz;->s(Ljava/lang/String;)V

    .line 901
    .line 902
    .line 903
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 904
    .line 905
    .line 906
    move-result-object v0

    .line 907
    goto/16 :goto_f

    .line 908
    .line 909
    :cond_18
    invoke-virtual {v0, v7}, Ljsw;->g(I)V

    .line 910
    .line 911
    .line 912
    const-string v7, "com.google.recognition.extra.EXTRA_AUDIO_SOURCE_NON_MIC"

    .line 913
    .line 914
    invoke-virtual {v2, v7, v10}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 915
    .line 916
    .line 917
    move-result v7

    .line 918
    const/4 v14, 0x1

    .line 919
    xor-int/2addr v7, v14

    .line 920
    invoke-virtual {v0, v7}, Ljsw;->f(Z)V

    .line 921
    .line 922
    .line 923
    invoke-virtual {v0}, Ljsw;->a()Ljsx;

    .line 924
    .line 925
    .line 926
    move-result-object v0

    .line 927
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 928
    .line 929
    .line 930
    move-result-object v0

    .line 931
    goto/16 :goto_f

    .line 932
    .line 933
    :cond_19
    :goto_c
    sget-object v0, Ljtd;->a:Llob;

    .line 934
    .line 935
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 936
    .line 937
    .line 938
    move-result-object v0

    .line 939
    check-cast v0, Llnz;

    .line 940
    .line 941
    const/16 v14, 0x157

    .line 942
    .line 943
    invoke-interface {v0, v12, v15, v14, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 944
    .line 945
    .line 946
    move-result-object v0

    .line 947
    check-cast v0, Llnz;

    .line 948
    .line 949
    const-string v14, "EXTRA_AUDIO_SOURCE_CHANNEL_COUNT must be 1 or 2; passed value is %d; ignoring audio source"

    .line 950
    .line 951
    invoke-interface {v0, v14, v7}, Llnz;->t(Ljava/lang/String;I)V

    .line 952
    .line 953
    .line 954
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 955
    .line 956
    .line 957
    move-result-object v0

    .line 958
    goto/16 :goto_f

    .line 959
    .line 960
    :catch_0
    move-exception v0

    .line 961
    sget-object v7, Ljtd;->a:Llob;

    .line 962
    .line 963
    invoke-virtual {v7}, Llns;->g()Lloq;

    .line 964
    .line 965
    .line 966
    move-result-object v7

    .line 967
    check-cast v7, Llnz;

    .line 968
    .line 969
    invoke-interface {v7, v0}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 970
    .line 971
    .line 972
    move-result-object v0

    .line 973
    check-cast v0, Llnz;

    .line 974
    .line 975
    const/16 v7, 0x14e

    .line 976
    .line 977
    invoke-interface {v0, v12, v15, v7, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 978
    .line 979
    .line 980
    move-result-object v0

    .line 981
    check-cast v0, Llnz;

    .line 982
    .line 983
    const-string v7, "Failed to dup the ParcelFileDescriptor."

    .line 984
    .line 985
    invoke-interface {v0, v7}, Llnz;->s(Ljava/lang/String;)V

    .line 986
    .line 987
    .line 988
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 989
    .line 990
    .line 991
    move-result-object v0

    .line 992
    goto/16 :goto_f

    .line 993
    .line 994
    :cond_1a
    const-string v0, "com.google.recognition.extra.AUDIO_SOURCE"

    .line 995
    .line 996
    invoke-virtual {v2, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 997
    .line 998
    .line 999
    move-result v0

    .line 1000
    if-nez v0, :cond_1b

    .line 1001
    .line 1002
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 1003
    .line 1004
    .line 1005
    move-result-object v0

    .line 1006
    goto/16 :goto_f

    .line 1007
    .line 1008
    :cond_1b
    invoke-static {}, Ljsx;->a()Ljsw;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v0

    .line 1012
    const-string v7, "com.google.recognition.extra.AUDIO_SOURCE"

    .line 1013
    .line 1014
    invoke-virtual {v2, v7}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 1015
    .line 1016
    .line 1017
    move-result-object v7

    .line 1018
    if-nez v7, :cond_1c

    .line 1019
    .line 1020
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 1021
    .line 1022
    .line 1023
    move-result-object v0

    .line 1024
    goto/16 :goto_f

    .line 1025
    .line 1026
    :cond_1c
    instance-of v14, v7, Landroid/net/Uri;

    .line 1027
    .line 1028
    const-string v15, "getAudioSourceParams"

    .line 1029
    .line 1030
    if-eqz v14, :cond_1e

    .line 1031
    .line 1032
    sget-object v14, Ljtd;->a:Llob;

    .line 1033
    .line 1034
    invoke-virtual {v14}, Llns;->f()Lloq;

    .line 1035
    .line 1036
    .line 1037
    move-result-object v14

    .line 1038
    check-cast v14, Llnz;

    .line 1039
    .line 1040
    const/16 v9, 0x107

    .line 1041
    .line 1042
    invoke-interface {v14, v12, v15, v9, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v9

    .line 1046
    check-cast v9, Llnz;

    .line 1047
    .line 1048
    const-string v14, "Audio source is passed in format of URI"

    .line 1049
    .line 1050
    invoke-interface {v9, v14}, Llnz;->s(Ljava/lang/String;)V

    .line 1051
    .line 1052
    .line 1053
    check-cast v7, Landroid/net/Uri;

    .line 1054
    .line 1055
    sget-object v9, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 1056
    .line 1057
    invoke-static {v7, v9}, La;->m(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1058
    .line 1059
    .line 1060
    move-result v9

    .line 1061
    if-eqz v9, :cond_1d

    .line 1062
    .line 1063
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 1064
    .line 1065
    .line 1066
    move-result-object v0

    .line 1067
    goto/16 :goto_f

    .line 1068
    .line 1069
    :cond_1d
    invoke-static {v7}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 1070
    .line 1071
    .line 1072
    move-result-object v7

    .line 1073
    invoke-virtual {v0, v7}, Ljsw;->h(Lj$/util/Optional;)V

    .line 1074
    .line 1075
    .line 1076
    goto :goto_d

    .line 1077
    :cond_1e
    instance-of v9, v7, Landroid/os/ParcelFileDescriptor;

    .line 1078
    .line 1079
    if-eqz v9, :cond_22

    .line 1080
    .line 1081
    sget-object v9, Ljtd;->a:Llob;

    .line 1082
    .line 1083
    invoke-virtual {v9}, Llns;->f()Lloq;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v9

    .line 1087
    check-cast v9, Llnz;

    .line 1088
    .line 1089
    const/16 v14, 0x10e

    .line 1090
    .line 1091
    invoke-interface {v9, v12, v15, v14, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1092
    .line 1093
    .line 1094
    move-result-object v9

    .line 1095
    check-cast v9, Llnz;

    .line 1096
    .line 1097
    const-string v14, "Audio source is passed in format of ParcelFileDescriptor"

    .line 1098
    .line 1099
    invoke-interface {v9, v14}, Llnz;->s(Ljava/lang/String;)V

    .line 1100
    .line 1101
    .line 1102
    check-cast v7, Landroid/os/ParcelFileDescriptor;

    .line 1103
    .line 1104
    :try_start_1
    invoke-virtual {v7}, Landroid/os/ParcelFileDescriptor;->dup()Landroid/os/ParcelFileDescriptor;

    .line 1105
    .line 1106
    .line 1107
    move-result-object v7

    .line 1108
    invoke-static {v7}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 1109
    .line 1110
    .line 1111
    move-result-object v7

    .line 1112
    invoke-virtual {v0, v7}, Ljsw;->e(Lj$/util/Optional;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 1113
    .line 1114
    .line 1115
    :goto_d
    const-string v7, "com.google.recognition.extra.AUDIO_SOURCE_CHANNEL_COUNT"

    .line 1116
    .line 1117
    const/4 v9, 0x1

    .line 1118
    invoke-virtual {v2, v7, v9}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 1119
    .line 1120
    .line 1121
    move-result v7

    .line 1122
    if-lez v7, :cond_21

    .line 1123
    .line 1124
    if-le v7, v6, :cond_1f

    .line 1125
    .line 1126
    goto :goto_e

    .line 1127
    :cond_1f
    invoke-virtual {v0, v7}, Ljsw;->c(I)V

    .line 1128
    .line 1129
    .line 1130
    const-string v7, "com.google.recognition.extra.AUDIO_SOURCE_SAMPLING_RATE"

    .line 1131
    .line 1132
    const/16 v9, 0x3e80

    .line 1133
    .line 1134
    invoke-virtual {v2, v7, v9}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 1135
    .line 1136
    .line 1137
    move-result v7

    .line 1138
    if-gtz v7, :cond_20

    .line 1139
    .line 1140
    sget-object v0, Ljtd;->a:Llob;

    .line 1141
    .line 1142
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 1143
    .line 1144
    .line 1145
    move-result-object v0

    .line 1146
    check-cast v0, Llnz;

    .line 1147
    .line 1148
    const/16 v7, 0x130

    .line 1149
    .line 1150
    invoke-interface {v0, v12, v15, v7, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1151
    .line 1152
    .line 1153
    move-result-object v0

    .line 1154
    check-cast v0, Llnz;

    .line 1155
    .line 1156
    const-string v7, "Invalid value passed to EXTRA_AUDIO_SOURCE_SAMPLING_RATE; ignoring audio source"

    .line 1157
    .line 1158
    invoke-interface {v0, v7}, Llnz;->s(Ljava/lang/String;)V

    .line 1159
    .line 1160
    .line 1161
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 1162
    .line 1163
    .line 1164
    move-result-object v0

    .line 1165
    goto :goto_f

    .line 1166
    :cond_20
    invoke-virtual {v0, v7}, Ljsw;->g(I)V

    .line 1167
    .line 1168
    .line 1169
    const-string v7, "com.google.recognition.extra.EXTRA_AUDIO_SOURCE_NON_MIC"

    .line 1170
    .line 1171
    invoke-virtual {v2, v7, v10}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 1172
    .line 1173
    .line 1174
    move-result v7

    .line 1175
    const/4 v9, 0x1

    .line 1176
    xor-int/2addr v7, v9

    .line 1177
    invoke-virtual {v0, v7}, Ljsw;->f(Z)V

    .line 1178
    .line 1179
    .line 1180
    invoke-virtual {v0}, Ljsw;->a()Ljsx;

    .line 1181
    .line 1182
    .line 1183
    move-result-object v0

    .line 1184
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 1185
    .line 1186
    .line 1187
    move-result-object v0

    .line 1188
    goto :goto_f

    .line 1189
    :cond_21
    :goto_e
    sget-object v0, Ljtd;->a:Llob;

    .line 1190
    .line 1191
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 1192
    .line 1193
    .line 1194
    move-result-object v0

    .line 1195
    check-cast v0, Llnz;

    .line 1196
    .line 1197
    const/16 v9, 0x124

    .line 1198
    .line 1199
    invoke-interface {v0, v12, v15, v9, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1200
    .line 1201
    .line 1202
    move-result-object v0

    .line 1203
    check-cast v0, Llnz;

    .line 1204
    .line 1205
    const-string v9, "EXTRA_AUDIO_SOURCE_CHANNEL_COUNT must be 1 or 2; passed value is %d"

    .line 1206
    .line 1207
    invoke-interface {v0, v9, v7}, Llnz;->t(Ljava/lang/String;I)V

    .line 1208
    .line 1209
    .line 1210
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v0

    .line 1214
    goto :goto_f

    .line 1215
    :catch_1
    move-exception v0

    .line 1216
    sget-object v7, Ljtd;->a:Llob;

    .line 1217
    .line 1218
    invoke-virtual {v7}, Llns;->g()Lloq;

    .line 1219
    .line 1220
    .line 1221
    move-result-object v7

    .line 1222
    check-cast v7, Llnz;

    .line 1223
    .line 1224
    invoke-interface {v7, v0}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 1225
    .line 1226
    .line 1227
    move-result-object v0

    .line 1228
    check-cast v0, Llnz;

    .line 1229
    .line 1230
    const/16 v7, 0x115

    .line 1231
    .line 1232
    invoke-interface {v0, v12, v15, v7, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1233
    .line 1234
    .line 1235
    move-result-object v0

    .line 1236
    check-cast v0, Llnz;

    .line 1237
    .line 1238
    const-string v7, "Failed to dup the ParcelFileDescriptor."

    .line 1239
    .line 1240
    invoke-interface {v0, v7}, Llnz;->s(Ljava/lang/String;)V

    .line 1241
    .line 1242
    .line 1243
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 1244
    .line 1245
    .line 1246
    move-result-object v0

    .line 1247
    goto :goto_f

    .line 1248
    :cond_22
    sget-object v0, Ljtd;->a:Llob;

    .line 1249
    .line 1250
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 1251
    .line 1252
    .line 1253
    move-result-object v0

    .line 1254
    check-cast v0, Llnz;

    .line 1255
    .line 1256
    const/16 v7, 0x119

    .line 1257
    .line 1258
    invoke-interface {v0, v12, v15, v7, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1259
    .line 1260
    .line 1261
    move-result-object v0

    .line 1262
    check-cast v0, Llnz;

    .line 1263
    .line 1264
    const-string v7, "Audio source is passed in wrong format. Formats accepted are URI And ParcelFileDescriptor."

    .line 1265
    .line 1266
    invoke-interface {v0, v7}, Llnz;->s(Ljava/lang/String;)V

    .line 1267
    .line 1268
    .line 1269
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 1270
    .line 1271
    .line 1272
    move-result-object v0

    .line 1273
    :goto_f
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 1274
    .line 1275
    .line 1276
    move-result v7

    .line 1277
    if-eqz v7, :cond_23

    .line 1278
    .line 1279
    invoke-virtual {v5, v0}, Ljus;->d(Lj$/util/Optional;)V

    .line 1280
    .line 1281
    .line 1282
    :cond_23
    invoke-static/range {p1 .. p1}, Ljtd;->c(Landroid/content/Intent;)Ljava/lang/String;

    .line 1283
    .line 1284
    .line 1285
    move-result-object v0

    .line 1286
    const-string v7, "com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceIntentParser"

    .line 1287
    .line 1288
    const-string v9, "RecognitionServiceIntentParser.java"

    .line 1289
    .line 1290
    if-eqz p3, :cond_25

    .line 1291
    .line 1292
    if-eqz v0, :cond_24

    .line 1293
    .line 1294
    const/4 v4, 0x1

    .line 1295
    invoke-virtual {v5, v4}, Ljus;->p(Z)V

    .line 1296
    .line 1297
    .line 1298
    :cond_24
    :goto_10
    move-object v15, v12

    .line 1299
    goto/16 :goto_13

    .line 1300
    .line 1301
    :cond_25
    if-eqz v0, :cond_30

    .line 1302
    .line 1303
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 1304
    .line 1305
    .line 1306
    move-result v14

    .line 1307
    const v15, -0x2bb26051

    .line 1308
    .line 1309
    .line 1310
    if-eq v14, v15, :cond_28

    .line 1311
    .line 1312
    const v4, -0x240dda86

    .line 1313
    .line 1314
    .line 1315
    if-eq v14, v4, :cond_27

    .line 1316
    .line 1317
    const v4, -0x1d9960d1

    .line 1318
    .line 1319
    .line 1320
    if-eq v14, v4, :cond_26

    .line 1321
    .line 1322
    goto :goto_11

    .line 1323
    :cond_26
    const-string v4, "android.speech.extras.SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS"

    .line 1324
    .line 1325
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1326
    .line 1327
    .line 1328
    move-result v0

    .line 1329
    if-eqz v0, :cond_29

    .line 1330
    .line 1331
    move v0, v6

    .line 1332
    goto :goto_12

    .line 1333
    :cond_27
    const-string v4, "android.speech.extras.SPEECH_INPUT_MINIMUM_LENGTH_MILLIS"

    .line 1334
    .line 1335
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1336
    .line 1337
    .line 1338
    move-result v0

    .line 1339
    if-eqz v0, :cond_29

    .line 1340
    .line 1341
    const/4 v0, 0x1

    .line 1342
    goto :goto_12

    .line 1343
    :cond_28
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1344
    .line 1345
    .line 1346
    move-result v0

    .line 1347
    if-eqz v0, :cond_29

    .line 1348
    .line 1349
    move v0, v10

    .line 1350
    goto :goto_12

    .line 1351
    :cond_29
    :goto_11
    const/4 v0, -0x1

    .line 1352
    :goto_12
    const-string v4, "maybeEnableSegmentedSession"

    .line 1353
    .line 1354
    if-eqz v0, :cond_2e

    .line 1355
    .line 1356
    const/4 v14, 0x1

    .line 1357
    if-eq v0, v14, :cond_2c

    .line 1358
    .line 1359
    if-eq v0, v6, :cond_2a

    .line 1360
    .line 1361
    goto :goto_10

    .line 1362
    :cond_2a
    invoke-static/range {p1 .. p1}, Ljvn;->c(Landroid/content/Intent;)Lj$/time/Duration;

    .line 1363
    .line 1364
    .line 1365
    move-result-object v0

    .line 1366
    invoke-virtual {v0}, Lj$/time/Duration;->isNegative()Z

    .line 1367
    .line 1368
    .line 1369
    move-result v15

    .line 1370
    if-nez v15, :cond_2b

    .line 1371
    .line 1372
    invoke-virtual {v0}, Lj$/time/Duration;->isZero()Z

    .line 1373
    .line 1374
    .line 1375
    move-result v15

    .line 1376
    if-nez v15, :cond_2b

    .line 1377
    .line 1378
    move-object v15, v12

    .line 1379
    invoke-virtual {v0}, Lj$/time/Duration;->toMillis()J

    .line 1380
    .line 1381
    .line 1382
    move-result-wide v11

    .line 1383
    long-to-int v0, v11

    .line 1384
    invoke-virtual {v5, v0}, Ljus;->y(I)V

    .line 1385
    .line 1386
    .line 1387
    invoke-virtual {v5, v14}, Ljus;->p(Z)V

    .line 1388
    .line 1389
    .line 1390
    goto/16 :goto_13

    .line 1391
    .line 1392
    :cond_2b
    move-object v15, v12

    .line 1393
    sget-object v0, Ljvn;->a:Llob;

    .line 1394
    .line 1395
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 1396
    .line 1397
    .line 1398
    move-result-object v0

    .line 1399
    check-cast v0, Llnz;

    .line 1400
    .line 1401
    const/16 v11, 0x151

    .line 1402
    .line 1403
    invoke-interface {v0, v7, v4, v11, v9}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1404
    .line 1405
    .line 1406
    move-result-object v0

    .line 1407
    check-cast v0, Llnz;

    .line 1408
    .line 1409
    const-string v4, "EXTRA_SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS is not set with positive value; ignoring EXTRA_SEGMENTED_SESSION"

    .line 1410
    .line 1411
    invoke-interface {v0, v4}, Llnz;->s(Ljava/lang/String;)V

    .line 1412
    .line 1413
    .line 1414
    goto/16 :goto_13

    .line 1415
    .line 1416
    :cond_2c
    move-object v15, v12

    .line 1417
    invoke-static/range {p1 .. p1}, Ljvn;->d(Landroid/content/Intent;)Lj$/time/Duration;

    .line 1418
    .line 1419
    .line 1420
    move-result-object v0

    .line 1421
    invoke-virtual {v0}, Lj$/time/Duration;->isNegative()Z

    .line 1422
    .line 1423
    .line 1424
    move-result v11

    .line 1425
    if-nez v11, :cond_2d

    .line 1426
    .line 1427
    invoke-virtual {v0}, Lj$/time/Duration;->isZero()Z

    .line 1428
    .line 1429
    .line 1430
    move-result v11

    .line 1431
    if-nez v11, :cond_2d

    .line 1432
    .line 1433
    invoke-virtual {v0}, Lj$/time/Duration;->toMillis()J

    .line 1434
    .line 1435
    .line 1436
    move-result-wide v11

    .line 1437
    long-to-int v0, v11

    .line 1438
    invoke-virtual {v5, v0}, Ljus;->o(I)V

    .line 1439
    .line 1440
    .line 1441
    invoke-virtual {v5, v10}, Ljus;->y(I)V

    .line 1442
    .line 1443
    .line 1444
    const/4 v4, 0x1

    .line 1445
    invoke-virtual {v5, v4}, Ljus;->p(Z)V

    .line 1446
    .line 1447
    .line 1448
    goto/16 :goto_13

    .line 1449
    .line 1450
    :cond_2d
    sget-object v0, Ljvn;->a:Llob;

    .line 1451
    .line 1452
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 1453
    .line 1454
    .line 1455
    move-result-object v0

    .line 1456
    check-cast v0, Llnz;

    .line 1457
    .line 1458
    const/16 v11, 0x143

    .line 1459
    .line 1460
    invoke-interface {v0, v7, v4, v11, v9}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1461
    .line 1462
    .line 1463
    move-result-object v0

    .line 1464
    check-cast v0, Llnz;

    .line 1465
    .line 1466
    const-string v4, "EXTRA_SPEECH_INPUT_MINIMUM_LENGTH_MILLIS is not set with positive value; ignoring EXTRA_SEGMENTED_SESSION"

    .line 1467
    .line 1468
    invoke-interface {v0, v4}, Llnz;->s(Ljava/lang/String;)V

    .line 1469
    .line 1470
    .line 1471
    goto/16 :goto_13

    .line 1472
    .line 1473
    :cond_2e
    move-object v15, v12

    .line 1474
    iget-object v0, v5, Ljus;->b:Lj$/util/Optional;

    .line 1475
    .line 1476
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 1477
    .line 1478
    .line 1479
    move-result v0

    .line 1480
    if-eqz v0, :cond_2f

    .line 1481
    .line 1482
    invoke-virtual {v5, v10}, Ljus;->y(I)V

    .line 1483
    .line 1484
    .line 1485
    const/4 v4, 0x1

    .line 1486
    invoke-virtual {v5, v4}, Ljus;->p(Z)V

    .line 1487
    .line 1488
    .line 1489
    goto :goto_13

    .line 1490
    :cond_2f
    sget-object v0, Ljvn;->a:Llob;

    .line 1491
    .line 1492
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 1493
    .line 1494
    .line 1495
    move-result-object v0

    .line 1496
    check-cast v0, Llnz;

    .line 1497
    .line 1498
    const/16 v11, 0x135

    .line 1499
    .line 1500
    invoke-interface {v0, v7, v4, v11, v9}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1501
    .line 1502
    .line 1503
    move-result-object v0

    .line 1504
    check-cast v0, Llnz;

    .line 1505
    .line 1506
    const-string v4, "EXTRA_AUDIO_SOURCE is not set correctly; ignoring EXTRA_SEGMENTED_SESSION"

    .line 1507
    .line 1508
    invoke-interface {v0, v4}, Llnz;->s(Ljava/lang/String;)V

    .line 1509
    .line 1510
    .line 1511
    goto :goto_13

    .line 1512
    :cond_30
    move-object v15, v12

    .line 1513
    invoke-static/range {p1 .. p1}, Ljvn;->d(Landroid/content/Intent;)Lj$/time/Duration;

    .line 1514
    .line 1515
    .line 1516
    move-result-object v0

    .line 1517
    invoke-virtual {v0}, Lj$/time/Duration;->isNegative()Z

    .line 1518
    .line 1519
    .line 1520
    move-result v4

    .line 1521
    if-nez v4, :cond_31

    .line 1522
    .line 1523
    invoke-virtual {v0}, Lj$/time/Duration;->isZero()Z

    .line 1524
    .line 1525
    .line 1526
    move-result v4

    .line 1527
    if-nez v4, :cond_31

    .line 1528
    .line 1529
    invoke-virtual {v0}, Lj$/time/Duration;->toMillis()J

    .line 1530
    .line 1531
    .line 1532
    move-result-wide v11

    .line 1533
    long-to-int v0, v11

    .line 1534
    invoke-virtual {v5, v0}, Ljus;->o(I)V

    .line 1535
    .line 1536
    .line 1537
    invoke-virtual {v5, v10}, Ljus;->y(I)V

    .line 1538
    .line 1539
    .line 1540
    const/4 v4, 0x1

    .line 1541
    invoke-virtual {v5, v4}, Ljus;->p(Z)V

    .line 1542
    .line 1543
    .line 1544
    goto :goto_13

    .line 1545
    :cond_31
    invoke-static/range {p1 .. p1}, Ljvn;->c(Landroid/content/Intent;)Lj$/time/Duration;

    .line 1546
    .line 1547
    .line 1548
    move-result-object v0

    .line 1549
    invoke-virtual {v0}, Lj$/time/Duration;->isNegative()Z

    .line 1550
    .line 1551
    .line 1552
    move-result v4

    .line 1553
    if-nez v4, :cond_32

    .line 1554
    .line 1555
    invoke-virtual {v0}, Lj$/time/Duration;->isZero()Z

    .line 1556
    .line 1557
    .line 1558
    move-result v4

    .line 1559
    if-nez v4, :cond_32

    .line 1560
    .line 1561
    invoke-virtual {v0}, Lj$/time/Duration;->toMillis()J

    .line 1562
    .line 1563
    .line 1564
    move-result-wide v11

    .line 1565
    long-to-int v0, v11

    .line 1566
    invoke-virtual {v5, v0}, Ljus;->y(I)V

    .line 1567
    .line 1568
    .line 1569
    const/4 v4, 0x1

    .line 1570
    invoke-virtual {v5, v4}, Ljus;->p(Z)V

    .line 1571
    .line 1572
    .line 1573
    goto :goto_13

    .line 1574
    :cond_32
    const/4 v4, 0x1

    .line 1575
    iget-object v0, v5, Ljus;->b:Lj$/util/Optional;

    .line 1576
    .line 1577
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 1578
    .line 1579
    .line 1580
    move-result v0

    .line 1581
    if-eqz v0, :cond_33

    .line 1582
    .line 1583
    invoke-virtual {v5, v10}, Ljus;->y(I)V

    .line 1584
    .line 1585
    .line 1586
    invoke-virtual {v5, v4}, Ljus;->p(Z)V

    .line 1587
    .line 1588
    .line 1589
    :cond_33
    :goto_13
    const-string v0, "android.speech.extra.ENABLE_LANGUAGE_DETECTION"

    .line 1590
    .line 1591
    invoke-virtual {v2, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 1592
    .line 1593
    .line 1594
    move-result v0

    .line 1595
    if-nez v0, :cond_35

    .line 1596
    .line 1597
    const-string v0, "android.speech.extra.ENABLE_LANGUAGE_SWITCH"

    .line 1598
    .line 1599
    invoke-virtual {v2, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 1600
    .line 1601
    .line 1602
    move-result v0

    .line 1603
    if-eqz v0, :cond_34

    .line 1604
    .line 1605
    goto :goto_14

    .line 1606
    :cond_34
    const-string v0, "android.speech.extras.ENABLE_LANG_ID"

    .line 1607
    .line 1608
    const-string v4, "android.speech.extras.LANG_ID_ALLOWED_LANGUAGES"

    .line 1609
    .line 1610
    invoke-static {v2, v0, v4}, Ljtd;->a(Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;)Lj$/util/Optional;

    .line 1611
    .line 1612
    .line 1613
    move-result-object v0

    .line 1614
    goto :goto_15

    .line 1615
    :cond_35
    :goto_14
    const-string v0, "android.speech.extra.ENABLE_LANGUAGE_DETECTION"

    .line 1616
    .line 1617
    const-string v4, "android.speech.extra.LANGUAGE_DETECTION_ALLOWED_LANGUAGES"

    .line 1618
    .line 1619
    invoke-static {v2, v0, v4}, Ljtd;->a(Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;)Lj$/util/Optional;

    .line 1620
    .line 1621
    .line 1622
    move-result-object v0

    .line 1623
    :goto_15
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 1624
    .line 1625
    .line 1626
    move-result v4

    .line 1627
    if-eqz v4, :cond_36

    .line 1628
    .line 1629
    invoke-virtual {v5, v0}, Ljus;->l(Lj$/util/Optional;)V

    .line 1630
    .line 1631
    .line 1632
    :cond_36
    invoke-static/range {p1 .. p1}, Ljtd;->b(Landroid/content/Intent;)Lj$/util/Optional;

    .line 1633
    .line 1634
    .line 1635
    move-result-object v0

    .line 1636
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 1637
    .line 1638
    .line 1639
    move-result v4

    .line 1640
    if-eqz v4, :cond_37

    .line 1641
    .line 1642
    invoke-virtual {v5, v0}, Ljus;->q(Lj$/util/Optional;)V

    .line 1643
    .line 1644
    .line 1645
    :cond_37
    iget-object v0, v1, Ljvn;->f:Lggp;

    .line 1646
    .line 1647
    iget-object v0, v0, Lggp;->a:Ljava/lang/Object;

    .line 1648
    .line 1649
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 1650
    .line 1651
    .line 1652
    move-result-object v0

    .line 1653
    check-cast v0, Lgit;

    .line 1654
    .line 1655
    iget-object v0, v0, Lgit;->f:Llgq;

    .line 1656
    .line 1657
    invoke-static {v0}, Llhz;->G(Ljava/util/Collection;)Llhz;

    .line 1658
    .line 1659
    .line 1660
    move-result-object v0

    .line 1661
    invoke-virtual {v0, v3}, Llhz;->contains(Ljava/lang/Object;)Z

    .line 1662
    .line 1663
    .line 1664
    move-result v0

    .line 1665
    if-nez v0, :cond_38

    .line 1666
    .line 1667
    iget-object v0, v1, Ljvn;->e:Landroid/content/Context;

    .line 1668
    .line 1669
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 1670
    .line 1671
    .line 1672
    move-result-object v0

    .line 1673
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1674
    .line 1675
    .line 1676
    move-result v0

    .line 1677
    if-eqz v0, :cond_49

    .line 1678
    .line 1679
    :cond_38
    sget-object v0, Ljvn;->a:Llob;

    .line 1680
    .line 1681
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 1682
    .line 1683
    .line 1684
    move-result-object v3

    .line 1685
    check-cast v3, Llnz;

    .line 1686
    .line 1687
    const-string v4, "enableFirstPartyAppFeatures"

    .line 1688
    .line 1689
    const/16 v11, 0xda

    .line 1690
    .line 1691
    invoke-interface {v3, v7, v4, v11, v9}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1692
    .line 1693
    .line 1694
    move-result-object v3

    .line 1695
    check-cast v3, Llnz;

    .line 1696
    .line 1697
    const-string v4, "#enableFirstPartyAppFeatures"

    .line 1698
    .line 1699
    invoke-interface {v3, v4}, Llnz;->s(Ljava/lang/String;)V

    .line 1700
    .line 1701
    .line 1702
    invoke-virtual {v5}, Ljus;->a()Ljut;

    .line 1703
    .line 1704
    .line 1705
    move-result-object v3

    .line 1706
    iget-object v4, v3, Ljut;->b:Ljava/lang/String;

    .line 1707
    .line 1708
    iget-boolean v3, v3, Ljut;->v:Z

    .line 1709
    .line 1710
    const-string v11, "com.google.recognition.extra.REQUEST_SODA_EVENTS"

    .line 1711
    .line 1712
    invoke-virtual {v2, v11, v10}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 1713
    .line 1714
    .line 1715
    move-result v11

    .line 1716
    invoke-static/range {p1 .. p1}, Ljtd;->d(Landroid/content/Intent;)Z

    .line 1717
    .line 1718
    .line 1719
    move-result v12

    .line 1720
    if-nez v12, :cond_39

    .line 1721
    .line 1722
    if-eqz v11, :cond_39

    .line 1723
    .line 1724
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 1725
    .line 1726
    .line 1727
    move-result-object v0

    .line 1728
    check-cast v0, Llnz;

    .line 1729
    .line 1730
    const-string v11, "getRequestSodaEvent"

    .line 1731
    .line 1732
    const/16 v12, 0xf6

    .line 1733
    .line 1734
    invoke-interface {v0, v7, v11, v12, v9}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1735
    .line 1736
    .line 1737
    move-result-object v0

    .line 1738
    check-cast v0, Llnz;

    .line 1739
    .line 1740
    const-string v11, "EXTRA_REQUEST_SODA_EVENTS can\'t be used when EXTRA_PREFER_OFFLINE is false"

    .line 1741
    .line 1742
    invoke-interface {v0, v11}, Llnz;->s(Ljava/lang/String;)V

    .line 1743
    .line 1744
    .line 1745
    move v11, v10

    .line 1746
    :cond_39
    const-string v0, "com.google.android.apps.recorder"

    .line 1747
    .line 1748
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1749
    .line 1750
    .line 1751
    move-result v0

    .line 1752
    if-eqz v0, :cond_3a

    .line 1753
    .line 1754
    iget-object v0, v1, Ljvn;->f:Lggp;

    .line 1755
    .line 1756
    iget-object v0, v0, Lggp;->a:Ljava/lang/Object;

    .line 1757
    .line 1758
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 1759
    .line 1760
    .line 1761
    move-result-object v0

    .line 1762
    check-cast v0, Lgit;

    .line 1763
    .line 1764
    iget-boolean v0, v0, Lgit;->l:Z

    .line 1765
    .line 1766
    if-eqz v0, :cond_3a

    .line 1767
    .line 1768
    const/4 v0, 0x1

    .line 1769
    goto :goto_16

    .line 1770
    :cond_3a
    move v0, v10

    .line 1771
    :goto_16
    iget-object v12, v1, Ljvn;->f:Lggp;

    .line 1772
    .line 1773
    iget-object v12, v12, Lggp;->a:Ljava/lang/Object;

    .line 1774
    .line 1775
    invoke-interface {v12}, Lhdy;->f()Ljava/lang/Object;

    .line 1776
    .line 1777
    .line 1778
    move-result-object v12

    .line 1779
    check-cast v12, Lgit;

    .line 1780
    .line 1781
    iget-boolean v12, v12, Lgit;->y:Z

    .line 1782
    .line 1783
    const-string v14, "com.google.recognition.extra.REQUEST_DIARIZATION"

    .line 1784
    .line 1785
    invoke-virtual {v2, v14}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 1786
    .line 1787
    .line 1788
    move-result v16

    .line 1789
    if-eqz v16, :cond_43

    .line 1790
    .line 1791
    invoke-virtual {v2, v14}, Landroid/content/Intent;->getByteArrayExtra(Ljava/lang/String;)[B

    .line 1792
    .line 1793
    .line 1794
    move-result-object v16

    .line 1795
    if-nez v16, :cond_3b

    .line 1796
    .line 1797
    goto/16 :goto_1c

    .line 1798
    .line 1799
    :cond_3b
    invoke-static/range {p1 .. p1}, Ljtd;->d(Landroid/content/Intent;)Z

    .line 1800
    .line 1801
    .line 1802
    move-result v16

    .line 1803
    if-nez v16, :cond_3c

    .line 1804
    .line 1805
    sget-object v0, Ljtd;->a:Llob;

    .line 1806
    .line 1807
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 1808
    .line 1809
    .line 1810
    move-result-object v0

    .line 1811
    check-cast v0, Llnz;

    .line 1812
    .line 1813
    const-string v6, "getDiarizationConfig"

    .line 1814
    .line 1815
    const/16 v12, 0x186

    .line 1816
    .line 1817
    invoke-interface {v0, v15, v6, v12, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1818
    .line 1819
    .line 1820
    move-result-object v0

    .line 1821
    check-cast v0, Llnz;

    .line 1822
    .line 1823
    const-string v6, "EXTRA_REQUEST_DIARIZATION can\'t be used when EXTRA_PREFER_OFFLINE is false"

    .line 1824
    .line 1825
    invoke-interface {v0, v6}, Llnz;->s(Ljava/lang/String;)V

    .line 1826
    .line 1827
    .line 1828
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 1829
    .line 1830
    .line 1831
    move-result-object v0

    .line 1832
    move-object/from16 v18, v8

    .line 1833
    .line 1834
    const/4 v12, 0x1

    .line 1835
    goto/16 :goto_1d

    .line 1836
    .line 1837
    :cond_3c
    :try_start_2
    invoke-virtual {v2, v14}, Landroid/content/Intent;->getByteArrayExtra(Ljava/lang/String;)[B

    .line 1838
    .line 1839
    .line 1840
    move-result-object v14

    .line 1841
    invoke-static {v14}, Lhgz;->at(Ljava/lang/Object;)V

    .line 1842
    .line 1843
    .line 1844
    invoke-static {}, Lmnl;->a()Lmnl;

    .line 1845
    .line 1846
    .line 1847
    move-result-object v10

    .line 1848
    sget-object v6, Lmyq;->a:Lmyq;

    .line 1849
    .line 1850
    invoke-static {v6, v14, v10}, Lmnz;->parseFrom(Lmnz;[BLmnl;)Lmnz;

    .line 1851
    .line 1852
    .line 1853
    move-result-object v6

    .line 1854
    check-cast v6, Lmyq;

    .line 1855
    .line 1856
    sget-object v10, Lmym;->a:Lmym;

    .line 1857
    .line 1858
    invoke-virtual {v10}, Lmnz;->createBuilder()Lmns;

    .line 1859
    .line 1860
    .line 1861
    move-result-object v10

    .line 1862
    iget-object v14, v10, Lmns;->b:Lmnz;

    .line 1863
    .line 1864
    invoke-virtual {v14}, Lmnz;->isMutable()Z

    .line 1865
    .line 1866
    .line 1867
    move-result v14

    .line 1868
    if-nez v14, :cond_3d

    .line 1869
    .line 1870
    invoke-virtual {v10}, Lmns;->o()V

    .line 1871
    .line 1872
    .line 1873
    :cond_3d
    iget-object v14, v10, Lmns;->b:Lmnz;

    .line 1874
    .line 1875
    check-cast v14, Lmym;
    :try_end_2
    .catch Lmor; {:try_start_2 .. :try_end_2} :catch_4

    .line 1876
    .line 1877
    move-object/from16 v18, v8

    .line 1878
    .line 1879
    :try_start_3
    iget v8, v14, Lmym;->c:I

    .line 1880
    .line 1881
    const/16 v17, 0x2

    .line 1882
    .line 1883
    or-int/lit8 v8, v8, 0x2

    .line 1884
    .line 1885
    iput v8, v14, Lmym;->c:I

    .line 1886
    .line 1887
    iput-boolean v12, v14, Lmym;->e:Z

    .line 1888
    .line 1889
    if-eqz v0, :cond_40

    .line 1890
    .line 1891
    const-string v0, "com.google.recognition.extra.RESUME_RECOGNITION"

    .line 1892
    .line 1893
    const/4 v8, 0x0

    .line 1894
    invoke-virtual {v2, v0, v8}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 1895
    .line 1896
    .line 1897
    move-result v0

    .line 1898
    const/4 v8, 0x1

    .line 1899
    if-eq v8, v0, :cond_3e

    .line 1900
    .line 1901
    const/4 v0, 0x2

    .line 1902
    goto :goto_17

    .line 1903
    :cond_3e
    const/4 v0, 0x3

    .line 1904
    :goto_17
    iget-object v8, v10, Lmns;->b:Lmnz;

    .line 1905
    .line 1906
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    .line 1907
    .line 1908
    .line 1909
    move-result v8

    .line 1910
    if-nez v8, :cond_3f

    .line 1911
    .line 1912
    invoke-virtual {v10}, Lmns;->o()V

    .line 1913
    .line 1914
    .line 1915
    :cond_3f
    iget-object v8, v10, Lmns;->b:Lmnz;

    .line 1916
    .line 1917
    check-cast v8, Lmym;

    .line 1918
    .line 1919
    const/4 v12, -0x1

    .line 1920
    add-int/2addr v0, v12

    .line 1921
    iput v0, v8, Lmym;->d:I

    .line 1922
    .line 1923
    iget v0, v8, Lmym;->c:I
    :try_end_3
    .catch Lmor; {:try_start_3 .. :try_end_3} :catch_3

    .line 1924
    .line 1925
    const/4 v12, 0x1

    .line 1926
    or-int/2addr v0, v12

    .line 1927
    :try_start_4
    iput v0, v8, Lmym;->c:I

    .line 1928
    .line 1929
    goto :goto_18

    .line 1930
    :cond_40
    const/4 v12, 0x1

    .line 1931
    :goto_18
    iget v0, v6, Lmyq;->b:I

    .line 1932
    .line 1933
    and-int/lit8 v0, v0, 0x10

    .line 1934
    .line 1935
    if-eqz v0, :cond_41

    .line 1936
    .line 1937
    goto :goto_19

    .line 1938
    :cond_41
    invoke-virtual {v6}, Lmnz;->toBuilder()Lmns;

    .line 1939
    .line 1940
    .line 1941
    move-result-object v0

    .line 1942
    check-cast v0, Lmnu;

    .line 1943
    .line 1944
    iget-object v6, v0, Lmns;->b:Lmnz;

    .line 1945
    .line 1946
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 1947
    .line 1948
    .line 1949
    move-result v6

    .line 1950
    if-nez v6, :cond_42

    .line 1951
    .line 1952
    invoke-virtual {v0}, Lmns;->o()V

    .line 1953
    .line 1954
    .line 1955
    :cond_42
    iget-object v6, v0, Lmnu;->b:Lmnz;

    .line 1956
    .line 1957
    check-cast v6, Lmyq;

    .line 1958
    .line 1959
    const/4 v8, 0x2

    .line 1960
    iput v8, v6, Lmyq;->d:I

    .line 1961
    .line 1962
    iget v8, v6, Lmyq;->b:I

    .line 1963
    .line 1964
    or-int/lit8 v8, v8, 0x10

    .line 1965
    .line 1966
    iput v8, v6, Lmyq;->b:I

    .line 1967
    .line 1968
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 1969
    .line 1970
    .line 1971
    move-result-object v0

    .line 1972
    move-object v6, v0

    .line 1973
    check-cast v6, Lmyq;

    .line 1974
    .line 1975
    :goto_19
    invoke-virtual {v6}, Lmnz;->toBuilder()Lmns;

    .line 1976
    .line 1977
    .line 1978
    move-result-object v0

    .line 1979
    check-cast v0, Lmnu;

    .line 1980
    .line 1981
    sget-object v6, Lmym;->b:Lmnx;

    .line 1982
    .line 1983
    invoke-virtual {v10}, Lmns;->j()Lmnz;

    .line 1984
    .line 1985
    .line 1986
    move-result-object v8

    .line 1987
    check-cast v8, Lmym;

    .line 1988
    .line 1989
    invoke-virtual {v0, v6, v8}, Lmnu;->as(Lmic;Ljava/lang/Object;)V

    .line 1990
    .line 1991
    .line 1992
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 1993
    .line 1994
    .line 1995
    move-result-object v0

    .line 1996
    check-cast v0, Lmyq;

    .line 1997
    .line 1998
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 1999
    .line 2000
    .line 2001
    move-result-object v0
    :try_end_4
    .catch Lmor; {:try_start_4 .. :try_end_4} :catch_2

    .line 2002
    goto :goto_1d

    .line 2003
    :catch_2
    move-exception v0

    .line 2004
    goto :goto_1b

    .line 2005
    :catch_3
    move-exception v0

    .line 2006
    goto :goto_1a

    .line 2007
    :catch_4
    move-exception v0

    .line 2008
    move-object/from16 v18, v8

    .line 2009
    .line 2010
    :goto_1a
    const/4 v12, 0x1

    .line 2011
    :goto_1b
    sget-object v6, Ljtd;->a:Llob;

    .line 2012
    .line 2013
    invoke-virtual {v6}, Llns;->g()Lloq;

    .line 2014
    .line 2015
    .line 2016
    move-result-object v6

    .line 2017
    check-cast v6, Llnz;

    .line 2018
    .line 2019
    invoke-interface {v6, v0}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 2020
    .line 2021
    .line 2022
    move-result-object v0

    .line 2023
    check-cast v0, Llnz;

    .line 2024
    .line 2025
    const-string v6, "getDiarizationConfig"

    .line 2026
    .line 2027
    const/16 v8, 0x1af

    .line 2028
    .line 2029
    invoke-interface {v0, v15, v6, v8, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 2030
    .line 2031
    .line 2032
    move-result-object v0

    .line 2033
    check-cast v0, Llnz;

    .line 2034
    .line 2035
    const-string v6, "Failed to parse diarization config from intent."

    .line 2036
    .line 2037
    invoke-interface {v0, v6}, Llnz;->s(Ljava/lang/String;)V

    .line 2038
    .line 2039
    .line 2040
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 2041
    .line 2042
    .line 2043
    move-result-object v0

    .line 2044
    goto :goto_1d

    .line 2045
    :cond_43
    :goto_1c
    move-object/from16 v18, v8

    .line 2046
    .line 2047
    const/4 v12, 0x1

    .line 2048
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 2049
    .line 2050
    .line 2051
    move-result-object v0

    .line 2052
    :goto_1d
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 2053
    .line 2054
    .line 2055
    move-result v6

    .line 2056
    if-eqz v6, :cond_44

    .line 2057
    .line 2058
    invoke-virtual {v5, v0}, Ljus;->f(Lj$/util/Optional;)V

    .line 2059
    .line 2060
    .line 2061
    :cond_44
    invoke-virtual {v5, v11}, Ljus;->v(Z)V

    .line 2062
    .line 2063
    .line 2064
    const-string v0, "com.google.recognition.extra.MUTE_AUDIO_BEEPS"

    .line 2065
    .line 2066
    const/4 v6, 0x0

    .line 2067
    invoke-virtual {v2, v0, v6}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 2068
    .line 2069
    .line 2070
    move-result v0

    .line 2071
    invoke-virtual {v5, v0}, Ljus;->r(Z)V

    .line 2072
    .line 2073
    .line 2074
    const-string v0, "com.google.recognition.extra.ADDITIONAL_LANGUAGES"

    .line 2075
    .line 2076
    invoke-virtual {v2, v0}, Landroid/content/Intent;->getStringArrayExtra(Ljava/lang/String;)[Ljava/lang/String;

    .line 2077
    .line 2078
    .line 2079
    move-result-object v0

    .line 2080
    if-eqz v0, :cond_46

    .line 2081
    .line 2082
    array-length v8, v0

    .line 2083
    if-nez v8, :cond_45

    .line 2084
    .line 2085
    goto :goto_1e

    .line 2086
    :cond_45
    sget-object v8, Ljtd;->a:Llob;

    .line 2087
    .line 2088
    invoke-virtual {v8}, Llns;->f()Lloq;

    .line 2089
    .line 2090
    .line 2091
    move-result-object v8

    .line 2092
    check-cast v8, Llnz;

    .line 2093
    .line 2094
    const-string v10, "getAdditionalRequestedLanguagesOrEmpty"

    .line 2095
    .line 2096
    const/16 v14, 0xe3

    .line 2097
    .line 2098
    invoke-interface {v8, v15, v10, v14, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 2099
    .line 2100
    .line 2101
    move-result-object v8

    .line 2102
    check-cast v8, Llnz;

    .line 2103
    .line 2104
    invoke-static {v0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 2105
    .line 2106
    .line 2107
    move-result-object v10

    .line 2108
    const-string v13, "Using additional languages specified in RecognizerIntent: %s"

    .line 2109
    .line 2110
    invoke-interface {v8, v13, v10}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 2111
    .line 2112
    .line 2113
    invoke-static {v0}, Llgq;->l([Ljava/lang/Object;)Llgq;

    .line 2114
    .line 2115
    .line 2116
    move-result-object v0

    .line 2117
    goto :goto_1f

    .line 2118
    :cond_46
    :goto_1e
    sget-object v0, Ljtd;->a:Llob;

    .line 2119
    .line 2120
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 2121
    .line 2122
    .line 2123
    move-result-object v0

    .line 2124
    check-cast v0, Llnz;

    .line 2125
    .line 2126
    const-string v8, "getAdditionalRequestedLanguagesOrEmpty"

    .line 2127
    .line 2128
    const/16 v10, 0xe0

    .line 2129
    .line 2130
    invoke-interface {v0, v15, v8, v10, v13}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 2131
    .line 2132
    .line 2133
    move-result-object v0

    .line 2134
    check-cast v0, Llnz;

    .line 2135
    .line 2136
    const-string v8, "No additional languages specified in RecognizerIntent"

    .line 2137
    .line 2138
    invoke-interface {v0, v8}, Llnz;->s(Ljava/lang/String;)V

    .line 2139
    .line 2140
    .line 2141
    sget-object v0, Llmc;->a:Llgq;

    .line 2142
    .line 2143
    :goto_1f
    invoke-virtual {v5, v0}, Ljus;->b(Llgq;)V

    .line 2144
    .line 2145
    .line 2146
    const-string v0, "android.speech.extra.LANGUAGE_MODEL"

    .line 2147
    .line 2148
    invoke-virtual {v2, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 2149
    .line 2150
    .line 2151
    move-result v0

    .line 2152
    if-nez v0, :cond_47

    .line 2153
    .line 2154
    move-object/from16 v8, v18

    .line 2155
    .line 2156
    goto :goto_20

    .line 2157
    :cond_47
    const-string v0, "android.speech.extra.LANGUAGE_MODEL"

    .line 2158
    .line 2159
    invoke-virtual {v2, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 2160
    .line 2161
    .line 2162
    move-result-object v0

    .line 2163
    invoke-static {v0}, Lhgz;->ax(Ljava/lang/String;)Ljava/lang/String;

    .line 2164
    .line 2165
    .line 2166
    move-result-object v8

    .line 2167
    :goto_20
    iput-object v8, v5, Ljus;->d:Ljava/lang/String;

    .line 2168
    .line 2169
    const-string v0, "com.google.android.as"

    .line 2170
    .line 2171
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2172
    .line 2173
    .line 2174
    move-result v0

    .line 2175
    if-eqz v0, :cond_48

    .line 2176
    .line 2177
    if-eqz v3, :cond_48

    .line 2178
    .line 2179
    if-eqz v11, :cond_48

    .line 2180
    .line 2181
    sget-object v0, Ljvn;->a:Llob;

    .line 2182
    .line 2183
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 2184
    .line 2185
    .line 2186
    move-result-object v0

    .line 2187
    check-cast v0, Llnz;

    .line 2188
    .line 2189
    const-string v2, "getEnablePartialAlignments"

    .line 2190
    .line 2191
    const/16 v3, 0x17b

    .line 2192
    .line 2193
    invoke-interface {v0, v7, v2, v3, v9}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 2194
    .line 2195
    .line 2196
    move-result-object v0

    .line 2197
    check-cast v0, Llnz;

    .line 2198
    .line 2199
    const-string v2, "Enabling partial word alignments."

    .line 2200
    .line 2201
    invoke-interface {v0, v2}, Llnz;->s(Ljava/lang/String;)V

    .line 2202
    .line 2203
    .line 2204
    move v7, v12

    .line 2205
    goto :goto_21

    .line 2206
    :cond_48
    move v7, v6

    .line 2207
    :goto_21
    invoke-virtual {v5, v7}, Ljus;->i(Z)V

    .line 2208
    .line 2209
    .line 2210
    :cond_49
    invoke-virtual {v5}, Ljus;->a()Ljut;

    .line 2211
    .line 2212
    .line 2213
    move-result-object v0

    .line 2214
    iget-object v1, v1, Ljvn;->f:Lggp;

    .line 2215
    .line 2216
    iget-object v2, v0, Ljut;->b:Ljava/lang/String;

    .line 2217
    .line 2218
    iget-object v1, v1, Lggp;->a:Ljava/lang/Object;

    .line 2219
    .line 2220
    invoke-interface {v1}, Lhdy;->f()Ljava/lang/Object;

    .line 2221
    .line 2222
    .line 2223
    move-result-object v1

    .line 2224
    check-cast v1, Lgit;

    .line 2225
    .line 2226
    iget-object v1, v1, Lgit;->g:Ljpv;

    .line 2227
    .line 2228
    new-instance v3, Lmon;

    .line 2229
    .line 2230
    iget-object v1, v1, Ljpv;->b:Lmpf;

    .line 2231
    .line 2232
    sget-object v4, Ljpv;->c:Lmoj;

    .line 2233
    .line 2234
    invoke-direct {v3, v1, v4}, Lmon;-><init>(Ljava/util/Map;Lmoj;)V

    .line 2235
    .line 2236
    .line 2237
    invoke-static {v3}, Lj$/util/DesugarCollections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 2238
    .line 2239
    .line 2240
    move-result-object v1

    .line 2241
    invoke-interface {v1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 2242
    .line 2243
    .line 2244
    move-result v3

    .line 2245
    if-eqz v3, :cond_4a

    .line 2246
    .line 2247
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2248
    .line 2249
    .line 2250
    move-result-object v3

    .line 2251
    if-eqz v3, :cond_4a

    .line 2252
    .line 2253
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2254
    .line 2255
    .line 2256
    move-result-object v0

    .line 2257
    check-cast v0, Lmxu;

    .line 2258
    .line 2259
    goto :goto_22

    .line 2260
    :cond_4a
    iget-object v1, v0, Ljut;->q:Ljava/lang/String;

    .line 2261
    .line 2262
    const-string v2, "smart_dictation"

    .line 2263
    .line 2264
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2265
    .line 2266
    .line 2267
    move-result v1

    .line 2268
    if-eqz v1, :cond_4b

    .line 2269
    .line 2270
    sget-object v0, Lmxu;->c:Lmxu;

    .line 2271
    .line 2272
    goto :goto_22

    .line 2273
    :cond_4b
    iget-boolean v0, v0, Ljut;->i:Z

    .line 2274
    .line 2275
    if-eqz v0, :cond_4c

    .line 2276
    .line 2277
    sget-object v0, Lmxu;->e:Lmxu;

    .line 2278
    .line 2279
    goto :goto_22

    .line 2280
    :cond_4c
    sget-object v0, Lmxu;->d:Lmxu;

    .line 2281
    .line 2282
    :goto_22
    invoke-virtual {v5, v0}, Ljus;->c(Lmxu;)V

    .line 2283
    .line 2284
    .line 2285
    return-object v5

    .line 2286
    :cond_4d
    new-instance v0, Ljava/lang/NullPointerException;

    .line 2287
    .line 2288
    const-string v1, "Null onDeviceRecognitionContext"

    .line 2289
    .line 2290
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 2291
    .line 2292
    .line 2293
    throw v0

    .line 2294
    :cond_4e
    new-instance v0, Ljava/lang/NullPointerException;

    .line 2295
    .line 2296
    const-string v1, "Null experimentIds"

    .line 2297
    .line 2298
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 2299
    .line 2300
    .line 2301
    throw v0

    .line 2302
    :cond_4f
    new-instance v0, Ljava/lang/NullPointerException;

    .line 2303
    .line 2304
    const-string v1, "Null prebuiltBiasingConfig"

    .line 2305
    .line 2306
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 2307
    .line 2308
    .line 2309
    throw v0

    .line 2310
    :cond_50
    new-instance v0, Ljava/lang/NullPointerException;

    .line 2311
    .line 2312
    const-string v1, "Null s3DataDonationRequest"

    .line 2313
    .line 2314
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 2315
    .line 2316
    .line 2317
    throw v0

    .line 2318
    :cond_51
    new-instance v0, Ljava/lang/NullPointerException;

    .line 2319
    .line 2320
    const-string v1, "Null hostAppId"

    .line 2321
    .line 2322
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 2323
    .line 2324
    .line 2325
    throw v0

    .line 2326
    :cond_52
    new-instance v0, Ljava/lang/NullPointerException;

    .line 2327
    .line 2328
    const-string v1, "Null aiCoreConfig"

    .line 2329
    .line 2330
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 2331
    .line 2332
    .line 2333
    throw v0

    .line 2334
    :cond_53
    new-instance v0, Ljava/lang/NullPointerException;

    .line 2335
    .line 2336
    const-string v1, "Null audioRecordingEncoding"

    .line 2337
    .line 2338
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 2339
    .line 2340
    .line 2341
    throw v0
.end method

.method public final b(Landroid/content/Intent;I)Ljava/lang/String;
    .locals 7

    .line 1
    iget-object v0, p0, Ljvn;->e:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p2}, Landroid/content/pm/PackageManager;->getNameForUid(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lhgz;->ax(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "calling_package"

    .line 16
    .line 17
    invoke-virtual {p1, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {p1}, Lhgz;->ax(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    sget-object v1, Ljvn;->a:Llob;

    .line 26
    .line 27
    invoke-virtual {v1}, Llns;->c()Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Llnz;

    .line 32
    .line 33
    const/16 v3, 0x86

    .line 34
    .line 35
    const-string v4, "com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceIntentParser"

    .line 36
    .line 37
    const-string v5, "getTriggerApplication"

    .line 38
    .line 39
    const-string v6, "RecognitionServiceIntentParser.java"

    .line 40
    .line 41
    invoke-interface {v2, v4, v5, v3, v6}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Llnz;

    .line 46
    .line 47
    const-string v3, "TriggerApplication %s"

    .line 48
    .line 49
    invoke-interface {v2, v3, v0}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-nez v2, :cond_1

    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    const-string v3, "Trigger application overridden to %s"

    .line 63
    .line 64
    if-eqz v2, :cond_0

    .line 65
    .line 66
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    check-cast p0, Llnz;

    .line 71
    .line 72
    const/16 v0, 0x8e

    .line 73
    .line 74
    invoke-interface {p0, v4, v5, v0, v6}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    check-cast p0, Llnz;

    .line 79
    .line 80
    invoke-interface {p0, v3, p1}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_0
    :try_start_0
    iget-object p0, p0, Ljvn;->e:Landroid/content/Context;

    .line 85
    .line 86
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-virtual {p0, p2}, Landroid/content/pm/PackageManager;->getPackagesForUid(I)[Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    if-eqz p0, :cond_1

    .line 95
    .line 96
    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-interface {p0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p0
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_1

    .line 104
    if-eqz p0, :cond_1

    .line 105
    .line 106
    :try_start_1
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    check-cast p0, Llnz;

    .line 111
    .line 112
    const/16 v0, 0x94

    .line 113
    .line 114
    invoke-interface {p0, v4, v5, v0, v6}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    check-cast p0, Llnz;

    .line 119
    .line 120
    invoke-interface {p0, v3, p1}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0

    .line 121
    .line 122
    .line 123
    :goto_0
    move-object v0, p1

    .line 124
    goto :goto_2

    .line 125
    :catch_0
    move-exception p0

    .line 126
    move-object v0, p1

    .line 127
    goto :goto_1

    .line 128
    :catch_1
    move-exception p0

    .line 129
    :goto_1
    sget-object p1, Ljvn;->a:Llob;

    .line 130
    .line 131
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    check-cast p1, Llnz;

    .line 136
    .line 137
    invoke-interface {p1, p0}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    check-cast p0, Llnz;

    .line 142
    .line 143
    const/16 p1, 0x97

    .line 144
    .line 145
    invoke-interface {p0, v4, v5, p1, v6}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    check-cast p0, Llnz;

    .line 150
    .line 151
    const-string p1, "Failed to validate against UID: %d"

    .line 152
    .line 153
    invoke-interface {p0, p1, p2}, Llnz;->t(Ljava/lang/String;I)V

    .line 154
    .line 155
    .line 156
    :cond_1
    :goto_2
    const-string p0, ":"

    .line 157
    .line 158
    invoke-static {p2, p0}, La;->ak(ILjava/lang/String;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    invoke-static {v0, p0}, Ljvn;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result p1

    .line 170
    if-eqz p1, :cond_2

    .line 171
    .line 172
    return-object v0

    .line 173
    :cond_2
    const-string p1, ".uid"

    .line 174
    .line 175
    invoke-static {p0, p1}, Ljvn;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    return-object p0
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
