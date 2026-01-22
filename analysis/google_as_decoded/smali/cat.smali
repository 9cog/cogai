.class public final Lcat;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Ljava/util/Map;

.field public b:J

.field public c:I

.field public d:Lboq;

.field public e:Ljava/lang/String;

.field public f:Ljava/lang/String;

.field public g:Lcah;

.field public h:Lboa;

.field public i:Lcai;

.field public j:Lcan;

.field public k:B

.field private l:I

.field private m:Lcau;

.field private n:J

.field private o:J

.field private p:Llgy;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcat;->a:Ljava/util/Map;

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
.end method


# virtual methods
.method public final a()Lcav;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcat;->a:Ljava/util/Map;

    .line 4
    .line 5
    invoke-static {v1}, Llgy;->h(Ljava/util/Map;)Llgy;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iput-object v1, v0, Lcat;->p:Llgy;

    .line 10
    .line 11
    iget-byte v2, v0, Lcat;->k:B

    .line 12
    .line 13
    const/16 v3, 0x1f

    .line 14
    .line 15
    const/16 v20, 0x1

    .line 16
    .line 17
    if-ne v2, v3, :cond_8

    .line 18
    .line 19
    iget-object v7, v0, Lcat;->d:Lboq;

    .line 20
    .line 21
    if-eqz v7, :cond_8

    .line 22
    .line 23
    iget-object v8, v0, Lcat;->e:Ljava/lang/String;

    .line 24
    .line 25
    if-eqz v8, :cond_8

    .line 26
    .line 27
    iget-object v9, v0, Lcat;->f:Ljava/lang/String;

    .line 28
    .line 29
    if-eqz v9, :cond_8

    .line 30
    .line 31
    iget-object v10, v0, Lcat;->g:Lcah;

    .line 32
    .line 33
    if-eqz v10, :cond_8

    .line 34
    .line 35
    iget-object v11, v0, Lcat;->m:Lcau;

    .line 36
    .line 37
    if-eqz v11, :cond_8

    .line 38
    .line 39
    if-eqz v1, :cond_8

    .line 40
    .line 41
    iget-object v14, v0, Lcat;->i:Lcai;

    .line 42
    .line 43
    if-nez v14, :cond_0

    .line 44
    .line 45
    goto/16 :goto_7

    .line 46
    .line 47
    :cond_0
    new-instance v15, Lcav;

    .line 48
    .line 49
    move-object v2, v15

    .line 50
    iget-wide v3, v0, Lcat;->b:J

    .line 51
    .line 52
    iget v5, v0, Lcat;->c:I

    .line 53
    .line 54
    iget v6, v0, Lcat;->l:I

    .line 55
    .line 56
    iget-wide v12, v0, Lcat;->n:J

    .line 57
    .line 58
    move-object/from16 v16, v14

    .line 59
    .line 60
    move-object/from16 v17, v15

    .line 61
    .line 62
    iget-wide v14, v0, Lcat;->o:J

    .line 63
    .line 64
    move-object/from16 v18, v16

    .line 65
    .line 66
    move-object/from16 v21, v17

    .line 67
    .line 68
    move-object/from16 v22, v2

    .line 69
    .line 70
    iget-object v2, v0, Lcat;->h:Lboa;

    .line 71
    .line 72
    move-object/from16 v16, v2

    .line 73
    .line 74
    iget-object v0, v0, Lcat;->j:Lcan;

    .line 75
    .line 76
    move-object/from16 v19, v0

    .line 77
    .line 78
    move-object/from16 v17, v1

    .line 79
    .line 80
    move-object/from16 v2, v22

    .line 81
    .line 82
    invoke-direct/range {v2 .. v19}, Lcav;-><init>(JIILboq;Ljava/lang/String;Ljava/lang/String;Lcah;Lcau;JJLboa;Llgy;Lcai;Lcan;)V

    .line 83
    .line 84
    .line 85
    move-object/from16 v0, v21

    .line 86
    .line 87
    iget-wide v1, v0, Lcav;->a:J

    .line 88
    .line 89
    const-wide/16 v3, 0x0

    .line 90
    .line 91
    cmp-long v1, v1, v3

    .line 92
    .line 93
    const/4 v2, 0x0

    .line 94
    if-ltz v1, :cond_1

    .line 95
    .line 96
    move/from16 v1, v20

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_1
    move v1, v2

    .line 100
    :goto_0
    invoke-static {v1}, Lhgz;->am(Z)V

    .line 101
    .line 102
    .line 103
    iget-wide v5, v0, Lcav;->f:J

    .line 104
    .line 105
    iget-object v1, v0, Lcav;->e:Lcau;

    .line 106
    .line 107
    sget-object v7, Lcau;->a:Lcau;

    .line 108
    .line 109
    if-eq v1, v7, :cond_2

    .line 110
    .line 111
    move v1, v2

    .line 112
    goto :goto_1

    .line 113
    :cond_2
    move/from16 v1, v20

    .line 114
    .line 115
    :goto_1
    cmp-long v3, v5, v3

    .line 116
    .line 117
    if-lez v3, :cond_3

    .line 118
    .line 119
    move v3, v2

    .line 120
    goto :goto_2

    .line 121
    :cond_3
    move/from16 v3, v20

    .line 122
    .line 123
    :goto_2
    if-ne v3, v1, :cond_4

    .line 124
    .line 125
    move/from16 v1, v20

    .line 126
    .line 127
    goto :goto_3

    .line 128
    :cond_4
    move v1, v2

    .line 129
    :goto_3
    invoke-static {v1}, Lhgz;->am(Z)V

    .line 130
    .line 131
    .line 132
    iget-object v1, v0, Lcav;->h:Lboa;

    .line 133
    .line 134
    iget-object v3, v0, Lcav;->e:Lcau;

    .line 135
    .line 136
    sget-object v4, Lcau;->b:Lcau;

    .line 137
    .line 138
    if-eq v3, v4, :cond_5

    .line 139
    .line 140
    move v3, v2

    .line 141
    goto :goto_4

    .line 142
    :cond_5
    move/from16 v3, v20

    .line 143
    .line 144
    :goto_4
    if-nez v1, :cond_6

    .line 145
    .line 146
    move v1, v2

    .line 147
    goto :goto_5

    .line 148
    :cond_6
    move/from16 v1, v20

    .line 149
    .line 150
    :goto_5
    if-ne v1, v3, :cond_7

    .line 151
    .line 152
    goto :goto_6

    .line 153
    :cond_7
    move/from16 v20, v2

    .line 154
    .line 155
    :goto_6
    invoke-static/range {v20 .. v20}, Lhgz;->am(Z)V

    .line 156
    .line 157
    .line 158
    return-object v0

    .line 159
    :cond_8
    :goto_7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 160
    .line 161
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 162
    .line 163
    .line 164
    iget-byte v2, v0, Lcat;->k:B

    .line 165
    .line 166
    and-int/lit8 v2, v2, 0x1

    .line 167
    .line 168
    if-nez v2, :cond_9

    .line 169
    .line 170
    const-string v2, " requestTimeMs"

    .line 171
    .line 172
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    :cond_9
    iget-byte v2, v0, Lcat;->k:B

    .line 176
    .line 177
    and-int/lit8 v2, v2, 0x2

    .line 178
    .line 179
    if-nez v2, :cond_a

    .line 180
    .line 181
    const-string v2, " modelVersion"

    .line 182
    .line 183
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    :cond_a
    iget-byte v2, v0, Lcat;->k:B

    .line 187
    .line 188
    and-int/lit8 v2, v2, 0x4

    .line 189
    .line 190
    if-nez v2, :cond_b

    .line 191
    .line 192
    const-string v2, " tcVersion"

    .line 193
    .line 194
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    :cond_b
    iget-object v2, v0, Lcat;->d:Lboq;

    .line 198
    .line 199
    if-nez v2, :cond_c

    .line 200
    .line 201
    const-string v2, " targetSlot"

    .line 202
    .line 203
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    :cond_c
    iget-object v2, v0, Lcat;->e:Ljava/lang/String;

    .line 207
    .line 208
    if-nez v2, :cond_d

    .line 209
    .line 210
    const-string v2, " deviceLocale"

    .line 211
    .line 212
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    :cond_d
    iget-object v2, v0, Lcat;->f:Ljava/lang/String;

    .line 216
    .line 217
    if-nez v2, :cond_e

    .line 218
    .line 219
    const-string v2, " languageTags"

    .line 220
    .line 221
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    :cond_e
    iget-object v2, v0, Lcat;->g:Lcah;

    .line 225
    .line 226
    if-nez v2, :cond_f

    .line 227
    .line 228
    const-string v2, " allCandidateEvaluations"

    .line 229
    .line 230
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    :cond_f
    iget-object v2, v0, Lcat;->m:Lcau;

    .line 234
    .line 235
    if-nez v2, :cond_10

    .line 236
    .line 237
    const-string v2, " userAction"

    .line 238
    .line 239
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    :cond_10
    iget-byte v2, v0, Lcat;->k:B

    .line 243
    .line 244
    and-int/lit8 v2, v2, 0x8

    .line 245
    .line 246
    if-nez v2, :cond_11

    .line 247
    .line 248
    const-string v2, " userActionTimeMs"

    .line 249
    .line 250
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    :cond_11
    iget-byte v2, v0, Lcat;->k:B

    .line 254
    .line 255
    and-int/lit8 v2, v2, 0x10

    .line 256
    .line 257
    if-nez v2, :cond_12

    .line 258
    .line 259
    const-string v2, " processingDurationMs"

    .line 260
    .line 261
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    :cond_12
    iget-object v2, v0, Lcat;->p:Llgy;

    .line 265
    .line 266
    if-nez v2, :cond_13

    .line 267
    .line 268
    const-string v2, " candidateIdToUserActionMap"

    .line 269
    .line 270
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    :cond_13
    iget-object v0, v0, Lcat;->i:Lcai;

    .line 274
    .line 275
    if-nez v0, :cond_14

    .line 276
    .line 277
    const-string v0, " modelStatus"

    .line 278
    .line 279
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    :cond_14
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 283
    .line 284
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v1

    .line 288
    const-string v2, "Missing required properties:"

    .line 289
    .line 290
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    throw v0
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

