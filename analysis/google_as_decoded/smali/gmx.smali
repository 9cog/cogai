.class public final Lgmx;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljrf;


# static fields
.field private static final a:Llph;


# instance fields
.field private final b:Legr;

.field private c:Lmns;

.field private final d:Lfqf;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfmb;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lgmx;->a:Llph;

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

.method public constructor <init>(Legr;Lfqf;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lgmx;->d:Lfqf;

    .line 5
    .line 6
    iput-object p1, p0, Lgmx;->b:Legr;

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

.method private final l()V
    .locals 5

    .line 1
    sget-object v0, Lbhs;->a:Lbhs;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lgmx;->c:Lmns;

    .line 8
    .line 9
    iget-object v1, v1, Lmns;->b:Lmnz;

    .line 10
    .line 11
    check-cast v1, Lgmw;

    .line 12
    .line 13
    iget v1, v1, Lgmw;->m:I

    .line 14
    .line 15
    invoke-static {v1}, La;->C(I)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    move v1, v2

    .line 23
    :cond_0
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 24
    .line 25
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-nez v3, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Lmns;->o()V

    .line 32
    .line 33
    .line 34
    :cond_1
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 35
    .line 36
    move-object v4, v3

    .line 37
    check-cast v4, Lbhs;

    .line 38
    .line 39
    add-int/lit8 v1, v1, -0x1

    .line 40
    .line 41
    iput v1, v4, Lbhs;->c:I

    .line 42
    .line 43
    iget v1, v4, Lbhs;->b:I

    .line 44
    .line 45
    or-int/2addr v1, v2

    .line 46
    iput v1, v4, Lbhs;->b:I

    .line 47
    .line 48
    iget-object v1, p0, Lgmx;->c:Lmns;

    .line 49
    .line 50
    iget-object v1, v1, Lmns;->b:Lmnz;

    .line 51
    .line 52
    check-cast v1, Lgmw;

    .line 53
    .line 54
    iget v1, v1, Lgmw;->l:I

    .line 55
    .line 56
    invoke-static {v1}, Lmyf;->b(I)Lmyf;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    if-nez v1, :cond_2

    .line 61
    .line 62
    sget-object v1, Lmyf;->a:Lmyf;

    .line 63
    .line 64
    :cond_2
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-nez v3, :cond_3

    .line 69
    .line 70
    invoke-virtual {v0}, Lmns;->o()V

    .line 71
    .line 72
    .line 73
    :cond_3
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 74
    .line 75
    move-object v4, v3

    .line 76
    check-cast v4, Lbhs;

    .line 77
    .line 78
    iget v1, v1, Lmyf;->n:I

    .line 79
    .line 80
    iput v1, v4, Lbhs;->d:I

    .line 81
    .line 82
    iget v1, v4, Lbhs;->b:I

    .line 83
    .line 84
    or-int/lit8 v1, v1, 0x2

    .line 85
    .line 86
    iput v1, v4, Lbhs;->b:I

    .line 87
    .line 88
    iget-object v1, p0, Lgmx;->c:Lmns;

    .line 89
    .line 90
    iget-object v1, v1, Lmns;->b:Lmnz;

    .line 91
    .line 92
    check-cast v1, Lgmw;

    .line 93
    .line 94
    iget v1, v1, Lgmw;->n:I

    .line 95
    .line 96
    invoke-static {v1}, La;->B(I)I

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-nez v1, :cond_4

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_4
    move v2, v1

    .line 104
    :goto_0
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-nez v1, :cond_5

    .line 109
    .line 110
    invoke-virtual {v0}, Lmns;->o()V

    .line 111
    .line 112
    .line 113
    :cond_5
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 114
    .line 115
    move-object v3, v1

    .line 116
    check-cast v3, Lbhs;

    .line 117
    .line 118
    add-int/lit8 v2, v2, -0x1

    .line 119
    .line 120
    iput v2, v3, Lbhs;->e:I

    .line 121
    .line 122
    iget v2, v3, Lbhs;->b:I

    .line 123
    .line 124
    or-int/lit8 v2, v2, 0x4

    .line 125
    .line 126
    iput v2, v3, Lbhs;->b:I

    .line 127
    .line 128
    iget-object v2, p0, Lgmx;->c:Lmns;

    .line 129
    .line 130
    iget-object v2, v2, Lmns;->b:Lmnz;

    .line 131
    .line 132
    check-cast v2, Lgmw;

    .line 133
    .line 134
    iget-object v2, v2, Lgmw;->k:Ljava/lang/String;

    .line 135
    .line 136
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-nez v1, :cond_6

    .line 141
    .line 142
    invoke-virtual {v0}, Lmns;->o()V

    .line 143
    .line 144
    .line 145
    :cond_6
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 146
    .line 147
    move-object v3, v1

    .line 148
    check-cast v3, Lbhs;

    .line 149
    .line 150
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    iget v4, v3, Lbhs;->b:I

    .line 154
    .line 155
    or-int/lit8 v4, v4, 0x8

    .line 156
    .line 157
    iput v4, v3, Lbhs;->b:I

    .line 158
    .line 159
    iput-object v2, v3, Lbhs;->f:Ljava/lang/String;

    .line 160
    .line 161
    iget-object v2, p0, Lgmx;->c:Lmns;

    .line 162
    .line 163
    iget-object v2, v2, Lmns;->b:Lmnz;

    .line 164
    .line 165
    check-cast v2, Lgmw;

    .line 166
    .line 167
    iget-object v2, v2, Lgmw;->o:Ljava/lang/String;

    .line 168
    .line 169
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    if-nez v1, :cond_7

    .line 174
    .line 175
    invoke-virtual {v0}, Lmns;->o()V

    .line 176
    .line 177
    .line 178
    :cond_7
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 179
    .line 180
    move-object v3, v1

    .line 181
    check-cast v3, Lbhs;

    .line 182
    .line 183
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 184
    .line 185
    .line 186
    iget v4, v3, Lbhs;->b:I

    .line 187
    .line 188
    or-int/lit8 v4, v4, 0x10

    .line 189
    .line 190
    iput v4, v3, Lbhs;->b:I

    .line 191
    .line 192
    iput-object v2, v3, Lbhs;->g:Ljava/lang/String;

    .line 193
    .line 194
    iget-object v2, p0, Lgmx;->c:Lmns;

    .line 195
    .line 196
    iget-object v2, v2, Lmns;->b:Lmnz;

    .line 197
    .line 198
    check-cast v2, Lgmw;

    .line 199
    .line 200
    iget v2, v2, Lgmw;->p:I

    .line 201
    .line 202
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    if-nez v1, :cond_8

    .line 207
    .line 208
    invoke-virtual {v0}, Lmns;->o()V

    .line 209
    .line 210
    .line 211
    :cond_8
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 212
    .line 213
    move-object v3, v1

    .line 214
    check-cast v3, Lbhs;

    .line 215
    .line 216
    iget v4, v3, Lbhs;->b:I

    .line 217
    .line 218
    or-int/lit8 v4, v4, 0x20

    .line 219
    .line 220
    iput v4, v3, Lbhs;->b:I

    .line 221
    .line 222
    iput v2, v3, Lbhs;->h:I

    .line 223
    .line 224
    iget-object v2, p0, Lgmx;->c:Lmns;

    .line 225
    .line 226
    iget-object v2, v2, Lmns;->b:Lmnz;

    .line 227
    .line 228
    check-cast v2, Lgmw;

    .line 229
    .line 230
    iget v2, v2, Lgmw;->d:I

    .line 231
    .line 232
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 233
    .line 234
    .line 235
    move-result v1

    .line 236
    if-nez v1, :cond_9

    .line 237
    .line 238
    invoke-virtual {v0}, Lmns;->o()V

    .line 239
    .line 240
    .line 241
    :cond_9
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 242
    .line 243
    move-object v3, v1

    .line 244
    check-cast v3, Lbhs;

    .line 245
    .line 246
    iget v4, v3, Lbhs;->b:I

    .line 247
    .line 248
    or-int/lit8 v4, v4, 0x40

    .line 249
    .line 250
    iput v4, v3, Lbhs;->b:I

    .line 251
    .line 252
    iput v2, v3, Lbhs;->i:I

    .line 253
    .line 254
    iget-object v2, p0, Lgmx;->c:Lmns;

    .line 255
    .line 256
    iget-object v2, v2, Lmns;->b:Lmnz;

    .line 257
    .line 258
    check-cast v2, Lgmw;

    .line 259
    .line 260
    iget v2, v2, Lgmw;->f:I

    .line 261
    .line 262
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 263
    .line 264
    .line 265
    move-result v1

    .line 266
    if-nez v1, :cond_a

    .line 267
    .line 268
    invoke-virtual {v0}, Lmns;->o()V

    .line 269
    .line 270
    .line 271
    :cond_a
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 272
    .line 273
    move-object v3, v1

    .line 274
    check-cast v3, Lbhs;

    .line 275
    .line 276
    iget v4, v3, Lbhs;->b:I

    .line 277
    .line 278
    or-int/lit16 v4, v4, 0x80

    .line 279
    .line 280
    iput v4, v3, Lbhs;->b:I

    .line 281
    .line 282
    iput v2, v3, Lbhs;->j:I

    .line 283
    .line 284
    iget-object v2, p0, Lgmx;->c:Lmns;

    .line 285
    .line 286
    iget-object v2, v2, Lmns;->b:Lmnz;

    .line 287
    .line 288
    check-cast v2, Lgmw;

    .line 289
    .line 290
    iget v2, v2, Lgmw;->h:I

    .line 291
    .line 292
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 293
    .line 294
    .line 295
    move-result v1

    .line 296
    if-nez v1, :cond_b

    .line 297
    .line 298
    invoke-virtual {v0}, Lmns;->o()V

    .line 299
    .line 300
    .line 301
    :cond_b
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 302
    .line 303
    move-object v3, v1

    .line 304
    check-cast v3, Lbhs;

    .line 305
    .line 306
    iget v4, v3, Lbhs;->b:I

    .line 307
    .line 308
    or-int/lit16 v4, v4, 0x100

    .line 309
    .line 310
    iput v4, v3, Lbhs;->b:I

    .line 311
    .line 312
    iput v2, v3, Lbhs;->k:I

    .line 313
    .line 314
    iget-object v2, p0, Lgmx;->c:Lmns;

    .line 315
    .line 316
    iget-object v2, v2, Lmns;->b:Lmnz;

    .line 317
    .line 318
    check-cast v2, Lgmw;

    .line 319
    .line 320
    iget v2, v2, Lgmw;->j:I

    .line 321
    .line 322
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 323
    .line 324
    .line 325
    move-result v1

    .line 326
    if-nez v1, :cond_c

    .line 327
    .line 328
    invoke-virtual {v0}, Lmns;->o()V

    .line 329
    .line 330
    .line 331
    :cond_c
    iget-object p0, p0, Lgmx;->b:Legr;

    .line 332
    .line 333
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 334
    .line 335
    check-cast v1, Lbhs;

    .line 336
    .line 337
    iget v3, v1, Lbhs;->b:I

    .line 338
    .line 339
    or-int/lit16 v3, v3, 0x200

    .line 340
    .line 341
    iput v3, v1, Lbhs;->b:I

    .line 342
    .line 343
    iput v2, v1, Lbhs;->l:I

    .line 344
    .line 345
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    check-cast v0, Lbhs;

    .line 350
    .line 351
    invoke-interface {p0, v0}, Legr;->R(Lbhs;)V

    .line 352
    .line 353
    .line 354
    return-void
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

.method private static final m(J)I
    .locals 7

    .line 1
    :try_start_0
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0, p1}, Lj$/time/Instant;->minusMillis(J)Lj$/time/Instant;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lj$/time/Instant;->toEpochMilli()J

    .line 10
    .line 11
    .line 12
    move-result-wide p0

    .line 13
    long-to-int v0, p0

    .line 14
    int-to-long v1, v0

    .line 15
    cmp-long p0, p0, v1

    .line 16
    .line 17
    if-nez p0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/ArithmeticException;

    .line 21
    .line 22
    invoke-direct {p0}, Ljava/lang/ArithmeticException;-><init>()V

    .line 23
    .line 24
    .line 25
    throw p0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    :catch_0
    move-exception p0

    .line 27
    move-object v6, p0

    .line 28
    sget-object p0, Lgmx;->a:Llph;

    .line 29
    .line 30
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v3, "calLatencyToInt"

    .line 35
    .line 36
    const/16 v4, 0xf7

    .line 37
    .line 38
    const-string v1, "Latency too large."

    .line 39
    .line 40
    const-string v2, "com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger"

    .line 41
    .line 42
    const-string v5, "TriggerModelDownloadWestworldLogger.java"

    .line 43
    .line 44
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    const/4 v0, -0x1

    .line 48
    :goto_0
    return v0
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


