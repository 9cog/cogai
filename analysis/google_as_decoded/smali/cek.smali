.class public final Lcek;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcej;


# static fields
.field private static final b:Llph;


# instance fields
.field final a:Lcen;

.field private c:Z

.field private final d:Ljava/lang/Object;

.field private e:[[F

.field private f:Ljava/io/FileInputStream;

.field private g:Lpaq;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcek;->b:Llph;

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

.method public constructor <init>(Ljava/util/Map;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, v0, Lcek;->c:Z

    .line 8
    .line 9
    new-instance v2, Ljava/lang/Object;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v2, v0, Lcek;->d:Ljava/lang/Object;

    .line 15
    .line 16
    sget-object v2, Lcen;->a:Lcen;

    .line 17
    .line 18
    invoke-virtual {v2}, Lmnz;->createBuilder()Lmns;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    move-object/from16 v3, p1

    .line 23
    .line 24
    check-cast v3, Llgy;

    .line 25
    .line 26
    invoke-virtual {v3}, Llgy;->o()Llhz;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_11

    .line 39
    .line 40
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    check-cast v4, Ljava/util/Map$Entry;

    .line 45
    .line 46
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    check-cast v5, Ljava/lang/Integer;

    .line 51
    .line 52
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    check-cast v4, Ljava/lang/Float;

    .line 61
    .line 62
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    const/4 v10, 0x7

    .line 67
    const/4 v15, 0x4

    .line 68
    const/16 v1, 0x17

    .line 69
    .line 70
    const/4 v11, 0x5

    .line 71
    const/4 v6, 0x3

    .line 72
    packed-switch v5, :pswitch_data_0

    .line 73
    .line 74
    .line 75
    :pswitch_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 76
    .line 77
    const-string v1, "Unsupported index: "

    .line 78
    .line 79
    invoke-static {v5, v1}, La;->ak(ILjava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw v0

    .line 87
    :pswitch_1
    move/from16 v16, v15

    .line 88
    .line 89
    goto/16 :goto_1

    .line 90
    .line 91
    :pswitch_2
    const/16 v16, 0xb

    .line 92
    .line 93
    goto/16 :goto_1

    .line 94
    .line 95
    :pswitch_3
    const/16 v16, 0x11

    .line 96
    .line 97
    goto/16 :goto_1

    .line 98
    .line 99
    :pswitch_4
    const/16 v16, 0x30

    .line 100
    .line 101
    goto/16 :goto_1

    .line 102
    .line 103
    :pswitch_5
    const/16 v16, 0x6

    .line 104
    .line 105
    goto/16 :goto_1

    .line 106
    .line 107
    :pswitch_6
    const/16 v16, 0x20

    .line 108
    .line 109
    goto/16 :goto_1

    .line 110
    .line 111
    :pswitch_7
    const/16 v16, 0x1a

    .line 112
    .line 113
    goto/16 :goto_1

    .line 114
    .line 115
    :pswitch_8
    const/16 v16, 0x19

    .line 116
    .line 117
    goto/16 :goto_1

    .line 118
    .line 119
    :pswitch_9
    const/16 v16, 0x2e

    .line 120
    .line 121
    goto/16 :goto_1

    .line 122
    .line 123
    :pswitch_a
    const/16 v16, 0x14

    .line 124
    .line 125
    goto/16 :goto_1

    .line 126
    .line 127
    :pswitch_b
    move/from16 v16, v10

    .line 128
    .line 129
    goto/16 :goto_1

    .line 130
    .line 131
    :pswitch_c
    const/16 v16, 0xc

    .line 132
    .line 133
    goto/16 :goto_1

    .line 134
    .line 135
    :pswitch_d
    const/16 v16, 0x1c

    .line 136
    .line 137
    goto/16 :goto_1

    .line 138
    .line 139
    :pswitch_e
    const/16 v16, 0x1b

    .line 140
    .line 141
    goto/16 :goto_1

    .line 142
    .line 143
    :pswitch_f
    const/16 v16, 0x2d

    .line 144
    .line 145
    goto/16 :goto_1

    .line 146
    .line 147
    :pswitch_10
    const/16 v16, 0x37

    .line 148
    .line 149
    goto/16 :goto_1

    .line 150
    .line 151
    :pswitch_11
    const/16 v16, 0x25

    .line 152
    .line 153
    goto/16 :goto_1

    .line 154
    .line 155
    :pswitch_12
    const/16 v16, 0x9

    .line 156
    .line 157
    goto/16 :goto_1

    .line 158
    .line 159
    :pswitch_13
    const/16 v16, 0x39

    .line 160
    .line 161
    goto/16 :goto_1

    .line 162
    .line 163
    :pswitch_14
    const/16 v16, 0x1f

    .line 164
    .line 165
    goto/16 :goto_1

    .line 166
    .line 167
    :pswitch_15
    const/16 v16, 0x2a

    .line 168
    .line 169
    goto/16 :goto_1

    .line 170
    .line 171
    :pswitch_16
    const/16 v16, 0x28

    .line 172
    .line 173
    goto/16 :goto_1

    .line 174
    .line 175
    :pswitch_17
    const/16 v16, 0x2f

    .line 176
    .line 177
    goto/16 :goto_1

    .line 178
    .line 179
    :pswitch_18
    const/16 v16, 0x12

    .line 180
    .line 181
    goto/16 :goto_1

    .line 182
    .line 183
    :pswitch_19
    const/16 v16, 0x2c

    .line 184
    .line 185
    goto/16 :goto_1

    .line 186
    .line 187
    :pswitch_1a
    const/16 v16, 0x21

    .line 188
    .line 189
    goto/16 :goto_1

    .line 190
    .line 191
    :pswitch_1b
    const/16 v16, 0x15

    .line 192
    .line 193
    goto/16 :goto_1

    .line 194
    .line 195
    :pswitch_1c
    const/16 v16, 0x2b

    .line 196
    .line 197
    goto/16 :goto_1

    .line 198
    .line 199
    :pswitch_1d
    const/16 v16, 0x32

    .line 200
    .line 201
    goto/16 :goto_1

    .line 202
    .line 203
    :pswitch_1e
    const/16 v16, 0x8

    .line 204
    .line 205
    goto/16 :goto_1

    .line 206
    .line 207
    :pswitch_1f
    const/16 v16, 0x35

    .line 208
    .line 209
    goto :goto_1

    .line 210
    :pswitch_20
    const/16 v16, 0x18

    .line 211
    .line 212
    goto :goto_1

    .line 213
    :pswitch_21
    move/from16 v16, v1

    .line 214
    .line 215
    goto :goto_1

    .line 216
    :pswitch_22
    const/16 v16, 0x1d

    .line 217
    .line 218
    goto :goto_1

    .line 219
    :pswitch_23
    const/16 v16, 0x22

    .line 220
    .line 221
    goto :goto_1

    .line 222
    :pswitch_24
    const/16 v16, 0xa

    .line 223
    .line 224
    goto :goto_1

    .line 225
    :pswitch_25
    const/16 v16, 0x3a

    .line 226
    .line 227
    goto :goto_1

    .line 228
    :pswitch_26
    const/16 v16, 0xe

    .line 229
    .line 230
    goto :goto_1

    .line 231
    :pswitch_27
    const/16 v16, 0x27

    .line 232
    .line 233
    goto :goto_1

    .line 234
    :pswitch_28
    const/16 v16, 0x26

    .line 235
    .line 236
    goto :goto_1

    .line 237
    :pswitch_29
    const/16 v16, 0x31

    .line 238
    .line 239
    goto :goto_1

    .line 240
    :pswitch_2a
    const/16 v16, 0x33

    .line 241
    .line 242
    goto :goto_1

    .line 243
    :pswitch_2b
    const/16 v16, 0x13

    .line 244
    .line 245
    goto :goto_1

    .line 246
    :pswitch_2c
    const/16 v16, 0xf

    .line 247
    .line 248
    goto :goto_1

    .line 249
    :pswitch_2d
    const/16 v16, 0x29

    .line 250
    .line 251
    goto :goto_1

    .line 252
    :pswitch_2e
    const/16 v16, 0x16

    .line 253
    .line 254
    goto :goto_1

    .line 255
    :pswitch_2f
    const/16 v16, 0x1e

    .line 256
    .line 257
    goto :goto_1

    .line 258
    :pswitch_30
    const/16 v16, 0x34

    .line 259
    .line 260
    goto :goto_1

    .line 261
    :pswitch_31
    const/16 v16, 0x23

    .line 262
    .line 263
    goto :goto_1

    .line 264
    :pswitch_32
    const/16 v16, 0xd

    .line 265
    .line 266
    goto :goto_1

    .line 267
    :pswitch_33
    const/16 v16, 0x38

    .line 268
    .line 269
    goto :goto_1

    .line 270
    :pswitch_34
    const/16 v16, 0x36

    .line 271
    .line 272
    goto :goto_1

    .line 273
    :pswitch_35
    const/16 v16, 0x24

    .line 274
    .line 275
    goto :goto_1

    .line 276
    :pswitch_36
    move/from16 v16, v11

    .line 277
    .line 278
    goto :goto_1

    .line 279
    :pswitch_37
    move/from16 v16, v6

    .line 280
    .line 281
    :goto_1
    sget-object v17, Lcel;->a:Lcel;

    .line 282
    .line 283
    invoke-virtual/range {v17 .. v17}, Lmnz;->createBuilder()Lmns;

    .line 284
    .line 285
    .line 286
    move-result-object v12

    .line 287
    iget-object v7, v12, Lmns;->b:Lmnz;

    .line 288
    .line 289
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 290
    .line 291
    .line 292
    move-result v7

    .line 293
    if-nez v7, :cond_0

    .line 294
    .line 295
    invoke-virtual {v12}, Lmns;->o()V

    .line 296
    .line 297
    .line 298
    :cond_0
    iget-object v7, v12, Lmns;->b:Lmnz;

    .line 299
    .line 300
    move-object v9, v7

    .line 301
    check-cast v9, Lcel;

    .line 302
    .line 303
    add-int/lit8 v14, v16, -0x2

    .line 304
    .line 305
    iput v14, v9, Lcel;->d:I

    .line 306
    .line 307
    iget v13, v9, Lcel;->b:I

    .line 308
    .line 309
    const/4 v8, 0x2

    .line 310
    or-int/2addr v13, v8

    .line 311
    iput v13, v9, Lcel;->b:I

    .line 312
    .line 313
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 314
    .line 315
    .line 316
    move-result v7

    .line 317
    if-nez v7, :cond_1

    .line 318
    .line 319
    invoke-virtual {v12}, Lmns;->o()V

    .line 320
    .line 321
    .line 322
    :cond_1
    iget-object v7, v12, Lmns;->b:Lmnz;

    .line 323
    .line 324
    move-object v9, v7

    .line 325
    check-cast v9, Lcel;

    .line 326
    .line 327
    iget v13, v9, Lcel;->b:I

    .line 328
    .line 329
    const/16 v18, 0x1

    .line 330
    .line 331
    or-int/lit8 v13, v13, 0x1

    .line 332
    .line 333
    iput v13, v9, Lcel;->b:I

    .line 334
    .line 335
    iput v5, v9, Lcel;->c:I

    .line 336
    .line 337
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 338
    .line 339
    .line 340
    move-result v5

    .line 341
    if-nez v5, :cond_2

    .line 342
    .line 343
    invoke-virtual {v12}, Lmns;->o()V

    .line 344
    .line 345
    .line 346
    :cond_2
    iget-object v5, v12, Lmns;->b:Lmnz;

    .line 347
    .line 348
    check-cast v5, Lcel;

    .line 349
    .line 350
    iget v7, v5, Lcel;->b:I

    .line 351
    .line 352
    or-int/2addr v7, v15

    .line 353
    iput v7, v5, Lcel;->b:I

    .line 354
    .line 355
    iput v4, v5, Lcel;->e:F

    .line 356
    .line 357
    packed-switch v14, :pswitch_data_1

    .line 358
    .line 359
    .line 360
    :pswitch_38
    const/16 v4, 0x15

    .line 361
    .line 362
    goto/16 :goto_2

    .line 363
    .line 364
    :pswitch_39
    const/16 v4, 0x13

    .line 365
    .line 366
    goto/16 :goto_2

    .line 367
    .line 368
    :pswitch_3a
    const/16 v4, 0x25

    .line 369
    .line 370
    goto/16 :goto_2

    .line 371
    .line 372
    :pswitch_3b
    const/16 v4, 0x27

    .line 373
    .line 374
    goto/16 :goto_2

    .line 375
    .line 376
    :pswitch_3c
    const/16 v4, 0x8

    .line 377
    .line 378
    goto/16 :goto_2

    .line 379
    .line 380
    :pswitch_3d
    const/16 v4, 0x19

    .line 381
    .line 382
    goto/16 :goto_2

    .line 383
    .line 384
    :pswitch_3e
    const/16 v4, 0x9

    .line 385
    .line 386
    goto/16 :goto_2

    .line 387
    .line 388
    :pswitch_3f
    const/16 v4, 0xe

    .line 389
    .line 390
    goto/16 :goto_2

    .line 391
    .line 392
    :pswitch_40
    const/16 v4, 0x1b

    .line 393
    .line 394
    goto/16 :goto_2

    .line 395
    .line 396
    :pswitch_41
    const/16 v4, 0x31

    .line 397
    .line 398
    goto/16 :goto_2

    .line 399
    .line 400
    :pswitch_42
    const/16 v4, 0x21

    .line 401
    .line 402
    goto/16 :goto_2

    .line 403
    .line 404
    :pswitch_43
    const/16 v4, 0x2c

    .line 405
    .line 406
    goto/16 :goto_2

    .line 407
    .line 408
    :pswitch_44
    const/16 v4, 0x1f

    .line 409
    .line 410
    goto/16 :goto_2

    .line 411
    .line 412
    :pswitch_45
    const/16 v4, 0x1c

    .line 413
    .line 414
    goto/16 :goto_2

    .line 415
    .line 416
    :pswitch_46
    const/16 v4, 0x23

    .line 417
    .line 418
    goto/16 :goto_2

    .line 419
    .line 420
    :pswitch_47
    const/16 v4, 0xb

    .line 421
    .line 422
    goto/16 :goto_2

    .line 423
    .line 424
    :pswitch_48
    const/16 v4, 0x22

    .line 425
    .line 426
    goto/16 :goto_2

    .line 427
    .line 428
    :pswitch_49
    const/16 v4, 0x11

    .line 429
    .line 430
    goto/16 :goto_2

    .line 431
    .line 432
    :pswitch_4a
    const/16 v4, 0x10

    .line 433
    .line 434
    goto/16 :goto_2

    .line 435
    .line 436
    :pswitch_4b
    const/16 v4, 0x26

    .line 437
    .line 438
    goto/16 :goto_2

    .line 439
    .line 440
    :pswitch_4c
    const/16 v4, 0x1e

    .line 441
    .line 442
    goto/16 :goto_2

    .line 443
    .line 444
    :pswitch_4d
    const/16 v4, 0x2f

    .line 445
    .line 446
    goto :goto_2

    .line 447
    :pswitch_4e
    const/16 v4, 0x24

    .line 448
    .line 449
    goto :goto_2

    .line 450
    :pswitch_4f
    const/16 v4, 0x16

    .line 451
    .line 452
    goto :goto_2

    .line 453
    :pswitch_50
    const/16 v4, 0x28

    .line 454
    .line 455
    goto :goto_2

    .line 456
    :pswitch_51
    const/16 v4, 0x2e

    .line 457
    .line 458
    goto :goto_2

    .line 459
    :pswitch_52
    const/16 v4, 0x2d

    .line 460
    .line 461
    goto :goto_2

    .line 462
    :pswitch_53
    const/16 v4, 0x18

    .line 463
    .line 464
    goto :goto_2

    .line 465
    :pswitch_54
    move v4, v1

    .line 466
    goto :goto_2

    .line 467
    :pswitch_55
    const/16 v4, 0x1d

    .line 468
    .line 469
    goto :goto_2

    .line 470
    :pswitch_56
    const/16 v4, 0x2b

    .line 471
    .line 472
    goto :goto_2

    .line 473
    :pswitch_57
    const/16 v4, 0xd

    .line 474
    .line 475
    goto :goto_2

    .line 476
    :pswitch_58
    const/16 v4, 0x20

    .line 477
    .line 478
    goto :goto_2

    .line 479
    :pswitch_59
    const/16 v4, 0xc

    .line 480
    .line 481
    goto :goto_2

    .line 482
    :pswitch_5a
    const/16 v4, 0x12

    .line 483
    .line 484
    goto :goto_2

    .line 485
    :pswitch_5b
    move v4, v10

    .line 486
    goto :goto_2

    .line 487
    :pswitch_5c
    const/16 v4, 0x29

    .line 488
    .line 489
    goto :goto_2

    .line 490
    :pswitch_5d
    move v4, v11

    .line 491
    goto :goto_2

    .line 492
    :pswitch_5e
    const/16 v4, 0x14

    .line 493
    .line 494
    goto :goto_2

    .line 495
    :pswitch_5f
    const/16 v4, 0xa

    .line 496
    .line 497
    goto :goto_2

    .line 498
    :pswitch_60
    const/16 v4, 0x1a

    .line 499
    .line 500
    goto :goto_2

    .line 501
    :pswitch_61
    const/16 v4, 0x2a

    .line 502
    .line 503
    goto :goto_2

    .line 504
    :pswitch_62
    const/16 v4, 0x30

    .line 505
    .line 506
    goto :goto_2

    .line 507
    :pswitch_63
    const/4 v4, 0x6

    .line 508
    goto :goto_2

    .line 509
    :pswitch_64
    move v4, v15

    .line 510
    goto :goto_2

    .line 511
    :pswitch_65
    move v4, v6

    .line 512
    :goto_2
    sget-object v5, Lcem;->a:Lcem;

    .line 513
    .line 514
    invoke-virtual {v5}, Lmnz;->createBuilder()Lmns;

    .line 515
    .line 516
    .line 517
    move-result-object v5

    .line 518
    iget-object v7, v5, Lmns;->b:Lmnz;

    .line 519
    .line 520
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 521
    .line 522
    .line 523
    move-result v7

    .line 524
    if-nez v7, :cond_3

    .line 525
    .line 526
    invoke-virtual {v5}, Lmns;->o()V

    .line 527
    .line 528
    .line 529
    :cond_3
    iget-object v7, v5, Lmns;->b:Lmnz;

    .line 530
    .line 531
    move-object v9, v7

    .line 532
    check-cast v9, Lcem;

    .line 533
    .line 534
    add-int/lit8 v13, v4, -0x2

    .line 535
    .line 536
    iput v13, v9, Lcem;->c:I

    .line 537
    .line 538
    iget v14, v9, Lcem;->b:I

    .line 539
    .line 540
    or-int/lit8 v14, v14, 0x1

    .line 541
    .line 542
    iput v14, v9, Lcem;->b:I

    .line 543
    .line 544
    if-eq v13, v8, :cond_4

    .line 545
    .line 546
    if-eq v13, v6, :cond_4

    .line 547
    .line 548
    if-eq v13, v11, :cond_4

    .line 549
    .line 550
    if-eq v13, v10, :cond_4

    .line 551
    .line 552
    if-eq v13, v1, :cond_4

    .line 553
    .line 554
    const/16 v9, 0x1a

    .line 555
    .line 556
    if-eq v13, v9, :cond_4

    .line 557
    .line 558
    const/16 v9, 0x27

    .line 559
    .line 560
    if-eq v13, v9, :cond_4

    .line 561
    .line 562
    packed-switch v13, :pswitch_data_2

    .line 563
    .line 564
    .line 565
    packed-switch v13, :pswitch_data_3

    .line 566
    .line 567
    .line 568
    const/4 v9, 0x0

    .line 569
    goto :goto_3

    .line 570
    :cond_4
    :pswitch_66
    move/from16 v9, v18

    .line 571
    .line 572
    :goto_3
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 573
    .line 574
    .line 575
    move-result v7

    .line 576
    if-nez v7, :cond_5

    .line 577
    .line 578
    invoke-virtual {v5}, Lmns;->o()V

    .line 579
    .line 580
    .line 581
    :cond_5
    iget-object v7, v5, Lmns;->b:Lmnz;

    .line 582
    .line 583
    move-object v10, v7

    .line 584
    check-cast v10, Lcem;

    .line 585
    .line 586
    iget v14, v10, Lcem;->b:I

    .line 587
    .line 588
    or-int/2addr v14, v8

    .line 589
    iput v14, v10, Lcem;->b:I

    .line 590
    .line 591
    iput-boolean v9, v10, Lcem;->d:Z

    .line 592
    .line 593
    const/16 v9, 0x13

    .line 594
    .line 595
    if-eq v13, v9, :cond_6

    .line 596
    .line 597
    const/16 v9, 0x14

    .line 598
    .line 599
    if-eq v13, v9, :cond_6

    .line 600
    .line 601
    if-eq v13, v1, :cond_6

    .line 602
    .line 603
    const/16 v1, 0x2d

    .line 604
    .line 605
    if-eq v13, v1, :cond_6

    .line 606
    .line 607
    packed-switch v13, :pswitch_data_4

    .line 608
    .line 609
    .line 610
    const/4 v1, 0x0

    .line 611
    goto :goto_4

    .line 612
    :cond_6
    :pswitch_67
    move/from16 v1, v18

    .line 613
    .line 614
    :goto_4
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 615
    .line 616
    .line 617
    move-result v7

    .line 618
    if-nez v7, :cond_7

    .line 619
    .line 620
    invoke-virtual {v5}, Lmns;->o()V

    .line 621
    .line 622
    .line 623
    :cond_7
    iget-object v7, v5, Lmns;->b:Lmnz;

    .line 624
    .line 625
    move-object v9, v7

    .line 626
    check-cast v9, Lcem;

    .line 627
    .line 628
    iget v10, v9, Lcem;->b:I

    .line 629
    .line 630
    const/16 v14, 0x8

    .line 631
    .line 632
    or-int/2addr v10, v14

    .line 633
    iput v10, v9, Lcem;->b:I

    .line 634
    .line 635
    iput-boolean v1, v9, Lcem;->f:Z

    .line 636
    .line 637
    const/16 v1, 0x2f

    .line 638
    .line 639
    if-ne v4, v1, :cond_8

    .line 640
    .line 641
    move/from16 v1, v18

    .line 642
    .line 643
    goto :goto_5

    .line 644
    :cond_8
    const/4 v1, 0x0

    .line 645
    :goto_5
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 646
    .line 647
    .line 648
    move-result v4

    .line 649
    if-nez v4, :cond_9

    .line 650
    .line 651
    invoke-virtual {v5}, Lmns;->o()V

    .line 652
    .line 653
    .line 654
    :cond_9
    iget-object v4, v5, Lmns;->b:Lmnz;

    .line 655
    .line 656
    move-object v7, v4

    .line 657
    check-cast v7, Lcem;

    .line 658
    .line 659
    iget v9, v7, Lcem;->b:I

    .line 660
    .line 661
    or-int/2addr v9, v15

    .line 662
    iput v9, v7, Lcem;->b:I

    .line 663
    .line 664
    iput v1, v7, Lcem;->e:I

    .line 665
    .line 666
    if-eq v13, v8, :cond_a

    .line 667
    .line 668
    if-eq v13, v6, :cond_a

    .line 669
    .line 670
    if-eq v13, v11, :cond_a

    .line 671
    .line 672
    const/16 v1, 0x8

    .line 673
    .line 674
    if-eq v13, v1, :cond_a

    .line 675
    .line 676
    const/16 v1, 0xb

    .line 677
    .line 678
    if-eq v13, v1, :cond_a

    .line 679
    .line 680
    const/16 v1, 0x15

    .line 681
    .line 682
    if-eq v13, v1, :cond_a

    .line 683
    .line 684
    const/16 v1, 0x1e

    .line 685
    .line 686
    if-eq v13, v1, :cond_a

    .line 687
    .line 688
    const/16 v1, 0x2d

    .line 689
    .line 690
    if-eq v13, v1, :cond_a

    .line 691
    .line 692
    const/16 v1, 0xe

    .line 693
    .line 694
    if-eq v13, v1, :cond_a

    .line 695
    .line 696
    const/16 v1, 0xf

    .line 697
    .line 698
    if-eq v13, v1, :cond_a

    .line 699
    .line 700
    const/16 v1, 0x1b

    .line 701
    .line 702
    if-eq v13, v1, :cond_a

    .line 703
    .line 704
    const/16 v1, 0x1c

    .line 705
    .line 706
    if-eq v13, v1, :cond_a

    .line 707
    .line 708
    move/from16 v1, v18

    .line 709
    .line 710
    goto :goto_6

    .line 711
    :cond_a
    move v1, v8

    .line 712
    :goto_6
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 713
    .line 714
    .line 715
    move-result v4

    .line 716
    if-nez v4, :cond_b

    .line 717
    .line 718
    invoke-virtual {v5}, Lmns;->o()V

    .line 719
    .line 720
    .line 721
    :cond_b
    iget-object v4, v5, Lmns;->b:Lmnz;

    .line 722
    .line 723
    move-object v6, v4

    .line 724
    check-cast v6, Lcem;

    .line 725
    .line 726
    iget v7, v6, Lcem;->b:I

    .line 727
    .line 728
    or-int/lit8 v7, v7, 0x10

    .line 729
    .line 730
    iput v7, v6, Lcem;->b:I

    .line 731
    .line 732
    iput v1, v6, Lcem;->g:I

    .line 733
    .line 734
    if-eq v13, v8, :cond_c

    .line 735
    .line 736
    const/16 v1, 0x8

    .line 737
    .line 738
    if-eq v13, v1, :cond_c

    .line 739
    .line 740
    const/16 v1, 0xe

    .line 741
    .line 742
    if-eq v13, v1, :cond_c

    .line 743
    .line 744
    const/16 v1, 0x15

    .line 745
    .line 746
    if-eq v13, v1, :cond_c

    .line 747
    .line 748
    const/16 v1, 0x1b

    .line 749
    .line 750
    if-eq v13, v1, :cond_c

    .line 751
    .line 752
    const/16 v1, 0x1e

    .line 753
    .line 754
    if-eq v13, v1, :cond_c

    .line 755
    .line 756
    const/4 v1, 0x0

    .line 757
    goto :goto_7

    .line 758
    :cond_c
    move/from16 v1, v18

    .line 759
    .line 760
    :goto_7
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 761
    .line 762
    .line 763
    move-result v4

    .line 764
    if-nez v4, :cond_d

    .line 765
    .line 766
    invoke-virtual {v5}, Lmns;->o()V

    .line 767
    .line 768
    .line 769
    :cond_d
    iget-object v4, v5, Lmns;->b:Lmnz;

    .line 770
    .line 771
    check-cast v4, Lcem;

    .line 772
    .line 773
    iget v6, v4, Lcem;->b:I

    .line 774
    .line 775
    const/16 v7, 0x20

    .line 776
    .line 777
    or-int/2addr v6, v7

    .line 778
    iput v6, v4, Lcem;->b:I

    .line 779
    .line 780
    iput-boolean v1, v4, Lcem;->h:Z

    .line 781
    .line 782
    invoke-virtual {v5}, Lmns;->j()Lmnz;

    .line 783
    .line 784
    .line 785
    move-result-object v1

    .line 786
    check-cast v1, Lcem;

    .line 787
    .line 788
    iget-object v4, v12, Lmns;->b:Lmnz;

    .line 789
    .line 790
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 791
    .line 792
    .line 793
    move-result v4

    .line 794
    if-nez v4, :cond_e

    .line 795
    .line 796
    invoke-virtual {v12}, Lmns;->o()V

    .line 797
    .line 798
    .line 799
    :cond_e
    iget-object v4, v12, Lmns;->b:Lmnz;

    .line 800
    .line 801
    check-cast v4, Lcel;

    .line 802
    .line 803
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 804
    .line 805
    .line 806
    iput-object v1, v4, Lcel;->f:Lcem;

    .line 807
    .line 808
    iget v1, v4, Lcel;->b:I

    .line 809
    .line 810
    const/16 v5, 0x8

    .line 811
    .line 812
    or-int/2addr v1, v5

    .line 813
    iput v1, v4, Lcel;->b:I

    .line 814
    .line 815
    invoke-virtual {v12}, Lmns;->j()Lmnz;

    .line 816
    .line 817
    .line 818
    move-result-object v1

    .line 819
    check-cast v1, Lcel;

    .line 820
    .line 821
    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 822
    .line 823
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 824
    .line 825
    .line 826
    move-result v4

    .line 827
    if-nez v4, :cond_f

    .line 828
    .line 829
    invoke-virtual {v2}, Lmns;->o()V

    .line 830
    .line 831
    .line 832
    :cond_f
    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 833
    .line 834
    check-cast v4, Lcen;

    .line 835
    .line 836
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 837
    .line 838
    .line 839
    iget-object v5, v4, Lcen;->b:Lmoo;

    .line 840
    .line 841
    invoke-interface {v5}, Lmoo;->c()Z

    .line 842
    .line 843
    .line 844
    move-result v6

    .line 845
    if-nez v6, :cond_10

    .line 846
    .line 847
    invoke-static {v5}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 848
    .line 849
    .line 850
    move-result-object v5

    .line 851
    iput-object v5, v4, Lcen;->b:Lmoo;

    .line 852
    .line 853
    :cond_10
    iget-object v4, v4, Lcen;->b:Lmoo;

    .line 854
    .line 855
    invoke-interface {v4, v1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 856
    .line 857
    .line 858
    const/4 v1, 0x0

    .line 859
    goto/16 :goto_0

    .line 860
    .line 861
    :cond_11
    invoke-virtual {v2}, Lmns;->j()Lmnz;

    .line 862
    .line 863
    .line 864
    move-result-object v1

    .line 865
    check-cast v1, Lcen;

    .line 866
    .line 867
    iput-object v1, v0, Lcek;->a:Lcen;

    .line 868
    .line 869
    return-void

    .line 870
    nop

    .line 871
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_37
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_36
        :pswitch_0
        :pswitch_35
        :pswitch_0
        :pswitch_34
        :pswitch_33
        :pswitch_0
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_0
        :pswitch_2e
        :pswitch_2d
        :pswitch_0
        :pswitch_2c
        :pswitch_2b
        :pswitch_0
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_10
        :pswitch_f
        :pswitch_2c
        :pswitch_e
        :pswitch_d
        :pswitch_0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_0
        :pswitch_8
        :pswitch_0
        :pswitch_7
        :pswitch_0
        :pswitch_6
        :pswitch_5
        :pswitch_0
        :pswitch_4
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch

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
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_65
        :pswitch_64
        :pswitch_63
        :pswitch_62
        :pswitch_61
        :pswitch_60
        :pswitch_5f
        :pswitch_5e
        :pswitch_5d
        :pswitch_5c
        :pswitch_5b
        :pswitch_5a
        :pswitch_5f
        :pswitch_59
        :pswitch_64
        :pswitch_58
        :pswitch_57
        :pswitch_56
        :pswitch_55
        :pswitch_5f
        :pswitch_54
        :pswitch_53
        :pswitch_52
        :pswitch_51
        :pswitch_50
        :pswitch_65
        :pswitch_4f
        :pswitch_5f
        :pswitch_4e
        :pswitch_4d
        :pswitch_4c
        :pswitch_38
        :pswitch_5b
        :pswitch_5b
        :pswitch_4b
        :pswitch_4a
        :pswitch_49
        :pswitch_48
        :pswitch_47
        :pswitch_46
        :pswitch_45
        :pswitch_44
        :pswitch_57
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_57
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_5b
        :pswitch_3a
        :pswitch_39
    .end packed-switch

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
    :pswitch_data_2
    .packed-switch 0xf
        :pswitch_66
        :pswitch_66
        :pswitch_66
        :pswitch_66
        :pswitch_66
        :pswitch_66
    .end packed-switch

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
    :pswitch_data_3
    .packed-switch 0x2d
        :pswitch_66
        :pswitch_66
        :pswitch_66
    .end packed-switch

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
    :pswitch_data_4
    .packed-switch 0xf
        :pswitch_67
        :pswitch_67
        :pswitch_67
    .end packed-switch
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


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    const/16 p0, 0x51e0

    .line 2
    .line 3
    return p0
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

.method public final b([BLj$/time/Duration;Lj$/time/Duration;)Lcee;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static/range {p1 .. p1}, La;->q([B)[F

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, v0, Lcek;->d:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v2

    .line 10
    :try_start_0
    iget-object v3, v0, Lcek;->g:Lpaq;

    .line 11
    .line 12
    iget-object v4, v0, Lcek;->e:[[F

    .line 13
    .line 14
    invoke-virtual {v3, v1, v4}, Lpaq;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    iget-object v1, v0, Lcek;->e:[[F

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    aget-object v1, v1, v2

    .line 22
    .line 23
    iget-boolean v3, v0, Lcek;->c:Z

    .line 24
    .line 25
    move-object/from16 v4, p1

    .line 26
    .line 27
    invoke-static {v4, v3}, La;->p([BZ)Lj$/util/Optional;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    new-instance v4, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 34
    .line 35
    .line 36
    iget-object v0, v0, Lcek;->a:Lcen;

    .line 37
    .line 38
    iget-object v0, v0, Lcen;->b:Lmoo;

    .line 39
    .line 40
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-eqz v5, :cond_6

    .line 49
    .line 50
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    check-cast v5, Lcel;

    .line 55
    .line 56
    iget v6, v5, Lcel;->c:I

    .line 57
    .line 58
    aget v6, v1, v6

    .line 59
    .line 60
    iget v7, v5, Lcel;->e:F

    .line 61
    .line 62
    cmpl-float v8, v6, v7

    .line 63
    .line 64
    const/4 v9, 0x1

    .line 65
    if-ltz v8, :cond_4

    .line 66
    .line 67
    sub-float/2addr v6, v7

    .line 68
    sget-object v7, Lcek;->b:Llph;

    .line 69
    .line 70
    invoke-virtual {v7}, Llns;->e()Lloq;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    check-cast v7, Llpe;

    .line 75
    .line 76
    const-string v8, "VocalBurstSoundRecognizer.java"

    .line 77
    .line 78
    const-string v10, "com/google/android/apps/miphone/aiai/captions/audio/soundrecognition/ecimpl/VocalBurstSoundRecognizer"

    .line 79
    .line 80
    const-string v11, "convertToLabeledScores"

    .line 81
    .line 82
    const/16 v12, 0x8b

    .line 83
    .line 84
    invoke-interface {v7, v10, v11, v12, v8}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 85
    .line 86
    .line 87
    move-result-object v7

    .line 88
    move-object v10, v7

    .line 89
    check-cast v10, Llpe;

    .line 90
    .line 91
    iget v7, v5, Lcel;->d:I

    .line 92
    .line 93
    invoke-static {v7}, Lwr;->p(I)I

    .line 94
    .line 95
    .line 96
    move-result v7

    .line 97
    if-nez v7, :cond_1

    .line 98
    .line 99
    move v7, v9

    .line 100
    :cond_1
    iget v8, v5, Lcel;->c:I

    .line 101
    .line 102
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object v13

    .line 106
    iget v8, v5, Lcel;->c:I

    .line 107
    .line 108
    aget v8, v1, v8

    .line 109
    .line 110
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 111
    .line 112
    .line 113
    move-result-object v14

    .line 114
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 115
    .line 116
    .line 117
    move-result-object v6

    .line 118
    const-string v11, "VocalBurstSoundRecognizer: label = %s, index = %s, score = %s, priorityScore = %s"

    .line 119
    .line 120
    invoke-static {v7}, Lwr;->o(I)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v12

    .line 124
    move-object v15, v6

    .line 125
    invoke-interface/range {v10 .. v15}, Llpe;->L(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    iget-object v7, v5, Lcel;->f:Lcem;

    .line 129
    .line 130
    if-nez v7, :cond_2

    .line 131
    .line 132
    sget-object v7, Lcem;->a:Lcem;

    .line 133
    .line 134
    :cond_2
    iget v8, v7, Lcem;->g:I

    .line 135
    .line 136
    iget v10, v7, Lcem;->e:I

    .line 137
    .line 138
    iget-boolean v11, v7, Lcem;->f:Z

    .line 139
    .line 140
    iget-boolean v12, v7, Lcem;->h:Z

    .line 141
    .line 142
    iget-boolean v13, v7, Lcem;->d:Z

    .line 143
    .line 144
    new-instance v14, Lcec;

    .line 145
    .line 146
    const/4 v15, 0x0

    .line 147
    invoke-direct {v14, v15}, Lcec;-><init>([B)V

    .line 148
    .line 149
    .line 150
    iget v7, v7, Lcem;->c:I

    .line 151
    .line 152
    packed-switch v7, :pswitch_data_0

    .line 153
    .line 154
    .line 155
    move v7, v2

    .line 156
    goto/16 :goto_1

    .line 157
    .line 158
    :pswitch_0
    const/16 v7, 0x31

    .line 159
    .line 160
    goto/16 :goto_1

    .line 161
    .line 162
    :pswitch_1
    const/16 v7, 0x30

    .line 163
    .line 164
    goto/16 :goto_1

    .line 165
    .line 166
    :pswitch_2
    const/16 v7, 0x2f

    .line 167
    .line 168
    goto/16 :goto_1

    .line 169
    .line 170
    :pswitch_3
    const/16 v7, 0x2e

    .line 171
    .line 172
    goto/16 :goto_1

    .line 173
    .line 174
    :pswitch_4
    const/16 v7, 0x2d

    .line 175
    .line 176
    goto/16 :goto_1

    .line 177
    .line 178
    :pswitch_5
    const/16 v7, 0x2c

    .line 179
    .line 180
    goto/16 :goto_1

    .line 181
    .line 182
    :pswitch_6
    const/16 v7, 0x2b

    .line 183
    .line 184
    goto/16 :goto_1

    .line 185
    .line 186
    :pswitch_7
    const/16 v7, 0x2a

    .line 187
    .line 188
    goto/16 :goto_1

    .line 189
    .line 190
    :pswitch_8
    const/16 v7, 0x29

    .line 191
    .line 192
    goto/16 :goto_1

    .line 193
    .line 194
    :pswitch_9
    const/16 v7, 0x28

    .line 195
    .line 196
    goto/16 :goto_1

    .line 197
    .line 198
    :pswitch_a
    const/16 v7, 0x27

    .line 199
    .line 200
    goto/16 :goto_1

    .line 201
    .line 202
    :pswitch_b
    const/16 v7, 0x26

    .line 203
    .line 204
    goto/16 :goto_1

    .line 205
    .line 206
    :pswitch_c
    const/16 v7, 0x25

    .line 207
    .line 208
    goto/16 :goto_1

    .line 209
    .line 210
    :pswitch_d
    const/16 v7, 0x24

    .line 211
    .line 212
    goto/16 :goto_1

    .line 213
    .line 214
    :pswitch_e
    const/16 v7, 0x23

    .line 215
    .line 216
    goto/16 :goto_1

    .line 217
    .line 218
    :pswitch_f
    const/16 v7, 0x22

    .line 219
    .line 220
    goto/16 :goto_1

    .line 221
    .line 222
    :pswitch_10
    const/16 v7, 0x21

    .line 223
    .line 224
    goto/16 :goto_1

    .line 225
    .line 226
    :pswitch_11
    const/16 v7, 0x20

    .line 227
    .line 228
    goto/16 :goto_1

    .line 229
    .line 230
    :pswitch_12
    const/16 v7, 0x1f

    .line 231
    .line 232
    goto/16 :goto_1

    .line 233
    .line 234
    :pswitch_13
    const/16 v7, 0x1e

    .line 235
    .line 236
    goto/16 :goto_1

    .line 237
    .line 238
    :pswitch_14
    const/16 v7, 0x1d

    .line 239
    .line 240
    goto/16 :goto_1

    .line 241
    .line 242
    :pswitch_15
    const/16 v7, 0x1c

    .line 243
    .line 244
    goto :goto_1

    .line 245
    :pswitch_16
    const/16 v7, 0x1b

    .line 246
    .line 247
    goto :goto_1

    .line 248
    :pswitch_17
    const/16 v7, 0x1a

    .line 249
    .line 250
    goto :goto_1

    .line 251
    :pswitch_18
    const/16 v7, 0x19

    .line 252
    .line 253
    goto :goto_1

    .line 254
    :pswitch_19
    const/16 v7, 0x18

    .line 255
    .line 256
    goto :goto_1

    .line 257
    :pswitch_1a
    const/16 v7, 0x17

    .line 258
    .line 259
    goto :goto_1

    .line 260
    :pswitch_1b
    const/16 v7, 0x16

    .line 261
    .line 262
    goto :goto_1

    .line 263
    :pswitch_1c
    const/16 v7, 0x15

    .line 264
    .line 265
    goto :goto_1

    .line 266
    :pswitch_1d
    const/16 v7, 0x14

    .line 267
    .line 268
    goto :goto_1

    .line 269
    :pswitch_1e
    const/16 v7, 0x13

    .line 270
    .line 271
    goto :goto_1

    .line 272
    :pswitch_1f
    const/16 v7, 0x12

    .line 273
    .line 274
    goto :goto_1

    .line 275
    :pswitch_20
    const/16 v7, 0x11

    .line 276
    .line 277
    goto :goto_1

    .line 278
    :pswitch_21
    const/16 v7, 0x10

    .line 279
    .line 280
    goto :goto_1

    .line 281
    :pswitch_22
    const/16 v7, 0xf

    .line 282
    .line 283
    goto :goto_1

    .line 284
    :pswitch_23
    const/16 v7, 0xe

    .line 285
    .line 286
    goto :goto_1

    .line 287
    :pswitch_24
    const/16 v7, 0xd

    .line 288
    .line 289
    goto :goto_1

    .line 290
    :pswitch_25
    const/16 v7, 0xc

    .line 291
    .line 292
    goto :goto_1

    .line 293
    :pswitch_26
    const/16 v7, 0xb

    .line 294
    .line 295
    goto :goto_1

    .line 296
    :pswitch_27
    const/16 v7, 0xa

    .line 297
    .line 298
    goto :goto_1

    .line 299
    :pswitch_28
    const/16 v7, 0x9

    .line 300
    .line 301
    goto :goto_1

    .line 302
    :pswitch_29
    const/16 v7, 0x8

    .line 303
    .line 304
    goto :goto_1

    .line 305
    :pswitch_2a
    const/4 v7, 0x7

    .line 306
    goto :goto_1

    .line 307
    :pswitch_2b
    const/4 v7, 0x6

    .line 308
    goto :goto_1

    .line 309
    :pswitch_2c
    const/4 v7, 0x5

    .line 310
    goto :goto_1

    .line 311
    :pswitch_2d
    const/4 v7, 0x4

    .line 312
    goto :goto_1

    .line 313
    :pswitch_2e
    const/4 v7, 0x3

    .line 314
    goto :goto_1

    .line 315
    :pswitch_2f
    const/4 v7, 0x2

    .line 316
    :goto_1
    if-nez v7, :cond_3

    .line 317
    .line 318
    goto :goto_2

    .line 319
    :cond_3
    move v9, v7

    .line 320
    :goto_2
    add-int/lit8 v9, v9, -0x2

    .line 321
    .line 322
    packed-switch v9, :pswitch_data_1

    .line 323
    .line 324
    .line 325
    :pswitch_30
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 326
    .line 327
    const-string v1, "Unsupported sound group type"

    .line 328
    .line 329
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    throw v0

    .line 333
    :pswitch_31
    sget-object v7, Lchz;->ai:Lchz;

    .line 334
    .line 335
    goto/16 :goto_3

    .line 336
    .line 337
    :pswitch_32
    sget-object v7, Lchz;->ah:Lchz;

    .line 338
    .line 339
    goto/16 :goto_3

    .line 340
    .line 341
    :pswitch_33
    sget-object v7, Lchz;->f:Lchz;

    .line 342
    .line 343
    goto/16 :goto_3

    .line 344
    .line 345
    :pswitch_34
    sget-object v7, Lchz;->ab:Lchz;

    .line 346
    .line 347
    goto/16 :goto_3

    .line 348
    .line 349
    :pswitch_35
    sget-object v7, Lchz;->Z:Lchz;

    .line 350
    .line 351
    goto/16 :goto_3

    .line 352
    .line 353
    :pswitch_36
    sget-object v7, Lchz;->X:Lchz;

    .line 354
    .line 355
    goto/16 :goto_3

    .line 356
    .line 357
    :pswitch_37
    sget-object v7, Lchz;->W:Lchz;

    .line 358
    .line 359
    goto/16 :goto_3

    .line 360
    .line 361
    :pswitch_38
    sget-object v7, Lchz;->aa:Lchz;

    .line 362
    .line 363
    goto/16 :goto_3

    .line 364
    .line 365
    :pswitch_39
    sget-object v7, Lchz;->V:Lchz;

    .line 366
    .line 367
    goto/16 :goto_3

    .line 368
    .line 369
    :pswitch_3a
    sget-object v7, Lchz;->ac:Lchz;

    .line 370
    .line 371
    goto/16 :goto_3

    .line 372
    .line 373
    :pswitch_3b
    sget-object v7, Lchz;->U:Lchz;

    .line 374
    .line 375
    goto/16 :goto_3

    .line 376
    .line 377
    :pswitch_3c
    sget-object v7, Lchz;->T:Lchz;

    .line 378
    .line 379
    goto/16 :goto_3

    .line 380
    .line 381
    :pswitch_3d
    sget-object v7, Lchz;->S:Lchz;

    .line 382
    .line 383
    goto/16 :goto_3

    .line 384
    .line 385
    :pswitch_3e
    sget-object v7, Lchz;->R:Lchz;

    .line 386
    .line 387
    goto/16 :goto_3

    .line 388
    .line 389
    :pswitch_3f
    sget-object v7, Lchz;->Q:Lchz;

    .line 390
    .line 391
    goto/16 :goto_3

    .line 392
    .line 393
    :pswitch_40
    sget-object v7, Lchz;->P:Lchz;

    .line 394
    .line 395
    goto/16 :goto_3

    .line 396
    .line 397
    :pswitch_41
    sget-object v7, Lchz;->O:Lchz;

    .line 398
    .line 399
    goto/16 :goto_3

    .line 400
    .line 401
    :pswitch_42
    sget-object v7, Lchz;->N:Lchz;

    .line 402
    .line 403
    goto/16 :goto_3

    .line 404
    .line 405
    :pswitch_43
    sget-object v7, Lchz;->M:Lchz;

    .line 406
    .line 407
    goto/16 :goto_3

    .line 408
    .line 409
    :pswitch_44
    sget-object v7, Lchz;->L:Lchz;

    .line 410
    .line 411
    goto/16 :goto_3

    .line 412
    .line 413
    :pswitch_45
    sget-object v7, Lchz;->K:Lchz;

    .line 414
    .line 415
    goto :goto_3

    .line 416
    :pswitch_46
    sget-object v7, Lchz;->ad:Lchz;

    .line 417
    .line 418
    goto :goto_3

    .line 419
    :pswitch_47
    sget-object v7, Lchz;->J:Lchz;

    .line 420
    .line 421
    goto :goto_3

    .line 422
    :pswitch_48
    sget-object v7, Lchz;->v:Lchz;

    .line 423
    .line 424
    goto :goto_3

    .line 425
    :pswitch_49
    sget-object v7, Lchz;->ae:Lchz;

    .line 426
    .line 427
    goto :goto_3

    .line 428
    :pswitch_4a
    sget-object v7, Lchz;->I:Lchz;

    .line 429
    .line 430
    goto :goto_3

    .line 431
    :pswitch_4b
    sget-object v7, Lchz;->H:Lchz;

    .line 432
    .line 433
    goto :goto_3

    .line 434
    :pswitch_4c
    sget-object v7, Lchz;->G:Lchz;

    .line 435
    .line 436
    goto :goto_3

    .line 437
    :pswitch_4d
    sget-object v7, Lchz;->ao:Lchz;

    .line 438
    .line 439
    goto :goto_3

    .line 440
    :pswitch_4e
    sget-object v7, Lchz;->am:Lchz;

    .line 441
    .line 442
    goto :goto_3

    .line 443
    :pswitch_4f
    sget-object v7, Lchz;->al:Lchz;

    .line 444
    .line 445
    goto :goto_3

    .line 446
    :pswitch_50
    sget-object v7, Lchz;->an:Lchz;

    .line 447
    .line 448
    goto :goto_3

    .line 449
    :pswitch_51
    sget-object v7, Lchz;->F:Lchz;

    .line 450
    .line 451
    goto :goto_3

    .line 452
    :pswitch_52
    sget-object v7, Lchz;->E:Lchz;

    .line 453
    .line 454
    goto :goto_3

    .line 455
    :pswitch_53
    sget-object v7, Lchz;->D:Lchz;

    .line 456
    .line 457
    goto :goto_3

    .line 458
    :pswitch_54
    sget-object v7, Lchz;->C:Lchz;

    .line 459
    .line 460
    goto :goto_3

    .line 461
    :pswitch_55
    sget-object v7, Lchz;->B:Lchz;

    .line 462
    .line 463
    goto :goto_3

    .line 464
    :pswitch_56
    sget-object v7, Lchz;->A:Lchz;

    .line 465
    .line 466
    goto :goto_3

    .line 467
    :pswitch_57
    sget-object v7, Lchz;->b:Lchz;

    .line 468
    .line 469
    goto :goto_3

    .line 470
    :pswitch_58
    sget-object v7, Lchz;->w:Lchz;

    .line 471
    .line 472
    goto :goto_3

    .line 473
    :pswitch_59
    sget-object v7, Lchz;->af:Lchz;

    .line 474
    .line 475
    goto :goto_3

    .line 476
    :pswitch_5a
    sget-object v7, Lchz;->z:Lchz;

    .line 477
    .line 478
    goto :goto_3

    .line 479
    :pswitch_5b
    sget-object v7, Lchz;->y:Lchz;

    .line 480
    .line 481
    goto :goto_3

    .line 482
    :pswitch_5c
    sget-object v7, Lchz;->d:Lchz;

    .line 483
    .line 484
    goto :goto_3

    .line 485
    :pswitch_5d
    sget-object v7, Lchz;->e:Lchz;

    .line 486
    .line 487
    goto :goto_3

    .line 488
    :pswitch_5e
    sget-object v7, Lchz;->a:Lchz;

    .line 489
    .line 490
    :goto_3
    invoke-virtual {v14, v7}, Lcec;->g(Lchz;)V

    .line 491
    .line 492
    .line 493
    iget v5, v5, Lcel;->c:I

    .line 494
    .line 495
    aget v5, v1, v5

    .line 496
    .line 497
    invoke-virtual {v14, v5}, Lcec;->i(F)V

    .line 498
    .line 499
    .line 500
    move-object/from16 v7, p2

    .line 501
    .line 502
    invoke-virtual {v14, v7}, Lcec;->k(Lj$/time/Duration;)V

    .line 503
    .line 504
    .line 505
    move-object/from16 v15, p3

    .line 506
    .line 507
    invoke-virtual {v14, v15}, Lcec;->b(Lj$/time/Duration;)V

    .line 508
    .line 509
    .line 510
    invoke-virtual {v14, v6}, Lcec;->h(Ljava/lang/Float;)V

    .line 511
    .line 512
    .line 513
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 514
    .line 515
    .line 516
    move-result-object v5

    .line 517
    invoke-virtual {v14, v5}, Lcec;->j(Ljava/lang/Integer;)V

    .line 518
    .line 519
    .line 520
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 521
    .line 522
    .line 523
    move-result-object v5

    .line 524
    invoke-virtual {v14, v5}, Lcec;->d(Ljava/lang/Integer;)V

    .line 525
    .line 526
    .line 527
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 528
    .line 529
    .line 530
    move-result-object v5

    .line 531
    invoke-virtual {v14, v5}, Lcec;->f(Ljava/lang/Boolean;)V

    .line 532
    .line 533
    .line 534
    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 535
    .line 536
    .line 537
    move-result-object v5

    .line 538
    invoke-virtual {v14, v5}, Lcec;->l(Ljava/lang/Boolean;)V

    .line 539
    .line 540
    .line 541
    invoke-static {v13}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 542
    .line 543
    .line 544
    move-result-object v5

    .line 545
    invoke-virtual {v14, v5}, Lcec;->e(Ljava/lang/Boolean;)V

    .line 546
    .line 547
    .line 548
    invoke-virtual {v14}, Lcec;->a()Lced;

    .line 549
    .line 550
    .line 551
    move-result-object v5

    .line 552
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 553
    .line 554
    .line 555
    goto/16 :goto_0

    .line 556
    .line 557
    :cond_4
    move-object/from16 v7, p2

    .line 558
    .line 559
    move-object/from16 v15, p3

    .line 560
    .line 561
    float-to-double v10, v6

    .line 562
    const-wide v12, 0x3f847ae147ae147bL    # 0.01

    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    cmpl-double v6, v10, v12

    .line 568
    .line 569
    if-ltz v6, :cond_0

    .line 570
    .line 571
    sget-object v6, Lcek;->b:Llph;

    .line 572
    .line 573
    invoke-virtual {v6}, Llns;->e()Lloq;

    .line 574
    .line 575
    .line 576
    move-result-object v6

    .line 577
    check-cast v6, Llpe;

    .line 578
    .line 579
    const-string v8, "VocalBurstSoundRecognizer.java"

    .line 580
    .line 581
    const-string v10, "com/google/android/apps/miphone/aiai/captions/audio/soundrecognition/ecimpl/VocalBurstSoundRecognizer"

    .line 582
    .line 583
    const-string v11, "convertToLabeledScores"

    .line 584
    .line 585
    const/16 v12, 0xa6

    .line 586
    .line 587
    invoke-interface {v6, v10, v11, v12, v8}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 588
    .line 589
    .line 590
    move-result-object v6

    .line 591
    move-object/from16 v16, v6

    .line 592
    .line 593
    check-cast v16, Llpe;

    .line 594
    .line 595
    iget v6, v5, Lcel;->d:I

    .line 596
    .line 597
    invoke-static {v6}, Lwr;->p(I)I

    .line 598
    .line 599
    .line 600
    move-result v6

    .line 601
    if-nez v6, :cond_5

    .line 602
    .line 603
    goto :goto_4

    .line 604
    :cond_5
    move v9, v6

    .line 605
    :goto_4
    iget v6, v5, Lcel;->c:I

    .line 606
    .line 607
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 608
    .line 609
    .line 610
    move-result-object v19

    .line 611
    iget v6, v5, Lcel;->c:I

    .line 612
    .line 613
    aget v6, v1, v6

    .line 614
    .line 615
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 616
    .line 617
    .line 618
    move-result-object v20

    .line 619
    iget v5, v5, Lcel;->e:F

    .line 620
    .line 621
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 622
    .line 623
    .line 624
    move-result-object v21

    .line 625
    const-string v17, "VocalBurstSoundRecognizer: low confidence label = %s, index = %s, score = %s, threshold = %s"

    .line 626
    .line 627
    invoke-static {v9}, Lwr;->o(I)Ljava/lang/String;

    .line 628
    .line 629
    .line 630
    move-result-object v18

    .line 631
    invoke-interface/range {v16 .. v21}, Llpe;->L(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 632
    .line 633
    .line 634
    goto/16 :goto_0

    .line 635
    .line 636
    :cond_6
    invoke-static {v4, v3}, Lcee;->a(Ljava/util/Collection;Lj$/util/Optional;)Lcee;

    .line 637
    .line 638
    .line 639
    move-result-object v0

    .line 640
    return-object v0

    .line 641
    :catchall_0
    move-exception v0

    .line 642
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 643
    throw v0

    .line 644
    nop

    .line 645
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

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
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_5e
        :pswitch_5d
        :pswitch_5c
        :pswitch_5b
        :pswitch_5a
        :pswitch_59
        :pswitch_58
        :pswitch_57
        :pswitch_56
        :pswitch_55
        :pswitch_54
        :pswitch_53
        :pswitch_30
        :pswitch_52
        :pswitch_51
        :pswitch_50
        :pswitch_4f
        :pswitch_4e
        :pswitch_4d
        :pswitch_4c
        :pswitch_4b
        :pswitch_4a
        :pswitch_49
        :pswitch_48
        :pswitch_47
        :pswitch_46
        :pswitch_45
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
    .end packed-switch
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
    .line 1833
    .line 1834
    .line 1835
    .line 1836
    .line 1837
    .line 1838
    .line 1839
    .line 1840
    .line 1841
    .line 1842
    .line 1843
    .line 1844
    .line 1845
    .line 1846
    .line 1847
    .line 1848
    .line 1849
    .line 1850
    .line 1851
    .line 1852
    .line 1853
    .line 1854
    .line 1855
    .line 1856
    .line 1857
    .line 1858
    .line 1859
    .line 1860
    .line 1861
    .line 1862
    .line 1863
    .line 1864
    .line 1865
    .line 1866
    .line 1867
    .line 1868
    .line 1869
    .line 1870
    .line 1871
    .line 1872
    .line 1873
    .line 1874
    .line 1875
    .line 1876
    .line 1877
    .line 1878
    .line 1879
    .line 1880
    .line 1881
    .line 1882
    .line 1883
    .line 1884
    .line 1885
    .line 1886
    .line 1887
    .line 1888
    .line 1889
    .line 1890
    .line 1891
    .line 1892
    .line 1893
    .line 1894
    .line 1895
    .line 1896
    .line 1897
    .line 1898
    .line 1899
    .line 1900
    .line 1901
    .line 1902
    .line 1903
    .line 1904
    .line 1905
    .line 1906
    .line 1907
    .line 1908
    .line 1909
    .line 1910
    .line 1911
    .line 1912
    .line 1913
    .line 1914
    .line 1915
    .line 1916
    .line 1917
    .line 1918
    .line 1919
    .line 1920
    .line 1921
    .line 1922
    .line 1923
    .line 1924
    .line 1925
    .line 1926
    .line 1927
    .line 1928
    .line 1929
    .line 1930
    .line 1931
    .line 1932
    .line 1933
    .line 1934
    .line 1935
    .line 1936
    .line 1937
    .line 1938
    .line 1939
    .line 1940
    .line 1941
    .line 1942
    .line 1943
    .line 1944
    .line 1945
    .line 1946
    .line 1947
    .line 1948
    .line 1949
    .line 1950
    .line 1951
    .line 1952
    .line 1953
    .line 1954
    .line 1955
    .line 1956
    .line 1957
    .line 1958
    .line 1959
    .line 1960
    .line 1961
    .line 1962
    .line 1963
    .line 1964
    .line 1965
    .line 1966
    .line 1967
    .line 1968
    .line 1969
    .line 1970
    .line 1971
    .line 1972
    .line 1973
    .line 1974
    .line 1975
    .line 1976
    .line 1977
    .line 1978
    .line 1979
    .line 1980
    .line 1981
    .line 1982
    .line 1983
    .line 1984
    .line 1985
    .line 1986
    .line 1987
    .line 1988
    .line 1989
    .line 1990
    .line 1991
    .line 1992
    .line 1993
    .line 1994
    .line 1995
    .line 1996
    .line 1997
    .line 1998
    .line 1999
    .line 2000
    .line 2001
    .line 2002
    .line 2003
    .line 2004
    .line 2005
    .line 2006
    .line 2007
    .line 2008
    .line 2009
    .line 2010
    .line 2011
    .line 2012
    .line 2013
    .line 2014
    .line 2015
    .line 2016
    .line 2017
    .line 2018
    .line 2019
    .line 2020
    .line 2021
    .line 2022
    .line 2023
    .line 2024
    .line 2025
    .line 2026
    .line 2027
    .line 2028
    .line 2029
    .line 2030
    .line 2031
    .line 2032
    .line 2033
    .line 2034
    .line 2035
    .line 2036
    .line 2037
    .line 2038
    .line 2039
    .line 2040
    .line 2041
    .line 2042
    .line 2043
    .line 2044
    .line 2045
    .line 2046
    .line 2047
    .line 2048
    .line 2049
    .line 2050
    .line 2051
    .line 2052
    .line 2053
    .line 2054
    .line 2055
    .line 2056
    .line 2057
    .line 2058
    .line 2059
    .line 2060
    .line 2061
    .line 2062
    .line 2063
    .line 2064
    .line 2065
    .line 2066
    .line 2067
    .line 2068
    .line 2069
    .line 2070
    .line 2071
    .line 2072
    .line 2073
    .line 2074
    .line 2075
    .line 2076
    .line 2077
    .line 2078
    .line 2079
    .line 2080
    .line 2081
    .line 2082
    .line 2083
    .line 2084
    .line 2085
    .line 2086
    .line 2087
    .line 2088
    .line 2089
    .line 2090
    .line 2091
    .line 2092
    .line 2093
    .line 2094
    .line 2095
    .line 2096
    .line 2097
    .line 2098
    .line 2099
    .line 2100
    .line 2101
    .line 2102
    .line 2103
    .line 2104
    .line 2105
    .line 2106
    .line 2107
    .line 2108
    .line 2109
    .line 2110
    .line 2111
    .line 2112
    .line 2113
    .line 2114
    .line 2115
    .line 2116
    .line 2117
    .line 2118
    .line 2119
    .line 2120
    .line 2121
    .line 2122
    .line 2123
    .line 2124
    .line 2125
    .line 2126
    .line 2127
    .line 2128
    .line 2129
    .line 2130
    .line 2131
    .line 2132
    .line 2133
    .line 2134
    .line 2135
    .line 2136
    .line 2137
    .line 2138
    .line 2139
    .line 2140
    .line 2141
    .line 2142
    .line 2143
    .line 2144
    .line 2145
    .line 2146
    .line 2147
    .line 2148
    .line 2149
    .line 2150
    .line 2151
    .line 2152
    .line 2153
    .line 2154
    .line 2155
    .line 2156
    .line 2157
    .line 2158
    .line 2159
    .line 2160
    .line 2161
    .line 2162
    .line 2163
    .line 2164
    .line 2165
    .line 2166
    .line 2167
    .line 2168
    .line 2169
    .line 2170
    .line 2171
    .line 2172
    .line 2173
    .line 2174
    .line 2175
    .line 2176
    .line 2177
    .line 2178
    .line 2179
    .line 2180
    .line 2181
    .line 2182
    .line 2183
    .line 2184
    .line 2185
    .line 2186
    .line 2187
    .line 2188
    .line 2189
    .line 2190
    .line 2191
    .line 2192
    .line 2193
    .line 2194
    .line 2195
    .line 2196
    .line 2197
    .line 2198
    .line 2199
    .line 2200
    .line 2201
    .line 2202
    .line 2203
    .line 2204
    .line 2205
    .line 2206
    .line 2207
    .line 2208
    .line 2209
    .line 2210
    .line 2211
    .line 2212
    .line 2213
    .line 2214
    .line 2215
    .line 2216
    .line 2217
    .line 2218
    .line 2219
    .line 2220
    .line 2221
    .line 2222
    .line 2223
    .line 2224
    .line 2225
    .line 2226
    .line 2227
    .line 2228
    .line 2229
    .line 2230
    .line 2231
    .line 2232
    .line 2233
    .line 2234
    .line 2235
    .line 2236
    .line 2237
    .line 2238
    .line 2239
    .line 2240
    .line 2241
    .line 2242
    .line 2243
    .line 2244
    .line 2245
    .line 2246
    .line 2247
    .line 2248
    .line 2249
    .line 2250
    .line 2251
    .line 2252
    .line 2253
    .line 2254
    .line 2255
    .line 2256
    .line 2257
    .line 2258
    .line 2259
    .line 2260
    .line 2261
    .line 2262
    .line 2263
    .line 2264
    .line 2265
    .line 2266
    .line 2267
    .line 2268
    .line 2269
    .line 2270
    .line 2271
    .line 2272
    .line 2273
    .line 2274
    .line 2275
    .line 2276
    .line 2277
    .line 2278
    .line 2279
    .line 2280
    .line 2281
    .line 2282
    .line 2283
    .line 2284
    .line 2285
    .line 2286
    .line 2287
    .line 2288
    .line 2289
    .line 2290
    .line 2291
    .line 2292
    .line 2293
    .line 2294
    .line 2295
    .line 2296
    .line 2297
    .line 2298
    .line 2299
    .line 2300
    .line 2301
    .line 2302
    .line 2303
    .line 2304
    .line 2305
    .line 2306
    .line 2307
    .line 2308
    .line 2309
    .line 2310
    .line 2311
    .line 2312
    .line 2313
    .line 2314
    .line 2315
    .line 2316
    .line 2317
    .line 2318
    .line 2319
    .line 2320
    .line 2321
    .line 2322
    .line 2323
    .line 2324
    .line 2325
    .line 2326
    .line 2327
    .line 2328
    .line 2329
    .line 2330
    .line 2331
    .line 2332
    .line 2333
    .line 2334
    .line 2335
    .line 2336
    .line 2337
    .line 2338
    .line 2339
    .line 2340
    .line 2341
.end method

.method public final declared-synchronized c(Ljava/lang/String;Z)V
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "vb_audio_set_640ms.tflite"

    .line 3
    .line 4
    new-instance v1, Ljava/io/File;

    .line 5
    .line 6
    invoke-direct {v1, p1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v0, Ljava/io/FileInputStream;

    .line 14
    .line 15
    new-instance v1, Ljava/io/File;

    .line 16
    .line 17
    invoke-direct {v1, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {v0, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcek;->f:Ljava/io/FileInputStream;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/io/FileInputStream;->getChannel()Ljava/nio/channels/FileChannel;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {p1}, Lj$/nio/channels/DesugarChannels;->convertMaybeLegacyFileChannelFromLibrary(Ljava/nio/channels/FileChannel;)Ljava/nio/channels/FileChannel;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sget-object v1, Ljava/nio/channels/FileChannel$MapMode;->READ_ONLY:Ljava/nio/channels/FileChannel$MapMode;

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/nio/channels/FileChannel;->size()J

    .line 36
    .line 37
    .line 38
    move-result-wide v4

    .line 39
    const-wide/16 v2, 0x0

    .line 40
    .line 41
    invoke-virtual/range {v0 .. v5}, Ljava/nio/channels/FileChannel;->map(Ljava/nio/channels/FileChannel$MapMode;JJ)Ljava/nio/MappedByteBuffer;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance v0, Lpap;

    .line 46
    .line 47
    invoke-direct {v0}, Lpap;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-static {p1, v0}, Lobr;->bi(Ljava/nio/ByteBuffer;Lpap;)Lpaq;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, Lcek;->g:Lpaq;

    .line 55
    .line 56
    const/4 p1, 0x2

    .line 57
    new-array p1, p1, [I

    .line 58
    .line 59
    const/4 v0, 0x1

    .line 60
    const/16 v1, 0x62

    .line 61
    .line 62
    aput v1, p1, v0

    .line 63
    .line 64
    const/4 v1, 0x0

    .line 65
    aput v0, p1, v1

    .line 66
    .line 67
    sget-object v0, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 68
    .line 69
    invoke-static {v0, p1}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, [[F

    .line 74
    .line 75
    iput-object p1, p0, Lcek;->e:[[F

    .line 76
    .line 77
    iput-boolean p2, p0, Lcek;->c:Z

    .line 78
    .line 79
    sget-object p1, Lcek;->b:Llph;

    .line 80
    .line 81
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    check-cast p1, Llpe;

    .line 86
    .line 87
    const-string p2, "VocalBurstSoundRecognizer.java"

    .line 88
    .line 89
    const-string v0, "com/google/android/apps/miphone/aiai/captions/audio/soundrecognition/ecimpl/VocalBurstSoundRecognizer"

    .line 90
    .line 91
    const-string v1, "initialize"

    .line 92
    .line 93
    const/16 v2, 0x4d

    .line 94
    .line 95
    invoke-interface {p1, v0, v1, v2, p2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    check-cast p1, Llpe;

    .line 100
    .line 101
    const-string p2, "VocalBurstSoundRecognizer initialized"

    .line 102
    .line 103
    invoke-interface {p1, p2}, Llpe;->s(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 104
    .line 105
    .line 106
    monitor-exit p0

    .line 107
    return-void

    .line 108
    :catchall_0
    move-exception p1

    .line 109
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 110
    throw p1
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
.end method

.method public final declared-synchronized close()V
    .locals 8

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcek;->d:Ljava/lang/Object;

    .line 3
    .line 4
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 5
    :try_start_1
    iget-object v1, p0, Lcek;->g:Lpaq;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Lpaq;->close()V

    .line 10
    .line 11
    .line 12
    :cond_0
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    :try_start_2
    iget-object v0, p0, Lcek;->f:Ljava/io/FileInputStream;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/io/FileInputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 18
    .line 19
    .line 20
    monitor-exit p0

    .line 21
    return-void

    .line 22
    :cond_1
    monitor-exit p0

    .line 23
    return-void

    .line 24
    :catch_0
    move-exception v0

    .line 25
    move-object v7, v0

    .line 26
    :try_start_3
    sget-object v0, Lcek;->b:Llph;

    .line 27
    .line 28
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const-string v2, "Failed to close model input stream"

    .line 33
    .line 34
    const-string v6, "VocalBurstSoundRecognizer.java"

    .line 35
    .line 36
    const-string v3, "com/google/android/apps/miphone/aiai/captions/audio/soundrecognition/ecimpl/VocalBurstSoundRecognizer"

    .line 37
    .line 38
    const-string v4, "close"

    .line 39
    .line 40
    const/16 v5, 0x77

    .line 41
    .line 42
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 43
    .line 44
    .line 45
    monitor-exit p0

    .line 46
    return-void

    .line 47
    :catchall_0
    move-exception v1

    .line 48
    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 49
    :try_start_5
    throw v1

    .line 50
    :catchall_1
    move-exception v0

    .line 51
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 52
    throw v0
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final d(Ljava/lang/String;)Z
    .locals 1

    .line 1
    new-instance p0, Ljava/io/File;

    .line 2
    .line 3
    const-string v0, "vb_audio_set_640ms.tflite"

    .line 4
    .line 5
    invoke-direct {p0, p1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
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
