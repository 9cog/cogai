.class public final Lfqn;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lfqb;


# static fields
.field private static final a:Llph;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflr;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lfqn;->a:Llph;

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
.method public final a(Ljava/util/List;Lmlo;Lmlo;)Ljava/lang/String;
    .locals 20

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    const-string v2, "getLineJoiningString"

    .line 6
    .line 7
    const-string v3, "com/google/android/apps/miphone/aiai/matchmaker/linejoiner/impl/SimpleLineJoiner"

    .line 8
    .line 9
    const-string v4, "SimpleLineJoiner.java"

    .line 10
    .line 11
    if-eqz v0, :cond_7

    .line 12
    .line 13
    iget-object v5, v0, Lmlo;->d:Lmlk;

    .line 14
    .line 15
    if-nez v5, :cond_0

    .line 16
    .line 17
    sget-object v5, Lmlk;->a:Lmlk;

    .line 18
    .line 19
    :cond_0
    iget v5, v5, Lmlk;->d:I

    .line 20
    .line 21
    int-to-double v5, v5

    .line 22
    iget-object v7, v0, Lmlo;->d:Lmlk;

    .line 23
    .line 24
    if-nez v7, :cond_1

    .line 25
    .line 26
    sget-object v8, Lmlk;->a:Lmlk;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    move-object v8, v7

    .line 30
    :goto_0
    iget v8, v8, Lmlk;->f:I

    .line 31
    .line 32
    if-nez v7, :cond_2

    .line 33
    .line 34
    sget-object v7, Lmlk;->a:Lmlk;

    .line 35
    .line 36
    :cond_2
    iget v7, v7, Lmlk;->d:I

    .line 37
    .line 38
    add-int/2addr v8, v7

    .line 39
    iget-object v7, v1, Lmlo;->d:Lmlk;

    .line 40
    .line 41
    if-nez v7, :cond_3

    .line 42
    .line 43
    sget-object v9, Lmlk;->a:Lmlk;

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_3
    move-object v9, v7

    .line 47
    :goto_1
    iget v9, v9, Lmlk;->d:I

    .line 48
    .line 49
    int-to-double v9, v9

    .line 50
    if-nez v7, :cond_4

    .line 51
    .line 52
    sget-object v11, Lmlk;->a:Lmlk;

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_4
    move-object v11, v7

    .line 56
    :goto_2
    iget v11, v11, Lmlk;->f:I

    .line 57
    .line 58
    if-nez v7, :cond_5

    .line 59
    .line 60
    sget-object v7, Lmlk;->a:Lmlk;

    .line 61
    .line 62
    :cond_5
    int-to-double v12, v8

    .line 63
    iget v7, v7, Lmlk;->d:I

    .line 64
    .line 65
    add-int/2addr v11, v7

    .line 66
    sub-double v7, v5, v12

    .line 67
    .line 68
    int-to-double v14, v11

    .line 69
    sub-double v16, v9, v14

    .line 70
    .line 71
    invoke-static {v7, v8}, Ljava/lang/Math;->abs(D)D

    .line 72
    .line 73
    .line 74
    move-result-wide v7

    .line 75
    invoke-static/range {v16 .. v17}, Ljava/lang/Math;->abs(D)D

    .line 76
    .line 77
    .line 78
    move-result-wide v16

    .line 79
    add-double v18, v7, v16

    .line 80
    .line 81
    sub-double/2addr v5, v14

    .line 82
    sub-double/2addr v9, v12

    .line 83
    invoke-static {v5, v6}, Ljava/lang/Math;->abs(D)D

    .line 84
    .line 85
    .line 86
    move-result-wide v5

    .line 87
    invoke-static {v9, v10}, Ljava/lang/Math;->abs(D)D

    .line 88
    .line 89
    .line 90
    move-result-wide v9

    .line 91
    invoke-static {v5, v6, v9, v10}, Ljava/lang/Math;->min(DD)D

    .line 92
    .line 93
    .line 94
    move-result-wide v5

    .line 95
    sub-double v7, v7, v16

    .line 96
    .line 97
    invoke-static {v7, v8}, Ljava/lang/Math;->abs(D)D

    .line 98
    .line 99
    .line 100
    move-result-wide v7

    .line 101
    const-wide/high16 v9, 0x4000000000000000L    # 2.0

    .line 102
    .line 103
    div-double v18, v18, v9

    .line 104
    .line 105
    div-double v7, v7, v18

    .line 106
    .line 107
    const-wide/high16 v9, 0x3fe0000000000000L    # 0.5

    .line 108
    .line 109
    cmpl-double v7, v7, v9

    .line 110
    .line 111
    if-lez v7, :cond_6

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_6
    invoke-static {v5, v6}, Ljava/lang/Math;->abs(D)D

    .line 115
    .line 116
    .line 117
    move-result-wide v5

    .line 118
    div-double v5, v5, v18

    .line 119
    .line 120
    const-wide v7, 0x3ff3333333333333L    # 1.2

    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    cmpl-double v5, v5, v7

    .line 126
    .line 127
    if-gtz v5, :cond_7

    .line 128
    .line 129
    sget-object v5, Lfqn;->a:Llph;

    .line 130
    .line 131
    invoke-virtual {v5}, Llpf;->l()Lloq;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    const/16 v6, 0x24

    .line 136
    .line 137
    invoke-interface {v5, v3, v2, v6, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    check-cast v2, Llpe;

    .line 142
    .line 143
    iget-object v0, v0, Lmlo;->f:Ljava/lang/String;

    .line 144
    .line 145
    iget-object v1, v1, Lmlo;->f:Ljava/lang/String;

    .line 146
    .line 147
    const-string v3, "SimpleLineJoiner returning SPACE for %s\u00a7%s"

    .line 148
    .line 149
    invoke-interface {v2, v3, v0, v1}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    const-string v0, " "

    .line 153
    .line 154
    return-object v0

    .line 155
    :cond_7
    :goto_3
    sget-object v5, Lfqn;->a:Llph;

    .line 156
    .line 157
    invoke-virtual {v5}, Llpf;->l()Lloq;

    .line 158
    .line 159
    .line 160
    move-result-object v5

    .line 161
    const/16 v6, 0x29

    .line 162
    .line 163
    invoke-interface {v5, v3, v2, v6, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    check-cast v2, Llpe;

    .line 168
    .line 169
    if-nez v0, :cond_8

    .line 170
    .line 171
    const-string v0, "null-box"

    .line 172
    .line 173
    goto :goto_4

    .line 174
    :cond_8
    iget-object v0, v0, Lmlo;->f:Ljava/lang/String;

    .line 175
    .line 176
    :goto_4
    iget-object v1, v1, Lmlo;->f:Ljava/lang/String;

    .line 177
    .line 178
    const-string v3, "SimpleLineJoiner returning NEWLINE for %s\u00a7%s"

    .line 179
    .line 180
    invoke-interface {v2, v3, v0, v1}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    const-string v0, "\n"

    .line 184
    .line 185
    return-object v0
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
.end method