.method public final b()Llhz;
    .locals 1

    .line 1
    iget-object p0, p0, Lcat;->g:Lcah;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {p0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :goto_0
    new-instance v0, Lcas;

    .line 15
    .line 16
    invoke-direct {v0}, Lcas;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    sget-object v0, Llmi;->a:Llmi;

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Llhz;

    .line 30
    .line 31
    return-object p0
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

.method public final c(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcat;->o:J

    .line 2
    .line 3
    iget-byte p1, p0, Lcat;->k:B

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x10

    .line 6
    .line 7
    int-to-byte p1, p1

    .line 8
    iput-byte p1, p0, Lcat;->k:B

    .line 9
    .line 10
    return-void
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

.method public final d(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcat;->l:I

    .line 2
    .line 3
    iget-byte p1, p0, Lcat;->k:B

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x4

    .line 6
    .line 7
    int-to-byte p1, p1

    .line 8
    iput-byte p1, p0, Lcat;->k:B

    .line 9
    .line 10
    return-void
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

.method public final e(Lcau;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lcat;->m:Lcau;

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 7
    .line 8
    const-string p1, "Null userAction"

    .line 9
    .line 10
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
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

.method public final f(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcat;->n:J

    .line 2
    .line 3
    iget-byte p1, p0, Lcat;->k:B

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x8

    .line 6
    .line 7
    int-to-byte p1, p1

    .line 8
    iput-byte p1, p0, Lcat;->k:B

    .line 9
    .line 10
    return-void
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
