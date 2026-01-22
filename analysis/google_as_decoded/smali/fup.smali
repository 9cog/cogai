.class public final Lfup;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field private a:Z

.field private b:Z

.field private c:Z

.field private d:F

.field private e:F

.field private f:I

.field private g:I

.field private h:Z

.field private i:Z

.field private j:I

.field private k:I

.field private l:Z

.field private m:Z

.field private n:Z

.field private o:I

.field private p:Ljava/lang/String;

.field private q:Ljava/lang/String;

.field private r:J

.field private s:J

.field private t:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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


# virtual methods
.method public final a()Lfuq;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lfup;->t:I

    .line 4
    .line 5
    const v2, 0x1ffff

    .line 6
    .line 7
    .line 8
    if-ne v1, v2, :cond_1

    .line 9
    .line 10
    iget-object v1, v0, Lfup;->p:Ljava/lang/String;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    iget-object v2, v0, Lfup;->q:Ljava/lang/String;

    .line 15
    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance v25, Lfuq;

    .line 20
    .line 21
    move-object/from16 v3, v25

    .line 22
    .line 23
    iget-boolean v4, v0, Lfup;->a:Z

    .line 24
    .line 25
    iget-boolean v5, v0, Lfup;->b:Z

    .line 26
    .line 27
    iget-boolean v6, v0, Lfup;->c:Z

    .line 28
    .line 29
    iget v7, v0, Lfup;->d:F

    .line 30
    .line 31
    iget v8, v0, Lfup;->e:F

    .line 32
    .line 33
    iget v9, v0, Lfup;->f:I

    .line 34
    .line 35
    iget v10, v0, Lfup;->g:I

    .line 36
    .line 37
    iget-boolean v11, v0, Lfup;->h:Z

    .line 38
    .line 39
    iget-boolean v12, v0, Lfup;->i:Z

    .line 40
    .line 41
    iget v13, v0, Lfup;->j:I

    .line 42
    .line 43
    iget v14, v0, Lfup;->k:I

    .line 44
    .line 45
    iget-boolean v15, v0, Lfup;->l:Z

    .line 46
    .line 47
    move-object/from16 v26, v3

    .line 48
    .line 49
    iget-boolean v3, v0, Lfup;->m:Z

    .line 50
    .line 51
    move/from16 v16, v3

    .line 52
    .line 53
    iget-boolean v3, v0, Lfup;->n:Z

    .line 54
    .line 55
    move/from16 v17, v3

    .line 56
    .line 57
    iget v3, v0, Lfup;->o:I

    .line 58
    .line 59
    move/from16 v18, v3

    .line 60
    .line 61
    move/from16 v27, v4

    .line 62
    .line 63
    iget-wide v3, v0, Lfup;->r:J

    .line 64
    .line 65
    move-wide/from16 v21, v3

    .line 66
    .line 67
    iget-wide v3, v0, Lfup;->s:J

    .line 68
    .line 69
    move-wide/from16 v23, v3

    .line 70
    .line 71
    move-object/from16 v19, v1

    .line 72
    .line 73
    move-object/from16 v20, v2

    .line 74
    .line 75
    move-object/from16 v3, v26

    .line 76
    .line 77
    move/from16 v4, v27

    .line 78
    .line 79
    invoke-direct/range {v3 .. v24}, Lfuq;-><init>(ZZZFFIIZZIIZZZILjava/lang/String;Ljava/lang/String;JJ)V

    .line 80
    .line 81
    .line 82
    return-object v25

    .line 83
    :cond_1
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 86
    .line 87
    .line 88
    iget v2, v0, Lfup;->t:I

    .line 89
    .line 90
    and-int/lit8 v2, v2, 0x1

    .line 91
    .line 92
    if-nez v2, :cond_2

    .line 93
    .line 94
    const-string v2, " assistEnabled"

    .line 95
    .line 96
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    :cond_2
    iget v2, v0, Lfup;->t:I

    .line 100
    .line 101
    and-int/lit8 v2, v2, 0x2

    .line 102
    .line 103
    if-nez v2, :cond_3

    .line 104
    .line 105
    const-string v2, " superpacksDownloadEnabled"

    .line 106
    .line 107
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    :cond_3
    iget v2, v0, Lfup;->t:I

    .line 111
    .line 112
    and-int/lit8 v2, v2, 0x4

    .line 113
    .line 114
    if-nez v2, :cond_4

    .line 115
    .line 116
    const-string v2, " ocrFilterEnabled"

    .line 117
    .line 118
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    :cond_4
    iget v2, v0, Lfup;->t:I

    .line 122
    .line 123
    and-int/lit8 v2, v2, 0x8

    .line 124
    .line 125
    if-nez v2, :cond_5

    .line 126
    .line 127
    const-string v2, " ocrMaxAspectRatio"

    .line 128
    .line 129
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    :cond_5
    iget v2, v0, Lfup;->t:I

    .line 133
    .line 134
    and-int/lit8 v2, v2, 0x10

    .line 135
    .line 136
    if-nez v2, :cond_6

    .line 137
    .line 138
    const-string v2, " ocrChipsMaxAspectRatio"

    .line 139
    .line 140
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    :cond_6
    iget v2, v0, Lfup;->t:I

    .line 144
    .line 145
    and-int/lit8 v2, v2, 0x20

    .line 146
    .line 147
    if-nez v2, :cond_7

    .line 148
    .line 149
    const-string v2, " ocrMinHeightFilter"

    .line 150
    .line 151
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    :cond_7
    iget v2, v0, Lfup;->t:I

    .line 155
    .line 156
    and-int/lit8 v2, v2, 0x40

    .line 157
    .line 158
    if-nez v2, :cond_8

    .line 159
    .line 160
    const-string v2, " ocrMinDownscaleRes"

    .line 161
    .line 162
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    :cond_8
    iget v2, v0, Lfup;->t:I

    .line 166
    .line 167
    and-int/lit16 v2, v2, 0x80

    .line 168
    .line 169
    if-nez v2, :cond_9

    .line 170
    .line 171
    const-string v2, " gleamsDarkLaunchEnabled"

    .line 172
    .line 173
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    :cond_9
    iget v2, v0, Lfup;->t:I

    .line 177
    .line 178
    and-int/lit16 v2, v2, 0x100

    .line 179
    .line 180
    if-nez v2, :cond_a

    .line 181
    .line 182
    const-string v2, " gleamsEnabled"

    .line 183
    .line 184
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    :cond_a
    iget v2, v0, Lfup;->t:I

    .line 188
    .line 189
    and-int/lit16 v2, v2, 0x200

    .line 190
    .line 191
    if-nez v2, :cond_b

    .line 192
    .line 193
    const-string v2, " maxGleamsOnScreen"

    .line 194
    .line 195
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    :cond_b
    iget v2, v0, Lfup;->t:I

    .line 199
    .line 200
    and-int/lit16 v2, v2, 0x400

    .line 201
    .line 202
    if-nez v2, :cond_c

    .line 203
    .line 204
    const-string v2, " assistTimeoutMs"

    .line 205
    .line 206
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    :cond_c
    iget v2, v0, Lfup;->t:I

    .line 210
    .line 211
    and-int/lit16 v2, v2, 0x800

    .line 212
    .line 213
    if-nez v2, :cond_d

    .line 214
    .line 215
    const-string v2, " gleamsEnforceDailyLimit"

    .line 216
    .line 217
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    .line 220
    :cond_d
    iget v2, v0, Lfup;->t:I

    .line 221
    .line 222
    and-int/lit16 v2, v2, 0x1000

    .line 223
    .line 224
    if-nez v2, :cond_e

    .line 225
    .line 226
    const-string v2, " shouldCeaseGleams"

    .line 227
    .line 228
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    :cond_e
    iget v2, v0, Lfup;->t:I

    .line 232
    .line 233
    and-int/lit16 v2, v2, 0x2000

    .line 234
    .line 235
    if-nez v2, :cond_f

    .line 236
    .line 237
    const-string v2, " gleamsCeased"

    .line 238
    .line 239
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    :cond_f
    iget v2, v0, Lfup;->t:I

    .line 243
    .line 244
    and-int/lit16 v2, v2, 0x4000

    .line 245
    .line 246
    if-nez v2, :cond_10

    .line 247
    .line 248
    const-string v2, " gleamsUi"

    .line 249
    .line 250
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    :cond_10
    iget-object v2, v0, Lfup;->p:Ljava/lang/String;

    .line 254
    .line 255
    if-nez v2, :cond_11

    .line 256
    .line 257
    const-string v2, " templateTableUrl"

    .line 258
    .line 259
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    :cond_11
    iget-object v2, v0, Lfup;->q:Ljava/lang/String;

    .line 263
    .line 264
    if-nez v2, :cond_12

    .line 265
    .line 266
    const-string v2, " webrefModelUrl"

    .line 267
    .line 268
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    :cond_12
    iget v2, v0, Lfup;->t:I

    .line 272
    .line 273
    const v3, 0x8000

    .line 274
    .line 275
    .line 276
    and-int/2addr v2, v3

    .line 277
    if-nez v2, :cond_13

    .line 278
    .line 279
    const-string v2, " templateTableVersion"

    .line 280
    .line 281
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 282
    .line 283
    .line 284
    :cond_13
    iget v0, v0, Lfup;->t:I

    .line 285
    .line 286
    const/high16 v2, 0x10000

    .line 287
    .line 288
    and-int/2addr v0, v2

    .line 289
    if-nez v0, :cond_14

    .line 290
    .line 291
    const-string v0, " webrefModelVersion"

    .line 292
    .line 293
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    :cond_14
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 297
    .line 298
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v1

    .line 302
    const-string v2, "Missing required properties:"

    .line 303
    .line 304
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v1

    .line 308
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    throw v0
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

