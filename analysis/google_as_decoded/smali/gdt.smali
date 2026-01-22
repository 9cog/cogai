.class public final Lgdt;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lgdd;


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Legv;

.field public final c:Legz;

.field public final d:Lj$/util/Optional;

.field public final e:Lhdy;

.field public final f:Lgdf;

.field public final g:Llgy;

.field public final h:Lj$/util/concurrent/ConcurrentHashMap;

.field public i:J

.field public j:Lfph;

.field public final k:Lhmg;

.field public final l:Lhnd;

.field public final m:Lnzn;

.field private final n:Ljava/util/concurrent/ScheduledExecutorService;

.field private final o:Lmar;

.field private final p:Llgy;

.field private final q:Lbko;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflw;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lgdt;->a:Llph;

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

.method public constructor <init>(Ljava/util/SortedSet;Ljava/util/concurrent/ScheduledExecutorService;Lhnd;Legv;Lmar;Lnzn;Legz;Lj$/util/Optional;Lhdy;Lbko;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p5

    .line 6
    .line 7
    move-object/from16 v3, p10

    .line 8
    .line 9
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v4, Lj$/util/concurrent/ConcurrentHashMap;

    .line 13
    .line 14
    invoke-direct {v4}, Lj$/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v4, v0, Lgdt;->h:Lj$/util/concurrent/ConcurrentHashMap;

    .line 18
    .line 19
    iput-object v2, v0, Lgdt;->o:Lmar;

    .line 20
    .line 21
    invoke-static/range {p10 .. p10}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    new-instance v4, Lgdj;

    .line 25
    .line 26
    invoke-direct {v4, v3}, Lgdj;-><init>(Lbko;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v2, v4}, Lmar;->execute(Ljava/lang/Runnable;)V

    .line 30
    .line 31
    .line 32
    new-instance v2, Ljava/util/EnumMap;

    .line 33
    .line 34
    const-class v4, Lgdc;

    .line 35
    .line 36
    invoke-direct {v2, v4}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 37
    .line 38
    .line 39
    new-instance v4, Ljava/util/EnumMap;

    .line 40
    .line 41
    const-class v5, Lgdc;

    .line 42
    .line 43
    invoke-direct {v4, v5}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 44
    .line 45
    .line 46
    invoke-static {}, Lgdc;->values()[Lgdc;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    array-length v6, v5

    .line 51
    const/4 v8, 0x0

    .line 52
    :goto_0
    if-ge v8, v6, :cond_4

    .line 53
    .line 54
    aget-object v9, v5, v8

    .line 55
    .line 56
    sget-object v10, Lgdc;->a:Lgdc;

    .line 57
    .line 58
    if-ne v9, v10, :cond_0

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_0
    new-instance v10, Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-interface/range {p1 .. p1}, Ljava/util/SortedSet;->iterator()Ljava/util/Iterator;

    .line 67
    .line 68
    .line 69
    move-result-object v11

    .line 70
    :cond_1
    :goto_1
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 71
    .line 72
    .line 73
    move-result v12

    .line 74
    if-eqz v12, :cond_3

    .line 75
    .line 76
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v12

    .line 80
    check-cast v12, Lgcd;

    .line 81
    .line 82
    invoke-interface {v12}, Lgcd;->b()Lgdc;

    .line 83
    .line 84
    .line 85
    move-result-object v13

    .line 86
    if-ne v13, v9, :cond_1

    .line 87
    .line 88
    invoke-interface {v2, v9}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v13

    .line 92
    if-eqz v13, :cond_2

    .line 93
    .line 94
    invoke-interface {v2, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v13

    .line 98
    check-cast v13, Ljava/util/Set;

    .line 99
    .line 100
    invoke-interface {v12}, Lgcd;->d()Ljava/util/List;

    .line 101
    .line 102
    .line 103
    move-result-object v14

    .line 104
    invoke-interface {v13, v14}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 105
    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_2
    new-instance v13, Ljava/util/HashSet;

    .line 109
    .line 110
    invoke-interface {v12}, Lgcd;->d()Ljava/util/List;

    .line 111
    .line 112
    .line 113
    move-result-object v14

    .line 114
    invoke-direct {v13, v14}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 115
    .line 116
    .line 117
    invoke-interface {v2, v9, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    :goto_2
    invoke-interface {v10, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_3
    invoke-static {v10}, Llgq;->j(Ljava/util/Collection;)Llgq;

    .line 125
    .line 126
    .line 127
    move-result-object v10

    .line 128
    invoke-interface {v4, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    :goto_3
    add-int/lit8 v8, v8, 0x1

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_4
    invoke-static {v4}, Llgy;->h(Ljava/util/Map;)Llgy;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    iput-object v4, v0, Lgdt;->g:Llgy;

    .line 139
    .line 140
    new-instance v4, Ljava/util/EnumMap;

    .line 141
    .line 142
    const-class v5, Lgdc;

    .line 143
    .line 144
    invoke-direct {v4, v5}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v2}, Ljava/util/EnumMap;->entrySet()Ljava/util/Set;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 156
    .line 157
    .line 158
    move-result v5

    .line 159
    if-eqz v5, :cond_5

    .line 160
    .line 161
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    check-cast v5, Ljava/util/Map$Entry;

    .line 166
    .line 167
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v6

    .line 171
    check-cast v6, Lgdc;

    .line 172
    .line 173
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v5

    .line 177
    check-cast v5, Ljava/util/Collection;

    .line 178
    .line 179
    invoke-static {v5}, Llhz;->G(Ljava/util/Collection;)Llhz;

    .line 180
    .line 181
    .line 182
    move-result-object v5

    .line 183
    invoke-virtual {v4, v6, v5}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    goto :goto_4

    .line 187
    :cond_5
    invoke-static {v4}, Llgy;->h(Ljava/util/Map;)Llgy;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    iput-object v2, v0, Lgdt;->p:Llgy;

    .line 192
    .line 193
    iget-object v4, v0, Lgdt;->g:Llgy;

    .line 194
    .line 195
    sget-object v5, Lgdw;->a:Llph;

    .line 196
    .line 197
    invoke-virtual {v4}, Llgy;->p()Llhz;

    .line 198
    .line 199
    .line 200
    move-result-object v5

    .line 201
    invoke-virtual {v5}, Llhz;->br()Llnq;

    .line 202
    .line 203
    .line 204
    move-result-object v5

    .line 205
    :goto_5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 206
    .line 207
    .line 208
    move-result v6

    .line 209
    if-eqz v6, :cond_8

    .line 210
    .line 211
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    check-cast v6, Lgdc;

    .line 216
    .line 217
    sget-object v8, Lgdw;->a:Llph;

    .line 218
    .line 219
    invoke-virtual {v8}, Llpf;->l()Lloq;

    .line 220
    .line 221
    .line 222
    move-result-object v8

    .line 223
    const/16 v9, 0x5f

    .line 224
    .line 225
    const-string v10, "com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerUtils"

    .line 226
    .line 227
    const-string v11, "logScreenProcessorProviders"

    .line 228
    .line 229
    const-string v12, "ScreenProcessorManagerUtils.java"

    .line 230
    .line 231
    invoke-interface {v8, v10, v11, v9, v12}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 232
    .line 233
    .line 234
    move-result-object v8

    .line 235
    check-cast v8, Llpe;

    .line 236
    .line 237
    const-string v9, "------------------------------"

    .line 238
    .line 239
    invoke-interface {v8, v9}, Llpe;->s(Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    sget-object v8, Lgdw;->a:Llph;

    .line 243
    .line 244
    invoke-virtual {v8}, Llpf;->l()Lloq;

    .line 245
    .line 246
    .line 247
    move-result-object v8

    .line 248
    const/16 v13, 0x60

    .line 249
    .line 250
    invoke-interface {v8, v10, v11, v13, v12}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 251
    .line 252
    .line 253
    move-result-object v8

    .line 254
    check-cast v8, Llpe;

    .line 255
    .line 256
    invoke-virtual {v4, v6}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v13

    .line 260
    check-cast v13, Llgq;

    .line 261
    .line 262
    invoke-virtual {v13}, Llgq;->size()I

    .line 263
    .line 264
    .line 265
    move-result v13

    .line 266
    const-string v14, "Found %d %s ScreenProcessorProviders:"

    .line 267
    .line 268
    invoke-interface {v8, v14, v13, v6}, Llpe;->z(Ljava/lang/String;ILjava/lang/Object;)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v4, v6}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v8

    .line 275
    check-cast v8, Llgq;

    .line 276
    .line 277
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 278
    .line 279
    .line 280
    move-result v13

    .line 281
    const/4 v14, 0x0

    .line 282
    :goto_6
    if-ge v14, v13, :cond_7

    .line 283
    .line 284
    invoke-interface {v8, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v15

    .line 288
    check-cast v15, Lgcd;

    .line 289
    .line 290
    sget-object v16, Lgdw;->a:Llph;

    .line 291
    .line 292
    invoke-virtual/range {v16 .. v16}, Llpf;->l()Lloq;

    .line 293
    .line 294
    .line 295
    move-result-object v7

    .line 296
    move-object/from16 v16, v4

    .line 297
    .line 298
    const/16 v4, 0x64

    .line 299
    .line 300
    invoke-interface {v7, v10, v11, v4, v12}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 301
    .line 302
    .line 303
    move-result-object v4

    .line 304
    check-cast v4, Llpe;

    .line 305
    .line 306
    invoke-interface {v4, v15}, Llpe;->r(Ljava/lang/Object;)V

    .line 307
    .line 308
    .line 309
    sget-object v4, Lgdw;->a:Llph;

    .line 310
    .line 311
    invoke-virtual {v4}, Llpf;->l()Lloq;

    .line 312
    .line 313
    .line 314
    move-result-object v4

    .line 315
    const/16 v7, 0x65

    .line 316
    .line 317
    invoke-interface {v4, v10, v11, v7, v12}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 318
    .line 319
    .line 320
    move-result-object v4

    .line 321
    check-cast v4, Llpe;

    .line 322
    .line 323
    invoke-virtual {v2, v6}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object v7

    .line 327
    check-cast v7, Llhz;

    .line 328
    .line 329
    invoke-virtual {v7}, Llhz;->size()I

    .line 330
    .line 331
    .line 332
    move-result v7

    .line 333
    const-string v15, "Found %d input sources:"

    .line 334
    .line 335
    invoke-interface {v4, v15, v7}, Llpe;->t(Ljava/lang/String;I)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v2, v6}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v4

    .line 342
    check-cast v4, Llhz;

    .line 343
    .line 344
    invoke-virtual {v4}, Llhz;->br()Llnq;

    .line 345
    .line 346
    .line 347
    move-result-object v4

    .line 348
    :goto_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 349
    .line 350
    .line 351
    move-result v7

    .line 352
    add-int/lit8 v15, v14, 0x1

    .line 353
    .line 354
    if-eqz v7, :cond_6

    .line 355
    .line 356
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object v7

    .line 360
    check-cast v7, Lgdb;

    .line 361
    .line 362
    sget-object v15, Lgdw;->a:Llph;

    .line 363
    .line 364
    invoke-virtual {v15}, Llpf;->l()Lloq;

    .line 365
    .line 366
    .line 367
    move-result-object v15

    .line 368
    move-object/from16 p1, v2

    .line 369
    .line 370
    const/16 v2, 0x67

    .line 371
    .line 372
    invoke-interface {v15, v10, v11, v2, v12}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 373
    .line 374
    .line 375
    move-result-object v2

    .line 376
    check-cast v2, Llpe;

    .line 377
    .line 378
    invoke-interface {v2, v7}, Llpe;->r(Ljava/lang/Object;)V

    .line 379
    .line 380
    .line 381
    move-object/from16 v2, p1

    .line 382
    .line 383
    goto :goto_7

    .line 384
    :cond_6
    move v14, v15

    .line 385
    move-object/from16 v4, v16

    .line 386
    .line 387
    goto :goto_6

    .line 388
    :cond_7
    move-object/from16 p1, v2

    .line 389
    .line 390
    move-object/from16 v16, v4

    .line 391
    .line 392
    sget-object v2, Lgdw;->a:Llph;

    .line 393
    .line 394
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 395
    .line 396
    .line 397
    move-result-object v2

    .line 398
    const/16 v4, 0x6a

    .line 399
    .line 400
    invoke-interface {v2, v10, v11, v4, v12}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 401
    .line 402
    .line 403
    move-result-object v2

    .line 404
    check-cast v2, Llpe;

    .line 405
    .line 406
    invoke-interface {v2, v9}, Llpe;->s(Ljava/lang/String;)V

    .line 407
    .line 408
    .line 409
    move-object/from16 v2, p1

    .line 410
    .line 411
    move-object/from16 v4, v16

    .line 412
    .line 413
    goto/16 :goto_5

    .line 414
    .line 415
    :cond_8
    iput-object v1, v0, Lgdt;->n:Ljava/util/concurrent/ScheduledExecutorService;

    .line 416
    .line 417
    move-object/from16 v2, p3

    .line 418
    .line 419
    iput-object v2, v0, Lgdt;->l:Lhnd;

    .line 420
    .line 421
    move-object/from16 v2, p4

    .line 422
    .line 423
    iput-object v2, v0, Lgdt;->b:Legv;

    .line 424
    .line 425
    new-instance v2, Lgdf;

    .line 426
    .line 427
    invoke-direct {v2, v1}, Lgdf;-><init>(Ljava/util/concurrent/ScheduledExecutorService;)V

    .line 428
    .line 429
    .line 430
    iput-object v2, v0, Lgdt;->f:Lgdf;

    .line 431
    .line 432
    new-instance v1, Lhmg;

    .line 433
    .line 434
    const/4 v2, 0x0

    .line 435
    invoke-direct {v1, v2}, Lhmg;-><init>([B)V

    .line 436
    .line 437
    .line 438
    iput-object v1, v0, Lgdt;->k:Lhmg;

    .line 439
    .line 440
    move-object/from16 v1, p6

    .line 441
    .line 442
    iput-object v1, v0, Lgdt;->m:Lnzn;

    .line 443
    .line 444
    move-object/from16 v1, p7

    .line 445
    .line 446
    iput-object v1, v0, Lgdt;->c:Legz;

    .line 447
    .line 448
    move-object/from16 v1, p8

    .line 449
    .line 450
    iput-object v1, v0, Lgdt;->d:Lj$/util/Optional;

    .line 451
    .line 452
    move-object/from16 v1, p9

    .line 453
    .line 454
    iput-object v1, v0, Lgdt;->e:Lhdy;

    .line 455
    .line 456
    iput-object v3, v0, Lgdt;->q:Lbko;

    .line 457
    .line 458
    return-void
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
.end method

.method public static g(Lfoo;)Lgdc;
    .locals 4

    .line 1
    new-instance v0, Lfon;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lfon;-><init>(Lfoo;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lfon;->a()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_10

    .line 11
    .line 12
    iget-object v1, v0, Lfon;->a:Lfoo;

    .line 13
    .line 14
    iget v1, v1, Lfoo;->n:I

    .line 15
    .line 16
    invoke-static {v1}, Ldor;->ac(I)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v2, 0x7

    .line 24
    if-ne v1, v2, :cond_1

    .line 25
    .line 26
    sget-object p0, Lgdc;->g:Lgdc;

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_1
    :goto_0
    iget v1, p0, Lfoo;->n:I

    .line 30
    .line 31
    invoke-static {v1}, Ldor;->ac(I)I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_2

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    const/4 v3, 0x2

    .line 39
    if-ne v2, v3, :cond_3

    .line 40
    .line 41
    sget-object p0, Lgdc;->e:Lgdc;

    .line 42
    .line 43
    return-object p0

    .line 44
    :cond_3
    :goto_1
    invoke-static {v1}, Ldor;->ac(I)I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-nez v2, :cond_4

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_4
    const/4 v3, 0x6

    .line 52
    if-ne v2, v3, :cond_5

    .line 53
    .line 54
    sget-object p0, Lgdc;->f:Lgdc;

    .line 55
    .line 56
    return-object p0

    .line 57
    :cond_5
    :goto_2
    invoke-static {v1}, Ldor;->ac(I)I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-nez v2, :cond_6

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_6
    const/16 v3, 0xa

    .line 65
    .line 66
    if-ne v2, v3, :cond_7

    .line 67
    .line 68
    sget-object p0, Lgdc;->j:Lgdc;

    .line 69
    .line 70
    return-object p0

    .line 71
    :cond_7
    :goto_3
    invoke-static {v1}, Ldor;->ac(I)I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-nez v1, :cond_8

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_8
    const/16 v2, 0x8

    .line 79
    .line 80
    if-ne v1, v2, :cond_9

    .line 81
    .line 82
    sget-object p0, Lgdc;->h:Lgdc;

    .line 83
    .line 84
    return-object p0

    .line 85
    :cond_9
    :goto_4
    invoke-virtual {v0}, Lfon;->b()Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-eqz v1, :cond_a

    .line 90
    .line 91
    sget-object p0, Lgdc;->i:Lgdc;

    .line 92
    .line 93
    return-object p0

    .line 94
    :cond_a
    invoke-virtual {v0}, Lfon;->c()Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-nez v1, :cond_f

    .line 99
    .line 100
    iget-object v0, v0, Lfon;->a:Lfoo;

    .line 101
    .line 102
    iget v0, v0, Lfoo;->n:I

    .line 103
    .line 104
    invoke-static {v0}, Ldor;->ac(I)I

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-nez v0, :cond_b

    .line 109
    .line 110
    goto :goto_5

    .line 111
    :cond_b
    const/16 v1, 0xc

    .line 112
    .line 113
    if-ne v0, v1, :cond_c

    .line 114
    .line 115
    sget-object p0, Lgdc;->l:Lgdc;

    .line 116
    .line 117
    return-object p0

    .line 118
    :cond_c
    :goto_5
    iget p0, p0, Lfoo;->n:I

    .line 119
    .line 120
    invoke-static {p0}, Ldor;->ac(I)I

    .line 121
    .line 122
    .line 123
    move-result p0

    .line 124
    if-nez p0, :cond_d

    .line 125
    .line 126
    goto :goto_6

    .line 127
    :cond_d
    const/16 v0, 0xd

    .line 128
    .line 129
    if-ne p0, v0, :cond_e

    .line 130
    .line 131
    sget-object p0, Lgdc;->m:Lgdc;

    .line 132
    .line 133
    return-object p0

    .line 134
    :cond_e
    :goto_6
    sget-object p0, Lgdc;->a:Lgdc;

    .line 135
    .line 136
    return-object p0

    .line 137
    :cond_f
    sget-object p0, Lgdc;->k:Lgdc;

    .line 138
    .line 139
    return-object p0

    .line 140
    :cond_10
    sget-object p0, Lgdc;->d:Lgdc;

    .line 141
    .line 142
    return-object p0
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

.method private final declared-synchronized j(Lgca;)Lmaf;
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p1, Lgca;->e:Ljava/lang/Long;

    .line 3
    .line 4
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    iget v2, p1, Lgca;->k:I

    .line 9
    .line 10
    iget-object v3, p0, Lgdt;->f:Lgdf;

    .line 11
    .line 12
    invoke-virtual {v3, v0, v1, v2}, Lgdf;->f(JI)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-static {v0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p0, Lgdt;->f:Lgdf;

    .line 25
    .line 26
    iget-object v1, v0, Lgdf;->e:Lmbc;

    .line 27
    .line 28
    invoke-virtual {v1}, Lmbc;->isCancelled()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    new-instance v1, Lmbc;

    .line 35
    .line 36
    invoke-direct {v1}, Lmbc;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v1, v0, Lgdf;->e:Lmbc;

    .line 40
    .line 41
    :cond_1
    iget-object v0, v0, Lgdf;->e:Lmbc;

    .line 42
    .line 43
    :goto_0
    invoke-static {v0}, Lmaf;->q(Lman;)Lmaf;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    new-instance v1, Lgdq;

    .line 48
    .line 49
    invoke-direct {v1, p0, p1}, Lgdq;-><init>(Lgdt;Lgca;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lgdt;->n:Ljava/util/concurrent/ScheduledExecutorService;

    .line 53
    .line 54
    invoke-static {v0, v1, p1}, Llys;->g(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iget-object v0, p0, Lgdt;->n:Ljava/util/concurrent/ScheduledExecutorService;

    .line 59
    .line 60
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 61
    .line 62
    check-cast p1, Lmaf;

    .line 63
    .line 64
    const-wide/16 v2, 0x96

    .line 65
    .line 66
    invoke-virtual {p1, v2, v3, v1, v0}, Lmaf;->r(JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)Lmaf;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    new-instance v0, Lgdl;

    .line 71
    .line 72
    const/4 v1, 0x2

    .line 73
    invoke-direct {v0, v1}, Lgdl;-><init>(I)V

    .line 74
    .line 75
    .line 76
    iget-object v1, p0, Lgdt;->n:Ljava/util/concurrent/ScheduledExecutorService;

    .line 77
    .line 78
    const-class v2, Ljava/util/concurrent/TimeoutException;

    .line 79
    .line 80
    invoke-static {p1, v2, v0, v1}, Llxz;->g(Lman;Ljava/lang/Class;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    new-instance v0, Lgdl;

    .line 85
    .line 86
    const/4 v1, 0x1

    .line 87
    invoke-direct {v0, v1}, Lgdl;-><init>(I)V

    .line 88
    .line 89
    .line 90
    iget-object v1, p0, Lgdt;->n:Ljava/util/concurrent/ScheduledExecutorService;

    .line 91
    .line 92
    const-class v2, Ljava/util/concurrent/CancellationException;

    .line 93
    .line 94
    invoke-static {p1, v2, v0, v1}, Llxz;->g(Lman;Ljava/lang/Class;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    check-cast p1, Lmaf;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 99
    .line 100
    monitor-exit p0

    .line 101
    return-object p1

    .line 102
    :catchall_0
    move-exception p1

    .line 103
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 104
    throw p1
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

.method private final k(Lgdc;Lgca;)Lmaf;
    .locals 10

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lhnd;->K()Lj$/time/Instant;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Lj$/time/Instant;->toEpochMilli()J

    .line 11
    .line 12
    .line 13
    move-result-wide v1

    .line 14
    iput-wide v1, p0, Lgdt;->i:J

    .line 15
    .line 16
    iget-object v1, p0, Lgdt;->p:Llgy;

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Llgy;->containsKey(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x0

    .line 23
    const-string v3, "populateInputSourcesFutures"

    .line 24
    .line 25
    const-string v4, "com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl"

    .line 26
    .line 27
    const-string v5, "ScreenProcessorManagerImpl.java"

    .line 28
    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    sget-object v1, Lgdt;->a:Llph;

    .line 32
    .line 33
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Llpe;

    .line 38
    .line 39
    const/16 v6, 0x34c

    .line 40
    .line 41
    invoke-interface {v1, v4, v3, v6, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Llpe;

    .line 46
    .line 47
    const-string v3, "Scenario %s is currently not available."

    .line 48
    .line 49
    invoke-interface {v1, v3, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    goto/16 :goto_1

    .line 53
    .line 54
    :cond_0
    iget-object v1, p0, Lgdt;->p:Llgy;

    .line 55
    .line 56
    invoke-virtual {v1, p1}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Llhz;

    .line 61
    .line 62
    invoke-virtual {p1}, Llhz;->br()Llnq;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_3

    .line 71
    .line 72
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Lgdb;

    .line 77
    .line 78
    invoke-virtual {v1}, Lgdb;->ordinal()I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_2

    .line 83
    .line 84
    const/4 v6, 0x1

    .line 85
    if-eq v1, v6, :cond_1

    .line 86
    .line 87
    sget-object v1, Lgdt;->a:Llph;

    .line 88
    .line 89
    invoke-virtual {v1}, Llns;->g()Lloq;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    check-cast v1, Llpe;

    .line 94
    .line 95
    const/16 v6, 0x358

    .line 96
    .line 97
    invoke-interface {v1, v4, v3, v6, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    check-cast v1, Llpe;

    .line 102
    .line 103
    const-string v6, "Unhandled InputSource. Returning null future."

    .line 104
    .line 105
    invoke-interface {v1, v6}, Llpe;->s(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    const/4 v1, 0x0

    .line 109
    invoke-static {v1}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-static {v1}, Lmaf;->q(Lman;)Lmaf;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_1
    iget-object v1, p2, Lgca;->i:Ljava/lang/String;

    .line 122
    .line 123
    iget-object v6, p2, Lgca;->j:Ljava/lang/String;

    .line 124
    .line 125
    new-instance v7, Landroid/content/ComponentName;

    .line 126
    .line 127
    invoke-direct {v7, v1, v6}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    iget v1, p2, Lgca;->k:I

    .line 131
    .line 132
    invoke-static {v7, v1}, Lbqu;->a(Landroid/content/ComponentName;I)Lbqu;

    .line 133
    .line 134
    .line 135
    sget-object v1, Lgdt;->a:Llph;

    .line 136
    .line 137
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    const-string v6, "getScreenContentFuture"

    .line 142
    .line 143
    const/16 v7, 0x2fe

    .line 144
    .line 145
    invoke-interface {v1, v4, v6, v7, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    check-cast v1, Llpe;

    .line 150
    .line 151
    const-string v6, "-- Cache has no contents."

    .line 152
    .line 153
    invoke-interface {v1, v6}, Llpe;->s(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    sget-object v1, Leka;->a:Leka;

    .line 157
    .line 158
    invoke-static {v1}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-static {v1}, Lmaf;->q(Lman;)Lmaf;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    iget-object v6, p0, Lgdt;->n:Ljava/util/concurrent/ScheduledExecutorService;

    .line 167
    .line 168
    const-wide/16 v7, 0x96

    .line 169
    .line 170
    sget-object v9, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 171
    .line 172
    invoke-virtual {v1, v7, v8, v9, v6}, Lmaf;->r(JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)Lmaf;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    new-instance v6, Lgdl;

    .line 177
    .line 178
    invoke-direct {v6, v2}, Lgdl;-><init>(I)V

    .line 179
    .line 180
    .line 181
    iget-object v7, p0, Lgdt;->n:Ljava/util/concurrent/ScheduledExecutorService;

    .line 182
    .line 183
    const-class v8, Ljava/util/concurrent/TimeoutException;

    .line 184
    .line 185
    invoke-static {v1, v8, v6, v7}, Llxz;->g(Lman;Ljava/lang/Class;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    new-instance v6, Lgdm;

    .line 190
    .line 191
    invoke-direct {v6, p2}, Lgdm;-><init>(Lgca;)V

    .line 192
    .line 193
    .line 194
    iget-object v7, p0, Lgdt;->n:Ljava/util/concurrent/ScheduledExecutorService;

    .line 195
    .line 196
    invoke-static {v1, v6, v7}, Llys;->g(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    goto/16 :goto_0

    .line 204
    .line 205
    :cond_2
    invoke-direct {p0, p2}, Lgdt;->j(Lgca;)Lmaf;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    goto/16 :goto_0

    .line 213
    .line 214
    :cond_3
    :goto_1
    invoke-static {v0}, Lmgb;->S(Ljava/lang/Iterable;)Lngw;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    new-instance v1, Lgdn;

    .line 219
    .line 220
    invoke-direct {v1, p0, p2, v0}, Lgdn;-><init>(Lgdt;Lgca;Ljava/util/List;)V

    .line 221
    .line 222
    .line 223
    iget-object p2, p0, Lgdt;->n:Ljava/util/concurrent/ScheduledExecutorService;

    .line 224
    .line 225
    invoke-virtual {p1, v1, p2}, Lngw;->a(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    invoke-static {p1}, Lmaf;->q(Lman;)Lmaf;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    iget-object p2, p0, Lgdt;->n:Ljava/util/concurrent/ScheduledExecutorService;

    .line 234
    .line 235
    const-wide/16 v0, 0x15e

    .line 236
    .line 237
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 238
    .line 239
    invoke-virtual {p1, v0, v1, v3, p2}, Lmaf;->r(JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)Lmaf;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    new-instance p2, Lgdo;

    .line 244
    .line 245
    invoke-direct {p2, v2}, Lgdo;-><init>(I)V

    .line 246
    .line 247
    .line 248
    iget-object p0, p0, Lgdt;->n:Ljava/util/concurrent/ScheduledExecutorService;

    .line 249
    .line 250
    const-class v0, Ljava/util/concurrent/TimeoutException;

    .line 251
    .line 252
    invoke-static {p1, v0, p2, p0}, Llxz;->h(Lman;Ljava/lang/Class;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 253
    .line 254
    .line 255
    move-result-object p0

    .line 256
    check-cast p0, Lmaf;

    .line 257
    .line 258
    return-object p0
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

.method private final declared-synchronized l(ILjava/lang/String;Ljava/lang/String;Lfrc;JLgdc;)Z
    .locals 12

    .line 1
    move-object v1, p0

    .line 2
    move-object v0, p2

    .line 3
    move-object v10, p3

    .line 4
    move-object/from16 v11, p7

    .line 5
    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iget-object v2, v1, Lgdt;->h:Lj$/util/concurrent/ConcurrentHashMap;

    .line 8
    .line 9
    invoke-virtual {v2, v11}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Lgcq;

    .line 14
    .line 15
    if-eqz v2, :cond_2

    .line 16
    .line 17
    invoke-virtual {v2}, Lgcq;->c()Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-nez v3, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v3, p1

    .line 25
    move-object v4, p2

    .line 26
    move-object v5, p3

    .line 27
    move-object/from16 v6, p4

    .line 28
    .line 29
    move-wide/from16 v7, p5

    .line 30
    .line 31
    move-object/from16 v9, p7

    .line 32
    .line 33
    invoke-virtual/range {v2 .. v9}, Lgcq;->g(ILjava/lang/String;Ljava/lang/String;Lfrc;JLgdc;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    sget-object v2, Lgdt;->a:Llph;

    .line 40
    .line 41
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const-string v3, "ScreenProcessorManagerImpl.java"

    .line 46
    .line 47
    const-string v4, "com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl"

    .line 48
    .line 49
    const-string v5, "shouldRequestContinue"

    .line 50
    .line 51
    const/16 v6, 0x230

    .line 52
    .line 53
    invoke-interface {v2, v4, v5, v6, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    check-cast v2, Llpe;

    .line 58
    .line 59
    const-string v3, "Duplicate request, updating ContentCallback in requestToken and returning.  %s"

    .line 60
    .line 61
    invoke-interface {v2, v3, p2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    .line 63
    .line 64
    monitor-exit p0

    .line 65
    const/4 v0, 0x0

    .line 66
    return v0

    .line 67
    :cond_1
    :try_start_1
    sget-object v2, Lgdt;->a:Llph;

    .line 68
    .line 69
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    const-string v3, "ScreenProcessorManagerImpl.java"

    .line 74
    .line 75
    const-string v4, "com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl"

    .line 76
    .line 77
    const-string v5, "shouldRequestContinue"

    .line 78
    .line 79
    const/16 v6, 0x235

    .line 80
    .line 81
    invoke-interface {v2, v4, v5, v6, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Llpe;

    .line 86
    .line 87
    const-string v3, "Different request, updating requestToken. %s"

    .line 88
    .line 89
    invoke-interface {v2, v3, p2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    iget-object v2, v1, Lgdt;->m:Lnzn;

    .line 93
    .line 94
    invoke-virtual {v2}, Lnzn;->B()V

    .line 95
    .line 96
    .line 97
    iget-object v8, v1, Lgdt;->h:Lj$/util/concurrent/ConcurrentHashMap;

    .line 98
    .line 99
    new-instance v3, Landroid/content/ComponentName;

    .line 100
    .line 101
    invoke-direct {v3, p2, p3}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    move v2, p1

    .line 105
    move-object/from16 v4, p4

    .line 106
    .line 107
    move-wide/from16 v5, p5

    .line 108
    .line 109
    move-object/from16 v7, p7

    .line 110
    .line 111
    invoke-static/range {v2 .. v7}, Lgcq;->h(ILandroid/content/ComponentName;Lfrc;JLgdc;)Lgcq;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v8, v11, v0}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_2
    :goto_0
    sget-object v2, Lgdt;->a:Llph;

    .line 120
    .line 121
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    const-string v3, "ScreenProcessorManagerImpl.java"

    .line 126
    .line 127
    const-string v4, "com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl"

    .line 128
    .line 129
    const-string v5, "shouldRequestContinue"

    .line 130
    .line 131
    const/16 v6, 0x223

    .line 132
    .line 133
    invoke-interface {v2, v4, v5, v6, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    check-cast v2, Llpe;

    .line 138
    .line 139
    const-string v3, "New request, creating requestToken. %s"

    .line 140
    .line 141
    invoke-interface {v2, v3, p2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    iget-object v2, v1, Lgdt;->m:Lnzn;

    .line 145
    .line 146
    invoke-virtual {v2}, Lnzn;->B()V

    .line 147
    .line 148
    .line 149
    iget-object v8, v1, Lgdt;->h:Lj$/util/concurrent/ConcurrentHashMap;

    .line 150
    .line 151
    new-instance v3, Landroid/content/ComponentName;

    .line 152
    .line 153
    invoke-direct {v3, p2, p3}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    move v2, p1

    .line 157
    move-object/from16 v4, p4

    .line 158
    .line 159
    move-wide/from16 v5, p5

    .line 160
    .line 161
    move-object/from16 v7, p7

    .line 162
    .line 163
    invoke-static/range {v2 .. v7}, Lgcq;->h(ILandroid/content/ComponentName;Lfrc;JLgdc;)Lgcq;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {v8, v11, v0}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 168
    .line 169
    .line 170
    :goto_1
    monitor-exit p0

    .line 171
    const/4 v0, 0x1

    .line 172
    return v0

    .line 173
    :catchall_0
    move-exception v0

    .line 174
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 175
    throw v0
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
.end method


# virtual methods
.method public final a(Legz;Lfoc;)V
    .locals 9

    .line 1
    iget v0, p2, Lfoc;->c:I

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    if-ne v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v0, p2, Lfoc;->d:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lfod;

    .line 9
    .line 10
    iget v0, v0, Lfod;->c:I

    .line 11
    .line 12
    invoke-static {v0}, Ldor;->E(I)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v1, 0x3

    .line 20
    if-ne v0, v1, :cond_1

    .line 21
    .line 22
    monitor-enter p0

    .line 23
    :try_start_0
    iget-object v0, p0, Lgdt;->f:Lgdf;

    .line 24
    .line 25
    invoke-virtual {v0}, Lgdf;->c()V

    .line 26
    .line 27
    .line 28
    monitor-exit p0

    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    throw p1

    .line 33
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lgdt;->h()Llgq;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    move-object v0, p0

    .line 38
    check-cast v0, Llmc;

    .line 39
    .line 40
    iget v0, v0, Llmc;->c:I

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    :goto_1
    if-ge v1, v0, :cond_3

    .line 44
    .line 45
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Lgcd;

    .line 50
    .line 51
    invoke-interface {v2}, Lgcd;->e()Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    check-cast v2, Llgq;

    .line 56
    .line 57
    invoke-virtual {v2}, Llgq;->D()Llnr;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    add-int/lit8 v4, v1, 0x1

    .line 66
    .line 67
    if-eqz v3, :cond_2

    .line 68
    .line 69
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    check-cast v3, Lgcb;

    .line 74
    .line 75
    :try_start_1
    invoke-interface {v3, p1, p2}, Lgcb;->c(Legz;Lfoc;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 76
    .line 77
    .line 78
    goto :goto_2

    .line 79
    :catchall_1
    sget-object v4, Lgdt;->a:Llph;

    .line 80
    .line 81
    invoke-virtual {v4}, Llns;->h()Lloq;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    check-cast v4, Llpe;

    .line 86
    .line 87
    const-string v5, "ScreenProcessorManagerImpl.java"

    .line 88
    .line 89
    const-string v6, "com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl"

    .line 90
    .line 91
    const-string v7, "notifyInteraction"

    .line 92
    .line 93
    const/16 v8, 0x167

    .line 94
    .line 95
    invoke-interface {v4, v6, v7, v8, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    check-cast v4, Llpe;

    .line 100
    .line 101
    invoke-interface {v3}, Lgcb;->b()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    const-string v5, "%s.notifyInteraction failed"

    .line 106
    .line 107
    invoke-interface {v4, v5, v3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_2
    move v1, v4

    .line 112
    goto :goto_1

    .line 113
    :cond_3
    return-void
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

.method public final declared-synchronized b(ILandroid/graphics/Bitmap;JLandroid/net/Uri;)V
    .locals 8

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lgdt;->a:Llph;

    .line 3
    .line 4
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const-string v1, "ScreenProcessorManagerImpl.java"

    .line 9
    .line 10
    const-string v2, "com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl"

    .line 11
    .line 12
    const-string v3, "processContextImage"

    .line 13
    .line 14
    const/16 v4, 0x14e

    .line 15
    .line 16
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Llpe;

    .line 21
    .line 22
    const-string v1, "Process context image for taskId %s"

    .line 23
    .line 24
    invoke-interface {v0, v1, p1}, Llpe;->t(Ljava/lang/String;I)V

    .line 25
    .line 26
    .line 27
    iget-object v2, p0, Lgdt;->f:Lgdf;

    .line 28
    .line 29
    move v3, p1

    .line 30
    move-object v4, p2

    .line 31
    move-wide v5, p3

    .line 32
    move-object v7, p5

    .line 33
    invoke-virtual/range {v2 .. v7}, Lgdf;->d(ILandroid/graphics/Bitmap;JLandroid/net/Uri;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    monitor-exit p0

    .line 37
    return-void

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    throw p1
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

.method public final c(Lfnq;Lgca;Lfoo;Lfrd;)V
    .locals 10

    .line 1
    invoke-static {p3}, Lgdt;->g(Lfoo;)Lgdc;

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    iget-object v0, p0, Lgdt;->q:Lbko;

    .line 6
    .line 7
    invoke-static {v0}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lgdj;

    .line 11
    .line 12
    invoke-direct {v1, v0}, Lgdj;-><init>(Lbko;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lgdt;->o:Lmar;

    .line 16
    .line 17
    invoke-interface {v0, v1}, Lmar;->execute(Ljava/lang/Runnable;)V

    .line 18
    .line 19
    .line 20
    sget-object v0, Lgdt;->a:Llph;

    .line 21
    .line 22
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const/16 v3, 0xe3

    .line 27
    .line 28
    const-string v4, "com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl"

    .line 29
    .line 30
    const-string v5, "classifyContentSelections"

    .line 31
    .line 32
    const-string v6, "ScreenProcessorManagerImpl.java"

    .line 33
    .line 34
    invoke-interface {v1, v4, v5, v3, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Llpe;

    .line 39
    .line 40
    const-string v3, "Classify content selections for scenario %s"

    .line 41
    .line 42
    invoke-interface {v1, v3, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lgdt;->g:Llgy;

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Llgy;->containsKey(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-nez v1, :cond_0

    .line 52
    .line 53
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    const/16 p1, 0xe5

    .line 58
    .line 59
    invoke-interface {p0, v4, v5, p1, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    check-cast p0, Llpe;

    .line 64
    .line 65
    const-string p1, "Scenario: %s doesn\'t have any associated ScreenProcessors or is disabled."

    .line 66
    .line 67
    invoke-interface {p0, p1, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_0
    const-string v0, "CLASSIFY_SELECTIONS"

    .line 72
    .line 73
    invoke-virtual {p0, v0}, Lgdt;->f(Ljava/lang/String;)Leil;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    invoke-direct {p0, v2, p2}, Lgdt;->k(Lgdc;Lgca;)Lmaf;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    new-instance v1, Lgdo;

    .line 82
    .line 83
    const/4 v3, 0x1

    .line 84
    invoke-direct {v1, v3}, Lgdo;-><init>(I)V

    .line 85
    .line 86
    .line 87
    iget-object v3, p0, Lgdt;->n:Ljava/util/concurrent/ScheduledExecutorService;

    .line 88
    .line 89
    const-class v4, Ljava/util/concurrent/CancellationException;

    .line 90
    .line 91
    invoke-static {v0, v4, v1, v3}, Llxz;->h(Lman;Ljava/lang/Class;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 92
    .line 93
    .line 94
    move-result-object v8

    .line 95
    new-instance v9, Lgds;

    .line 96
    .line 97
    move-object v0, v9

    .line 98
    move-object v1, p0

    .line 99
    move-object v3, p1

    .line 100
    move-object v4, p3

    .line 101
    move-object v6, p4

    .line 102
    move-object v7, p2

    .line 103
    invoke-direct/range {v0 .. v7}, Lgds;-><init>(Lgdt;Lgdc;Lfnq;Lfoo;Leil;Lfrd;Lgca;)V

    .line 104
    .line 105
    .line 106
    iget-object p0, p0, Lgdt;->n:Ljava/util/concurrent/ScheduledExecutorService;

    .line 107
    .line 108
    invoke-static {v8, v9, p0}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 109
    .line 110
    .line 111
    return-void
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

.method public final d(Lgca;Lfoo;Lfrc;)V
    .locals 9

    .line 1
    iget v0, p2, Lfoo;->n:I

    .line 2
    .line 3
    invoke-static {v0}, Ldor;->ac(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/16 v1, 0x8

    .line 11
    .line 12
    if-ne v0, v1, :cond_1

    .line 13
    .line 14
    iget-object p2, p0, Lgdt;->n:Ljava/util/concurrent/ScheduledExecutorService;

    .line 15
    .line 16
    new-instance v0, Lgdp;

    .line 17
    .line 18
    invoke-direct {v0, p0, p3, p1}, Lgdp;-><init>(Lgdt;Lfrc;Lgca;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p2, v0}, Ljava/util/concurrent/ScheduledExecutorService;->execute(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    :goto_0
    invoke-static {p2}, Lgdt;->g(Lfoo;)Lgdc;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget v2, p1, Lgca;->k:I

    .line 30
    .line 31
    iget-object v3, p1, Lgca;->i:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v4, p1, Lgca;->j:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v1, p1, Lgca;->e:Ljava/lang/Long;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 38
    .line 39
    .line 40
    move-result-wide v6

    .line 41
    move-object v1, p0

    .line 42
    move-object v5, p3

    .line 43
    move-object v8, v0

    .line 44
    invoke-direct/range {v1 .. v8}, Lgdt;->l(ILjava/lang/String;Ljava/lang/String;Lfrc;JLgdc;)Z

    .line 45
    .line 46
    .line 47
    move-result p3

    .line 48
    const-string v1, "suggestContentSelections"

    .line 49
    .line 50
    const-string v2, "com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl"

    .line 51
    .line 52
    const-string v3, "ScreenProcessorManagerImpl.java"

    .line 53
    .line 54
    if-nez p3, :cond_2

    .line 55
    .line 56
    sget-object p0, Lgdt;->a:Llph;

    .line 57
    .line 58
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    const/16 p1, 0x92

    .line 63
    .line 64
    invoke-interface {p0, v2, v1, p1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    check-cast p0, Llpe;

    .line 69
    .line 70
    const-string p1, "Duplicate or invalid request found, not proceeding with request."

    .line 71
    .line 72
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_2
    iget-object p3, p0, Lgdt;->g:Llgy;

    .line 77
    .line 78
    invoke-virtual {p3, v0}, Llgy;->containsKey(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result p3

    .line 82
    if-nez p3, :cond_3

    .line 83
    .line 84
    sget-object p0, Lgdt;->a:Llph;

    .line 85
    .line 86
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    const/16 p1, 0x96

    .line 91
    .line 92
    invoke-interface {p0, v2, v1, p1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    check-cast p0, Llpe;

    .line 97
    .line 98
    const-string p1, "Scenario: %s doesn\'t have any associated ScreenProcessors or is disabled."

    .line 99
    .line 100
    invoke-interface {p0, p1, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_3
    invoke-direct {p0, v0, p1}, Lgdt;->k(Lgdc;Lgca;)Lmaf;

    .line 105
    .line 106
    .line 107
    move-result-object p3

    .line 108
    new-instance v1, Lgdr;

    .line 109
    .line 110
    invoke-direct {v1, p0, p2, p1, v0}, Lgdr;-><init>(Lgdt;Lfoo;Lgca;Lgdc;)V

    .line 111
    .line 112
    .line 113
    iget-object p0, p0, Lgdt;->n:Ljava/util/concurrent/ScheduledExecutorService;

    .line 114
    .line 115
    invoke-static {p3, v1, p0}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 116
    .line 117
    .line 118
    return-void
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

.method public final e(Ljava/io/PrintWriter;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lgdt;->j:Lfph;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lgdw;->a(Lfph;Ljava/io/PrintWriter;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lgdt;->k:Lhmg;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lhmg;->g(Ljava/io/PrintWriter;)V

    .line 9
    .line 10
    .line 11
    return-void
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

.method public final f(Ljava/lang/String;)Leil;
    .locals 0

    .line 1
    iget-object p0, p0, Lgdt;->m:Lnzn;

    .line 2
    .line 3
    iget-object p0, p0, Lnzn;->c:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lfhq;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lfhq;->a(Ljava/lang/String;)Leil;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p0}, Leil;->e()V

    .line 12
    .line 13
    .line 14
    return-object p0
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

.method public final h()Llgq;
    .locals 2

    .line 1
    iget-object p0, p0, Lgdt;->g:Llgy;

    .line 2
    .line 3
    invoke-virtual {p0}, Llgy;->bu()Llgh;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    new-instance v0, Lgdh;

    .line 12
    .line 13
    const/4 v1, 0x3

    .line 14
    invoke-direct {v0, v1}, Lgdh;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p0, v0}, Lj$/util/stream/Stream;->flatMap(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-interface {p0}, Lj$/util/stream/Stream;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-static {p0}, Llgq;->k(Ljava/util/Iterator;)Llgq;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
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

.method public final declared-synchronized i(Lfoo;Lgca;Lgdc;)Z
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lgdt;->h:Lj$/util/concurrent/ConcurrentHashMap;

    .line 3
    .line 4
    invoke-virtual {v0, p3}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lgcq;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz p1, :cond_2

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    invoke-virtual {v0}, Lgcq;->c()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget p1, p2, Lgca;->k:I

    .line 23
    .line 24
    iget-object v2, p2, Lgca;->i:Ljava/lang/String;

    .line 25
    .line 26
    iget-object p2, p2, Lgca;->j:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0, p1, v2, p2, p3}, Lgcq;->e(ILjava/lang/String;Ljava/lang/String;Lgdc;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    sget-object p1, Lgdt;->a:Llph;

    .line 35
    .line 36
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const-string p2, "ScreenProcessorManagerImpl.java"

    .line 41
    .line 42
    const-string p3, "com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl"

    .line 43
    .line 44
    const-string v0, "doRequestsMatch"

    .line 45
    .line 46
    const/16 v2, 0x372

    .line 47
    .line 48
    invoke-interface {p1, p3, v0, v2, p2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Llpe;

    .line 53
    .line 54
    const-string p2, "-- Interaction context / ongoing token do not match"

    .line 55
    .line 56
    invoke-interface {p1, p2}, Llpe;->s(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    .line 59
    monitor-exit p0

    .line 60
    return v1

    .line 61
    :cond_1
    monitor-exit p0

    .line 62
    const/4 p0, 0x1

    .line 63
    return p0

    .line 64
    :cond_2
    :goto_0
    :try_start_1
    sget-object p1, Lgdt;->a:Llph;

    .line 65
    .line 66
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    const-string p2, "ScreenProcessorManagerImpl.java"

    .line 71
    .line 72
    const-string p3, "com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl"

    .line 73
    .line 74
    const-string v0, "doRequestsMatch"

    .line 75
    .line 76
    const/16 v2, 0x36d

    .line 77
    .line 78
    invoke-interface {p1, p3, v0, v2, p2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    check-cast p1, Llpe;

    .line 83
    .line 84
    const-string p2, "-- Interaction context / callback is empty"

    .line 85
    .line 86
    invoke-interface {p1, p2}, Llpe;->s(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 87
    .line 88
    .line 89
    monitor-exit p0

    .line 90
    return v1

    .line 91
    :catchall_0
    move-exception p1

    .line 92
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 93
    throw p1
    .line 94
    .line 95
    .line 96
    .line 97
.end method
