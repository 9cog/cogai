.class public final Linn;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Linc;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field private d:Ljava/lang/String;

.field private e:J

.field private f:J

.field private g:I

.field private h:I

.field private i:Llgl;

.field private j:Llgq;

.field private k:Llgl;

.field private l:Llgq;

.field private m:Z

.field private n:Ljava/util/Date;

.field private o:Llgu;

.field private p:Llgy;

.field private q:B


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lino;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    check-cast p1, Line;

    iget-object v0, p1, Line;->a:Linc;

    iput-object v0, p0, Linn;->a:Linc;

    iget-object v0, p1, Line;->b:Ljava/lang/String;

    iput-object v0, p0, Linn;->d:Ljava/lang/String;

    iget-object v0, p1, Line;->c:Ljava/lang/String;

    iput-object v0, p0, Linn;->b:Ljava/lang/String;

    iget-wide v0, p1, Line;->d:J

    iput-wide v0, p0, Linn;->e:J

    iget-wide v0, p1, Line;->e:J

    iput-wide v0, p0, Linn;->f:J

    iget v0, p1, Line;->f:I

    iput v0, p0, Linn;->g:I

    iget v0, p1, Line;->g:I

    iput v0, p0, Linn;->h:I

    iget-object v0, p1, Line;->h:Llgq;

    iput-object v0, p0, Linn;->j:Llgq;

    iget-object v0, p1, Line;->i:Llgq;

    iput-object v0, p0, Linn;->l:Llgq;

    iget-object v0, p1, Line;->j:Ljava/lang/String;

    iput-object v0, p0, Linn;->c:Ljava/lang/String;

    iget-boolean v0, p1, Line;->k:Z

    iput-boolean v0, p0, Linn;->m:Z

    iget-object v0, p1, Line;->l:Ljava/util/Date;

    iput-object v0, p0, Linn;->n:Ljava/util/Date;

    iget-object p1, p1, Line;->m:Llgy;

    iput-object p1, p0, Linn;->p:Llgy;

    const/16 p1, 0x1f

    iput-byte p1, p0, Linn;->q:B

    return-void
.end method


