.class public final Lfqy;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lfqr;


# static fields
.field private static final a:Llph;


# instance fields
.field private final b:Ljava/lang/Object;

.field private final c:Ljava/util/Map;

.field private final d:Landroid/util/LruCache;

.field private e:Ljava/lang/String;

.field private final f:Lftc;

.field private final g:Lfqf;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflo;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lfqy;->a:Llph;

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

.method public constructor <init>(Lftc;Lfqf;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/util/LruCache;

    .line 5
    .line 6
    const/16 v1, 0x10

    .line 7
    .line 8
    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lfqy;->d:Landroid/util/LruCache;

    .line 12
    .line 13
    iput-object p1, p0, Lfqy;->f:Lftc;

    .line 14
    .line 15
    iput-object p2, p0, Lfqy;->g:Lfqf;

    .line 16
    .line 17
    new-instance p1, Lfqu;

    .line 18
    .line 19
    invoke-direct {p1}, Lfqu;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lfqy;->c:Ljava/util/Map;

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    iput-object p1, p0, Lfqy;->e:Ljava/lang/String;

    .line 26
    .line 27
    new-instance p1, Ljava/lang/Object;

    .line 28
    .line 29
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lfqy;->b:Ljava/lang/Object;

    .line 33
    .line 34
    return-void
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
.method public final a(Landroid/content/ComponentName;JLjava/lang/String;)V
    .locals 8

    .line 1
    new-instance v7, Lfqv;

    .line 2
    .line 3
    iget-object v1, p0, Lfqy;->f:Lftc;

    .line 4
    .line 5
    iget-object v2, p0, Lfqy;->g:Lfqf;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    move-object v0, v7

    .line 12
    move-wide v4, p2

    .line 13
    move-object v6, p4

    .line 14
    invoke-direct/range {v0 .. v6}, Lfqv;-><init>(Lftc;Lfqf;Ljava/lang/String;JLjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget-object p1, Lfqy;->a:Llph;

    .line 18
    .line 19
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const-string p2, "MatchmakerSessionLoggerImpl.java"

    .line 24
    .line 25
    const-string p3, "com/google/android/apps/miphone/aiai/matchmaker/logging/impl/MatchmakerSessionLoggerImpl"

    .line 26
    .line 27
    const-string v0, "cacheSession"

    .line 28
    .line 29
    const/16 v1, 0x43

    .line 30
    .line 31
    invoke-interface {p1, p3, v0, v1, p2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Llpe;

    .line 36
    .line 37
    const-string p2, "Caching SessionInfo for sessionId=%s"

    .line 38
    .line 39
    invoke-interface {p1, p2, p4}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lfqy;->b:Ljava/lang/Object;

    .line 43
    .line 44
    monitor-enter p1

    .line 45
    :try_start_0
    invoke-static {p4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    if-nez p2, :cond_1

    .line 50
    .line 51
    const-string p2, "null_session_id"

    .line 52
    .line 53
    invoke-virtual {p4, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    if-eqz p2, :cond_0

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    iget-object p0, p0, Lfqy;->c:Ljava/util/Map;

    .line 61
    .line 62
    invoke-interface {p0, p4, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    monitor-exit p1

    .line 66
    return-void

    .line 67
    :cond_1
    :goto_0
    monitor-exit p1

    .line 68
    return-void

    .line 69
    :catchall_0
    move-exception p0

    .line 70
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 71
    throw p0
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

.method public final b(JLjava/lang/String;Lfoc;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v8, p3

    .line 4
    .line 5
    move-object/from16 v9, p4

    .line 6
    .line 7
    iget v1, v9, Lfoc;->c:I

    .line 8
    .line 9
    invoke-static {v1}, Ldor;->ad(I)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_18

    .line 14
    .line 15
    add-int/lit8 v2, v2, -0x1

    .line 16
    .line 17
    const/16 v3, 0xa

    .line 18
    .line 19
    const/4 v11, 0x2

    .line 20
    const/4 v4, 0x1

    .line 21
    const/16 v12, 0x8

    .line 22
    .line 23
    const/4 v13, 0x7

    .line 24
    if-eq v2, v4, :cond_4

    .line 25
    .line 26
    if-eq v2, v11, :cond_2

    .line 27
    .line 28
    const/4 v5, 0x4

    .line 29
    if-eq v2, v5, :cond_0

    .line 30
    .line 31
    const-string v1, "null_session_id"

    .line 32
    .line 33
    goto :goto_3

    .line 34
    :cond_0
    if-ne v1, v3, :cond_1

    .line 35
    .line 36
    iget-object v1, v9, Lfoc;->d:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, Lfol;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    sget-object v1, Lfol;->a:Lfol;

    .line 42
    .line 43
    :goto_0
    iget-object v1, v1, Lfol;->e:Ljava/lang/String;

    .line 44
    .line 45
    invoke-static {v1}, Lftc;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    goto :goto_3

    .line 50
    :cond_2
    if-ne v1, v12, :cond_3

    .line 51
    .line 52
    iget-object v1, v9, Lfoc;->d:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v1, Lfnw;

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    sget-object v1, Lfnw;->a:Lfnw;

    .line 58
    .line 59
    :goto_1
    iget-object v1, v1, Lfnw;->k:Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {v1}, Lftc;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    goto :goto_3

    .line 66
    :cond_4
    if-ne v1, v13, :cond_5

    .line 67
    .line 68
    iget-object v1, v9, Lfoc;->d:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v1, Lfok;

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_5
    sget-object v1, Lfok;->a:Lfok;

    .line 74
    .line 75
    :goto_2
    iget-object v1, v1, Lfok;->i:Ljava/lang/String;

    .line 76
    .line 77
    invoke-static {v1}, Lftc;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    :goto_3
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-nez v2, :cond_7

    .line 86
    .line 87
    const-string v2, "null_session_id"

    .line 88
    .line 89
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-nez v2, :cond_7

    .line 94
    .line 95
    iget v2, v9, Lfoc;->c:I

    .line 96
    .line 97
    if-ne v2, v3, :cond_7

    .line 98
    .line 99
    iget-object v2, v9, Lfoc;->d:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v2, Lfol;

    .line 102
    .line 103
    iget-object v2, v2, Lfol;->f:Ljava/lang/String;

    .line 104
    .line 105
    sget-object v3, Lfqx;->a:Ljava/util/regex/Pattern;

    .line 106
    .line 107
    invoke-virtual {v3, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    const-string v3, ""

    .line 112
    .line 113
    invoke-virtual {v2, v3}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-static {v2}, Landroid/content/ComponentName;->unflattenFromString(Ljava/lang/String;)Landroid/content/ComponentName;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    if-eqz v2, :cond_7

    .line 122
    .line 123
    invoke-virtual {v2}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    if-ne v4, v3, :cond_6

    .line 132
    .line 133
    const-string v2, "UNKNOWN_PACKAGE_NAME"

    .line 134
    .line 135
    :cond_6
    iget-object v3, v0, Lfqy;->d:Landroid/util/LruCache;

    .line 136
    .line 137
    invoke-virtual {v3, v1, v2}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    :cond_7
    iget-object v2, v0, Lfqy;->d:Landroid/util/LruCache;

    .line 141
    .line 142
    invoke-virtual {v2, v1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    move-object v4, v1

    .line 147
    check-cast v4, Ljava/lang/String;

    .line 148
    .line 149
    iget-object v1, v0, Lfqy;->c:Ljava/util/Map;

    .line 150
    .line 151
    invoke-interface {v1, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    if-nez v1, :cond_8

    .line 156
    .line 157
    sget-object v1, Lfqy;->a:Llph;

    .line 158
    .line 159
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    const-string v2, "MatchmakerSessionLoggerImpl.java"

    .line 164
    .line 165
    const-string v3, "com/google/android/apps/miphone/aiai/matchmaker/logging/impl/MatchmakerSessionLoggerImpl"

    .line 166
    .line 167
    const-string v5, "logFeedback"

    .line 168
    .line 169
    const/16 v6, 0x68

    .line 170
    .line 171
    invoke-interface {v1, v3, v5, v6, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    check-cast v1, Llpe;

    .line 176
    .line 177
    const-string v2, "No SessionInfo in cache for sessionId=%s"

    .line 178
    .line 179
    invoke-interface {v1, v2, v8}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    :cond_8
    iget-object v14, v0, Lfqy;->b:Ljava/lang/Object;

    .line 183
    .line 184
    monitor-enter v14

    .line 185
    :try_start_0
    iget-object v1, v0, Lfqy;->e:Ljava/lang/String;

    .line 186
    .line 187
    if-eqz v1, :cond_9

    .line 188
    .line 189
    invoke-virtual {v8, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    if-nez v1, :cond_9

    .line 194
    .line 195
    iget-object v1, v0, Lfqy;->c:Ljava/util/Map;

    .line 196
    .line 197
    iget-object v2, v0, Lfqy;->e:Ljava/lang/String;

    .line 198
    .line 199
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    check-cast v1, Lfqv;

    .line 204
    .line 205
    move-object v15, v1

    .line 206
    goto :goto_4

    .line 207
    :cond_9
    const/4 v15, 0x0

    .line 208
    :goto_4
    iget-object v7, v0, Lfqy;->c:Ljava/util/Map;

    .line 209
    .line 210
    new-instance v5, Lfqv;

    .line 211
    .line 212
    iget-object v2, v0, Lfqy;->f:Lftc;

    .line 213
    .line 214
    iget-object v3, v0, Lfqy;->g:Lfqf;

    .line 215
    .line 216
    move-object v1, v5

    .line 217
    move-object v10, v5

    .line 218
    move-wide/from16 v5, p1

    .line 219
    .line 220
    move-object v13, v7

    .line 221
    move-object/from16 v7, p3

    .line 222
    .line 223
    invoke-direct/range {v1 .. v7}, Lfqv;-><init>(Lftc;Lfqf;Ljava/lang/String;JLjava/lang/String;)V

    .line 224
    .line 225
    .line 226
    invoke-static {v13, v8, v10}, Lj$/util/Map$-EL;->getOrDefault(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    check-cast v1, Lfqv;

    .line 231
    .line 232
    invoke-static/range {p3 .. p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 233
    .line 234
    .line 235
    move-result v2

    .line 236
    if-nez v2, :cond_a

    .line 237
    .line 238
    const-string v2, "null_session_id"

    .line 239
    .line 240
    invoke-virtual {v8, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result v2

    .line 244
    if-nez v2, :cond_a

    .line 245
    .line 246
    iget-object v2, v0, Lfqy;->c:Ljava/util/Map;

    .line 247
    .line 248
    invoke-interface {v2, v8, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    :cond_a
    iput-object v8, v0, Lfqy;->e:Ljava/lang/String;

    .line 252
    .line 253
    monitor-exit v14
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 254
    iget-object v2, v1, Lfqv;->a:Ljava/lang/Object;

    .line 255
    .line 256
    monitor-enter v2

    .line 257
    :try_start_1
    sget-object v0, Lfqx;->a:Ljava/util/regex/Pattern;

    .line 258
    .line 259
    iget v0, v9, Lfoc;->c:I

    .line 260
    .line 261
    invoke-static {v0}, Ldor;->ad(I)I

    .line 262
    .line 263
    .line 264
    move-result v3

    .line 265
    const/4 v4, 0x3

    .line 266
    if-ne v3, v4, :cond_e

    .line 267
    .line 268
    if-ne v0, v12, :cond_b

    .line 269
    .line 270
    iget-object v0, v9, Lfoc;->d:Ljava/lang/Object;

    .line 271
    .line 272
    check-cast v0, Lfnw;

    .line 273
    .line 274
    goto :goto_5

    .line 275
    :cond_b
    sget-object v0, Lfnw;->a:Lfnw;

    .line 276
    .line 277
    :goto_5
    invoke-static {v0}, Lfqx;->c(Lfnw;)Z

    .line 278
    .line 279
    .line 280
    move-result v0

    .line 281
    if-eqz v0, :cond_e

    .line 282
    .line 283
    iget v0, v9, Lfoc;->c:I

    .line 284
    .line 285
    if-ne v0, v12, :cond_c

    .line 286
    .line 287
    iget-object v0, v9, Lfoc;->d:Ljava/lang/Object;

    .line 288
    .line 289
    check-cast v0, Lfnw;

    .line 290
    .line 291
    goto :goto_6

    .line 292
    :cond_c
    sget-object v0, Lfnw;->a:Lfnw;

    .line 293
    .line 294
    :goto_6
    iget-object v0, v0, Lfnw;->f:Lfou;

    .line 295
    .line 296
    if-nez v0, :cond_d

    .line 297
    .line 298
    sget-object v0, Lfou;->a:Lfou;

    .line 299
    .line 300
    :cond_d
    iget-object v3, v1, Lfqv;->b:Ljava/util/Map;

    .line 301
    .line 302
    iget-object v4, v0, Lfou;->c:Ljava/lang/String;

    .line 303
    .line 304
    invoke-interface {v3, v4, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    iget-object v0, v1, Lfqv;->c:Lfoz;

    .line 308
    .line 309
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 310
    .line 311
    .line 312
    move-result-object v3

    .line 313
    invoke-static {v9, v0, v3}, Lfqx;->a(Lfoc;Lfoz;Ljava/util/Collection;)Lfoc;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    iput-object v9, v1, Lfqv;->d:Lfoc;

    .line 318
    .line 319
    const/4 v10, 0x0

    .line 320
    goto :goto_c

    .line 321
    :cond_e
    iget v0, v9, Lfoc;->c:I

    .line 322
    .line 323
    invoke-static {v0}, Ldor;->ad(I)I

    .line 324
    .line 325
    .line 326
    move-result v3

    .line 327
    if-ne v3, v11, :cond_16

    .line 328
    .line 329
    const/4 v3, 0x7

    .line 330
    if-ne v0, v3, :cond_f

    .line 331
    .line 332
    iget-object v0, v9, Lfoc;->d:Ljava/lang/Object;

    .line 333
    .line 334
    check-cast v0, Lfok;

    .line 335
    .line 336
    goto :goto_7

    .line 337
    :cond_f
    sget-object v0, Lfok;->a:Lfok;

    .line 338
    .line 339
    :goto_7
    iget v0, v0, Lfok;->f:I

    .line 340
    .line 341
    invoke-static {v0}, Ldor;->D(I)I

    .line 342
    .line 343
    .line 344
    move-result v0

    .line 345
    if-nez v0, :cond_10

    .line 346
    .line 347
    goto :goto_8

    .line 348
    :cond_10
    const/4 v3, 0x5

    .line 349
    if-eq v0, v3, :cond_13

    .line 350
    .line 351
    :goto_8
    iget v0, v9, Lfoc;->c:I

    .line 352
    .line 353
    const/4 v3, 0x7

    .line 354
    if-ne v0, v3, :cond_11

    .line 355
    .line 356
    iget-object v0, v9, Lfoc;->d:Ljava/lang/Object;

    .line 357
    .line 358
    check-cast v0, Lfok;

    .line 359
    .line 360
    goto :goto_9

    .line 361
    :cond_11
    sget-object v0, Lfok;->a:Lfok;

    .line 362
    .line 363
    :goto_9
    iget v0, v0, Lfok;->f:I

    .line 364
    .line 365
    invoke-static {v0}, Ldor;->D(I)I

    .line 366
    .line 367
    .line 368
    move-result v0

    .line 369
    if-nez v0, :cond_12

    .line 370
    .line 371
    goto :goto_b

    .line 372
    :cond_12
    if-ne v0, v12, :cond_16

    .line 373
    .line 374
    :cond_13
    iget v0, v9, Lfoc;->c:I

    .line 375
    .line 376
    const/4 v3, 0x7

    .line 377
    if-ne v0, v3, :cond_14

    .line 378
    .line 379
    iget-object v0, v9, Lfoc;->d:Ljava/lang/Object;

    .line 380
    .line 381
    check-cast v0, Lfok;

    .line 382
    .line 383
    goto :goto_a

    .line 384
    :cond_14
    sget-object v0, Lfok;->a:Lfok;

    .line 385
    .line 386
    :goto_a
    iget-object v0, v0, Lfok;->d:Lfoz;

    .line 387
    .line 388
    if-nez v0, :cond_15

    .line 389
    .line 390
    sget-object v0, Lfoz;->a:Lfoz;

    .line 391
    .line 392
    :cond_15
    iput-object v0, v1, Lfqv;->c:Lfoz;

    .line 393
    .line 394
    :cond_16
    :goto_b
    iget-object v0, v1, Lfqv;->c:Lfoz;

    .line 395
    .line 396
    iget-object v3, v1, Lfqv;->b:Ljava/util/Map;

    .line 397
    .line 398
    invoke-interface {v3}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 399
    .line 400
    .line 401
    move-result-object v3

    .line 402
    invoke-static {v9, v0, v3}, Lfqx;->a(Lfoc;Lfoz;Ljava/util/Collection;)Lfoc;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    invoke-virtual {v1}, Lfqv;->a()Lfoc;

    .line 407
    .line 408
    .line 409
    move-result-object v3

    .line 410
    const/4 v4, 0x0

    .line 411
    iput-object v4, v1, Lfqv;->d:Lfoc;

    .line 412
    .line 413
    move-object v10, v3

    .line 414
    :goto_c
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 415
    invoke-virtual {v1, v10}, Lfqv;->c(Lfoc;)V

    .line 416
    .line 417
    .line 418
    invoke-virtual {v1, v0}, Lfqv;->c(Lfoc;)V

    .line 419
    .line 420
    .line 421
    if-eqz v15, :cond_17

    .line 422
    .line 423
    invoke-virtual {v15}, Lfqv;->b()V

    .line 424
    .line 425
    .line 426
    :cond_17
    return-void

    .line 427
    :catchall_0
    move-exception v0

    .line 428
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 429
    throw v0

    .line 430
    :catchall_1
    move-exception v0

    .line 431
    :try_start_3
    monitor-exit v14
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 432
    throw v0

    .line 433
    :cond_18
    const/4 v0, 0x0

    .line 434
    throw v0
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
