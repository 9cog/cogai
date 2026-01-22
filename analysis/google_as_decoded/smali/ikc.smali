.class public final synthetic Likc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzb;


# instance fields
.field public final synthetic a:Likf;

.field public final synthetic b:Lman;

.field public final synthetic c:Ljava/lang/String;

.field private final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Likf;Ljava/lang/String;Lman;I)V
    .locals 0

    .line 1
    iput p4, p0, Likc;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Likc;->a:Likf;

    iput-object p2, p0, Likc;->c:Ljava/lang/String;

    iput-object p3, p0, Likc;->b:Lman;

    return-void
.end method

.method public synthetic constructor <init>(Likf;Lman;Ljava/lang/String;I)V
    .locals 0

    .line 2
    iput p4, p0, Likc;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Likc;->a:Likf;

    iput-object p2, p0, Likc;->b:Lman;

    iput-object p3, p0, Likc;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a()Lman;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Likc;->d:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    iget-object v1, v0, Likc;->b:Lman;

    .line 9
    .line 10
    iget-object v15, v0, Likc;->c:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v0, v0, Likc;->a:Likf;

    .line 13
    .line 14
    :try_start_0
    iget-object v0, v0, Likf;->e:Lips;

    .line 15
    .line 16
    sget-object v6, Lits;->k:Lits;

    .line 17
    .line 18
    iget-object v3, v0, Lips;->f:Limm;

    .line 19
    .line 20
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 21
    .line 22
    .line 23
    move-result-wide v3

    .line 24
    iget-object v5, v0, Lips;->b:Ljava/lang/Object;

    .line 25
    .line 26
    monitor-enter v5
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    :try_start_1
    iget-object v7, v0, Lips;->f:Limm;

    .line 28
    .line 29
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 30
    .line 31
    .line 32
    move-result-wide v7

    .line 33
    sget-object v9, Lits;->k:Lits;

    .line 34
    .line 35
    if-ne v6, v9, :cond_0

    .line 36
    .line 37
    const/4 v2, 0x1

    .line 38
    :cond_0
    const-wide/16 v9, 0x0

    .line 39
    .line 40
    invoke-virtual {v0, v15, v9, v10, v2}, Lips;->k(Ljava/lang/String;JZ)Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    iget-object v9, v0, Lips;->f:Limm;

    .line 45
    .line 46
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 47
    .line 48
    .line 49
    move-result-wide v9

    .line 50
    invoke-virtual {v0, v2, v6}, Lips;->t(Ljava/util/List;Lits;)I

    .line 51
    .line 52
    .line 53
    iget-object v0, v0, Lips;->f:Limm;

    .line 54
    .line 55
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 56
    .line 57
    .line 58
    move-result-wide v11

    .line 59
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 60
    sub-long v13, v11, v3

    .line 61
    .line 62
    sub-long v16, v7, v3

    .line 63
    .line 64
    sub-long v18, v9, v7

    .line 65
    .line 66
    sub-long v20, v11, v9

    .line 67
    .line 68
    const-wide/16 v4, 0x0

    .line 69
    .line 70
    move-object v3, v15

    .line 71
    move-wide v7, v13

    .line 72
    move-wide/from16 v9, v16

    .line 73
    .line 74
    move-wide/from16 v11, v18

    .line 75
    .line 76
    move-wide/from16 v13, v20

    .line 77
    .line 78
    :try_start_2
    invoke-static/range {v3 .. v14}, Lhgz;->s(Ljava/lang/String;JLits;JJJJ)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :catchall_0
    move-exception v0

    .line 83
    :try_start_3
    monitor-exit v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 84
    :try_start_4
    throw v0
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 85
    :catch_0
    move-exception v0

    .line 86
    sget-object v2, Lilj;->a:Llph;

    .line 87
    .line 88
    invoke-virtual {v2}, Llns;->h()Lloq;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    check-cast v2, Llpe;

    .line 93
    .line 94
    invoke-interface {v2, v0}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    check-cast v0, Llpe;

    .line 99
    .line 100
    const-string v2, "Superpacks.java"

    .line 101
    .line 102
    const-string v3, "com/google/android/libraries/micore/superpacks/Superpacks"

    .line 103
    .line 104
    const-string v4, "applyPostSyncGcBehavior"

    .line 105
    .line 106
    const/16 v5, 0x64f

    .line 107
    .line 108
    invoke-interface {v0, v3, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    check-cast v0, Llpe;

    .line 113
    .line 114
    const-string v2, "Error occurred during post-sync garbage collection on superpack: %s"

    .line 115
    .line 116
    invoke-interface {v0, v2, v15}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    :goto_0
    return-object v1

    .line 120
    :cond_1
    iget-object v1, v0, Likc;->c:Ljava/lang/String;

    .line 121
    .line 122
    iget-object v3, v0, Likc;->b:Lman;

    .line 123
    .line 124
    iget-object v4, v0, Likc;->a:Likf;

    .line 125
    .line 126
    :try_start_5
    invoke-static {v3}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    check-cast v0, Likn;

    .line 131
    .line 132
    invoke-virtual {v0}, Likn;->e()Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-eqz v0, :cond_2

    .line 137
    .line 138
    iget-object v0, v4, Likf;->i:Lilm;

    .line 139
    .line 140
    new-instance v5, Lijk;

    .line 141
    .line 142
    const/4 v6, 0x2

    .line 143
    invoke-direct {v5, v1, v6}, Lijk;-><init>(Ljava/lang/Object;I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0, v5}, Lilm;->c(Lihn;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :catchall_1
    move-exception v0

    .line 151
    invoke-static {v0}, Lhfc;->t(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    instance-of v1, v0, Ljava/util/concurrent/CancellationException;

    .line 156
    .line 157
    if-nez v1, :cond_2

    .line 158
    .line 159
    iget-object v1, v4, Likf;->i:Lilm;

    .line 160
    .line 161
    new-instance v4, Lika;

    .line 162
    .line 163
    invoke-direct {v4, v2}, Lika;-><init>(I)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v1, v4}, Lilm;->c(Lihn;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    invoke-static {}, Lilh;->a()V

    .line 173
    .line 174
    .line 175
    :cond_2
    :goto_1
    return-object v3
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