# virtual methods
.method public final a()V
    .locals 9

    .line 1
    iget-object v0, p0, Lgmx;->c:Lmns;

    .line 2
    .line 3
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 4
    .line 5
    check-cast v1, Lgmw;

    .line 6
    .line 7
    iget v2, v1, Lgmw;->m:I

    .line 8
    .line 9
    invoke-static {v2}, La;->C(I)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const-string v3, "onEndTriggerModelDownload"

    .line 14
    .line 15
    const-string v4, "com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger"

    .line 16
    .line 17
    const-string v5, "TriggerModelDownloadWestworldLogger.java"

    .line 18
    .line 19
    const/4 v6, 0x1

    .line 20
    if-nez v2, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    if-eq v2, v6, :cond_1

    .line 24
    .line 25
    sget-object p0, Lgmx;->a:Llph;

    .line 26
    .line 27
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Llpe;

    .line 32
    .line 33
    const/16 v0, 0x9b

    .line 34
    .line 35
    invoke-interface {p0, v4, v3, v0, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Llpe;

    .line 40
    .line 41
    const-string v0, "TriggerModelDownload duplicate end event, ignore to log information."

    .line 42
    .line 43
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    :goto_0
    iget-wide v1, v1, Lgmw;->c:J

    .line 48
    .line 49
    invoke-static {v1, v2}, Lgmx;->m(J)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 54
    .line 55
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-nez v2, :cond_2

    .line 60
    .line 61
    invoke-virtual {v0}, Lmns;->o()V

    .line 62
    .line 63
    .line 64
    :cond_2
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 65
    .line 66
    move-object v7, v2

    .line 67
    check-cast v7, Lgmw;

    .line 68
    .line 69
    iget v8, v7, Lgmw;->b:I

    .line 70
    .line 71
    or-int/lit8 v8, v8, 0x2

    .line 72
    .line 73
    iput v8, v7, Lgmw;->b:I

    .line 74
    .line 75
    iput v1, v7, Lgmw;->d:I

    .line 76
    .line 77
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-nez v1, :cond_3

    .line 82
    .line 83
    invoke-virtual {v0}, Lmns;->o()V

    .line 84
    .line 85
    .line 86
    :cond_3
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 87
    .line 88
    check-cast v1, Lgmw;

    .line 89
    .line 90
    iput v6, v1, Lgmw;->m:I

    .line 91
    .line 92
    iget v2, v1, Lgmw;->b:I

    .line 93
    .line 94
    or-int/lit16 v2, v2, 0x800

    .line 95
    .line 96
    iput v2, v1, Lgmw;->b:I

    .line 97
    .line 98
    iput-object v0, p0, Lgmx;->c:Lmns;

    .line 99
    .line 100
    sget-object v0, Lgmx;->a:Llph;

    .line 101
    .line 102
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    check-cast v0, Llpe;

    .line 107
    .line 108
    const/16 v1, 0xa3

    .line 109
    .line 110
    invoke-interface {v0, v4, v3, v1, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Llpe;

    .line 115
    .line 116
    iget-object v1, p0, Lgmx;->c:Lmns;

    .line 117
    .line 118
    iget-object v1, v1, Lmns;->b:Lmnz;

    .line 119
    .line 120
    check-cast v1, Lgmw;

    .line 121
    .line 122
    iget v1, v1, Lgmw;->d:I

    .line 123
    .line 124
    const-string v2, "onEndTriggerModelDownload(): success timestamp: %s"

    .line 125
    .line 126
    invoke-interface {v0, v2, v1}, Llpe;->t(Ljava/lang/String;I)V

    .line 127
    .line 128
    .line 129
    invoke-direct {p0}, Lgmx;->l()V

    .line 130
    .line 131
    .line 132
    return-void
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

.method public final b(Lmyf;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lgmx;->c:Lmns;

    .line 2
    .line 3
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 4
    .line 5
    check-cast v1, Lgmw;

    .line 6
    .line 7
    iget v2, v1, Lgmw;->m:I

    .line 8
    .line 9
    invoke-static {v2}, La;->C(I)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const-string v3, "onEndTriggerModelDownload"

    .line 14
    .line 15
    const-string v4, "com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger"

    .line 16
    .line 17
    const-string v5, "TriggerModelDownloadWestworldLogger.java"

    .line 18
    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v6, 0x1

    .line 23
    if-eq v2, v6, :cond_1

    .line 24
    .line 25
    sget-object p0, Lgmx;->a:Llph;

    .line 26
    .line 27
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Llpe;

    .line 32
    .line 33
    const/16 p1, 0xad

    .line 34
    .line 35
    invoke-interface {p0, v4, v3, p1, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Llpe;

    .line 40
    .line 41
    const-string p1, "TriggerModelDownload duplicate end event, ignore to log information."

    .line 42
    .line 43
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    :goto_0
    iget-wide v1, v1, Lgmw;->c:J

    .line 48
    .line 49
    invoke-static {v1, v2}, Lgmx;->m(J)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 54
    .line 55
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-nez v2, :cond_2

    .line 60
    .line 61
    invoke-virtual {v0}, Lmns;->o()V

    .line 62
    .line 63
    .line 64
    :cond_2
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 65
    .line 66
    move-object v6, v2

    .line 67
    check-cast v6, Lgmw;

    .line 68
    .line 69
    iget v7, v6, Lgmw;->b:I

    .line 70
    .line 71
    const/4 v8, 0x2

    .line 72
    or-int/2addr v7, v8

    .line 73
    iput v7, v6, Lgmw;->b:I

    .line 74
    .line 75
    iput v1, v6, Lgmw;->d:I

    .line 76
    .line 77
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-nez v1, :cond_3

    .line 82
    .line 83
    invoke-virtual {v0}, Lmns;->o()V

    .line 84
    .line 85
    .line 86
    :cond_3
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 87
    .line 88
    move-object v2, v1

    .line 89
    check-cast v2, Lgmw;

    .line 90
    .line 91
    iput v8, v2, Lgmw;->m:I

    .line 92
    .line 93
    iget v6, v2, Lgmw;->b:I

    .line 94
    .line 95
    or-int/lit16 v6, v6, 0x800

    .line 96
    .line 97
    iput v6, v2, Lgmw;->b:I

    .line 98
    .line 99
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-nez v1, :cond_4

    .line 104
    .line 105
    invoke-virtual {v0}, Lmns;->o()V

    .line 106
    .line 107
    .line 108
    :cond_4
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 109
    .line 110
    check-cast v1, Lgmw;

    .line 111
    .line 112
    iget v2, p1, Lmyf;->n:I

    .line 113
    .line 114
    iput v2, v1, Lgmw;->l:I

    .line 115
    .line 116
    iget v2, v1, Lgmw;->b:I

    .line 117
    .line 118
    or-int/lit16 v2, v2, 0x400

    .line 119
    .line 120
    iput v2, v1, Lgmw;->b:I

    .line 121
    .line 122
    iput-object v0, p0, Lgmx;->c:Lmns;

    .line 123
    .line 124
    sget-object v0, Lgmx;->a:Llph;

    .line 125
    .line 126
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    check-cast v1, Llpe;

    .line 131
    .line 132
    const/16 v2, 0xb7

    .line 133
    .line 134
    invoke-interface {v1, v4, v3, v2, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    check-cast v1, Llpe;

    .line 139
    .line 140
    iget-object v2, p0, Lgmx;->c:Lmns;

    .line 141
    .line 142
    iget-object v2, v2, Lmns;->b:Lmnz;

    .line 143
    .line 144
    check-cast v2, Lgmw;

    .line 145
    .line 146
    iget v6, v2, Lgmw;->l:I

    .line 147
    .line 148
    invoke-static {v6}, Lmyf;->b(I)Lmyf;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    if-nez v6, :cond_5

    .line 153
    .line 154
    sget-object v6, Lmyf;->a:Lmyf;

    .line 155
    .line 156
    :cond_5
    iget v2, v2, Lgmw;->d:I

    .line 157
    .line 158
    const-string v7, "onEndTriggerModelDownload(): errorType: %s timestamp: %s"

    .line 159
    .line 160
    invoke-interface {v1, v7, v6, v2}, Llpe;->E(Ljava/lang/String;Ljava/lang/Object;I)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p1}, Lmyf;->ordinal()I

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    packed-switch v1, :pswitch_data_0

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    check-cast v0, Llpe;

    .line 175
    .line 176
    const/16 v1, 0xd8

    .line 177
    .line 178
    invoke-interface {v0, v4, v3, v1, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    check-cast v0, Llpe;

    .line 183
    .line 184
    invoke-virtual {p1}, Lmyf;->name()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    const-string v1, "Invalid ERRORTYPE! Not found: %s"

    .line 189
    .line 190
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    goto :goto_1

    .line 194
    :pswitch_0
    iget-object p1, p0, Lgmx;->c:Lmns;

    .line 195
    .line 196
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 197
    .line 198
    check-cast v0, Lgmw;

    .line 199
    .line 200
    iget-wide v0, v0, Lgmw;->g:J

    .line 201
    .line 202
    invoke-static {v0, v1}, Lgmx;->m(J)I

    .line 203
    .line 204
    .line 205
    move-result v0

    .line 206
    iget-object v1, p1, Lmns;->b:Lmnz;

    .line 207
    .line 208
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    if-nez v1, :cond_6

    .line 213
    .line 214
    invoke-virtual {p1}, Lmns;->o()V

    .line 215
    .line 216
    .line 217
    :cond_6
    iget-object v1, p1, Lmns;->b:Lmnz;

    .line 218
    .line 219
    check-cast v1, Lgmw;

    .line 220
    .line 221
    iget v2, v1, Lgmw;->b:I

    .line 222
    .line 223
    or-int/lit8 v2, v2, 0x20

    .line 224
    .line 225
    iput v2, v1, Lgmw;->b:I

    .line 226
    .line 227
    iput v0, v1, Lgmw;->h:I

    .line 228
    .line 229
    iput-object p1, p0, Lgmx;->c:Lmns;

    .line 230
    .line 231
    goto :goto_1

    .line 232
    :pswitch_1
    iget-object p1, p0, Lgmx;->c:Lmns;

    .line 233
    .line 234
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 235
    .line 236
    check-cast v0, Lgmw;

    .line 237
    .line 238
    iget-wide v0, v0, Lgmw;->i:J

    .line 239
    .line 240
    invoke-static {v0, v1}, Lgmx;->m(J)I

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    iget-object v1, p1, Lmns;->b:Lmnz;

    .line 245
    .line 246
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    if-nez v1, :cond_7

    .line 251
    .line 252
    invoke-virtual {p1}, Lmns;->o()V

    .line 253
    .line 254
    .line 255
    :cond_7
    iget-object v1, p1, Lmns;->b:Lmnz;

    .line 256
    .line 257
    check-cast v1, Lgmw;

    .line 258
    .line 259
    iget v2, v1, Lgmw;->b:I

    .line 260
    .line 261
    or-int/lit16 v2, v2, 0x80

    .line 262
    .line 263
    iput v2, v1, Lgmw;->b:I

    .line 264
    .line 265
    iput v0, v1, Lgmw;->j:I

    .line 266
    .line 267
    iput-object p1, p0, Lgmx;->c:Lmns;

    .line 268
    .line 269
    goto :goto_1

    .line 270
    :pswitch_2
    iget-object p1, p0, Lgmx;->c:Lmns;

    .line 271
    .line 272
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 273
    .line 274
    check-cast v0, Lgmw;

    .line 275
    .line 276
    iget-wide v0, v0, Lgmw;->e:J

    .line 277
    .line 278
    invoke-static {v0, v1}, Lgmx;->m(J)I

    .line 279
    .line 280
    .line 281
    move-result v0

    .line 282
    iget-object v1, p1, Lmns;->b:Lmnz;

    .line 283
    .line 284
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 285
    .line 286
    .line 287
    move-result v1

    .line 288
    if-nez v1, :cond_8

    .line 289
    .line 290
    invoke-virtual {p1}, Lmns;->o()V

    .line 291
    .line 292
    .line 293
    :cond_8
    iget-object v1, p1, Lmns;->b:Lmnz;

    .line 294
    .line 295
    check-cast v1, Lgmw;

    .line 296
    .line 297
    iget v2, v1, Lgmw;->b:I

    .line 298
    .line 299
    or-int/lit8 v2, v2, 0x8

    .line 300
    .line 301
    iput v2, v1, Lgmw;->b:I

    .line 302
    .line 303
    iput v0, v1, Lgmw;->f:I

    .line 304
    .line 305
    iput-object p1, p0, Lgmx;->c:Lmns;

    .line 306
    .line 307
    :goto_1
    :pswitch_3
    invoke-direct {p0}, Lgmx;->l()V

    .line 308
    .line 309
    .line 310
    return-void

    .line 311
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_3
        :pswitch_3
        :pswitch_3
    .end packed-switch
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

.method public final c()V
    .locals 5

    .line 1
    iget-object v0, p0, Lgmx;->c:Lmns;

    .line 2
    .line 3
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 4
    .line 5
    check-cast v1, Lgmw;

    .line 6
    .line 7
    iget-wide v1, v1, Lgmw;->g:J

    .line 8
    .line 9
    invoke-static {v1, v2}, Lgmx;->m(J)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 14
    .line 15
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Lmns;->o()V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 25
    .line 26
    check-cast v2, Lgmw;

    .line 27
    .line 28
    iget v3, v2, Lgmw;->b:I

    .line 29
    .line 30
    or-int/lit8 v3, v3, 0x20

    .line 31
    .line 32
    iput v3, v2, Lgmw;->b:I

    .line 33
    .line 34
    iput v1, v2, Lgmw;->h:I

    .line 35
    .line 36
    iput-object v0, p0, Lgmx;->c:Lmns;

    .line 37
    .line 38
    sget-object v0, Lgmx;->a:Llph;

    .line 39
    .line 40
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Llpe;

    .line 45
    .line 46
    const-string v1, "onGrpcExecutionComplete"

    .line 47
    .line 48
    const/16 v2, 0x72

    .line 49
    .line 50
    const-string v3, "com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger"

    .line 51
    .line 52
    const-string v4, "TriggerModelDownloadWestworldLogger.java"

    .line 53
    .line 54
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Llpe;

    .line 59
    .line 60
    iget-object p0, p0, Lgmx;->c:Lmns;

    .line 61
    .line 62
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 63
    .line 64
    check-cast p0, Lgmw;

    .line 65
    .line 66
    iget p0, p0, Lgmw;->h:I

    .line 67
    .line 68
    const-string v1, "onGrpcExecutionComplete(): GRPC complete: %s"

    .line 69
    .line 70
    invoke-interface {v0, v1, p0}, Llpe;->t(Ljava/lang/String;I)V

    .line 71
    .line 72
    .line 73
    return-void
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
.end method

.method public final d(Ljava/lang/String;I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lgmx;->c:Lmns;

    .line 2
    .line 3
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 4
    .line 5
    check-cast v1, Lgmw;

    .line 6
    .line 7
    iget-wide v1, v1, Lgmw;->e:J

    .line 8
    .line 9
    invoke-static {v1, v2}, Lgmx;->m(J)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 14
    .line 15
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Lmns;->o()V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 25
    .line 26
    move-object v3, v2

    .line 27
    check-cast v3, Lgmw;

    .line 28
    .line 29
    iget v4, v3, Lgmw;->b:I

    .line 30
    .line 31
    or-int/lit8 v4, v4, 0x8

    .line 32
    .line 33
    iput v4, v3, Lgmw;->b:I

    .line 34
    .line 35
    iput v1, v3, Lgmw;->f:I

    .line 36
    .line 37
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_1

    .line 42
    .line 43
    invoke-virtual {v0}, Lmns;->o()V

    .line 44
    .line 45
    .line 46
    :cond_1
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 47
    .line 48
    move-object v2, v1

    .line 49
    check-cast v2, Lgmw;

    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    iget v3, v2, Lgmw;->b:I

    .line 55
    .line 56
    or-int/lit16 v3, v3, 0x2000

    .line 57
    .line 58
    iput v3, v2, Lgmw;->b:I

    .line 59
    .line 60
    iput-object p1, v2, Lgmw;->o:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-nez v1, :cond_2

    .line 67
    .line 68
    invoke-virtual {v0}, Lmns;->o()V

    .line 69
    .line 70
    .line 71
    :cond_2
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 72
    .line 73
    check-cast v1, Lgmw;

    .line 74
    .line 75
    iget v2, v1, Lgmw;->b:I

    .line 76
    .line 77
    or-int/lit16 v2, v2, 0x4000

    .line 78
    .line 79
    iput v2, v1, Lgmw;->b:I

    .line 80
    .line 81
    iput p2, v1, Lgmw;->p:I

    .line 82
    .line 83
    iput-object v0, p0, Lgmx;->c:Lmns;

    .line 84
    .line 85
    sget-object v0, Lgmx;->a:Llph;

    .line 86
    .line 87
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    check-cast v0, Llpe;

    .line 92
    .line 93
    const-string v1, "onMatchingPackFound"

    .line 94
    .line 95
    const/16 v2, 0x52

    .line 96
    .line 97
    const-string v3, "com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger"

    .line 98
    .line 99
    const-string v4, "TriggerModelDownloadWestworldLogger.java"

    .line 100
    .line 101
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, Llpe;

    .line 106
    .line 107
    iget-object p0, p0, Lgmx;->c:Lmns;

    .line 108
    .line 109
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 110
    .line 111
    check-cast p0, Lgmw;

    .line 112
    .line 113
    iget p0, p0, Lgmw;->f:I

    .line 114
    .line 115
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    const-string v1, "onCheckMatchingPackFound(): LP match found: %s, locale: %s, version: %s"

    .line 124
    .line 125
    invoke-interface {v0, v1, p0, p1, p2}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    return-void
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

.method public final e()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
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
.end method

.method public final f(Lbjs;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lgmx;->c:Lmns;

    .line 2
    .line 3
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 4
    .line 5
    check-cast v1, Lgmw;

    .line 6
    .line 7
    iget-wide v1, v1, Lgmw;->i:J

    .line 8
    .line 9
    invoke-static {v1, v2}, Lgmx;->m(J)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 14
    .line 15
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Lmns;->o()V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 25
    .line 26
    check-cast v2, Lgmw;

    .line 27
    .line 28
    iget v3, v2, Lgmw;->b:I

    .line 29
    .line 30
    or-int/lit16 v3, v3, 0x80

    .line 31
    .line 32
    iput v3, v2, Lgmw;->b:I

    .line 33
    .line 34
    iput v1, v2, Lgmw;->j:I

    .line 35
    .line 36
    invoke-virtual {p1}, Lbjs;->ordinal()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    const/4 v1, 0x2

    .line 41
    if-eqz p1, :cond_5

    .line 42
    .line 43
    const/4 v2, 0x1

    .line 44
    const/4 v3, 0x3

    .line 45
    if-eq p1, v2, :cond_4

    .line 46
    .line 47
    const/4 v2, 0x4

    .line 48
    if-eq p1, v1, :cond_3

    .line 49
    .line 50
    if-eq p1, v3, :cond_2

    .line 51
    .line 52
    if-ne p1, v2, :cond_1

    .line 53
    .line 54
    const/4 v1, 0x6

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    new-instance p0, Ljava/lang/AssertionError;

    .line 57
    .line 58
    const-string p1, "Invalid enqueue status."

    .line 59
    .line 60
    invoke-direct {p0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :cond_2
    const/4 v1, 0x5

    .line 65
    goto :goto_0

    .line 66
    :cond_3
    move v1, v2

    .line 67
    goto :goto_0

    .line 68
    :cond_4
    move v1, v3

    .line 69
    :cond_5
    :goto_0
    iget-object p1, v0, Lmns;->b:Lmnz;

    .line 70
    .line 71
    invoke-virtual {p1}, Lmnz;->isMutable()Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-nez p1, :cond_6

    .line 76
    .line 77
    invoke-virtual {v0}, Lmns;->o()V

    .line 78
    .line 79
    .line 80
    :cond_6
    iget-object p1, v0, Lmns;->b:Lmnz;

    .line 81
    .line 82
    check-cast p1, Lgmw;

    .line 83
    .line 84
    add-int/lit8 v1, v1, -0x1

    .line 85
    .line 86
    iput v1, p1, Lgmw;->n:I

    .line 87
    .line 88
    iget v1, p1, Lgmw;->b:I

    .line 89
    .line 90
    or-int/lit16 v1, v1, 0x1000

    .line 91
    .line 92
    iput v1, p1, Lgmw;->b:I

    .line 93
    .line 94
    iput-object v0, p0, Lgmx;->c:Lmns;

    .line 95
    .line 96
    sget-object p1, Lgmx;->a:Llph;

    .line 97
    .line 98
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, Llpe;

    .line 103
    .line 104
    const-string v0, "onModelDownloadScheduled"

    .line 105
    .line 106
    const/16 v1, 0x89

    .line 107
    .line 108
    const-string v2, "com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger"

    .line 109
    .line 110
    const-string v3, "TriggerModelDownloadWestworldLogger.java"

    .line 111
    .line 112
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    check-cast p1, Llpe;

    .line 117
    .line 118
    iget-object p0, p0, Lgmx;->c:Lmns;

    .line 119
    .line 120
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 121
    .line 122
    check-cast p0, Lgmw;

    .line 123
    .line 124
    iget p0, p0, Lgmw;->j:I

    .line 125
    .line 126
    const-string v0, "onEndScheduleModelDonwload(): scheduled timestamp: %s"

    .line 127
    .line 128
    invoke-interface {p1, v0, p0}, Llpe;->t(Ljava/lang/String;I)V

    .line 129
    .line 130
    .line 131
    return-void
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

.method public final g()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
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
.end method

.method public final h()V
    .locals 5

    .line 1
    iget-object v0, p0, Lgmx;->c:Lmns;

    .line 2
    .line 3
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lj$/time/Instant;->toEpochMilli()J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 12
    .line 13
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-nez v3, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Lmns;->o()V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 23
    .line 24
    check-cast v3, Lgmw;

    .line 25
    .line 26
    sget-object v4, Lgmw;->a:Lgmw;

    .line 27
    .line 28
    iget v4, v3, Lgmw;->b:I

    .line 29
    .line 30
    or-int/lit8 v4, v4, 0x4

    .line 31
    .line 32
    iput v4, v3, Lgmw;->b:I

    .line 33
    .line 34
    iput-wide v1, v3, Lgmw;->e:J

    .line 35
    .line 36
    iput-object v0, p0, Lgmx;->c:Lmns;

    .line 37
    .line 38
    sget-object v0, Lgmx;->a:Llph;

    .line 39
    .line 40
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Llpe;

    .line 45
    .line 46
    const-string v1, "onStartCheckMatchingPack"

    .line 47
    .line 48
    const/16 v2, 0x44

    .line 49
    .line 50
    const-string v3, "com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger"

    .line 51
    .line 52
    const-string v4, "TriggerModelDownloadWestworldLogger.java"

    .line 53
    .line 54
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Llpe;

    .line 59
    .line 60
    iget-object p0, p0, Lgmx;->c:Lmns;

    .line 61
    .line 62
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 63
    .line 64
    check-cast p0, Lgmw;

    .line 65
    .line 66
    iget-wide v1, p0, Lgmw;->e:J

    .line 67
    .line 68
    const-string p0, "onStartCheckMatchingPack(): start timestamp: %s"

    .line 69
    .line 70
    invoke-interface {v0, p0, v1, v2}, Llpe;->u(Ljava/lang/String;J)V

    .line 71
    .line 72
    .line 73
    return-void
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
.end method

.method public final i()V
    .locals 5

    .line 1
    iget-object v0, p0, Lgmx;->c:Lmns;

    .line 2
    .line 3
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lj$/time/Instant;->toEpochMilli()J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 12
    .line 13
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-nez v3, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Lmns;->o()V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 23
    .line 24
    check-cast v3, Lgmw;

    .line 25
    .line 26
    sget-object v4, Lgmw;->a:Lgmw;

    .line 27
    .line 28
    iget v4, v3, Lgmw;->b:I

    .line 29
    .line 30
    or-int/lit8 v4, v4, 0x10

    .line 31
    .line 32
    iput v4, v3, Lgmw;->b:I

    .line 33
    .line 34
    iput-wide v1, v3, Lgmw;->g:J

    .line 35
    .line 36
    iput-object v0, p0, Lgmx;->c:Lmns;

    .line 37
    .line 38
    sget-object v0, Lgmx;->a:Llph;

    .line 39
    .line 40
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Llpe;

    .line 45
    .line 46
    const-string v1, "onStartGrpcExecution"

    .line 47
    .line 48
    const/16 v2, 0x67

    .line 49
    .line 50
    const-string v3, "com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger"

    .line 51
    .line 52
    const-string v4, "TriggerModelDownloadWestworldLogger.java"

    .line 53
    .line 54
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Llpe;

    .line 59
    .line 60
    iget-object p0, p0, Lgmx;->c:Lmns;

    .line 61
    .line 62
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 63
    .line 64
    check-cast p0, Lgmw;

    .line 65
    .line 66
    iget-wide v1, p0, Lgmw;->g:J

    .line 67
    .line 68
    const-string p0, "onStartGrpcExecution(): start GRPC: %s"

    .line 69
    .line 70
    invoke-interface {v0, p0, v1, v2}, Llpe;->u(Ljava/lang/String;J)V

    .line 71
    .line 72
    .line 73
    return-void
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
.end method

.method public final j()V
    .locals 5

    .line 1
    iget-object v0, p0, Lgmx;->c:Lmns;

    .line 2
    .line 3
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lj$/time/Instant;->toEpochMilli()J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 12
    .line 13
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-nez v3, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Lmns;->o()V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 23
    .line 24
    check-cast v3, Lgmw;

    .line 25
    .line 26
    sget-object v4, Lgmw;->a:Lgmw;

    .line 27
    .line 28
    iget v4, v3, Lgmw;->b:I

    .line 29
    .line 30
    or-int/lit8 v4, v4, 0x40

    .line 31
    .line 32
    iput v4, v3, Lgmw;->b:I

    .line 33
    .line 34
    iput-wide v1, v3, Lgmw;->i:J

    .line 35
    .line 36
    iput-object v0, p0, Lgmx;->c:Lmns;

    .line 37
    .line 38
    sget-object v0, Lgmx;->a:Llph;

    .line 39
    .line 40
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Llpe;

    .line 45
    .line 46
    const-string v1, "onStartScheduleModelDonwload"

    .line 47
    .line 48
    const/16 v2, 0x7c

    .line 49
    .line 50
    const-string v3, "com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger"

    .line 51
    .line 52
    const-string v4, "TriggerModelDownloadWestworldLogger.java"

    .line 53
    .line 54
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Llpe;

    .line 59
    .line 60
    iget-object p0, p0, Lgmx;->c:Lmns;

    .line 61
    .line 62
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 63
    .line 64
    check-cast p0, Lgmw;

    .line 65
    .line 66
    iget-wide v1, p0, Lgmw;->i:J

    .line 67
    .line 68
    const-string p0, "onStartScheduleModelDonwload(): start schedule timestamp: %s"

    .line 69
    .line 70
    invoke-interface {v0, p0, v1, v2}, Llpe;->u(Ljava/lang/String;J)V

    .line 71
    .line 72
    .line 73
    return-void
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
.end method

.method public final k(Ljava/lang/String;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lgmx;->d:Lfqf;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lfqf;->c(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq v1, v0, :cond_0

    .line 9
    .line 10
    const-string p1, "UNKNOWN"

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lgmw;->a:Lgmw;

    .line 13
    .line 14
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v2}, Lj$/time/Instant;->toEpochMilli()J

    .line 23
    .line 24
    .line 25
    move-result-wide v2

    .line 26
    iget-object v4, v0, Lmns;->b:Lmnz;

    .line 27
    .line 28
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-nez v4, :cond_1

    .line 33
    .line 34
    invoke-virtual {v0}, Lmns;->o()V

    .line 35
    .line 36
    .line 37
    :cond_1
    iget-object v4, v0, Lmns;->b:Lmnz;

    .line 38
    .line 39
    move-object v5, v4

    .line 40
    check-cast v5, Lgmw;

    .line 41
    .line 42
    iget v6, v5, Lgmw;->b:I

    .line 43
    .line 44
    or-int/2addr v1, v6

    .line 45
    iput v1, v5, Lgmw;->b:I

    .line 46
    .line 47
    iput-wide v2, v5, Lgmw;->c:J

    .line 48
    .line 49
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-nez v1, :cond_2

    .line 54
    .line 55
    invoke-virtual {v0}, Lmns;->o()V

    .line 56
    .line 57
    .line 58
    :cond_2
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 59
    .line 60
    check-cast v1, Lgmw;

    .line 61
    .line 62
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    iget v2, v1, Lgmw;->b:I

    .line 66
    .line 67
    or-int/lit16 v2, v2, 0x100

    .line 68
    .line 69
    iput v2, v1, Lgmw;->b:I

    .line 70
    .line 71
    iput-object p1, v1, Lgmw;->k:Ljava/lang/String;

    .line 72
    .line 73
    iput-object v0, p0, Lgmx;->c:Lmns;

    .line 74
    .line 75
    sget-object p1, Lgmx;->a:Llph;

    .line 76
    .line 77
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Llpe;

    .line 82
    .line 83
    const-string v0, "onStartTriggerModelDownload"

    .line 84
    .line 85
    const/16 v1, 0x39

    .line 86
    .line 87
    const-string v2, "com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger"

    .line 88
    .line 89
    const-string v3, "TriggerModelDownloadWestworldLogger.java"

    .line 90
    .line 91
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    check-cast p1, Llpe;

    .line 96
    .line 97
    iget-object p0, p0, Lgmx;->c:Lmns;

    .line 98
    .line 99
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 100
    .line 101
    check-cast p0, Lgmw;

    .line 102
    .line 103
    iget-wide v0, p0, Lgmw;->c:J

    .line 104
    .line 105
    const-string p0, "onStartTriggerModelDownload(): start timestamp: %s"

    .line 106
    .line 107
    invoke-interface {p1, p0, v0, v1}, Llpe;->u(Ljava/lang/String;J)V

    .line 108
    .line 109
    .line 110
    return-void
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
