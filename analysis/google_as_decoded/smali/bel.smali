.class public final Lbel;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbfi;


# instance fields
.field private a:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lbel;->a:I

    .line 5
    .line 6
    return-void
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
.method public final bridge synthetic a(Lbfl;F)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual/range {p1 .. p1}, Lbfl;->p()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x1

    .line 13
    if-eq v2, v3, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual/range {p1 .. p1}, Lbfl;->g()V

    .line 17
    .line 18
    .line 19
    :goto_0
    invoke-virtual/range {p1 .. p1}, Lbfl;->n()Z

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-eqz v4, :cond_1

    .line 24
    .line 25
    invoke-virtual/range {p1 .. p1}, Lbfl;->a()D

    .line 26
    .line 27
    .line 28
    move-result-wide v4

    .line 29
    double-to-float v4, v4

    .line 30
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    const/4 v5, 0x3

    .line 43
    const/4 v6, 0x4

    .line 44
    const/4 v7, 0x2

    .line 45
    const/4 v8, 0x0

    .line 46
    if-ne v4, v6, :cond_2

    .line 47
    .line 48
    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    check-cast v4, Ljava/lang/Float;

    .line 53
    .line 54
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    const/high16 v9, 0x3f800000    # 1.0f

    .line 59
    .line 60
    cmpl-float v4, v4, v9

    .line 61
    .line 62
    if-nez v4, :cond_2

    .line 63
    .line 64
    const/4 v4, 0x0

    .line 65
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-interface {v1, v8, v4}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    check-cast v4, Ljava/lang/Float;

    .line 84
    .line 85
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    check-cast v4, Ljava/lang/Float;

    .line 93
    .line 94
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    check-cast v4, Ljava/lang/Float;

    .line 102
    .line 103
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    iput v7, v0, Lbel;->a:I

    .line 107
    .line 108
    :cond_2
    if-ne v2, v3, :cond_3

    .line 109
    .line 110
    invoke-virtual/range {p1 .. p1}, Lbfl;->i()V

    .line 111
    .line 112
    .line 113
    :cond_3
    iget v2, v0, Lbel;->a:I

    .line 114
    .line 115
    const/4 v4, -0x1

    .line 116
    if-ne v2, v4, :cond_4

    .line 117
    .line 118
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    div-int/2addr v2, v6

    .line 123
    iput v2, v0, Lbel;->a:I

    .line 124
    .line 125
    :cond_4
    new-array v4, v2, [F

    .line 126
    .line 127
    new-array v2, v2, [I

    .line 128
    .line 129
    move v9, v8

    .line 130
    move v10, v9

    .line 131
    move v11, v10

    .line 132
    :goto_1
    iget v12, v0, Lbel;->a:I

    .line 133
    .line 134
    mul-int/2addr v12, v6

    .line 135
    if-ge v9, v12, :cond_a

    .line 136
    .line 137
    div-int/lit8 v12, v9, 0x4

    .line 138
    .line 139
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v13

    .line 143
    check-cast v13, Ljava/lang/Float;

    .line 144
    .line 145
    invoke-virtual {v13}, Ljava/lang/Float;->floatValue()F

    .line 146
    .line 147
    .line 148
    move-result v13

    .line 149
    float-to-double v13, v13

    .line 150
    rem-int/lit8 v15, v9, 0x4

    .line 151
    .line 152
    if-eqz v15, :cond_8

    .line 153
    .line 154
    const-wide v16, 0x406fe00000000000L    # 255.0

    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    if-eq v15, v3, :cond_7

    .line 160
    .line 161
    if-eq v15, v7, :cond_6

    .line 162
    .line 163
    if-eq v15, v5, :cond_5

    .line 164
    .line 165
    goto :goto_2

    .line 166
    :cond_5
    mul-double v13, v13, v16

    .line 167
    .line 168
    double-to-int v13, v13

    .line 169
    const/16 v14, 0xff

    .line 170
    .line 171
    invoke-static {v14, v10, v11, v13}, Landroid/graphics/Color;->argb(IIII)I

    .line 172
    .line 173
    .line 174
    move-result v13

    .line 175
    aput v13, v2, v12

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_6
    mul-double v13, v13, v16

    .line 179
    .line 180
    double-to-int v11, v13

    .line 181
    goto :goto_2

    .line 182
    :cond_7
    mul-double v13, v13, v16

    .line 183
    .line 184
    double-to-int v10, v13

    .line 185
    goto :goto_2

    .line 186
    :cond_8
    double-to-float v13, v13

    .line 187
    if-lez v12, :cond_9

    .line 188
    .line 189
    add-int/lit8 v14, v12, -0x1

    .line 190
    .line 191
    aget v14, v4, v14

    .line 192
    .line 193
    cmpl-float v14, v14, v13

    .line 194
    .line 195
    if-ltz v14, :cond_9

    .line 196
    .line 197
    const v14, 0x3c23d70a    # 0.01f

    .line 198
    .line 199
    .line 200
    add-float/2addr v13, v14

    .line 201
    aput v13, v4, v12

    .line 202
    .line 203
    goto :goto_2

    .line 204
    :cond_9
    aput v13, v4, v12

    .line 205
    .line 206
    :goto_2
    add-int/lit8 v9, v9, 0x1

    .line 207
    .line 208
    goto :goto_1

    .line 209
    :cond_a
    new-instance v0, Labs;

    .line 210
    .line 211
    invoke-direct {v0, v4, v2}, Labs;-><init>([F[I)V

    .line 212
    .line 213
    .line 214
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 215
    .line 216
    .line 217
    move-result v2

    .line 218
    if-gt v2, v12, :cond_b

    .line 219
    .line 220
    goto/16 :goto_15

    .line 221
    .line 222
    :cond_b
    iget-object v2, v0, Labs;->b:Ljava/lang/Object;

    .line 223
    .line 224
    iget-object v4, v0, Labs;->a:Ljava/lang/Object;

    .line 225
    .line 226
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 227
    .line 228
    .line 229
    move-result v5

    .line 230
    sub-int/2addr v5, v12

    .line 231
    div-int/2addr v5, v7

    .line 232
    new-array v6, v5, [F

    .line 233
    .line 234
    new-array v9, v5, [F

    .line 235
    .line 236
    move v10, v8

    .line 237
    :goto_3
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 238
    .line 239
    .line 240
    move-result v11

    .line 241
    if-ge v12, v11, :cond_d

    .line 242
    .line 243
    rem-int/lit8 v11, v12, 0x2

    .line 244
    .line 245
    if-nez v11, :cond_c

    .line 246
    .line 247
    invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v11

    .line 251
    check-cast v11, Ljava/lang/Float;

    .line 252
    .line 253
    invoke-virtual {v11}, Ljava/lang/Float;->floatValue()F

    .line 254
    .line 255
    .line 256
    move-result v11

    .line 257
    aput v11, v6, v10

    .line 258
    .line 259
    goto :goto_4

    .line 260
    :cond_c
    invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v11

    .line 264
    check-cast v11, Ljava/lang/Float;

    .line 265
    .line 266
    invoke-virtual {v11}, Ljava/lang/Float;->floatValue()F

    .line 267
    .line 268
    .line 269
    move-result v11

    .line 270
    aput v11, v9, v10

    .line 271
    .line 272
    add-int/lit8 v10, v10, 0x1

    .line 273
    .line 274
    :goto_4
    add-int/lit8 v12, v12, 0x1

    .line 275
    .line 276
    goto :goto_3

    .line 277
    :cond_d
    iget-object v0, v0, Labs;->b:Ljava/lang/Object;

    .line 278
    .line 279
    move-object v1, v0

    .line 280
    check-cast v1, [F

    .line 281
    .line 282
    array-length v10, v1

    .line 283
    if-nez v10, :cond_e

    .line 284
    .line 285
    move-object v0, v6

    .line 286
    goto :goto_a

    .line 287
    :cond_e
    if-nez v5, :cond_f

    .line 288
    .line 289
    goto :goto_a

    .line 290
    :cond_f
    add-int/2addr v10, v5

    .line 291
    new-array v0, v10, [F

    .line 292
    .line 293
    move v11, v8

    .line 294
    move v12, v11

    .line 295
    move v13, v12

    .line 296
    move v14, v13

    .line 297
    :goto_5
    if-ge v11, v10, :cond_16

    .line 298
    .line 299
    array-length v15, v1

    .line 300
    const/high16 v16, 0x7fc00000    # Float.NaN

    .line 301
    .line 302
    if-ge v13, v15, :cond_10

    .line 303
    .line 304
    aget v15, v1, v13

    .line 305
    .line 306
    goto :goto_6

    .line 307
    :cond_10
    move/from16 v15, v16

    .line 308
    .line 309
    :goto_6
    if-ge v14, v5, :cond_11

    .line 310
    .line 311
    aget v16, v6, v14

    .line 312
    .line 313
    :cond_11
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->isNaN(F)Z

    .line 314
    .line 315
    .line 316
    move-result v17

    .line 317
    if-nez v17, :cond_15

    .line 318
    .line 319
    cmpg-float v17, v15, v16

    .line 320
    .line 321
    if-gez v17, :cond_12

    .line 322
    .line 323
    goto :goto_8

    .line 324
    :cond_12
    add-int/lit8 v14, v14, 0x1

    .line 325
    .line 326
    invoke-static {v15}, Ljava/lang/Float;->isNaN(F)Z

    .line 327
    .line 328
    .line 329
    move-result v17

    .line 330
    if-nez v17, :cond_14

    .line 331
    .line 332
    cmpg-float v17, v16, v15

    .line 333
    .line 334
    if-gez v17, :cond_13

    .line 335
    .line 336
    goto :goto_7

    .line 337
    :cond_13
    add-int/lit8 v13, v13, 0x1

    .line 338
    .line 339
    aput v15, v0, v11

    .line 340
    .line 341
    add-int/lit8 v12, v12, 0x1

    .line 342
    .line 343
    goto :goto_9

    .line 344
    :cond_14
    :goto_7
    aput v16, v0, v11

    .line 345
    .line 346
    goto :goto_9

    .line 347
    :cond_15
    :goto_8
    aput v15, v0, v11

    .line 348
    .line 349
    add-int/lit8 v13, v13, 0x1

    .line 350
    .line 351
    :goto_9
    add-int/lit8 v11, v11, 0x1

    .line 352
    .line 353
    goto :goto_5

    .line 354
    :cond_16
    if-nez v12, :cond_17

    .line 355
    .line 356
    goto :goto_a

    .line 357
    :cond_17
    sub-int/2addr v10, v12

    .line 358
    invoke-static {v0, v10}, Ljava/util/Arrays;->copyOf([FI)[F

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    :goto_a
    check-cast v0, [F

    .line 363
    .line 364
    array-length v1, v0

    .line 365
    new-array v10, v1, [I

    .line 366
    .line 367
    move v11, v8

    .line 368
    :goto_b
    if-ge v11, v1, :cond_24

    .line 369
    .line 370
    aget v12, v0, v11

    .line 371
    .line 372
    move-object v13, v2

    .line 373
    check-cast v13, [F

    .line 374
    .line 375
    invoke-static {v13, v12}, Ljava/util/Arrays;->binarySearch([FF)I

    .line 376
    .line 377
    .line 378
    move-result v14

    .line 379
    invoke-static {v6, v12}, Ljava/util/Arrays;->binarySearch([FF)I

    .line 380
    .line 381
    .line 382
    move-result v15

    .line 383
    const-string v3, "Unreachable code."

    .line 384
    .line 385
    const/high16 v16, 0x437f0000    # 255.0f

    .line 386
    .line 387
    if-ltz v14, :cond_1e

    .line 388
    .line 389
    if-lez v15, :cond_18

    .line 390
    .line 391
    goto :goto_10

    .line 392
    :cond_18
    move-object v13, v4

    .line 393
    check-cast v13, [I

    .line 394
    .line 395
    aget v13, v13, v14

    .line 396
    .line 397
    if-lt v5, v7, :cond_1d

    .line 398
    .line 399
    aget v14, v6, v8

    .line 400
    .line 401
    cmpg-float v14, v12, v14

    .line 402
    .line 403
    if-gtz v14, :cond_19

    .line 404
    .line 405
    goto :goto_e

    .line 406
    :cond_19
    const/4 v14, 0x1

    .line 407
    :goto_c
    if-ge v14, v5, :cond_1c

    .line 408
    .line 409
    aget v15, v6, v14

    .line 410
    .line 411
    cmpg-float v17, v15, v12

    .line 412
    .line 413
    if-gez v17, :cond_1a

    .line 414
    .line 415
    add-int/lit8 v7, v5, -0x1

    .line 416
    .line 417
    if-eq v14, v7, :cond_1a

    .line 418
    .line 419
    add-int/lit8 v14, v14, 0x1

    .line 420
    .line 421
    const/4 v7, 0x2

    .line 422
    goto :goto_c

    .line 423
    :cond_1a
    if-gtz v17, :cond_1b

    .line 424
    .line 425
    aget v3, v9, v14

    .line 426
    .line 427
    goto :goto_d

    .line 428
    :cond_1b
    add-int/lit8 v3, v14, -0x1

    .line 429
    .line 430
    aget v7, v6, v3

    .line 431
    .line 432
    sub-float/2addr v15, v7

    .line 433
    sub-float/2addr v12, v7

    .line 434
    aget v3, v9, v3

    .line 435
    .line 436
    aget v7, v9, v14

    .line 437
    .line 438
    sget-object v14, Lbfs;->a:Landroid/graphics/PointF;

    .line 439
    .line 440
    sub-float/2addr v7, v3

    .line 441
    div-float/2addr v12, v15

    .line 442
    mul-float/2addr v12, v7

    .line 443
    add-float/2addr v3, v12

    .line 444
    :goto_d
    mul-float v3, v3, v16

    .line 445
    .line 446
    float-to-int v3, v3

    .line 447
    invoke-static {v13}, Landroid/graphics/Color;->red(I)I

    .line 448
    .line 449
    .line 450
    move-result v7

    .line 451
    invoke-static {v13}, Landroid/graphics/Color;->green(I)I

    .line 452
    .line 453
    .line 454
    move-result v12

    .line 455
    invoke-static {v13}, Landroid/graphics/Color;->blue(I)I

    .line 456
    .line 457
    .line 458
    move-result v13

    .line 459
    invoke-static {v3, v7, v12, v13}, Landroid/graphics/Color;->argb(IIII)I

    .line 460
    .line 461
    .line 462
    move-result v3

    .line 463
    goto :goto_f

    .line 464
    :cond_1c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 465
    .line 466
    invoke-direct {v0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 467
    .line 468
    .line 469
    throw v0

    .line 470
    :cond_1d
    :goto_e
    aget v3, v9, v8

    .line 471
    .line 472
    mul-float v3, v3, v16

    .line 473
    .line 474
    invoke-static {v13}, Landroid/graphics/Color;->red(I)I

    .line 475
    .line 476
    .line 477
    move-result v7

    .line 478
    invoke-static {v13}, Landroid/graphics/Color;->green(I)I

    .line 479
    .line 480
    .line 481
    move-result v12

    .line 482
    invoke-static {v13}, Landroid/graphics/Color;->blue(I)I

    .line 483
    .line 484
    .line 485
    move-result v13

    .line 486
    float-to-int v3, v3

    .line 487
    invoke-static {v3, v7, v12, v13}, Landroid/graphics/Color;->argb(IIII)I

    .line 488
    .line 489
    .line 490
    move-result v3

    .line 491
    :goto_f
    aput v3, v10, v11

    .line 492
    .line 493
    move/from16 v17, v1

    .line 494
    .line 495
    goto :goto_14

    .line 496
    :cond_1e
    :goto_10
    if-gez v15, :cond_1f

    .line 497
    .line 498
    add-int/lit8 v15, v15, 0x1

    .line 499
    .line 500
    neg-int v15, v15

    .line 501
    :cond_1f
    aget v7, v9, v15

    .line 502
    .line 503
    move-object v14, v4

    .line 504
    check-cast v14, [I

    .line 505
    .line 506
    array-length v15, v14

    .line 507
    move/from16 v17, v1

    .line 508
    .line 509
    const/4 v1, 0x2

    .line 510
    if-lt v15, v1, :cond_23

    .line 511
    .line 512
    aget v15, v13, v8

    .line 513
    .line 514
    cmpl-float v15, v12, v15

    .line 515
    .line 516
    if-nez v15, :cond_20

    .line 517
    .line 518
    goto :goto_12

    .line 519
    :cond_20
    const/4 v15, 0x1

    .line 520
    :goto_11
    array-length v1, v13

    .line 521
    if-ge v15, v1, :cond_22

    .line 522
    .line 523
    aget v18, v13, v15

    .line 524
    .line 525
    cmpg-float v19, v18, v12

    .line 526
    .line 527
    if-gez v19, :cond_21

    .line 528
    .line 529
    add-int/lit8 v1, v1, -0x1

    .line 530
    .line 531
    if-eq v15, v1, :cond_21

    .line 532
    .line 533
    add-int/lit8 v15, v15, 0x1

    .line 534
    .line 535
    goto :goto_11

    .line 536
    :cond_21
    add-int/lit8 v1, v15, -0x1

    .line 537
    .line 538
    aget v3, v13, v1

    .line 539
    .line 540
    sub-float v18, v18, v3

    .line 541
    .line 542
    sub-float/2addr v12, v3

    .line 543
    aget v3, v14, v15

    .line 544
    .line 545
    aget v1, v14, v1

    .line 546
    .line 547
    mul-float v7, v7, v16

    .line 548
    .line 549
    invoke-static {v1}, Landroid/graphics/Color;->red(I)I

    .line 550
    .line 551
    .line 552
    move-result v13

    .line 553
    invoke-static {v3}, Landroid/graphics/Color;->red(I)I

    .line 554
    .line 555
    .line 556
    move-result v14

    .line 557
    div-float v12, v12, v18

    .line 558
    .line 559
    invoke-static {v12, v13, v14}, Lwp;->n(FII)I

    .line 560
    .line 561
    .line 562
    move-result v13

    .line 563
    invoke-static {v1}, Landroid/graphics/Color;->green(I)I

    .line 564
    .line 565
    .line 566
    move-result v14

    .line 567
    invoke-static {v3}, Landroid/graphics/Color;->green(I)I

    .line 568
    .line 569
    .line 570
    move-result v15

    .line 571
    invoke-static {v12, v14, v15}, Lwp;->n(FII)I

    .line 572
    .line 573
    .line 574
    move-result v14

    .line 575
    invoke-static {v1}, Landroid/graphics/Color;->blue(I)I

    .line 576
    .line 577
    .line 578
    move-result v1

    .line 579
    invoke-static {v3}, Landroid/graphics/Color;->blue(I)I

    .line 580
    .line 581
    .line 582
    move-result v3

    .line 583
    invoke-static {v12, v1, v3}, Lwp;->n(FII)I

    .line 584
    .line 585
    .line 586
    move-result v1

    .line 587
    float-to-int v3, v7

    .line 588
    invoke-static {v3, v13, v14, v1}, Landroid/graphics/Color;->argb(IIII)I

    .line 589
    .line 590
    .line 591
    move-result v1

    .line 592
    goto :goto_13

    .line 593
    :cond_22
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 594
    .line 595
    invoke-direct {v0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 596
    .line 597
    .line 598
    throw v0

    .line 599
    :cond_23
    :goto_12
    aget v1, v14, v8

    .line 600
    .line 601
    :goto_13
    aput v1, v10, v11

    .line 602
    .line 603
    :goto_14
    add-int/lit8 v11, v11, 0x1

    .line 604
    .line 605
    move/from16 v1, v17

    .line 606
    .line 607
    const/4 v3, 0x1

    .line 608
    const/4 v7, 0x2

    .line 609
    goto/16 :goto_b

    .line 610
    .line 611
    :cond_24
    new-instance v1, Labs;

    .line 612
    .line 613
    invoke-direct {v1, v0, v10}, Labs;-><init>([F[I)V

    .line 614
    .line 615
    .line 616
    move-object v0, v1

    .line 617
    :goto_15
    return-object v0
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
