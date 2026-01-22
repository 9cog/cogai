.class public final Llco;
.super Ljava/util/AbstractMap;
.source "PG"

# interfaces
.implements Ljava/util/concurrent/ConcurrentMap;
.implements Lj$/util/concurrent/ConcurrentMap;


# static fields
.field static final a:Ljava/util/logging/Logger;

.field static final b:Llcd;

.field static final c:Ljava/util/Queue;

.field public static final synthetic x:I


# instance fields
.field final d:I

.field final e:I

.field final f:[Llbu;

.field final g:I

.field public final h:Lkyz;

.field final i:Lkyz;

.field final j:Llbw;

.field final k:Llbw;

.field final l:J

.field final m:J

.field final n:J

.field final o:Ljava/util/Queue;

.field final p:Llcr;

.field public final q:Llai;

.field final r:Llbg;

.field s:Ljava/util/Set;

.field t:Ljava/util/Collection;

.field u:Ljava/util/Set;

.field final v:Llao;

.field public final w:Lpac;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Llco;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Llco;->a:Ljava/util/logging/Logger;

    .line 12
    .line 13
    new-instance v0, Llat;

    .line 14
    .line 15
    invoke-direct {v0}, Llat;-><init>()V

    .line 16
    .line 17
    .line 18
    sput-object v0, Llco;->b:Llcd;

    .line 19
    .line 20
    new-instance v0, Llau;

    .line 21
    .line 22
    invoke-direct {v0}, Llau;-><init>()V

    .line 23
    .line 24
    .line 25
    sput-object v0, Llco;->c:Ljava/util/Queue;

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
.end method

.method public constructor <init>(Llap;Lpac;)V
    .locals 18

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    invoke-direct/range {p0 .. p0}, Ljava/util/AbstractMap;-><init>()V

    .line 6
    .line 7
    .line 8
    iget v0, v7, Llap;->d:I

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    const/4 v2, 0x4

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    move v0, v2

    .line 15
    :cond_0
    const/high16 v1, 0x10000

    .line 16
    .line 17
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iput v0, v6, Llco;->g:I

    .line 22
    .line 23
    invoke-virtual/range {p1 .. p1}, Llap;->b()Llbw;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, v6, Llco;->j:Llbw;

    .line 28
    .line 29
    invoke-virtual/range {p1 .. p1}, Llap;->c()Llbw;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iput-object v1, v6, Llco;->k:Llbw;

    .line 34
    .line 35
    iget-object v1, v7, Llap;->k:Lkyz;

    .line 36
    .line 37
    invoke-virtual/range {p1 .. p1}, Llap;->b()Llbw;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v3}, Llbw;->a()Lkyz;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-static {v1, v3}, Lhgz;->aB(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, Lkyz;

    .line 50
    .line 51
    iput-object v1, v6, Llco;->h:Lkyz;

    .line 52
    .line 53
    iget-object v1, v7, Llap;->l:Lkyz;

    .line 54
    .line 55
    invoke-virtual/range {p1 .. p1}, Llap;->c()Llbw;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {v3}, Llbw;->a()Lkyz;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-static {v1, v3}, Lhgz;->aB(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    check-cast v1, Lkyz;

    .line 68
    .line 69
    iput-object v1, v6, Llco;->i:Lkyz;

    .line 70
    .line 71
    iget-wide v3, v7, Llap;->i:J

    .line 72
    .line 73
    const-wide/16 v8, 0x0

    .line 74
    .line 75
    cmp-long v1, v3, v8

    .line 76
    .line 77
    if-eqz v1, :cond_3

    .line 78
    .line 79
    iget-wide v3, v7, Llap;->j:J

    .line 80
    .line 81
    cmp-long v1, v3, v8

    .line 82
    .line 83
    if-nez v1, :cond_1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    iget-object v1, v7, Llap;->p:Llao;

    .line 87
    .line 88
    if-nez v1, :cond_2

    .line 89
    .line 90
    iget-wide v3, v7, Llap;->e:J

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_2
    iget-wide v3, v7, Llap;->f:J

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_3
    :goto_0
    move-wide v3, v8

    .line 97
    :goto_1
    iput-wide v3, v6, Llco;->l:J

    .line 98
    .line 99
    iget-object v1, v7, Llap;->p:Llao;

    .line 100
    .line 101
    sget-object v5, Llao;->a:Llao;

    .line 102
    .line 103
    invoke-static {v1, v5}, Lhgz;->aB(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    check-cast v1, Llao;

    .line 108
    .line 109
    iput-object v1, v6, Llco;->v:Llao;

    .line 110
    .line 111
    iget-wide v10, v7, Llap;->j:J

    .line 112
    .line 113
    const-wide/16 v12, -0x1

    .line 114
    .line 115
    cmp-long v1, v10, v12

    .line 116
    .line 117
    if-nez v1, :cond_4

    .line 118
    .line 119
    move-wide v10, v8

    .line 120
    :cond_4
    iput-wide v10, v6, Llco;->m:J

    .line 121
    .line 122
    iget-wide v10, v7, Llap;->i:J

    .line 123
    .line 124
    cmp-long v1, v10, v12

    .line 125
    .line 126
    if-nez v1, :cond_5

    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_5
    move-wide v8, v10

    .line 130
    :goto_2
    iput-wide v8, v6, Llco;->n:J

    .line 131
    .line 132
    iget-object v1, v7, Llap;->m:Llcr;

    .line 133
    .line 134
    sget-object v5, Llan;->a:Llan;

    .line 135
    .line 136
    invoke-static {v1, v5}, Lhgz;->aB(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    check-cast v1, Llcr;

    .line 141
    .line 142
    iput-object v1, v6, Llco;->p:Llcr;

    .line 143
    .line 144
    sget-object v5, Llan;->a:Llan;

    .line 145
    .line 146
    if-ne v1, v5, :cond_6

    .line 147
    .line 148
    sget-object v1, Llco;->c:Ljava/util/Queue;

    .line 149
    .line 150
    goto :goto_3

    .line 151
    :cond_6
    new-instance v1, Lj$/util/concurrent/ConcurrentLinkedQueue;

    .line 152
    .line 153
    invoke-direct {v1}, Lj$/util/concurrent/ConcurrentLinkedQueue;-><init>()V

    .line 154
    .line 155
    .line 156
    :goto_3
    iput-object v1, v6, Llco;->o:Ljava/util/Queue;

    .line 157
    .line 158
    invoke-virtual/range {p0 .. p0}, Llco;->l()Z

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    const/4 v5, 0x0

    .line 163
    const/4 v8, 0x1

    .line 164
    if-nez v1, :cond_8

    .line 165
    .line 166
    invoke-virtual/range {p0 .. p0}, Llco;->i()Z

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    if-eqz v1, :cond_7

    .line 171
    .line 172
    goto :goto_4

    .line 173
    :cond_7
    move v1, v5

    .line 174
    goto :goto_5

    .line 175
    :cond_8
    :goto_4
    move v1, v8

    .line 176
    :goto_5
    iget-object v9, v7, Llap;->n:Llai;

    .line 177
    .line 178
    if-eqz v9, :cond_9

    .line 179
    .line 180
    goto :goto_6

    .line 181
    :cond_9
    if-eqz v1, :cond_a

    .line 182
    .line 183
    sget-object v9, Llai;->a:Llai;

    .line 184
    .line 185
    goto :goto_6

    .line 186
    :cond_a
    sget-object v9, Llap;->b:Llai;

    .line 187
    .line 188
    :goto_6
    iput-object v9, v6, Llco;->q:Llai;

    .line 189
    .line 190
    invoke-virtual/range {p0 .. p0}, Llco;->m()Z

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    if-nez v1, :cond_c

    .line 195
    .line 196
    invoke-virtual/range {p0 .. p0}, Llco;->i()Z

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    if-eqz v1, :cond_b

    .line 201
    .line 202
    goto :goto_7

    .line 203
    :cond_b
    move v1, v5

    .line 204
    goto :goto_8

    .line 205
    :cond_c
    :goto_7
    move v1, v8

    .line 206
    :goto_8
    invoke-virtual/range {p0 .. p0}, Llco;->j()Z

    .line 207
    .line 208
    .line 209
    move-result v9

    .line 210
    if-nez v9, :cond_e

    .line 211
    .line 212
    invoke-virtual/range {p0 .. p0}, Llco;->l()Z

    .line 213
    .line 214
    .line 215
    move-result v9

    .line 216
    if-eqz v9, :cond_d

    .line 217
    .line 218
    goto :goto_9

    .line 219
    :cond_d
    move v9, v5

    .line 220
    goto :goto_a

    .line 221
    :cond_e
    :goto_9
    move v9, v8

    .line 222
    :goto_a
    sget-object v10, Llbg;->a:Llbg;

    .line 223
    .line 224
    sget-object v10, Llbw;->c:Llbw;

    .line 225
    .line 226
    if-ne v0, v10, :cond_f

    .line 227
    .line 228
    goto :goto_b

    .line 229
    :cond_f
    move v2, v5

    .line 230
    :goto_b
    or-int v0, v2, v1

    .line 231
    .line 232
    if-eq v8, v9, :cond_10

    .line 233
    .line 234
    move v1, v5

    .line 235
    goto :goto_c

    .line 236
    :cond_10
    const/4 v1, 0x2

    .line 237
    :goto_c
    or-int/2addr v0, v1

    .line 238
    sget-object v1, Llbg;->i:[Llbg;

    .line 239
    .line 240
    aget-object v0, v1, v0

    .line 241
    .line 242
    iput-object v0, v6, Llco;->r:Llbg;

    .line 243
    .line 244
    move-object/from16 v0, p2

    .line 245
    .line 246
    iput-object v0, v6, Llco;->w:Lpac;

    .line 247
    .line 248
    const/16 v0, 0x10

    .line 249
    .line 250
    const/high16 v1, 0x40000000    # 2.0f

    .line 251
    .line 252
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 253
    .line 254
    .line 255
    move-result v0

    .line 256
    invoke-virtual/range {p0 .. p0}, Llco;->h()Z

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    if-eqz v1, :cond_11

    .line 261
    .line 262
    invoke-virtual/range {p0 .. p0}, Llco;->g()Z

    .line 263
    .line 264
    .line 265
    move-result v1

    .line 266
    if-nez v1, :cond_11

    .line 267
    .line 268
    int-to-long v0, v0

    .line 269
    invoke-static {v0, v1, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 270
    .line 271
    .line 272
    move-result-wide v0

    .line 273
    long-to-int v0, v0

    .line 274
    :cond_11
    move v2, v5

    .line 275
    move v1, v8

    .line 276
    :goto_d
    iget v3, v6, Llco;->g:I

    .line 277
    .line 278
    if-ge v1, v3, :cond_13

    .line 279
    .line 280
    invoke-virtual/range {p0 .. p0}, Llco;->h()Z

    .line 281
    .line 282
    .line 283
    move-result v3

    .line 284
    if-eqz v3, :cond_12

    .line 285
    .line 286
    int-to-long v3, v1

    .line 287
    const-wide/16 v9, 0x14

    .line 288
    .line 289
    mul-long/2addr v3, v9

    .line 290
    iget-wide v9, v6, Llco;->l:J

    .line 291
    .line 292
    cmp-long v3, v3, v9

    .line 293
    .line 294
    if-gtz v3, :cond_13

    .line 295
    .line 296
    :cond_12
    add-int/lit8 v2, v2, 0x1

    .line 297
    .line 298
    add-int/2addr v1, v1

    .line 299
    goto :goto_d

    .line 300
    :cond_13
    rsub-int/lit8 v2, v2, 0x20

    .line 301
    .line 302
    iput v2, v6, Llco;->e:I

    .line 303
    .line 304
    add-int/lit8 v2, v1, -0x1

    .line 305
    .line 306
    iput v2, v6, Llco;->d:I

    .line 307
    .line 308
    new-array v2, v1, [Llbu;

    .line 309
    .line 310
    iput-object v2, v6, Llco;->f:[Llbu;

    .line 311
    .line 312
    div-int v2, v0, v1

    .line 313
    .line 314
    mul-int v3, v2, v1

    .line 315
    .line 316
    if-ge v3, v0, :cond_14

    .line 317
    .line 318
    add-int/lit8 v2, v2, 0x1

    .line 319
    .line 320
    :cond_14
    :goto_e
    if-ge v8, v2, :cond_15

    .line 321
    .line 322
    add-int/2addr v8, v8

    .line 323
    goto :goto_e

    .line 324
    :cond_15
    invoke-virtual/range {p0 .. p0}, Llco;->h()Z

    .line 325
    .line 326
    .line 327
    move-result v0

    .line 328
    if-eqz v0, :cond_17

    .line 329
    .line 330
    int-to-long v0, v1

    .line 331
    iget-wide v2, v6, Llco;->l:J

    .line 332
    .line 333
    div-long v9, v2, v0

    .line 334
    .line 335
    const-wide/16 v14, 0x1

    .line 336
    .line 337
    add-long/2addr v9, v14

    .line 338
    rem-long v14, v2, v0

    .line 339
    .line 340
    move-wide v0, v9

    .line 341
    move v9, v5

    .line 342
    :goto_f
    iget-object v10, v6, Llco;->f:[Llbu;

    .line 343
    .line 344
    array-length v2, v10

    .line 345
    if-ge v9, v2, :cond_18

    .line 346
    .line 347
    int-to-long v2, v9

    .line 348
    cmp-long v2, v2, v14

    .line 349
    .line 350
    if-nez v2, :cond_16

    .line 351
    .line 352
    add-long/2addr v0, v12

    .line 353
    :cond_16
    move-wide/from16 v16, v0

    .line 354
    .line 355
    iget-object v0, v7, Llap;->o:Llab;

    .line 356
    .line 357
    check-cast v0, Llaf;

    .line 358
    .line 359
    iget-object v0, v0, Llaf;->a:Ljava/lang/Object;

    .line 360
    .line 361
    new-instance v11, Llbu;

    .line 362
    .line 363
    move-object v5, v0

    .line 364
    check-cast v5, Lhgz;

    .line 365
    .line 366
    move-object v0, v11

    .line 367
    move-object/from16 v1, p0

    .line 368
    .line 369
    move v2, v8

    .line 370
    move-wide/from16 v3, v16

    .line 371
    .line 372
    invoke-direct/range {v0 .. v5}, Llbu;-><init>(Llco;IJLhgz;)V

    .line 373
    .line 374
    .line 375
    aput-object v11, v10, v9

    .line 376
    .line 377
    add-int/lit8 v9, v9, 0x1

    .line 378
    .line 379
    move-wide/from16 v0, v16

    .line 380
    .line 381
    goto :goto_f

    .line 382
    :cond_17
    move v9, v5

    .line 383
    :goto_10
    iget-object v10, v6, Llco;->f:[Llbu;

    .line 384
    .line 385
    array-length v0, v10

    .line 386
    if-ge v9, v0, :cond_18

    .line 387
    .line 388
    iget-object v0, v7, Llap;->o:Llab;

    .line 389
    .line 390
    check-cast v0, Llaf;

    .line 391
    .line 392
    iget-object v0, v0, Llaf;->a:Ljava/lang/Object;

    .line 393
    .line 394
    new-instance v11, Llbu;

    .line 395
    .line 396
    const-wide/16 v3, -0x1

    .line 397
    .line 398
    move-object v5, v0

    .line 399
    check-cast v5, Lhgz;

    .line 400
    .line 401
    move-object v0, v11

    .line 402
    move-object/from16 v1, p0

    .line 403
    .line 404
    move v2, v8

    .line 405
    invoke-direct/range {v0 .. v5}, Llbu;-><init>(Llco;IJLhgz;)V

    .line 406
    .line 407
    .line 408
    aput-object v11, v10, v9

    .line 409
    .line 410
    add-int/lit8 v9, v9, 0x1

    .line 411
    .line 412
    goto :goto_10

    .line 413
    :cond_18
    return-void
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

.method static c(Llcp;Llcp;)V
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Llcp;->l(Llcp;)V

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p0}, Llcp;->n(Llcp;)V

    .line 5
    .line 6
    .line 7
    return-void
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

.method static d(Llcp;Llcp;)V
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Llcp;->m(Llcp;)V

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p0}, Llcp;->o(Llcp;)V

    .line 5
    .line 6
    .line 7
    return-void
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

.method static e(Llcp;)V
    .locals 1

    .line 1
    sget-object v0, Llbs;->a:Llbs;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Llcp;->l(Llcp;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, v0}, Llcp;->n(Llcp;)V

    .line 7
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method static f(Llcp;)V
    .locals 1

    .line 1
    sget-object v0, Llbs;->a:Llbs;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Llcp;->m(Llcp;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, v0}, Llcp;->o(Llcp;)V

    .line 7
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)I
    .locals 0

    .line 1
    iget-object p0, p0, Llco;->h:Lkyz;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lkyz;->c(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p0}, Lhnd;->P(I)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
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

.method public final b(I)Llbu;
    .locals 1

    .line 1
    iget v0, p0, Llco;->e:I

    .line 2
    .line 3
    ushr-int/2addr p1, v0

    .line 4
    iget v0, p0, Llco;->d:I

    .line 5
    .line 6
    iget-object p0, p0, Llco;->f:[Llbu;

    .line 7
    .line 8
    and-int/2addr p1, v0

    .line 9
    aget-object p0, p0, p1

    .line 10
    .line 11
    return-object p0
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

.method public final clear()V
    .locals 11

    .line 1
    iget-object p0, p0, Llco;->f:[Llbu;

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    const/4 v1, 0x0

    .line 5
    move v2, v1

    .line 6
    :goto_0
    if-ge v2, v0, :cond_b

    .line 7
    .line 8
    aget-object v3, p0, v2

    .line 9
    .line 10
    iget v4, v3, Llbu;->b:I

    .line 11
    .line 12
    if-eqz v4, :cond_a

    .line 13
    .line 14
    invoke-virtual {v3}, Llbu;->lock()V

    .line 15
    .line 16
    .line 17
    :try_start_0
    iget-object v4, v3, Llbu;->a:Llco;

    .line 18
    .line 19
    iget-object v4, v4, Llco;->q:Llai;

    .line 20
    .line 21
    invoke-virtual {v4}, Llai;->a()J

    .line 22
    .line 23
    .line 24
    move-result-wide v4

    .line 25
    invoke-virtual {v3, v4, v5}, Llbu;->t(J)V

    .line 26
    .line 27
    .line 28
    iget-object v4, v3, Llbu;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 29
    .line 30
    move v5, v1

    .line 31
    :goto_1
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    if-ge v5, v6, :cond_4

    .line 36
    .line 37
    invoke-virtual {v4, v5}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    check-cast v6, Llcp;

    .line 42
    .line 43
    :goto_2
    if-eqz v6, :cond_3

    .line 44
    .line 45
    invoke-interface {v6}, Llcp;->d()Llcd;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    invoke-interface {v7}, Llcd;->f()Z

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    if-eqz v7, :cond_2

    .line 54
    .line 55
    invoke-interface {v6}, Llcp;->j()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    invoke-interface {v6}, Llcp;->d()Llcd;

    .line 60
    .line 61
    .line 62
    move-result-object v8

    .line 63
    invoke-interface {v8}, Llcd;->get()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    if-eqz v7, :cond_1

    .line 68
    .line 69
    if-nez v8, :cond_0

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_0
    sget-object v9, Llcq;->a:Llcq;

    .line 73
    .line 74
    goto :goto_4

    .line 75
    :cond_1
    :goto_3
    sget-object v9, Llcq;->c:Llcq;

    .line 76
    .line 77
    :goto_4
    invoke-interface {v6}, Llcp;->a()I

    .line 78
    .line 79
    .line 80
    invoke-interface {v6}, Llcp;->d()Llcd;

    .line 81
    .line 82
    .line 83
    move-result-object v10

    .line 84
    invoke-interface {v10}, Llcd;->a()I

    .line 85
    .line 86
    .line 87
    move-result v10

    .line 88
    invoke-virtual {v3, v7, v8, v10, v9}, Llbu;->y(Ljava/lang/Object;Ljava/lang/Object;ILlcq;)V

    .line 89
    .line 90
    .line 91
    :cond_2
    invoke-interface {v6}, Llcp;->e()Llcp;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    goto :goto_2

    .line 96
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_4
    move v5, v1

    .line 100
    :goto_5
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    if-ge v5, v6, :cond_5

    .line 105
    .line 106
    const/4 v6, 0x0

    .line 107
    invoke-virtual {v4, v5, v6}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    add-int/lit8 v5, v5, 0x1

    .line 111
    .line 112
    goto :goto_5

    .line 113
    :cond_5
    iget-object v4, v3, Llbu;->a:Llco;

    .line 114
    .line 115
    invoke-virtual {v4}, Llco;->n()Z

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    if-eqz v4, :cond_7

    .line 120
    .line 121
    :cond_6
    iget-object v4, v3, Llbu;->h:Ljava/lang/ref/ReferenceQueue;

    .line 122
    .line 123
    invoke-virtual {v4}, Ljava/lang/ref/ReferenceQueue;->poll()Ljava/lang/ref/Reference;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    if-nez v4, :cond_6

    .line 128
    .line 129
    :cond_7
    iget-object v4, v3, Llbu;->a:Llco;

    .line 130
    .line 131
    invoke-virtual {v4}, Llco;->o()Z

    .line 132
    .line 133
    .line 134
    move-result v4

    .line 135
    if-eqz v4, :cond_9

    .line 136
    .line 137
    :cond_8
    iget-object v4, v3, Llbu;->i:Ljava/lang/ref/ReferenceQueue;

    .line 138
    .line 139
    invoke-virtual {v4}, Ljava/lang/ref/ReferenceQueue;->poll()Ljava/lang/ref/Reference;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    if-nez v4, :cond_8

    .line 144
    .line 145
    :cond_9
    iget-object v4, v3, Llbu;->l:Ljava/util/Queue;

    .line 146
    .line 147
    invoke-interface {v4}, Ljava/util/Queue;->clear()V

    .line 148
    .line 149
    .line 150
    iget-object v4, v3, Llbu;->m:Ljava/util/Queue;

    .line 151
    .line 152
    invoke-interface {v4}, Ljava/util/Queue;->clear()V

    .line 153
    .line 154
    .line 155
    iget-object v4, v3, Llbu;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 156
    .line 157
    invoke-virtual {v4, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 158
    .line 159
    .line 160
    iget v4, v3, Llbu;->d:I

    .line 161
    .line 162
    add-int/lit8 v4, v4, 0x1

    .line 163
    .line 164
    iput v4, v3, Llbu;->d:I

    .line 165
    .line 166
    iput v1, v3, Llbu;->b:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 167
    .line 168
    invoke-virtual {v3}, Llbu;->unlock()V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v3}, Llbu;->u()V

    .line 172
    .line 173
    .line 174
    goto :goto_6

    .line 175
    :catchall_0
    move-exception p0

    .line 176
    invoke-virtual {v3}, Llbu;->unlock()V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v3}, Llbu;->u()V

    .line 180
    .line 181
    .line 182
    throw p0

    .line 183
    :cond_a
    :goto_6
    add-int/lit8 v2, v2, 0x1

    .line 184
    .line 185
    goto/16 :goto_0

    .line 186
    .line 187
    :cond_b
    return-void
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

.method public final synthetic compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lj$/util/concurrent/ConcurrentMap$-CC;->$default$compute(Ljava/util/concurrent/ConcurrentMap;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;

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

.method public final synthetic computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lj$/util/concurrent/ConcurrentMap$-CC;->$default$computeIfAbsent(Ljava/util/concurrent/ConcurrentMap;Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;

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

.method public final synthetic computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lj$/util/concurrent/ConcurrentMap$-CC;->$default$computeIfPresent(Ljava/util/concurrent/ConcurrentMap;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;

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

.method public final containsKey(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p0, p1}, Llco;->a(Ljava/lang/Object;)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, v1}, Llco;->b(I)Llbu;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :try_start_0
    iget v2, p0, Llbu;->b:I

    .line 14
    .line 15
    if-eqz v2, :cond_2

    .line 16
    .line 17
    iget-object v2, p0, Llbu;->a:Llco;

    .line 18
    .line 19
    iget-object v2, v2, Llco;->q:Llai;

    .line 20
    .line 21
    invoke-virtual {v2}, Llai;->a()J

    .line 22
    .line 23
    .line 24
    move-result-wide v2

    .line 25
    invoke-virtual {p0, p1, v1, v2, v3}, Llbu;->c(Ljava/lang/Object;IJ)Llcp;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-nez p1, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-interface {p1}, Llcp;->d()Llcd;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-interface {p1}, Llcd;->get()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    const/4 p1, 0x1

    .line 43
    move v0, p1

    .line 44
    :cond_2
    :goto_0
    invoke-virtual {p0}, Llbu;->p()V

    .line 45
    .line 46
    .line 47
    return v0

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    invoke-virtual {p0}, Llbu;->p()V

    .line 50
    .line 51
    .line 52
    throw p1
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

.method public final containsValue(Ljava/lang/Object;)Z
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    return v2

    .line 9
    :cond_0
    iget-object v3, v0, Llco;->q:Llai;

    .line 10
    .line 11
    iget-object v4, v0, Llco;->f:[Llbu;

    .line 12
    .line 13
    invoke-virtual {v3}, Llai;->a()J

    .line 14
    .line 15
    .line 16
    move-result-wide v5

    .line 17
    const-wide/16 v7, -0x1

    .line 18
    .line 19
    move v3, v2

    .line 20
    :goto_0
    const/4 v9, 0x3

    .line 21
    if-ge v3, v9, :cond_7

    .line 22
    .line 23
    array-length v9, v4

    .line 24
    const-wide/16 v10, 0x0

    .line 25
    .line 26
    move v12, v2

    .line 27
    :goto_1
    if-ge v12, v9, :cond_5

    .line 28
    .line 29
    aget-object v13, v4, v12

    .line 30
    .line 31
    iget v14, v13, Llbu;->b:I

    .line 32
    .line 33
    iget-object v14, v13, Llbu;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 34
    .line 35
    move v15, v2

    .line 36
    :goto_2
    invoke-virtual {v14}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-ge v15, v2, :cond_4

    .line 41
    .line 42
    invoke-virtual {v14, v15}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Llcp;

    .line 47
    .line 48
    :goto_3
    move-object/from16 v16, v4

    .line 49
    .line 50
    if-eqz v2, :cond_3

    .line 51
    .line 52
    invoke-virtual {v13, v2, v5, v6}, Llbu;->h(Llcp;J)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    move-wide/from16 v17, v5

    .line 57
    .line 58
    if-eqz v4, :cond_2

    .line 59
    .line 60
    iget-object v5, v0, Llco;->i:Lkyz;

    .line 61
    .line 62
    invoke-virtual {v5, v1, v4}, Lkyz;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-nez v4, :cond_1

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_1
    const/4 v0, 0x1

    .line 70
    return v0

    .line 71
    :cond_2
    :goto_4
    invoke-interface {v2}, Llcp;->e()Llcp;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    move-object/from16 v4, v16

    .line 76
    .line 77
    move-wide/from16 v5, v17

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_3
    move-wide/from16 v17, v5

    .line 81
    .line 82
    add-int/lit8 v15, v15, 0x1

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_4
    move-object/from16 v16, v4

    .line 86
    .line 87
    move-wide/from16 v17, v5

    .line 88
    .line 89
    iget v2, v13, Llbu;->d:I

    .line 90
    .line 91
    int-to-long v4, v2

    .line 92
    add-long/2addr v10, v4

    .line 93
    add-int/lit8 v12, v12, 0x1

    .line 94
    .line 95
    move-object/from16 v4, v16

    .line 96
    .line 97
    move-wide/from16 v5, v17

    .line 98
    .line 99
    const/4 v2, 0x0

    .line 100
    goto :goto_1

    .line 101
    :cond_5
    move-object/from16 v16, v4

    .line 102
    .line 103
    move-wide/from16 v17, v5

    .line 104
    .line 105
    cmp-long v2, v10, v7

    .line 106
    .line 107
    if-nez v2, :cond_6

    .line 108
    .line 109
    const/4 v0, 0x0

    .line 110
    goto :goto_5

    .line 111
    :cond_6
    add-int/lit8 v3, v3, 0x1

    .line 112
    .line 113
    move-wide v7, v10

    .line 114
    move-object/from16 v4, v16

    .line 115
    .line 116
    move-wide/from16 v5, v17

    .line 117
    .line 118
    const/4 v2, 0x0

    .line 119
    goto :goto_0

    .line 120
    :cond_7
    move v0, v2

    .line 121
    :goto_5
    return v0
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

.method public final entrySet()Ljava/util/Set;
    .locals 1

    .line 1
    iget-object v0, p0, Llco;->u:Ljava/util/Set;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Llbi;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Llbi;-><init>(Llco;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Llco;->u:Ljava/util/Set;

    .line 12
    .line 13
    return-object v0
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final synthetic forEach(Ljava/util/function/BiConsumer;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/concurrent/ConcurrentMap$-CC;->$default$forEach(Ljava/util/concurrent/ConcurrentMap;Ljava/util/function/BiConsumer;)V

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

.method final g()Z
    .locals 1

    .line 1
    iget-object p0, p0, Llco;->v:Llao;

    .line 2
    .line 3
    sget-object v0, Llao;->a:Llao;

    .line 4
    .line 5
    if-eq p0, v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    invoke-virtual {p0, p1}, Llco;->a(Ljava/lang/Object;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0, v0}, Llco;->b(I)Llbu;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0, p1, v0}, Llbu;->f(Ljava/lang/Object;I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Llco;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    return-object p2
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

.method final h()Z
    .locals 4

    .line 1
    iget-wide v0, p0, Llco;->l:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long p0, v0, v2

    .line 6
    .line 7
    if-ltz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method final i()Z
    .locals 4

    .line 1
    iget-wide v0, p0, Llco;->m:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long p0, v0, v2

    .line 6
    .line 7
    if-lez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final isEmpty()Z
    .locals 10

    .line 1
    iget-object p0, p0, Llco;->f:[Llbu;

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    move v4, v1

    .line 8
    move-wide v5, v2

    .line 9
    :goto_0
    if-ge v4, v0, :cond_1

    .line 10
    .line 11
    aget-object v7, p0, v4

    .line 12
    .line 13
    iget v8, v7, Llbu;->b:I

    .line 14
    .line 15
    if-eqz v8, :cond_0

    .line 16
    .line 17
    return v1

    .line 18
    :cond_0
    iget v7, v7, Llbu;->d:I

    .line 19
    .line 20
    int-to-long v7, v7

    .line 21
    add-long/2addr v5, v7

    .line 22
    add-int/lit8 v4, v4, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    cmp-long v0, v5, v2

    .line 26
    .line 27
    const/4 v4, 0x1

    .line 28
    if-eqz v0, :cond_5

    .line 29
    .line 30
    array-length v0, p0

    .line 31
    move v7, v1

    .line 32
    :goto_1
    if-ge v7, v0, :cond_3

    .line 33
    .line 34
    aget-object v8, p0, v7

    .line 35
    .line 36
    iget v9, v8, Llbu;->b:I

    .line 37
    .line 38
    if-eqz v9, :cond_2

    .line 39
    .line 40
    return v1

    .line 41
    :cond_2
    iget v8, v8, Llbu;->d:I

    .line 42
    .line 43
    int-to-long v8, v8

    .line 44
    sub-long/2addr v5, v8

    .line 45
    add-int/lit8 v7, v7, 0x1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    cmp-long p0, v5, v2

    .line 49
    .line 50
    if-nez p0, :cond_4

    .line 51
    .line 52
    return v4

    .line 53
    :cond_4
    return v1

    .line 54
    :cond_5
    return v4
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method final j()Z
    .locals 4

    .line 1
    iget-wide v0, p0, Llco;->n:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long p0, v0, v2

    .line 6
    .line 7
    if-lez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method final k(Llcp;J)Z
    .locals 6

    .line 1
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Llco;->i()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-interface {p1}, Llcp;->b()J

    .line 12
    .line 13
    .line 14
    move-result-wide v2

    .line 15
    sub-long v2, p2, v2

    .line 16
    .line 17
    iget-wide v4, p0, Llco;->m:J

    .line 18
    .line 19
    cmp-long v0, v2, v4

    .line 20
    .line 21
    if-gez v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return v1

    .line 25
    :cond_1
    :goto_0
    invoke-virtual {p0}, Llco;->j()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-interface {p1}, Llcp;->c()J

    .line 32
    .line 33
    .line 34
    move-result-wide v2

    .line 35
    sub-long/2addr p2, v2

    .line 36
    iget-wide p0, p0, Llco;->n:J

    .line 37
    .line 38
    cmp-long p0, p2, p0

    .line 39
    .line 40
    if-ltz p0, :cond_2

    .line 41
    .line 42
    return v1

    .line 43
    :cond_2
    const/4 p0, 0x0

    .line 44
    return p0
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method

.method public final keySet()Ljava/util/Set;
    .locals 1

    .line 1
    iget-object v0, p0, Llco;->s:Ljava/util/Set;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Llbl;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Llbl;-><init>(Llco;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Llco;->s:Ljava/util/Set;

    .line 12
    .line 13
    return-object v0
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method final l()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Llco;->j()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x1

    .line 10
    return p0
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method final m()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Llco;->i()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Llco;->h()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 17
    return p0
    .line 18
.end method

.method public final synthetic merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lj$/util/concurrent/ConcurrentMap$-CC;->$default$merge(Ljava/util/concurrent/ConcurrentMap;Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;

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

.method final n()Z
    .locals 1

    .line 1
    iget-object p0, p0, Llco;->j:Llbw;

    .line 2
    .line 3
    sget-object v0, Llbw;->a:Llbw;

    .line 4
    .line 5
    if-eq p0, v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method final o()Z
    .locals 1

    .line 1
    iget-object p0, p0, Llco;->k:Llbw;

    .line 2
    .line 3
    sget-object v0, Llbw;->a:Llbw;

    .line 4
    .line 5
    if-eq p0, v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Lhgz;->at(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Llco;->a(Ljava/lang/Object;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0, v0}, Llco;->b(I)Llbu;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {p0, p1, v0, p2, v1}, Llbu;->i(Ljava/lang/Object;ILjava/lang/Object;Z)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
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

.method public final putAll(Ljava/util/Map;)V
    .locals 2

    .line 1
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/util/Map$Entry;

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0, v1, v0}, Llco;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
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
.end method

.method public final putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Lhgz;->at(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Llco;->a(Ljava/lang/Object;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0, v0}, Llco;->b(I)Llbu;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-virtual {p0, p1, v0, p2, v1}, Llbu;->i(Ljava/lang/Object;ILjava/lang/Object;Z)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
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

.method public final remove(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return-object v0

    .line 1
    :cond_0
    invoke-virtual {p0, p1}, Llco;->a(Ljava/lang/Object;)I

    move-result v1

    .line 2
    invoke-virtual {p0, v1}, Llco;->b(I)Llbu;

    move-result-object p0

    .line 3
    invoke-virtual {p0}, Llbu;->lock()V

    :try_start_0
    iget-object v2, p0, Llbu;->a:Llco;

    .line 4
    iget-object v2, v2, Llco;->q:Llai;

    invoke-virtual {v2}, Llai;->a()J

    move-result-wide v2

    .line 5
    invoke-virtual {p0, v2, v3}, Llbu;->t(J)V

    iget v2, p0, Llbu;->b:I

    iget-object v9, p0, Llbu;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 6
    invoke-virtual {v9}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    and-int v10, v1, v2

    .line 7
    invoke-virtual {v9, v10}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Llcp;

    move-object v4, v3

    :goto_0
    if-eqz v4, :cond_3

    .line 8
    invoke-interface {v4}, Llcp;->j()Ljava/lang/Object;

    move-result-object v5

    .line 9
    invoke-interface {v4}, Llcp;->a()I

    move-result v2

    if-ne v2, v1, :cond_2

    if-eqz v5, :cond_2

    iget-object v2, p0, Llbu;->a:Llco;

    iget-object v2, v2, Llco;->h:Lkyz;

    .line 10
    invoke-virtual {v2, p1, v5}, Lkyz;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    .line 11
    invoke-interface {v4}, Llcp;->d()Llcd;

    move-result-object v7

    .line 12
    invoke-interface {v7}, Llcd;->get()Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_1

    sget-object v0, Llcq;->a:Llcq;

    :goto_1
    move-object v8, v0

    goto :goto_2

    .line 13
    :cond_1
    invoke-interface {v7}, Llcd;->f()Z

    move-result v1

    if-eqz v1, :cond_3

    sget-object v0, Llcq;->c:Llcq;

    goto :goto_1

    .line 14
    :goto_2
    iget v0, p0, Llbu;->d:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Llbu;->d:I

    move-object v2, p0

    move-object v6, p1

    .line 15
    invoke-virtual/range {v2 .. v8}, Llbu;->z(Llcp;Llcp;Ljava/lang/Object;Ljava/lang/Object;Llcd;Llcq;)Llcp;

    move-result-object v0

    iget v1, p0, Llbu;->b:I

    add-int/lit8 v1, v1, -0x1

    .line 16
    invoke-virtual {v9, v10, v0}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    iput v1, p0, Llbu;->b:I

    move-object v0, p1

    goto :goto_3

    .line 17
    :cond_2
    invoke-interface {v4}, Llcp;->e()Llcp;

    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 18
    :cond_3
    :goto_3
    invoke-virtual {p0}, Llbu;->unlock()V

    .line 19
    invoke-virtual {p0}, Llbu;->u()V

    return-object v0

    :catchall_0
    move-exception p1

    .line 20
    invoke-virtual {p0}, Llbu;->unlock()V

    .line 21
    invoke-virtual {p0}, Llbu;->u()V

    .line 22
    throw p1
.end method

.method public final remove(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 11

    const/4 v0, 0x0

    if-eqz p1, :cond_4

    if-nez p2, :cond_0

    goto/16 :goto_4

    .line 23
    :cond_0
    invoke-virtual {p0, p1}, Llco;->a(Ljava/lang/Object;)I

    move-result v1

    .line 24
    invoke-virtual {p0, v1}, Llco;->b(I)Llbu;

    move-result-object p0

    .line 25
    invoke-virtual {p0}, Llbu;->lock()V

    :try_start_0
    iget-object v2, p0, Llbu;->a:Llco;

    .line 26
    iget-object v2, v2, Llco;->q:Llai;

    invoke-virtual {v2}, Llai;->a()J

    move-result-wide v2

    .line 27
    invoke-virtual {p0, v2, v3}, Llbu;->t(J)V

    iget v2, p0, Llbu;->b:I

    iget-object v9, p0, Llbu;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 28
    invoke-virtual {v9}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    and-int v10, v1, v2

    .line 29
    invoke-virtual {v9, v10}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Llcp;

    move-object v4, v3

    :goto_0
    if-eqz v4, :cond_3

    .line 30
    invoke-interface {v4}, Llcp;->j()Ljava/lang/Object;

    move-result-object v5

    .line 31
    invoke-interface {v4}, Llcp;->a()I

    move-result v2

    if-ne v2, v1, :cond_2

    if-eqz v5, :cond_2

    iget-object v2, p0, Llbu;->a:Llco;

    iget-object v2, v2, Llco;->h:Lkyz;

    .line 32
    invoke-virtual {v2, p1, v5}, Lkyz;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    .line 33
    invoke-interface {v4}, Llcp;->d()Llcd;

    move-result-object v7

    .line 34
    invoke-interface {v7}, Llcd;->get()Ljava/lang/Object;

    move-result-object p1

    iget-object v1, p0, Llbu;->a:Llco;

    .line 35
    iget-object v1, v1, Llco;->i:Lkyz;

    invoke-virtual {v1, p2, p1}, Lkyz;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    sget-object p2, Llcq;->a:Llcq;

    :goto_1
    move-object v6, p1

    goto :goto_2

    :cond_1
    if-nez p1, :cond_3

    .line 36
    invoke-interface {v7}, Llcd;->f()Z

    move-result p1

    if-eqz p1, :cond_3

    sget-object p2, Llcq;->c:Llcq;

    const/4 p1, 0x0

    goto :goto_1

    .line 37
    :goto_2
    iget p1, p0, Llbu;->d:I

    const/4 v1, 0x1

    add-int/2addr p1, v1

    iput p1, p0, Llbu;->d:I

    move-object v2, p0

    move-object v8, p2

    .line 38
    invoke-virtual/range {v2 .. v8}, Llbu;->z(Llcp;Llcp;Ljava/lang/Object;Ljava/lang/Object;Llcd;Llcq;)Llcp;

    move-result-object p1

    iget v2, p0, Llbu;->b:I

    add-int/lit8 v2, v2, -0x1

    .line 39
    invoke-virtual {v9, v10, p1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    iput v2, p0, Llbu;->b:I

    sget-object p1, Llcq;->a:Llcq;

    if-ne p2, p1, :cond_3

    move v0, v1

    goto :goto_3

    .line 40
    :cond_2
    invoke-interface {v4}, Llcp;->e()Llcp;

    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 41
    :cond_3
    :goto_3
    invoke-virtual {p0}, Llbu;->unlock()V

    .line 42
    invoke-virtual {p0}, Llbu;->u()V

    return v0

    :catchall_0
    move-exception p1

    .line 43
    invoke-virtual {p0}, Llbu;->unlock()V

    .line 44
    invoke-virtual {p0}, Llbu;->u()V

    .line 45
    throw p1

    :cond_4
    :goto_4
    return v0
.end method

.method public final replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 2
    invoke-static {p2}, Lhgz;->at(Ljava/lang/Object;)V

    .line 3
    invoke-virtual {p0, p1}, Llco;->a(Ljava/lang/Object;)I

    move-result v0

    .line 4
    invoke-virtual {p0, v0}, Llco;->b(I)Llbu;

    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llbu;->lock()V

    :try_start_0
    iget-object v1, p0, Llbu;->a:Llco;

    .line 6
    iget-object v1, v1, Llco;->q:Llai;

    invoke-virtual {v1}, Llai;->a()J

    move-result-wide v1

    .line 7
    invoke-virtual {p0, v1, v2}, Llbu;->t(J)V

    iget-object v8, p0, Llbu;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 8
    invoke-virtual {v8}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    and-int v9, v0, v3

    .line 9
    invoke-virtual {v8, v9}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Llcp;

    move-object v4, v3

    :goto_0
    const/4 v10, 0x0

    if-eqz v4, :cond_2

    .line 10
    invoke-interface {v4}, Llcp;->j()Ljava/lang/Object;

    move-result-object v5

    .line 11
    invoke-interface {v4}, Llcp;->a()I

    move-result v6

    if-ne v6, v0, :cond_1

    if-eqz v5, :cond_1

    iget-object v6, p0, Llbu;->a:Llco;

    iget-object v6, v6, Llco;->h:Lkyz;

    .line 12
    invoke-virtual {v6, p1, v5}, Lkyz;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    .line 13
    invoke-interface {v4}, Llcp;->d()Llcd;

    move-result-object v6

    .line 14
    invoke-interface {v6}, Llcd;->get()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    .line 15
    invoke-interface {v6}, Llcd;->f()Z

    move-result p1

    if-eqz p1, :cond_2

    iget p1, p0, Llbu;->b:I

    iget p1, p0, Llbu;->d:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Llbu;->d:I

    sget-object v7, Llcq;->c:Llcq;

    const/4 p1, 0x0

    move-object v1, p0

    move-object v2, v3

    move-object v3, v4

    move-object v4, v5

    move-object v5, p1

    .line 16
    invoke-virtual/range {v1 .. v7}, Llbu;->z(Llcp;Llcp;Ljava/lang/Object;Ljava/lang/Object;Llcd;Llcq;)Llcp;

    move-result-object p1

    iget p2, p0, Llbu;->b:I

    add-int/lit8 p2, p2, -0x1

    .line 17
    invoke-virtual {v8, v9, p1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    iput p2, p0, Llbu;->b:I

    goto :goto_1

    .line 18
    :cond_0
    iget v3, p0, Llbu;->d:I

    add-int/lit8 v3, v3, 0x1

    iput v3, p0, Llbu;->d:I

    .line 19
    invoke-interface {v6}, Llcd;->a()I

    move-result v3

    sget-object v5, Llcq;->b:Llcq;

    .line 20
    invoke-virtual {p0, p1, v0, v3, v5}, Llbu;->y(Ljava/lang/Object;Ljava/lang/Object;ILlcq;)V

    .line 21
    invoke-virtual {p0, v4, p2, v1, v2}, Llbu;->A(Llcp;Ljava/lang/Object;J)V

    .line 22
    invoke-virtual {p0, v4}, Llbu;->m(Llcp;)V

    move-object v10, v0

    goto :goto_1

    .line 23
    :cond_1
    invoke-interface {v4}, Llcp;->e()Llcp;

    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 24
    :cond_2
    :goto_1
    invoke-virtual {p0}, Llbu;->unlock()V

    .line 25
    invoke-virtual {p0}, Llbu;->u()V

    return-object v10

    :catchall_0
    move-exception p1

    .line 26
    invoke-virtual {p0}, Llbu;->unlock()V

    .line 27
    invoke-virtual {p0}, Llbu;->u()V

    .line 28
    throw p1
.end method

.method public final replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 11

    .line 29
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 30
    invoke-static {p3}, Lhgz;->at(Ljava/lang/Object;)V

    const/4 v0, 0x0

    if-nez p2, :cond_0

    return v0

    .line 31
    :cond_0
    invoke-virtual {p0, p1}, Llco;->a(Ljava/lang/Object;)I

    move-result v1

    .line 32
    invoke-virtual {p0, v1}, Llco;->b(I)Llbu;

    move-result-object p0

    .line 33
    invoke-virtual {p0}, Llbu;->lock()V

    :try_start_0
    iget-object v2, p0, Llbu;->a:Llco;

    .line 34
    iget-object v2, v2, Llco;->q:Llai;

    invoke-virtual {v2}, Llai;->a()J

    move-result-wide v2

    .line 35
    invoke-virtual {p0, v2, v3}, Llbu;->t(J)V

    iget-object v9, p0, Llbu;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 36
    invoke-virtual {v9}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    move-result v4

    add-int/lit8 v4, v4, -0x1

    and-int v10, v1, v4

    .line 37
    invoke-virtual {v9, v10}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Llcp;

    move-object v5, v4

    :goto_0
    if-eqz v5, :cond_4

    .line 38
    invoke-interface {v5}, Llcp;->j()Ljava/lang/Object;

    move-result-object v6

    .line 39
    invoke-interface {v5}, Llcp;->a()I

    move-result v7

    if-ne v7, v1, :cond_3

    if-eqz v6, :cond_3

    iget-object v7, p0, Llbu;->a:Llco;

    iget-object v7, v7, Llco;->h:Lkyz;

    .line 40
    invoke-virtual {v7, p1, v6}, Lkyz;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_3

    .line 41
    invoke-interface {v5}, Llcp;->d()Llcd;

    move-result-object v7

    .line 42
    invoke-interface {v7}, Llcd;->get()Ljava/lang/Object;

    move-result-object v1

    const/4 v8, 0x1

    if-nez v1, :cond_1

    .line 43
    invoke-interface {v7}, Llcd;->f()Z

    move-result p1

    if-eqz p1, :cond_4

    iget p1, p0, Llbu;->b:I

    iget p1, p0, Llbu;->d:I

    add-int/2addr p1, v8

    iput p1, p0, Llbu;->d:I

    sget-object v8, Llcq;->c:Llcq;

    const/4 p1, 0x0

    move-object v2, p0

    move-object v3, v4

    move-object v4, v5

    move-object v5, v6

    move-object v6, p1

    .line 44
    invoke-virtual/range {v2 .. v8}, Llbu;->z(Llcp;Llcp;Ljava/lang/Object;Ljava/lang/Object;Llcd;Llcq;)Llcp;

    move-result-object p1

    iget p2, p0, Llbu;->b:I

    add-int/lit8 p2, p2, -0x1

    .line 45
    invoke-virtual {v9, v10, p1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    iput p2, p0, Llbu;->b:I

    goto :goto_1

    .line 46
    :cond_1
    iget-object v4, p0, Llbu;->a:Llco;

    .line 47
    iget-object v4, v4, Llco;->i:Lkyz;

    invoke-virtual {v4, p2, v1}, Lkyz;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_2

    iget p2, p0, Llbu;->d:I

    add-int/2addr p2, v8

    iput p2, p0, Llbu;->d:I

    .line 48
    invoke-interface {v7}, Llcd;->a()I

    move-result p2

    sget-object v0, Llcq;->b:Llcq;

    .line 49
    invoke-virtual {p0, p1, v1, p2, v0}, Llbu;->y(Ljava/lang/Object;Ljava/lang/Object;ILlcq;)V

    .line 50
    invoke-virtual {p0, v5, p3, v2, v3}, Llbu;->A(Llcp;Ljava/lang/Object;J)V

    .line 51
    invoke-virtual {p0, v5}, Llbu;->m(Llcp;)V

    move v0, v8

    goto :goto_1

    .line 52
    :cond_2
    invoke-virtual {p0, v5, v2, v3}, Llbu;->q(Llcp;J)V

    goto :goto_1

    .line 53
    :cond_3
    invoke-interface {v5}, Llcp;->e()Llcp;

    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 54
    :cond_4
    :goto_1
    invoke-virtual {p0}, Llbu;->unlock()V

    .line 55
    invoke-virtual {p0}, Llbu;->u()V

    return v0

    :catchall_0
    move-exception p1

    .line 56
    invoke-virtual {p0}, Llbu;->unlock()V

    .line 57
    invoke-virtual {p0}, Llbu;->u()V

    .line 58
    throw p1
.end method

.method public final synthetic replaceAll(Ljava/util/function/BiFunction;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/concurrent/ConcurrentMap$-CC;->$default$replaceAll(Ljava/util/concurrent/ConcurrentMap;Ljava/util/function/BiFunction;)V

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

.method public final size()I
    .locals 7

    .line 1
    iget-object p0, p0, Llco;->f:[Llbu;

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    const/4 v1, 0x0

    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    move v4, v1

    .line 8
    :goto_0
    if-ge v4, v0, :cond_0

    .line 9
    .line 10
    aget-object v5, p0, v4

    .line 11
    .line 12
    iget v5, v5, Llbu;->b:I

    .line 13
    .line 14
    invoke-static {v1, v5}, Ljava/lang/Math;->max(II)I

    .line 15
    .line 16
    .line 17
    move-result v5

    .line 18
    int-to-long v5, v5

    .line 19
    add-long/2addr v2, v5

    .line 20
    add-int/lit8 v4, v4, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-static {v2, v3}, Lmgb;->Y(J)I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    return p0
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

.method public final values()Ljava/util/Collection;
    .locals 1

    .line 1
    iget-object v0, p0, Llco;->t:Ljava/util/Collection;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Llce;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Llce;-><init>(Llco;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Llco;->t:Ljava/util/Collection;

    .line 12
    .line 13
    return-object v0
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
