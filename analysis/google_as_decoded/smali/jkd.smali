.class public final Ljkd;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field private static final a:Llob;


# instance fields
.field private final b:Ljkc;

.field private final c:I

.field private final d:J

.field private e:J

.field private f:J

.field private g:J

.field private final h:Lbdy;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "com/google/android/libraries/search/audio/core/timestamp/AudioTimestampAdjuster"

    .line 2
    .line 3
    invoke-static {v0}, Llob;->m(Ljava/lang/String;)Llob;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Ljkd;->a:Llob;

    .line 8
    .line 9
    return-void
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

.method public constructor <init>(Landroid/media/AudioRecord;Ljkc;)V
    .locals 5

    .line 1
    const-string v0, "audioRecord"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "audioInputParams"

    .line 7
    .line 8
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lbdy;

    .line 12
    .line 13
    invoke-direct {v1, p1}, Lbdy;-><init>(Landroid/media/AudioRecord;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Ljkd;->h:Lbdy;

    .line 23
    .line 24
    iput-object p2, p0, Ljkd;->b:Ljkc;

    .line 25
    .line 26
    const p1, 0x3b9aca00

    .line 27
    .line 28
    .line 29
    iget v0, p2, Ljkc;->c:I

    .line 30
    .line 31
    div-int/2addr p1, v0

    .line 32
    iput p1, p0, Ljkd;->c:I

    .line 33
    .line 34
    iget-object p1, p2, Ljkc;->f:Ljkb;

    .line 35
    .line 36
    if-nez p1, :cond_0

    .line 37
    .line 38
    sget-object p1, Ljkb;->a:Ljkb;

    .line 39
    .line 40
    :cond_0
    iget p1, p1, Ljkb;->c:I

    .line 41
    .line 42
    int-to-long p1, p1

    .line 43
    const-wide/16 v0, 0x32

    .line 44
    .line 45
    cmp-long v2, p1, v0

    .line 46
    .line 47
    if-gez v2, :cond_1

    .line 48
    .line 49
    sget-object p1, Ljke;->a:Llob;

    .line 50
    .line 51
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    sget-object p2, Llpi;->a:Llot;

    .line 56
    .line 57
    const-string v2, "ALT.OptimizationUtils"

    .line 58
    .line 59
    invoke-interface {p1, p2, v2}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Llnz;

    .line 64
    .line 65
    const-string p2, "getTimestampPollingIntervalMillis"

    .line 66
    .line 67
    const/16 v2, 0x6b

    .line 68
    .line 69
    const-string v3, "com/google/android/libraries/search/audio/utils/AudioParamsOptimizationUtils"

    .line 70
    .line 71
    const-string v4, "AudioParamsOptimizationUtils.java"

    .line 72
    .line 73
    invoke-interface {p1, v3, p2, v2, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Llnz;

    .line 78
    .line 79
    const-string p2, "#audio# timestamp polling interval is smaller than min value(%s), using min value"

    .line 80
    .line 81
    invoke-interface {p1, p2, v0, v1}, Llnz;->u(Ljava/lang/String;J)V

    .line 82
    .line 83
    .line 84
    move-wide p1, v0

    .line 85
    :cond_1
    iput-wide p1, p0, Ljkd;->d:J

    .line 86
    .line 87
    neg-long p1, p1

    .line 88
    iput-wide p1, p0, Ljkd;->e:J

    .line 89
    .line 90
    invoke-static {}, Lhqu;->a()J

    .line 91
    .line 92
    .line 93
    move-result-wide p1

    .line 94
    iput-wide p1, p0, Ljkd;->f:J

    .line 95
    .line 96
    return-void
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
.end method

.method private final b(J)J
    .locals 2

    .line 1
    iget p0, p0, Ljkd;->c:I

    .line 2
    .line 3
    int-to-long v0, p0

    .line 4
    mul-long/2addr p1, v0

    .line 5
    return-wide p1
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


# virtual methods
.method public final declared-synchronized a(I)Lkcs;
    .locals 12

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Ljkd;->b:Ljkc;

    .line 3
    .line 4
    iget v1, v0, Ljkc;->e:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    const/4 v3, 0x1

    .line 8
    if-eq v1, v2, :cond_3

    .line 9
    .line 10
    const/4 v4, 0x3

    .line 11
    if-eq v1, v4, :cond_2

    .line 12
    .line 13
    const/4 v4, 0x4

    .line 14
    if-eq v1, v4, :cond_1

    .line 15
    .line 16
    const/16 v5, 0x16

    .line 17
    .line 18
    if-ne v1, v5, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    :try_start_1
    new-instance v4, Ljava/lang/IllegalArgumentException;

    .line 22
    .line 23
    invoke-direct {v4}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 24
    .line 25
    .line 26
    throw v4
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    :catch_0
    :try_start_2
    sget-object v4, Ljke;->a:Llob;

    .line 28
    .line 29
    invoke-virtual {v4}, Llns;->h()Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    sget-object v5, Llpi;->a:Llot;

    .line 34
    .line 35
    const-string v6, "ALT.OptimizationUtils"

    .line 36
    .line 37
    invoke-interface {v4, v5, v6}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Llnz;

    .line 42
    .line 43
    const-string v5, "AudioParamsOptimizationUtils.java"

    .line 44
    .line 45
    const-string v6, "com/google/android/libraries/search/audio/utils/AudioParamsOptimizationUtils"

    .line 46
    .line 47
    const-string v7, "getBytesPerSample"

    .line 48
    .line 49
    const/16 v8, 0x78

    .line 50
    .line 51
    invoke-interface {v4, v6, v7, v8, v5}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    check-cast v4, Llnz;

    .line 56
    .line 57
    const-string v5, "#audio# invalid encoding(%d), fallback to PCM_16BIT"

    .line 58
    .line 59
    invoke-interface {v4, v5, v1}, Llnz;->t(Ljava/lang/String;I)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    :goto_0
    move v2, v4

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    move v2, v3

    .line 66
    :cond_3
    :goto_1
    iget v0, v0, Ljkc;->d:I

    .line 67
    .line 68
    invoke-static {v0}, Ljava/lang/Integer;->bitCount(I)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    mul-int/2addr v2, v0

    .line 73
    div-int/2addr p1, v2

    .line 74
    int-to-long v0, p1

    .line 75
    iget-wide v4, p0, Ljkd;->g:J

    .line 76
    .line 77
    add-long/2addr v4, v0

    .line 78
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 79
    .line 80
    .line 81
    move-result-wide v6

    .line 82
    iget-wide v8, p0, Ljkd;->e:J

    .line 83
    .line 84
    sub-long v8, v6, v8

    .line 85
    .line 86
    iget-wide v10, p0, Ljkd;->d:J

    .line 87
    .line 88
    cmp-long p1, v8, v10

    .line 89
    .line 90
    const/4 v2, 0x0

    .line 91
    if-ltz p1, :cond_6

    .line 92
    .line 93
    iput-wide v6, p0, Ljkd;->e:J

    .line 94
    .line 95
    iget-object p1, p0, Ljkd;->h:Lbdy;

    .line 96
    .line 97
    new-instance v6, Landroid/media/AudioTimestamp;

    .line 98
    .line 99
    invoke-direct {v6}, Landroid/media/AudioTimestamp;-><init>()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 100
    .line 101
    .line 102
    :try_start_3
    iget-object p1, p1, Lbdy;->a:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast p1, Landroid/media/AudioRecord;

    .line 105
    .line 106
    invoke-virtual {p1, v6, v3}, Landroid/media/AudioRecord;->getTimestamp(Landroid/media/AudioTimestamp;I)I

    .line 107
    .line 108
    .line 109
    move-result p1
    :try_end_3
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 110
    if-nez p1, :cond_4

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :catch_1
    :cond_4
    move-object v6, v2

    .line 114
    :goto_2
    if-nez v6, :cond_5

    .line 115
    .line 116
    :try_start_4
    sget-object p1, Ljkd;->a:Llob;

    .line 117
    .line 118
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    sget-object v6, Llpi;->a:Llot;

    .line 123
    .line 124
    const-string v7, "ALT.TimestampAdjuster"

    .line 125
    .line 126
    invoke-interface {p1, v6, v7}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    check-cast p1, Llnz;

    .line 131
    .line 132
    sget-object v6, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 133
    .line 134
    invoke-interface {p1, v3, v6}, Llnz;->g(ILjava/util/concurrent/TimeUnit;)Lloq;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    const-string v6, "AudioTimestampAdjuster.kt"

    .line 139
    .line 140
    const-string v7, "com/google/android/libraries/search/audio/core/timestamp/AudioTimestampAdjuster"

    .line 141
    .line 142
    const-string v8, "getAndroidTimestampOrNull"

    .line 143
    .line 144
    const/16 v9, 0x67

    .line 145
    .line 146
    invoke-interface {p1, v7, v8, v9, v6}, Lloq;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    check-cast p1, Llnz;

    .line 151
    .line 152
    const-string v6, "#audio# unable to retrieve audio timestamp"

    .line 153
    .line 154
    invoke-interface {p1, v6}, Llnz;->s(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_5
    move-object v2, v6

    .line 159
    :cond_6
    :goto_3
    if-eqz v2, :cond_8

    .line 160
    .line 161
    iget-wide v0, v2, Landroid/media/AudioTimestamp;->framePosition:J

    .line 162
    .line 163
    cmp-long p1, v0, v4

    .line 164
    .line 165
    if-eqz p1, :cond_7

    .line 166
    .line 167
    sget-object p1, Ljkd;->a:Llob;

    .line 168
    .line 169
    invoke-virtual {p1}, Llns;->c()Lloq;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    sget-object v0, Llpi;->a:Llot;

    .line 174
    .line 175
    const-string v1, "ALT.TimestampAdjuster"

    .line 176
    .line 177
    invoke-interface {p1, v0, v1}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    check-cast p1, Llnz;

    .line 182
    .line 183
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 184
    .line 185
    invoke-interface {p1, v3, v0}, Llnz;->g(ILjava/util/concurrent/TimeUnit;)Lloq;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    const-string v0, "AudioTimestampAdjuster.kt"

    .line 190
    .line 191
    const-string v1, "com/google/android/libraries/search/audio/core/timestamp/AudioTimestampAdjuster"

    .line 192
    .line 193
    const-string v3, "getTimestampElapsedNanos"

    .line 194
    .line 195
    const/16 v6, 0x4f

    .line 196
    .line 197
    invoke-interface {p1, v1, v3, v6, v0}, Lloq;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    move-object v6, p1

    .line 202
    check-cast v6, Llnz;

    .line 203
    .line 204
    iget-wide v8, v2, Landroid/media/AudioTimestamp;->framePosition:J

    .line 205
    .line 206
    const-string v7, "#audio# timestamps: received(frame@%d) vs expected(frame@%d)"

    .line 207
    .line 208
    move-wide v10, v4

    .line 209
    invoke-interface/range {v6 .. v11}, Llnz;->C(Ljava/lang/String;JJ)V

    .line 210
    .line 211
    .line 212
    :cond_7
    iget-wide v0, v2, Landroid/media/AudioTimestamp;->framePosition:J

    .line 213
    .line 214
    iget-wide v2, v2, Landroid/media/AudioTimestamp;->nanoTime:J

    .line 215
    .line 216
    sub-long v0, v4, v0

    .line 217
    .line 218
    invoke-direct {p0, v0, v1}, Ljkd;->b(J)J

    .line 219
    .line 220
    .line 221
    move-result-wide v0

    .line 222
    goto :goto_4

    .line 223
    :cond_8
    iget-wide v2, p0, Ljkd;->f:J

    .line 224
    .line 225
    invoke-direct {p0, v0, v1}, Ljkd;->b(J)J

    .line 226
    .line 227
    .line 228
    move-result-wide v0

    .line 229
    :goto_4
    add-long/2addr v2, v0

    .line 230
    iput-wide v2, p0, Ljkd;->f:J

    .line 231
    .line 232
    iput-wide v4, p0, Ljkd;->g:J

    .line 233
    .line 234
    new-instance p1, Lkcs;

    .line 235
    .line 236
    invoke-direct {p1, v2, v3}, Lkcs;-><init>(J)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 237
    .line 238
    .line 239
    monitor-exit p0

    .line 240
    return-object p1

    .line 241
    :catchall_0
    move-exception p1

    .line 242
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 243
    throw p1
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
