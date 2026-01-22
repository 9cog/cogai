.class public final Lhaw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lhap;
.implements Lhar;


# static fields
.field public static final a:Llph;

.field private static final h:Lj$/time/Duration;


# instance fields
.field public final b:Ljava/lang/Object;

.field public c:Lman;

.field public d:Lman;

.field public final e:Ljava/util/Set;

.field public f:Lkgn;

.field public g:Lkgr;

.field private final i:Lmar;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lfmh;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lhaw;->a:Llph;

    .line 4
    .line 5
    const-wide/16 v0, 0x5

    .line 6
    .line 7
    invoke-static {v0, v1}, Lj$/time/Duration;->ofSeconds(J)Lj$/time/Duration;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lhaw;->h:Lj$/time/Duration;

    .line 12
    .line 13
    return-void
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(Ljava/util/Set;Lmar;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lhaw;->b:Ljava/lang/Object;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lhaw;->f:Lkgn;

    .line 13
    .line 14
    iput-object v0, p0, Lhaw;->g:Lkgr;

    .line 15
    .line 16
    iput-object p1, p0, Lhaw;->e:Ljava/util/Set;

    .line 17
    .line 18
    iput-object p2, p0, Lhaw;->i:Lmar;

    .line 19
    .line 20
    return-void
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

.method public static e(Lkgn;)Lkgr;
    .locals 5

    .line 1
    new-instance v0, Lkgr;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lkgr;-><init>(Lkgn;)V

    .line 4
    .line 5
    .line 6
    iget-wide v1, v0, Lkgr;->b:J

    .line 7
    .line 8
    const-wide/16 v3, 0x0

    .line 9
    .line 10
    cmp-long p0, v1, v3

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    :try_start_0
    iget-object p0, v0, Lkgr;->a:Lkgp;

    .line 15
    .line 16
    invoke-interface {p0, v1, v2}, Lkgp;->start(J)V
    :try_end_0
    .catch Lcom/google/android/libraries/vision/visionkit/pipeline/PipelineException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :catch_0
    move-exception p0

    .line 21
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string v1, "Pipeline did not start successfully."

    .line 24
    .line 25
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    throw v0

    .line 29
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 30
    .line 31
    const-string v0, "Pipeline has been closed or was not initialized"

    .line 32
    .line 33
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p0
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

.method private final g(JLandroid/graphics/Bitmap;Lkgu;)Lj$/util/Optional;
    .locals 14

    .line 1
    move-object v0, p0

    .line 2
    iget-object v1, v0, Lhaw;->b:Ljava/lang/Object;

    .line 3
    .line 4
    monitor-enter v1

    .line 5
    :try_start_0
    iget-object v2, v0, Lhaw;->g:Lkgr;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v2, 0x0

    .line 12
    :goto_0
    const-string v3, "VKP isn\'t initialized."

    .line 13
    .line 14
    invoke-static {v2, v3}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, v0, Lhaw;->g:Lkgr;

    .line 18
    .line 19
    iget-wide v3, v0, Lkgr;->b:J

    .line 20
    .line 21
    const-wide/16 v8, 0x0

    .line 22
    .line 23
    cmp-long v2, v3, v8

    .line 24
    .line 25
    if-eqz v2, :cond_5

    .line 26
    .line 27
    iget-object v2, v0, Lkgr;->a:Lkgp;

    .line 28
    .line 29
    invoke-virtual/range {p4 .. p4}, Lmmh;->toByteArray()[B

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    move-wide v5, p1

    .line 34
    invoke-interface/range {v2 .. v7}, Lkgp;->receiveProcessContext(JJ[B)Z

    .line 35
    .line 36
    .line 37
    iget-wide v2, v0, Lkgr;->b:J

    .line 38
    .line 39
    cmp-long v2, v2, v8

    .line 40
    .line 41
    if-eqz v2, :cond_4

    .line 42
    .line 43
    invoke-virtual/range {p3 .. p3}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 48
    .line 49
    if-ne v2, v3, :cond_3

    .line 50
    .line 51
    iget-object v4, v0, Lkgr;->a:Lkgp;

    .line 52
    .line 53
    iget-wide v5, v0, Lkgr;->b:J

    .line 54
    .line 55
    invoke-virtual/range {p3 .. p3}, Landroid/graphics/Bitmap;->getWidth()I

    .line 56
    .line 57
    .line 58
    move-result v10

    .line 59
    invoke-virtual/range {p3 .. p3}, Landroid/graphics/Bitmap;->getHeight()I

    .line 60
    .line 61
    .line 62
    move-result v11

    .line 63
    const/4 v12, 0x0

    .line 64
    const/4 v13, 0x0

    .line 65
    move-wide v7, p1

    .line 66
    move-object/from16 v9, p3

    .line 67
    .line 68
    invoke-interface/range {v4 .. v13}, Lkgp;->processBitmap(JJLandroid/graphics/Bitmap;IIII)[B

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    if-nez v2, :cond_1

    .line 73
    .line 74
    sget-object v0, Lkyi;->a:Lkyi;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_1
    :try_start_1
    iget-object v0, v0, Lkgr;->c:Lmnl;

    .line 78
    .line 79
    sget-object v3, Lkgv;->a:Lkgv;

    .line 80
    .line 81
    invoke-static {v3, v2, v0}, Lmnz;->parseFrom(Lmnz;[BLmnl;)Lmnz;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    check-cast v0, Lkgv;

    .line 86
    .line 87
    invoke-static {v0}, Lkzi;->h(Ljava/lang/Object;)Lkzi;

    .line 88
    .line 89
    .line 90
    move-result-object v0
    :try_end_1
    .catch Lmor; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 91
    :goto_1
    :try_start_2
    invoke-virtual {v0}, Lkzi;->e()Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-eqz v2, :cond_2

    .line 96
    .line 97
    invoke-virtual {v0}, Lkzi;->b()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    goto :goto_2

    .line 106
    :cond_2
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    :goto_2
    monitor-exit v1

    .line 111
    return-object v0

    .line 112
    :catch_0
    move-exception v0

    .line 113
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 114
    .line 115
    const-string v3, "Could not parse results"

    .line 116
    .line 117
    invoke-direct {v2, v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 118
    .line 119
    .line 120
    throw v2

    .line 121
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 122
    .line 123
    invoke-virtual/range {p3 .. p3}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    const-string v3, "Unsupported bitmap config "

    .line 132
    .line 133
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    throw v0

    .line 145
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 146
    .line 147
    const-string v2, "Pipeline has been closed or was not initialized"

    .line 148
    .line 149
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    throw v0

    .line 153
    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 154
    .line 155
    const-string v2, "Pipeline has been closed or was not initialized"

    .line 156
    .line 157
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    throw v0

    .line 161
    :catchall_0
    move-exception v0

    .line 162
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 163
    throw v0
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


# virtual methods
.method public final a()Lkgs;
    .locals 3

    .line 1
    iget-object v0, p0, Lhaw;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lhaw;->f:Lkgn;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    :goto_0
    const-string v2, "VKP isn\'t initialized."

    .line 12
    .line 13
    invoke-static {v1, v2}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lhaw;->f:Lkgn;

    .line 17
    .line 18
    iget-object p0, p0, Lkgn;->a:Lkgs;

    .line 19
    .line 20
    monitor-exit v0

    .line 21
    return-object p0

    .line 22
    :catchall_0
    move-exception p0

    .line 23
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    throw p0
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

.method public final b(Landroid/graphics/Bitmap;Lmlk;J)Lmlm;
    .locals 8

    .line 1
    sget-object v0, Lkgy;->a:Lkgy;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 8
    .line 9
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lmns;->o()V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 19
    .line 20
    check-cast v1, Lkgy;

    .line 21
    .line 22
    iget v2, v1, Lkgy;->b:I

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    or-int/2addr v2, v3

    .line 26
    iput v2, v1, Lkgy;->b:I

    .line 27
    .line 28
    iput-boolean v3, v1, Lkgy;->c:Z

    .line 29
    .line 30
    if-eqz p2, :cond_2

    .line 31
    .line 32
    invoke-virtual {p2}, Lmmh;->toByteString()Lmmy;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 37
    .line 38
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_1

    .line 43
    .line 44
    invoke-virtual {v0}, Lmns;->o()V

    .line 45
    .line 46
    .line 47
    :cond_1
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 48
    .line 49
    check-cast v1, Lkgy;

    .line 50
    .line 51
    iget v2, v1, Lkgy;->b:I

    .line 52
    .line 53
    or-int/lit8 v2, v2, 0x2

    .line 54
    .line 55
    iput v2, v1, Lkgy;->b:I

    .line 56
    .line 57
    iput-object p2, v1, Lkgy;->d:Lmmy;

    .line 58
    .line 59
    :cond_2
    sget-object p2, Lkgl;->a:Lkgl;

    .line 60
    .line 61
    invoke-virtual {p2}, Lmnz;->createBuilder()Lmns;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    iget-object v1, p2, Lmns;->b:Lmnz;

    .line 66
    .line 67
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-nez v1, :cond_3

    .line 72
    .line 73
    invoke-virtual {p2}, Lmns;->o()V

    .line 74
    .line 75
    .line 76
    :cond_3
    iget-object v1, p2, Lmns;->b:Lmnz;

    .line 77
    .line 78
    check-cast v1, Lkgl;

    .line 79
    .line 80
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Lkgy;

    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    iput-object v0, v1, Lkgl;->d:Lkgy;

    .line 90
    .line 91
    iget v0, v1, Lkgl;->c:I

    .line 92
    .line 93
    or-int/2addr v0, v3

    .line 94
    iput v0, v1, Lkgl;->c:I

    .line 95
    .line 96
    invoke-virtual {p2}, Lmns;->j()Lmnz;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    check-cast p2, Lkgl;

    .line 101
    .line 102
    sget-object v0, Lkgu;->a:Lkgu;

    .line 103
    .line 104
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Lmnu;

    .line 109
    .line 110
    sget-object v1, Lkgl;->b:Lmnx;

    .line 111
    .line 112
    invoke-virtual {v0, v1, p2}, Lmnu;->as(Lmic;Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    iget-object p2, v0, Lmns;->b:Lmnz;

    .line 116
    .line 117
    invoke-virtual {p2}, Lmnz;->isMutable()Z

    .line 118
    .line 119
    .line 120
    move-result p2

    .line 121
    if-nez p2, :cond_4

    .line 122
    .line 123
    invoke-virtual {v0}, Lmns;->o()V

    .line 124
    .line 125
    .line 126
    :cond_4
    iget-object p2, v0, Lmnu;->b:Lmnz;

    .line 127
    .line 128
    check-cast p2, Lkgu;

    .line 129
    .line 130
    invoke-static {p2}, Lkgu;->a(Lkgu;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    check-cast p2, Lkgu;

    .line 138
    .line 139
    sget-object v0, Lmlm;->a:Lmlm;

    .line 140
    .line 141
    invoke-virtual {p0}, Lhaw;->f()Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    const-string v2, "ocrDetect"

    .line 146
    .line 147
    const-string v3, "com/google/android/apps/miphone/aiai/vision/visionkit/impl/VisionkitPipelineImpl"

    .line 148
    .line 149
    const-string v4, "VisionkitPipelineImpl.java"

    .line 150
    .line 151
    if-eqz v1, :cond_a

    .line 152
    .line 153
    :try_start_0
    invoke-direct {p0, p3, p4, p1, p2}, Lhaw;->g(JLandroid/graphics/Bitmap;Lkgu;)Lj$/util/Optional;

    .line 154
    .line 155
    .line 156
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1

    .line 157
    invoke-virtual {p0}, Lj$/util/Optional;->isPresent()Z

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    if-eqz p1, :cond_8

    .line 162
    .line 163
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    sget-object p2, Lkhb;->b:Lmnx;

    .line 168
    .line 169
    check-cast p1, Lmnv;

    .line 170
    .line 171
    invoke-virtual {p1, p2}, Lmnv;->c(Lmnx;)V

    .line 172
    .line 173
    .line 174
    iget-object p1, p1, Lmnv;->i:Lmnn;

    .line 175
    .line 176
    iget-object p2, p2, Lmnx;->d:Lmnw;

    .line 177
    .line 178
    invoke-virtual {p1, p2}, Lmnn;->n(Lmnw;)Z

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    if-eqz p1, :cond_8

    .line 183
    .line 184
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    sget-object p1, Lkhb;->b:Lmnx;

    .line 189
    .line 190
    check-cast p0, Lmnv;

    .line 191
    .line 192
    invoke-virtual {p0, p1}, Lmnv;->c(Lmnx;)V

    .line 193
    .line 194
    .line 195
    iget-object p0, p0, Lmnv;->i:Lmnn;

    .line 196
    .line 197
    iget-object p2, p1, Lmnx;->d:Lmnw;

    .line 198
    .line 199
    invoke-virtual {p0, p2}, Lmnn;->k(Lmnw;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    if-nez p0, :cond_5

    .line 204
    .line 205
    iget-object p0, p1, Lmnx;->b:Ljava/lang/Object;

    .line 206
    .line 207
    goto :goto_0

    .line 208
    :cond_5
    invoke-virtual {p1, p0}, Lmnx;->ae(Ljava/lang/Object;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    :goto_0
    check-cast p0, Lkhb;

    .line 213
    .line 214
    iget-object p0, p0, Lkhb;->c:Lkgz;

    .line 215
    .line 216
    if-nez p0, :cond_6

    .line 217
    .line 218
    sget-object p0, Lkgz;->a:Lkgz;

    .line 219
    .line 220
    :cond_6
    iget p1, p0, Lkgz;->b:I

    .line 221
    .line 222
    and-int/lit8 p1, p1, 0x2

    .line 223
    .line 224
    if-eqz p1, :cond_9

    .line 225
    .line 226
    :try_start_1
    iget-object p0, p0, Lkgz;->d:Lmlm;

    .line 227
    .line 228
    if-nez p0, :cond_7

    .line 229
    .line 230
    sget-object p0, Lmlm;->a:Lmlm;

    .line 231
    .line 232
    :cond_7
    invoke-virtual {p0}, Lmmh;->toByteArray()[B

    .line 233
    .line 234
    .line 235
    move-result-object p0

    .line 236
    invoke-static {}, Lmnl;->a()Lmnl;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    sget-object p2, Lmlm;->a:Lmlm;

    .line 241
    .line 242
    invoke-static {p2, p0, p1}, Lmnz;->parseFrom(Lmnz;[BLmnl;)Lmnz;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    check-cast p0, Lmlm;
    :try_end_1
    .catch Lmor; {:try_start_1 .. :try_end_1} :catch_0

    .line 247
    .line 248
    move-object v0, p0

    .line 249
    goto :goto_1

    .line 250
    :catch_0
    sget-object p0, Lhaw;->a:Llph;

    .line 251
    .line 252
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 253
    .line 254
    .line 255
    move-result-object p0

    .line 256
    check-cast p0, Llpe;

    .line 257
    .line 258
    const/16 p1, 0xf9

    .line 259
    .line 260
    invoke-interface {p0, v3, v2, p1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    check-cast p0, Llpe;

    .line 265
    .line 266
    const-string p1, "Error parsing DetectionBoxes proto."

    .line 267
    .line 268
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    goto :goto_1

    .line 272
    :cond_8
    sget-object p0, Lhaw;->a:Llph;

    .line 273
    .line 274
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 275
    .line 276
    .line 277
    move-result-object p0

    .line 278
    const/16 p1, 0xfd

    .line 279
    .line 280
    invoke-interface {p0, v3, v2, p1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 281
    .line 282
    .line 283
    move-result-object p0

    .line 284
    check-cast p0, Llpe;

    .line 285
    .line 286
    const-string p1, "No ScreenResults detected."

    .line 287
    .line 288
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    :cond_9
    :goto_1
    return-object v0

    .line 292
    :catch_1
    move-exception v7

    .line 293
    sget-object p0, Lhaw;->a:Llph;

    .line 294
    .line 295
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    const-string v4, "ocrDetect"

    .line 300
    .line 301
    const/16 v5, 0xec

    .line 302
    .line 303
    const-string v2, "Unexpected error processing bitmap for OCR."

    .line 304
    .line 305
    const-string v3, "com/google/android/apps/miphone/aiai/vision/visionkit/impl/VisionkitPipelineImpl"

    .line 306
    .line 307
    const-string v6, "VisionkitPipelineImpl.java"

    .line 308
    .line 309
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 310
    .line 311
    .line 312
    return-object v0

    .line 313
    :cond_a
    sget-object p0, Lhaw;->a:Llph;

    .line 314
    .line 315
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 316
    .line 317
    .line 318
    move-result-object p0

    .line 319
    check-cast p0, Llpe;

    .line 320
    .line 321
    const/16 p1, 0xe5

    .line 322
    .line 323
    invoke-interface {p0, v3, v2, p1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 324
    .line 325
    .line 326
    move-result-object p0

    .line 327
    check-cast p0, Llpe;

    .line 328
    .line 329
    const-string p1, "VisionKit Pipeline is not initialized."

    .line 330
    .line 331
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    return-object v0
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

.method public final c(Landroid/graphics/Bitmap;Lmlk;Lmlm;Lmls;J)Lmls;
    .locals 7

    .line 1
    sget-object v0, Lkgy;->a:Lkgy;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz p2, :cond_1

    .line 8
    .line 9
    invoke-virtual {p2}, Lmmh;->toByteString()Lmmy;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 14
    .line 15
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Lmns;->o()V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 25
    .line 26
    check-cast v1, Lkgy;

    .line 27
    .line 28
    iget v2, v1, Lkgy;->b:I

    .line 29
    .line 30
    or-int/lit8 v2, v2, 0x2

    .line 31
    .line 32
    iput v2, v1, Lkgy;->b:I

    .line 33
    .line 34
    iput-object p2, v1, Lkgy;->d:Lmmy;

    .line 35
    .line 36
    :cond_1
    if-eqz p3, :cond_3

    .line 37
    .line 38
    invoke-virtual {p3}, Lmmh;->toByteString()Lmmy;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    iget-object p3, v0, Lmns;->b:Lmnz;

    .line 43
    .line 44
    invoke-virtual {p3}, Lmnz;->isMutable()Z

    .line 45
    .line 46
    .line 47
    move-result p3

    .line 48
    if-nez p3, :cond_2

    .line 49
    .line 50
    invoke-virtual {v0}, Lmns;->o()V

    .line 51
    .line 52
    .line 53
    :cond_2
    iget-object p3, v0, Lmns;->b:Lmnz;

    .line 54
    .line 55
    check-cast p3, Lkgy;

    .line 56
    .line 57
    iget v1, p3, Lkgy;->b:I

    .line 58
    .line 59
    or-int/lit8 v1, v1, 0x4

    .line 60
    .line 61
    iput v1, p3, Lkgy;->b:I

    .line 62
    .line 63
    iput-object p2, p3, Lkgy;->e:Lmmy;

    .line 64
    .line 65
    :cond_3
    if-eqz p4, :cond_5

    .line 66
    .line 67
    invoke-virtual {p4}, Lmmh;->toByteString()Lmmy;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    iget-object p3, v0, Lmns;->b:Lmnz;

    .line 72
    .line 73
    invoke-virtual {p3}, Lmnz;->isMutable()Z

    .line 74
    .line 75
    .line 76
    move-result p3

    .line 77
    if-nez p3, :cond_4

    .line 78
    .line 79
    invoke-virtual {v0}, Lmns;->o()V

    .line 80
    .line 81
    .line 82
    :cond_4
    iget-object p3, v0, Lmns;->b:Lmnz;

    .line 83
    .line 84
    check-cast p3, Lkgy;

    .line 85
    .line 86
    iget p4, p3, Lkgy;->b:I

    .line 87
    .line 88
    or-int/lit8 p4, p4, 0x8

    .line 89
    .line 90
    iput p4, p3, Lkgy;->b:I

    .line 91
    .line 92
    iput-object p2, p3, Lkgy;->f:Lmmy;

    .line 93
    .line 94
    :cond_5
    sget-object p2, Lkgl;->a:Lkgl;

    .line 95
    .line 96
    invoke-virtual {p2}, Lmnz;->createBuilder()Lmns;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    iget-object p3, p2, Lmns;->b:Lmnz;

    .line 101
    .line 102
    invoke-virtual {p3}, Lmnz;->isMutable()Z

    .line 103
    .line 104
    .line 105
    move-result p3

    .line 106
    if-nez p3, :cond_6

    .line 107
    .line 108
    invoke-virtual {p2}, Lmns;->o()V

    .line 109
    .line 110
    .line 111
    :cond_6
    iget-object p3, p2, Lmns;->b:Lmnz;

    .line 112
    .line 113
    check-cast p3, Lkgl;

    .line 114
    .line 115
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 116
    .line 117
    .line 118
    move-result-object p4

    .line 119
    check-cast p4, Lkgy;

    .line 120
    .line 121
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    iput-object p4, p3, Lkgl;->d:Lkgy;

    .line 125
    .line 126
    iget p4, p3, Lkgl;->c:I

    .line 127
    .line 128
    or-int/lit8 p4, p4, 0x1

    .line 129
    .line 130
    iput p4, p3, Lkgl;->c:I

    .line 131
    .line 132
    invoke-virtual {p2}, Lmns;->j()Lmnz;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    check-cast p2, Lkgl;

    .line 137
    .line 138
    sget-object p3, Lkgu;->a:Lkgu;

    .line 139
    .line 140
    invoke-virtual {p3}, Lmnz;->createBuilder()Lmns;

    .line 141
    .line 142
    .line 143
    move-result-object p3

    .line 144
    check-cast p3, Lmnu;

    .line 145
    .line 146
    sget-object p4, Lkgl;->b:Lmnx;

    .line 147
    .line 148
    invoke-virtual {p3, p4, p2}, Lmnu;->as(Lmic;Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    iget-object p2, p3, Lmns;->b:Lmnz;

    .line 152
    .line 153
    invoke-virtual {p2}, Lmnz;->isMutable()Z

    .line 154
    .line 155
    .line 156
    move-result p2

    .line 157
    if-nez p2, :cond_7

    .line 158
    .line 159
    invoke-virtual {p3}, Lmns;->o()V

    .line 160
    .line 161
    .line 162
    :cond_7
    iget-object p2, p3, Lmnu;->b:Lmnz;

    .line 163
    .line 164
    check-cast p2, Lkgu;

    .line 165
    .line 166
    invoke-static {p2}, Lkgu;->a(Lkgu;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p3}, Lmns;->j()Lmnz;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    check-cast p2, Lkgu;

    .line 174
    .line 175
    sget-object p3, Lmls;->a:Lmls;

    .line 176
    .line 177
    invoke-virtual {p3}, Lmnz;->createBuilder()Lmns;

    .line 178
    .line 179
    .line 180
    move-result-object p3

    .line 181
    sget-object p4, Lmmy;->b:Lmmy;

    .line 182
    .line 183
    iget-object v0, p3, Lmns;->b:Lmnz;

    .line 184
    .line 185
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-nez v0, :cond_8

    .line 190
    .line 191
    invoke-virtual {p3}, Lmns;->o()V

    .line 192
    .line 193
    .line 194
    :cond_8
    iget-object v0, p3, Lmns;->b:Lmnz;

    .line 195
    .line 196
    check-cast v0, Lmls;

    .line 197
    .line 198
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 199
    .line 200
    .line 201
    iget v1, v0, Lmls;->b:I

    .line 202
    .line 203
    or-int/lit8 v1, v1, 0x1

    .line 204
    .line 205
    iput v1, v0, Lmls;->b:I

    .line 206
    .line 207
    iput-object p4, v0, Lmls;->c:Lmmy;

    .line 208
    .line 209
    invoke-virtual {p3}, Lmns;->j()Lmnz;

    .line 210
    .line 211
    .line 212
    move-result-object p3

    .line 213
    check-cast p3, Lmls;

    .line 214
    .line 215
    invoke-virtual {p0}, Lhaw;->f()Z

    .line 216
    .line 217
    .line 218
    move-result p4

    .line 219
    const-string v0, "ocrRecognizeWithBoxAndDetection"

    .line 220
    .line 221
    const-string v1, "com/google/android/apps/miphone/aiai/vision/visionkit/impl/VisionkitPipelineImpl"

    .line 222
    .line 223
    const-string v2, "VisionkitPipelineImpl.java"

    .line 224
    .line 225
    if-eqz p4, :cond_d

    .line 226
    .line 227
    :try_start_0
    invoke-direct {p0, p5, p6, p1, p2}, Lhaw;->g(JLandroid/graphics/Bitmap;Lkgu;)Lj$/util/Optional;

    .line 228
    .line 229
    .line 230
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 231
    invoke-virtual {p0}, Lj$/util/Optional;->isPresent()Z

    .line 232
    .line 233
    .line 234
    move-result p1

    .line 235
    if-eqz p1, :cond_b

    .line 236
    .line 237
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object p1

    .line 241
    sget-object p2, Lkhb;->b:Lmnx;

    .line 242
    .line 243
    check-cast p1, Lmnv;

    .line 244
    .line 245
    invoke-virtual {p1, p2}, Lmnv;->c(Lmnx;)V

    .line 246
    .line 247
    .line 248
    iget-object p1, p1, Lmnv;->i:Lmnn;

    .line 249
    .line 250
    iget-object p2, p2, Lmnx;->d:Lmnw;

    .line 251
    .line 252
    invoke-virtual {p1, p2}, Lmnn;->n(Lmnw;)Z

    .line 253
    .line 254
    .line 255
    move-result p1

    .line 256
    if-eqz p1, :cond_b

    .line 257
    .line 258
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object p0

    .line 262
    sget-object p1, Lkhb;->b:Lmnx;

    .line 263
    .line 264
    check-cast p0, Lmnv;

    .line 265
    .line 266
    invoke-virtual {p0, p1}, Lmnv;->c(Lmnx;)V

    .line 267
    .line 268
    .line 269
    iget-object p0, p0, Lmnv;->i:Lmnn;

    .line 270
    .line 271
    iget-object p2, p1, Lmnx;->d:Lmnw;

    .line 272
    .line 273
    invoke-virtual {p0, p2}, Lmnn;->k(Lmnw;)Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object p0

    .line 277
    if-nez p0, :cond_9

    .line 278
    .line 279
    iget-object p0, p1, Lmnx;->b:Ljava/lang/Object;

    .line 280
    .line 281
    goto :goto_0

    .line 282
    :cond_9
    invoke-virtual {p1, p0}, Lmnx;->ae(Ljava/lang/Object;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object p0

    .line 286
    :goto_0
    check-cast p0, Lkhb;

    .line 287
    .line 288
    iget-object p0, p0, Lkhb;->c:Lkgz;

    .line 289
    .line 290
    if-nez p0, :cond_a

    .line 291
    .line 292
    sget-object p0, Lkgz;->a:Lkgz;

    .line 293
    .line 294
    :cond_a
    iget p1, p0, Lkgz;->b:I

    .line 295
    .line 296
    and-int/lit8 p1, p1, 0x1

    .line 297
    .line 298
    if-eqz p1, :cond_c

    .line 299
    .line 300
    iget-object p3, p0, Lkgz;->c:Lmls;

    .line 301
    .line 302
    if-nez p3, :cond_c

    .line 303
    .line 304
    sget-object p3, Lmls;->a:Lmls;

    .line 305
    .line 306
    goto :goto_1

    .line 307
    :cond_b
    sget-object p0, Lhaw;->a:Llph;

    .line 308
    .line 309
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 310
    .line 311
    .line 312
    move-result-object p0

    .line 313
    const/16 p1, 0x133

    .line 314
    .line 315
    invoke-interface {p0, v1, v0, p1, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 316
    .line 317
    .line 318
    move-result-object p0

    .line 319
    check-cast p0, Llpe;

    .line 320
    .line 321
    const-string p1, "No ScreenResults detected."

    .line 322
    .line 323
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    :cond_c
    :goto_1
    return-object p3

    .line 327
    :catch_0
    move-exception v6

    .line 328
    sget-object p0, Lhaw;->a:Llph;

    .line 329
    .line 330
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    const-string v3, "ocrRecognizeWithBoxAndDetection"

    .line 335
    .line 336
    const/16 v4, 0x129

    .line 337
    .line 338
    const-string v1, "Unexpected error processing bitmap for OCR."

    .line 339
    .line 340
    const-string v2, "com/google/android/apps/miphone/aiai/vision/visionkit/impl/VisionkitPipelineImpl"

    .line 341
    .line 342
    const-string v5, "VisionkitPipelineImpl.java"

    .line 343
    .line 344
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 345
    .line 346
    .line 347
    return-object p3

    .line 348
    :cond_d
    sget-object p0, Lhaw;->a:Llph;

    .line 349
    .line 350
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 351
    .line 352
    .line 353
    move-result-object p0

    .line 354
    check-cast p0, Llpe;

    .line 355
    .line 356
    const/16 p1, 0x122

    .line 357
    .line 358
    invoke-interface {p0, v1, v0, p1, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 359
    .line 360
    .line 361
    move-result-object p0

    .line 362
    check-cast p0, Llpe;

    .line 363
    .line 364
    const-string p1, "VisionKit Pipeline is not initialized."

    .line 365
    .line 366
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 367
    .line 368
    .line 369
    return-object p3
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
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
.end method

.method public final d()V
    .locals 9

    .line 1
    invoke-virtual {p0}, Lhaw;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Lhaw;->i:Lmar;

    .line 8
    .line 9
    new-instance v1, Lhau;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Lhau;-><init>(Lhaw;)V

    .line 12
    .line 13
    .line 14
    sget-object v2, Lhaw;->h:Lj$/time/Duration;

    .line 15
    .line 16
    invoke-virtual {v2}, Lj$/time/Duration;->toMillis()J

    .line 17
    .line 18
    .line 19
    move-result-wide v2

    .line 20
    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 21
    .line 22
    invoke-interface {v0, v1, v2, v3, v4}, Lmar;->e(Ljava/util/concurrent/Callable;JLjava/util/concurrent/TimeUnit;)Lmap;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lhaw;->d:Lman;

    .line 27
    .line 28
    iget-object v0, p0, Lhaw;->b:Ljava/lang/Object;

    .line 29
    .line 30
    monitor-enter v0

    .line 31
    :try_start_0
    iget-object v1, p0, Lhaw;->e:Ljava/util/Set;

    .line 32
    .line 33
    check-cast v1, Llmy;

    .line 34
    .line 35
    invoke-virtual {v1}, Llmy;->br()Llnq;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_0

    .line 44
    .line 45
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Lhat;

    .line 50
    .line 51
    iput-object p0, v2, Lhat;->c:Lhar;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    :try_start_1
    iget-object v1, p0, Lhaw;->e:Ljava/util/Set;

    .line 55
    .line 56
    new-instance v2, Ljava/util/HashSet;

    .line 57
    .line 58
    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 59
    .line 60
    .line 61
    move-object v3, v1

    .line 62
    check-cast v3, Llmy;

    .line 63
    .line 64
    invoke-virtual {v3}, Llmy;->br()Llnq;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-eqz v4, :cond_1

    .line 73
    .line 74
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    check-cast v4, Lhat;

    .line 79
    .line 80
    iget-object v5, v4, Lhat;->b:Ljava/lang/String;

    .line 81
    .line 82
    invoke-static {v5}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    iget-object v5, v4, Lhat;->f:Lhmg;

    .line 86
    .line 87
    invoke-virtual {v5}, Lhmg;->b()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    iput-object v5, v4, Lhat;->d:Ljava/lang/String;

    .line 92
    .line 93
    invoke-virtual {v4}, Lhat;->c()Lj$/util/Optional;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    iput-object v5, v4, Lhat;->e:Lj$/util/Optional;

    .line 98
    .line 99
    iget-object v5, v4, Lhat;->a:Lhdy;

    .line 100
    .line 101
    new-instance v6, Lhas;

    .line 102
    .line 103
    invoke-direct {v6, v4}, Lhas;-><init>(Lhat;)V

    .line 104
    .line 105
    .line 106
    invoke-interface {v5, v6}, Lhdy;->g(Lhel;)V

    .line 107
    .line 108
    .line 109
    sget-object v4, Lmai;->a:Lman;

    .line 110
    .line 111
    invoke-interface {v2, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_1
    invoke-static {v2}, Lmgb;->U(Ljava/lang/Iterable;)Lngw;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    new-instance v3, Lhay;

    .line 120
    .line 121
    invoke-direct {v3, v1}, Lhay;-><init>(Ljava/util/Collection;)V

    .line 122
    .line 123
    .line 124
    sget-object v1, Llzj;->a:Llzj;

    .line 125
    .line 126
    invoke-virtual {v2, v3, v1}, Lngw;->a(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    new-instance v2, Lhav;

    .line 131
    .line 132
    invoke-direct {v2, p0}, Lhav;-><init>(Lhaw;)V

    .line 133
    .line 134
    .line 135
    sget-object v3, Llzj;->a:Llzj;

    .line 136
    .line 137
    invoke-static {v1, v2, v3}, Llys;->g(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    iput-object v1, p0, Lhaw;->c:Lman;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :catch_0
    move-exception v1

    .line 145
    move-object v8, v1

    .line 146
    const/4 v1, 0x0

    .line 147
    :try_start_2
    iput-object v1, p0, Lhaw;->c:Lman;

    .line 148
    .line 149
    sget-object p0, Lhaw;->a:Llph;

    .line 150
    .line 151
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    const-string v4, "com/google/android/apps/miphone/aiai/vision/visionkit/impl/VisionkitPipelineImpl"

    .line 156
    .line 157
    const-string v5, "initialize"

    .line 158
    .line 159
    const-string v7, "VisionkitPipelineImpl.java"

    .line 160
    .line 161
    const-string v3, "Error initializing VisionKitPipeline."

    .line 162
    .line 163
    const/16 v6, 0x81

    .line 164
    .line 165
    invoke-static/range {v2 .. v8}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 166
    .line 167
    .line 168
    :goto_2
    monitor-exit v0

    .line 169
    return-void

    .line 170
    :catchall_0
    move-exception p0

    .line 171
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 172
    throw p0

    .line 173
    :cond_2
    return-void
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
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
.end method

.method public final f()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lhaw;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Lhaw;->g:Lkgr;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    :goto_0
    monitor-exit v0

    .line 12
    return p0

    .line 13
    :catchall_0
    move-exception p0

    .line 14
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    throw p0
    .line 16
    .line 17
    .line 18
.end method