.method public final b(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lfup;->a:Z

    .line 2
    .line 3
    iget p1, p0, Lfup;->t:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    iput p1, p0, Lfup;->t:I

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

.method public final c(I)V
    .locals 0

    .line 1
    iput p1, p0, Lfup;->k:I

    .line 2
    .line 3
    iget p1, p0, Lfup;->t:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x400

    .line 6
    .line 7
    iput p1, p0, Lfup;->t:I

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

.method public final d(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lfup;->n:Z

    .line 2
    .line 3
    iget p1, p0, Lfup;->t:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x2000

    .line 6
    .line 7
    iput p1, p0, Lfup;->t:I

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

.method public final e(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lfup;->h:Z

    .line 2
    .line 3
    iget p1, p0, Lfup;->t:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x80

    .line 6
    .line 7
    iput p1, p0, Lfup;->t:I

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

.method public final f(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lfup;->i:Z

    .line 2
    .line 3
    iget p1, p0, Lfup;->t:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x100

    .line 6
    .line 7
    iput p1, p0, Lfup;->t:I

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

.method public final g(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lfup;->l:Z

    .line 2
    .line 3
    iget p1, p0, Lfup;->t:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x800

    .line 6
    .line 7
    iput p1, p0, Lfup;->t:I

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

.method public final h(I)V
    .locals 0

    .line 1
    iput p1, p0, Lfup;->o:I

    .line 2
    .line 3
    iget p1, p0, Lfup;->t:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x4000

    .line 6
    .line 7
    iput p1, p0, Lfup;->t:I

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

.method public final i(I)V
    .locals 0

    .line 1
    iput p1, p0, Lfup;->j:I

    .line 2
    .line 3
    iget p1, p0, Lfup;->t:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x200

    .line 6
    .line 7
    iput p1, p0, Lfup;->t:I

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

.method public final j(F)V
    .locals 0

    .line 1
    iput p1, p0, Lfup;->e:F

    .line 2
    .line 3
    iget p1, p0, Lfup;->t:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x10

    .line 6
    .line 7
    iput p1, p0, Lfup;->t:I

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

.method public final k(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lfup;->c:Z

    .line 2
    .line 3
    iget p1, p0, Lfup;->t:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x4

    .line 6
    .line 7
    iput p1, p0, Lfup;->t:I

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

.method public final l(F)V
    .locals 0

    .line 1
    iput p1, p0, Lfup;->d:F

    .line 2
    .line 3
    iget p1, p0, Lfup;->t:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x8

    .line 6
    .line 7
    iput p1, p0, Lfup;->t:I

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

.method public final m(I)V
    .locals 0

    .line 1
    iput p1, p0, Lfup;->g:I

    .line 2
    .line 3
    iget p1, p0, Lfup;->t:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x40

    .line 6
    .line 7
    iput p1, p0, Lfup;->t:I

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

.method public final n(I)V
    .locals 0

    .line 1
    iput p1, p0, Lfup;->f:I

    .line 2
    .line 3
    iget p1, p0, Lfup;->t:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x20

    .line 6
    .line 7
    iput p1, p0, Lfup;->t:I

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

.method public final o(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lfup;->m:Z

    .line 2
    .line 3
    iget p1, p0, Lfup;->t:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x1000

    .line 6
    .line 7
    iput p1, p0, Lfup;->t:I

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

.method public final p(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lfup;->b:Z

    .line 2
    .line 3
    iget p1, p0, Lfup;->t:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x2

    .line 6
    .line 7
    iput p1, p0, Lfup;->t:I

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

.method public final q(Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lfup;->p:Ljava/lang/String;

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 7
    .line 8
    const-string p1, "Null templateTableUrl"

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

.method public final r(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lfup;->r:J

    .line 2
    .line 3
    iget p1, p0, Lfup;->t:I

    .line 4
    .line 5
    const p2, 0x8000

    .line 6
    .line 7
    .line 8
    or-int/2addr p1, p2

    .line 9
    iput p1, p0, Lfup;->t:I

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

.method public final s(Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lfup;->q:Ljava/lang/String;

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 7
    .line 8
    const-string p1, "Null webrefModelUrl"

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

.method public final t(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lfup;->s:J

    .line 2
    .line 3
    iget p1, p0, Lfup;->t:I

    .line 4
    .line 5
    const/high16 p2, 0x10000

    .line 6
    .line 7
    or-int/2addr p1, p2

    .line 8
    iput p1, p0, Lfup;->t:I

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
