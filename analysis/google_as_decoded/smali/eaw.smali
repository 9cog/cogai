.class public final Leaw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lear;


# static fields
.field public static final a:Llph;


# instance fields
.field private final b:Landroid/content/Context;

.field private final c:Lmar;

.field private d:Landroid/content/AttributionSource;

.field private e:Lman;

.field private f:Lpac;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfla;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Leaw;->a:Llph;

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

.method public constructor <init>(Landroid/content/Context;Lmar;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Leaw;->b:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Leaw;->c:Lmar;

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
.method public final a(Landroid/content/AttributionSource;)V
    .locals 0

    .line 1
    iput-object p1, p0, Leaw;->d:Landroid/content/AttributionSource;

    .line 2
    .line 3
    return-void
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

.method public final declared-synchronized b(Llgq;)V
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Leaw;->a:Llph;

    .line 3
    .line 4
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    check-cast v1, Llpe;

    .line 9
    .line 10
    const-string v2, "MicrophoneAudioTeeImpl.java"

    .line 11
    .line 12
    const-string v3, "com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl"

    .line 13
    .line 14
    const-string v4, "start"

    .line 15
    .line 16
    const/16 v5, 0x48

    .line 17
    .line 18
    invoke-interface {v1, v3, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Llpe;

    .line 23
    .line 24
    const-string v2, "#start"

    .line 25
    .line 26
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Leaw;->e:Lman;

    .line 30
    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Llpe;

    .line 38
    .line 39
    const-string v0, "MicrophoneAudioTeeImpl.java"

    .line 40
    .line 41
    const-string v1, "com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl"

    .line 42
    .line 43
    const-string v2, "start"

    .line 44
    .line 45
    const/16 v3, 0x4a

    .line 46
    .line 47
    invoke-interface {p1, v1, v2, v3, v0}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Llpe;

    .line 52
    .line 53
    const-string v0, "start(): Asked to start AudioTee, but was already running"

    .line 54
    .line 55
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    .line 58
    monitor-exit p0

    .line 59
    return-void

    .line 60
    :cond_0
    :try_start_1
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, Llpe;

    .line 65
    .line 66
    const-string v2, "MicrophoneAudioTeeImpl.java"

    .line 67
    .line 68
    const-string v3, "com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl"

    .line 69
    .line 70
    const-string v4, "start"

    .line 71
    .line 72
    const/16 v5, 0x4e

    .line 73
    .line 74
    invoke-interface {v1, v3, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    check-cast v1, Llpe;

    .line 79
    .line 80
    const-string v2, "start(): Starting AudioTee"

    .line 81
    .line 82
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    new-instance v1, Landroid/media/AudioRecord$Builder;

    .line 86
    .line 87
    invoke-direct {v1}, Landroid/media/AudioRecord$Builder;-><init>()V

    .line 88
    .line 89
    .line 90
    const/4 v2, 0x6

    .line 91
    invoke-virtual {v1, v2}, Landroid/media/AudioRecord$Builder;->setAudioSource(I)Landroid/media/AudioRecord$Builder;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    new-instance v2, Landroid/media/AudioFormat$Builder;

    .line 96
    .line 97
    invoke-direct {v2}, Landroid/media/AudioFormat$Builder;-><init>()V

    .line 98
    .line 99
    .line 100
    const/16 v3, 0x10

    .line 101
    .line 102
    invoke-virtual {v2, v3}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    const/4 v4, 0x2

    .line 107
    invoke-virtual {v2, v4}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    const/16 v5, 0x3e80

    .line 112
    .line 113
    invoke-virtual {v2, v5}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-virtual {v2}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-virtual {v1, v2}, Landroid/media/AudioRecord$Builder;->setAudioFormat(Landroid/media/AudioFormat;)Landroid/media/AudioRecord$Builder;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-static {v3}, Ljava/lang/Integer;->bitCount(I)I

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    invoke-static {v5, v2, v4}, Landroid/media/AudioRecord;->getMinBufferSize(III)I

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    invoke-virtual {v1, v2}, Landroid/media/AudioRecord$Builder;->setBufferSizeInBytes(I)Landroid/media/AudioRecord$Builder;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    sget v2, Lus;->a:I

    .line 138
    .line 139
    iget-object v2, p0, Leaw;->d:Landroid/content/AttributionSource;

    .line 140
    .line 141
    if-eqz v2, :cond_1

    .line 142
    .line 143
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    check-cast v0, Llpe;

    .line 148
    .line 149
    const-string v2, "MicrophoneAudioTeeImpl.java"

    .line 150
    .line 151
    const-string v3, "com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl"

    .line 152
    .line 153
    const-string v4, "createAudioRecord"

    .line 154
    .line 155
    const/16 v5, 0x85

    .line 156
    .line 157
    invoke-interface {v0, v3, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    check-cast v0, Llpe;

    .line 162
    .line 163
    iget-object v2, p0, Leaw;->d:Landroid/content/AttributionSource;

    .line 164
    .line 165
    const-string v3, "Attribution source: %s"

    .line 166
    .line 167
    invoke-interface {v0, v3, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    new-instance v0, Landroid/content/ContextParams$Builder;

    .line 171
    .line 172
    invoke-direct {v0}, Landroid/content/ContextParams$Builder;-><init>()V

    .line 173
    .line 174
    .line 175
    iget-object v2, p0, Leaw;->d:Landroid/content/AttributionSource;

    .line 176
    .line 177
    invoke-virtual {v0, v2}, Landroid/content/ContextParams$Builder;->setNextAttributionSource(Landroid/content/AttributionSource;)Landroid/content/ContextParams$Builder;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    invoke-virtual {v0}, Landroid/content/ContextParams$Builder;->build()Landroid/content/ContextParams;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    iget-object v2, p0, Leaw;->b:Landroid/content/Context;

    .line 186
    .line 187
    invoke-virtual {v2, v0}, Landroid/content/Context;->createContext(Landroid/content/ContextParams;)Landroid/content/Context;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    invoke-virtual {v1, v0}, Landroid/media/AudioRecord$Builder;->setContext(Landroid/content/Context;)Landroid/media/AudioRecord$Builder;

    .line 192
    .line 193
    .line 194
    :cond_1
    invoke-virtual {v1}, Landroid/media/AudioRecord$Builder;->build()Landroid/media/AudioRecord;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    new-instance v1, Leau;

    .line 199
    .line 200
    invoke-direct {v1, p0}, Leau;-><init>(Leaw;)V

    .line 201
    .line 202
    .line 203
    iget-object v2, p0, Leaw;->c:Lmar;

    .line 204
    .line 205
    new-instance v3, Leav;

    .line 206
    .line 207
    iget-object v4, p0, Leaw;->f:Lpac;

    .line 208
    .line 209
    invoke-direct {v3, v0, p1, v4}, Leav;-><init>(Landroid/media/AudioRecord;Ljava/util/List;Lpac;)V

    .line 210
    .line 211
    .line 212
    invoke-interface {v2, v3}, Lmar;->a(Ljava/lang/Runnable;)Lman;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    iput-object p1, p0, Leaw;->e:Lman;

    .line 217
    .line 218
    iget-object v0, p0, Leaw;->c:Lmar;

    .line 219
    .line 220
    invoke-static {p1, v1, v0}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 221
    .line 222
    .line 223
    monitor-exit p0

    .line 224
    return-void

    .line 225
    :catchall_0
    move-exception p1

    .line 226
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 227
    throw p1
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
.end method

.method public final declared-synchronized c()V
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Leaw;->a:Llph;

    .line 3
    .line 4
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    check-cast v1, Llpe;

    .line 9
    .line 10
    const-string v2, "MicrophoneAudioTeeImpl.java"

    .line 11
    .line 12
    const-string v3, "com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl"

    .line 13
    .line 14
    const-string v4, "stop"

    .line 15
    .line 16
    const/16 v5, 0x6a

    .line 17
    .line 18
    invoke-interface {v1, v3, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Llpe;

    .line 23
    .line 24
    const-string v2, "#stop"

    .line 25
    .line 26
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Leaw;->e:Lman;

    .line 30
    .line 31
    if-nez v1, :cond_0

    .line 32
    .line 33
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Llpe;

    .line 38
    .line 39
    const-string v1, "MicrophoneAudioTeeImpl.java"

    .line 40
    .line 41
    const-string v2, "com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl"

    .line 42
    .line 43
    const-string v3, "stop"

    .line 44
    .line 45
    const/16 v4, 0x6e

    .line 46
    .line 47
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Llpe;

    .line 52
    .line 53
    const-string v1, "stop(): Asked to stop AudioTee, but was not running"

    .line 54
    .line 55
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    .line 58
    monitor-exit p0

    .line 59
    return-void

    .line 60
    :cond_0
    :try_start_1
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Llpe;

    .line 65
    .line 66
    const-string v2, "MicrophoneAudioTeeImpl.java"

    .line 67
    .line 68
    const-string v3, "com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl"

    .line 69
    .line 70
    const-string v4, "stop"

    .line 71
    .line 72
    const/16 v5, 0x72

    .line 73
    .line 74
    invoke-interface {v0, v3, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    check-cast v0, Llpe;

    .line 79
    .line 80
    const-string v2, "stop(): Stopping AudioTee"

    .line 81
    .line 82
    invoke-interface {v0, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    const/4 v0, 0x1

    .line 86
    invoke-interface {v1, v0}, Lman;->cancel(Z)Z

    .line 87
    .line 88
    .line 89
    const/4 v0, 0x0

    .line 90
    iput-object v0, p0, Leaw;->e:Lman;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 91
    .line 92
    monitor-exit p0

    .line 93
    return-void

    .line 94
    :catchall_0
    move-exception v0

    .line 95
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 96
    throw v0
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

.method public final d(Lpac;)V
    .locals 0

    .line 1
    iput-object p1, p0, Leaw;->f:Lpac;

    .line 2
    .line 3
    return-void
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
