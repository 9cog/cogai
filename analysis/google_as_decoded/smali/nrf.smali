.class public final enum Lnrf;
.super Ljava/lang/Enum;
.source "PG"


# static fields
.field public static final enum a:Lnrf;

.field public static final enum b:Lnrf;

.field public static final enum c:Lnrf;

.field public static final enum d:Lnrf;

.field public static final enum e:Lnrf;

.field public static final enum f:Lnrf;

.field public static final enum g:Lnrf;

.field public static final enum h:Lnrf;

.field public static final enum i:Lnrf;

.field public static final enum j:Lnrf;

.field public static final enum k:Lnrf;

.field public static final enum l:Lnrf;

.field public static final enum m:Lnrf;

.field public static final enum n:Lnrf;

.field public static final o:[Lnrf;

.field private static final synthetic q:[Lnrf;


# instance fields
.field public final p:Lnkf;

.field private final r:I


# direct methods
.method static constructor <clinit>()V
    .locals 17

    .line 1
    new-instance v0, Lnrf;

    .line 2
    .line 3
    sget-object v1, Lnkf;->k:Lnkf;

    .line 4
    .line 5
    const-string v2, "NO_ERROR"

    .line 6
    .line 7
    const/4 v14, 0x0

    .line 8
    invoke-direct {v0, v2, v14, v14, v1}, Lnrf;-><init>(Ljava/lang/String;IILnkf;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lnrf;->a:Lnrf;

    .line 12
    .line 13
    new-instance v1, Lnrf;

    .line 14
    .line 15
    sget-object v2, Lnkf;->j:Lnkf;

    .line 16
    .line 17
    const-string v3, "PROTOCOL_ERROR"

    .line 18
    .line 19
    const/4 v15, 0x1

    .line 20
    invoke-direct {v1, v3, v15, v15, v2}, Lnrf;-><init>(Ljava/lang/String;IILnkf;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Lnrf;->b:Lnrf;

    .line 24
    .line 25
    new-instance v2, Lnrf;

    .line 26
    .line 27
    const/4 v3, 0x2

    .line 28
    sget-object v4, Lnkf;->j:Lnkf;

    .line 29
    .line 30
    const-string v5, "INTERNAL_ERROR"

    .line 31
    .line 32
    invoke-direct {v2, v5, v3, v3, v4}, Lnrf;-><init>(Ljava/lang/String;IILnkf;)V

    .line 33
    .line 34
    .line 35
    sput-object v2, Lnrf;->c:Lnrf;

    .line 36
    .line 37
    new-instance v3, Lnrf;

    .line 38
    .line 39
    const/4 v4, 0x3

    .line 40
    sget-object v5, Lnkf;->j:Lnkf;

    .line 41
    .line 42
    const-string v6, "FLOW_CONTROL_ERROR"

    .line 43
    .line 44
    invoke-direct {v3, v6, v4, v4, v5}, Lnrf;-><init>(Ljava/lang/String;IILnkf;)V

    .line 45
    .line 46
    .line 47
    sput-object v3, Lnrf;->d:Lnrf;

    .line 48
    .line 49
    new-instance v4, Lnrf;

    .line 50
    .line 51
    const/4 v5, 0x4

    .line 52
    sget-object v6, Lnkf;->j:Lnkf;

    .line 53
    .line 54
    const-string v7, "SETTINGS_TIMEOUT"

    .line 55
    .line 56
    invoke-direct {v4, v7, v5, v5, v6}, Lnrf;-><init>(Ljava/lang/String;IILnkf;)V

    .line 57
    .line 58
    .line 59
    sput-object v4, Lnrf;->e:Lnrf;

    .line 60
    .line 61
    new-instance v5, Lnrf;

    .line 62
    .line 63
    const/4 v6, 0x5

    .line 64
    sget-object v7, Lnkf;->j:Lnkf;

    .line 65
    .line 66
    const-string v8, "STREAM_CLOSED"

    .line 67
    .line 68
    invoke-direct {v5, v8, v6, v6, v7}, Lnrf;-><init>(Ljava/lang/String;IILnkf;)V

    .line 69
    .line 70
    .line 71
    sput-object v5, Lnrf;->f:Lnrf;

    .line 72
    .line 73
    new-instance v6, Lnrf;

    .line 74
    .line 75
    const/4 v7, 0x6

    .line 76
    sget-object v8, Lnkf;->j:Lnkf;

    .line 77
    .line 78
    const-string v9, "FRAME_SIZE_ERROR"

    .line 79
    .line 80
    invoke-direct {v6, v9, v7, v7, v8}, Lnrf;-><init>(Ljava/lang/String;IILnkf;)V

    .line 81
    .line 82
    .line 83
    sput-object v6, Lnrf;->g:Lnrf;

    .line 84
    .line 85
    new-instance v7, Lnrf;

    .line 86
    .line 87
    const/4 v8, 0x7

    .line 88
    sget-object v9, Lnkf;->k:Lnkf;

    .line 89
    .line 90
    const-string v10, "REFUSED_STREAM"

    .line 91
    .line 92
    invoke-direct {v7, v10, v8, v8, v9}, Lnrf;-><init>(Ljava/lang/String;IILnkf;)V

    .line 93
    .line 94
    .line 95
    sput-object v7, Lnrf;->h:Lnrf;

    .line 96
    .line 97
    new-instance v8, Lnrf;

    .line 98
    .line 99
    const/16 v9, 0x8

    .line 100
    .line 101
    sget-object v10, Lnkf;->c:Lnkf;

    .line 102
    .line 103
    const-string v11, "CANCEL"

    .line 104
    .line 105
    invoke-direct {v8, v11, v9, v9, v10}, Lnrf;-><init>(Ljava/lang/String;IILnkf;)V

    .line 106
    .line 107
    .line 108
    sput-object v8, Lnrf;->i:Lnrf;

    .line 109
    .line 110
    new-instance v9, Lnrf;

    .line 111
    .line 112
    const/16 v10, 0x9

    .line 113
    .line 114
    sget-object v11, Lnkf;->j:Lnkf;

    .line 115
    .line 116
    const-string v12, "COMPRESSION_ERROR"

    .line 117
    .line 118
    invoke-direct {v9, v12, v10, v10, v11}, Lnrf;-><init>(Ljava/lang/String;IILnkf;)V

    .line 119
    .line 120
    .line 121
    sput-object v9, Lnrf;->j:Lnrf;

    .line 122
    .line 123
    new-instance v10, Lnrf;

    .line 124
    .line 125
    const/16 v11, 0xa

    .line 126
    .line 127
    sget-object v12, Lnkf;->j:Lnkf;

    .line 128
    .line 129
    const-string v13, "CONNECT_ERROR"

    .line 130
    .line 131
    invoke-direct {v10, v13, v11, v11, v12}, Lnrf;-><init>(Ljava/lang/String;IILnkf;)V

    .line 132
    .line 133
    .line 134
    sput-object v10, Lnrf;->k:Lnrf;

    .line 135
    .line 136
    new-instance v11, Lnrf;

    .line 137
    .line 138
    sget-object v12, Lnkf;->g:Lnkf;

    .line 139
    .line 140
    const-string v13, "Bandwidth exhausted"

    .line 141
    .line 142
    invoke-virtual {v12, v13}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 143
    .line 144
    .line 145
    move-result-object v12

    .line 146
    const-string v13, "ENHANCE_YOUR_CALM"

    .line 147
    .line 148
    const/16 v14, 0xb

    .line 149
    .line 150
    invoke-direct {v11, v13, v14, v14, v12}, Lnrf;-><init>(Ljava/lang/String;IILnkf;)V

    .line 151
    .line 152
    .line 153
    sput-object v11, Lnrf;->l:Lnrf;

    .line 154
    .line 155
    new-instance v12, Lnrf;

    .line 156
    .line 157
    sget-object v13, Lnkf;->f:Lnkf;

    .line 158
    .line 159
    const-string v14, "Permission denied as protocol is not secure enough to call"

    .line 160
    .line 161
    invoke-virtual {v13, v14}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 162
    .line 163
    .line 164
    move-result-object v13

    .line 165
    const-string v14, "INADEQUATE_SECURITY"

    .line 166
    .line 167
    const/16 v15, 0xc

    .line 168
    .line 169
    invoke-direct {v12, v14, v15, v15, v13}, Lnrf;-><init>(Ljava/lang/String;IILnkf;)V

    .line 170
    .line 171
    .line 172
    sput-object v12, Lnrf;->m:Lnrf;

    .line 173
    .line 174
    new-instance v13, Lnrf;

    .line 175
    .line 176
    const/16 v14, 0xd

    .line 177
    .line 178
    sget-object v15, Lnkf;->d:Lnkf;

    .line 179
    .line 180
    move-object/from16 v16, v12

    .line 181
    .line 182
    const-string v12, "HTTP_1_1_REQUIRED"

    .line 183
    .line 184
    invoke-direct {v13, v12, v14, v14, v15}, Lnrf;-><init>(Ljava/lang/String;IILnkf;)V

    .line 185
    .line 186
    .line 187
    sput-object v13, Lnrf;->n:Lnrf;

    .line 188
    .line 189
    move-object/from16 v12, v16

    .line 190
    .line 191
    filled-new-array/range {v0 .. v13}, [Lnrf;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    sput-object v0, Lnrf;->q:[Lnrf;

    .line 196
    .line 197
    invoke-static {}, Lnrf;->values()[Lnrf;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    array-length v1, v0

    .line 202
    add-int/lit8 v2, v1, -0x1

    .line 203
    .line 204
    aget-object v2, v0, v2

    .line 205
    .line 206
    invoke-virtual {v2}, Lnrf;->a()J

    .line 207
    .line 208
    .line 209
    move-result-wide v2

    .line 210
    long-to-int v2, v2

    .line 211
    const/4 v3, 0x1

    .line 212
    add-int/2addr v2, v3

    .line 213
    new-array v2, v2, [Lnrf;

    .line 214
    .line 215
    const/4 v14, 0x0

    .line 216
    :goto_0
    if-ge v14, v1, :cond_0

    .line 217
    .line 218
    aget-object v3, v0, v14

    .line 219
    .line 220
    invoke-virtual {v3}, Lnrf;->a()J

    .line 221
    .line 222
    .line 223
    move-result-wide v4

    .line 224
    long-to-int v4, v4

    .line 225
    aput-object v3, v2, v4

    .line 226
    .line 227
    add-int/lit8 v14, v14, 0x1

    .line 228
    .line 229
    goto :goto_0

    .line 230
    :cond_0
    sput-object v2, Lnrf;->o:[Lnrf;

    .line 231
    .line 232
    return-void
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

.method private constructor <init>(Ljava/lang/String;IILnkf;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lnrf;->r:I

    .line 5
    .line 6
    invoke-virtual {p0}, Lnrf;->name()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string p2, "HTTP/2 error code: "

    .line 15
    .line 16
    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p2, p4, Lnkf;->o:Ljava/lang/String;

    .line 21
    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    new-instance p3, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p1, " ("

    .line 33
    .line 34
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string p1, ")"

    .line 41
    .line 42
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    :cond_0
    invoke-virtual {p4, p1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iput-object p1, p0, Lnrf;->p:Lnkf;

    .line 54
    .line 55
    return-void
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

.method public static values()[Lnrf;
    .locals 1

    .line 1
    sget-object v0, Lnrf;->q:[Lnrf;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lnrf;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lnrf;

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


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget p0, p0, Lnrf;->r:I

    .line 2
    .line 3
    int-to-long v0, p0

    .line 4
    return-wide v0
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
