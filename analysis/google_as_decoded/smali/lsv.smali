.class public final Llsv;
.super Llsq;
.source "PG"


# static fields
.field public static final a:Llta;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Llsv;

    .line 2
    .line 3
    invoke-direct {v0}, Llsv;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Llsv;->a:Llta;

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
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Llsq;-><init>([B)V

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
.end method

.method private static d(JJJ)J
    .locals 3

    .line 1
    xor-long/2addr p0, p2

    .line 2
    mul-long/2addr p0, p4

    .line 3
    const/16 v0, 0x2f

    .line 4
    .line 5
    ushr-long v1, p0, v0

    .line 6
    .line 7
    xor-long/2addr p0, v1

    .line 8
    xor-long/2addr p0, p2

    .line 9
    mul-long/2addr p0, p4

    .line 10
    ushr-long p2, p0, v0

    .line 11
    .line 12
    xor-long/2addr p0, p2

    .line 13
    mul-long/2addr p0, p4

    .line 14
    return-wide p0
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

.method private static e(J)J
    .locals 2

    .line 1
    const/16 v0, 0x2f

    .line 2
    .line 3
    ushr-long v0, p0, v0

    .line 4
    .line 5
    xor-long/2addr p0, v0

    .line 6
    return-wide p0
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

.method private static f([BIJJ[J)V
    .locals 6

    .line 1
    invoke-static {p0, p1}, Llti;->b([BI)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    add-long/2addr p2, v0

    .line 6
    add-long/2addr p4, p2

    .line 7
    add-int/lit8 v0, p1, 0x18

    .line 8
    .line 9
    add-int/lit8 v1, p1, 0x10

    .line 10
    .line 11
    add-int/lit8 p1, p1, 0x8

    .line 12
    .line 13
    invoke-static {p0, p1}, Llti;->b([BI)J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    invoke-static {p0, v1}, Llti;->b([BI)J

    .line 18
    .line 19
    .line 20
    move-result-wide v4

    .line 21
    invoke-static {p0, v0}, Llti;->b([BI)J

    .line 22
    .line 23
    .line 24
    move-result-wide p0

    .line 25
    add-long/2addr p4, p0

    .line 26
    add-long/2addr v2, p2

    .line 27
    add-long/2addr v2, v4

    .line 28
    const/16 v0, 0x15

    .line 29
    .line 30
    invoke-static {p4, p5, v0}, Ljava/lang/Long;->rotateRight(JI)J

    .line 31
    .line 32
    .line 33
    move-result-wide p4

    .line 34
    const/16 v0, 0x2c

    .line 35
    .line 36
    invoke-static {v2, v3, v0}, Ljava/lang/Long;->rotateRight(JI)J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    add-long/2addr p4, v0

    .line 41
    const/4 v0, 0x0

    .line 42
    add-long/2addr v2, p0

    .line 43
    aput-wide v2, p6, v0

    .line 44
    .line 45
    add-long/2addr p4, p2

    .line 46
    const/4 p0, 0x1

    .line 47
    aput-wide p4, p6, p0

    .line 48
    .line 49
    return-void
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


# virtual methods
.method public final b([BI)Llsz;
    .locals 38

    .line 1
    move-object/from16 v7, p1

    .line 2
    .line 3
    move/from16 v8, p2

    .line 4
    .line 5
    array-length v0, v7

    .line 6
    const/4 v9, 0x0

    .line 7
    invoke-static {v9, v8, v0}, Lhgz;->al(III)V

    .line 8
    .line 9
    .line 10
    const/16 v0, 0x20

    .line 11
    .line 12
    const-wide v10, -0x3c5a37a36834ced9L    # -7.8480313857871552E17

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    const/16 v12, 0x25

    .line 18
    .line 19
    const/16 v1, 0x12

    .line 20
    .line 21
    const/16 v2, 0x1e

    .line 22
    .line 23
    const/16 v3, 0x2b

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    const/16 v5, 0x10

    .line 27
    .line 28
    const/16 v6, 0x8

    .line 29
    .line 30
    const-wide v13, -0x4b6d499041670d8dL    # -1.9079014105469082E-55

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    const-wide v15, -0x651e95c4d06fbfb1L    # -3.35749372464804E-179

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    if-gt v8, v0, :cond_3

    .line 41
    .line 42
    if-gt v8, v5, :cond_2

    .line 43
    .line 44
    if-lt v8, v6, :cond_0

    .line 45
    .line 46
    int-to-long v0, v8

    .line 47
    add-long/2addr v0, v0

    .line 48
    add-long/2addr v0, v15

    .line 49
    invoke-static {v7, v9}, Llti;->b([BI)J

    .line 50
    .line 51
    .line 52
    move-result-wide v2

    .line 53
    add-long/2addr v2, v15

    .line 54
    add-int/lit8 v4, v8, -0x8

    .line 55
    .line 56
    invoke-static {v7, v4}, Llti;->b([BI)J

    .line 57
    .line 58
    .line 59
    move-result-wide v4

    .line 60
    invoke-static {v4, v5, v12}, Ljava/lang/Long;->rotateRight(JI)J

    .line 61
    .line 62
    .line 63
    move-result-wide v6

    .line 64
    mul-long/2addr v6, v0

    .line 65
    const/16 v8, 0x19

    .line 66
    .line 67
    invoke-static {v2, v3, v8}, Ljava/lang/Long;->rotateRight(JI)J

    .line 68
    .line 69
    .line 70
    move-result-wide v8

    .line 71
    add-long/2addr v8, v4

    .line 72
    add-long/2addr v2, v6

    .line 73
    mul-long v4, v8, v0

    .line 74
    .line 75
    move-wide v6, v0

    .line 76
    invoke-static/range {v2 .. v7}, Llsv;->d(JJJ)J

    .line 77
    .line 78
    .line 79
    move-result-wide v15

    .line 80
    goto/16 :goto_0

    .line 81
    .line 82
    :cond_0
    const/4 v0, 0x4

    .line 83
    if-lt v8, v0, :cond_1

    .line 84
    .line 85
    add-int v0, v8, v8

    .line 86
    .line 87
    int-to-long v0, v0

    .line 88
    add-long/2addr v0, v15

    .line 89
    invoke-static {v7, v9}, Llti;->a([BI)I

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    int-to-long v2, v2

    .line 94
    add-int/lit8 v4, v8, -0x4

    .line 95
    .line 96
    invoke-static {v7, v4}, Llti;->a([BI)I

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    int-to-long v4, v4

    .line 101
    int-to-long v6, v8

    .line 102
    const-wide v8, 0xffffffffL

    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    and-long/2addr v2, v8

    .line 108
    const/4 v10, 0x3

    .line 109
    shl-long/2addr v2, v10

    .line 110
    add-long/2addr v2, v6

    .line 111
    and-long/2addr v4, v8

    .line 112
    move-wide v6, v0

    .line 113
    invoke-static/range {v2 .. v7}, Llsv;->d(JJJ)J

    .line 114
    .line 115
    .line 116
    move-result-wide v15

    .line 117
    goto/16 :goto_0

    .line 118
    .line 119
    :cond_1
    if-lez v8, :cond_4

    .line 120
    .line 121
    aget-byte v0, v7, v9

    .line 122
    .line 123
    shr-int/lit8 v1, v8, 0x1

    .line 124
    .line 125
    aget-byte v1, v7, v1

    .line 126
    .line 127
    add-int/lit8 v2, v8, -0x1

    .line 128
    .line 129
    aget-byte v2, v7, v2

    .line 130
    .line 131
    and-int/lit16 v0, v0, 0xff

    .line 132
    .line 133
    and-int/lit16 v1, v1, 0xff

    .line 134
    .line 135
    shl-int/2addr v1, v6

    .line 136
    and-int/lit16 v2, v2, 0xff

    .line 137
    .line 138
    add-int/2addr v0, v1

    .line 139
    int-to-long v0, v0

    .line 140
    mul-long/2addr v0, v15

    .line 141
    shl-int/2addr v2, v4

    .line 142
    add-int/2addr v2, v8

    .line 143
    int-to-long v2, v2

    .line 144
    mul-long/2addr v2, v10

    .line 145
    xor-long/2addr v0, v2

    .line 146
    invoke-static {v0, v1}, Llsv;->e(J)J

    .line 147
    .line 148
    .line 149
    move-result-wide v0

    .line 150
    mul-long/2addr v15, v0

    .line 151
    goto/16 :goto_0

    .line 152
    .line 153
    :cond_2
    invoke-static {v7, v9}, Llti;->b([BI)J

    .line 154
    .line 155
    .line 156
    move-result-wide v4

    .line 157
    mul-long/2addr v4, v13

    .line 158
    invoke-static {v7, v6}, Llti;->b([BI)J

    .line 159
    .line 160
    .line 161
    move-result-wide v9

    .line 162
    add-int/lit8 v0, v8, -0x8

    .line 163
    .line 164
    invoke-static {v7, v0}, Llti;->b([BI)J

    .line 165
    .line 166
    .line 167
    move-result-wide v11

    .line 168
    int-to-long v13, v8

    .line 169
    add-long/2addr v13, v13

    .line 170
    add-long v21, v13, v15

    .line 171
    .line 172
    mul-long v11, v11, v21

    .line 173
    .line 174
    add-int/lit8 v0, v8, -0x10

    .line 175
    .line 176
    invoke-static {v7, v0}, Llti;->b([BI)J

    .line 177
    .line 178
    .line 179
    move-result-wide v6

    .line 180
    mul-long/2addr v6, v15

    .line 181
    add-long v13, v4, v9

    .line 182
    .line 183
    invoke-static {v13, v14, v3}, Ljava/lang/Long;->rotateRight(JI)J

    .line 184
    .line 185
    .line 186
    move-result-wide v13

    .line 187
    invoke-static {v11, v12, v2}, Ljava/lang/Long;->rotateRight(JI)J

    .line 188
    .line 189
    .line 190
    move-result-wide v2

    .line 191
    add-long/2addr v13, v2

    .line 192
    add-long/2addr v9, v15

    .line 193
    invoke-static {v9, v10, v1}, Ljava/lang/Long;->rotateRight(JI)J

    .line 194
    .line 195
    .line 196
    move-result-wide v0

    .line 197
    add-long/2addr v4, v0

    .line 198
    add-long v17, v13, v6

    .line 199
    .line 200
    add-long v19, v4, v11

    .line 201
    .line 202
    invoke-static/range {v17 .. v22}, Llsv;->d(JJJ)J

    .line 203
    .line 204
    .line 205
    move-result-wide v15

    .line 206
    goto :goto_0

    .line 207
    :cond_3
    const/16 v0, 0x40

    .line 208
    .line 209
    if-gt v8, v0, :cond_5

    .line 210
    .line 211
    invoke-static {v7, v9}, Llti;->b([BI)J

    .line 212
    .line 213
    .line 214
    move-result-wide v9

    .line 215
    mul-long/2addr v9, v15

    .line 216
    invoke-static {v7, v6}, Llti;->b([BI)J

    .line 217
    .line 218
    .line 219
    move-result-wide v11

    .line 220
    add-int/lit8 v0, v8, -0x8

    .line 221
    .line 222
    invoke-static {v7, v0}, Llti;->b([BI)J

    .line 223
    .line 224
    .line 225
    move-result-wide v13

    .line 226
    int-to-long v5, v8

    .line 227
    add-long/2addr v5, v5

    .line 228
    add-long v4, v5, v15

    .line 229
    .line 230
    mul-long/2addr v13, v4

    .line 231
    add-int/lit8 v0, v8, -0x10

    .line 232
    .line 233
    invoke-static {v7, v0}, Llti;->b([BI)J

    .line 234
    .line 235
    .line 236
    move-result-wide v17

    .line 237
    mul-long v17, v17, v15

    .line 238
    .line 239
    move-wide/from16 v23, v4

    .line 240
    .line 241
    add-long v4, v9, v11

    .line 242
    .line 243
    invoke-static {v4, v5, v3}, Ljava/lang/Long;->rotateRight(JI)J

    .line 244
    .line 245
    .line 246
    move-result-wide v4

    .line 247
    invoke-static {v13, v14, v2}, Ljava/lang/Long;->rotateRight(JI)J

    .line 248
    .line 249
    .line 250
    move-result-wide v19

    .line 251
    add-long v4, v4, v19

    .line 252
    .line 253
    add-long/2addr v11, v15

    .line 254
    invoke-static {v11, v12, v1}, Ljava/lang/Long;->rotateRight(JI)J

    .line 255
    .line 256
    .line 257
    move-result-wide v11

    .line 258
    add-long/2addr v11, v9

    .line 259
    const/16 v0, 0x10

    .line 260
    .line 261
    invoke-static {v7, v0}, Llti;->b([BI)J

    .line 262
    .line 263
    .line 264
    move-result-wide v15

    .line 265
    mul-long v15, v15, v23

    .line 266
    .line 267
    const/16 v0, 0x18

    .line 268
    .line 269
    invoke-static {v7, v0}, Llti;->b([BI)J

    .line 270
    .line 271
    .line 272
    move-result-wide v25

    .line 273
    add-int/lit8 v0, v8, -0x20

    .line 274
    .line 275
    invoke-static {v7, v0}, Llti;->b([BI)J

    .line 276
    .line 277
    .line 278
    move-result-wide v19

    .line 279
    add-long v17, v4, v17

    .line 280
    .line 281
    add-long v4, v17, v19

    .line 282
    .line 283
    add-int/lit8 v0, v8, -0x18

    .line 284
    .line 285
    invoke-static {v7, v0}, Llti;->b([BI)J

    .line 286
    .line 287
    .line 288
    move-result-wide v6

    .line 289
    add-long v19, v11, v13

    .line 290
    .line 291
    move-wide/from16 v21, v23

    .line 292
    .line 293
    invoke-static/range {v17 .. v22}, Llsv;->d(JJJ)J

    .line 294
    .line 295
    .line 296
    move-result-wide v11

    .line 297
    add-long/2addr v11, v6

    .line 298
    add-long v6, v15, v25

    .line 299
    .line 300
    invoke-static {v6, v7, v3}, Ljava/lang/Long;->rotateRight(JI)J

    .line 301
    .line 302
    .line 303
    move-result-wide v6

    .line 304
    mul-long v4, v4, v23

    .line 305
    .line 306
    invoke-static {v4, v5, v2}, Ljava/lang/Long;->rotateRight(JI)J

    .line 307
    .line 308
    .line 309
    move-result-wide v2

    .line 310
    add-long/2addr v6, v2

    .line 311
    add-long v2, v25, v9

    .line 312
    .line 313
    invoke-static {v2, v3, v1}, Ljava/lang/Long;->rotateRight(JI)J

    .line 314
    .line 315
    .line 316
    move-result-wide v0

    .line 317
    add-long/2addr v15, v0

    .line 318
    mul-long v11, v11, v23

    .line 319
    .line 320
    add-long v17, v6, v11

    .line 321
    .line 322
    add-long v19, v15, v4

    .line 323
    .line 324
    invoke-static/range {v17 .. v22}, Llsv;->d(JJJ)J

    .line 325
    .line 326
    .line 327
    move-result-wide v15

    .line 328
    :cond_4
    :goto_0
    move-wide v0, v15

    .line 329
    goto/16 :goto_2

    .line 330
    .line 331
    :cond_5
    new-array v6, v4, [J

    .line 332
    .line 333
    new-array v4, v4, [J

    .line 334
    .line 335
    invoke-static {v7, v9}, Llti;->b([BI)J

    .line 336
    .line 337
    .line 338
    move-result-wide v1

    .line 339
    const-wide v17, 0x1529cba0ca458ffL

    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    add-long v1, v1, v17

    .line 345
    .line 346
    const-wide v17, -0x6e6c7825ddf69423L    # -5.27643297140616E-224

    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    invoke-static/range {v17 .. v18}, Llsv;->e(J)J

    .line 352
    .line 353
    .line 354
    move-result-wide v17

    .line 355
    mul-long v17, v17, v15

    .line 356
    .line 357
    const-wide v15, 0x226bb95b4e64b6d4L    # 7.104748899679321E-143

    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    move/from16 v19, v9

    .line 363
    .line 364
    :goto_1
    add-int/lit8 v20, v8, -0x1

    .line 365
    .line 366
    shr-int/lit8 v3, v20, 0x6

    .line 367
    .line 368
    mul-int/lit8 v5, v3, 0x40

    .line 369
    .line 370
    aget-wide v21, v6, v9

    .line 371
    .line 372
    add-long/2addr v1, v15

    .line 373
    add-long v1, v1, v21

    .line 374
    .line 375
    add-int/lit8 v3, v19, 0x8

    .line 376
    .line 377
    invoke-static {v7, v3}, Llti;->b([BI)J

    .line 378
    .line 379
    .line 380
    move-result-wide v21

    .line 381
    add-long v1, v1, v21

    .line 382
    .line 383
    invoke-static {v1, v2, v12}, Ljava/lang/Long;->rotateRight(JI)J

    .line 384
    .line 385
    .line 386
    move-result-wide v1

    .line 387
    mul-long/2addr v1, v13

    .line 388
    const/16 v21, 0x1

    .line 389
    .line 390
    aget-wide v22, v6, v21

    .line 391
    .line 392
    add-long v15, v15, v22

    .line 393
    .line 394
    add-int/lit8 v3, v19, 0x30

    .line 395
    .line 396
    invoke-static {v7, v3}, Llti;->b([BI)J

    .line 397
    .line 398
    .line 399
    move-result-wide v22

    .line 400
    add-long v10, v15, v22

    .line 401
    .line 402
    const/16 v15, 0x2a

    .line 403
    .line 404
    invoke-static {v10, v11, v15}, Ljava/lang/Long;->rotateRight(JI)J

    .line 405
    .line 406
    .line 407
    move-result-wide v10

    .line 408
    mul-long/2addr v10, v13

    .line 409
    aget-wide v22, v4, v21

    .line 410
    .line 411
    xor-long v22, v1, v22

    .line 412
    .line 413
    aget-wide v1, v6, v9

    .line 414
    .line 415
    add-int/lit8 v3, v19, 0x28

    .line 416
    .line 417
    invoke-static {v7, v3}, Llti;->b([BI)J

    .line 418
    .line 419
    .line 420
    move-result-wide v26

    .line 421
    add-long v26, v1, v26

    .line 422
    .line 423
    aget-wide v1, v4, v9

    .line 424
    .line 425
    add-long v1, v17, v1

    .line 426
    .line 427
    const/16 v3, 0x21

    .line 428
    .line 429
    invoke-static {v1, v2, v3}, Ljava/lang/Long;->rotateRight(JI)J

    .line 430
    .line 431
    .line 432
    move-result-wide v1

    .line 433
    mul-long v16, v1, v13

    .line 434
    .line 435
    aget-wide v1, v6, v21

    .line 436
    .line 437
    mul-long v28, v1, v13

    .line 438
    .line 439
    aget-wide v1, v4, v9

    .line 440
    .line 441
    add-long v30, v22, v1

    .line 442
    .line 443
    move/from16 v18, v0

    .line 444
    .line 445
    move-object/from16 v0, p1

    .line 446
    .line 447
    move/from16 v1, v19

    .line 448
    .line 449
    move-wide/from16 v2, v28

    .line 450
    .line 451
    move-object/from16 v28, v4

    .line 452
    .line 453
    move v15, v5

    .line 454
    move-wide/from16 v4, v30

    .line 455
    .line 456
    move-object/from16 v29, v6

    .line 457
    .line 458
    invoke-static/range {v0 .. v6}, Llsv;->f([BIJJ[J)V

    .line 459
    .line 460
    .line 461
    add-int/lit8 v1, v19, 0x20

    .line 462
    .line 463
    aget-wide v2, v28, v21

    .line 464
    .line 465
    add-long v2, v16, v2

    .line 466
    .line 467
    add-int/lit8 v0, v19, 0x10

    .line 468
    .line 469
    invoke-static {v7, v0}, Llti;->b([BI)J

    .line 470
    .line 471
    .line 472
    move-result-wide v4

    .line 473
    add-long v10, v10, v26

    .line 474
    .line 475
    add-long/2addr v4, v10

    .line 476
    move-object/from16 v0, p1

    .line 477
    .line 478
    move-object/from16 v6, v28

    .line 479
    .line 480
    invoke-static/range {v0 .. v6}, Llsv;->f([BIJJ[J)V

    .line 481
    .line 482
    .line 483
    add-int/lit8 v0, v19, 0x40

    .line 484
    .line 485
    if-ne v0, v15, :cond_6

    .line 486
    .line 487
    and-int/lit8 v0, v20, 0x3f

    .line 488
    .line 489
    add-int v8, v15, v0

    .line 490
    .line 491
    const-wide/16 v1, 0xff

    .line 492
    .line 493
    and-long v1, v22, v1

    .line 494
    .line 495
    add-long/2addr v1, v1

    .line 496
    add-long/2addr v13, v1

    .line 497
    aget-wide v1, v28, v9

    .line 498
    .line 499
    int-to-long v3, v0

    .line 500
    add-long/2addr v1, v3

    .line 501
    aget-wide v3, v29, v9

    .line 502
    .line 503
    add-long/2addr v3, v1

    .line 504
    aput-wide v3, v29, v9

    .line 505
    .line 506
    add-long/2addr v1, v3

    .line 507
    aput-wide v1, v28, v9

    .line 508
    .line 509
    add-long v16, v16, v10

    .line 510
    .line 511
    add-int/lit8 v1, v8, -0x3f

    .line 512
    .line 513
    add-int/lit8 v0, v8, -0x37

    .line 514
    .line 515
    invoke-static {v7, v0}, Llti;->b([BI)J

    .line 516
    .line 517
    .line 518
    move-result-wide v5

    .line 519
    add-long v16, v16, v3

    .line 520
    .line 521
    add-long v2, v16, v5

    .line 522
    .line 523
    invoke-static {v2, v3, v12}, Ljava/lang/Long;->rotateRight(JI)J

    .line 524
    .line 525
    .line 526
    move-result-wide v2

    .line 527
    mul-long/2addr v2, v13

    .line 528
    aget-wide v4, v29, v21

    .line 529
    .line 530
    add-long/2addr v10, v4

    .line 531
    add-int/lit8 v0, v8, -0xf

    .line 532
    .line 533
    invoke-static {v7, v0}, Llti;->b([BI)J

    .line 534
    .line 535
    .line 536
    move-result-wide v4

    .line 537
    add-long/2addr v10, v4

    .line 538
    const/16 v0, 0x2a

    .line 539
    .line 540
    invoke-static {v10, v11, v0}, Ljava/lang/Long;->rotateRight(JI)J

    .line 541
    .line 542
    .line 543
    move-result-wide v4

    .line 544
    mul-long v10, v4, v13

    .line 545
    .line 546
    aget-wide v4, v28, v21

    .line 547
    .line 548
    const-wide/16 v15, 0x9

    .line 549
    .line 550
    mul-long/2addr v4, v15

    .line 551
    aget-wide v17, v29, v9

    .line 552
    .line 553
    mul-long v17, v17, v15

    .line 554
    .line 555
    add-int/lit8 v0, v8, -0x17

    .line 556
    .line 557
    invoke-static {v7, v0}, Llti;->b([BI)J

    .line 558
    .line 559
    .line 560
    move-result-wide v15

    .line 561
    add-long v17, v17, v15

    .line 562
    .line 563
    aget-wide v15, v28, v9

    .line 564
    .line 565
    move-wide/from16 v19, v10

    .line 566
    .line 567
    add-long v9, v22, v15

    .line 568
    .line 569
    const/16 v0, 0x21

    .line 570
    .line 571
    invoke-static {v9, v10, v0}, Ljava/lang/Long;->rotateRight(JI)J

    .line 572
    .line 573
    .line 574
    move-result-wide v9

    .line 575
    mul-long/2addr v9, v13

    .line 576
    aget-wide v11, v29, v21

    .line 577
    .line 578
    mul-long/2addr v11, v13

    .line 579
    const/4 v0, 0x0

    .line 580
    aget-wide v15, v28, v0

    .line 581
    .line 582
    xor-long v22, v2, v4

    .line 583
    .line 584
    add-long v4, v22, v15

    .line 585
    .line 586
    move-object/from16 v0, p1

    .line 587
    .line 588
    move-wide v2, v11

    .line 589
    move-object/from16 v6, v29

    .line 590
    .line 591
    invoke-static/range {v0 .. v6}, Llsv;->f([BIJJ[J)V

    .line 592
    .line 593
    .line 594
    add-int/lit8 v1, v8, -0x1f

    .line 595
    .line 596
    aget-wide v2, v28, v21

    .line 597
    .line 598
    add-long/2addr v2, v9

    .line 599
    add-int/lit8 v8, v8, -0x2f

    .line 600
    .line 601
    invoke-static {v7, v8}, Llti;->b([BI)J

    .line 602
    .line 603
    .line 604
    move-result-wide v4

    .line 605
    add-long v11, v19, v17

    .line 606
    .line 607
    add-long/2addr v4, v11

    .line 608
    move-object/from16 v6, v28

    .line 609
    .line 610
    invoke-static/range {v0 .. v6}, Llsv;->f([BIJJ[J)V

    .line 611
    .line 612
    .line 613
    const/4 v1, 0x0

    .line 614
    aget-wide v32, v29, v1

    .line 615
    .line 616
    aget-wide v34, v28, v1

    .line 617
    .line 618
    move-wide/from16 v36, v13

    .line 619
    .line 620
    invoke-static/range {v32 .. v37}, Llsv;->d(JJJ)J

    .line 621
    .line 622
    .line 623
    move-result-wide v0

    .line 624
    aget-wide v32, v29, v21

    .line 625
    .line 626
    aget-wide v34, v28, v21

    .line 627
    .line 628
    invoke-static/range {v32 .. v37}, Llsv;->d(JJJ)J

    .line 629
    .line 630
    .line 631
    move-result-wide v2

    .line 632
    invoke-static {v11, v12}, Llsv;->e(J)J

    .line 633
    .line 634
    .line 635
    move-result-wide v4

    .line 636
    const-wide v19, -0x3c5a37a36834ced9L    # -7.8480313857871552E17

    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    mul-long v4, v4, v19

    .line 642
    .line 643
    add-long/2addr v0, v4

    .line 644
    add-long v32, v0, v22

    .line 645
    .line 646
    add-long v34, v2, v9

    .line 647
    .line 648
    invoke-static/range {v32 .. v37}, Llsv;->d(JJJ)J

    .line 649
    .line 650
    .line 651
    move-result-wide v15

    .line 652
    goto/16 :goto_0

    .line 653
    .line 654
    :goto_2
    sget v2, Llsz;->b:I

    .line 655
    .line 656
    new-instance v2, Llsy;

    .line 657
    .line 658
    invoke-direct {v2, v0, v1}, Llsy;-><init>(J)V

    .line 659
    .line 660
    .line 661
    return-object v2

    .line 662
    :cond_6
    move/from16 v19, v0

    .line 663
    .line 664
    move-wide/from16 v1, v16

    .line 665
    .line 666
    move/from16 v0, v18

    .line 667
    .line 668
    move-wide/from16 v17, v22

    .line 669
    .line 670
    move-object/from16 v4, v28

    .line 671
    .line 672
    move-object/from16 v6, v29

    .line 673
    .line 674
    move-wide v15, v10

    .line 675
    const-wide v10, -0x3c5a37a36834ced9L    # -7.8480313857871552E17

    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    goto/16 :goto_1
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

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Hashing.farmHashFingerprint64()"

    .line 2
    .line 3
    return-object p0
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
