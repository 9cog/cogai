.class public final synthetic Lijw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzb;


# instance fields
.field public final synthetic a:Likf;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(Likf;Ljava/lang/String;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lijw;->a:Likf;

    .line 5
    .line 6
    iput-object p2, p0, Lijw;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-wide p3, p0, Lijw;->c:J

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


# virtual methods
.method public final a()Lman;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v7, v0, Lijw;->a:Likf;

    .line 4
    .line 5
    invoke-virtual {v7}, Likf;->g()V

    .line 6
    .line 7
    .line 8
    iget-object v1, v7, Likf;->h:Lioj;

    .line 9
    .line 10
    iget-object v8, v0, Lijw;->b:Ljava/lang/String;

    .line 11
    .line 12
    invoke-interface {v1, v8}, Lioj;->a(Ljava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    sget-object v2, Lilj;->a:Llph;

    .line 17
    .line 18
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const/16 v3, 0x308

    .line 23
    .line 24
    const-string v4, "com/google/android/libraries/micore/superpacks/Superpacks"

    .line 25
    .line 26
    const-string v5, "sync"

    .line 27
    .line 28
    const-string v6, "Superpacks.java"

    .line 29
    .line 30
    invoke-interface {v2, v4, v5, v3, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Llpe;

    .line 35
    .line 36
    const-string v3, "Syncing %s, version: %d"

    .line 37
    .line 38
    invoke-interface {v2, v3, v8, v1}, Llpe;->E(Ljava/lang/String;Ljava/lang/Object;I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v7, v8, v1, v5}, Likf;->a(Ljava/lang/String;ILjava/lang/String;)Lijj;

    .line 42
    .line 43
    .line 44
    move-result-object v9

    .line 45
    if-eqz v9, :cond_3

    .line 46
    .line 47
    invoke-virtual {v9}, Lijj;->e()Linc;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    check-cast v2, Likw;

    .line 52
    .line 53
    iget-object v2, v2, Likw;->a:Ljava/lang/String;

    .line 54
    .line 55
    iget-object v3, v7, Likf;->c:Likh;

    .line 56
    .line 57
    invoke-virtual {v3, v2}, Likh;->d(Ljava/lang/String;)Lijg;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    sget-object v5, Lilj;->a:Llph;

    .line 62
    .line 63
    invoke-virtual {v5}, Llpf;->l()Lloq;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    const/16 v10, 0x6a2

    .line 68
    .line 69
    const-string v11, "requestSlices"

    .line 70
    .line 71
    invoke-interface {v5, v4, v11, v10, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    check-cast v5, Llpe;

    .line 76
    .line 77
    const-string v10, "Slicing strategy for %s: %s"

    .line 78
    .line 79
    invoke-virtual {v9}, Lijj;->e()Linc;

    .line 80
    .line 81
    .line 82
    move-result-object v12

    .line 83
    invoke-interface {v5, v10, v12, v3}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iget-object v5, v7, Likf;->b:Liox;

    .line 87
    .line 88
    const/4 v10, 0x1

    .line 89
    invoke-interface {v5, v2, v10}, Liox;->a(Ljava/lang/String;Z)Liow;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    if-eqz v5, :cond_0

    .line 94
    .line 95
    iget-object v12, v5, Liow;->a:Llgq;

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_0
    sget v12, Llgq;->d:I

    .line 99
    .line 100
    sget-object v12, Llmc;->a:Llgq;

    .line 101
    .line 102
    :goto_0
    move-object/from16 v16, v12

    .line 103
    .line 104
    invoke-static/range {v16 .. v16}, Lilz;->c(Ljava/util/Collection;)Ljava/util/Set;

    .line 105
    .line 106
    .line 107
    move-result-object v15

    .line 108
    invoke-interface {v3, v9}, Lijg;->a(Lijj;)Lijf;

    .line 109
    .line 110
    .line 111
    move-result-object v17

    .line 112
    invoke-virtual/range {v17 .. v17}, Lijf;->d()Llgq;

    .line 113
    .line 114
    .line 115
    move-result-object v12

    .line 116
    invoke-virtual {v7, v2, v12}, Likf;->k(Ljava/lang/String;Ljava/util/List;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual/range {v17 .. v17}, Lijf;->a()Llgq;

    .line 120
    .line 121
    .line 122
    move-result-object v14

    .line 123
    sget-object v12, Lilj;->a:Llph;

    .line 124
    .line 125
    invoke-virtual {v12}, Llns;->f()Lloq;

    .line 126
    .line 127
    .line 128
    move-result-object v12

    .line 129
    check-cast v12, Llpe;

    .line 130
    .line 131
    const/16 v13, 0x6be

    .line 132
    .line 133
    invoke-interface {v12, v4, v11, v13, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    check-cast v4, Llpe;

    .line 138
    .line 139
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 140
    .line 141
    .line 142
    move-result-object v13

    .line 143
    new-instance v1, Lijr;

    .line 144
    .line 145
    invoke-direct {v1}, Lijr;-><init>()V

    .line 146
    .line 147
    .line 148
    invoke-static {v14, v1}, Lina;->h(Ljava/util/Collection;Lkza;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-virtual/range {v17 .. v17}, Lijf;->c()[B

    .line 153
    .line 154
    .line 155
    move-result-object v6

    .line 156
    if-eqz v6, :cond_1

    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_1
    const/4 v10, 0x0

    .line 160
    :goto_1
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 161
    .line 162
    .line 163
    move-result-object v6

    .line 164
    const-string v11, "Syncing %s (%d) with slices: %s, metadata: %b"

    .line 165
    .line 166
    move-object v10, v4

    .line 167
    move-object v12, v2

    .line 168
    move-object v4, v14

    .line 169
    move-object v14, v1

    .line 170
    move-object v1, v15

    .line 171
    move-object v15, v6

    .line 172
    invoke-interface/range {v10 .. v15}, Llpe;->L(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 176
    .line 177
    .line 178
    move-result-object v6

    .line 179
    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 180
    .line 181
    .line 182
    move-result v10

    .line 183
    if-eqz v10, :cond_2

    .line 184
    .line 185
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v10

    .line 189
    check-cast v10, Lily;

    .line 190
    .line 191
    iget-object v11, v7, Likf;->e:Lips;

    .line 192
    .line 193
    sget-object v12, Lilg;->a:Lilg;

    .line 194
    .line 195
    invoke-virtual {v11, v10}, Lips;->g(Lily;)Ljava/io/File;

    .line 196
    .line 197
    .line 198
    move-result-object v10

    .line 199
    invoke-virtual {v12, v10}, Lilg;->a(Ljava/io/File;)J

    .line 200
    .line 201
    .line 202
    goto :goto_2

    .line 203
    :cond_2
    iget-wide v10, v0, Lijw;->c:J

    .line 204
    .line 205
    invoke-interface {v3}, Lijg;->b()V

    .line 206
    .line 207
    .line 208
    iget-object v0, v7, Likf;->d:Lism;

    .line 209
    .line 210
    invoke-virtual {v0, v2, v4, v1}, Lism;->c(Ljava/lang/String;Ljava/util/Collection;Ljava/util/Set;)Lman;

    .line 211
    .line 212
    .line 213
    move-result-object v12

    .line 214
    new-instance v13, Lijs;

    .line 215
    .line 216
    move-object v0, v13

    .line 217
    move-object v1, v7

    .line 218
    move-object/from16 v3, v16

    .line 219
    .line 220
    move-object v6, v5

    .line 221
    move-object/from16 v5, v17

    .line 222
    .line 223
    invoke-direct/range {v0 .. v6}, Lijs;-><init>(Likf;Ljava/lang/String;Llgq;Ljava/util/List;Lijf;Liow;)V

    .line 224
    .line 225
    .line 226
    iget-object v0, v7, Likf;->f:Lmaq;

    .line 227
    .line 228
    invoke-static {v12, v13, v0}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 229
    .line 230
    .line 231
    move-result-object v6

    .line 232
    new-instance v12, Lijv;

    .line 233
    .line 234
    move-object v0, v12

    .line 235
    move-wide v2, v10

    .line 236
    move-object v4, v8

    .line 237
    move-object v5, v9

    .line 238
    invoke-direct/range {v0 .. v5}, Lijv;-><init>(Likf;JLjava/lang/String;Lijj;)V

    .line 239
    .line 240
    .line 241
    iget-object v0, v7, Likf;->f:Lmaq;

    .line 242
    .line 243
    invoke-static {v6, v12, v0}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    return-object v0

    .line 248
    :cond_3
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    new-instance v1, Lilp;

    .line 253
    .line 254
    const-string v2, "No manifest registered for "

    .line 255
    .line 256
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    invoke-direct {v1, v0}, Lilp;-><init>(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    throw v1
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
