.class public final enum Lnzw;
.super Ljava/lang/Enum;
.source "PG"


# static fields
.field public static final enum a:Lnzw;

.field public static final enum b:Lnzw;

.field public static final enum c:Lnzw;

.field public static final enum d:Lnzw;

.field public static final enum e:Lnzw;

.field public static final enum f:Lnzw;

.field public static final enum g:Lnzw;

.field public static final enum h:Lnzw;

.field public static final enum i:Lnzw;

.field public static final enum j:Lnzw;

.field public static final enum k:Lnzw;

.field public static final enum l:Lnzw;

.field public static final enum m:Lnzw;

.field public static final enum n:Lnzw;

.field public static final enum o:Lnzw;

.field public static final enum p:Lnzw;

.field public static final enum q:Lnzw;

.field public static final enum r:Lnzw;

.field private static final synthetic t:[Lnzw;


# instance fields
.field public final s:I


# direct methods
.method static constructor <clinit>()V
    .locals 22

    .line 1
    new-instance v1, Lnzw;

    .line 2
    .line 3
    move-object v0, v1

    .line 4
    const-string v2, "NO_ERROR"

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v1, v2, v3, v3}, Lnzw;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v1, Lnzw;->a:Lnzw;

    .line 11
    .line 12
    new-instance v2, Lnzw;

    .line 13
    .line 14
    move-object v1, v2

    .line 15
    const-string v3, "PROTOCOL_ERROR"

    .line 16
    .line 17
    const/4 v6, 0x1

    .line 18
    invoke-direct {v2, v3, v6, v6}, Lnzw;-><init>(Ljava/lang/String;II)V

    .line 19
    .line 20
    .line 21
    sput-object v2, Lnzw;->b:Lnzw;

    .line 22
    .line 23
    new-instance v3, Lnzw;

    .line 24
    .line 25
    move-object v2, v3

    .line 26
    const-string v4, "INVALID_STREAM"

    .line 27
    .line 28
    const/4 v7, 0x2

    .line 29
    invoke-direct {v3, v4, v7, v6}, Lnzw;-><init>(Ljava/lang/String;II)V

    .line 30
    .line 31
    .line 32
    sput-object v3, Lnzw;->c:Lnzw;

    .line 33
    .line 34
    new-instance v4, Lnzw;

    .line 35
    .line 36
    move-object v3, v4

    .line 37
    const-string v5, "UNSUPPORTED_VERSION"

    .line 38
    .line 39
    const/4 v8, 0x3

    .line 40
    invoke-direct {v4, v5, v8, v6}, Lnzw;-><init>(Ljava/lang/String;II)V

    .line 41
    .line 42
    .line 43
    sput-object v4, Lnzw;->d:Lnzw;

    .line 44
    .line 45
    new-instance v5, Lnzw;

    .line 46
    .line 47
    move-object v4, v5

    .line 48
    const-string v9, "STREAM_IN_USE"

    .line 49
    .line 50
    const/4 v10, 0x4

    .line 51
    invoke-direct {v5, v9, v10, v6}, Lnzw;-><init>(Ljava/lang/String;II)V

    .line 52
    .line 53
    .line 54
    sput-object v5, Lnzw;->e:Lnzw;

    .line 55
    .line 56
    new-instance v9, Lnzw;

    .line 57
    .line 58
    move-object v5, v9

    .line 59
    const-string v10, "STREAM_ALREADY_CLOSED"

    .line 60
    .line 61
    const/4 v11, 0x5

    .line 62
    invoke-direct {v9, v10, v11, v6}, Lnzw;-><init>(Ljava/lang/String;II)V

    .line 63
    .line 64
    .line 65
    sput-object v9, Lnzw;->f:Lnzw;

    .line 66
    .line 67
    new-instance v9, Lnzw;

    .line 68
    .line 69
    move-object v6, v9

    .line 70
    const-string v10, "INTERNAL_ERROR"

    .line 71
    .line 72
    const/4 v12, 0x6

    .line 73
    invoke-direct {v9, v10, v12, v7}, Lnzw;-><init>(Ljava/lang/String;II)V

    .line 74
    .line 75
    .line 76
    sput-object v9, Lnzw;->g:Lnzw;

    .line 77
    .line 78
    new-instance v9, Lnzw;

    .line 79
    .line 80
    move-object v7, v9

    .line 81
    const-string v10, "FLOW_CONTROL_ERROR"

    .line 82
    .line 83
    const/4 v13, 0x7

    .line 84
    invoke-direct {v9, v10, v13, v8}, Lnzw;-><init>(Ljava/lang/String;II)V

    .line 85
    .line 86
    .line 87
    sput-object v9, Lnzw;->h:Lnzw;

    .line 88
    .line 89
    new-instance v9, Lnzw;

    .line 90
    .line 91
    move-object v8, v9

    .line 92
    const-string v10, "STREAM_CLOSED"

    .line 93
    .line 94
    const/16 v14, 0x8

    .line 95
    .line 96
    invoke-direct {v9, v10, v14, v11}, Lnzw;-><init>(Ljava/lang/String;II)V

    .line 97
    .line 98
    .line 99
    sput-object v9, Lnzw;->i:Lnzw;

    .line 100
    .line 101
    new-instance v10, Lnzw;

    .line 102
    .line 103
    move-object v9, v10

    .line 104
    const-string v11, "FRAME_TOO_LARGE"

    .line 105
    .line 106
    const/16 v15, 0x9

    .line 107
    .line 108
    invoke-direct {v10, v11, v15, v12}, Lnzw;-><init>(Ljava/lang/String;II)V

    .line 109
    .line 110
    .line 111
    sput-object v10, Lnzw;->j:Lnzw;

    .line 112
    .line 113
    new-instance v11, Lnzw;

    .line 114
    .line 115
    move-object v10, v11

    .line 116
    const-string v12, "REFUSED_STREAM"

    .line 117
    .line 118
    const/16 v15, 0xa

    .line 119
    .line 120
    invoke-direct {v11, v12, v15, v13}, Lnzw;-><init>(Ljava/lang/String;II)V

    .line 121
    .line 122
    .line 123
    sput-object v11, Lnzw;->k:Lnzw;

    .line 124
    .line 125
    new-instance v12, Lnzw;

    .line 126
    .line 127
    move-object v11, v12

    .line 128
    const-string v13, "CANCEL"

    .line 129
    .line 130
    const/16 v15, 0xb

    .line 131
    .line 132
    invoke-direct {v12, v13, v15, v14}, Lnzw;-><init>(Ljava/lang/String;II)V

    .line 133
    .line 134
    .line 135
    sput-object v12, Lnzw;->l:Lnzw;

    .line 136
    .line 137
    new-instance v13, Lnzw;

    .line 138
    .line 139
    move-object v12, v13

    .line 140
    const-string v14, "COMPRESSION_ERROR"

    .line 141
    .line 142
    const/16 v15, 0xc

    .line 143
    .line 144
    move-object/from16 v19, v0

    .line 145
    .line 146
    const/16 v0, 0x9

    .line 147
    .line 148
    invoke-direct {v13, v14, v15, v0}, Lnzw;-><init>(Ljava/lang/String;II)V

    .line 149
    .line 150
    .line 151
    sput-object v13, Lnzw;->m:Lnzw;

    .line 152
    .line 153
    new-instance v0, Lnzw;

    .line 154
    .line 155
    move-object v13, v0

    .line 156
    const-string v14, "CONNECT_ERROR"

    .line 157
    .line 158
    move-object/from16 v20, v1

    .line 159
    .line 160
    const/16 v1, 0xd

    .line 161
    .line 162
    const/16 v15, 0xa

    .line 163
    .line 164
    invoke-direct {v0, v14, v1, v15}, Lnzw;-><init>(Ljava/lang/String;II)V

    .line 165
    .line 166
    .line 167
    sput-object v0, Lnzw;->n:Lnzw;

    .line 168
    .line 169
    new-instance v0, Lnzw;

    .line 170
    .line 171
    move-object v14, v0

    .line 172
    const-string v15, "ENHANCE_YOUR_CALM"

    .line 173
    .line 174
    const/16 v1, 0xe

    .line 175
    .line 176
    move-object/from16 v21, v2

    .line 177
    .line 178
    const/16 v2, 0xb

    .line 179
    .line 180
    invoke-direct {v0, v15, v1, v2}, Lnzw;-><init>(Ljava/lang/String;II)V

    .line 181
    .line 182
    .line 183
    sput-object v0, Lnzw;->o:Lnzw;

    .line 184
    .line 185
    new-instance v0, Lnzw;

    .line 186
    .line 187
    const/16 v1, 0xc

    .line 188
    .line 189
    move-object v15, v0

    .line 190
    const-string v2, "INADEQUATE_SECURITY"

    .line 191
    .line 192
    move-object/from16 v18, v3

    .line 193
    .line 194
    const/16 v3, 0xf

    .line 195
    .line 196
    invoke-direct {v0, v2, v3, v1}, Lnzw;-><init>(Ljava/lang/String;II)V

    .line 197
    .line 198
    .line 199
    sput-object v0, Lnzw;->p:Lnzw;

    .line 200
    .line 201
    new-instance v0, Lnzw;

    .line 202
    .line 203
    move-object/from16 v16, v0

    .line 204
    .line 205
    const-string v1, "HTTP_1_1_REQUIRED"

    .line 206
    .line 207
    const/16 v2, 0x10

    .line 208
    .line 209
    const/16 v3, 0xd

    .line 210
    .line 211
    invoke-direct {v0, v1, v2, v3}, Lnzw;-><init>(Ljava/lang/String;II)V

    .line 212
    .line 213
    .line 214
    sput-object v0, Lnzw;->q:Lnzw;

    .line 215
    .line 216
    new-instance v0, Lnzw;

    .line 217
    .line 218
    move-object/from16 v17, v0

    .line 219
    .line 220
    const/16 v1, 0x11

    .line 221
    .line 222
    const/4 v2, -0x1

    .line 223
    const-string v3, "INVALID_CREDENTIALS"

    .line 224
    .line 225
    invoke-direct {v0, v3, v1, v2}, Lnzw;-><init>(Ljava/lang/String;II)V

    .line 226
    .line 227
    .line 228
    sput-object v0, Lnzw;->r:Lnzw;

    .line 229
    .line 230
    move-object/from16 v3, v18

    .line 231
    .line 232
    move-object/from16 v0, v19

    .line 233
    .line 234
    move-object/from16 v1, v20

    .line 235
    .line 236
    move-object/from16 v2, v21

    .line 237
    .line 238
    filled-new-array/range {v0 .. v17}, [Lnzw;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    sput-object v0, Lnzw;->t:[Lnzw;

    .line 243
    .line 244
    return-void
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

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lnzw;->s:I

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

.method public static a(I)Lnzw;
    .locals 5

    .line 1
    invoke-static {}, Lnzw;->values()[Lnzw;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    .line 9
    aget-object v3, v0, v2

    .line 10
    .line 11
    iget v4, v3, Lnzw;->s:I

    .line 12
    .line 13
    if-ne v4, p0, :cond_0

    .line 14
    .line 15
    return-object v3

    .line 16
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 p0, 0x0

    .line 20
    return-object p0
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public static values()[Lnzw;
    .locals 1

    .line 1
    sget-object v0, Lnzw;->t:[Lnzw;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lnzw;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lnzw;

    .line 8
    .line 9
    return-object v0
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
