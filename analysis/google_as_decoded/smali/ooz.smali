.class public final Looz;
.super Lopk;
.source "PG"

# interfaces
.implements Loot;
.implements Looa;
.implements Lopy;


# instance fields
.field public a:[Ljava/lang/Object;

.field public b:J

.field public c:J

.field private f:I

.field private g:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lopk;-><init>()V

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

.method static synthetic d(Looz;Loob;Loei;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    instance-of v3, v2, Looy;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    move-object v3, v2

    .line 12
    check-cast v3, Looy;

    .line 13
    .line 14
    iget v4, v3, Looy;->e:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v4, v5

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    sub-int/2addr v4, v5

    .line 23
    iput v4, v3, Looy;->e:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v3, Looy;

    .line 27
    .line 28
    invoke-direct {v3, v1, v2}, Looy;-><init>(Looz;Loei;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v2, v3, Looy;->c:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v4, Loeq;->a:Loeq;

    .line 34
    .line 35
    iget v5, v3, Looy;->e:I

    .line 36
    .line 37
    const/4 v6, 0x3

    .line 38
    const/4 v7, 0x2

    .line 39
    const/4 v8, 0x1

    .line 40
    if-eqz v5, :cond_4

    .line 41
    .line 42
    if-eq v5, v8, :cond_3

    .line 43
    .line 44
    if-eq v5, v7, :cond_2

    .line 45
    .line 46
    if-ne v5, v6, :cond_1

    .line 47
    .line 48
    iget-object v0, v3, Looy;->b:Ljava/lang/Object;

    .line 49
    .line 50
    iget-object v1, v3, Looy;->g:Lopb;

    .line 51
    .line 52
    iget-object v5, v3, Looy;->a:Ljava/lang/Object;

    .line 53
    .line 54
    iget-object v9, v3, Looy;->f:Looz;

    .line 55
    .line 56
    :goto_1
    :try_start_0
    invoke-static {v2}, Lobr;->k(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    .line 59
    goto :goto_3

    .line 60
    :catchall_0
    move-exception v0

    .line 61
    goto/16 :goto_9

    .line 62
    .line 63
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 64
    .line 65
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 66
    .line 67
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw v0

    .line 71
    :cond_2
    iget-object v0, v3, Looy;->b:Ljava/lang/Object;

    .line 72
    .line 73
    iget-object v1, v3, Looy;->g:Lopb;

    .line 74
    .line 75
    iget-object v5, v3, Looy;->a:Ljava/lang/Object;

    .line 76
    .line 77
    iget-object v9, v3, Looy;->f:Looz;

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_3
    iget-object v1, v3, Looy;->g:Lopb;

    .line 81
    .line 82
    iget-object v0, v3, Looy;->a:Ljava/lang/Object;

    .line 83
    .line 84
    iget-object v5, v3, Looy;->f:Looz;

    .line 85
    .line 86
    :try_start_1
    invoke-static {v2}, Lobr;->k(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 87
    .line 88
    .line 89
    move-object v2, v1

    .line 90
    move-object v1, v5

    .line 91
    goto :goto_2

    .line 92
    :catchall_1
    move-exception v0

    .line 93
    move-object v9, v5

    .line 94
    goto/16 :goto_9

    .line 95
    .line 96
    :cond_4
    invoke-static {v2}, Lobr;->k(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual/range {p0 .. p0}, Lopk;->i()Lopm;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    check-cast v2, Lopb;

    .line 104
    .line 105
    :try_start_2
    instance-of v5, v0, Loph;

    .line 106
    .line 107
    if-nez v5, :cond_10

    .line 108
    .line 109
    :goto_2
    invoke-interface {v3}, Loei;->e()Loeo;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    sget-object v9, Lolm;->c:Loll;

    .line 114
    .line 115
    invoke-interface {v5, v9}, Loeo;->get(Loem;)Loel;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    check-cast v5, Lolm;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    .line 120
    .line 121
    move-object v9, v1

    .line 122
    move-object v1, v2

    .line 123
    move-object/from16 v18, v5

    .line 124
    .line 125
    move-object v5, v0

    .line 126
    move-object/from16 v0, v18

    .line 127
    .line 128
    :goto_3
    :try_start_3
    sget-object v2, Lopl;->a:[Loei;

    .line 129
    .line 130
    monitor-enter v9
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 131
    :try_start_4
    invoke-direct {v9, v1}, Looz;->m(Lopb;)J

    .line 132
    .line 133
    .line 134
    move-result-wide v10

    .line 135
    const-wide/16 v12, 0x0

    .line 136
    .line 137
    cmp-long v14, v10, v12

    .line 138
    .line 139
    if-gez v14, :cond_5

    .line 140
    .line 141
    sget-object v10, Lopa;->a:Lorr;

    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_5
    iget-wide v14, v1, Lopb;->a:J

    .line 145
    .line 146
    iget-object v2, v9, Looz;->a:[Ljava/lang/Object;

    .line 147
    .line 148
    invoke-static {v2}, Logo;->b(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    invoke-static {v2, v10, v11}, Lopa;->a([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    instance-of v6, v2, Loox;

    .line 156
    .line 157
    if-eqz v6, :cond_6

    .line 158
    .line 159
    check-cast v2, Loox;

    .line 160
    .line 161
    iget-object v2, v2, Loox;->c:Ljava/lang/Object;

    .line 162
    .line 163
    :cond_6
    const-wide/16 v16, 0x1

    .line 164
    .line 165
    add-long v10, v10, v16

    .line 166
    .line 167
    iput-wide v10, v1, Lopb;->a:J

    .line 168
    .line 169
    invoke-virtual {v9, v14, v15}, Looz;->g(J)[Loei;

    .line 170
    .line 171
    .line 172
    move-result-object v6
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 173
    move-object v10, v2

    .line 174
    move-object v2, v6

    .line 175
    :goto_4
    :try_start_5
    monitor-exit v9

    .line 176
    array-length v6, v2

    .line 177
    const/4 v11, 0x0

    .line 178
    :goto_5
    if-ge v11, v6, :cond_8

    .line 179
    .line 180
    aget-object v14, v2, v11

    .line 181
    .line 182
    if-eqz v14, :cond_7

    .line 183
    .line 184
    sget-object v15, Locn;->a:Locn;

    .line 185
    .line 186
    invoke-interface {v14, v15}, Loei;->bN(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    :cond_7
    add-int/lit8 v11, v11, 0x1

    .line 190
    .line 191
    goto :goto_5

    .line 192
    :cond_8
    sget-object v2, Lopa;->a:Lorr;

    .line 193
    .line 194
    if-ne v10, v2, :cond_d

    .line 195
    .line 196
    iput-object v9, v3, Looy;->f:Looz;

    .line 197
    .line 198
    iput-object v5, v3, Looy;->a:Ljava/lang/Object;

    .line 199
    .line 200
    iput-object v1, v3, Looy;->g:Lopb;

    .line 201
    .line 202
    iput-object v0, v3, Looy;->b:Ljava/lang/Object;

    .line 203
    .line 204
    iput v7, v3, Looy;->e:I

    .line 205
    .line 206
    new-instance v2, Lkotlinx/coroutines/CancellableContinuationImpl;

    .line 207
    .line 208
    invoke-static {v3}, Logl;->I(Loei;)Loei;

    .line 209
    .line 210
    .line 211
    move-result-object v6

    .line 212
    invoke-direct {v2, v6, v8}, Lkotlinx/coroutines/CancellableContinuationImpl;-><init>(Loei;I)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v2}, Lkotlinx/coroutines/CancellableContinuationImpl;->q()V

    .line 216
    .line 217
    .line 218
    monitor-enter v9
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 219
    :try_start_6
    invoke-direct {v9, v1}, Looz;->m(Lopb;)J

    .line 220
    .line 221
    .line 222
    move-result-wide v10

    .line 223
    cmp-long v6, v10, v12

    .line 224
    .line 225
    if-gez v6, :cond_9

    .line 226
    .line 227
    iput-object v2, v1, Lopb;->b:Loei;

    .line 228
    .line 229
    goto :goto_6

    .line 230
    :cond_9
    sget-object v6, Locn;->a:Locn;

    .line 231
    .line 232
    invoke-interface {v2, v6}, Loei;->bN(Ljava/lang/Object;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 233
    .line 234
    .line 235
    :goto_6
    :try_start_7
    monitor-exit v9

    .line 236
    invoke-virtual {v2}, Lkotlinx/coroutines/CancellableContinuationImpl;->a()Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    sget-object v6, Loeq;->a:Loeq;

    .line 241
    .line 242
    if-ne v2, v6, :cond_a

    .line 243
    .line 244
    invoke-static {v3}, Logl;->F(Loei;)V

    .line 245
    .line 246
    .line 247
    :cond_a
    sget-object v6, Loeq;->a:Loeq;

    .line 248
    .line 249
    if-eq v2, v6, :cond_b

    .line 250
    .line 251
    sget-object v2, Locn;->a:Locn;

    .line 252
    .line 253
    :cond_b
    if-ne v2, v4, :cond_c

    .line 254
    .line 255
    goto :goto_7

    .line 256
    :cond_c
    const/4 v2, 0x3

    .line 257
    goto :goto_8

    .line 258
    :catchall_2
    move-exception v0

    .line 259
    monitor-exit v9

    .line 260
    throw v0

    .line 261
    :cond_d
    if-eqz v0, :cond_e

    .line 262
    .line 263
    invoke-static {v0}, Lokl;->m(Lolm;)V

    .line 264
    .line 265
    .line 266
    :cond_e
    iput-object v9, v3, Looy;->f:Looz;

    .line 267
    .line 268
    iput-object v5, v3, Looy;->a:Ljava/lang/Object;

    .line 269
    .line 270
    iput-object v1, v3, Looy;->g:Lopb;

    .line 271
    .line 272
    iput-object v0, v3, Looy;->b:Ljava/lang/Object;

    .line 273
    .line 274
    const/4 v2, 0x3

    .line 275
    iput v2, v3, Looy;->e:I

    .line 276
    .line 277
    invoke-interface {v5, v10, v3}, Loob;->a(Ljava/lang/Object;Loei;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v6

    .line 281
    if-ne v6, v4, :cond_f

    .line 282
    .line 283
    :goto_7
    return-object v4

    .line 284
    :cond_f
    :goto_8
    move v6, v2

    .line 285
    goto/16 :goto_3

    .line 286
    .line 287
    :catchall_3
    move-exception v0

    .line 288
    monitor-exit v9

    .line 289
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 290
    :cond_10
    :try_start_8
    move-object v4, v0

    .line 291
    check-cast v4, Loph;

    .line 292
    .line 293
    iput-object v1, v3, Looy;->f:Looz;

    .line 294
    .line 295
    iput-object v0, v3, Looy;->a:Ljava/lang/Object;

    .line 296
    .line 297
    iput-object v2, v3, Looy;->g:Lopb;

    .line 298
    .line 299
    iput v8, v3, Looy;->e:I

    .line 300
    .line 301
    const/4 v0, 0x0

    .line 302
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 303
    :catchall_4
    move-exception v0

    .line 304
    move-object v9, v1

    .line 305
    move-object v1, v2

    .line 306
    :goto_9
    invoke-virtual {v9, v1}, Lopk;->j(Lopm;)V

    .line 307
    .line 308
    .line 309
    throw v0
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

.method private final k()I
    .locals 1

    .line 1
    iget v0, p0, Looz;->f:I

    .line 2
    .line 3
    iget p0, p0, Looz;->g:I

    .line 4
    .line 5
    add-int/2addr v0, p0

    .line 6
    return v0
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

.method private final l()J
    .locals 4

    .line 1
    invoke-virtual {p0}, Looz;->c()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget p0, p0, Looz;->f:I

    .line 6
    .line 7
    int-to-long v2, p0

    .line 8
    add-long/2addr v0, v2

    .line 9
    return-wide v0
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

.method private final m(Lopb;)J
    .locals 4

    .line 1
    iget-wide v0, p1, Lopb;->a:J

    .line 2
    .line 3
    invoke-direct {p0}, Looz;->l()J

    .line 4
    .line 5
    .line 6
    move-result-wide v2

    .line 7
    cmp-long p1, v0, v2

    .line 8
    .line 9
    if-gez p1, :cond_0

    .line 10
    .line 11
    return-wide v0

    .line 12
    :cond_0
    invoke-virtual {p0}, Looz;->c()J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    cmp-long p1, v0, v2

    .line 17
    .line 18
    const-wide/16 v2, -0x1

    .line 19
    .line 20
    if-lez p1, :cond_1

    .line 21
    .line 22
    return-wide v2

    .line 23
    :cond_1
    iget p0, p0, Looz;->g:I

    .line 24
    .line 25
    if-nez p0, :cond_2

    .line 26
    .line 27
    return-wide v2

    .line 28
    :cond_2
    return-wide v0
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
.end method

.method private final n(Ljava/lang/Object;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Looz;->k()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Looz;->a:[Ljava/lang/Object;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x2

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {p0, v3, v1, v2}, Looz;->q([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    array-length v2, v1

    .line 18
    if-lt v0, v2, :cond_1

    .line 19
    .line 20
    add-int/2addr v2, v2

    .line 21
    invoke-direct {p0, v1, v0, v2}, Looz;->q([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    :cond_1
    :goto_0
    invoke-virtual {p0}, Looz;->c()J

    .line 26
    .line 27
    .line 28
    move-result-wide v2

    .line 29
    int-to-long v4, v0

    .line 30
    add-long/2addr v2, v4

    .line 31
    invoke-static {v1, v2, v3, p1}, Lopa;->b([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 32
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

.method private final o(JJJJ)V
    .locals 6

    .line 1
    invoke-static {p3, p4, p1, p2}, Ljava/lang/Math;->min(JJ)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    sget-boolean v2, Lokk;->a:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Looz;->c()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    :goto_0
    cmp-long v4, v2, v0

    .line 12
    .line 13
    if-gez v4, :cond_0

    .line 14
    .line 15
    iget-object v4, p0, Looz;->a:[Ljava/lang/Object;

    .line 16
    .line 17
    invoke-static {v4}, Logo;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    const/4 v5, 0x0

    .line 21
    invoke-static {v4, v2, v3, v5}, Lopa;->b([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    const-wide/16 v4, 0x1

    .line 25
    .line 26
    add-long/2addr v2, v4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iput-wide p1, p0, Looz;->b:J

    .line 29
    .line 30
    iput-wide p3, p0, Looz;->c:J

    .line 31
    .line 32
    sub-long p1, p5, v0

    .line 33
    .line 34
    long-to-int p1, p1

    .line 35
    iput p1, p0, Looz;->f:I

    .line 36
    .line 37
    sub-long/2addr p7, p5

    .line 38
    long-to-int p1, p7

    .line 39
    iput p1, p0, Looz;->g:I

    .line 40
    .line 41
    return-void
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

.method private final p(Ljava/lang/Object;)Z
    .locals 14

    .line 1
    iget v1, p0, Lopk;->e:I

    .line 2
    .line 3
    const/4 v9, 0x1

    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    sget-boolean v0, Lokk;->a:Z

    .line 7
    .line 8
    return v9

    .line 9
    :cond_0
    iget v1, p0, Looz;->f:I

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-ltz v1, :cond_2

    .line 13
    .line 14
    iget-wide v3, p0, Looz;->c:J

    .line 15
    .line 16
    iget-wide v5, p0, Looz;->b:J

    .line 17
    .line 18
    cmp-long v1, v3, v5

    .line 19
    .line 20
    if-lez v1, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    return v2

    .line 24
    :cond_2
    :goto_0
    invoke-direct {p0, p1}, Looz;->n(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget v1, p0, Looz;->f:I

    .line 28
    .line 29
    add-int/2addr v1, v9

    .line 30
    iput v1, p0, Looz;->f:I

    .line 31
    .line 32
    const-wide/16 v3, 0x1

    .line 33
    .line 34
    if-lez v1, :cond_7

    .line 35
    .line 36
    iget-object v1, p0, Looz;->a:[Ljava/lang/Object;

    .line 37
    .line 38
    invoke-static {v1}, Logo;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Looz;->c()J

    .line 42
    .line 43
    .line 44
    move-result-wide v5

    .line 45
    const/4 v7, 0x0

    .line 46
    invoke-static {v1, v5, v6, v7}, Lopa;->b([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget v1, p0, Looz;->f:I

    .line 50
    .line 51
    add-int/lit8 v1, v1, -0x1

    .line 52
    .line 53
    iput v1, p0, Looz;->f:I

    .line 54
    .line 55
    invoke-virtual {p0}, Looz;->c()J

    .line 56
    .line 57
    .line 58
    move-result-wide v5

    .line 59
    add-long/2addr v5, v3

    .line 60
    iget-wide v7, p0, Looz;->b:J

    .line 61
    .line 62
    cmp-long v1, v7, v5

    .line 63
    .line 64
    if-gez v1, :cond_3

    .line 65
    .line 66
    iput-wide v5, p0, Looz;->b:J

    .line 67
    .line 68
    :cond_3
    iget-wide v7, p0, Looz;->c:J

    .line 69
    .line 70
    cmp-long v1, v7, v5

    .line 71
    .line 72
    if-gez v1, :cond_6

    .line 73
    .line 74
    iget v1, p0, Lopk;->e:I

    .line 75
    .line 76
    if-eqz v1, :cond_5

    .line 77
    .line 78
    iget-object v1, p0, Lopk;->d:[Lopm;

    .line 79
    .line 80
    if-eqz v1, :cond_5

    .line 81
    .line 82
    :goto_1
    array-length v7, v1

    .line 83
    if-ge v2, v7, :cond_5

    .line 84
    .line 85
    aget-object v7, v1, v2

    .line 86
    .line 87
    if-eqz v7, :cond_4

    .line 88
    .line 89
    check-cast v7, Lopb;

    .line 90
    .line 91
    iget-wide v10, v7, Lopb;->a:J

    .line 92
    .line 93
    const-wide/16 v12, 0x0

    .line 94
    .line 95
    cmp-long v8, v10, v12

    .line 96
    .line 97
    if-ltz v8, :cond_4

    .line 98
    .line 99
    cmp-long v8, v10, v5

    .line 100
    .line 101
    if-gez v8, :cond_4

    .line 102
    .line 103
    iput-wide v5, v7, Lopb;->a:J

    .line 104
    .line 105
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_5
    iput-wide v5, p0, Looz;->c:J

    .line 109
    .line 110
    :cond_6
    sget-boolean v1, Lokk;->a:Z

    .line 111
    .line 112
    :cond_7
    invoke-virtual {p0}, Looz;->c()J

    .line 113
    .line 114
    .line 115
    move-result-wide v1

    .line 116
    iget v5, p0, Looz;->f:I

    .line 117
    .line 118
    int-to-long v5, v5

    .line 119
    add-long/2addr v1, v5

    .line 120
    iget-wide v5, p0, Looz;->b:J

    .line 121
    .line 122
    sub-long/2addr v1, v5

    .line 123
    long-to-int v1, v1

    .line 124
    if-lez v1, :cond_8

    .line 125
    .line 126
    add-long v1, v5, v3

    .line 127
    .line 128
    iget-wide v3, p0, Looz;->c:J

    .line 129
    .line 130
    invoke-direct {p0}, Looz;->l()J

    .line 131
    .line 132
    .line 133
    move-result-wide v5

    .line 134
    invoke-virtual {p0}, Looz;->c()J

    .line 135
    .line 136
    .line 137
    move-result-wide v7

    .line 138
    iget v10, p0, Looz;->f:I

    .line 139
    .line 140
    int-to-long v10, v10

    .line 141
    add-long/2addr v7, v10

    .line 142
    iget v10, p0, Looz;->g:I

    .line 143
    .line 144
    int-to-long v10, v10

    .line 145
    add-long/2addr v7, v10

    .line 146
    move-object v0, p0

    .line 147
    invoke-direct/range {v0 .. v8}, Looz;->o(JJJJ)V

    .line 148
    .line 149
    .line 150
    :cond_8
    return v9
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

.method private final q([Ljava/lang/Object;II)[Ljava/lang/Object;
    .locals 5

    .line 1
    if-lez p3, :cond_2

    .line 2
    .line 3
    new-array p3, p3, [Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Looz;->a:[Ljava/lang/Object;

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {p0}, Looz;->c()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    const/4 p0, 0x0

    .line 15
    :goto_0
    if-ge p0, p2, :cond_1

    .line 16
    .line 17
    int-to-long v2, p0

    .line 18
    add-long/2addr v2, v0

    .line 19
    invoke-static {p1, v2, v3}, Lopa;->a([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-static {p3, v2, v3, v4}, Lopa;->b([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 p0, p0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    :goto_1
    return-object p3

    .line 30
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 31
    .line 32
    const-string p1, "Buffer size overflow"

    .line 33
    .line 34
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p0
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

.method private final r([Loei;)[Loei;
    .locals 9

    .line 1
    iget v0, p0, Lopk;->e:I

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lopk;->d:[Lopm;

    .line 6
    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    array-length v1, p1

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    array-length v3, v0

    .line 12
    if-ge v2, v3, :cond_2

    .line 13
    .line 14
    aget-object v3, v0, v2

    .line 15
    .line 16
    if-eqz v3, :cond_1

    .line 17
    .line 18
    check-cast v3, Lopb;

    .line 19
    .line 20
    iget-object v4, v3, Lopb;->b:Loei;

    .line 21
    .line 22
    if-eqz v4, :cond_1

    .line 23
    .line 24
    invoke-direct {p0, v3}, Looz;->m(Lopb;)J

    .line 25
    .line 26
    .line 27
    move-result-wide v5

    .line 28
    const-wide/16 v7, 0x0

    .line 29
    .line 30
    cmp-long v5, v5, v7

    .line 31
    .line 32
    if-ltz v5, :cond_1

    .line 33
    .line 34
    array-length v5, p1

    .line 35
    if-lt v1, v5, :cond_0

    .line 36
    .line 37
    const/4 v6, 0x2

    .line 38
    add-int/2addr v5, v5

    .line 39
    invoke-static {v6, v5}, Ljava/lang/Math;->max(II)I

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    invoke-static {p1, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const-string v5, "copyOf(...)"

    .line 48
    .line 49
    invoke-static {p1, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    add-int/lit8 v5, v1, 0x1

    .line 53
    .line 54
    move-object v6, p1

    .line 55
    check-cast v6, [Loei;

    .line 56
    .line 57
    aput-object v4, v6, v1

    .line 58
    .line 59
    const/4 v1, 0x0

    .line 60
    iput-object v1, v3, Lopb;->b:Loei;

    .line 61
    .line 62
    move v1, v5

    .line 63
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    check-cast p1, [Loei;

    .line 67
    .line 68
    return-object p1
    .line 69
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Loei;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lopl;->a:[Loei;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    invoke-direct {p0, p1}, Looz;->p(Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-direct {p0, v0}, Looz;->r([Loei;)[Loei;

    .line 13
    .line 14
    .line 15
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 16
    move v1, v3

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v1, v2

    .line 19
    :goto_0
    monitor-exit p0

    .line 20
    array-length v4, v0

    .line 21
    move v5, v2

    .line 22
    :goto_1
    if-ge v5, v4, :cond_2

    .line 23
    .line 24
    aget-object v6, v0, v5

    .line 25
    .line 26
    if-eqz v6, :cond_1

    .line 27
    .line 28
    sget-object v7, Locn;->a:Locn;

    .line 29
    .line 30
    invoke-interface {v6, v7}, Loei;->bN(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    if-eqz v1, :cond_3

    .line 37
    .line 38
    sget-object p0, Locn;->a:Locn;

    .line 39
    .line 40
    goto/16 :goto_4

    .line 41
    .line 42
    :cond_3
    new-instance v0, Lkotlinx/coroutines/CancellableContinuationImpl;

    .line 43
    .line 44
    invoke-static {p2}, Logl;->I(Loei;)Loei;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-direct {v0, v1, v3}, Lkotlinx/coroutines/CancellableContinuationImpl;-><init>(Loei;I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Lkotlinx/coroutines/CancellableContinuationImpl;->q()V

    .line 52
    .line 53
    .line 54
    sget-object v1, Lopl;->a:[Loei;

    .line 55
    .line 56
    monitor-enter p0

    .line 57
    :try_start_1
    invoke-direct {p0, p1}, Looz;->p(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-eqz v4, :cond_4

    .line 62
    .line 63
    sget-object p1, Locn;->a:Locn;

    .line 64
    .line 65
    invoke-interface {v0, p1}, Loei;->bN(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-direct {p0, v1}, Looz;->r([Loei;)[Loei;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    const/4 v1, 0x0

    .line 73
    goto :goto_2

    .line 74
    :cond_4
    new-instance v10, Loox;

    .line 75
    .line 76
    invoke-virtual {p0}, Looz;->c()J

    .line 77
    .line 78
    .line 79
    move-result-wide v4

    .line 80
    invoke-direct {p0}, Looz;->k()I

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    int-to-long v6, v6

    .line 85
    add-long/2addr v6, v4

    .line 86
    move-object v4, v10

    .line 87
    move-object v5, p0

    .line 88
    move-object v8, p1

    .line 89
    move-object v9, v0

    .line 90
    invoke-direct/range {v4 .. v9}, Loox;-><init>(Looz;JLjava/lang/Object;Loei;)V

    .line 91
    .line 92
    .line 93
    invoke-direct {p0, v10}, Looz;->n(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    iget p1, p0, Looz;->g:I

    .line 97
    .line 98
    add-int/2addr p1, v3

    .line 99
    iput p1, p0, Looz;->g:I

    .line 100
    .line 101
    invoke-direct {p0, v1}, Looz;->r([Loei;)[Loei;

    .line 102
    .line 103
    .line 104
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 105
    move-object v1, v10

    .line 106
    :goto_2
    monitor-exit p0

    .line 107
    if-eqz v1, :cond_5

    .line 108
    .line 109
    invoke-static {v0, v1}, Logo;->s(Lkotlinx/coroutines/CancellableContinuationImpl;Loku;)V

    .line 110
    .line 111
    .line 112
    :cond_5
    array-length p0, p1

    .line 113
    :goto_3
    if-ge v2, p0, :cond_7

    .line 114
    .line 115
    aget-object v1, p1, v2

    .line 116
    .line 117
    if-eqz v1, :cond_6

    .line 118
    .line 119
    sget-object v3, Locn;->a:Locn;

    .line 120
    .line 121
    invoke-interface {v1, v3}, Loei;->bN(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    :cond_6
    add-int/lit8 v2, v2, 0x1

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_7
    invoke-virtual {v0}, Lkotlinx/coroutines/CancellableContinuationImpl;->a()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    sget-object p1, Loeq;->a:Loeq;

    .line 132
    .line 133
    if-ne p0, p1, :cond_8

    .line 134
    .line 135
    invoke-static {p2}, Logl;->F(Loei;)V

    .line 136
    .line 137
    .line 138
    :cond_8
    sget-object p1, Loeq;->a:Loeq;

    .line 139
    .line 140
    if-eq p0, p1, :cond_9

    .line 141
    .line 142
    sget-object p0, Locn;->a:Locn;

    .line 143
    .line 144
    :cond_9
    if-eq p0, p1, :cond_a

    .line 145
    .line 146
    sget-object p0, Locn;->a:Locn;

    .line 147
    .line 148
    :cond_a
    :goto_4
    return-object p0

    .line 149
    :catchall_0
    move-exception p1

    .line 150
    monitor-exit p0

    .line 151
    throw p1

    .line 152
    :catchall_1
    move-exception p1

    .line 153
    monitor-exit p0

    .line 154
    throw p1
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

.method public final bT(Loeo;)Looa;
    .locals 3

    .line 1
    new-instance v0, Lopq;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    invoke-direct {v0, p0, p1, v1, v2}, Lopq;-><init>(Looa;Loeo;II)V

    .line 6
    .line 7
    .line 8
    return-object v0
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

.method public final bU(Loob;Loei;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Looz;->d(Looz;Loob;Loei;)Ljava/lang/Object;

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

.method public final c()J
    .locals 4

    .line 1
    iget-wide v0, p0, Looz;->c:J

    .line 2
    .line 3
    iget-wide v2, p0, Looz;->b:J

    .line 4
    .line 5
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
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

.method public final synthetic e()Lopm;
    .locals 0

    .line 1
    new-instance p0, Lopb;

    .line 2
    .line 3
    invoke-direct {p0}, Lopb;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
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

.method public final f()V
    .locals 5

    .line 1
    iget v0, p0, Looz;->g:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-gt v0, v1, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    iget-object v0, p0, Looz;->a:[Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {v0}, Logo;->b(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    :goto_0
    iget v1, p0, Looz;->g:I

    .line 13
    .line 14
    if-lez v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Looz;->c()J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-direct {p0}, Looz;->k()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    int-to-long v3, v3

    .line 25
    add-long/2addr v1, v3

    .line 26
    const-wide/16 v3, -0x1

    .line 27
    .line 28
    add-long/2addr v1, v3

    .line 29
    invoke-static {v0, v1, v2}, Lopa;->a([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    sget-object v2, Lopa;->a:Lorr;

    .line 34
    .line 35
    if-ne v1, v2, :cond_1

    .line 36
    .line 37
    iget v1, p0, Looz;->g:I

    .line 38
    .line 39
    add-int/lit8 v1, v1, -0x1

    .line 40
    .line 41
    iput v1, p0, Looz;->g:I

    .line 42
    .line 43
    invoke-virtual {p0}, Looz;->c()J

    .line 44
    .line 45
    .line 46
    move-result-wide v1

    .line 47
    invoke-direct {p0}, Looz;->k()I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    int-to-long v3, v3

    .line 52
    add-long/2addr v1, v3

    .line 53
    const/4 v3, 0x0

    .line 54
    invoke-static {v0, v1, v2, v3}, Lopa;->b([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    :goto_1
    return-void
    .line 59
.end method

.method public final g(J)[Loei;
    .locals 21

    .line 1
    move-object/from16 v9, p0

    .line 2
    .line 3
    sget-boolean v0, Lokk;->a:Z

    .line 4
    .line 5
    iget-wide v0, v9, Looz;->c:J

    .line 6
    .line 7
    cmp-long v0, p1, v0

    .line 8
    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_7

    .line 12
    .line 13
    :cond_0
    invoke-virtual/range {p0 .. p0}, Looz;->c()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iget v2, v9, Looz;->f:I

    .line 18
    .line 19
    int-to-long v2, v2

    .line 20
    add-long/2addr v2, v0

    .line 21
    iget v4, v9, Looz;->g:I

    .line 22
    .line 23
    const-wide/16 v5, 0x1

    .line 24
    .line 25
    if-lez v4, :cond_1

    .line 26
    .line 27
    add-long/2addr v2, v5

    .line 28
    :cond_1
    iget v4, v9, Lopk;->e:I

    .line 29
    .line 30
    if-eqz v4, :cond_4

    .line 31
    .line 32
    iget-object v4, v9, Lopk;->d:[Lopm;

    .line 33
    .line 34
    if-eqz v4, :cond_4

    .line 35
    .line 36
    const/4 v8, 0x0

    .line 37
    :goto_0
    array-length v10, v4

    .line 38
    if-ge v8, v10, :cond_4

    .line 39
    .line 40
    aget-object v10, v4, v8

    .line 41
    .line 42
    if-eqz v10, :cond_3

    .line 43
    .line 44
    check-cast v10, Lopb;

    .line 45
    .line 46
    iget-wide v10, v10, Lopb;->a:J

    .line 47
    .line 48
    const-wide/16 v12, 0x0

    .line 49
    .line 50
    cmp-long v12, v10, v12

    .line 51
    .line 52
    if-ltz v12, :cond_3

    .line 53
    .line 54
    cmp-long v12, v10, v2

    .line 55
    .line 56
    if-ltz v12, :cond_2

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_2
    move-wide v2, v10

    .line 60
    :cond_3
    :goto_1
    add-int/lit8 v8, v8, 0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_4
    iget-wide v10, v9, Looz;->c:J

    .line 64
    .line 65
    cmp-long v4, v2, v10

    .line 66
    .line 67
    if-lez v4, :cond_d

    .line 68
    .line 69
    invoke-direct/range {p0 .. p0}, Looz;->l()J

    .line 70
    .line 71
    .line 72
    move-result-wide v10

    .line 73
    iget v4, v9, Lopk;->e:I

    .line 74
    .line 75
    if-lez v4, :cond_5

    .line 76
    .line 77
    sub-long v12, v10, v2

    .line 78
    .line 79
    iget v4, v9, Looz;->g:I

    .line 80
    .line 81
    long-to-int v8, v12

    .line 82
    neg-int v8, v8

    .line 83
    invoke-static {v4, v8}, Ljava/lang/Math;->min(II)I

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    goto :goto_2

    .line 88
    :cond_5
    iget v4, v9, Looz;->g:I

    .line 89
    .line 90
    :goto_2
    sget-object v8, Lopl;->a:[Loei;

    .line 91
    .line 92
    iget v12, v9, Looz;->g:I

    .line 93
    .line 94
    int-to-long v12, v12

    .line 95
    add-long/2addr v12, v10

    .line 96
    if-lez v4, :cond_8

    .line 97
    .line 98
    new-array v8, v4, [Loei;

    .line 99
    .line 100
    iget-object v14, v9, Looz;->a:[Ljava/lang/Object;

    .line 101
    .line 102
    invoke-static {v14}, Logo;->b(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    move-wide v5, v10

    .line 106
    const/4 v15, 0x0

    .line 107
    :goto_3
    cmp-long v16, v10, v12

    .line 108
    .line 109
    if-gez v16, :cond_7

    .line 110
    .line 111
    invoke-static {v14, v10, v11}, Lopa;->a([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    move-wide/from16 v17, v2

    .line 116
    .line 117
    sget-object v2, Lopa;->a:Lorr;

    .line 118
    .line 119
    if-eq v7, v2, :cond_6

    .line 120
    .line 121
    const-string v2, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter"

    .line 122
    .line 123
    invoke-static {v7, v2}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    check-cast v7, Loox;

    .line 127
    .line 128
    add-int/lit8 v2, v15, 0x1

    .line 129
    .line 130
    iget-object v3, v7, Loox;->d:Loei;

    .line 131
    .line 132
    aput-object v3, v8, v15

    .line 133
    .line 134
    sget-object v3, Lopa;->a:Lorr;

    .line 135
    .line 136
    invoke-static {v14, v10, v11, v3}, Lopa;->b([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    iget-object v3, v7, Loox;->c:Ljava/lang/Object;

    .line 140
    .line 141
    invoke-static {v14, v5, v6, v3}, Lopa;->b([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    const-wide/16 v19, 0x1

    .line 145
    .line 146
    add-long v5, v5, v19

    .line 147
    .line 148
    if-ge v2, v4, :cond_9

    .line 149
    .line 150
    move v15, v2

    .line 151
    goto :goto_4

    .line 152
    :cond_6
    const-wide/16 v19, 0x1

    .line 153
    .line 154
    :goto_4
    add-long v10, v10, v19

    .line 155
    .line 156
    move-wide/from16 v2, v17

    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_7
    move-wide/from16 v17, v2

    .line 160
    .line 161
    goto :goto_5

    .line 162
    :cond_8
    move-wide/from16 v17, v2

    .line 163
    .line 164
    move-wide v5, v10

    .line 165
    :cond_9
    :goto_5
    move-object v10, v8

    .line 166
    sub-long v0, v5, v0

    .line 167
    .line 168
    iget v2, v9, Lopk;->e:I

    .line 169
    .line 170
    if-nez v2, :cond_a

    .line 171
    .line 172
    move-wide v3, v5

    .line 173
    goto :goto_6

    .line 174
    :cond_a
    move-wide/from16 v3, v17

    .line 175
    .line 176
    :goto_6
    iget-wide v7, v9, Looz;->b:J

    .line 177
    .line 178
    long-to-int v0, v0

    .line 179
    const/4 v1, 0x0

    .line 180
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    int-to-long v0, v0

    .line 185
    sub-long v0, v5, v0

    .line 186
    .line 187
    invoke-static {v7, v8, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 188
    .line 189
    .line 190
    move-result-wide v0

    .line 191
    cmp-long v2, v0, v12

    .line 192
    .line 193
    if-gez v2, :cond_b

    .line 194
    .line 195
    iget-object v2, v9, Looz;->a:[Ljava/lang/Object;

    .line 196
    .line 197
    invoke-static {v2}, Logo;->b(Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    invoke-static {v2, v0, v1}, Lopa;->a([Ljava/lang/Object;J)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    sget-object v7, Lopa;->a:Lorr;

    .line 205
    .line 206
    invoke-static {v2, v7}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v2

    .line 210
    if-eqz v2, :cond_b

    .line 211
    .line 212
    const-wide/16 v7, 0x1

    .line 213
    .line 214
    add-long/2addr v5, v7

    .line 215
    add-long/2addr v0, v7

    .line 216
    :cond_b
    move-wide v1, v0

    .line 217
    move-object/from16 v0, p0

    .line 218
    .line 219
    move-wide v7, v12

    .line 220
    invoke-direct/range {v0 .. v8}, Looz;->o(JJJJ)V

    .line 221
    .line 222
    .line 223
    invoke-virtual/range {p0 .. p0}, Looz;->f()V

    .line 224
    .line 225
    .line 226
    array-length v0, v10

    .line 227
    if-nez v0, :cond_c

    .line 228
    .line 229
    return-object v10

    .line 230
    :cond_c
    invoke-direct {v9, v10}, Looz;->r([Loei;)[Loei;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    return-object v0

    .line 235
    :cond_d
    :goto_7
    sget-object v0, Lopl;->a:[Loei;

    .line 236
    .line 237
    return-object v0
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

.method public final bridge synthetic h()[Lopm;
    .locals 0

    .line 1
    const/4 p0, 0x2

    .line 2
    new-array p0, p0, [Lopb;

    .line 3
    .line 4
    return-object p0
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