# virtual methods
.method public final a()Lino;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Linn;->i:Llgl;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1}, Llgl;->g()Llgq;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iput-object v1, v0, Linn;->j:Llgq;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v1, v0, Linn;->j:Llgq;

    .line 15
    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    sget v1, Llgq;->d:I

    .line 19
    .line 20
    sget-object v1, Llmc;->a:Llgq;

    .line 21
    .line 22
    iput-object v1, v0, Linn;->j:Llgq;

    .line 23
    .line 24
    :cond_1
    :goto_0
    iget-object v1, v0, Linn;->k:Llgl;

    .line 25
    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    invoke-virtual {v1}, Llgl;->g()Llgq;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iput-object v1, v0, Linn;->l:Llgq;

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    iget-object v1, v0, Linn;->l:Llgq;

    .line 36
    .line 37
    if-nez v1, :cond_3

    .line 38
    .line 39
    sget v1, Llgq;->d:I

    .line 40
    .line 41
    sget-object v1, Llmc;->a:Llgq;

    .line 42
    .line 43
    iput-object v1, v0, Linn;->l:Llgq;

    .line 44
    .line 45
    :cond_3
    :goto_1
    iget-object v1, v0, Linn;->o:Llgu;

    .line 46
    .line 47
    if-eqz v1, :cond_4

    .line 48
    .line 49
    invoke-virtual {v1}, Llgu;->b()Llgy;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    iput-object v1, v0, Linn;->p:Llgy;

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_4
    iget-object v1, v0, Linn;->p:Llgy;

    .line 57
    .line 58
    if-nez v1, :cond_5

    .line 59
    .line 60
    sget-object v1, Llmh;->a:Llgy;

    .line 61
    .line 62
    iput-object v1, v0, Linn;->p:Llgy;

    .line 63
    .line 64
    :cond_5
    :goto_2
    iget-byte v1, v0, Linn;->q:B

    .line 65
    .line 66
    const/16 v2, 0x1f

    .line 67
    .line 68
    if-ne v1, v2, :cond_7

    .line 69
    .line 70
    iget-object v1, v0, Linn;->d:Ljava/lang/String;

    .line 71
    .line 72
    if-eqz v1, :cond_7

    .line 73
    .line 74
    iget-object v1, v0, Linn;->b:Ljava/lang/String;

    .line 75
    .line 76
    if-eqz v1, :cond_7

    .line 77
    .line 78
    iget-object v1, v0, Linn;->n:Ljava/util/Date;

    .line 79
    .line 80
    if-nez v1, :cond_6

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_6
    new-instance v1, Line;

    .line 84
    .line 85
    iget-object v3, v0, Linn;->a:Linc;

    .line 86
    .line 87
    iget-object v4, v0, Linn;->d:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v5, v0, Linn;->b:Ljava/lang/String;

    .line 90
    .line 91
    iget-wide v6, v0, Linn;->e:J

    .line 92
    .line 93
    iget-wide v8, v0, Linn;->f:J

    .line 94
    .line 95
    iget v10, v0, Linn;->g:I

    .line 96
    .line 97
    iget v11, v0, Linn;->h:I

    .line 98
    .line 99
    iget-object v12, v0, Linn;->j:Llgq;

    .line 100
    .line 101
    iget-object v13, v0, Linn;->l:Llgq;

    .line 102
    .line 103
    iget-object v14, v0, Linn;->c:Ljava/lang/String;

    .line 104
    .line 105
    iget-boolean v15, v0, Linn;->m:Z

    .line 106
    .line 107
    iget-object v2, v0, Linn;->n:Ljava/util/Date;

    .line 108
    .line 109
    iget-object v0, v0, Linn;->p:Llgy;

    .line 110
    .line 111
    move-object/from16 v16, v2

    .line 112
    .line 113
    move-object v2, v1

    .line 114
    move-object/from16 v17, v0

    .line 115
    .line 116
    invoke-direct/range {v2 .. v17}, Line;-><init>(Linc;Ljava/lang/String;Ljava/lang/String;JJIILlgq;Llgq;Ljava/lang/String;ZLjava/util/Date;Llgy;)V

    .line 117
    .line 118
    .line 119
    iget v0, v1, Line;->g:I

    .line 120
    .line 121
    invoke-static {v0}, Likz;->d(I)V

    .line 122
    .line 123
    .line 124
    iget v0, v1, Line;->f:I

    .line 125
    .line 126
    invoke-static {v0}, Likz;->d(I)V

    .line 127
    .line 128
    .line 129
    iget-object v0, v1, Line;->b:Ljava/lang/String;

    .line 130
    .line 131
    invoke-static {v0}, Liln;->e(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    iget-object v0, v1, Line;->c:Ljava/lang/String;

    .line 135
    .line 136
    invoke-static {v0}, Liln;->e(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    iget-object v0, v1, Line;->j:Ljava/lang/String;

    .line 140
    .line 141
    invoke-static {v0}, Liln;->f(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    iget-wide v2, v1, Line;->e:J

    .line 145
    .line 146
    const-string v0, "compressedSize"

    .line 147
    .line 148
    invoke-static {v0, v2, v3}, Lina;->s(Ljava/lang/String;J)V

    .line 149
    .line 150
    .line 151
    iget-wide v2, v1, Line;->d:J

    .line 152
    .line 153
    const-string v0, "size"

    .line 154
    .line 155
    invoke-static {v0, v2, v3}, Lina;->s(Ljava/lang/String;J)V

    .line 156
    .line 157
    .line 158
    return-object v1

    .line 159
    :cond_7
    :goto_3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 160
    .line 161
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 162
    .line 163
    .line 164
    iget-object v2, v0, Linn;->d:Ljava/lang/String;

    .line 165
    .line 166
    if-nez v2, :cond_8

    .line 167
    .line 168
    const-string v2, " namespace"

    .line 169
    .line 170
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    :cond_8
    iget-object v2, v0, Linn;->b:Ljava/lang/String;

    .line 174
    .line 175
    if-nez v2, :cond_9

    .line 176
    .line 177
    const-string v2, " name"

    .line 178
    .line 179
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    :cond_9
    iget-byte v2, v0, Linn;->q:B

    .line 183
    .line 184
    and-int/lit8 v2, v2, 0x1

    .line 185
    .line 186
    if-nez v2, :cond_a

    .line 187
    .line 188
    const-string v2, " size"

    .line 189
    .line 190
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    :cond_a
    iget-byte v2, v0, Linn;->q:B

    .line 194
    .line 195
    and-int/lit8 v2, v2, 0x2

    .line 196
    .line 197
    if-nez v2, :cond_b

    .line 198
    .line 199
    const-string v2, " compressedSize"

    .line 200
    .line 201
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    :cond_b
    iget-byte v2, v0, Linn;->q:B

    .line 205
    .line 206
    and-int/lit8 v2, v2, 0x4

    .line 207
    .line 208
    if-nez v2, :cond_c

    .line 209
    .line 210
    const-string v2, " gcPriority"

    .line 211
    .line 212
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    :cond_c
    iget-byte v2, v0, Linn;->q:B

    .line 216
    .line 217
    and-int/lit8 v2, v2, 0x8

    .line 218
    .line 219
    if-nez v2, :cond_d

    .line 220
    .line 221
    const-string v2, " downloadPriority"

    .line 222
    .line 223
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    :cond_d
    iget-byte v2, v0, Linn;->q:B

    .line 227
    .line 228
    and-int/lit8 v2, v2, 0x10

    .line 229
    .line 230
    if-nez v2, :cond_e

    .line 231
    .line 232
    const-string v2, " verifySizes"

    .line 233
    .line 234
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    :cond_e
    iget-object v0, v0, Linn;->n:Ljava/util/Date;

    .line 238
    .line 239
    if-nez v0, :cond_f

    .line 240
    .line 241
    const-string v0, " expiryDate"

    .line 242
    .line 243
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    :cond_f
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 247
    .line 248
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    const-string v2, "Missing required properties:"

    .line 253
    .line 254
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    throw v0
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

.method public final b()Llgl;
    .locals 2

    .line 1
    iget-object v0, p0, Linn;->k:Llgl;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Linn;->l:Llgq;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget v0, Llgq;->d:I

    .line 10
    .line 11
    new-instance v0, Llgl;

    .line 12
    .line 13
    invoke-direct {v0}, Llgl;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Linn;->k:Llgl;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    sget v0, Llgq;->d:I

    .line 20
    .line 21
    new-instance v0, Llgl;

    .line 22
    .line 23
    invoke-direct {v0}, Llgl;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Linn;->k:Llgl;

    .line 27
    .line 28
    iget-object v1, p0, Linn;->l:Llgq;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Llgl;->i(Ljava/lang/Iterable;)V

    .line 31
    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    iput-object v0, p0, Linn;->l:Llgq;

    .line 35
    .line 36
    :cond_1
    :goto_0
    iget-object p0, p0, Linn;->k:Llgl;

    .line 37
    .line 38
    return-object p0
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

.method public final c()Llgu;
    .locals 2

    .line 1
    iget-object v0, p0, Linn;->o:Llgu;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Linn;->p:Llgy;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Llgu;

    .line 10
    .line 11
    invoke-direct {v0}, Llgu;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Linn;->o:Llgu;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v0, Llgu;

    .line 18
    .line 19
    invoke-direct {v0}, Llgu;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Linn;->o:Llgu;

    .line 23
    .line 24
    iget-object v1, p0, Linn;->p:Llgy;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Llgu;->f(Ljava/util/Map;)V

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    iput-object v0, p0, Linn;->p:Llgy;

    .line 31
    .line 32
    :cond_1
    :goto_0
    iget-object p0, p0, Linn;->o:Llgu;

    .line 33
    .line 34
    return-object p0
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

.method public final d(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Linn;->i:Llgl;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Linn;->j:Llgq;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget v0, Llgq;->d:I

    .line 10
    .line 11
    new-instance v0, Llgl;

    .line 12
    .line 13
    invoke-direct {v0}, Llgl;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Linn;->i:Llgl;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    sget v0, Llgq;->d:I

    .line 20
    .line 21
    new-instance v0, Llgl;

    .line 22
    .line 23
    invoke-direct {v0}, Llgl;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Linn;->i:Llgl;

    .line 27
    .line 28
    iget-object v1, p0, Linn;->j:Llgq;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Llgl;->i(Ljava/lang/Iterable;)V

    .line 31
    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    iput-object v0, p0, Linn;->j:Llgq;

    .line 35
    .line 36
    :cond_1
    :goto_0
    iget-object p0, p0, Linn;->i:Llgl;

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Llgl;->h(Ljava/lang/Object;)V

    .line 39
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
.end method

.method public final e(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Linn;->c()Llgu;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1, p2}, Llgu;->h(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 6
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

.method public final f(Ljava/util/List;)V
    .locals 2

    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v1}, Liln;->f(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0}, Linn;->b()Llgl;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0, p1}, Llgl;->i(Ljava/lang/Iterable;)V

    .line 26
    .line 27
    .line 28
    return-void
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

.method public final g(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Linn;->f:J

    .line 2
    .line 3
    iget-byte p1, p0, Linn;->q:B

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x2

    .line 6
    .line 7
    int-to-byte p1, p1

    .line 8
    iput-byte p1, p0, Linn;->q:B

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

.method public final h(I)V
    .locals 0

    .line 1
    iput p1, p0, Linn;->h:I

    .line 2
    .line 3
    iget-byte p1, p0, Linn;->q:B

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x8

    .line 6
    .line 7
    int-to-byte p1, p1

    .line 8
    iput-byte p1, p0, Linn;->q:B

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

.method public final i(Ljava/util/Date;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Linn;->n:Ljava/util/Date;

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 7
    .line 8
    const-string p1, "Null expiryDate"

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

.method public final j(I)V
    .locals 0

    .line 1
    iput p1, p0, Linn;->g:I

    .line 2
    .line 3
    iget-byte p1, p0, Linn;->q:B

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x4

    .line 6
    .line 7
    int-to-byte p1, p1

    .line 8
    iput-byte p1, p0, Linn;->q:B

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

.method public final k(Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Linn;->b:Ljava/lang/String;

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 7
    .line 8
    const-string p1, "Null name"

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

.method public final l(Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Linn;->d:Ljava/lang/String;

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 7
    .line 8
    const-string p1, "Null namespace"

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

.method public final m(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Linn;->e:J

    .line 2
    .line 3
    iget-byte p1, p0, Linn;->q:B

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    int-to-byte p1, p1

    .line 8
    iput-byte p1, p0, Linn;->q:B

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

.method public final n(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Linn;->m:Z

    .line 2
    .line 3
    iget-byte p1, p0, Linn;->q:B

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x10

    .line 6
    .line 7
    int-to-byte p1, p1

    .line 8
    iput-byte p1, p0, Linn;->q:B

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
