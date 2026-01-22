.class public final Lcqw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcqn;


# static fields
.field public static final synthetic e:I

.field private static final f:Llph;


# instance fields
.field public final a:Lmar;

.field public final b:Lcrk;

.field public c:I

.field public final d:Lcqp;

.field private final g:Lihp;

.field private h:Lj$/util/Optional;

.field private volatile i:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcqw;->f:Llph;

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

.method public constructor <init>(Lcrk;Lmar;Lcqp;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lcqw;

    .line 5
    .line 6
    invoke-static {v0}, Lihp;->a(Ljava/lang/Class;)Lihp;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcqw;->g:Lihp;

    .line 11
    .line 12
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcqw;->h:Lj$/util/Optional;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-boolean v0, p0, Lcqw;->i:Z

    .line 20
    .line 21
    iput-object p1, p0, Lcqw;->b:Lcrk;

    .line 22
    .line 23
    iput-object p2, p0, Lcqw;->a:Lmar;

    .line 24
    .line 25
    iput-object p3, p0, Lcqw;->d:Lcqp;

    .line 26
    .line 27
    return-void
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

.method private static c(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->lastIndexOf(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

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

.method private static d(Ljava/lang/String;Ljava/lang/String;I)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p1, v0, p2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p1, p2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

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
.method public final a()Lman;
    .locals 5

    .line 1
    sget-object v0, Lcqw;->f:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "initialize"

    .line 10
    .line 11
    const/16 v2, 0x36

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/punctuation/impl/TextPunctuationSessionImpl"

    .line 14
    .line 15
    const-string v4, "TextPunctuationSessionImpl.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "Starting to initialize TextPunctuationSessionImpl"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance v0, Lcqt;

    .line 29
    .line 30
    invoke-direct {v0, p0}, Lcqt;-><init>(Lcqw;)V

    .line 31
    .line 32
    .line 33
    iget-object p0, p0, Lcqw;->g:Lihp;

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Lihp;->b(Llab;)Lman;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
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

.method public final b(Ljava/lang/String;Z)Ljava/lang/String;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcqw;->g:Lihp;

    .line 6
    .line 7
    invoke-virtual {v2}, Lihp;->f()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_1c

    .line 12
    .line 13
    invoke-static/range {p1 .. p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    goto/16 :goto_e

    .line 20
    .line 21
    :cond_0
    const/4 v2, -0x1

    .line 22
    const/4 v3, 0x0

    .line 23
    if-eqz p2, :cond_4

    .line 24
    .line 25
    iget-object v4, v0, Lcqw;->h:Lj$/util/Optional;

    .line 26
    .line 27
    invoke-virtual {v4}, Lj$/util/Optional;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-static/range {p1 .. p1}, Lcqw;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    iget-object v5, v0, Lcqw;->h:Lj$/util/Optional;

    .line 39
    .line 40
    invoke-virtual {v5}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    check-cast v5, Lcqu;

    .line 45
    .line 46
    iget-object v5, v5, Lcqu;->a:Ljava/lang/String;

    .line 47
    .line 48
    invoke-static {v5}, Lcqw;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-nez v4, :cond_2

    .line 57
    .line 58
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    iget-object v4, v0, Lcqw;->h:Lj$/util/Optional;

    .line 64
    .line 65
    invoke-virtual {v4}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    check-cast v4, Lcqu;

    .line 70
    .line 71
    iget-object v4, v4, Lcqu;->b:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    add-int/2addr v5, v2

    .line 82
    invoke-virtual {v4, v5}, Ljava/lang/String;->charAt(I)C

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    const-string v6, " "

    .line 87
    .line 88
    invoke-virtual {v1, v6}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    invoke-static {v3, v6}, Ljava/lang/Math;->max(II)I

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    invoke-virtual {v1, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    invoke-static {v4}, Lcqw;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    sget-object v7, Lcqo;->a:Llhz;

    .line 117
    .line 118
    invoke-static {v5}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 119
    .line 120
    .line 121
    move-result-object v8

    .line 122
    invoke-virtual {v7, v8}, Llhz;->contains(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v7

    .line 126
    invoke-virtual {v4, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    if-eqz v7, :cond_3

    .line 131
    .line 132
    new-instance v6, Ljava/lang/StringBuilder;

    .line 133
    .line 134
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    :cond_3
    invoke-static {v4}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    goto :goto_1

    .line 152
    :cond_4
    :goto_0
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    :goto_1
    invoke-virtual {v4}, Lj$/util/Optional;->isPresent()Z

    .line 157
    .line 158
    .line 159
    move-result v5

    .line 160
    if-eqz v5, :cond_5

    .line 161
    .line 162
    invoke-virtual {v4}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    goto/16 :goto_c

    .line 167
    .line 168
    :cond_5
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    .line 169
    .line 170
    .line 171
    move-result v4

    .line 172
    iget v5, v0, Lcqw;->c:I

    .line 173
    .line 174
    sub-int/2addr v4, v5

    .line 175
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 176
    .line 177
    .line 178
    move-result v4

    .line 179
    if-nez v4, :cond_6

    .line 180
    .line 181
    new-instance v4, Lcqv;

    .line 182
    .line 183
    const-string v5, ""

    .line 184
    .line 185
    invoke-direct {v4, v5, v1}, Lcqv;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    goto/16 :goto_7

    .line 189
    .line 190
    :cond_6
    iget-object v5, v0, Lcqw;->h:Lj$/util/Optional;

    .line 191
    .line 192
    invoke-virtual {v5}, Lj$/util/Optional;->isEmpty()Z

    .line 193
    .line 194
    .line 195
    move-result v5

    .line 196
    if-eqz v5, :cond_7

    .line 197
    .line 198
    invoke-virtual {v1, v3, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v5

    .line 202
    invoke-virtual {v1, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    new-instance v6, Lcqv;

    .line 207
    .line 208
    invoke-direct {v6, v5, v4}, Lcqv;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    :goto_2
    move-object v4, v6

    .line 212
    goto/16 :goto_7

    .line 213
    .line 214
    :cond_7
    iget-object v5, v0, Lcqw;->h:Lj$/util/Optional;

    .line 215
    .line 216
    invoke-virtual {v5}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    check-cast v5, Lcqu;

    .line 221
    .line 222
    iget-object v5, v5, Lcqu;->b:Ljava/lang/String;

    .line 223
    .line 224
    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v5

    .line 228
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 229
    .line 230
    .line 231
    move-result v6

    .line 232
    add-int/lit8 v6, v6, -0x3

    .line 233
    .line 234
    :goto_3
    if-lt v6, v4, :cond_9

    .line 235
    .line 236
    sget-object v7, Lcqo;->b:Llhz;

    .line 237
    .line 238
    invoke-virtual {v5, v6}, Ljava/lang/String;->charAt(I)C

    .line 239
    .line 240
    .line 241
    move-result v8

    .line 242
    invoke-static {v8}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 243
    .line 244
    .line 245
    move-result-object v8

    .line 246
    invoke-virtual {v7, v8}, Llhz;->contains(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result v7

    .line 250
    if-eqz v7, :cond_8

    .line 251
    .line 252
    add-int/lit8 v6, v6, 0x2

    .line 253
    .line 254
    goto :goto_4

    .line 255
    :cond_8
    add-int/lit8 v6, v6, -0x1

    .line 256
    .line 257
    goto :goto_3

    .line 258
    :cond_9
    move v6, v2

    .line 259
    :goto_4
    iget-object v7, v0, Lcqw;->h:Lj$/util/Optional;

    .line 260
    .line 261
    invoke-virtual {v7}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v7

    .line 265
    check-cast v7, Lcqu;

    .line 266
    .line 267
    iget-object v7, v7, Lcqu;->a:Ljava/lang/String;

    .line 268
    .line 269
    if-lez v6, :cond_c

    .line 270
    .line 271
    move v8, v3

    .line 272
    move v9, v8

    .line 273
    :goto_5
    if-ge v8, v6, :cond_b

    .line 274
    .line 275
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 276
    .line 277
    .line 278
    move-result v10

    .line 279
    if-ge v8, v10, :cond_b

    .line 280
    .line 281
    sget-object v10, Lcqo;->a:Llhz;

    .line 282
    .line 283
    invoke-virtual {v5, v8}, Ljava/lang/String;->charAt(I)C

    .line 284
    .line 285
    .line 286
    move-result v11

    .line 287
    invoke-static {v11}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 288
    .line 289
    .line 290
    move-result-object v11

    .line 291
    invoke-virtual {v10, v11}, Llhz;->contains(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v10

    .line 295
    if-eqz v10, :cond_a

    .line 296
    .line 297
    add-int/lit8 v9, v9, 0x1

    .line 298
    .line 299
    :cond_a
    add-int/lit8 v8, v8, 0x1

    .line 300
    .line 301
    goto :goto_5

    .line 302
    :cond_b
    sub-int v8, v6, v9

    .line 303
    .line 304
    if-lt v8, v4, :cond_c

    .line 305
    .line 306
    invoke-static {v7, v1, v8}, Lcqw;->d(Ljava/lang/String;Ljava/lang/String;I)Z

    .line 307
    .line 308
    .line 309
    move-result v9

    .line 310
    if-eqz v9, :cond_c

    .line 311
    .line 312
    invoke-virtual {v5, v3, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v4

    .line 316
    invoke-virtual {v1, v8}, Ljava/lang/String;->charAt(I)C

    .line 317
    .line 318
    .line 319
    move-result v5

    .line 320
    invoke-static {v5}, Ljava/lang/Character;->toUpperCase(C)C

    .line 321
    .line 322
    .line 323
    move-result v5

    .line 324
    add-int/lit8 v8, v8, 0x1

    .line 325
    .line 326
    invoke-virtual {v1, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v6

    .line 330
    new-instance v7, Ljava/lang/StringBuilder;

    .line 331
    .line 332
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 333
    .line 334
    .line 335
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 336
    .line 337
    .line 338
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 339
    .line 340
    .line 341
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v5

    .line 345
    new-instance v6, Lcqv;

    .line 346
    .line 347
    invoke-direct {v6, v4, v5}, Lcqv;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 348
    .line 349
    .line 350
    goto/16 :goto_2

    .line 351
    .line 352
    :cond_c
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 353
    .line 354
    .line 355
    move-result v5

    .line 356
    if-lt v5, v4, :cond_f

    .line 357
    .line 358
    invoke-static {v7, v1, v4}, Lcqw;->d(Ljava/lang/String;Ljava/lang/String;I)Z

    .line 359
    .line 360
    .line 361
    move-result v5

    .line 362
    if-eqz v5, :cond_f

    .line 363
    .line 364
    iget-object v5, v0, Lcqw;->h:Lj$/util/Optional;

    .line 365
    .line 366
    invoke-virtual {v5}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v5

    .line 370
    check-cast v5, Lcqu;

    .line 371
    .line 372
    iget-object v5, v5, Lcqu;->b:Ljava/lang/String;

    .line 373
    .line 374
    move v6, v3

    .line 375
    move v7, v6

    .line 376
    :goto_6
    if-ge v6, v4, :cond_e

    .line 377
    .line 378
    add-int v8, v6, v7

    .line 379
    .line 380
    sget-object v9, Lcqo;->a:Llhz;

    .line 381
    .line 382
    invoke-virtual {v5, v8}, Ljava/lang/String;->charAt(I)C

    .line 383
    .line 384
    .line 385
    move-result v8

    .line 386
    invoke-static {v8}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 387
    .line 388
    .line 389
    move-result-object v8

    .line 390
    invoke-virtual {v9, v8}, Llhz;->contains(Ljava/lang/Object;)Z

    .line 391
    .line 392
    .line 393
    move-result v8

    .line 394
    if-eqz v8, :cond_d

    .line 395
    .line 396
    add-int/lit8 v7, v7, 0x1

    .line 397
    .line 398
    :cond_d
    add-int/lit8 v6, v6, 0x1

    .line 399
    .line 400
    goto :goto_6

    .line 401
    :cond_e
    add-int/2addr v7, v4

    .line 402
    invoke-virtual {v5, v3, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v5

    .line 406
    invoke-virtual {v1, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v4

    .line 410
    new-instance v6, Lcqv;

    .line 411
    .line 412
    invoke-direct {v6, v5, v4}, Lcqv;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    goto/16 :goto_2

    .line 416
    .line 417
    :cond_f
    invoke-virtual {v1, v3, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v5

    .line 421
    invoke-virtual {v1, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v4

    .line 425
    new-instance v6, Lcqv;

    .line 426
    .line 427
    invoke-direct {v6, v5, v4}, Lcqv;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    goto/16 :goto_2

    .line 431
    .line 432
    :goto_7
    iget-object v5, v0, Lcqw;->d:Lcqp;

    .line 433
    .line 434
    move v6, v3

    .line 435
    :goto_8
    iget-object v7, v4, Lcqv;->b:Ljava/lang/String;

    .line 436
    .line 437
    const-string v8, " "

    .line 438
    .line 439
    invoke-virtual {v7, v8}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object v7

    .line 443
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 444
    .line 445
    .line 446
    move-result v8

    .line 447
    if-ge v6, v8, :cond_10

    .line 448
    .line 449
    invoke-virtual {v7, v6}, Ljava/lang/String;->charAt(I)C

    .line 450
    .line 451
    .line 452
    move-result v7

    .line 453
    iget-object v8, v5, Lcqp;->c:[I

    .line 454
    .line 455
    iget-object v9, v5, Lcqp;->d:Llgy;

    .line 456
    .line 457
    invoke-static {v7}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 458
    .line 459
    .line 460
    move-result-object v7

    .line 461
    iget v10, v5, Lcqp;->f:I

    .line 462
    .line 463
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 464
    .line 465
    .line 466
    move-result-object v10

    .line 467
    invoke-virtual {v9, v7, v10}, Llgy;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 468
    .line 469
    .line 470
    move-result-object v7

    .line 471
    check-cast v7, Ljava/lang/Integer;

    .line 472
    .line 473
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 474
    .line 475
    .line 476
    move-result v7

    .line 477
    aput v7, v8, v6

    .line 478
    .line 479
    add-int/lit8 v6, v6, 0x1

    .line 480
    .line 481
    goto :goto_8

    .line 482
    :cond_10
    iget-object v6, v5, Lcqp;->c:[I

    .line 483
    .line 484
    array-length v8, v6

    .line 485
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 486
    .line 487
    .line 488
    move-result v9

    .line 489
    if-le v8, v9, :cond_11

    .line 490
    .line 491
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 492
    .line 493
    .line 494
    move-result v9

    .line 495
    invoke-static {v6, v9, v8, v3}, Ljava/util/Arrays;->fill([IIII)V

    .line 496
    .line 497
    .line 498
    :cond_11
    iget-object v6, v5, Lcqp;->a:Ljava/lang/Object;

    .line 499
    .line 500
    monitor-enter v6

    .line 501
    :try_start_0
    iget-object v8, v5, Lcqp;->g:Lpaq;

    .line 502
    .line 503
    iget-object v9, v5, Lcqp;->c:[I

    .line 504
    .line 505
    iget-object v10, v5, Lcqp;->b:[[[F

    .line 506
    .line 507
    invoke-virtual {v8, v9, v10}, Lpaq;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 508
    .line 509
    .line 510
    monitor-exit v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 511
    new-instance v6, Ljava/lang/StringBuilder;

    .line 512
    .line 513
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 514
    .line 515
    .line 516
    move v8, v3

    .line 517
    :goto_9
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 518
    .line 519
    .line 520
    move-result v9

    .line 521
    if-ge v8, v9, :cond_18

    .line 522
    .line 523
    invoke-virtual {v7, v8}, Ljava/lang/String;->charAt(I)C

    .line 524
    .line 525
    .line 526
    move-result v9

    .line 527
    const/16 v10, 0x20

    .line 528
    .line 529
    if-ne v9, v10, :cond_16

    .line 530
    .line 531
    iget-object v9, v5, Lcqp;->e:[C

    .line 532
    .line 533
    iget-object v11, v5, Lcqp;->b:[[[F

    .line 534
    .line 535
    aget-object v11, v11, v3

    .line 536
    .line 537
    aget-object v11, v11, v8

    .line 538
    .line 539
    const/high16 v12, -0x40800000    # -1.0f

    .line 540
    .line 541
    move v13, v3

    .line 542
    move v14, v13

    .line 543
    :goto_a
    array-length v15, v11

    .line 544
    if-ge v13, v15, :cond_14

    .line 545
    .line 546
    aget v15, v11, v13

    .line 547
    .line 548
    cmpl-float v16, v15, v12

    .line 549
    .line 550
    if-lez v16, :cond_12

    .line 551
    .line 552
    move v14, v13

    .line 553
    :cond_12
    if-lez v16, :cond_13

    .line 554
    .line 555
    move v12, v15

    .line 556
    :cond_13
    add-int/lit8 v13, v13, 0x1

    .line 557
    .line 558
    goto :goto_a

    .line 559
    :cond_14
    aget-char v9, v9, v14

    .line 560
    .line 561
    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 562
    .line 563
    .line 564
    sget-object v11, Lcqo;->a:Llhz;

    .line 565
    .line 566
    invoke-static {v9}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 567
    .line 568
    .line 569
    move-result-object v9

    .line 570
    invoke-virtual {v11, v9}, Llhz;->contains(Ljava/lang/Object;)Z

    .line 571
    .line 572
    .line 573
    move-result v11

    .line 574
    if-eqz v11, :cond_15

    .line 575
    .line 576
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 577
    .line 578
    .line 579
    :cond_15
    sget-object v10, Lcqo;->b:Llhz;

    .line 580
    .line 581
    invoke-virtual {v10, v9}, Llhz;->contains(Ljava/lang/Object;)Z

    .line 582
    .line 583
    .line 584
    move-result v9

    .line 585
    if-eqz v9, :cond_17

    .line 586
    .line 587
    add-int/lit8 v9, v8, 0x1

    .line 588
    .line 589
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 590
    .line 591
    .line 592
    move-result v10

    .line 593
    if-ge v9, v10, :cond_17

    .line 594
    .line 595
    invoke-virtual {v7, v9}, Ljava/lang/String;->charAt(I)C

    .line 596
    .line 597
    .line 598
    move-result v8

    .line 599
    invoke-static {v8}, Ljava/lang/Character;->toUpperCase(C)C

    .line 600
    .line 601
    .line 602
    move-result v8

    .line 603
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 604
    .line 605
    .line 606
    move v8, v9

    .line 607
    goto :goto_b

    .line 608
    :cond_16
    invoke-virtual {v7, v8}, Ljava/lang/String;->charAt(I)C

    .line 609
    .line 610
    .line 611
    move-result v9

    .line 612
    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 613
    .line 614
    .line 615
    :cond_17
    :goto_b
    add-int/lit8 v8, v8, 0x1

    .line 616
    .line 617
    goto :goto_9

    .line 618
    :cond_18
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 619
    .line 620
    .line 621
    move-result-object v5

    .line 622
    iget-object v6, v4, Lcqv;->a:Ljava/lang/String;

    .line 623
    .line 624
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 625
    .line 626
    .line 627
    move-result v6

    .line 628
    if-nez v6, :cond_19

    .line 629
    .line 630
    iget-object v4, v4, Lcqv;->a:Ljava/lang/String;

    .line 631
    .line 632
    invoke-virtual {v4, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 633
    .line 634
    .line 635
    move-result-object v4

    .line 636
    goto :goto_c

    .line 637
    :cond_19
    move-object v4, v5

    .line 638
    :goto_c
    check-cast v4, Ljava/lang/String;

    .line 639
    .line 640
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 641
    .line 642
    .line 643
    move-result-object v4

    .line 644
    if-eqz p2, :cond_1a

    .line 645
    .line 646
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 647
    .line 648
    .line 649
    move-result v5

    .line 650
    if-nez v5, :cond_1a

    .line 651
    .line 652
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 653
    .line 654
    .line 655
    move-result v5

    .line 656
    add-int/2addr v5, v2

    .line 657
    invoke-virtual {v4, v5}, Ljava/lang/String;->charAt(I)C

    .line 658
    .line 659
    .line 660
    move-result v5

    .line 661
    sget-object v6, Lcqo;->a:Llhz;

    .line 662
    .line 663
    invoke-static {v5}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 664
    .line 665
    .line 666
    move-result-object v5

    .line 667
    invoke-virtual {v6, v5}, Llhz;->contains(Ljava/lang/Object;)Z

    .line 668
    .line 669
    .line 670
    move-result v5

    .line 671
    if-eqz v5, :cond_1a

    .line 672
    .line 673
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 674
    .line 675
    .line 676
    move-result v5

    .line 677
    add-int/2addr v5, v2

    .line 678
    invoke-virtual {v4, v3, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 679
    .line 680
    .line 681
    move-result-object v4

    .line 682
    :cond_1a
    if-eqz p2, :cond_1b

    .line 683
    .line 684
    new-instance v2, Lcqu;

    .line 685
    .line 686
    invoke-direct {v2, v1, v4}, Lcqu;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 687
    .line 688
    .line 689
    invoke-static {v2}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 690
    .line 691
    .line 692
    move-result-object v1

    .line 693
    iput-object v1, v0, Lcqw;->h:Lj$/util/Optional;

    .line 694
    .line 695
    goto :goto_d

    .line 696
    :cond_1b
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 697
    .line 698
    .line 699
    move-result-object v1

    .line 700
    iput-object v1, v0, Lcqw;->h:Lj$/util/Optional;

    .line 701
    .line 702
    :goto_d
    return-object v4

    .line 703
    :catchall_0
    move-exception v0

    .line 704
    :try_start_1
    monitor-exit v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 705
    throw v0

    .line 706
    :cond_1c
    :goto_e
    return-object v1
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
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
.end method

.method public final declared-synchronized close()V
    .locals 8

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcqw;->i:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sget-object v0, Lcqw;->f:Llph;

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
    const-string v1, "TextPunctuationSessionImpl.java"

    .line 15
    .line 16
    const-string v2, "com/google/android/apps/miphone/aiai/captions/punctuation/impl/TextPunctuationSessionImpl"

    .line 17
    .line 18
    const-string v3, "close"

    .line 19
    .line 20
    const/16 v4, 0x6b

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
    const-string v1, "close(): Already closed punctuation session"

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
    sget-object v0, Lcqw;->f:Llph;

    .line 36
    .line 37
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Llpe;

    .line 42
    .line 43
    const-string v1, "TextPunctuationSessionImpl.java"

    .line 44
    .line 45
    const-string v2, "com/google/android/apps/miphone/aiai/captions/punctuation/impl/TextPunctuationSessionImpl"

    .line 46
    .line 47
    const-string v3, "close"

    .line 48
    .line 49
    const/16 v4, 0x6e

    .line 50
    .line 51
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Llpe;

    .line 56
    .line 57
    const-string v1, "close(): closing punctuation session"

    .line 58
    .line 59
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    const/4 v0, 0x1

    .line 63
    iput-boolean v0, p0, Lcqw;->i:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    .line 65
    :try_start_2
    iget-object v0, p0, Lcqw;->d:Lcqp;

    .line 66
    .line 67
    invoke-virtual {v0}, Lcqp;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 68
    .line 69
    .line 70
    monitor-exit p0

    .line 71
    return-void

    .line 72
    :catch_0
    move-exception v0

    .line 73
    move-object v7, v0

    .line 74
    :try_start_3
    sget-object v0, Lcqw;->f:Llph;

    .line 75
    .line 76
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    const-string v2, "close(): Failed to close punctuation predictor."

    .line 81
    .line 82
    const-string v6, "TextPunctuationSessionImpl.java"

    .line 83
    .line 84
    const-string v3, "com/google/android/apps/miphone/aiai/captions/punctuation/impl/TextPunctuationSessionImpl"

    .line 85
    .line 86
    const-string v4, "close"

    .line 87
    .line 88
    const/16 v5, 0x74

    .line 89
    .line 90
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 91
    .line 92
    .line 93
    monitor-exit p0

    .line 94
    return-void

    .line 95
    :catchall_0
    move-exception v0

    .line 96
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 97
    throw v0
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
