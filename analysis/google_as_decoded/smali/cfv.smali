.class public final Lcfv;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcfc;


# static fields
.field public static final a:Llph;

.field static final b:Llhz;

.field static final c:Llhz;

.field private static final n:Llgy;


# instance fields
.field public final d:Landroid/media/AudioManager;

.field public final e:Lcji;

.field public final f:Ljava/lang/Object;

.field public final g:Lcew;

.field public h:Z

.field public volatile i:Z

.field public final j:Ljava/util/concurrent/Executor;

.field public k:Lmap;

.field final l:Landroid/media/AudioManager$AudioPlaybackCallback;

.field final m:Lcey;

.field private final o:Landroid/content/pm/PackageManager;

.field private final p:Lmar;

.field private final q:Lcez;

.field private final r:I

.field private s:Lj$/util/Optional;

.field private t:Lcfa;

.field private u:I

.field private final v:Lcjh;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcfv;->a:Llph;

    .line 4
    .line 5
    new-instance v0, Llmy;

    .line 6
    .line 7
    const-string v1, "com.viber.voip"

    .line 8
    .line 9
    invoke-direct {v0, v1}, Llmy;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lcfv;->b:Llhz;

    .line 13
    .line 14
    new-instance v0, Llmy;

    .line 15
    .line 16
    const-string v1, "org.telegram.messenger"

    .line 17
    .line 18
    invoke-direct {v0, v1}, Llmy;-><init>(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lcfv;->c:Llhz;

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    sget-object v2, Lchv;->a:Lchv;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    sget-object v4, Lchv;->a:Lchv;

    .line 36
    .line 37
    const/4 v0, 0x2

    .line 38
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    sget-object v6, Lchv;->c:Lchv;

    .line 43
    .line 44
    invoke-static/range {v1 .. v6}, Llgy;->l(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Llgy;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    sput-object v0, Lcfv;->n:Llgy;

    .line 49
    .line 50
    return-void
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

.method public constructor <init>(Landroid/content/Context;Lcji;Lmar;Lcez;Lcew;)V
    .locals 2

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
    iput-object v0, p0, Lcfv;->f:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcfv;->s:Lj$/util/Optional;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-boolean v0, p0, Lcfv;->i:Z

    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    iput v0, p0, Lcfv;->u:I

    .line 22
    .line 23
    new-instance v0, Lcfm;

    .line 24
    .line 25
    invoke-direct {v0, p0}, Lcfm;-><init>(Lcfv;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcfv;->v:Lcjh;

    .line 29
    .line 30
    new-instance v1, Lcfo;

    .line 31
    .line 32
    invoke-direct {v1, p0}, Lcfo;-><init>(Lcfv;)V

    .line 33
    .line 34
    .line 35
    iput-object v1, p0, Lcfv;->l:Landroid/media/AudioManager$AudioPlaybackCallback;

    .line 36
    .line 37
    new-instance v1, Lcfp;

    .line 38
    .line 39
    invoke-direct {v1, p0}, Lcfp;-><init>(Lcfv;)V

    .line 40
    .line 41
    .line 42
    iput-object v1, p0, Lcfv;->m:Lcey;

    .line 43
    .line 44
    const-class v1, Landroid/media/AudioManager;

    .line 45
    .line 46
    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Landroid/media/AudioManager;

    .line 51
    .line 52
    iput-object v1, p0, Lcfv;->d:Landroid/media/AudioManager;

    .line 53
    .line 54
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iput-object p1, p0, Lcfv;->o:Landroid/content/pm/PackageManager;

    .line 59
    .line 60
    iput-object p2, p0, Lcfv;->e:Lcji;

    .line 61
    .line 62
    invoke-static {p2}, Lcfv;->c(Lcji;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    iput-boolean p1, p0, Lcfv;->h:Z

    .line 67
    .line 68
    invoke-interface {p2, v0}, Lcji;->A(Lcjh;)V

    .line 69
    .line 70
    .line 71
    iput-object p3, p0, Lcfv;->p:Lmar;

    .line 72
    .line 73
    new-instance p1, Lmbb;

    .line 74
    .line 75
    invoke-direct {p1, p3}, Lmbb;-><init>(Ljava/util/concurrent/Executor;)V

    .line 76
    .line 77
    .line 78
    iput-object p1, p0, Lcfv;->j:Ljava/util/concurrent/Executor;

    .line 79
    .line 80
    const/16 p1, 0x12c

    .line 81
    .line 82
    iput p1, p0, Lcfv;->r:I

    .line 83
    .line 84
    iput-object p4, p0, Lcfv;->q:Lcez;

    .line 85
    .line 86
    iput-object p5, p0, Lcfv;->g:Lcew;

    .line 87
    .line 88
    return-void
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
.end method

.method public static c(Lcji;)Z
    .locals 1

    .line 1
    invoke-interface {p0}, Lcji;->J()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, Lcji;->D()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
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

.method static bridge synthetic d(Lcfv;Ljava/util/List;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lcfv;->b(Ljava/util/List;Z)V

    .line 3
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
.method final a(Ljava/util/List;)Lcfu;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v3, 0x0

    .line 12
    move-object v5, v3

    .line 13
    const/4 v6, 0x0

    .line 14
    const/4 v7, 0x0

    .line 15
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v8

    .line 19
    const/4 v10, 0x1

    .line 20
    if-eqz v8, :cond_1c

    .line 21
    .line 22
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    check-cast v8, Landroid/media/AudioPlaybackConfiguration;

    .line 27
    .line 28
    invoke-virtual {v8}, Landroid/media/AudioPlaybackConfiguration;->getClientUid()I

    .line 29
    .line 30
    .line 31
    move-result v12

    .line 32
    const-string v13, "getMediaStreamInfo"

    .line 33
    .line 34
    const-string v14, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl"

    .line 35
    .line 36
    const-string v15, "AudioPlaybackSourceObserverImpl.java"

    .line 37
    .line 38
    if-ne v12, v1, :cond_0

    .line 39
    .line 40
    sget-object v8, Lcfv;->a:Llph;

    .line 41
    .line 42
    invoke-virtual {v8}, Llns;->e()Lloq;

    .line 43
    .line 44
    .line 45
    move-result-object v8

    .line 46
    check-cast v8, Llpe;

    .line 47
    .line 48
    const/16 v9, 0x10d

    .line 49
    .line 50
    invoke-interface {v8, v14, v13, v9, v15}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 51
    .line 52
    .line 53
    move-result-object v8

    .line 54
    check-cast v8, Llpe;

    .line 55
    .line 56
    const-string v9, "getMediaStreamInfo(): Skipping as same uid (%d)"

    .line 57
    .line 58
    invoke-interface {v8, v9, v1}, Llpe;->t(Ljava/lang/String;I)V

    .line 59
    .line 60
    .line 61
    goto/16 :goto_8

    .line 62
    .line 63
    :cond_0
    invoke-virtual {v8}, Landroid/media/AudioPlaybackConfiguration;->getAudioAttributes()Landroid/media/AudioAttributes;

    .line 64
    .line 65
    .line 66
    move-result-object v12

    .line 67
    invoke-virtual {v12}, Landroid/media/AudioAttributes;->getUsage()I

    .line 68
    .line 69
    .line 70
    move-result v12

    .line 71
    invoke-virtual {v8}, Landroid/media/AudioPlaybackConfiguration;->getAudioAttributes()Landroid/media/AudioAttributes;

    .line 72
    .line 73
    .line 74
    move-result-object v16

    .line 75
    invoke-virtual/range {v16 .. v16}, Landroid/media/AudioAttributes;->getContentType()I

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    invoke-virtual {v8}, Landroid/media/AudioPlaybackConfiguration;->getClientUid()I

    .line 80
    .line 81
    .line 82
    move-result v9

    .line 83
    const/4 v11, 0x4

    .line 84
    if-eq v4, v11, :cond_1a

    .line 85
    .line 86
    if-eq v12, v10, :cond_1

    .line 87
    .line 88
    if-nez v12, :cond_2

    .line 89
    .line 90
    const/4 v12, 0x0

    .line 91
    :cond_1
    iget-boolean v4, v0, Lcfv;->h:Z

    .line 92
    .line 93
    if-eqz v4, :cond_2

    .line 94
    .line 95
    iget-object v4, v0, Lcfv;->d:Landroid/media/AudioManager;

    .line 96
    .line 97
    invoke-virtual {v4}, Landroid/media/AudioManager;->getMode()I

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    if-eqz v4, :cond_2

    .line 102
    .line 103
    sget-object v4, Lcfv;->a:Llph;

    .line 104
    .line 105
    invoke-virtual {v4}, Llns;->e()Lloq;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    check-cast v4, Llpe;

    .line 110
    .line 111
    const/16 v8, 0x11d

    .line 112
    .line 113
    invoke-interface {v4, v14, v13, v8, v15}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    check-cast v4, Llpe;

    .line 118
    .line 119
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    .line 121
    .line 122
    move-result-object v8

    .line 123
    iget-object v9, v0, Lcfv;->d:Landroid/media/AudioManager;

    .line 124
    .line 125
    invoke-virtual {v9}, Landroid/media/AudioManager;->getMode()I

    .line 126
    .line 127
    .line 128
    move-result v9

    .line 129
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 130
    .line 131
    .line 132
    move-result-object v9

    .line 133
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 134
    .line 135
    .line 136
    move-result-object v10

    .line 137
    const-string v11, "getMediaStreamInfo(): clientUid: %s, Audio mode (%d) differs from MODE_NORMAL - skipping media usage (%d)"

    .line 138
    .line 139
    invoke-interface {v4, v11, v8, v9, v10}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    goto/16 :goto_8

    .line 143
    .line 144
    :cond_2
    iget-object v4, v0, Lcfv;->o:Landroid/content/pm/PackageManager;

    .line 145
    .line 146
    invoke-virtual {v4, v9}, Landroid/content/pm/PackageManager;->getNameForUid(I)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    const/4 v11, 0x2

    .line 151
    if-ne v12, v11, :cond_6

    .line 152
    .line 153
    iget-boolean v11, v0, Lcfv;->h:Z

    .line 154
    .line 155
    if-nez v11, :cond_3

    .line 156
    .line 157
    sget-object v4, Lcfv;->a:Llph;

    .line 158
    .line 159
    invoke-virtual {v4}, Llns;->e()Lloq;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    check-cast v4, Llpe;

    .line 164
    .line 165
    const/16 v8, 0x12b

    .line 166
    .line 167
    invoke-interface {v4, v14, v13, v8, v15}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    check-cast v4, Llpe;

    .line 172
    .line 173
    const-string v8, "getMediaStreamInfo(): Skipping USAGE_VOICE_COMMUNICATION - captions for calls is disabled."

    .line 174
    .line 175
    invoke-interface {v4, v8}, Llpe;->s(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    goto/16 :goto_8

    .line 179
    .line 180
    :cond_3
    iget-object v11, v0, Lcfv;->d:Landroid/media/AudioManager;

    .line 181
    .line 182
    invoke-virtual {v11}, Landroid/media/AudioManager;->getMode()I

    .line 183
    .line 184
    .line 185
    move-result v11

    .line 186
    const/4 v12, 0x3

    .line 187
    if-eq v11, v12, :cond_5

    .line 188
    .line 189
    sget-object v11, Lcfv;->b:Llhz;

    .line 190
    .line 191
    invoke-virtual {v11, v4}, Llhz;->contains(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v11

    .line 195
    if-eqz v11, :cond_4

    .line 196
    .line 197
    sget-object v4, Lcfv;->a:Llph;

    .line 198
    .line 199
    invoke-virtual {v4}, Llns;->e()Lloq;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    check-cast v4, Llpe;

    .line 204
    .line 205
    const/16 v8, 0x133

    .line 206
    .line 207
    invoke-interface {v4, v14, v13, v8, v15}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 208
    .line 209
    .line 210
    move-result-object v4

    .line 211
    check-cast v4, Llpe;

    .line 212
    .line 213
    iget-object v8, v0, Lcfv;->d:Landroid/media/AudioManager;

    .line 214
    .line 215
    const-string v9, "getMediaStreamInfo(): Audio mode (%d) differs from MODE_IN_COMMUNICATION. Skipping USAGE_VOICE_COMMUNICATION."

    .line 216
    .line 217
    invoke-virtual {v8}, Landroid/media/AudioManager;->getMode()I

    .line 218
    .line 219
    .line 220
    move-result v8

    .line 221
    invoke-interface {v4, v9, v8}, Llpe;->t(Ljava/lang/String;I)V

    .line 222
    .line 223
    .line 224
    iget-object v4, v0, Lcfv;->g:Lcew;

    .line 225
    .line 226
    new-instance v8, Lpac;

    .line 227
    .line 228
    invoke-direct {v8, v0}, Lpac;-><init>(Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    invoke-interface {v4, v8}, Lcew;->b(Lpac;)V

    .line 232
    .line 233
    .line 234
    goto/16 :goto_8

    .line 235
    .line 236
    :cond_4
    sget-object v11, Lcfv;->a:Llph;

    .line 237
    .line 238
    invoke-virtual {v11}, Llns;->e()Lloq;

    .line 239
    .line 240
    .line 241
    move-result-object v11

    .line 242
    check-cast v11, Llpe;

    .line 243
    .line 244
    const/16 v12, 0x146

    .line 245
    .line 246
    invoke-interface {v11, v14, v13, v12, v15}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 247
    .line 248
    .line 249
    move-result-object v11

    .line 250
    check-cast v11, Llpe;

    .line 251
    .line 252
    iget-object v12, v0, Lcfv;->d:Landroid/media/AudioManager;

    .line 253
    .line 254
    const-string v10, "getMediaStreamInfo(): Audio mode (%d) differs from MODE_IN_COMMUNICATION. Not skipping for package \'%s\'."

    .line 255
    .line 256
    invoke-virtual {v12}, Landroid/media/AudioManager;->getMode()I

    .line 257
    .line 258
    .line 259
    move-result v12

    .line 260
    invoke-interface {v11, v10, v12, v4}, Llpe;->z(Ljava/lang/String;ILjava/lang/Object;)V

    .line 261
    .line 262
    .line 263
    :cond_5
    const/4 v12, 0x2

    .line 264
    :cond_6
    sget-object v10, Lcfv;->n:Llgy;

    .line 265
    .line 266
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 267
    .line 268
    .line 269
    move-result-object v11

    .line 270
    invoke-virtual {v10, v11}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v10

    .line 274
    check-cast v10, Lchv;

    .line 275
    .line 276
    if-eqz v10, :cond_1a

    .line 277
    .line 278
    sget-object v11, Lchv;->c:Lchv;

    .line 279
    .line 280
    if-ne v10, v11, :cond_f

    .line 281
    .line 282
    invoke-virtual {v8}, Landroid/media/AudioPlaybackConfiguration;->getClientUid()I

    .line 283
    .line 284
    .line 285
    move-result v11

    .line 286
    iget-object v12, v0, Lcfv;->o:Landroid/content/pm/PackageManager;

    .line 287
    .line 288
    invoke-virtual {v12, v11}, Landroid/content/pm/PackageManager;->getNameForUid(I)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v12

    .line 292
    sget-object v17, Lcfv;->a:Llph;

    .line 293
    .line 294
    invoke-virtual/range {v17 .. v17}, Llns;->e()Lloq;

    .line 295
    .line 296
    .line 297
    move-result-object v18

    .line 298
    move/from16 v19, v1

    .line 299
    .line 300
    move-object/from16 v1, v18

    .line 301
    .line 302
    check-cast v1, Llpe;

    .line 303
    .line 304
    move-object/from16 v18, v2

    .line 305
    .line 306
    const/16 v2, 0x254

    .line 307
    .line 308
    move/from16 v20, v7

    .line 309
    .line 310
    const-string v7, "isFakeVoipStartEvent"

    .line 311
    .line 312
    invoke-interface {v1, v14, v7, v2, v15}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 313
    .line 314
    .line 315
    move-result-object v1

    .line 316
    check-cast v1, Llpe;

    .line 317
    .line 318
    invoke-virtual {v8}, Landroid/media/AudioPlaybackConfiguration;->getPlayerState()I

    .line 319
    .line 320
    .line 321
    move-result v2

    .line 322
    move/from16 v21, v6

    .line 323
    .line 324
    const-string v6, "isFakeVoipStartEvent(): State: %d. Playback UID: %d"

    .line 325
    .line 326
    invoke-interface {v1, v6, v2, v11}, Llpe;->x(Ljava/lang/String;II)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v8}, Landroid/media/AudioPlaybackConfiguration;->getPlayerState()I

    .line 330
    .line 331
    .line 332
    move-result v1

    .line 333
    const/4 v2, 0x2

    .line 334
    if-eq v1, v2, :cond_7

    .line 335
    .line 336
    move-object/from16 v22, v10

    .line 337
    .line 338
    goto/16 :goto_2

    .line 339
    .line 340
    :cond_7
    iget-object v1, v0, Lcfv;->q:Lcez;

    .line 341
    .line 342
    invoke-interface {v1}, Lcez;->a()Llgq;

    .line 343
    .line 344
    .line 345
    move-result-object v1

    .line 346
    invoke-virtual/range {v17 .. v17}, Llns;->e()Lloq;

    .line 347
    .line 348
    .line 349
    move-result-object v2

    .line 350
    check-cast v2, Llpe;

    .line 351
    .line 352
    const/16 v6, 0x25e

    .line 353
    .line 354
    invoke-interface {v2, v14, v7, v6, v15}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 355
    .line 356
    .line 357
    move-result-object v2

    .line 358
    check-cast v2, Llpe;

    .line 359
    .line 360
    invoke-virtual {v1}, Llgq;->size()I

    .line 361
    .line 362
    .line 363
    move-result v6

    .line 364
    move-object/from16 v22, v10

    .line 365
    .line 366
    const-string v10, "isFakeVoipStartEvent(): Recordings list size: %d"

    .line 367
    .line 368
    invoke-interface {v2, v10, v6}, Llpe;->t(Ljava/lang/String;I)V

    .line 369
    .line 370
    .line 371
    iget-object v2, v0, Lcfv;->e:Lcji;

    .line 372
    .line 373
    invoke-interface {v2}, Lcji;->C()Z

    .line 374
    .line 375
    .line 376
    move-result v2

    .line 377
    if-eqz v2, :cond_8

    .line 378
    .line 379
    invoke-virtual/range {v17 .. v17}, Llns;->e()Lloq;

    .line 380
    .line 381
    .line 382
    move-result-object v2

    .line 383
    check-cast v2, Llpe;

    .line 384
    .line 385
    const/16 v6, 0x262

    .line 386
    .line 387
    invoke-interface {v2, v14, v7, v6, v15}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 388
    .line 389
    .line 390
    move-result-object v2

    .line 391
    check-cast v2, Llpe;

    .line 392
    .line 393
    const-string v6, "isFakeVoipStartEvent(): This audio recording configuration is not our target."

    .line 394
    .line 395
    invoke-interface {v2, v6}, Llpe;->s(Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    invoke-virtual {v1}, Llgq;->isEmpty()Z

    .line 399
    .line 400
    .line 401
    move-result v2

    .line 402
    if-nez v2, :cond_b

    .line 403
    .line 404
    invoke-static {v1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 405
    .line 406
    .line 407
    move-result-object v1

    .line 408
    new-instance v2, Lcfj;

    .line 409
    .line 410
    invoke-direct {v2, v11}, Lcfj;-><init>(I)V

    .line 411
    .line 412
    .line 413
    invoke-interface {v1, v2}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 414
    .line 415
    .line 416
    move-result-object v1

    .line 417
    new-instance v2, Lcfk;

    .line 418
    .line 419
    invoke-direct {v2}, Lcfk;-><init>()V

    .line 420
    .line 421
    .line 422
    invoke-interface {v1, v2}, Lj$/util/stream/Stream;->allMatch(Ljava/util/function/Predicate;)Z

    .line 423
    .line 424
    .line 425
    move-result v1

    .line 426
    if-eqz v1, :cond_b

    .line 427
    .line 428
    goto/16 :goto_3

    .line 429
    .line 430
    :cond_8
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 431
    .line 432
    .line 433
    move-result v2

    .line 434
    const/4 v6, 0x0

    .line 435
    :goto_1
    if-ge v6, v2, :cond_a

    .line 436
    .line 437
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 438
    .line 439
    .line 440
    move-result-object v7

    .line 441
    check-cast v7, Lcex;

    .line 442
    .line 443
    iget v10, v7, Lcex;->a:I

    .line 444
    .line 445
    move-object/from16 v17, v1

    .line 446
    .line 447
    const/4 v1, 0x7

    .line 448
    if-ne v10, v1, :cond_9

    .line 449
    .line 450
    iget v1, v7, Lcex;->b:I

    .line 451
    .line 452
    if-eq v1, v11, :cond_b

    .line 453
    .line 454
    :cond_9
    add-int/lit8 v6, v6, 0x1

    .line 455
    .line 456
    move-object/from16 v1, v17

    .line 457
    .line 458
    goto :goto_1

    .line 459
    :cond_a
    iget-object v1, v0, Lcfv;->s:Lj$/util/Optional;

    .line 460
    .line 461
    invoke-virtual {v1}, Lj$/util/Optional;->isEmpty()Z

    .line 462
    .line 463
    .line 464
    move-result v1

    .line 465
    if-nez v1, :cond_e

    .line 466
    .line 467
    iget-object v1, v0, Lcfv;->s:Lj$/util/Optional;

    .line 468
    .line 469
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 470
    .line 471
    .line 472
    move-result-object v1

    .line 473
    check-cast v1, Lcfr;

    .line 474
    .line 475
    iget-object v2, v1, Lcfr;->e:Lchv;

    .line 476
    .line 477
    sget-object v6, Lchv;->c:Lchv;

    .line 478
    .line 479
    if-ne v2, v6, :cond_e

    .line 480
    .line 481
    sget-object v2, Lcfv;->c:Llhz;

    .line 482
    .line 483
    invoke-virtual {v2, v12}, Llhz;->contains(Ljava/lang/Object;)Z

    .line 484
    .line 485
    .line 486
    move-result v2

    .line 487
    if-eqz v2, :cond_e

    .line 488
    .line 489
    iget-object v2, v1, Lcfr;->d:Llhz;

    .line 490
    .line 491
    invoke-virtual {v2, v12}, Llhz;->contains(Ljava/lang/Object;)Z

    .line 492
    .line 493
    .line 494
    move-result v2

    .line 495
    if-eqz v2, :cond_e

    .line 496
    .line 497
    iget v1, v1, Lcfr;->b:I

    .line 498
    .line 499
    if-nez v1, :cond_e

    .line 500
    .line 501
    :cond_b
    :goto_2
    invoke-virtual {v8}, Landroid/media/AudioPlaybackConfiguration;->getPlayerState()I

    .line 502
    .line 503
    .line 504
    move-result v1

    .line 505
    const/4 v2, 0x2

    .line 506
    if-eq v1, v2, :cond_c

    .line 507
    .line 508
    goto/16 :goto_4

    .line 509
    .line 510
    :cond_c
    invoke-virtual {v8}, Landroid/media/AudioPlaybackConfiguration;->getClientUid()I

    .line 511
    .line 512
    .line 513
    move-result v1

    .line 514
    iget-object v2, v0, Lcfv;->o:Landroid/content/pm/PackageManager;

    .line 515
    .line 516
    invoke-virtual {v2, v1}, Landroid/content/pm/PackageManager;->getNameForUid(I)Ljava/lang/String;

    .line 517
    .line 518
    .line 519
    move-result-object v1

    .line 520
    const-string v2, "com.google.android.ims"

    .line 521
    .line 522
    invoke-static {v1, v2}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 523
    .line 524
    .line 525
    move-result v1

    .line 526
    if-eqz v1, :cond_10

    .line 527
    .line 528
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 529
    .line 530
    .line 531
    move-result-object v1

    .line 532
    :cond_d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 533
    .line 534
    .line 535
    move-result v2

    .line 536
    if-eqz v2, :cond_10

    .line 537
    .line 538
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 539
    .line 540
    .line 541
    move-result-object v2

    .line 542
    check-cast v2, Landroid/media/AudioPlaybackConfiguration;

    .line 543
    .line 544
    invoke-virtual {v2}, Landroid/media/AudioPlaybackConfiguration;->getAudioAttributes()Landroid/media/AudioAttributes;

    .line 545
    .line 546
    .line 547
    move-result-object v6

    .line 548
    invoke-virtual {v6}, Landroid/media/AudioAttributes;->getUsage()I

    .line 549
    .line 550
    .line 551
    move-result v6

    .line 552
    const/16 v7, 0xf

    .line 553
    .line 554
    if-ne v6, v7, :cond_d

    .line 555
    .line 556
    iget-object v6, v0, Lcfv;->o:Landroid/content/pm/PackageManager;

    .line 557
    .line 558
    invoke-virtual {v2}, Landroid/media/AudioPlaybackConfiguration;->getClientUid()I

    .line 559
    .line 560
    .line 561
    move-result v2

    .line 562
    invoke-virtual {v6, v2}, Landroid/content/pm/PackageManager;->getNameForUid(I)Ljava/lang/String;

    .line 563
    .line 564
    .line 565
    move-result-object v2

    .line 566
    const-string v6, "com.google.android.dialer"

    .line 567
    .line 568
    invoke-static {v2, v6}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 569
    .line 570
    .line 571
    move-result v2

    .line 572
    if-eqz v2, :cond_d

    .line 573
    .line 574
    sget-object v1, Lcfv;->a:Llph;

    .line 575
    .line 576
    invoke-virtual {v1}, Llns;->e()Lloq;

    .line 577
    .line 578
    .line 579
    move-result-object v2

    .line 580
    check-cast v2, Llpe;

    .line 581
    .line 582
    const-string v4, "isFakeFiVoipStartEvent"

    .line 583
    .line 584
    const/16 v6, 0x298

    .line 585
    .line 586
    invoke-interface {v2, v14, v4, v6, v15}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 587
    .line 588
    .line 589
    move-result-object v2

    .line 590
    check-cast v2, Llpe;

    .line 591
    .line 592
    const-string v4, "isFakeVoipStartEvent(): Fi VOIP and Dialer is capturing voip"

    .line 593
    .line 594
    invoke-interface {v2, v4}, Llpe;->s(Ljava/lang/String;)V

    .line 595
    .line 596
    .line 597
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 598
    .line 599
    .line 600
    move-result-object v1

    .line 601
    check-cast v1, Llpe;

    .line 602
    .line 603
    const/16 v2, 0x162

    .line 604
    .line 605
    invoke-interface {v1, v14, v13, v2, v15}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 606
    .line 607
    .line 608
    move-result-object v1

    .line 609
    check-cast v1, Llpe;

    .line 610
    .line 611
    const-string v2, "getMediaStreamInfo() : Fake Fi VOIP start event detected - skipping playback configuration."

    .line 612
    .line 613
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 614
    .line 615
    .line 616
    goto/16 :goto_9

    .line 617
    .line 618
    :cond_e
    :goto_3
    sget-object v1, Lcfv;->a:Llph;

    .line 619
    .line 620
    invoke-virtual {v1}, Llns;->e()Lloq;

    .line 621
    .line 622
    .line 623
    move-result-object v2

    .line 624
    check-cast v2, Llpe;

    .line 625
    .line 626
    const/16 v6, 0x155

    .line 627
    .line 628
    invoke-interface {v2, v14, v13, v6, v15}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 629
    .line 630
    .line 631
    move-result-object v2

    .line 632
    check-cast v2, Llpe;

    .line 633
    .line 634
    const-string v6, "getMediaStreamInfo(): Fake VOIP start event detected for package: \'%s\' - skipping playback configuration."

    .line 635
    .line 636
    invoke-interface {v2, v6, v4}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 637
    .line 638
    .line 639
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 640
    .line 641
    .line 642
    move-result-object v1

    .line 643
    check-cast v1, Llpe;

    .line 644
    .line 645
    const/16 v2, 0x15a

    .line 646
    .line 647
    invoke-interface {v1, v14, v13, v2, v15}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 648
    .line 649
    .line 650
    move-result-object v1

    .line 651
    check-cast v1, Llpe;

    .line 652
    .line 653
    const-string v2, "getMediaStreamInfo(): Fake VOIP start event detected for uid: \'%s\' - skipping playback configuration."

    .line 654
    .line 655
    invoke-interface {v1, v2, v9}, Llpe;->t(Ljava/lang/String;I)V

    .line 656
    .line 657
    .line 658
    goto/16 :goto_9

    .line 659
    .line 660
    :cond_f
    move/from16 v19, v1

    .line 661
    .line 662
    move-object/from16 v18, v2

    .line 663
    .line 664
    move/from16 v21, v6

    .line 665
    .line 666
    move/from16 v20, v7

    .line 667
    .line 668
    move-object/from16 v22, v10

    .line 669
    .line 670
    :cond_10
    :goto_4
    invoke-virtual {v8}, Landroid/media/AudioPlaybackConfiguration;->getAudioAttributes()Landroid/media/AudioAttributes;

    .line 671
    .line 672
    .line 673
    move-result-object v1

    .line 674
    invoke-virtual {v1}, Landroid/media/AudioAttributes;->getAllowedCapturePolicy()I

    .line 675
    .line 676
    .line 677
    move-result v1

    .line 678
    const/4 v2, 0x3

    .line 679
    if-ne v1, v2, :cond_11

    .line 680
    .line 681
    goto :goto_5

    .line 682
    :cond_11
    if-nez v4, :cond_12

    .line 683
    .line 684
    goto :goto_6

    .line 685
    :cond_12
    iget-object v1, v0, Lcfv;->e:Lcji;

    .line 686
    .line 687
    invoke-interface {v1}, Lcji;->y()Ljava/util/Set;

    .line 688
    .line 689
    .line 690
    move-result-object v1

    .line 691
    invoke-interface {v1, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 692
    .line 693
    .line 694
    move-result v1

    .line 695
    if-eqz v1, :cond_15

    .line 696
    .line 697
    :goto_5
    invoke-virtual {v8}, Landroid/media/AudioPlaybackConfiguration;->getPlayerState()I

    .line 698
    .line 699
    .line 700
    move-result v1

    .line 701
    const/4 v2, 0x2

    .line 702
    if-ne v1, v2, :cond_1b

    .line 703
    .line 704
    sget-object v1, Lcfv;->a:Llph;

    .line 705
    .line 706
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 707
    .line 708
    .line 709
    move-result-object v1

    .line 710
    check-cast v1, Llpe;

    .line 711
    .line 712
    const/16 v2, 0x16c

    .line 713
    .line 714
    invoke-interface {v1, v14, v13, v2, v15}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 715
    .line 716
    .line 717
    move-result-object v1

    .line 718
    check-cast v1, Llpe;

    .line 719
    .line 720
    invoke-virtual {v8}, Landroid/media/AudioPlaybackConfiguration;->getClientPid()I

    .line 721
    .line 722
    .line 723
    move-result v2

    .line 724
    invoke-virtual {v8}, Landroid/media/AudioPlaybackConfiguration;->getClientUid()I

    .line 725
    .line 726
    .line 727
    move-result v6

    .line 728
    const-string v7, "getMediaStreamInfo(): found opted out stream for pid %d, uid %d."

    .line 729
    .line 730
    invoke-interface {v1, v7, v2, v6}, Llpe;->x(Ljava/lang/String;II)V

    .line 731
    .line 732
    .line 733
    if-eqz v4, :cond_14

    .line 734
    .line 735
    if-nez v5, :cond_13

    .line 736
    .line 737
    new-instance v1, Llhx;

    .line 738
    .line 739
    invoke-direct {v1}, Llhx;-><init>()V

    .line 740
    .line 741
    .line 742
    move-object v5, v1

    .line 743
    :cond_13
    invoke-virtual {v5, v4}, Llhx;->j(Ljava/lang/Object;)V

    .line 744
    .line 745
    .line 746
    :cond_14
    move-object/from16 v2, v18

    .line 747
    .line 748
    move/from16 v1, v19

    .line 749
    .line 750
    move/from16 v7, v20

    .line 751
    .line 752
    const/4 v6, 0x1

    .line 753
    goto/16 :goto_0

    .line 754
    .line 755
    :cond_15
    :goto_6
    invoke-virtual {v8}, Landroid/media/AudioPlaybackConfiguration;->getPlayerState()I

    .line 756
    .line 757
    .line 758
    move-result v1

    .line 759
    const/4 v2, 0x2

    .line 760
    if-eq v1, v2, :cond_17

    .line 761
    .line 762
    const/4 v2, 0x3

    .line 763
    if-eq v1, v2, :cond_16

    .line 764
    .line 765
    goto :goto_9

    .line 766
    :cond_16
    move-object/from16 v2, v18

    .line 767
    .line 768
    move/from16 v1, v19

    .line 769
    .line 770
    move/from16 v6, v21

    .line 771
    .line 772
    const/4 v7, 0x1

    .line 773
    goto/16 :goto_0

    .line 774
    .line 775
    :cond_17
    sget-object v1, Lcfv;->a:Llph;

    .line 776
    .line 777
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 778
    .line 779
    .line 780
    move-result-object v1

    .line 781
    check-cast v1, Llpe;

    .line 782
    .line 783
    const/16 v2, 0x17f

    .line 784
    .line 785
    invoke-interface {v1, v14, v13, v2, v15}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 786
    .line 787
    .line 788
    move-result-object v1

    .line 789
    check-cast v1, Llpe;

    .line 790
    .line 791
    invoke-virtual {v8}, Landroid/media/AudioPlaybackConfiguration;->getClientUid()I

    .line 792
    .line 793
    .line 794
    move-result v2

    .line 795
    const-string v6, "getMediaStreamInfo(): found PLAYER_STATE_STARTED for uid %d"

    .line 796
    .line 797
    invoke-interface {v1, v6, v2}, Llpe;->t(Ljava/lang/String;I)V

    .line 798
    .line 799
    .line 800
    if-nez v3, :cond_18

    .line 801
    .line 802
    sget v1, Llgq;->d:I

    .line 803
    .line 804
    new-instance v1, Llgl;

    .line 805
    .line 806
    invoke-direct {v1}, Llgl;-><init>()V

    .line 807
    .line 808
    .line 809
    move-object v3, v1

    .line 810
    :cond_18
    iget-object v1, v0, Lcfv;->d:Landroid/media/AudioManager;

    .line 811
    .line 812
    invoke-virtual {v8}, Landroid/media/AudioPlaybackConfiguration;->getAudioAttributes()Landroid/media/AudioAttributes;

    .line 813
    .line 814
    .line 815
    move-result-object v2

    .line 816
    invoke-virtual {v2}, Landroid/media/AudioAttributes;->getVolumeControlStream()I

    .line 817
    .line 818
    .line 819
    move-result v2

    .line 820
    invoke-virtual {v1, v2}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 821
    .line 822
    .line 823
    move-result v1

    .line 824
    invoke-static {}, Lcfr;->a()Lcfq;

    .line 825
    .line 826
    .line 827
    move-result-object v2

    .line 828
    invoke-virtual {v2, v9}, Lcfq;->c(I)V

    .line 829
    .line 830
    .line 831
    const/4 v6, 0x0

    .line 832
    invoke-virtual {v2, v6}, Lcfq;->e(I)V

    .line 833
    .line 834
    .line 835
    move-object/from16 v10, v22

    .line 836
    .line 837
    invoke-virtual {v2, v10}, Lcfq;->b(Lchv;)V

    .line 838
    .line 839
    .line 840
    invoke-virtual {v2, v1}, Lcfq;->f(I)V

    .line 841
    .line 842
    .line 843
    if-nez v4, :cond_19

    .line 844
    .line 845
    sget-object v1, Llmi;->a:Llmi;

    .line 846
    .line 847
    goto :goto_7

    .line 848
    :cond_19
    new-instance v1, Llmy;

    .line 849
    .line 850
    invoke-direct {v1, v4}, Llmy;-><init>(Ljava/lang/Object;)V

    .line 851
    .line 852
    .line 853
    :goto_7
    invoke-virtual {v2, v1}, Lcfq;->d(Llhz;)V

    .line 854
    .line 855
    .line 856
    invoke-virtual {v2}, Lcfq;->a()Lcfr;

    .line 857
    .line 858
    .line 859
    move-result-object v1

    .line 860
    invoke-virtual {v3, v1}, Llgl;->h(Ljava/lang/Object;)V

    .line 861
    .line 862
    .line 863
    goto :goto_9

    .line 864
    :cond_1a
    :goto_8
    move/from16 v19, v1

    .line 865
    .line 866
    move-object/from16 v18, v2

    .line 867
    .line 868
    move/from16 v21, v6

    .line 869
    .line 870
    move/from16 v20, v7

    .line 871
    .line 872
    :cond_1b
    :goto_9
    move-object/from16 v2, v18

    .line 873
    .line 874
    move/from16 v1, v19

    .line 875
    .line 876
    move/from16 v7, v20

    .line 877
    .line 878
    move/from16 v6, v21

    .line 879
    .line 880
    goto/16 :goto_0

    .line 881
    .line 882
    :cond_1c
    move/from16 v21, v6

    .line 883
    .line 884
    move/from16 v20, v7

    .line 885
    .line 886
    new-instance v0, Lcft;

    .line 887
    .line 888
    invoke-direct {v0}, Lcft;-><init>()V

    .line 889
    .line 890
    .line 891
    sget v1, Llgq;->d:I

    .line 892
    .line 893
    sget-object v1, Llmc;->a:Llgq;

    .line 894
    .line 895
    invoke-virtual {v0, v1}, Lcft;->b(Llgq;)V

    .line 896
    .line 897
    .line 898
    if-eqz v3, :cond_1d

    .line 899
    .line 900
    const/4 v1, 0x0

    .line 901
    invoke-virtual {v0, v1}, Lcft;->c(I)V

    .line 902
    .line 903
    .line 904
    invoke-virtual {v3}, Llgl;->g()Llgq;

    .line 905
    .line 906
    .line 907
    move-result-object v1

    .line 908
    invoke-virtual {v0, v1}, Lcft;->b(Llgq;)V

    .line 909
    .line 910
    .line 911
    invoke-virtual {v0}, Lcft;->a()Lcfu;

    .line 912
    .line 913
    .line 914
    move-result-object v0

    .line 915
    return-object v0

    .line 916
    :cond_1d
    const/4 v1, 0x0

    .line 917
    if-eqz v21, :cond_1f

    .line 918
    .line 919
    const/4 v2, 0x3

    .line 920
    invoke-virtual {v0, v2}, Lcft;->c(I)V

    .line 921
    .line 922
    .line 923
    invoke-static {}, Lcfr;->a()Lcfq;

    .line 924
    .line 925
    .line 926
    move-result-object v3

    .line 927
    invoke-virtual {v3, v1}, Lcfq;->c(I)V

    .line 928
    .line 929
    .line 930
    invoke-virtual {v3, v2}, Lcfq;->e(I)V

    .line 931
    .line 932
    .line 933
    sget-object v1, Lchv;->a:Lchv;

    .line 934
    .line 935
    invoke-virtual {v3, v1}, Lcfq;->b(Lchv;)V

    .line 936
    .line 937
    .line 938
    if-nez v5, :cond_1e

    .line 939
    .line 940
    sget-object v1, Llmi;->a:Llmi;

    .line 941
    .line 942
    goto :goto_a

    .line 943
    :cond_1e
    invoke-virtual {v5}, Llhx;->g()Llhz;

    .line 944
    .line 945
    .line 946
    move-result-object v1

    .line 947
    :goto_a
    invoke-virtual {v3, v1}, Lcfq;->d(Llhz;)V

    .line 948
    .line 949
    .line 950
    invoke-virtual {v3}, Lcfq;->a()Lcfr;

    .line 951
    .line 952
    .line 953
    move-result-object v1

    .line 954
    invoke-static {v1}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 955
    .line 956
    .line 957
    move-result-object v1

    .line 958
    invoke-virtual {v0, v1}, Lcft;->b(Llgq;)V

    .line 959
    .line 960
    .line 961
    invoke-virtual {v0}, Lcft;->a()Lcfu;

    .line 962
    .line 963
    .line 964
    move-result-object v0

    .line 965
    return-object v0

    .line 966
    :cond_1f
    if-eqz v20, :cond_20

    .line 967
    .line 968
    const/4 v1, 0x1

    .line 969
    invoke-virtual {v0, v1}, Lcft;->c(I)V

    .line 970
    .line 971
    .line 972
    invoke-virtual {v0}, Lcft;->a()Lcfu;

    .line 973
    .line 974
    .line 975
    move-result-object v0

    .line 976
    return-object v0

    .line 977
    :cond_20
    const/4 v1, 0x2

    .line 978
    invoke-virtual {v0, v1}, Lcft;->c(I)V

    .line 979
    .line 980
    .line 981
    invoke-virtual {v0}, Lcft;->a()Lcfu;

    .line 982
    .line 983
    .line 984
    move-result-object v0

    .line 985
    return-object v0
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
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
    .line 1341
    .line 1342
    .line 1343
    .line 1344
    .line 1345
    .line 1346
    .line 1347
    .line 1348
    .line 1349
    .line 1350
    .line 1351
    .line 1352
    .line 1353
    .line 1354
    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    .line 1360
    .line 1361
    .line 1362
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
.end method

.method public final b(Ljava/util/List;Z)V
    .locals 9

    .line 1
    invoke-virtual {p0, p1}, Lcfv;->a(Ljava/util/List;)Lcfu;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget v0, p1, Lcfu;->a:I

    .line 6
    .line 7
    invoke-virtual {p1}, Lcfu;->a()Lj$/util/Optional;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v2, Lcfv;->a:Llph;

    .line 12
    .line 13
    invoke-virtual {v2}, Llns;->e()Lloq;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Llpe;

    .line 18
    .line 19
    const-string v4, "AudioPlaybackSourceObserverImpl.java"

    .line 20
    .line 21
    const-string v5, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl"

    .line 22
    .line 23
    const-string v6, "handlePlaybackConfigChanged"

    .line 24
    .line 25
    const/16 v7, 0x1c6

    .line 26
    .line 27
    invoke-interface {v3, v5, v6, v7, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Llpe;

    .line 32
    .line 33
    iget v4, p1, Lcfu;->a:I

    .line 34
    .line 35
    const-string v5, "handlePlaybackConfigChanged() - handling state: %s. Can schedule: %s"

    .line 36
    .line 37
    invoke-interface {v3, v5, v4, p2}, Llpe;->A(Ljava/lang/String;IZ)V

    .line 38
    .line 39
    .line 40
    const/4 v3, 0x1

    .line 41
    const/4 v4, 0x0

    .line 42
    if-eqz p2, :cond_a

    .line 43
    .line 44
    iget-object p2, p0, Lcfv;->d:Landroid/media/AudioManager;

    .line 45
    .line 46
    invoke-virtual {p2}, Landroid/media/AudioManager;->getMode()I

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    const/4 v5, 0x3

    .line 51
    if-eq p2, v5, :cond_0

    .line 52
    .line 53
    invoke-virtual {v2}, Llns;->e()Lloq;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    check-cast p2, Llpe;

    .line 58
    .line 59
    const-string v5, "AudioPlaybackSourceObserverImpl.java"

    .line 60
    .line 61
    const-string v6, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl"

    .line 62
    .line 63
    const-string v7, "isUncertainVoipStopEvent"

    .line 64
    .line 65
    const/16 v8, 0x2bb

    .line 66
    .line 67
    invoke-interface {p2, v6, v7, v8, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    check-cast p2, Llpe;

    .line 72
    .line 73
    const-string v5, "isUncertainVoipStopEvent(): audio mode condition not met, returning false"

    .line 74
    .line 75
    invoke-interface {p2, v5}, Llpe;->s(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :goto_0
    move p2, v4

    .line 79
    goto :goto_2

    .line 80
    :cond_0
    iget p2, p0, Lcfv;->u:I

    .line 81
    .line 82
    if-nez p2, :cond_3

    .line 83
    .line 84
    iget-object p2, p0, Lcfv;->s:Lj$/util/Optional;

    .line 85
    .line 86
    invoke-virtual {p2}, Lj$/util/Optional;->isEmpty()Z

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    if-nez p2, :cond_3

    .line 91
    .line 92
    iget-object p2, p0, Lcfv;->s:Lj$/util/Optional;

    .line 93
    .line 94
    invoke-virtual {p2}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    check-cast p2, Lcfr;

    .line 99
    .line 100
    iget-object p2, p2, Lcfr;->e:Lchv;

    .line 101
    .line 102
    sget-object v5, Lchv;->c:Lchv;

    .line 103
    .line 104
    if-eq p2, v5, :cond_1

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_1
    if-nez v0, :cond_2

    .line 108
    .line 109
    invoke-virtual {v1}, Lj$/util/Optional;->isPresent()Z

    .line 110
    .line 111
    .line 112
    move-result p2

    .line 113
    if-eqz p2, :cond_2

    .line 114
    .line 115
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    check-cast p2, Lcfr;

    .line 120
    .line 121
    iget-object p2, p2, Lcfr;->e:Lchv;

    .line 122
    .line 123
    sget-object v5, Lchv;->c:Lchv;

    .line 124
    .line 125
    if-ne p2, v5, :cond_2

    .line 126
    .line 127
    invoke-virtual {v2}, Llns;->e()Lloq;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    check-cast p2, Llpe;

    .line 132
    .line 133
    const-string v5, "AudioPlaybackSourceObserverImpl.java"

    .line 134
    .line 135
    const-string v6, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl"

    .line 136
    .line 137
    const-string v7, "isUncertainVoipStopEvent"

    .line 138
    .line 139
    const/16 v8, 0x2d2

    .line 140
    .line 141
    invoke-interface {p2, v6, v7, v8, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    check-cast p2, Llpe;

    .line 146
    .line 147
    const-string v5, "isUncertainVoipStopEvent(): current stream state is VOIP and PLAYING, returning false"

    .line 148
    .line 149
    invoke-interface {p2, v5}, Llpe;->s(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    goto :goto_0

    .line 153
    :cond_2
    move p2, v3

    .line 154
    goto :goto_2

    .line 155
    :cond_3
    :goto_1
    invoke-virtual {v2}, Llns;->e()Lloq;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    check-cast p2, Llpe;

    .line 160
    .line 161
    const-string v5, "AudioPlaybackSourceObserverImpl.java"

    .line 162
    .line 163
    const-string v6, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl"

    .line 164
    .line 165
    const-string v7, "isUncertainVoipStopEvent"

    .line 166
    .line 167
    const/16 v8, 0x2c8

    .line 168
    .line 169
    invoke-interface {p2, v6, v7, v8, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    check-cast p2, Llpe;

    .line 174
    .line 175
    const-string v5, "isUncertainVoipStopEvent(): no active current stream, returning false"

    .line 176
    .line 177
    invoke-interface {p2, v5}, Llpe;->s(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    goto :goto_0

    .line 181
    :goto_2
    if-nez p2, :cond_6

    .line 182
    .line 183
    invoke-virtual {v1}, Lj$/util/Optional;->isEmpty()Z

    .line 184
    .line 185
    .line 186
    move-result v5

    .line 187
    if-eqz v5, :cond_4

    .line 188
    .line 189
    goto :goto_3

    .line 190
    :cond_4
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v5

    .line 194
    check-cast v5, Lcfr;

    .line 195
    .line 196
    iget v6, v5, Lcfr;->b:I

    .line 197
    .line 198
    if-nez v6, :cond_6

    .line 199
    .line 200
    iget-object v6, v5, Lcfr;->e:Lchv;

    .line 201
    .line 202
    sget-object v7, Lchv;->c:Lchv;

    .line 203
    .line 204
    if-eq v6, v7, :cond_5

    .line 205
    .line 206
    goto :goto_3

    .line 207
    :cond_5
    iget-object v5, v5, Lcfr;->d:Llhz;

    .line 208
    .line 209
    const-string v6, "com.google.android.ims"

    .line 210
    .line 211
    invoke-virtual {v5, v6}, Llhz;->contains(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v5

    .line 215
    goto :goto_4

    .line 216
    :cond_6
    :goto_3
    move v5, v4

    .line 217
    :goto_4
    if-nez p2, :cond_7

    .line 218
    .line 219
    if-nez v5, :cond_7

    .line 220
    .line 221
    invoke-virtual {v2}, Llns;->f()Lloq;

    .line 222
    .line 223
    .line 224
    move-result-object p2

    .line 225
    check-cast p2, Llpe;

    .line 226
    .line 227
    const-string v5, "AudioPlaybackSourceObserverImpl.java"

    .line 228
    .line 229
    const-string v6, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl"

    .line 230
    .line 231
    const-string v7, "maybeSchedulePlaybackConfigChanged"

    .line 232
    .line 233
    const/16 v8, 0x20b

    .line 234
    .line 235
    invoke-interface {p2, v6, v7, v8, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 236
    .line 237
    .line 238
    move-result-object p2

    .line 239
    check-cast p2, Llpe;

    .line 240
    .line 241
    const-string v5, "maybeSchedulePlaybackConfigChanged(): uncertain stop event condition not met, returning false"

    .line 242
    .line 243
    invoke-interface {p2, v5}, Llpe;->s(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    goto :goto_7

    .line 247
    :cond_7
    if-eqz p2, :cond_8

    .line 248
    .line 249
    iget p1, p0, Lcfv;->r:I

    .line 250
    .line 251
    goto :goto_5

    .line 252
    :cond_8
    const/16 p1, 0x7d0

    .line 253
    .line 254
    :goto_5
    invoke-virtual {v2}, Llns;->f()Lloq;

    .line 255
    .line 256
    .line 257
    move-result-object p2

    .line 258
    check-cast p2, Llpe;

    .line 259
    .line 260
    const-string v0, "AudioPlaybackSourceObserverImpl.java"

    .line 261
    .line 262
    const-string v1, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl"

    .line 263
    .line 264
    const-string v4, "maybeSchedulePlaybackConfigChanged"

    .line 265
    .line 266
    const/16 v5, 0x212

    .line 267
    .line 268
    invoke-interface {p2, v1, v4, v5, v0}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 269
    .line 270
    .line 271
    move-result-object p2

    .line 272
    check-cast p2, Llpe;

    .line 273
    .line 274
    const-string v0, "maybeSchedulePlaybackConfigChanged(): scheduling with delay of %s"

    .line 275
    .line 276
    invoke-interface {p2, v0, p1}, Llpe;->t(Ljava/lang/String;I)V

    .line 277
    .line 278
    .line 279
    iget-object p2, p0, Lcfv;->f:Ljava/lang/Object;

    .line 280
    .line 281
    monitor-enter p2

    .line 282
    :try_start_0
    iget-boolean v0, p0, Lcfv;->i:Z

    .line 283
    .line 284
    if-eqz v0, :cond_9

    .line 285
    .line 286
    invoke-virtual {v2}, Llns;->f()Lloq;

    .line 287
    .line 288
    .line 289
    move-result-object p0

    .line 290
    check-cast p0, Llpe;

    .line 291
    .line 292
    const-string p1, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl"

    .line 293
    .line 294
    const-string v0, "schedulePlaybackConfigChanged"

    .line 295
    .line 296
    const-string v1, "AudioPlaybackSourceObserverImpl.java"

    .line 297
    .line 298
    const/16 v3, 0x22b

    .line 299
    .line 300
    invoke-interface {p0, p1, v0, v3, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 301
    .line 302
    .line 303
    move-result-object p0

    .line 304
    check-cast p0, Llpe;

    .line 305
    .line 306
    const-string p1, "schedulePlaybackConfigChanged(): already scheduled"

    .line 307
    .line 308
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    monitor-exit p2

    .line 312
    goto :goto_6

    .line 313
    :cond_9
    iput-boolean v3, p0, Lcfv;->i:Z

    .line 314
    .line 315
    iget-object v0, p0, Lcfv;->p:Lmar;

    .line 316
    .line 317
    new-instance v1, Lcfi;

    .line 318
    .line 319
    invoke-direct {v1, p0}, Lcfi;-><init>(Lcfv;)V

    .line 320
    .line 321
    .line 322
    int-to-long v3, p1

    .line 323
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 324
    .line 325
    invoke-interface {v0, v1, v3, v4, p1}, Lmar;->e(Ljava/util/concurrent/Callable;JLjava/util/concurrent/TimeUnit;)Lmap;

    .line 326
    .line 327
    .line 328
    move-result-object p1

    .line 329
    iput-object p1, p0, Lcfv;->k:Lmap;

    .line 330
    .line 331
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 332
    :goto_6
    invoke-virtual {v2}, Llns;->e()Lloq;

    .line 333
    .line 334
    .line 335
    move-result-object p0

    .line 336
    check-cast p0, Llpe;

    .line 337
    .line 338
    const-string p1, "AudioPlaybackSourceObserverImpl.java"

    .line 339
    .line 340
    const-string p2, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl"

    .line 341
    .line 342
    const-string v0, "handlePlaybackConfigChanged"

    .line 343
    .line 344
    const/16 v1, 0x1cd

    .line 345
    .line 346
    invoke-interface {p0, p2, v0, v1, p1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 347
    .line 348
    .line 349
    move-result-object p0

    .line 350
    check-cast p0, Llpe;

    .line 351
    .line 352
    const-string p1, "handlePlaybackConfigChanged() - scheduled playbackConfigChanged, returning"

    .line 353
    .line 354
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 355
    .line 356
    .line 357
    return-void

    .line 358
    :catchall_0
    move-exception p0

    .line 359
    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 360
    throw p0

    .line 361
    :cond_a
    :goto_7
    iget p2, p0, Lcfv;->u:I

    .line 362
    .line 363
    if-ne v0, p2, :cond_c

    .line 364
    .line 365
    iget-object p2, p0, Lcfv;->s:Lj$/util/Optional;

    .line 366
    .line 367
    invoke-virtual {p2}, Lj$/util/Optional;->isEmpty()Z

    .line 368
    .line 369
    .line 370
    move-result p2

    .line 371
    if-nez p2, :cond_b

    .line 372
    .line 373
    invoke-virtual {v1}, Lj$/util/Optional;->isEmpty()Z

    .line 374
    .line 375
    .line 376
    move-result p2

    .line 377
    if-nez p2, :cond_b

    .line 378
    .line 379
    iget-object p2, p0, Lcfv;->s:Lj$/util/Optional;

    .line 380
    .line 381
    invoke-virtual {p2}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object p2

    .line 385
    check-cast p2, Lcfr;

    .line 386
    .line 387
    iget-object p2, p2, Lcfr;->e:Lchv;

    .line 388
    .line 389
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object v5

    .line 393
    check-cast v5, Lcfr;

    .line 394
    .line 395
    iget-object v5, v5, Lcfr;->e:Lchv;

    .line 396
    .line 397
    if-eq p2, v5, :cond_b

    .line 398
    .line 399
    goto :goto_8

    .line 400
    :cond_b
    invoke-virtual {v2}, Llns;->e()Lloq;

    .line 401
    .line 402
    .line 403
    move-result-object p0

    .line 404
    check-cast p0, Llpe;

    .line 405
    .line 406
    const-string p1, "AudioPlaybackSourceObserverImpl.java"

    .line 407
    .line 408
    const-string p2, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl"

    .line 409
    .line 410
    const-string v0, "handlePlaybackConfigChanged"

    .line 411
    .line 412
    const/16 v1, 0x1da

    .line 413
    .line 414
    invoke-interface {p0, p2, v0, v1, p1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 415
    .line 416
    .line 417
    move-result-object p0

    .line 418
    check-cast p0, Llpe;

    .line 419
    .line 420
    const-string p1, "handlePlaybackConfigChanged() - same state, returning"

    .line 421
    .line 422
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    return-void

    .line 426
    :cond_c
    :goto_8
    if-eqz v0, :cond_f

    .line 427
    .line 428
    if-eq v0, v3, :cond_e

    .line 429
    .line 430
    const/4 p2, 0x2

    .line 431
    if-eq v0, p2, :cond_d

    .line 432
    .line 433
    iget-object p2, p0, Lcfv;->t:Lcfa;

    .line 434
    .line 435
    iget-object p1, p1, Lcfu;->b:Llgq;

    .line 436
    .line 437
    invoke-virtual {p1, v4}, Llgq;->get(I)Ljava/lang/Object;

    .line 438
    .line 439
    .line 440
    move-result-object p1

    .line 441
    check-cast p1, Lcfr;

    .line 442
    .line 443
    iget-object p1, p1, Lcfr;->d:Llhz;

    .line 444
    .line 445
    invoke-interface {p2, p1}, Lcfa;->c(Ljava/util/Set;)V

    .line 446
    .line 447
    .line 448
    goto :goto_a

    .line 449
    :cond_d
    iget-object p1, p0, Lcfv;->t:Lcfa;

    .line 450
    .line 451
    invoke-interface {p1}, Lcfa;->e()V

    .line 452
    .line 453
    .line 454
    goto :goto_a

    .line 455
    :cond_e
    iget-object p1, p0, Lcfv;->t:Lcfa;

    .line 456
    .line 457
    invoke-interface {p1}, Lcfa;->d()V

    .line 458
    .line 459
    .line 460
    goto :goto_a

    .line 461
    :cond_f
    iget-object p1, p0, Lcfv;->t:Lcfa;

    .line 462
    .line 463
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 464
    .line 465
    .line 466
    move-result-object p2

    .line 467
    check-cast p2, Lcfr;

    .line 468
    .line 469
    iget-object p2, p2, Lcfr;->d:Llhz;

    .line 470
    .line 471
    invoke-virtual {p2}, Llhz;->isEmpty()Z

    .line 472
    .line 473
    .line 474
    move-result p2

    .line 475
    if-eqz p2, :cond_10

    .line 476
    .line 477
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 478
    .line 479
    .line 480
    move-result-object p2

    .line 481
    goto :goto_9

    .line 482
    :cond_10
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 483
    .line 484
    .line 485
    move-result-object p2

    .line 486
    check-cast p2, Lcfr;

    .line 487
    .line 488
    iget-object p2, p2, Lcfr;->d:Llhz;

    .line 489
    .line 490
    invoke-virtual {p2}, Llhz;->br()Llnq;

    .line 491
    .line 492
    .line 493
    move-result-object p2

    .line 494
    invoke-virtual {p2}, Llnq;->next()Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    move-result-object p2

    .line 498
    check-cast p2, Ljava/lang/String;

    .line 499
    .line 500
    invoke-static {p2}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 501
    .line 502
    .line 503
    move-result-object p2

    .line 504
    :goto_9
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 505
    .line 506
    .line 507
    move-result-object v2

    .line 508
    check-cast v2, Lcfr;

    .line 509
    .line 510
    iget v2, v2, Lcfr;->c:I

    .line 511
    .line 512
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 513
    .line 514
    .line 515
    move-result-object v3

    .line 516
    check-cast v3, Lcfr;

    .line 517
    .line 518
    iget-object v3, v3, Lcfr;->e:Lchv;

    .line 519
    .line 520
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 521
    .line 522
    .line 523
    move-result-object v4

    .line 524
    check-cast v4, Lcfr;

    .line 525
    .line 526
    iget v4, v4, Lcfr;->a:I

    .line 527
    .line 528
    invoke-interface {p1, p2, v2, v3, v4}, Lcfa;->b(Lj$/util/Optional;ILchv;I)V

    .line 529
    .line 530
    .line 531
    :goto_a
    iput v0, p0, Lcfv;->u:I

    .line 532
    .line 533
    iput-object v1, p0, Lcfv;->s:Lj$/util/Optional;

    .line 534
    .line 535
    return-void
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
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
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

.method public final f()V
    .locals 6

    .line 1
    sget-object v0, Lcfv;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Llpe;

    .line 8
    .line 9
    const-string v2, "AudioPlaybackSourceObserverImpl.java"

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl"

    .line 12
    .line 13
    const-string v4, "destroy"

    .line 14
    .line 15
    const/16 v5, 0xf5

    .line 16
    .line 17
    invoke-interface {v1, v3, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Llpe;

    .line 22
    .line 23
    const-string v2, "destroy(): Stopping listening to audio playback events"

    .line 24
    .line 25
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-boolean v1, p0, Lcfv;->h:Z

    .line 29
    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    iget-object v1, p0, Lcfv;->q:Lcez;

    .line 33
    .line 34
    iget-object v2, p0, Lcfv;->m:Lcey;

    .line 35
    .line 36
    invoke-interface {v1, v2}, Lcez;->d(Lcey;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    iget-object v1, p0, Lcfv;->d:Landroid/media/AudioManager;

    .line 40
    .line 41
    iget-object v2, p0, Lcfv;->l:Landroid/media/AudioManager$AudioPlaybackCallback;

    .line 42
    .line 43
    invoke-virtual {v1, v2}, Landroid/media/AudioManager;->unregisterAudioPlaybackCallback(Landroid/media/AudioManager$AudioPlaybackCallback;)V

    .line 44
    .line 45
    .line 46
    iget-object v1, p0, Lcfv;->f:Ljava/lang/Object;

    .line 47
    .line 48
    monitor-enter v1

    .line 49
    :try_start_0
    iget-object v2, p0, Lcfv;->k:Lmap;

    .line 50
    .line 51
    if-eqz v2, :cond_1

    .line 52
    .line 53
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Llpe;

    .line 58
    .line 59
    const-string v2, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl"

    .line 60
    .line 61
    const-string v3, "maybeCancelScheduledPlaybackConfigChanged"

    .line 62
    .line 63
    const-string v4, "AudioPlaybackSourceObserverImpl.java"

    .line 64
    .line 65
    const/16 v5, 0x2ef

    .line 66
    .line 67
    invoke-interface {v0, v2, v3, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Llpe;

    .line 72
    .line 73
    const-string v2, "maybeCancelScheduledPlaybackConfigChanged: cancelling future"

    .line 74
    .line 75
    invoke-interface {v0, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lcfv;->k:Lmap;

    .line 79
    .line 80
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Lcfv;->k:Lmap;

    .line 84
    .line 85
    const/4 v2, 0x0

    .line 86
    invoke-interface {v0, v2}, Lmap;->cancel(Z)Z

    .line 87
    .line 88
    .line 89
    const/4 v0, 0x0

    .line 90
    iput-object v0, p0, Lcfv;->k:Lmap;

    .line 91
    .line 92
    iput-boolean v2, p0, Lcfv;->i:Z

    .line 93
    .line 94
    monitor-exit v1

    .line 95
    goto :goto_0

    .line 96
    :cond_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    :goto_0
    iget-object p0, p0, Lcfv;->g:Lcew;

    .line 98
    .line 99
    invoke-interface {p0}, Lcew;->a()V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :catchall_0
    move-exception p0

    .line 104
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 105
    throw p0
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

.method public final g(Lcfa;)V
    .locals 5

    .line 1
    sget-object v0, Lcfv;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "start"

    .line 10
    .line 11
    const/16 v2, 0xc8

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl"

    .line 14
    .line 15
    const-string v4, "AudioPlaybackSourceObserverImpl.java"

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
    iget-object v1, p0, Lcfv;->e:Lcji;

    .line 24
    .line 25
    iget-boolean v2, p0, Lcfv;->h:Z

    .line 26
    .line 27
    invoke-interface {v1}, Lcji;->D()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    xor-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    const-string v3, "AudioPlaybackSourceObserverImpl.start(): Start listening to audio playback events. Calls enabled: %s. Voip calls enabled: %s"

    .line 34
    .line 35
    invoke-interface {v0, v3, v2, v1}, Llpe;->J(Ljava/lang/String;ZZ)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcfv;->d:Landroid/media/AudioManager;

    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/media/AudioManager;->getActivePlaybackConfigurations()Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {p0, v0}, Lcfv;->a(Ljava/util/List;)Lcfu;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object p1, p0, Lcfv;->t:Lcfa;

    .line 49
    .line 50
    iget v1, v0, Lcfu;->a:I

    .line 51
    .line 52
    iput v1, p0, Lcfv;->u:I

    .line 53
    .line 54
    invoke-virtual {v0}, Lcfu;->a()Lj$/util/Optional;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    iput-object v1, p0, Lcfv;->s:Lj$/util/Optional;

    .line 59
    .line 60
    iget-boolean v2, p0, Lcfv;->h:Z

    .line 61
    .line 62
    if-eqz v2, :cond_0

    .line 63
    .line 64
    iget-object v2, p0, Lcfv;->q:Lcez;

    .line 65
    .line 66
    iget-object v3, p0, Lcfv;->m:Lcey;

    .line 67
    .line 68
    iget-object v4, p0, Lcfv;->p:Lmar;

    .line 69
    .line 70
    invoke-interface {v2, v3, v4}, Lcez;->b(Lcey;Ljava/util/concurrent/Executor;)V

    .line 71
    .line 72
    .line 73
    :cond_0
    iget-object v2, p0, Lcfv;->d:Landroid/media/AudioManager;

    .line 74
    .line 75
    iget-object p0, p0, Lcfv;->l:Landroid/media/AudioManager$AudioPlaybackCallback;

    .line 76
    .line 77
    const/4 v3, 0x0

    .line 78
    invoke-virtual {v2, p0, v3}, Landroid/media/AudioManager;->registerAudioPlaybackCallback(Landroid/media/AudioManager$AudioPlaybackCallback;Landroid/os/Handler;)V

    .line 79
    .line 80
    .line 81
    iget p0, v0, Lcfu;->a:I

    .line 82
    .line 83
    if-nez p0, :cond_2

    .line 84
    .line 85
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    check-cast p0, Lcfr;

    .line 90
    .line 91
    iget-object p0, p0, Lcfr;->d:Llhz;

    .line 92
    .line 93
    invoke-virtual {p0}, Llhz;->isEmpty()Z

    .line 94
    .line 95
    .line 96
    move-result p0

    .line 97
    if-eqz p0, :cond_1

    .line 98
    .line 99
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    goto :goto_0

    .line 104
    :cond_1
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    check-cast p0, Lcfr;

    .line 109
    .line 110
    iget-object p0, p0, Lcfr;->d:Llhz;

    .line 111
    .line 112
    invoke-virtual {p0}, Llhz;->br()Llnq;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-virtual {p0}, Llnq;->next()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    check-cast p0, Ljava/lang/String;

    .line 121
    .line 122
    invoke-static {p0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    :goto_0
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    check-cast v0, Lcfr;

    .line 131
    .line 132
    iget v0, v0, Lcfr;->c:I

    .line 133
    .line 134
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    check-cast v2, Lcfr;

    .line 139
    .line 140
    iget-object v2, v2, Lcfr;->e:Lchv;

    .line 141
    .line 142
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    check-cast v1, Lcfr;

    .line 147
    .line 148
    iget v1, v1, Lcfr;->a:I

    .line 149
    .line 150
    invoke-interface {p1, p0, v0, v2, v1}, Lcfa;->b(Lj$/util/Optional;ILchv;I)V

    .line 151
    .line 152
    .line 153
    :cond_2
    return-void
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

.method public final h()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcfv;->d:Landroid/media/AudioManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/media/AudioManager;->getActivePlaybackConfigurations()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lcfv;->a(Ljava/util/List;)Lcfu;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    iget p0, p0, Lcfu;->a:I

    .line 12
    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method
