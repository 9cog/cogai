.class public final Lfun;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lfuk;


# static fields
.field private static final a:Llph;

.field private static final b:Lfnv;

.field private static final c:Ljava/util/Locale;


# instance fields
.field private final d:Landroid/content/Context;

.field private final e:Lfus;

.field private final f:Lfuj;

.field private final g:Ljava/util/Set;

.field private final h:Lefw;

.field private final i:Lhdy;

.field private final j:Lgcr;

.field private k:Lful;

.field private final l:Lftc;

.field private final m:Lftc;

.field private final n:Lnzn;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, Lflo;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lfun;->a:Llph;

    .line 4
    .line 5
    sget-object v0, Lfoy;->a:Lfoy;

    .line 6
    .line 7
    new-instance v1, Lfnv;

    .line 8
    .line 9
    new-instance v2, Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v3, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-direct {v1, v0, v2, v3}, Lfnv;-><init>(Lfoy;Ljava/util/Map;Ljava/util/Map;)V

    .line 20
    .line 21
    .line 22
    sput-object v1, Lfun;->b:Lfnv;

    .line 23
    .line 24
    const-string v0, "EN"

    .line 25
    .line 26
    invoke-static {v0}, Lefx;->a(Ljava/lang/String;)Ljava/util/Locale;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lfun;->c:Ljava/util/Locale;

    .line 31
    .line 32
    return-void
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
.end method

.method public constructor <init>(Landroid/content/Context;Lftc;Lfus;Lfuj;Lnzn;Lftc;Ljava/util/Set;Lefw;Lhdy;Lgcr;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lfun;->k:Lful;

    .line 6
    .line 7
    iput-object p1, p0, Lfun;->d:Landroid/content/Context;

    .line 8
    .line 9
    iput-object p2, p0, Lfun;->l:Lftc;

    .line 10
    .line 11
    iput-object p3, p0, Lfun;->e:Lfus;

    .line 12
    .line 13
    iput-object p5, p0, Lfun;->n:Lnzn;

    .line 14
    .line 15
    iput-object p6, p0, Lfun;->m:Lftc;

    .line 16
    .line 17
    iput-object p4, p0, Lfun;->f:Lfuj;

    .line 18
    .line 19
    iput-object p7, p0, Lfun;->g:Ljava/util/Set;

    .line 20
    .line 21
    iput-object p8, p0, Lfun;->h:Lefw;

    .line 22
    .line 23
    iput-object p9, p0, Lfun;->i:Lhdy;

    .line 24
    .line 25
    iput-object p10, p0, Lfun;->j:Lgcr;

    .line 26
    .line 27
    return-void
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
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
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
.end method

.method private final c(Ljava/util/Map;Ljava/util/Map;ILfow;Lgcs;)Lfoz;
    .locals 2

    .line 1
    iget-object v0, p0, Lfun;->j:Lgcr;

    .line 2
    .line 3
    invoke-interface {v0, p5}, Lgcr;->a(Lgcs;)Lfpt;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lfoz;->a:Lfoz;

    .line 8
    .line 9
    invoke-virtual {v1}, Lmnz;->createBuilder()Lmns;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v1, v0, p1, p2}, Lfpk;->e(Lmns;Llgq;Ljava/util/Map;Ljava/util/Map;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, v1, Lmns;->b:Lmnz;

    .line 21
    .line 22
    invoke-virtual {p1}, Lmnz;->isMutable()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    invoke-virtual {v1}, Lmns;->o()V

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object p1, v1, Lmns;->b:Lmnz;

    .line 32
    .line 33
    move-object p2, p1

    .line 34
    check-cast p2, Lfoz;

    .line 35
    .line 36
    iget v0, p2, Lfoz;->b:I

    .line 37
    .line 38
    or-int/lit8 v0, v0, 0x40

    .line 39
    .line 40
    iput v0, p2, Lfoz;->b:I

    .line 41
    .line 42
    iput p3, p2, Lfoz;->k:I

    .line 43
    .line 44
    invoke-virtual {p1}, Lmnz;->isMutable()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_1

    .line 49
    .line 50
    invoke-virtual {v1}, Lmns;->o()V

    .line 51
    .line 52
    .line 53
    :cond_1
    iget-object p1, v1, Lmns;->b:Lmnz;

    .line 54
    .line 55
    move-object p2, p1

    .line 56
    check-cast p2, Lfoz;

    .line 57
    .line 58
    const/4 p3, 0x3

    .line 59
    iput p3, p2, Lfoz;->s:I

    .line 60
    .line 61
    iget p3, p2, Lfoz;->b:I

    .line 62
    .line 63
    or-int/lit16 p3, p3, 0x4000

    .line 64
    .line 65
    iput p3, p2, Lfoz;->b:I

    .line 66
    .line 67
    invoke-virtual {p1}, Lmnz;->isMutable()Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-nez p1, :cond_2

    .line 72
    .line 73
    invoke-virtual {v1}, Lmns;->o()V

    .line 74
    .line 75
    .line 76
    :cond_2
    iget-object p1, v1, Lmns;->b:Lmnz;

    .line 77
    .line 78
    check-cast p1, Lfoz;

    .line 79
    .line 80
    iget p2, p1, Lfoz;->b:I

    .line 81
    .line 82
    or-int/lit16 p2, p2, 0x200

    .line 83
    .line 84
    iput p2, p1, Lfoz;->b:I

    .line 85
    .line 86
    const/4 p2, 0x2

    .line 87
    iput p2, p1, Lfoz;->n:I

    .line 88
    .line 89
    iget-object p0, p0, Lfun;->j:Lgcr;

    .line 90
    .line 91
    invoke-interface {p0, p5}, Lgcr;->d(Lgcs;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    iget-object p1, v1, Lmns;->b:Lmnz;

    .line 96
    .line 97
    invoke-virtual {p1}, Lmnz;->isMutable()Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    if-nez p1, :cond_3

    .line 102
    .line 103
    invoke-virtual {v1}, Lmns;->o()V

    .line 104
    .line 105
    .line 106
    :cond_3
    iget-object p1, v1, Lmns;->b:Lmnz;

    .line 107
    .line 108
    check-cast p1, Lfoz;

    .line 109
    .line 110
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    .line 112
    .line 113
    iget p3, p1, Lfoz;->b:I

    .line 114
    .line 115
    or-int/2addr p2, p3

    .line 116
    iput p2, p1, Lfoz;->b:I

    .line 117
    .line 118
    iput-object p0, p1, Lfoz;->f:Ljava/lang/String;

    .line 119
    .line 120
    sget-object p0, Lfpa;->a:Lfpa;

    .line 121
    .line 122
    invoke-virtual {p0}, Lmnz;->createBuilder()Lmns;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    invoke-virtual {p0, p4}, Lmns;->I(Lfow;)V

    .line 127
    .line 128
    .line 129
    const/4 p1, 0x0

    .line 130
    invoke-virtual {p0, p1}, Lmns;->H(I)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v1, p0}, Lmns;->al(Lmns;)V

    .line 134
    .line 135
    .line 136
    iget-object p0, v1, Lmns;->b:Lmnz;

    .line 137
    .line 138
    invoke-virtual {p0}, Lmnz;->isMutable()Z

    .line 139
    .line 140
    .line 141
    move-result p0

    .line 142
    if-nez p0, :cond_4

    .line 143
    .line 144
    invoke-virtual {v1}, Lmns;->o()V

    .line 145
    .line 146
    .line 147
    :cond_4
    iget-object p0, v1, Lmns;->b:Lmnz;

    .line 148
    .line 149
    move-object p2, p0

    .line 150
    check-cast p2, Lfoz;

    .line 151
    .line 152
    iget p3, p2, Lfoz;->b:I

    .line 153
    .line 154
    or-int/lit16 p3, p3, 0x800

    .line 155
    .line 156
    iput p3, p2, Lfoz;->b:I

    .line 157
    .line 158
    iput p1, p2, Lfoz;->p:I

    .line 159
    .line 160
    invoke-virtual {p0}, Lmnz;->isMutable()Z

    .line 161
    .line 162
    .line 163
    move-result p0

    .line 164
    if-nez p0, :cond_5

    .line 165
    .line 166
    invoke-virtual {v1}, Lmns;->o()V

    .line 167
    .line 168
    .line 169
    :cond_5
    iget-object p0, v1, Lmns;->b:Lmnz;

    .line 170
    .line 171
    check-cast p0, Lfoz;

    .line 172
    .line 173
    iget p2, p0, Lfoz;->b:I

    .line 174
    .line 175
    or-int/lit16 p2, p2, 0x1000

    .line 176
    .line 177
    iput p2, p0, Lfoz;->b:I

    .line 178
    .line 179
    iput p1, p0, Lfoz;->q:I

    .line 180
    .line 181
    invoke-virtual {v1}, Lmns;->j()Lmnz;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    check-cast p0, Lfoz;

    .line 186
    .line 187
    return-object p0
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
.method public final a(Landroid/content/ComponentName;Landroid/graphics/Bitmap;Lfnk;Z)Lfnv;
    .locals 50

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    move-object/from16 v0, p3

    .line 4
    .line 5
    sget-object v1, Lfun;->a:Llph;

    .line 6
    .line 7
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/16 v3, 0x92

    .line 12
    .line 13
    const-string v7, "com/google/android/apps/miphone/aiai/matchmaker/screenmatcher/impl/ImageScreenMatcher"

    .line 14
    .line 15
    const-string v8, "matchEntities"

    .line 16
    .line 17
    const-string v9, "ImageScreenMatcher.java"

    .line 18
    .line 19
    invoke-interface {v2, v7, v8, v3, v9}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Llpe;

    .line 24
    .line 25
    const-string v3, "Matchmaking entities - begin."

    .line 26
    .line 27
    invoke-interface {v2, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object v2, v0, Lfnk;->a:Lfnq;

    .line 31
    .line 32
    iget-object v10, v2, Lfnq;->c:Ljava/lang/String;

    .line 33
    .line 34
    iget-wide v11, v2, Lfnq;->d:J

    .line 35
    .line 36
    iget-object v2, v2, Lfnq;->e:Lmoo;

    .line 37
    .line 38
    invoke-interface {v2}, Lmoo;->size()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    const/4 v13, 0x6

    .line 43
    const/4 v14, 0x4

    .line 44
    if-nez v2, :cond_6

    .line 45
    .line 46
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const/16 v1, 0x96

    .line 51
    .line 52
    invoke-interface {v0, v7, v8, v1, v9}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Llpe;

    .line 57
    .line 58
    const-string v1, "No content data found for session-id = %s"

    .line 59
    .line 60
    invoke-interface {v0, v1, v10}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    sget-object v0, Lfmz;->a:Lfmz;

    .line 64
    .line 65
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    iget-object v1, v6, Lfun;->m:Lftc;

    .line 70
    .line 71
    sget-object v2, Lfun;->b:Lfnv;

    .line 72
    .line 73
    iget-object v3, v2, Lfnv;->a:Lfoy;

    .line 74
    .line 75
    invoke-virtual {v1, v3}, Lftc;->d(Lfoy;)Lfne;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 80
    .line 81
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-nez v3, :cond_0

    .line 86
    .line 87
    invoke-virtual {v0}, Lmns;->o()V

    .line 88
    .line 89
    .line 90
    :cond_0
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 91
    .line 92
    check-cast v3, Lfmz;

    .line 93
    .line 94
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    iput-object v1, v3, Lfmz;->d:Ljava/lang/Object;

    .line 98
    .line 99
    iput v13, v3, Lfmz;->c:I

    .line 100
    .line 101
    invoke-virtual/range {p1 .. p1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 106
    .line 107
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    if-nez v3, :cond_1

    .line 112
    .line 113
    invoke-virtual {v0}, Lmns;->o()V

    .line 114
    .line 115
    .line 116
    :cond_1
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 117
    .line 118
    move-object v4, v3

    .line 119
    check-cast v4, Lfmz;

    .line 120
    .line 121
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    iget v5, v4, Lfmz;->b:I

    .line 125
    .line 126
    or-int/lit8 v5, v5, 0x8

    .line 127
    .line 128
    iput v5, v4, Lfmz;->b:I

    .line 129
    .line 130
    iput-object v1, v4, Lfmz;->g:Ljava/lang/String;

    .line 131
    .line 132
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-nez v1, :cond_2

    .line 137
    .line 138
    invoke-virtual {v0}, Lmns;->o()V

    .line 139
    .line 140
    .line 141
    :cond_2
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 142
    .line 143
    move-object v3, v1

    .line 144
    check-cast v3, Lfmz;

    .line 145
    .line 146
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 147
    .line 148
    .line 149
    iget v4, v3, Lfmz;->b:I

    .line 150
    .line 151
    or-int/lit8 v4, v4, 0x2

    .line 152
    .line 153
    iput v4, v3, Lfmz;->b:I

    .line 154
    .line 155
    iput-object v10, v3, Lfmz;->e:Ljava/lang/String;

    .line 156
    .line 157
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-nez v1, :cond_3

    .line 162
    .line 163
    invoke-virtual {v0}, Lmns;->o()V

    .line 164
    .line 165
    .line 166
    :cond_3
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 167
    .line 168
    check-cast v1, Lfmz;

    .line 169
    .line 170
    iget v3, v1, Lfmz;->b:I

    .line 171
    .line 172
    or-int/2addr v3, v14

    .line 173
    iput v3, v1, Lfmz;->b:I

    .line 174
    .line 175
    iput-wide v11, v1, Lfmz;->f:J

    .line 176
    .line 177
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    check-cast v0, Lfmz;

    .line 182
    .line 183
    iget-object v0, v6, Lfun;->g:Ljava/util/Set;

    .line 184
    .line 185
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-nez v0, :cond_5

    .line 190
    .line 191
    sget-object v0, Lfoy;->a:Lfoy;

    .line 192
    .line 193
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    new-instance v1, Lnzn;

    .line 198
    .line 199
    new-instance v2, Ljava/util/HashMap;

    .line 200
    .line 201
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 202
    .line 203
    .line 204
    new-instance v3, Ljava/util/HashMap;

    .line 205
    .line 206
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 207
    .line 208
    .line 209
    invoke-direct {v1, v0, v2, v3}, Lnzn;-><init>(Lmns;Ljava/util/Map;Ljava/util/Map;)V

    .line 210
    .line 211
    .line 212
    iget-object v0, v6, Lfun;->g:Ljava/util/Set;

    .line 213
    .line 214
    check-cast v0, Llmi;

    .line 215
    .line 216
    invoke-virtual {v0}, Llmi;->br()Llnq;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    if-eqz v2, :cond_4

    .line 225
    .line 226
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    check-cast v2, Lboz;

    .line 231
    .line 232
    invoke-interface {v2}, Lboz;->b()V

    .line 233
    .line 234
    .line 235
    goto :goto_0

    .line 236
    :cond_4
    invoke-virtual {v1}, Lnzn;->T()Lfnv;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    return-object v0

    .line 241
    :cond_5
    return-object v2

    .line 242
    :cond_6
    iget-object v1, v0, Lfnk;->a:Lfnq;

    .line 243
    .line 244
    invoke-virtual/range {p1 .. p1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    iget-object v2, v6, Lfun;->e:Lfus;

    .line 248
    .line 249
    invoke-interface {v2}, Lfus;->d()V

    .line 250
    .line 251
    .line 252
    new-instance v2, Ljava/util/HashMap;

    .line 253
    .line 254
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 255
    .line 256
    .line 257
    new-instance v3, Ljava/util/HashMap;

    .line 258
    .line 259
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 260
    .line 261
    .line 262
    sget-object v4, Lfoy;->a:Lfoy;

    .line 263
    .line 264
    invoke-virtual {v4}, Lmnz;->createBuilder()Lmns;

    .line 265
    .line 266
    .line 267
    move-result-object v4

    .line 268
    const/4 v5, 0x0

    .line 269
    :goto_1
    iget-object v13, v1, Lfnq;->e:Lmoo;

    .line 270
    .line 271
    invoke-interface {v13}, Lmoo;->size()I

    .line 272
    .line 273
    .line 274
    move-result v13

    .line 275
    const-string v16, "sel_"

    .line 276
    .line 277
    const/16 v17, -0x1

    .line 278
    .line 279
    const-string v18, "ent_group_"

    .line 280
    .line 281
    if-ge v5, v13, :cond_1e

    .line 282
    .line 283
    iget-object v13, v1, Lfnq;->e:Lmoo;

    .line 284
    .line 285
    invoke-interface {v13, v5}, Lmoo;->get(I)Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v13

    .line 289
    check-cast v13, Lfnp;

    .line 290
    .line 291
    iget-object v14, v13, Lfnp;->c:Lmoo;

    .line 292
    .line 293
    move-object/from16 v20, v1

    .line 294
    .line 295
    const/4 v15, 0x0

    .line 296
    :goto_2
    iget-object v1, v13, Lfnp;->d:Lmoo;

    .line 297
    .line 298
    invoke-interface {v1}, Lmoo;->size()I

    .line 299
    .line 300
    .line 301
    move-result v1

    .line 302
    if-ge v15, v1, :cond_b

    .line 303
    .line 304
    iget-object v1, v13, Lfnp;->d:Lmoo;

    .line 305
    .line 306
    invoke-interface {v1, v15}, Lmoo;->get(I)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v1

    .line 310
    check-cast v1, Lfnt;

    .line 311
    .line 312
    move-object/from16 v21, v13

    .line 313
    .line 314
    iget-object v13, v1, Lfnt;->c:Lmof;

    .line 315
    .line 316
    invoke-interface {v13}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 317
    .line 318
    .line 319
    move-result-object v13

    .line 320
    :goto_3
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 321
    .line 322
    .line 323
    move-result v22

    .line 324
    if-eqz v22, :cond_a

    .line 325
    .line 326
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v22

    .line 330
    check-cast v22, Ljava/lang/Integer;

    .line 331
    .line 332
    move-object/from16 v23, v13

    .line 333
    .line 334
    invoke-virtual/range {v22 .. v22}, Ljava/lang/Integer;->intValue()I

    .line 335
    .line 336
    .line 337
    move-result v13

    .line 338
    if-ltz v13, :cond_9

    .line 339
    .line 340
    invoke-interface {v14}, Ljava/util/List;->size()I

    .line 341
    .line 342
    .line 343
    move-result v0

    .line 344
    if-ge v13, v0, :cond_9

    .line 345
    .line 346
    invoke-interface {v14, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    check-cast v0, Lfow;

    .line 351
    .line 352
    move/from16 v22, v13

    .line 353
    .line 354
    iget v13, v0, Lfow;->e:I

    .line 355
    .line 356
    invoke-static {v13}, Ldor;->B(I)I

    .line 357
    .line 358
    .line 359
    move-result v13

    .line 360
    if-eqz v13, :cond_9

    .line 361
    .line 362
    move-object/from16 v24, v14

    .line 363
    .line 364
    const/4 v14, 0x3

    .line 365
    if-ne v13, v14, :cond_8

    .line 366
    .line 367
    iget v13, v0, Lfow;->b:I

    .line 368
    .line 369
    const/4 v14, 0x1

    .line 370
    and-int/2addr v13, v14

    .line 371
    if-eqz v13, :cond_8

    .line 372
    .line 373
    iget v13, v1, Lfnt;->h:I

    .line 374
    .line 375
    invoke-static {v13}, Ldor;->ac(I)I

    .line 376
    .line 377
    .line 378
    move-result v13

    .line 379
    if-nez v13, :cond_7

    .line 380
    .line 381
    goto :goto_4

    .line 382
    :cond_7
    const/4 v14, 0x4

    .line 383
    if-eq v13, v14, :cond_8

    .line 384
    .line 385
    :goto_4
    move/from16 v13, v22

    .line 386
    .line 387
    goto :goto_5

    .line 388
    :cond_8
    move-object/from16 v0, p3

    .line 389
    .line 390
    move-object/from16 v13, v23

    .line 391
    .line 392
    move-object/from16 v14, v24

    .line 393
    .line 394
    goto :goto_3

    .line 395
    :cond_9
    move-object/from16 v0, p3

    .line 396
    .line 397
    move-object/from16 v13, v23

    .line 398
    .line 399
    goto :goto_3

    .line 400
    :cond_a
    move-object/from16 v24, v14

    .line 401
    .line 402
    add-int/lit8 v15, v15, 0x1

    .line 403
    .line 404
    move-object/from16 v0, p3

    .line 405
    .line 406
    move-object/from16 v13, v21

    .line 407
    .line 408
    goto :goto_2

    .line 409
    :cond_b
    move/from16 v13, v17

    .line 410
    .line 411
    const/4 v0, 0x0

    .line 412
    :goto_5
    if-eqz v0, :cond_1d

    .line 413
    .line 414
    invoke-static/range {v16 .. v16}, Ldor;->ab(Ljava/lang/String;)Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v1

    .line 418
    invoke-static/range {v18 .. v18}, Ldor;->ab(Ljava/lang/String;)Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v14

    .line 422
    move-wide/from16 v21, v11

    .line 423
    .line 424
    iget-object v11, v4, Lmns;->b:Lmnz;

    .line 425
    .line 426
    invoke-virtual {v11}, Lmnz;->isMutable()Z

    .line 427
    .line 428
    .line 429
    move-result v11

    .line 430
    if-nez v11, :cond_c

    .line 431
    .line 432
    invoke-virtual {v4}, Lmns;->o()V

    .line 433
    .line 434
    .line 435
    :cond_c
    iget-object v11, v4, Lmns;->b:Lmnz;

    .line 436
    .line 437
    move-object v12, v11

    .line 438
    check-cast v12, Lfoy;

    .line 439
    .line 440
    move-object/from16 v23, v10

    .line 441
    .line 442
    iget v10, v12, Lfoy;->b:I

    .line 443
    .line 444
    const/16 v19, 0x1

    .line 445
    .line 446
    or-int/lit8 v10, v10, 0x1

    .line 447
    .line 448
    iput v10, v12, Lfoy;->b:I

    .line 449
    .line 450
    iput-object v14, v12, Lfoy;->c:Ljava/lang/String;

    .line 451
    .line 452
    invoke-virtual {v11}, Lmnz;->isMutable()Z

    .line 453
    .line 454
    .line 455
    move-result v10

    .line 456
    if-nez v10, :cond_d

    .line 457
    .line 458
    invoke-virtual {v4}, Lmns;->o()V

    .line 459
    .line 460
    .line 461
    :cond_d
    iget-object v10, v4, Lmns;->b:Lmnz;

    .line 462
    .line 463
    check-cast v10, Lfoy;

    .line 464
    .line 465
    iget v11, v10, Lfoy;->b:I

    .line 466
    .line 467
    or-int/lit8 v11, v11, 0x2

    .line 468
    .line 469
    iput v11, v10, Lfoy;->b:I

    .line 470
    .line 471
    const/4 v11, 0x1

    .line 472
    iput-boolean v11, v10, Lfoy;->d:Z

    .line 473
    .line 474
    sget-object v10, Lfoz;->a:Lfoz;

    .line 475
    .line 476
    invoke-virtual {v10}, Lmnz;->createBuilder()Lmns;

    .line 477
    .line 478
    .line 479
    move-result-object v10

    .line 480
    const-string v11, "ent_"

    .line 481
    .line 482
    invoke-static {v11}, Ldor;->ab(Ljava/lang/String;)Ljava/lang/String;

    .line 483
    .line 484
    .line 485
    move-result-object v11

    .line 486
    iget-object v12, v10, Lmns;->b:Lmnz;

    .line 487
    .line 488
    invoke-virtual {v12}, Lmnz;->isMutable()Z

    .line 489
    .line 490
    .line 491
    move-result v12

    .line 492
    if-nez v12, :cond_e

    .line 493
    .line 494
    invoke-virtual {v10}, Lmns;->o()V

    .line 495
    .line 496
    .line 497
    :cond_e
    iget-object v12, v10, Lmns;->b:Lmnz;

    .line 498
    .line 499
    move-object v14, v12

    .line 500
    check-cast v14, Lfoz;

    .line 501
    .line 502
    move-object/from16 v24, v7

    .line 503
    .line 504
    iget v7, v14, Lfoz;->b:I

    .line 505
    .line 506
    const/16 v19, 0x1

    .line 507
    .line 508
    or-int/lit8 v7, v7, 0x1

    .line 509
    .line 510
    iput v7, v14, Lfoz;->b:I

    .line 511
    .line 512
    iput-object v11, v14, Lfoz;->c:Ljava/lang/String;

    .line 513
    .line 514
    invoke-virtual {v12}, Lmnz;->isMutable()Z

    .line 515
    .line 516
    .line 517
    move-result v7

    .line 518
    if-nez v7, :cond_f

    .line 519
    .line 520
    invoke-virtual {v10}, Lmns;->o()V

    .line 521
    .line 522
    .line 523
    :cond_f
    iget-object v7, v10, Lmns;->b:Lmnz;

    .line 524
    .line 525
    move-object v11, v7

    .line 526
    check-cast v11, Lfoz;

    .line 527
    .line 528
    iget v12, v11, Lfoz;->b:I

    .line 529
    .line 530
    or-int/lit8 v12, v12, 0x2

    .line 531
    .line 532
    iput v12, v11, Lfoz;->b:I

    .line 533
    .line 534
    const-string v12, ""

    .line 535
    .line 536
    iput-object v12, v11, Lfoz;->f:Ljava/lang/String;

    .line 537
    .line 538
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 539
    .line 540
    .line 541
    move-result v7

    .line 542
    if-nez v7, :cond_10

    .line 543
    .line 544
    invoke-virtual {v10}, Lmns;->o()V

    .line 545
    .line 546
    .line 547
    :cond_10
    iget-object v7, v10, Lmns;->b:Lmnz;

    .line 548
    .line 549
    move-object v11, v7

    .line 550
    check-cast v11, Lfoz;

    .line 551
    .line 552
    iget v12, v11, Lfoz;->b:I

    .line 553
    .line 554
    or-int/lit8 v12, v12, 0x8

    .line 555
    .line 556
    iput v12, v11, Lfoz;->b:I

    .line 557
    .line 558
    const-string v12, "IMAGE_CLASSIFIER"

    .line 559
    .line 560
    iput-object v12, v11, Lfoz;->h:Ljava/lang/String;

    .line 561
    .line 562
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 563
    .line 564
    .line 565
    move-result v7

    .line 566
    if-nez v7, :cond_11

    .line 567
    .line 568
    invoke-virtual {v10}, Lmns;->o()V

    .line 569
    .line 570
    .line 571
    :cond_11
    iget-object v7, v10, Lmns;->b:Lmnz;

    .line 572
    .line 573
    check-cast v7, Lfoz;

    .line 574
    .line 575
    iget v11, v7, Lfoz;->b:I

    .line 576
    .line 577
    const/4 v12, 0x4

    .line 578
    or-int/2addr v11, v12

    .line 579
    iput v11, v7, Lfoz;->b:I

    .line 580
    .line 581
    const-string v11, "UNKNOWN_ANNOTATION_TYPE"

    .line 582
    .line 583
    iput-object v11, v7, Lfoz;->g:Ljava/lang/String;

    .line 584
    .line 585
    sget-object v7, Lmfa;->a:Lmfa;

    .line 586
    .line 587
    invoke-virtual {v7}, Lmfa;->name()Ljava/lang/String;

    .line 588
    .line 589
    .line 590
    move-result-object v7

    .line 591
    iget-object v11, v10, Lmns;->b:Lmnz;

    .line 592
    .line 593
    invoke-virtual {v11}, Lmnz;->isMutable()Z

    .line 594
    .line 595
    .line 596
    move-result v11

    .line 597
    if-nez v11, :cond_12

    .line 598
    .line 599
    invoke-virtual {v10}, Lmns;->o()V

    .line 600
    .line 601
    .line 602
    :cond_12
    iget-object v11, v10, Lmns;->b:Lmnz;

    .line 603
    .line 604
    move-object v12, v11

    .line 605
    check-cast v12, Lfoz;

    .line 606
    .line 607
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 608
    .line 609
    .line 610
    iget v14, v12, Lfoz;->b:I

    .line 611
    .line 612
    or-int/lit8 v14, v14, 0x10

    .line 613
    .line 614
    iput v14, v12, Lfoz;->b:I

    .line 615
    .line 616
    iput-object v7, v12, Lfoz;->i:Ljava/lang/String;

    .line 617
    .line 618
    invoke-virtual {v11}, Lmnz;->isMutable()Z

    .line 619
    .line 620
    .line 621
    move-result v7

    .line 622
    if-nez v7, :cond_13

    .line 623
    .line 624
    invoke-virtual {v10}, Lmns;->o()V

    .line 625
    .line 626
    .line 627
    :cond_13
    iget-object v7, v10, Lmns;->b:Lmnz;

    .line 628
    .line 629
    move-object v11, v7

    .line 630
    check-cast v11, Lfoz;

    .line 631
    .line 632
    iget v12, v11, Lfoz;->b:I

    .line 633
    .line 634
    or-int/lit8 v12, v12, 0x40

    .line 635
    .line 636
    iput v12, v11, Lfoz;->b:I

    .line 637
    .line 638
    iput v5, v11, Lfoz;->k:I

    .line 639
    .line 640
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 641
    .line 642
    .line 643
    move-result v5

    .line 644
    if-nez v5, :cond_14

    .line 645
    .line 646
    invoke-virtual {v10}, Lmns;->o()V

    .line 647
    .line 648
    .line 649
    :cond_14
    iget-object v5, v10, Lmns;->b:Lmnz;

    .line 650
    .line 651
    check-cast v5, Lfoz;

    .line 652
    .line 653
    iget v7, v5, Lfoz;->b:I

    .line 654
    .line 655
    or-int/lit16 v7, v7, 0x80

    .line 656
    .line 657
    iput v7, v5, Lfoz;->b:I

    .line 658
    .line 659
    iput v15, v5, Lfoz;->l:I

    .line 660
    .line 661
    sget-object v5, Lfpa;->a:Lfpa;

    .line 662
    .line 663
    invoke-virtual {v5}, Lmnz;->createBuilder()Lmns;

    .line 664
    .line 665
    .line 666
    move-result-object v5

    .line 667
    iget-object v7, v5, Lmns;->b:Lmnz;

    .line 668
    .line 669
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 670
    .line 671
    .line 672
    move-result v7

    .line 673
    if-nez v7, :cond_15

    .line 674
    .line 675
    invoke-virtual {v5}, Lmns;->o()V

    .line 676
    .line 677
    .line 678
    :cond_15
    iget-object v7, v5, Lmns;->b:Lmnz;

    .line 679
    .line 680
    check-cast v7, Lfpa;

    .line 681
    .line 682
    iget v11, v7, Lfpa;->b:I

    .line 683
    .line 684
    const/4 v12, 0x1

    .line 685
    or-int/2addr v11, v12

    .line 686
    iput v11, v7, Lfpa;->b:I

    .line 687
    .line 688
    iput-object v1, v7, Lfpa;->d:Ljava/lang/String;

    .line 689
    .line 690
    invoke-virtual {v5, v0}, Lmns;->I(Lfow;)V

    .line 691
    .line 692
    .line 693
    invoke-virtual {v5, v13}, Lmns;->H(I)V

    .line 694
    .line 695
    .line 696
    invoke-virtual {v10, v5}, Lmns;->al(Lmns;)V

    .line 697
    .line 698
    .line 699
    new-instance v1, Landroid/graphics/Rect;

    .line 700
    .line 701
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 702
    .line 703
    .line 704
    iget-object v0, v0, Lfow;->c:Lfpg;

    .line 705
    .line 706
    if-nez v0, :cond_16

    .line 707
    .line 708
    sget-object v0, Lfpg;->a:Lfpg;

    .line 709
    .line 710
    :cond_16
    iget v5, v0, Lfpg;->c:F

    .line 711
    .line 712
    float-to-int v7, v5

    .line 713
    iget v11, v0, Lfpg;->d:F

    .line 714
    .line 715
    float-to-int v12, v11

    .line 716
    iget v13, v0, Lfpg;->e:F

    .line 717
    .line 718
    add-float/2addr v5, v13

    .line 719
    iget v0, v0, Lfpg;->f:F

    .line 720
    .line 721
    add-float/2addr v11, v0

    .line 722
    float-to-int v0, v5

    .line 723
    float-to-int v5, v11

    .line 724
    invoke-virtual {v1, v7, v12, v0, v5}, Landroid/graphics/Rect;->set(IIII)V

    .line 725
    .line 726
    .line 727
    iget-object v0, v6, Lfun;->d:Landroid/content/Context;

    .line 728
    .line 729
    iget-object v1, v6, Lfun;->j:Lgcr;

    .line 730
    .line 731
    iget-object v5, v6, Lfun;->i:Lhdy;

    .line 732
    .line 733
    invoke-interface {v5}, Lhdy;->f()Ljava/lang/Object;

    .line 734
    .line 735
    .line 736
    move-result-object v5

    .line 737
    check-cast v5, Lfte;

    .line 738
    .line 739
    iget-boolean v5, v5, Lfte;->k:Z

    .line 740
    .line 741
    new-instance v7, Llgl;

    .line 742
    .line 743
    invoke-direct {v7}, Llgl;-><init>()V

    .line 744
    .line 745
    .line 746
    const-string v11, "com.google.android.as"

    .line 747
    .line 748
    const/high16 v12, 0x10000000

    .line 749
    .line 750
    if-eqz v5, :cond_17

    .line 751
    .line 752
    const v1, 0x7f080131

    .line 753
    .line 754
    .line 755
    invoke-virtual {v0, v1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 756
    .line 757
    .line 758
    move-result-object v1

    .line 759
    new-instance v5, Landroid/content/Intent;

    .line 760
    .line 761
    invoke-direct {v5}, Landroid/content/Intent;-><init>()V

    .line 762
    .line 763
    .line 764
    invoke-virtual {v5, v12}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 765
    .line 766
    .line 767
    move-result-object v5

    .line 768
    const-string v13, "com.google.android.apps.miphone.aiai.matchmaker.searchImageIntentReceiver"

    .line 769
    .line 770
    invoke-virtual {v5, v11, v13}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 771
    .line 772
    .line 773
    move-result-object v5

    .line 774
    const v13, 0x7f13033d

    .line 775
    .line 776
    .line 777
    invoke-virtual {v0, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 778
    .line 779
    .line 780
    move-result-object v13

    .line 781
    new-instance v14, Loto;

    .line 782
    .line 783
    const/4 v15, 0x0

    .line 784
    invoke-direct {v14, v15, v15, v15, v15}, Loto;-><init>([B[B[B[B)V

    .line 785
    .line 786
    .line 787
    invoke-virtual {v14, v5}, Loto;->j(Landroid/content/Intent;)V

    .line 788
    .line 789
    .line 790
    invoke-virtual {v14, v1}, Loto;->i(Landroid/graphics/drawable/Drawable;)V

    .line 791
    .line 792
    .line 793
    invoke-virtual {v14}, Loto;->h()Lfps;

    .line 794
    .line 795
    .line 796
    move-result-object v1

    .line 797
    invoke-static {v1}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 798
    .line 799
    .line 800
    move-result-object v1

    .line 801
    new-instance v5, Lfpm;

    .line 802
    .line 803
    const/4 v14, 0x0

    .line 804
    invoke-direct {v5, v13, v1, v14}, Lfpm;-><init>(Ljava/lang/String;Llgq;Z)V

    .line 805
    .line 806
    .line 807
    invoke-virtual {v7, v5}, Llgl;->h(Ljava/lang/Object;)V

    .line 808
    .line 809
    .line 810
    goto :goto_6

    .line 811
    :cond_17
    const/4 v15, 0x0

    .line 812
    if-eqz p4, :cond_18

    .line 813
    .line 814
    sget-object v5, Lgcs;->b:Lgcs;

    .line 815
    .line 816
    invoke-interface {v1, v5}, Lgcr;->a(Lgcs;)Lfpt;

    .line 817
    .line 818
    .line 819
    move-result-object v1

    .line 820
    invoke-virtual {v7, v1}, Llgl;->h(Ljava/lang/Object;)V

    .line 821
    .line 822
    .line 823
    :cond_18
    :goto_6
    const v1, 0x7f13038e

    .line 824
    .line 825
    .line 826
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 827
    .line 828
    .line 829
    move-result-object v0

    .line 830
    new-instance v1, Landroid/content/Intent;

    .line 831
    .line 832
    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    .line 833
    .line 834
    .line 835
    invoke-virtual {v1, v12}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 836
    .line 837
    .line 838
    move-result-object v1

    .line 839
    const-string v5, "com.google.android.apps.miphone.aiai.matchmaker.ImageIntentReceiver"

    .line 840
    .line 841
    invoke-virtual {v1, v11, v5}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 842
    .line 843
    .line 844
    move-result-object v1

    .line 845
    invoke-static {v0, v1}, Ldor;->T(Ljava/lang/String;Landroid/content/Intent;)Lfpt;

    .line 846
    .line 847
    .line 848
    move-result-object v0

    .line 849
    invoke-virtual {v7, v0}, Llgl;->h(Ljava/lang/Object;)V

    .line 850
    .line 851
    .line 852
    invoke-virtual {v7}, Llgl;->g()Llgq;

    .line 853
    .line 854
    .line 855
    move-result-object v0

    .line 856
    invoke-static {v10, v0, v2, v3}, Lfpk;->e(Lmns;Llgq;Ljava/util/Map;Ljava/util/Map;)V

    .line 857
    .line 858
    .line 859
    invoke-virtual {v4, v10}, Lmns;->ak(Lmns;)V

    .line 860
    .line 861
    .line 862
    sget-object v0, Lfpc;->a:Lfpc;

    .line 863
    .line 864
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 865
    .line 866
    .line 867
    move-result-object v0

    .line 868
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    .line 869
    .line 870
    .line 871
    move-result v1

    .line 872
    const/4 v5, 0x1

    .line 873
    xor-int/2addr v1, v5

    .line 874
    iget-object v5, v0, Lmns;->b:Lmnz;

    .line 875
    .line 876
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 877
    .line 878
    .line 879
    move-result v5

    .line 880
    if-nez v5, :cond_19

    .line 881
    .line 882
    invoke-virtual {v0}, Lmns;->o()V

    .line 883
    .line 884
    .line 885
    :cond_19
    iget-object v5, v0, Lmns;->b:Lmnz;

    .line 886
    .line 887
    check-cast v5, Lfpc;

    .line 888
    .line 889
    iget v7, v5, Lfpc;->b:I

    .line 890
    .line 891
    or-int/lit8 v7, v7, 0x2

    .line 892
    .line 893
    iput v7, v5, Lfpc;->b:I

    .line 894
    .line 895
    iput-boolean v1, v5, Lfpc;->d:Z

    .line 896
    .line 897
    invoke-interface {v3}, Ljava/util/Map;->isEmpty()Z

    .line 898
    .line 899
    .line 900
    move-result v1

    .line 901
    const/4 v5, 0x1

    .line 902
    xor-int/2addr v1, v5

    .line 903
    iget-object v7, v0, Lmns;->b:Lmnz;

    .line 904
    .line 905
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 906
    .line 907
    .line 908
    move-result v7

    .line 909
    if-nez v7, :cond_1a

    .line 910
    .line 911
    invoke-virtual {v0}, Lmns;->o()V

    .line 912
    .line 913
    .line 914
    :cond_1a
    iget-object v7, v0, Lmns;->b:Lmnz;

    .line 915
    .line 916
    check-cast v7, Lfpc;

    .line 917
    .line 918
    iget v10, v7, Lfpc;->b:I

    .line 919
    .line 920
    or-int/2addr v10, v5

    .line 921
    iput v10, v7, Lfpc;->b:I

    .line 922
    .line 923
    iput-boolean v1, v7, Lfpc;->c:Z

    .line 924
    .line 925
    iget-object v1, v4, Lmns;->b:Lmnz;

    .line 926
    .line 927
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 928
    .line 929
    .line 930
    move-result v1

    .line 931
    if-nez v1, :cond_1b

    .line 932
    .line 933
    invoke-virtual {v4}, Lmns;->o()V

    .line 934
    .line 935
    .line 936
    :cond_1b
    iget-object v1, v4, Lmns;->b:Lmnz;

    .line 937
    .line 938
    check-cast v1, Lfoy;

    .line 939
    .line 940
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 941
    .line 942
    .line 943
    move-result-object v0

    .line 944
    check-cast v0, Lfpc;

    .line 945
    .line 946
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 947
    .line 948
    .line 949
    iput-object v0, v1, Lfoy;->h:Lfpc;

    .line 950
    .line 951
    iget v0, v1, Lfoy;->b:I

    .line 952
    .line 953
    or-int/lit8 v0, v0, 0x10

    .line 954
    .line 955
    iput v0, v1, Lfoy;->b:I

    .line 956
    .line 957
    invoke-interface {v3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 958
    .line 959
    .line 960
    move-result-object v0

    .line 961
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 962
    .line 963
    .line 964
    move-result-object v0

    .line 965
    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 966
    .line 967
    .line 968
    move-result v1

    .line 969
    if-eqz v1, :cond_1c

    .line 970
    .line 971
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 972
    .line 973
    .line 974
    move-result-object v1

    .line 975
    check-cast v1, Ljava/util/Map$Entry;

    .line 976
    .line 977
    iget-object v5, v6, Lfun;->n:Lnzn;

    .line 978
    .line 979
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 980
    .line 981
    .line 982
    move-result-object v7

    .line 983
    check-cast v7, Ljava/lang/String;

    .line 984
    .line 985
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 986
    .line 987
    .line 988
    move-result-object v1

    .line 989
    check-cast v1, Landroid/app/PendingIntent;

    .line 990
    .line 991
    invoke-virtual {v5, v7, v1}, Lnzn;->H(Ljava/lang/String;Landroid/app/PendingIntent;)V

    .line 992
    .line 993
    .line 994
    goto :goto_7

    .line 995
    :cond_1c
    new-instance v0, Lnzn;

    .line 996
    .line 997
    invoke-direct {v0, v4, v2, v3}, Lnzn;-><init>(Lmns;Ljava/util/Map;Ljava/util/Map;)V

    .line 998
    .line 999
    .line 1000
    goto :goto_8

    .line 1001
    :cond_1d
    move-object/from16 v24, v7

    .line 1002
    .line 1003
    move-object/from16 v23, v10

    .line 1004
    .line 1005
    move-wide/from16 v21, v11

    .line 1006
    .line 1007
    add-int/lit8 v5, v5, 0x1

    .line 1008
    .line 1009
    move-object/from16 v0, p3

    .line 1010
    .line 1011
    move-object/from16 v1, v20

    .line 1012
    .line 1013
    const/4 v14, 0x4

    .line 1014
    goto/16 :goto_1

    .line 1015
    .line 1016
    :cond_1e
    move-object/from16 v24, v7

    .line 1017
    .line 1018
    move-object/from16 v23, v10

    .line 1019
    .line 1020
    move-wide/from16 v21, v11

    .line 1021
    .line 1022
    const/4 v15, 0x0

    .line 1023
    move-object v0, v15

    .line 1024
    :goto_8
    if-eqz v0, :cond_24

    .line 1025
    .line 1026
    iget-object v1, v6, Lfun;->g:Ljava/util/Set;

    .line 1027
    .line 1028
    check-cast v1, Llmi;

    .line 1029
    .line 1030
    invoke-virtual {v1}, Llmi;->br()Llnq;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v1

    .line 1034
    :goto_9
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1035
    .line 1036
    .line 1037
    move-result v2

    .line 1038
    if-eqz v2, :cond_1f

    .line 1039
    .line 1040
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1041
    .line 1042
    .line 1043
    move-result-object v2

    .line 1044
    check-cast v2, Lboz;

    .line 1045
    .line 1046
    invoke-interface {v2}, Lboz;->b()V

    .line 1047
    .line 1048
    .line 1049
    goto :goto_9

    .line 1050
    :cond_1f
    invoke-virtual {v0}, Lnzn;->T()Lfnv;

    .line 1051
    .line 1052
    .line 1053
    move-result-object v0

    .line 1054
    sget-object v1, Lfun;->a:Llph;

    .line 1055
    .line 1056
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 1057
    .line 1058
    .line 1059
    move-result-object v1

    .line 1060
    const/16 v2, 0xb6

    .line 1061
    .line 1062
    move-object/from16 v7, v24

    .line 1063
    .line 1064
    invoke-interface {v1, v7, v8, v2, v9}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v1

    .line 1068
    check-cast v1, Llpe;

    .line 1069
    .line 1070
    const-string v2, "Matchmaking entities - found image based entities session-id = %s"

    .line 1071
    .line 1072
    move-object/from16 v10, v23

    .line 1073
    .line 1074
    invoke-interface {v1, v2, v10}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1075
    .line 1076
    .line 1077
    sget-object v1, Lfmz;->a:Lfmz;

    .line 1078
    .line 1079
    invoke-virtual {v1}, Lmnz;->createBuilder()Lmns;

    .line 1080
    .line 1081
    .line 1082
    move-result-object v1

    .line 1083
    iget-object v2, v6, Lfun;->m:Lftc;

    .line 1084
    .line 1085
    iget-object v3, v0, Lfnv;->a:Lfoy;

    .line 1086
    .line 1087
    invoke-virtual {v2, v3}, Lftc;->d(Lfoy;)Lfne;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v2

    .line 1091
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 1092
    .line 1093
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 1094
    .line 1095
    .line 1096
    move-result v3

    .line 1097
    if-nez v3, :cond_20

    .line 1098
    .line 1099
    invoke-virtual {v1}, Lmns;->o()V

    .line 1100
    .line 1101
    .line 1102
    :cond_20
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 1103
    .line 1104
    check-cast v3, Lfmz;

    .line 1105
    .line 1106
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1107
    .line 1108
    .line 1109
    iput-object v2, v3, Lfmz;->d:Ljava/lang/Object;

    .line 1110
    .line 1111
    const/4 v2, 0x6

    .line 1112
    iput v2, v3, Lfmz;->c:I

    .line 1113
    .line 1114
    invoke-virtual/range {p1 .. p1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 1115
    .line 1116
    .line 1117
    move-result-object v2

    .line 1118
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 1119
    .line 1120
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 1121
    .line 1122
    .line 1123
    move-result v3

    .line 1124
    if-nez v3, :cond_21

    .line 1125
    .line 1126
    invoke-virtual {v1}, Lmns;->o()V

    .line 1127
    .line 1128
    .line 1129
    :cond_21
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 1130
    .line 1131
    move-object v4, v3

    .line 1132
    check-cast v4, Lfmz;

    .line 1133
    .line 1134
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1135
    .line 1136
    .line 1137
    iget v5, v4, Lfmz;->b:I

    .line 1138
    .line 1139
    or-int/lit8 v5, v5, 0x8

    .line 1140
    .line 1141
    iput v5, v4, Lfmz;->b:I

    .line 1142
    .line 1143
    iput-object v2, v4, Lfmz;->g:Ljava/lang/String;

    .line 1144
    .line 1145
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 1146
    .line 1147
    .line 1148
    move-result v2

    .line 1149
    if-nez v2, :cond_22

    .line 1150
    .line 1151
    invoke-virtual {v1}, Lmns;->o()V

    .line 1152
    .line 1153
    .line 1154
    :cond_22
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 1155
    .line 1156
    move-object v3, v2

    .line 1157
    check-cast v3, Lfmz;

    .line 1158
    .line 1159
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1160
    .line 1161
    .line 1162
    iget v4, v3, Lfmz;->b:I

    .line 1163
    .line 1164
    or-int/lit8 v4, v4, 0x2

    .line 1165
    .line 1166
    iput v4, v3, Lfmz;->b:I

    .line 1167
    .line 1168
    iput-object v10, v3, Lfmz;->e:Ljava/lang/String;

    .line 1169
    .line 1170
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 1171
    .line 1172
    .line 1173
    move-result v2

    .line 1174
    if-nez v2, :cond_23

    .line 1175
    .line 1176
    invoke-virtual {v1}, Lmns;->o()V

    .line 1177
    .line 1178
    .line 1179
    :cond_23
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 1180
    .line 1181
    check-cast v2, Lfmz;

    .line 1182
    .line 1183
    iget v3, v2, Lfmz;->b:I

    .line 1184
    .line 1185
    const/4 v4, 0x4

    .line 1186
    or-int/2addr v3, v4

    .line 1187
    iput v3, v2, Lfmz;->b:I

    .line 1188
    .line 1189
    move-wide/from16 v11, v21

    .line 1190
    .line 1191
    iput-wide v11, v2, Lfmz;->f:J

    .line 1192
    .line 1193
    invoke-virtual {v1}, Lmns;->j()Lmnz;

    .line 1194
    .line 1195
    .line 1196
    move-result-object v1

    .line 1197
    check-cast v1, Lfmz;

    .line 1198
    .line 1199
    return-object v0

    .line 1200
    :cond_24
    move-wide/from16 v11, v21

    .line 1201
    .line 1202
    move-object/from16 v10, v23

    .line 1203
    .line 1204
    move-object/from16 v7, v24

    .line 1205
    .line 1206
    sget-object v0, Lfoy;->a:Lfoy;

    .line 1207
    .line 1208
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 1209
    .line 1210
    .line 1211
    move-result-object v13

    .line 1212
    invoke-static/range {v18 .. v18}, Ldor;->ab(Ljava/lang/String;)Ljava/lang/String;

    .line 1213
    .line 1214
    .line 1215
    move-result-object v0

    .line 1216
    iget-object v1, v13, Lmns;->b:Lmnz;

    .line 1217
    .line 1218
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 1219
    .line 1220
    .line 1221
    move-result v1

    .line 1222
    if-nez v1, :cond_25

    .line 1223
    .line 1224
    invoke-virtual {v13}, Lmns;->o()V

    .line 1225
    .line 1226
    .line 1227
    :cond_25
    iget-object v1, v13, Lmns;->b:Lmnz;

    .line 1228
    .line 1229
    move-object v2, v1

    .line 1230
    check-cast v2, Lfoy;

    .line 1231
    .line 1232
    iget v3, v2, Lfoy;->b:I

    .line 1233
    .line 1234
    const/4 v4, 0x1

    .line 1235
    or-int/2addr v3, v4

    .line 1236
    iput v3, v2, Lfoy;->b:I

    .line 1237
    .line 1238
    iput-object v0, v2, Lfoy;->c:Ljava/lang/String;

    .line 1239
    .line 1240
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 1241
    .line 1242
    .line 1243
    move-result v0

    .line 1244
    if-nez v0, :cond_26

    .line 1245
    .line 1246
    invoke-virtual {v13}, Lmns;->o()V

    .line 1247
    .line 1248
    .line 1249
    :cond_26
    iget-object v0, v13, Lmns;->b:Lmnz;

    .line 1250
    .line 1251
    check-cast v0, Lfoy;

    .line 1252
    .line 1253
    iget v1, v0, Lfoy;->b:I

    .line 1254
    .line 1255
    or-int/lit8 v1, v1, 0x2

    .line 1256
    .line 1257
    iput v1, v0, Lfoy;->b:I

    .line 1258
    .line 1259
    const/4 v1, 0x1

    .line 1260
    iput-boolean v1, v0, Lfoy;->d:Z

    .line 1261
    .line 1262
    iget-object v0, v6, Lfun;->k:Lful;

    .line 1263
    .line 1264
    if-eqz v0, :cond_28

    .line 1265
    .line 1266
    iget-object v0, v0, Lful;->a:Ljava/lang/String;

    .line 1267
    .line 1268
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1269
    .line 1270
    .line 1271
    move-result v0

    .line 1272
    if-eqz v0, :cond_28

    .line 1273
    .line 1274
    iget-object v0, v6, Lfun;->k:Lful;

    .line 1275
    .line 1276
    iget-object v0, v0, Lful;->d:Ljava/util/List;

    .line 1277
    .line 1278
    move-object/from16 v1, p3

    .line 1279
    .line 1280
    iget-object v2, v1, Lfnk;->a:Lfnq;

    .line 1281
    .line 1282
    iget-object v2, v2, Lfnq;->e:Lmoo;

    .line 1283
    .line 1284
    invoke-interface {v2}, Lmoo;->size()I

    .line 1285
    .line 1286
    .line 1287
    move-result v2

    .line 1288
    move-object v3, v0

    .line 1289
    check-cast v3, Llmc;

    .line 1290
    .line 1291
    iget v3, v3, Llmc;->c:I

    .line 1292
    .line 1293
    if-ne v2, v3, :cond_27

    .line 1294
    .line 1295
    move-object/from16 v32, v7

    .line 1296
    .line 1297
    move-object/from16 v33, v8

    .line 1298
    .line 1299
    move-object/from16 v34, v9

    .line 1300
    .line 1301
    move-object/from16 v31, v10

    .line 1302
    .line 1303
    move-wide/from16 v28, v11

    .line 1304
    .line 1305
    move-object/from16 v30, v13

    .line 1306
    .line 1307
    goto/16 :goto_c

    .line 1308
    .line 1309
    :cond_27
    new-instance v0, Ljava/lang/AssertionError;

    .line 1310
    .line 1311
    const-string v1, "Did not find a 1:1 mapping of contentsData.contents to screenTexts."

    .line 1312
    .line 1313
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 1314
    .line 1315
    .line 1316
    throw v0

    .line 1317
    :cond_28
    move-object/from16 v1, p3

    .line 1318
    .line 1319
    iget-object v0, v1, Lfnk;->a:Lfnq;

    .line 1320
    .line 1321
    sget v2, Lfpk;->a:I

    .line 1322
    .line 1323
    new-instance v2, Ljava/util/ArrayList;

    .line 1324
    .line 1325
    iget-object v3, v0, Lfnq;->e:Lmoo;

    .line 1326
    .line 1327
    invoke-interface {v3}, Lmoo;->size()I

    .line 1328
    .line 1329
    .line 1330
    move-result v3

    .line 1331
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 1332
    .line 1333
    .line 1334
    iget-object v0, v0, Lfnq;->e:Lmoo;

    .line 1335
    .line 1336
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1337
    .line 1338
    .line 1339
    move-result-object v0

    .line 1340
    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1341
    .line 1342
    .line 1343
    move-result v3

    .line 1344
    if-eqz v3, :cond_2b

    .line 1345
    .line 1346
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1347
    .line 1348
    .line 1349
    move-result-object v3

    .line 1350
    check-cast v3, Lfnp;

    .line 1351
    .line 1352
    sget v4, Llgq;->d:I

    .line 1353
    .line 1354
    new-instance v4, Llgl;

    .line 1355
    .line 1356
    invoke-direct {v4}, Llgl;-><init>()V

    .line 1357
    .line 1358
    .line 1359
    iget-object v5, v3, Lfnp;->c:Lmoo;

    .line 1360
    .line 1361
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1362
    .line 1363
    .line 1364
    move-result-object v5

    .line 1365
    :goto_b
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 1366
    .line 1367
    .line 1368
    move-result v14

    .line 1369
    if-eqz v14, :cond_2a

    .line 1370
    .line 1371
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1372
    .line 1373
    .line 1374
    move-result-object v14

    .line 1375
    check-cast v14, Lfow;

    .line 1376
    .line 1377
    iget-object v15, v14, Lfow;->c:Lfpg;

    .line 1378
    .line 1379
    if-nez v15, :cond_29

    .line 1380
    .line 1381
    sget-object v15, Lfpg;->a:Lfpg;

    .line 1382
    .line 1383
    :cond_29
    move-object/from16 v18, v0

    .line 1384
    .line 1385
    iget-object v0, v14, Lfow;->d:Ljava/lang/String;

    .line 1386
    .line 1387
    move-object/from16 v27, v5

    .line 1388
    .line 1389
    iget v5, v14, Lfow;->i:I

    .line 1390
    .line 1391
    move-wide/from16 v28, v11

    .line 1392
    .line 1393
    iget v11, v14, Lfow;->j:I

    .line 1394
    .line 1395
    iget v12, v14, Lfow;->f:I

    .line 1396
    .line 1397
    iget v14, v14, Lfow;->h:I

    .line 1398
    .line 1399
    move-object/from16 v30, v13

    .line 1400
    .line 1401
    new-instance v13, Landroid/graphics/Rect;

    .line 1402
    .line 1403
    move-object/from16 v31, v10

    .line 1404
    .line 1405
    iget v10, v15, Lfpg;->c:F

    .line 1406
    .line 1407
    float-to-int v6, v10

    .line 1408
    move-object/from16 v32, v7

    .line 1409
    .line 1410
    iget v7, v15, Lfpg;->d:F

    .line 1411
    .line 1412
    move-object/from16 v33, v8

    .line 1413
    .line 1414
    float-to-int v8, v7

    .line 1415
    move-object/from16 v34, v9

    .line 1416
    .line 1417
    iget v9, v15, Lfpg;->e:F

    .line 1418
    .line 1419
    add-float/2addr v10, v9

    .line 1420
    iget v9, v15, Lfpg;->f:F

    .line 1421
    .line 1422
    add-float/2addr v7, v9

    .line 1423
    float-to-int v9, v10

    .line 1424
    float-to-int v7, v7

    .line 1425
    invoke-direct {v13, v6, v8, v9, v7}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 1426
    .line 1427
    .line 1428
    new-instance v6, Lfpo;

    .line 1429
    .line 1430
    move-object/from16 v20, v6

    .line 1431
    .line 1432
    move-object/from16 v21, v0

    .line 1433
    .line 1434
    move-object/from16 v22, v13

    .line 1435
    .line 1436
    move/from16 v23, v5

    .line 1437
    .line 1438
    move/from16 v24, v11

    .line 1439
    .line 1440
    move/from16 v25, v12

    .line 1441
    .line 1442
    move/from16 v26, v14

    .line 1443
    .line 1444
    invoke-direct/range {v20 .. v26}, Lfpo;-><init>(Ljava/lang/String;Landroid/graphics/Rect;IIII)V

    .line 1445
    .line 1446
    .line 1447
    invoke-virtual {v4, v6}, Llgl;->h(Ljava/lang/Object;)V

    .line 1448
    .line 1449
    .line 1450
    move-object/from16 v6, p0

    .line 1451
    .line 1452
    move-object/from16 v0, v18

    .line 1453
    .line 1454
    move-object/from16 v5, v27

    .line 1455
    .line 1456
    move-wide/from16 v11, v28

    .line 1457
    .line 1458
    move-object/from16 v13, v30

    .line 1459
    .line 1460
    move-object/from16 v10, v31

    .line 1461
    .line 1462
    move-object/from16 v7, v32

    .line 1463
    .line 1464
    move-object/from16 v8, v33

    .line 1465
    .line 1466
    move-object/from16 v9, v34

    .line 1467
    .line 1468
    const/4 v15, 0x0

    .line 1469
    goto :goto_b

    .line 1470
    :cond_2a
    move-object/from16 v18, v0

    .line 1471
    .line 1472
    move-object/from16 v32, v7

    .line 1473
    .line 1474
    move-object/from16 v33, v8

    .line 1475
    .line 1476
    move-object/from16 v34, v9

    .line 1477
    .line 1478
    move-object/from16 v31, v10

    .line 1479
    .line 1480
    move-wide/from16 v28, v11

    .line 1481
    .line 1482
    move-object/from16 v30, v13

    .line 1483
    .line 1484
    iget-object v0, v3, Lfnp;->e:Ljava/lang/String;

    .line 1485
    .line 1486
    invoke-virtual {v4}, Llgl;->g()Llgq;

    .line 1487
    .line 1488
    .line 1489
    move-result-object v3

    .line 1490
    new-instance v4, Lfpn;

    .line 1491
    .line 1492
    invoke-direct {v4, v0, v3}, Lfpn;-><init>(Ljava/lang/String;Llgq;)V

    .line 1493
    .line 1494
    .line 1495
    invoke-interface {v2, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1496
    .line 1497
    .line 1498
    move-object/from16 v6, p0

    .line 1499
    .line 1500
    move-object/from16 v0, v18

    .line 1501
    .line 1502
    const/4 v15, 0x0

    .line 1503
    goto/16 :goto_a

    .line 1504
    .line 1505
    :cond_2b
    move-object/from16 v32, v7

    .line 1506
    .line 1507
    move-object/from16 v33, v8

    .line 1508
    .line 1509
    move-object/from16 v34, v9

    .line 1510
    .line 1511
    move-object/from16 v31, v10

    .line 1512
    .line 1513
    move-wide/from16 v28, v11

    .line 1514
    .line 1515
    move-object/from16 v30, v13

    .line 1516
    .line 1517
    move-object v0, v2

    .line 1518
    :goto_c
    new-instance v9, Ljava/util/HashMap;

    .line 1519
    .line 1520
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 1521
    .line 1522
    .line 1523
    new-instance v10, Ljava/util/HashMap;

    .line 1524
    .line 1525
    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    .line 1526
    .line 1527
    .line 1528
    iget-object v2, v1, Lfnk;->a:Lfnq;

    .line 1529
    .line 1530
    iget-object v2, v2, Lfnq;->e:Lmoo;

    .line 1531
    .line 1532
    sget v3, Lfpr;->a:I

    .line 1533
    .line 1534
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1535
    .line 1536
    .line 1537
    move-result-object v2

    .line 1538
    :cond_2c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1539
    .line 1540
    .line 1541
    move-result v3

    .line 1542
    if-eqz v3, :cond_30

    .line 1543
    .line 1544
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1545
    .line 1546
    .line 1547
    move-result-object v3

    .line 1548
    check-cast v3, Lfnp;

    .line 1549
    .line 1550
    const/4 v4, 0x0

    .line 1551
    :goto_d
    iget-object v5, v3, Lfnp;->d:Lmoo;

    .line 1552
    .line 1553
    invoke-interface {v5}, Lmoo;->size()I

    .line 1554
    .line 1555
    .line 1556
    move-result v5

    .line 1557
    if-ge v4, v5, :cond_2c

    .line 1558
    .line 1559
    iget-object v5, v3, Lfnp;->d:Lmoo;

    .line 1560
    .line 1561
    invoke-interface {v5, v4}, Lmoo;->get(I)Ljava/lang/Object;

    .line 1562
    .line 1563
    .line 1564
    move-result-object v5

    .line 1565
    check-cast v5, Lfnt;

    .line 1566
    .line 1567
    iget v5, v5, Lfnt;->h:I

    .line 1568
    .line 1569
    invoke-static {v5}, Ldor;->ac(I)I

    .line 1570
    .line 1571
    .line 1572
    move-result v5

    .line 1573
    if-nez v5, :cond_2d

    .line 1574
    .line 1575
    const/4 v5, 0x1

    .line 1576
    :cond_2d
    const/4 v6, 0x4

    .line 1577
    if-eq v5, v6, :cond_2f

    .line 1578
    .line 1579
    const/4 v6, 0x5

    .line 1580
    if-ne v5, v6, :cond_2e

    .line 1581
    .line 1582
    goto :goto_e

    .line 1583
    :cond_2e
    add-int/lit8 v4, v4, 0x1

    .line 1584
    .line 1585
    goto :goto_d

    .line 1586
    :cond_2f
    :goto_e
    const/4 v11, 0x1

    .line 1587
    goto :goto_f

    .line 1588
    :cond_30
    const/4 v11, 0x0

    .line 1589
    :goto_f
    const/4 v12, 0x0

    .line 1590
    const/4 v13, 0x0

    .line 1591
    const/4 v14, 0x0

    .line 1592
    :goto_10
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1593
    .line 1594
    .line 1595
    move-result v2

    .line 1596
    if-ge v12, v2, :cond_50

    .line 1597
    .line 1598
    iget-object v2, v1, Lfnk;->a:Lfnq;

    .line 1599
    .line 1600
    iget-object v2, v2, Lfnq;->e:Lmoo;

    .line 1601
    .line 1602
    invoke-interface {v2, v12}, Lmoo;->get(I)Ljava/lang/Object;

    .line 1603
    .line 1604
    .line 1605
    move-result-object v2

    .line 1606
    move-object v15, v2

    .line 1607
    check-cast v15, Lfnp;

    .line 1608
    .line 1609
    if-eqz p4, :cond_3a

    .line 1610
    .line 1611
    if-eqz v11, :cond_39

    .line 1612
    .line 1613
    if-eqz p2, :cond_38

    .line 1614
    .line 1615
    iget-object v2, v15, Lfnp;->d:Lmoo;

    .line 1616
    .line 1617
    invoke-interface {v2}, Lmoo;->size()I

    .line 1618
    .line 1619
    .line 1620
    move-result v2

    .line 1621
    if-lez v2, :cond_38

    .line 1622
    .line 1623
    iget-object v2, v15, Lfnp;->d:Lmoo;

    .line 1624
    .line 1625
    const/4 v3, 0x0

    .line 1626
    invoke-interface {v2, v3}, Lmoo;->get(I)Ljava/lang/Object;

    .line 1627
    .line 1628
    .line 1629
    move-result-object v2

    .line 1630
    check-cast v2, Lfnt;

    .line 1631
    .line 1632
    iget v2, v2, Lfnt;->h:I

    .line 1633
    .line 1634
    invoke-static {v2}, Ldor;->ac(I)I

    .line 1635
    .line 1636
    .line 1637
    move-result v2

    .line 1638
    if-nez v2, :cond_31

    .line 1639
    .line 1640
    const/4 v2, 0x1

    .line 1641
    :cond_31
    invoke-static {v2}, Lfpr;->a(I)Z

    .line 1642
    .line 1643
    .line 1644
    move-result v2

    .line 1645
    if-eqz v2, :cond_38

    .line 1646
    .line 1647
    iget-object v2, v15, Lfnp;->c:Lmoo;

    .line 1648
    .line 1649
    invoke-interface {v2}, Lmoo;->size()I

    .line 1650
    .line 1651
    .line 1652
    move-result v2

    .line 1653
    const/4 v3, 0x1

    .line 1654
    if-ne v2, v3, :cond_38

    .line 1655
    .line 1656
    iget-object v2, v15, Lfnp;->c:Lmoo;

    .line 1657
    .line 1658
    const/4 v3, 0x0

    .line 1659
    invoke-interface {v2, v3}, Lmoo;->get(I)Ljava/lang/Object;

    .line 1660
    .line 1661
    .line 1662
    move-result-object v2

    .line 1663
    check-cast v2, Lfow;

    .line 1664
    .line 1665
    iget v2, v2, Lfow;->e:I

    .line 1666
    .line 1667
    invoke-static {v2}, Ldor;->B(I)I

    .line 1668
    .line 1669
    .line 1670
    move-result v2

    .line 1671
    if-nez v2, :cond_32

    .line 1672
    .line 1673
    goto/16 :goto_13

    .line 1674
    .line 1675
    :cond_32
    const/4 v4, 0x3

    .line 1676
    if-ne v2, v4, :cond_38

    .line 1677
    .line 1678
    iget-object v2, v15, Lfnp;->c:Lmoo;

    .line 1679
    .line 1680
    invoke-interface {v2, v3}, Lmoo;->get(I)Ljava/lang/Object;

    .line 1681
    .line 1682
    .line 1683
    move-result-object v2

    .line 1684
    check-cast v2, Lfow;

    .line 1685
    .line 1686
    iget-object v2, v2, Lfow;->d:Ljava/lang/String;

    .line 1687
    .line 1688
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 1689
    .line 1690
    .line 1691
    move-result v3

    .line 1692
    const v4, 0xb56c230

    .line 1693
    .line 1694
    .line 1695
    if-eq v3, v4, :cond_34

    .line 1696
    .line 1697
    const v4, 0x20bc94f0

    .line 1698
    .line 1699
    .line 1700
    if-eq v3, v4, :cond_33

    .line 1701
    .line 1702
    goto :goto_11

    .line 1703
    :cond_33
    const-string v3, "Image_Chip"

    .line 1704
    .line 1705
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1706
    .line 1707
    .line 1708
    move-result v2

    .line 1709
    if-eqz v2, :cond_35

    .line 1710
    .line 1711
    const/4 v2, 0x1

    .line 1712
    goto :goto_12

    .line 1713
    :cond_34
    const-string v3, "FullScreen_Chip"

    .line 1714
    .line 1715
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1716
    .line 1717
    .line 1718
    move-result v2

    .line 1719
    if-eqz v2, :cond_35

    .line 1720
    .line 1721
    const/4 v2, 0x0

    .line 1722
    goto :goto_12

    .line 1723
    :cond_35
    :goto_11
    move/from16 v2, v17

    .line 1724
    .line 1725
    :goto_12
    if-eqz v2, :cond_37

    .line 1726
    .line 1727
    const/4 v3, 0x1

    .line 1728
    if-eq v2, v3, :cond_36

    .line 1729
    .line 1730
    goto/16 :goto_24

    .line 1731
    .line 1732
    :cond_36
    move-object/from16 v22, v0

    .line 1733
    .line 1734
    move/from16 v24, v11

    .line 1735
    .line 1736
    move-object/from16 v6, v30

    .line 1737
    .line 1738
    move-object/from16 v23, v31

    .line 1739
    .line 1740
    move-object/from16 v11, v33

    .line 1741
    .line 1742
    move-object/from16 v14, v34

    .line 1743
    .line 1744
    move-object/from16 v49, v15

    .line 1745
    .line 1746
    move-object v15, v13

    .line 1747
    move-object/from16 v13, v32

    .line 1748
    .line 1749
    move-object/from16 v32, v49

    .line 1750
    .line 1751
    goto/16 :goto_26

    .line 1752
    .line 1753
    :cond_37
    move-object/from16 v22, v0

    .line 1754
    .line 1755
    move/from16 v24, v11

    .line 1756
    .line 1757
    move-object/from16 v6, v30

    .line 1758
    .line 1759
    move-object/from16 v23, v31

    .line 1760
    .line 1761
    move-object/from16 v13, v32

    .line 1762
    .line 1763
    move-object/from16 v11, v33

    .line 1764
    .line 1765
    move-object/from16 v32, v14

    .line 1766
    .line 1767
    move-object/from16 v14, v34

    .line 1768
    .line 1769
    goto/16 :goto_26

    .line 1770
    .line 1771
    :cond_38
    :goto_13
    const/16 v18, 0x1

    .line 1772
    .line 1773
    goto :goto_14

    .line 1774
    :cond_39
    const/16 v18, 0x0

    .line 1775
    .line 1776
    goto :goto_14

    .line 1777
    :cond_3a
    move/from16 v18, v11

    .line 1778
    .line 1779
    :goto_14
    invoke-interface {v0, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1780
    .line 1781
    .line 1782
    move-result-object v2

    .line 1783
    move-object v8, v2

    .line 1784
    check-cast v8, Lfpw;

    .line 1785
    .line 1786
    const/4 v7, 0x0

    .line 1787
    :goto_15
    iget-object v2, v15, Lfnp;->d:Lmoo;

    .line 1788
    .line 1789
    invoke-interface {v2}, Lmoo;->size()I

    .line 1790
    .line 1791
    .line 1792
    move-result v2

    .line 1793
    if-ge v7, v2, :cond_4f

    .line 1794
    .line 1795
    iget-object v2, v15, Lfnp;->d:Lmoo;

    .line 1796
    .line 1797
    invoke-interface {v2, v7}, Lmoo;->get(I)Ljava/lang/Object;

    .line 1798
    .line 1799
    .line 1800
    move-result-object v2

    .line 1801
    check-cast v2, Lfnt;

    .line 1802
    .line 1803
    iget v3, v2, Lfnt;->h:I

    .line 1804
    .line 1805
    invoke-static {v3}, Ldor;->ac(I)I

    .line 1806
    .line 1807
    .line 1808
    move-result v3

    .line 1809
    if-nez v3, :cond_3b

    .line 1810
    .line 1811
    const/16 v20, 0x1

    .line 1812
    .line 1813
    goto :goto_16

    .line 1814
    :cond_3b
    move/from16 v20, v3

    .line 1815
    .line 1816
    :goto_16
    iget-object v3, v2, Lfnt;->c:Lmof;

    .line 1817
    .line 1818
    invoke-static {v8, v3}, Lfpk;->b(Lfpw;Ljava/util/List;)Lfpy;

    .line 1819
    .line 1820
    .line 1821
    move-result-object v3

    .line 1822
    if-nez v3, :cond_3d

    .line 1823
    .line 1824
    if-eqz v18, :cond_3c

    .line 1825
    .line 1826
    sget-object v2, Lfun;->a:Llph;

    .line 1827
    .line 1828
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 1829
    .line 1830
    .line 1831
    move-result-object v2

    .line 1832
    const/16 v3, 0xf8

    .line 1833
    .line 1834
    move-object/from16 v5, v32

    .line 1835
    .line 1836
    move-object/from16 v4, v33

    .line 1837
    .line 1838
    move-object/from16 v6, v34

    .line 1839
    .line 1840
    invoke-interface {v2, v5, v4, v3, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1841
    .line 1842
    .line 1843
    move-result-object v2

    .line 1844
    check-cast v2, Llpe;

    .line 1845
    .line 1846
    const-string v3, " --- Chips - no screen text span!"

    .line 1847
    .line 1848
    invoke-interface {v2, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 1849
    .line 1850
    .line 1851
    move-object/from16 v22, v0

    .line 1852
    .line 1853
    move v0, v7

    .line 1854
    move-object v1, v8

    .line 1855
    move/from16 v24, v11

    .line 1856
    .line 1857
    move-object/from16 v21, v13

    .line 1858
    .line 1859
    move-object/from16 v32, v14

    .line 1860
    .line 1861
    move-object/from16 v27, v15

    .line 1862
    .line 1863
    move-object/from16 v23, v31

    .line 1864
    .line 1865
    move-object v11, v4

    .line 1866
    move-object v13, v5

    .line 1867
    move-object v14, v6

    .line 1868
    move-object/from16 v6, v30

    .line 1869
    .line 1870
    goto/16 :goto_23

    .line 1871
    .line 1872
    :cond_3c
    move-object/from16 v22, v0

    .line 1873
    .line 1874
    move v0, v7

    .line 1875
    move-object v1, v8

    .line 1876
    move/from16 v24, v11

    .line 1877
    .line 1878
    move-object/from16 v21, v13

    .line 1879
    .line 1880
    move-object/from16 v27, v15

    .line 1881
    .line 1882
    move-object/from16 v6, v30

    .line 1883
    .line 1884
    move-object/from16 v23, v31

    .line 1885
    .line 1886
    move-object/from16 v13, v32

    .line 1887
    .line 1888
    move-object/from16 v11, v33

    .line 1889
    .line 1890
    move-object/from16 v32, v14

    .line 1891
    .line 1892
    :goto_17
    move-object/from16 v14, v34

    .line 1893
    .line 1894
    goto/16 :goto_23

    .line 1895
    .line 1896
    :cond_3d
    move-object/from16 v27, v15

    .line 1897
    .line 1898
    move-object/from16 v5, v32

    .line 1899
    .line 1900
    move-object/from16 v4, v33

    .line 1901
    .line 1902
    move-object/from16 v6, v34

    .line 1903
    .line 1904
    move-object/from16 v15, p0

    .line 1905
    .line 1906
    iget-object v1, v15, Lfun;->k:Lful;

    .line 1907
    .line 1908
    if-eqz v1, :cond_3f

    .line 1909
    .line 1910
    move-object/from16 v33, v4

    .line 1911
    .line 1912
    iget-object v4, v1, Lful;->a:Ljava/lang/String;

    .line 1913
    .line 1914
    move-object/from16 v32, v14

    .line 1915
    .line 1916
    move-object/from16 v14, v31

    .line 1917
    .line 1918
    invoke-virtual {v4, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1919
    .line 1920
    .line 1921
    move-result v4

    .line 1922
    if-eqz v4, :cond_3e

    .line 1923
    .line 1924
    iget-object v4, v1, Lful;->b:Lfpy;

    .line 1925
    .line 1926
    move-object/from16 v31, v5

    .line 1927
    .line 1928
    iget v5, v3, Lfpy;->b:I

    .line 1929
    .line 1930
    move-object/from16 v34, v6

    .line 1931
    .line 1932
    iget v6, v4, Lfpy;->b:I

    .line 1933
    .line 1934
    if-ne v6, v5, :cond_40

    .line 1935
    .line 1936
    iget v4, v4, Lfpy;->c:I

    .line 1937
    .line 1938
    iget v5, v3, Lfpy;->c:I

    .line 1939
    .line 1940
    if-ne v4, v5, :cond_40

    .line 1941
    .line 1942
    iget-object v1, v1, Lful;->c:Lfpy;

    .line 1943
    .line 1944
    move-object/from16 v23, v1

    .line 1945
    .line 1946
    goto :goto_19

    .line 1947
    :cond_3e
    move-object/from16 v31, v5

    .line 1948
    .line 1949
    move-object/from16 v34, v6

    .line 1950
    .line 1951
    goto :goto_18

    .line 1952
    :cond_3f
    move-object/from16 v33, v4

    .line 1953
    .line 1954
    move-object/from16 v34, v6

    .line 1955
    .line 1956
    move-object/from16 v32, v14

    .line 1957
    .line 1958
    move-object/from16 v14, v31

    .line 1959
    .line 1960
    move-object/from16 v31, v5

    .line 1961
    .line 1962
    :cond_40
    :goto_18
    move-object/from16 v23, v3

    .line 1963
    .line 1964
    :goto_19
    if-eqz v18, :cond_42

    .line 1965
    .line 1966
    invoke-static/range {v20 .. v20}, Lfpr;->a(I)Z

    .line 1967
    .line 1968
    .line 1969
    move-result v1

    .line 1970
    if-eqz v1, :cond_41

    .line 1971
    .line 1972
    const/4 v1, 0x1

    .line 1973
    goto :goto_1a

    .line 1974
    :cond_41
    const/4 v1, 0x0

    .line 1975
    :goto_1a
    const/16 v48, 0x1

    .line 1976
    .line 1977
    goto :goto_1b

    .line 1978
    :cond_42
    const/4 v1, 0x0

    .line 1979
    const/16 v48, 0x0

    .line 1980
    .line 1981
    :goto_1b
    iget-object v4, v15, Lfun;->e:Lfus;

    .line 1982
    .line 1983
    invoke-virtual {v8}, Lfpw;->b()Ljava/lang/String;

    .line 1984
    .line 1985
    .line 1986
    move-result-object v22

    .line 1987
    invoke-virtual/range {p1 .. p1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 1988
    .line 1989
    .line 1990
    move-result-object v26

    .line 1991
    move-object/from16 v21, v4

    .line 1992
    .line 1993
    move-object/from16 v24, v3

    .line 1994
    .line 1995
    move/from16 v25, v1

    .line 1996
    .line 1997
    invoke-interface/range {v21 .. v26}, Lfus;->c(Ljava/lang/String;Lfpy;Lfpy;ZLjava/lang/String;)Lfpx;

    .line 1998
    .line 1999
    .line 2000
    move-result-object v3

    .line 2001
    if-eqz v1, :cond_4b

    .line 2002
    .line 2003
    iget-object v1, v3, Lfpx;->e:Llgq;

    .line 2004
    .line 2005
    sget-object v4, Lfpu;->a:Llhz;

    .line 2006
    .line 2007
    invoke-virtual {v1}, Llgq;->isEmpty()Z

    .line 2008
    .line 2009
    .line 2010
    move-result v4

    .line 2011
    if-eqz v4, :cond_43

    .line 2012
    .line 2013
    goto :goto_1c

    .line 2014
    :cond_43
    const/4 v4, 0x0

    .line 2015
    invoke-virtual {v1, v4}, Llgq;->get(I)Ljava/lang/Object;

    .line 2016
    .line 2017
    .line 2018
    move-result-object v1

    .line 2019
    check-cast v1, Lfpt;

    .line 2020
    .line 2021
    iget-object v1, v1, Lfpt;->a:Ljava/lang/String;

    .line 2022
    .line 2023
    sget-object v4, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 2024
    .line 2025
    sget-object v5, Lfpu;->b:Llhz;

    .line 2026
    .line 2027
    invoke-virtual {v1, v4}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 2028
    .line 2029
    .line 2030
    move-result-object v1

    .line 2031
    invoke-virtual {v5, v1}, Llhz;->contains(Ljava/lang/Object;)Z

    .line 2032
    .line 2033
    .line 2034
    move-result v1

    .line 2035
    if-nez v1, :cond_45

    .line 2036
    .line 2037
    :goto_1c
    iget-object v1, v3, Lfpx;->f:Lmfa;

    .line 2038
    .line 2039
    sget-object v4, Lfpu;->a:Llhz;

    .line 2040
    .line 2041
    invoke-virtual {v4, v1}, Llhz;->contains(Ljava/lang/Object;)Z

    .line 2042
    .line 2043
    .line 2044
    move-result v1

    .line 2045
    if-eqz v1, :cond_44

    .line 2046
    .line 2047
    goto :goto_1e

    .line 2048
    :cond_44
    :goto_1d
    move-object/from16 v22, v0

    .line 2049
    .line 2050
    move-object/from16 v21, v13

    .line 2051
    .line 2052
    move-object/from16 v23, v14

    .line 2053
    .line 2054
    const/4 v3, 0x0

    .line 2055
    goto/16 :goto_21

    .line 2056
    .line 2057
    :cond_45
    :goto_1e
    iget-object v1, v3, Lfpx;->e:Llgq;

    .line 2058
    .line 2059
    invoke-virtual {v1}, Llgq;->isEmpty()Z

    .line 2060
    .line 2061
    .line 2062
    move-result v4

    .line 2063
    if-eqz v4, :cond_46

    .line 2064
    .line 2065
    goto :goto_1d

    .line 2066
    :cond_46
    const/4 v4, 0x0

    .line 2067
    invoke-virtual {v1, v4}, Llgq;->get(I)Ljava/lang/Object;

    .line 2068
    .line 2069
    .line 2070
    move-result-object v1

    .line 2071
    check-cast v1, Lfpt;

    .line 2072
    .line 2073
    iget-object v1, v1, Lfpt;->b:Llgq;

    .line 2074
    .line 2075
    move-object v4, v1

    .line 2076
    check-cast v4, Llmc;

    .line 2077
    .line 2078
    iget v4, v4, Llmc;->c:I

    .line 2079
    .line 2080
    const/4 v5, 0x0

    .line 2081
    :goto_1f
    if-ge v5, v4, :cond_44

    .line 2082
    .line 2083
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2084
    .line 2085
    .line 2086
    move-result-object v6

    .line 2087
    check-cast v6, Lfps;

    .line 2088
    .line 2089
    iget-object v6, v6, Lfps;->c:Lj$/util/Optional;

    .line 2090
    .line 2091
    invoke-virtual {v6}, Lj$/util/Optional;->isPresent()Z

    .line 2092
    .line 2093
    .line 2094
    move-result v6

    .line 2095
    add-int/lit8 v5, v5, 0x1

    .line 2096
    .line 2097
    if-eqz v6, :cond_4a

    .line 2098
    .line 2099
    iget-object v1, v3, Lfpx;->e:Llgq;

    .line 2100
    .line 2101
    invoke-virtual {v1}, Llgq;->isEmpty()Z

    .line 2102
    .line 2103
    .line 2104
    move-result v1

    .line 2105
    if-eqz v1, :cond_47

    .line 2106
    .line 2107
    move-object/from16 v22, v0

    .line 2108
    .line 2109
    move-object/from16 v21, v13

    .line 2110
    .line 2111
    move-object/from16 v23, v14

    .line 2112
    .line 2113
    goto :goto_21

    .line 2114
    :cond_47
    iget-object v1, v3, Lfpx;->c:Ljava/lang/String;

    .line 2115
    .line 2116
    iget-object v4, v3, Lfpx;->k:Ljava/lang/String;

    .line 2117
    .line 2118
    if-eqz v4, :cond_48

    .line 2119
    .line 2120
    const-string v5, "Translate_DISABLED"

    .line 2121
    .line 2122
    invoke-static {v5, v4}, Lknj;->u(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 2123
    .line 2124
    .line 2125
    move-result v4

    .line 2126
    if-eqz v4, :cond_48

    .line 2127
    .line 2128
    move-object/from16 v37, v5

    .line 2129
    .line 2130
    goto :goto_20

    .line 2131
    :cond_48
    move-object/from16 v37, v1

    .line 2132
    .line 2133
    :goto_20
    invoke-static/range {v37 .. v37}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2134
    .line 2135
    .line 2136
    move-result v1

    .line 2137
    if-eqz v1, :cond_49

    .line 2138
    .line 2139
    goto :goto_1d

    .line 2140
    :cond_49
    iget-object v1, v3, Lfpx;->a:Ljava/lang/String;

    .line 2141
    .line 2142
    iget-object v4, v3, Lfpx;->b:Lfpy;

    .line 2143
    .line 2144
    iget v5, v3, Lfpx;->d:I

    .line 2145
    .line 2146
    iget-object v6, v3, Lfpx;->e:Llgq;

    .line 2147
    .line 2148
    move-object/from16 v23, v14

    .line 2149
    .line 2150
    iget v14, v3, Lfpx;->l:I

    .line 2151
    .line 2152
    iget-object v15, v3, Lfpx;->f:Lmfa;

    .line 2153
    .line 2154
    move-object/from16 v21, v13

    .line 2155
    .line 2156
    iget v13, v3, Lfpx;->h:I

    .line 2157
    .line 2158
    move-object/from16 v22, v0

    .line 2159
    .line 2160
    iget-object v0, v3, Lfpx;->j:Ljava/lang/String;

    .line 2161
    .line 2162
    iget-object v3, v3, Lfpx;->k:Ljava/lang/String;

    .line 2163
    .line 2164
    move-object/from16 v35, v1

    .line 2165
    .line 2166
    move-object/from16 v36, v4

    .line 2167
    .line 2168
    move/from16 v38, v5

    .line 2169
    .line 2170
    move-object/from16 v39, v6

    .line 2171
    .line 2172
    move/from16 v40, v14

    .line 2173
    .line 2174
    move-object/from16 v41, v15

    .line 2175
    .line 2176
    move/from16 v42, v13

    .line 2177
    .line 2178
    move-object/from16 v43, v0

    .line 2179
    .line 2180
    move-object/from16 v44, v3

    .line 2181
    .line 2182
    invoke-static/range {v35 .. v44}, Lfpx;->a(Ljava/lang/String;Lfpy;Ljava/lang/String;ILlgq;ILmfa;ILjava/lang/String;Ljava/lang/String;)Lfpx;

    .line 2183
    .line 2184
    .line 2185
    move-result-object v0

    .line 2186
    move-object v3, v0

    .line 2187
    goto :goto_21

    .line 2188
    :cond_4a
    move-object/from16 v15, p0

    .line 2189
    .line 2190
    goto :goto_1f

    .line 2191
    :goto_21
    if-eqz v3, :cond_4d

    .line 2192
    .line 2193
    invoke-virtual/range {p1 .. p1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 2194
    .line 2195
    .line 2196
    move-result-object v0

    .line 2197
    iget-object v1, v3, Lfpx;->j:Ljava/lang/String;

    .line 2198
    .line 2199
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2200
    .line 2201
    .line 2202
    move-result v0

    .line 2203
    if-nez v0, :cond_4d

    .line 2204
    .line 2205
    goto :goto_22

    .line 2206
    :cond_4b
    move-object/from16 v22, v0

    .line 2207
    .line 2208
    move-object/from16 v21, v13

    .line 2209
    .line 2210
    move-object/from16 v23, v14

    .line 2211
    .line 2212
    :goto_22
    iget-object v0, v2, Lfnt;->d:Ljava/lang/String;

    .line 2213
    .line 2214
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 2215
    .line 2216
    .line 2217
    move-result v1

    .line 2218
    if-eqz v1, :cond_4c

    .line 2219
    .line 2220
    invoke-static/range {v16 .. v16}, Ldor;->ab(Ljava/lang/String;)Ljava/lang/String;

    .line 2221
    .line 2222
    .line 2223
    move-result-object v0

    .line 2224
    :cond_4c
    iget-object v1, v3, Lfpx;->b:Lfpy;

    .line 2225
    .line 2226
    invoke-static {v8, v1}, Lfpk;->c(Lfpw;Lfpy;)Ljava/util/List;

    .line 2227
    .line 2228
    .line 2229
    move-result-object v1

    .line 2230
    iget-object v2, v2, Lfnt;->c:Lmof;

    .line 2231
    .line 2232
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 2233
    .line 2234
    .line 2235
    move-result v1

    .line 2236
    if-eqz v1, :cond_4d

    .line 2237
    .line 2238
    iget-object v1, v3, Lfpx;->a:Ljava/lang/String;

    .line 2239
    .line 2240
    iget-object v2, v3, Lfpx;->b:Lfpy;

    .line 2241
    .line 2242
    iget-object v4, v3, Lfpx;->c:Ljava/lang/String;

    .line 2243
    .line 2244
    iget-object v5, v3, Lfpx;->e:Llgq;

    .line 2245
    .line 2246
    iget v6, v3, Lfpx;->l:I

    .line 2247
    .line 2248
    iget-object v13, v3, Lfpx;->f:Lmfa;

    .line 2249
    .line 2250
    iget-boolean v14, v3, Lfpx;->g:Z

    .line 2251
    .line 2252
    iget v15, v3, Lfpx;->h:I

    .line 2253
    .line 2254
    move/from16 v24, v11

    .line 2255
    .line 2256
    iget v11, v3, Lfpx;->i:I

    .line 2257
    .line 2258
    move-object/from16 v25, v0

    .line 2259
    .line 2260
    iget-object v0, v3, Lfpx;->j:Ljava/lang/String;

    .line 2261
    .line 2262
    iget-object v3, v3, Lfpx;->k:Ljava/lang/String;

    .line 2263
    .line 2264
    new-instance v26, Lfpp;

    .line 2265
    .line 2266
    move-object/from16 v35, v26

    .line 2267
    .line 2268
    move-object/from16 v36, v1

    .line 2269
    .line 2270
    move-object/from16 v37, v2

    .line 2271
    .line 2272
    move-object/from16 v38, v4

    .line 2273
    .line 2274
    move/from16 v39, v7

    .line 2275
    .line 2276
    move-object/from16 v40, v5

    .line 2277
    .line 2278
    move/from16 v41, v6

    .line 2279
    .line 2280
    move-object/from16 v42, v13

    .line 2281
    .line 2282
    move/from16 v43, v14

    .line 2283
    .line 2284
    move/from16 v44, v15

    .line 2285
    .line 2286
    move/from16 v45, v11

    .line 2287
    .line 2288
    move-object/from16 v46, v0

    .line 2289
    .line 2290
    move-object/from16 v47, v3

    .line 2291
    .line 2292
    invoke-direct/range {v35 .. v47}, Lfpp;-><init>(Ljava/lang/String;Lfpy;Ljava/lang/String;ILlgq;ILmfa;ZIILjava/lang/String;Ljava/lang/String;)V

    .line 2293
    .line 2294
    .line 2295
    move-object v2, v8

    .line 2296
    move-object/from16 v3, v26

    .line 2297
    .line 2298
    move-object/from16 v11, v33

    .line 2299
    .line 2300
    move v4, v12

    .line 2301
    move-object/from16 v13, v31

    .line 2302
    .line 2303
    move-object v5, v9

    .line 2304
    move-object/from16 v14, v34

    .line 2305
    .line 2306
    move-object v6, v10

    .line 2307
    move v0, v7

    .line 2308
    move/from16 v7, v20

    .line 2309
    .line 2310
    move-object v1, v8

    .line 2311
    move-object/from16 v8, v25

    .line 2312
    .line 2313
    invoke-static/range {v2 .. v8}, Lfpk;->d(Lfpw;Lfpx;ILjava/util/Map;Ljava/util/Map;ILjava/lang/String;)Lfoz;

    .line 2314
    .line 2315
    .line 2316
    move-result-object v2

    .line 2317
    move-object/from16 v6, v30

    .line 2318
    .line 2319
    invoke-virtual {v6, v2}, Lmns;->E(Lfoz;)V

    .line 2320
    .line 2321
    .line 2322
    iget-object v2, v6, Lmns;->b:Lmnz;

    .line 2323
    .line 2324
    check-cast v2, Lfoy;

    .line 2325
    .line 2326
    iget-object v2, v2, Lfoy;->e:Lmoo;

    .line 2327
    .line 2328
    invoke-interface {v2}, Lmoo;->size()I

    .line 2329
    .line 2330
    .line 2331
    move-result v2

    .line 2332
    if-lez v2, :cond_4e

    .line 2333
    .line 2334
    if-eqz v48, :cond_4e

    .line 2335
    .line 2336
    goto :goto_25

    .line 2337
    :cond_4d
    move v0, v7

    .line 2338
    move-object v1, v8

    .line 2339
    move/from16 v24, v11

    .line 2340
    .line 2341
    move-object/from16 v6, v30

    .line 2342
    .line 2343
    move-object/from16 v13, v31

    .line 2344
    .line 2345
    move-object/from16 v11, v33

    .line 2346
    .line 2347
    goto/16 :goto_17

    .line 2348
    .line 2349
    :cond_4e
    :goto_23
    add-int/lit8 v7, v0, 0x1

    .line 2350
    .line 2351
    move-object v8, v1

    .line 2352
    move-object/from16 v30, v6

    .line 2353
    .line 2354
    move-object/from16 v33, v11

    .line 2355
    .line 2356
    move-object/from16 v34, v14

    .line 2357
    .line 2358
    move-object/from16 v0, v22

    .line 2359
    .line 2360
    move-object/from16 v31, v23

    .line 2361
    .line 2362
    move/from16 v11, v24

    .line 2363
    .line 2364
    move-object/from16 v15, v27

    .line 2365
    .line 2366
    move-object/from16 v14, v32

    .line 2367
    .line 2368
    move-object/from16 v1, p3

    .line 2369
    .line 2370
    move-object/from16 v32, v13

    .line 2371
    .line 2372
    move-object/from16 v13, v21

    .line 2373
    .line 2374
    goto/16 :goto_15

    .line 2375
    .line 2376
    :cond_4f
    :goto_24
    move-object/from16 v22, v0

    .line 2377
    .line 2378
    move/from16 v24, v11

    .line 2379
    .line 2380
    move-object/from16 v21, v13

    .line 2381
    .line 2382
    move-object/from16 v6, v30

    .line 2383
    .line 2384
    move-object/from16 v23, v31

    .line 2385
    .line 2386
    move-object/from16 v13, v32

    .line 2387
    .line 2388
    move-object/from16 v11, v33

    .line 2389
    .line 2390
    move-object/from16 v32, v14

    .line 2391
    .line 2392
    move-object/from16 v14, v34

    .line 2393
    .line 2394
    :goto_25
    move-object/from16 v15, v21

    .line 2395
    .line 2396
    :goto_26
    add-int/lit8 v12, v12, 0x1

    .line 2397
    .line 2398
    move-object/from16 v1, p3

    .line 2399
    .line 2400
    move-object/from16 v30, v6

    .line 2401
    .line 2402
    move-object/from16 v33, v11

    .line 2403
    .line 2404
    move-object/from16 v34, v14

    .line 2405
    .line 2406
    move-object/from16 v0, v22

    .line 2407
    .line 2408
    move-object/from16 v31, v23

    .line 2409
    .line 2410
    move/from16 v11, v24

    .line 2411
    .line 2412
    move-object/from16 v14, v32

    .line 2413
    .line 2414
    move-object/from16 v32, v13

    .line 2415
    .line 2416
    move-object v13, v15

    .line 2417
    goto/16 :goto_10

    .line 2418
    .line 2419
    :cond_50
    move-object/from16 v22, v0

    .line 2420
    .line 2421
    move/from16 v24, v11

    .line 2422
    .line 2423
    move-object/from16 v21, v13

    .line 2424
    .line 2425
    move-object/from16 v6, v30

    .line 2426
    .line 2427
    move-object/from16 v23, v31

    .line 2428
    .line 2429
    move-object/from16 v13, v32

    .line 2430
    .line 2431
    move-object/from16 v11, v33

    .line 2432
    .line 2433
    move-object/from16 v32, v14

    .line 2434
    .line 2435
    move-object/from16 v14, v34

    .line 2436
    .line 2437
    if-eqz v24, :cond_5f

    .line 2438
    .line 2439
    invoke-interface/range {v22 .. v22}, Ljava/util/List;->isEmpty()Z

    .line 2440
    .line 2441
    .line 2442
    move-result v0

    .line 2443
    if-eqz v0, :cond_51

    .line 2444
    .line 2445
    const/4 v0, 0x0

    .line 2446
    goto :goto_27

    .line 2447
    :cond_51
    move-object/from16 v0, v22

    .line 2448
    .line 2449
    const/4 v1, 0x0

    .line 2450
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2451
    .line 2452
    .line 2453
    move-result-object v0

    .line 2454
    check-cast v0, Lfpw;

    .line 2455
    .line 2456
    invoke-virtual {v0}, Lfpw;->b()Ljava/lang/String;

    .line 2457
    .line 2458
    .line 2459
    move-result-object v0

    .line 2460
    :goto_27
    new-instance v7, Ljava/util/ArrayList;

    .line 2461
    .line 2462
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 2463
    .line 2464
    .line 2465
    iget-object v1, v6, Lmns;->b:Lmnz;

    .line 2466
    .line 2467
    check-cast v1, Lfoy;

    .line 2468
    .line 2469
    iget-object v1, v1, Lfoy;->e:Lmoo;

    .line 2470
    .line 2471
    invoke-static {v1}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 2472
    .line 2473
    .line 2474
    move-result-object v1

    .line 2475
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2476
    .line 2477
    .line 2478
    move-result-object v1

    .line 2479
    :cond_52
    :goto_28
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 2480
    .line 2481
    .line 2482
    move-result v2

    .line 2483
    if-eqz v2, :cond_55

    .line 2484
    .line 2485
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2486
    .line 2487
    .line 2488
    move-result-object v2

    .line 2489
    check-cast v2, Lfoz;

    .line 2490
    .line 2491
    iget-object v3, v2, Lfoz;->c:Ljava/lang/String;

    .line 2492
    .line 2493
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    .line 2494
    .line 2495
    .line 2496
    move-result v3

    .line 2497
    if-nez v3, :cond_52

    .line 2498
    .line 2499
    invoke-virtual {v2}, Lmnz;->toBuilder()Lmns;

    .line 2500
    .line 2501
    .line 2502
    move-result-object v3

    .line 2503
    iget-object v4, v3, Lmns;->b:Lmnz;

    .line 2504
    .line 2505
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 2506
    .line 2507
    .line 2508
    move-result v4

    .line 2509
    if-nez v4, :cond_53

    .line 2510
    .line 2511
    invoke-virtual {v3}, Lmns;->o()V

    .line 2512
    .line 2513
    .line 2514
    :cond_53
    iget-object v4, v3, Lmns;->b:Lmnz;

    .line 2515
    .line 2516
    check-cast v4, Lfoz;

    .line 2517
    .line 2518
    const/4 v5, 0x3

    .line 2519
    iput v5, v4, Lfoz;->s:I

    .line 2520
    .line 2521
    iget v5, v4, Lfoz;->b:I

    .line 2522
    .line 2523
    or-int/lit16 v5, v5, 0x4000

    .line 2524
    .line 2525
    iput v5, v4, Lfoz;->b:I

    .line 2526
    .line 2527
    iget-object v2, v2, Lfoz;->d:Lmoo;

    .line 2528
    .line 2529
    const/4 v4, 0x0

    .line 2530
    invoke-interface {v2, v4}, Lmoo;->get(I)Ljava/lang/Object;

    .line 2531
    .line 2532
    .line 2533
    move-result-object v2

    .line 2534
    check-cast v2, Lfov;

    .line 2535
    .line 2536
    iget-object v4, v3, Lmns;->b:Lmnz;

    .line 2537
    .line 2538
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 2539
    .line 2540
    .line 2541
    move-result v4

    .line 2542
    if-nez v4, :cond_54

    .line 2543
    .line 2544
    invoke-virtual {v3}, Lmns;->o()V

    .line 2545
    .line 2546
    .line 2547
    :cond_54
    iget-object v4, v3, Lmns;->b:Lmnz;

    .line 2548
    .line 2549
    check-cast v4, Lfoz;

    .line 2550
    .line 2551
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2552
    .line 2553
    .line 2554
    invoke-virtual {v4}, Lfoz;->a()V

    .line 2555
    .line 2556
    .line 2557
    iget-object v4, v4, Lfoz;->d:Lmoo;

    .line 2558
    .line 2559
    const/4 v5, 0x0

    .line 2560
    invoke-interface {v4, v5, v2}, Lmoo;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 2561
    .line 2562
    .line 2563
    invoke-virtual {v3}, Lmns;->j()Lmnz;

    .line 2564
    .line 2565
    .line 2566
    move-result-object v2

    .line 2567
    check-cast v2, Lfoz;

    .line 2568
    .line 2569
    invoke-interface {v7, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 2570
    .line 2571
    .line 2572
    goto :goto_28

    .line 2573
    :cond_55
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 2574
    .line 2575
    .line 2576
    move-result v1

    .line 2577
    const-string v8, "postProcessChipsEntities"

    .line 2578
    .line 2579
    if-eqz v1, :cond_5a

    .line 2580
    .line 2581
    invoke-virtual/range {p1 .. p1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 2582
    .line 2583
    .line 2584
    move-result-object v1

    .line 2585
    const-string v2, "com.google.android.googlequicksearchbox"

    .line 2586
    .line 2587
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2588
    .line 2589
    .line 2590
    move-result v1

    .line 2591
    if-nez v1, :cond_5a

    .line 2592
    .line 2593
    if-eqz v21, :cond_58

    .line 2594
    .line 2595
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2596
    .line 2597
    .line 2598
    move-result v1

    .line 2599
    if-nez v1, :cond_58

    .line 2600
    .line 2601
    move-object/from16 v12, p0

    .line 2602
    .line 2603
    iget-object v1, v12, Lfun;->e:Lfus;

    .line 2604
    .line 2605
    invoke-interface {v1, v0}, Lfus;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 2606
    .line 2607
    .line 2608
    move-result-object v0

    .line 2609
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2610
    .line 2611
    .line 2612
    move-result v1

    .line 2613
    if-nez v1, :cond_59

    .line 2614
    .line 2615
    iget-object v1, v12, Lfun;->h:Lefw;

    .line 2616
    .line 2617
    if-eqz v1, :cond_57

    .line 2618
    .line 2619
    invoke-interface {v1}, Lefw;->b()Lefu;

    .line 2620
    .line 2621
    .line 2622
    move-result-object v2

    .line 2623
    if-eqz v2, :cond_57

    .line 2624
    .line 2625
    invoke-interface {v1}, Lefw;->b()Lefu;

    .line 2626
    .line 2627
    .line 2628
    move-result-object v1

    .line 2629
    iget-object v1, v1, Lefu;->a:Ljava/lang/String;

    .line 2630
    .line 2631
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2632
    .line 2633
    .line 2634
    move-result v1

    .line 2635
    if-eqz v1, :cond_56

    .line 2636
    .line 2637
    goto :goto_29

    .line 2638
    :cond_56
    iget-object v1, v12, Lfun;->h:Lefw;

    .line 2639
    .line 2640
    invoke-interface {v1}, Lefw;->b()Lefu;

    .line 2641
    .line 2642
    .line 2643
    move-result-object v1

    .line 2644
    iget-object v1, v1, Lefu;->a:Ljava/lang/String;

    .line 2645
    .line 2646
    invoke-static {v1}, Lefx;->a(Ljava/lang/String;)Ljava/util/Locale;

    .line 2647
    .line 2648
    .line 2649
    move-result-object v1

    .line 2650
    goto :goto_2a

    .line 2651
    :cond_57
    :goto_29
    sget-object v1, Lfun;->c:Ljava/util/Locale;

    .line 2652
    .line 2653
    :goto_2a
    invoke-static {v0}, Lefx;->a(Ljava/lang/String;)Ljava/util/Locale;

    .line 2654
    .line 2655
    .line 2656
    move-result-object v2

    .line 2657
    invoke-virtual {v2, v1}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 2658
    .line 2659
    .line 2660
    move-result v2

    .line 2661
    if-nez v2, :cond_59

    .line 2662
    .line 2663
    move-object/from16 v15, v21

    .line 2664
    .line 2665
    iget-object v2, v15, Lfnp;->c:Lmoo;

    .line 2666
    .line 2667
    const/4 v3, 0x0

    .line 2668
    invoke-interface {v2, v3}, Lmoo;->get(I)Ljava/lang/Object;

    .line 2669
    .line 2670
    .line 2671
    move-result-object v2

    .line 2672
    move-object v4, v2

    .line 2673
    check-cast v4, Lfow;

    .line 2674
    .line 2675
    sget-object v2, Lfun;->a:Llph;

    .line 2676
    .line 2677
    invoke-virtual {v2}, Llpf;->m()Lloq;

    .line 2678
    .line 2679
    .line 2680
    move-result-object v2

    .line 2681
    const/16 v3, 0x1e1

    .line 2682
    .line 2683
    invoke-interface {v2, v13, v8, v3, v14}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 2684
    .line 2685
    .line 2686
    move-result-object v2

    .line 2687
    check-cast v2, Llpe;

    .line 2688
    .line 2689
    const-string v3, "Chip --- Added Translate Chip for language : %s / %s"

    .line 2690
    .line 2691
    invoke-interface {v2, v3, v0, v1}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2692
    .line 2693
    .line 2694
    iget v3, v4, Lfow;->h:I

    .line 2695
    .line 2696
    sget-object v5, Lgcs;->c:Lgcs;

    .line 2697
    .line 2698
    move-object/from16 v0, p0

    .line 2699
    .line 2700
    move-object v1, v9

    .line 2701
    move-object v2, v10

    .line 2702
    invoke-direct/range {v0 .. v5}, Lfun;->c(Ljava/util/Map;Ljava/util/Map;ILfow;Lgcs;)Lfoz;

    .line 2703
    .line 2704
    .line 2705
    move-result-object v0

    .line 2706
    invoke-interface {v7, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 2707
    .line 2708
    .line 2709
    goto :goto_2b

    .line 2710
    :cond_58
    move-object/from16 v12, p0

    .line 2711
    .line 2712
    :cond_59
    :goto_2b
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 2713
    .line 2714
    .line 2715
    move-result v0

    .line 2716
    if-eqz v0, :cond_5b

    .line 2717
    .line 2718
    if-eqz v32, :cond_5b

    .line 2719
    .line 2720
    sget-object v0, Lfun;->a:Llph;

    .line 2721
    .line 2722
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 2723
    .line 2724
    .line 2725
    move-result-object v0

    .line 2726
    const/16 v1, 0x1f1

    .line 2727
    .line 2728
    invoke-interface {v0, v13, v8, v1, v14}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 2729
    .line 2730
    .line 2731
    move-result-object v0

    .line 2732
    check-cast v0, Llpe;

    .line 2733
    .line 2734
    const-string v1, "Adding lens chip"

    .line 2735
    .line 2736
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 2737
    .line 2738
    .line 2739
    move-object/from16 v0, v32

    .line 2740
    .line 2741
    iget-object v0, v0, Lfnp;->c:Lmoo;

    .line 2742
    .line 2743
    const/4 v1, 0x0

    .line 2744
    invoke-interface {v0, v1}, Lmoo;->get(I)Ljava/lang/Object;

    .line 2745
    .line 2746
    .line 2747
    move-result-object v0

    .line 2748
    move-object v4, v0

    .line 2749
    check-cast v4, Lfow;

    .line 2750
    .line 2751
    iget v3, v4, Lfow;->h:I

    .line 2752
    .line 2753
    sget-object v5, Lgcs;->b:Lgcs;

    .line 2754
    .line 2755
    move-object/from16 v0, p0

    .line 2756
    .line 2757
    move-object v1, v9

    .line 2758
    move-object v2, v10

    .line 2759
    invoke-direct/range {v0 .. v5}, Lfun;->c(Ljava/util/Map;Ljava/util/Map;ILfow;Lgcs;)Lfoz;

    .line 2760
    .line 2761
    .line 2762
    move-result-object v0

    .line 2763
    invoke-interface {v7, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 2764
    .line 2765
    .line 2766
    goto :goto_2c

    .line 2767
    :cond_5a
    move-object/from16 v12, p0

    .line 2768
    .line 2769
    :cond_5b
    :goto_2c
    iget-object v0, v6, Lmns;->b:Lmnz;

    .line 2770
    .line 2771
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 2772
    .line 2773
    .line 2774
    move-result v0

    .line 2775
    if-nez v0, :cond_5c

    .line 2776
    .line 2777
    invoke-virtual {v6}, Lmns;->o()V

    .line 2778
    .line 2779
    .line 2780
    :cond_5c
    iget-object v0, v6, Lmns;->b:Lmnz;

    .line 2781
    .line 2782
    check-cast v0, Lfoy;

    .line 2783
    .line 2784
    invoke-static {}, Lfoy;->emptyProtobufList()Lmoo;

    .line 2785
    .line 2786
    .line 2787
    move-result-object v1

    .line 2788
    iput-object v1, v0, Lfoy;->e:Lmoo;

    .line 2789
    .line 2790
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 2791
    .line 2792
    .line 2793
    move-result v0

    .line 2794
    if-nez v0, :cond_5e

    .line 2795
    .line 2796
    const/4 v0, 0x0

    .line 2797
    invoke-interface {v7, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2798
    .line 2799
    .line 2800
    move-result-object v1

    .line 2801
    check-cast v1, Lfoz;

    .line 2802
    .line 2803
    invoke-virtual {v1}, Lmnz;->toBuilder()Lmns;

    .line 2804
    .line 2805
    .line 2806
    move-result-object v0

    .line 2807
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 2808
    .line 2809
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 2810
    .line 2811
    .line 2812
    move-result v2

    .line 2813
    if-nez v2, :cond_5d

    .line 2814
    .line 2815
    invoke-virtual {v0}, Lmns;->o()V

    .line 2816
    .line 2817
    .line 2818
    :cond_5d
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 2819
    .line 2820
    check-cast v2, Lfoz;

    .line 2821
    .line 2822
    const/4 v3, 0x3

    .line 2823
    iput v3, v2, Lfoz;->s:I

    .line 2824
    .line 2825
    iget v3, v2, Lfoz;->b:I

    .line 2826
    .line 2827
    or-int/lit16 v3, v3, 0x4000

    .line 2828
    .line 2829
    iput v3, v2, Lfoz;->b:I

    .line 2830
    .line 2831
    iget-object v1, v1, Lfoz;->d:Lmoo;

    .line 2832
    .line 2833
    const/4 v2, 0x0

    .line 2834
    invoke-interface {v1, v2}, Lmoo;->get(I)Ljava/lang/Object;

    .line 2835
    .line 2836
    .line 2837
    move-result-object v1

    .line 2838
    check-cast v1, Lfov;

    .line 2839
    .line 2840
    invoke-virtual {v0, v1}, Lmns;->F(Lfov;)V

    .line 2841
    .line 2842
    .line 2843
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 2844
    .line 2845
    .line 2846
    move-result-object v0

    .line 2847
    check-cast v0, Lfoz;

    .line 2848
    .line 2849
    invoke-virtual {v6, v0}, Lmns;->E(Lfoz;)V

    .line 2850
    .line 2851
    .line 2852
    :cond_5e
    iget-object v0, v12, Lfun;->i:Lhdy;

    .line 2853
    .line 2854
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 2855
    .line 2856
    .line 2857
    move-result-object v0

    .line 2858
    check-cast v0, Lfte;

    .line 2859
    .line 2860
    iget-boolean v0, v0, Lfte;->i:Z

    .line 2861
    .line 2862
    sget-object v0, Lfun;->a:Llph;

    .line 2863
    .line 2864
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 2865
    .line 2866
    .line 2867
    move-result-object v0

    .line 2868
    const/16 v1, 0x214

    .line 2869
    .line 2870
    invoke-interface {v0, v13, v8, v1, v14}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 2871
    .line 2872
    .line 2873
    move-result-object v0

    .line 2874
    check-cast v0, Llpe;

    .line 2875
    .line 2876
    iget-object v1, v6, Lmns;->b:Lmnz;

    .line 2877
    .line 2878
    check-cast v1, Lfoy;

    .line 2879
    .line 2880
    iget-object v1, v1, Lfoy;->e:Lmoo;

    .line 2881
    .line 2882
    invoke-interface {v1}, Lmoo;->size()I

    .line 2883
    .line 2884
    .line 2885
    move-result v1

    .line 2886
    const-string v2, "-- Proactive hints, total %d hints"

    .line 2887
    .line 2888
    invoke-interface {v0, v2, v1}, Llpe;->t(Ljava/lang/String;I)V

    .line 2889
    .line 2890
    .line 2891
    goto :goto_2d

    .line 2892
    :cond_5f
    move-object/from16 v12, p0

    .line 2893
    .line 2894
    :goto_2d
    sget-object v0, Lfun;->a:Llph;

    .line 2895
    .line 2896
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 2897
    .line 2898
    .line 2899
    move-result-object v0

    .line 2900
    const/16 v1, 0x146

    .line 2901
    .line 2902
    invoke-interface {v0, v13, v11, v1, v14}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 2903
    .line 2904
    .line 2905
    move-result-object v0

    .line 2906
    check-cast v0, Llpe;

    .line 2907
    .line 2908
    const-string v1, "Matchmaking entities - end."

    .line 2909
    .line 2910
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 2911
    .line 2912
    .line 2913
    sget-object v0, Lfpc;->a:Lfpc;

    .line 2914
    .line 2915
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 2916
    .line 2917
    .line 2918
    move-result-object v0

    .line 2919
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 2920
    .line 2921
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 2922
    .line 2923
    .line 2924
    move-result v1

    .line 2925
    if-nez v1, :cond_60

    .line 2926
    .line 2927
    invoke-virtual {v0}, Lmns;->o()V

    .line 2928
    .line 2929
    .line 2930
    :cond_60
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 2931
    .line 2932
    move-object v2, v1

    .line 2933
    check-cast v2, Lfpc;

    .line 2934
    .line 2935
    iget v3, v2, Lfpc;->b:I

    .line 2936
    .line 2937
    or-int/lit8 v3, v3, 0x2

    .line 2938
    .line 2939
    iput v3, v2, Lfpc;->b:I

    .line 2940
    .line 2941
    const/4 v3, 0x1

    .line 2942
    iput-boolean v3, v2, Lfpc;->d:Z

    .line 2943
    .line 2944
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 2945
    .line 2946
    .line 2947
    move-result v1

    .line 2948
    if-nez v1, :cond_61

    .line 2949
    .line 2950
    invoke-virtual {v0}, Lmns;->o()V

    .line 2951
    .line 2952
    .line 2953
    :cond_61
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 2954
    .line 2955
    check-cast v1, Lfpc;

    .line 2956
    .line 2957
    iget v2, v1, Lfpc;->b:I

    .line 2958
    .line 2959
    or-int/2addr v2, v3

    .line 2960
    iput v2, v1, Lfpc;->b:I

    .line 2961
    .line 2962
    iput-boolean v3, v1, Lfpc;->c:Z

    .line 2963
    .line 2964
    iget-object v1, v6, Lmns;->b:Lmnz;

    .line 2965
    .line 2966
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 2967
    .line 2968
    .line 2969
    move-result v1

    .line 2970
    if-nez v1, :cond_62

    .line 2971
    .line 2972
    invoke-virtual {v6}, Lmns;->o()V

    .line 2973
    .line 2974
    .line 2975
    :cond_62
    iget-object v1, v6, Lmns;->b:Lmnz;

    .line 2976
    .line 2977
    check-cast v1, Lfoy;

    .line 2978
    .line 2979
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 2980
    .line 2981
    .line 2982
    move-result-object v0

    .line 2983
    check-cast v0, Lfpc;

    .line 2984
    .line 2985
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2986
    .line 2987
    .line 2988
    iput-object v0, v1, Lfoy;->h:Lfpc;

    .line 2989
    .line 2990
    iget v0, v1, Lfoy;->b:I

    .line 2991
    .line 2992
    or-int/lit8 v0, v0, 0x10

    .line 2993
    .line 2994
    iput v0, v1, Lfoy;->b:I

    .line 2995
    .line 2996
    invoke-virtual {v6}, Lmns;->j()Lmnz;

    .line 2997
    .line 2998
    .line 2999
    move-result-object v0

    .line 3000
    check-cast v0, Lfoy;

    .line 3001
    .line 3002
    invoke-interface {v10}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 3003
    .line 3004
    .line 3005
    move-result-object v1

    .line 3006
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 3007
    .line 3008
    .line 3009
    move-result-object v1

    .line 3010
    :goto_2e
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 3011
    .line 3012
    .line 3013
    move-result v2

    .line 3014
    if-eqz v2, :cond_63

    .line 3015
    .line 3016
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 3017
    .line 3018
    .line 3019
    move-result-object v2

    .line 3020
    check-cast v2, Ljava/util/Map$Entry;

    .line 3021
    .line 3022
    iget-object v3, v12, Lfun;->n:Lnzn;

    .line 3023
    .line 3024
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 3025
    .line 3026
    .line 3027
    move-result-object v4

    .line 3028
    check-cast v4, Ljava/lang/String;

    .line 3029
    .line 3030
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 3031
    .line 3032
    .line 3033
    move-result-object v2

    .line 3034
    check-cast v2, Landroid/app/PendingIntent;

    .line 3035
    .line 3036
    invoke-virtual {v3, v4, v2}, Lnzn;->H(Ljava/lang/String;Landroid/app/PendingIntent;)V

    .line 3037
    .line 3038
    .line 3039
    goto :goto_2e

    .line 3040
    :cond_63
    sget-object v1, Lfmz;->a:Lfmz;

    .line 3041
    .line 3042
    invoke-virtual {v1}, Lmnz;->createBuilder()Lmns;

    .line 3043
    .line 3044
    .line 3045
    move-result-object v1

    .line 3046
    invoke-virtual/range {p1 .. p1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 3047
    .line 3048
    .line 3049
    move-result-object v2

    .line 3050
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 3051
    .line 3052
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 3053
    .line 3054
    .line 3055
    move-result v3

    .line 3056
    if-nez v3, :cond_64

    .line 3057
    .line 3058
    invoke-virtual {v1}, Lmns;->o()V

    .line 3059
    .line 3060
    .line 3061
    :cond_64
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 3062
    .line 3063
    move-object v4, v3

    .line 3064
    check-cast v4, Lfmz;

    .line 3065
    .line 3066
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3067
    .line 3068
    .line 3069
    iget v5, v4, Lfmz;->b:I

    .line 3070
    .line 3071
    or-int/lit8 v5, v5, 0x8

    .line 3072
    .line 3073
    iput v5, v4, Lfmz;->b:I

    .line 3074
    .line 3075
    iput-object v2, v4, Lfmz;->g:Ljava/lang/String;

    .line 3076
    .line 3077
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 3078
    .line 3079
    .line 3080
    move-result v2

    .line 3081
    if-nez v2, :cond_65

    .line 3082
    .line 3083
    invoke-virtual {v1}, Lmns;->o()V

    .line 3084
    .line 3085
    .line 3086
    :cond_65
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 3087
    .line 3088
    move-object v3, v2

    .line 3089
    check-cast v3, Lfmz;

    .line 3090
    .line 3091
    invoke-virtual/range {v23 .. v23}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3092
    .line 3093
    .line 3094
    iget v4, v3, Lfmz;->b:I

    .line 3095
    .line 3096
    or-int/lit8 v4, v4, 0x2

    .line 3097
    .line 3098
    iput v4, v3, Lfmz;->b:I

    .line 3099
    .line 3100
    move-object/from16 v4, v23

    .line 3101
    .line 3102
    iput-object v4, v3, Lfmz;->e:Ljava/lang/String;

    .line 3103
    .line 3104
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 3105
    .line 3106
    .line 3107
    move-result v2

    .line 3108
    if-nez v2, :cond_66

    .line 3109
    .line 3110
    invoke-virtual {v1}, Lmns;->o()V

    .line 3111
    .line 3112
    .line 3113
    :cond_66
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 3114
    .line 3115
    check-cast v2, Lfmz;

    .line 3116
    .line 3117
    iget v3, v2, Lfmz;->b:I

    .line 3118
    .line 3119
    const/4 v4, 0x4

    .line 3120
    or-int/2addr v3, v4

    .line 3121
    iput v3, v2, Lfmz;->b:I

    .line 3122
    .line 3123
    move-wide/from16 v3, v28

    .line 3124
    .line 3125
    iput-wide v3, v2, Lfmz;->f:J

    .line 3126
    .line 3127
    iget-object v2, v12, Lfun;->m:Lftc;

    .line 3128
    .line 3129
    invoke-virtual {v2, v0}, Lftc;->d(Lfoy;)Lfne;

    .line 3130
    .line 3131
    .line 3132
    move-result-object v2

    .line 3133
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 3134
    .line 3135
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 3136
    .line 3137
    .line 3138
    move-result v3

    .line 3139
    if-nez v3, :cond_67

    .line 3140
    .line 3141
    invoke-virtual {v1}, Lmns;->o()V

    .line 3142
    .line 3143
    .line 3144
    :cond_67
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 3145
    .line 3146
    check-cast v3, Lfmz;

    .line 3147
    .line 3148
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3149
    .line 3150
    .line 3151
    iput-object v2, v3, Lfmz;->d:Ljava/lang/Object;

    .line 3152
    .line 3153
    const/4 v2, 0x6

    .line 3154
    iput v2, v3, Lfmz;->c:I

    .line 3155
    .line 3156
    invoke-virtual {v1}, Lmns;->j()Lmnz;

    .line 3157
    .line 3158
    .line 3159
    move-result-object v1

    .line 3160
    check-cast v1, Lfmz;

    .line 3161
    .line 3162
    invoke-virtual {v0}, Lmnz;->toBuilder()Lmns;

    .line 3163
    .line 3164
    .line 3165
    move-result-object v0

    .line 3166
    new-instance v1, Lnzn;

    .line 3167
    .line 3168
    invoke-direct {v1, v0, v9, v10}, Lnzn;-><init>(Lmns;Ljava/util/Map;Ljava/util/Map;)V

    .line 3169
    .line 3170
    .line 3171
    iget-object v0, v12, Lfun;->g:Ljava/util/Set;

    .line 3172
    .line 3173
    check-cast v0, Llmi;

    .line 3174
    .line 3175
    invoke-virtual {v0}, Llmi;->br()Llnq;

    .line 3176
    .line 3177
    .line 3178
    move-result-object v0

    .line 3179
    :goto_2f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 3180
    .line 3181
    .line 3182
    move-result v2

    .line 3183
    if-eqz v2, :cond_68

    .line 3184
    .line 3185
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 3186
    .line 3187
    .line 3188
    move-result-object v2

    .line 3189
    check-cast v2, Lboz;

    .line 3190
    .line 3191
    invoke-interface {v2}, Lboz;->b()V

    .line 3192
    .line 3193
    .line 3194
    goto :goto_2f

    .line 3195
    :cond_68
    invoke-virtual {v1}, Lnzn;->T()Lfnv;

    .line 3196
    .line 3197
    .line 3198
    move-result-object v0

    .line 3199
    return-object v0
.end method

.method public final b(Landroid/content/ComponentName;Landroid/graphics/Bitmap;Lfon;Ljava/lang/String;Z)Lfnk;
    .locals 38

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    .line 1
    new-instance v4, Lnzn;

    iget-object v5, v2, Lfon;->a:Lfoo;

    invoke-direct {v4, v5}, Lnzn;-><init>(Lfoo;)V

    iget-wide v6, v5, Lfoo;->c:J

    sget-object v8, Lfun;->a:Llph;

    invoke-virtual {v8}, Llpf;->l()Lloq;

    move-result-object v9

    const/16 v10, 0x173

    .line 2
    const-string v11, "com/google/android/apps/miphone/aiai/matchmaker/screenmatcher/impl/ImageScreenMatcher"

    const-string v12, "extractContent"

    const-string v13, "ImageScreenMatcher.java"

    invoke-interface {v9, v11, v12, v10, v13}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v9

    check-cast v9, Llpe;

    iget v5, v5, Lfoo;->b:I

    const/4 v10, 0x2

    and-int/2addr v5, v10

    const/4 v15, 0x1

    if-eqz v5, :cond_0

    move v5, v15

    goto :goto_0

    :cond_0
    const/4 v5, 0x0

    :goto_0
    const-string v14, "Extracting content - begin has focus rect? %s"

    .line 3
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    .line 4
    invoke-interface {v9, v14, v5}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 5
    sget-object v5, Lfnq;->a:Lfnq;

    .line 6
    invoke-virtual {v5}, Lmnz;->createBuilder()Lmns;

    move-result-object v5

    iget-object v9, v5, Lmns;->b:Lmnz;

    .line 7
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    move-result v9

    if-nez v9, :cond_1

    .line 8
    invoke-virtual {v5}, Lmns;->o()V

    :cond_1
    iget-object v9, v5, Lmns;->b:Lmnz;

    .line 9
    move-object v14, v9

    check-cast v14, Lfnq;

    iget v10, v14, Lfnq;->b:I

    or-int/2addr v10, v15

    iput v10, v14, Lfnq;->b:I

    iput-object v3, v14, Lfnq;->c:Ljava/lang/String;

    .line 10
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    move-result v9

    if-nez v9, :cond_2

    .line 11
    invoke-virtual {v5}, Lmns;->o()V

    :cond_2
    iget-object v9, v5, Lmns;->b:Lmnz;

    .line 12
    check-cast v9, Lfnq;

    iget v10, v9, Lfnq;->b:I

    const/4 v14, 0x2

    or-int/2addr v10, v14

    iput v10, v9, Lfnq;->b:I

    iput-wide v6, v9, Lfnq;->d:J

    if-eqz p5, :cond_3

    iget-object v10, v0, Lfun;->f:Lfuj;

    .line 13
    invoke-interface {v10, v1, v4}, Lfuj;->a(Landroid/graphics/Bitmap;Lnzn;)Landroid/graphics/Rect;

    move-result-object v10

    goto :goto_1

    :cond_3
    const/4 v10, 0x0

    :goto_1
    const-string v14, "sel_"

    const/4 v9, 0x4

    if-eqz v10, :cond_f

    invoke-virtual {v8}, Llpf;->m()Lloq;

    move-result-object v1

    const/16 v2, 0x180

    .line 14
    invoke-interface {v1, v11, v12, v2, v13}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v1

    check-cast v1, Llpe;

    const-string v2, "Image selection found @ %s"

    invoke-virtual {v10}, Landroid/graphics/Rect;->toShortString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v1, v2, v4}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 15
    sget-object v1, Lfnp;->a:Lfnp;

    .line 16
    invoke-virtual {v1}, Lmnz;->createBuilder()Lmns;

    move-result-object v1

    .line 17
    sget-object v2, Lfow;->a:Lfow;

    .line 18
    invoke-virtual {v2}, Lmnz;->createBuilder()Lmns;

    move-result-object v2

    .line 19
    invoke-static {v10}, Ldor;->X(Landroid/graphics/Rect;)Lfpg;

    move-result-object v4

    iget-object v8, v2, Lmns;->b:Lmnz;

    .line 20
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    move-result v8

    if-nez v8, :cond_4

    .line 21
    invoke-virtual {v2}, Lmns;->o()V

    :cond_4
    iget-object v8, v2, Lmns;->b:Lmnz;

    .line 22
    move-object v10, v8

    check-cast v10, Lfow;

    .line 23
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v4, v10, Lfow;->c:Lfpg;

    iget v4, v10, Lfow;->b:I

    or-int/2addr v4, v15

    iput v4, v10, Lfow;->b:I

    .line 24
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    move-result v4

    if-nez v4, :cond_5

    .line 25
    invoke-virtual {v2}, Lmns;->o()V

    :cond_5
    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 26
    move-object v8, v4

    check-cast v8, Lfow;

    iget v10, v8, Lfow;->b:I

    const/4 v11, 0x2

    or-int/2addr v10, v11

    iput v10, v8, Lfow;->b:I

    const-string v10, ""

    iput-object v10, v8, Lfow;->d:Ljava/lang/String;

    .line 27
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    move-result v4

    if-nez v4, :cond_6

    .line 28
    invoke-virtual {v2}, Lmns;->o()V

    :cond_6
    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 29
    move-object v8, v4

    check-cast v8, Lfow;

    iput v11, v8, Lfow;->e:I

    iget v10, v8, Lfow;->b:I

    or-int/2addr v10, v9

    iput v10, v8, Lfow;->b:I

    .line 30
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    move-result v4

    if-nez v4, :cond_7

    .line 31
    invoke-virtual {v2}, Lmns;->o()V

    :cond_7
    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 32
    check-cast v4, Lfow;

    iget v8, v4, Lfow;->b:I

    or-int/lit8 v8, v8, 0x20

    iput v8, v4, Lfow;->b:I

    const/4 v8, 0x0

    iput v8, v4, Lfow;->h:I

    .line 33
    invoke-virtual {v2}, Lmns;->j()Lmnz;

    move-result-object v2

    check-cast v2, Lfow;

    .line 34
    sget-object v4, Lfnt;->a:Lfnt;

    .line 35
    invoke-virtual {v4}, Lmnz;->createBuilder()Lmns;

    move-result-object v4

    .line 36
    invoke-static {v14}, Ldor;->ab(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    iget-object v10, v4, Lmns;->b:Lmnz;

    .line 37
    invoke-virtual {v10}, Lmnz;->isMutable()Z

    move-result v10

    if-nez v10, :cond_8

    .line 38
    invoke-virtual {v4}, Lmns;->o()V

    :cond_8
    iget-object v10, v4, Lmns;->b:Lmnz;

    .line 39
    move-object v11, v10

    check-cast v11, Lfnt;

    iget v12, v11, Lfnt;->b:I

    or-int/2addr v12, v15

    iput v12, v11, Lfnt;->b:I

    iput-object v8, v11, Lfnt;->d:Ljava/lang/String;

    .line 40
    invoke-virtual {v10}, Lmnz;->isMutable()Z

    move-result v8

    if-nez v8, :cond_9

    .line 41
    invoke-virtual {v4}, Lmns;->o()V

    :cond_9
    iget-object v8, v4, Lmns;->b:Lmnz;

    .line 42
    check-cast v8, Lfnt;

    .line 43
    invoke-virtual {v8}, Lfnt;->a()V

    iget-object v8, v8, Lfnt;->c:Lmof;

    const/4 v10, 0x0

    .line 44
    invoke-interface {v8, v10}, Lmof;->g(I)V

    .line 45
    invoke-virtual {v1, v4}, Lmns;->aj(Lmns;)V

    .line 46
    invoke-virtual {v1, v2}, Lmns;->u(Lfow;)V

    .line 47
    invoke-virtual {v1}, Lmns;->j()Lmnz;

    move-result-object v1

    check-cast v1, Lfnp;

    .line 48
    invoke-virtual {v5, v1}, Lmns;->w(Lfnp;)V

    invoke-virtual {v5}, Lmns;->j()Lmnz;

    move-result-object v1

    check-cast v1, Lfnq;

    .line 49
    sget-object v2, Lfmz;->a:Lfmz;

    .line 50
    invoke-virtual {v2}, Lmnz;->createBuilder()Lmns;

    move-result-object v2

    .line 51
    invoke-static {v1}, Lftc;->h(Lfnq;)Lfnd;

    move-result-object v4

    iget-object v5, v2, Lmns;->b:Lmnz;

    .line 52
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    move-result v5

    if-nez v5, :cond_a

    .line 53
    invoke-virtual {v2}, Lmns;->o()V

    :cond_a
    iget-object v5, v2, Lmns;->b:Lmnz;

    .line 54
    check-cast v5, Lfmz;

    .line 55
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v4, v5, Lfmz;->d:Ljava/lang/Object;

    iput v9, v5, Lfmz;->c:I

    .line 56
    invoke-virtual/range {p1 .. p1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    move-result-object v4

    iget-object v5, v2, Lmns;->b:Lmnz;

    .line 57
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    move-result v5

    if-nez v5, :cond_b

    .line 58
    invoke-virtual {v2}, Lmns;->o()V

    :cond_b
    iget-object v5, v2, Lmns;->b:Lmnz;

    .line 59
    move-object v8, v5

    check-cast v8, Lfmz;

    .line 60
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v10, v8, Lfmz;->b:I

    or-int/lit8 v10, v10, 0x8

    iput v10, v8, Lfmz;->b:I

    iput-object v4, v8, Lfmz;->g:Ljava/lang/String;

    .line 61
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    move-result v4

    if-nez v4, :cond_c

    .line 62
    invoke-virtual {v2}, Lmns;->o()V

    :cond_c
    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 63
    move-object v5, v4

    check-cast v5, Lfmz;

    iget v8, v5, Lfmz;->b:I

    const/4 v10, 0x2

    or-int/2addr v8, v10

    iput v8, v5, Lfmz;->b:I

    iput-object v3, v5, Lfmz;->e:Ljava/lang/String;

    .line 64
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_d

    .line 65
    invoke-virtual {v2}, Lmns;->o()V

    :cond_d
    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 66
    check-cast v3, Lfmz;

    iget v4, v3, Lfmz;->b:I

    or-int/2addr v4, v9

    iput v4, v3, Lfmz;->b:I

    iput-wide v6, v3, Lfmz;->f:J

    .line 67
    invoke-virtual {v2}, Lmns;->j()Lmnz;

    move-result-object v2

    check-cast v2, Lfmz;

    iget-object v2, v0, Lfun;->g:Ljava/util/Set;

    .line 68
    invoke-interface {v2}, Ljava/util/Set;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_47

    .line 69
    invoke-virtual {v1}, Lmnz;->toBuilder()Lmns;

    move-result-object v1

    iget-object v0, v0, Lfun;->g:Ljava/util/Set;

    check-cast v0, Llmi;

    .line 70
    invoke-virtual {v0}, Llmi;->br()Llnq;

    move-result-object v0

    .line 71
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_e

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lboz;

    .line 72
    invoke-interface {v2}, Lboz;->a()V

    goto :goto_2

    .line 73
    :cond_e
    invoke-static {v1}, Lwq;->l(Lmns;)Lfnk;

    move-result-object v0

    return-object v0

    :cond_f
    new-instance v8, Ljava/util/ArrayList;

    .line 74
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    iget-object v10, v0, Lfun;->l:Lftc;

    .line 75
    invoke-virtual {v10}, Lftc;->a()Lfto;

    move-result-object v10

    invoke-interface {v10, v1, v2}, Lfto;->b(Landroid/graphics/Bitmap;Lfon;)Ljava/util/List;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Llgq;

    .line 76
    invoke-virtual {v2}, Llgq;->D()Llnr;

    move-result-object v2

    const/4 v10, 0x0

    .line 77
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v17

    const-wide/16 v18, 0x0

    if-eqz v17, :cond_34

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v9, v17

    check-cast v9, Lfpw;

    .line 78
    sget-object v17, Lfpy;->a:Lfpy;

    new-instance v15, Landroid/graphics/RectF;

    .line 79
    invoke-direct {v15}, Landroid/graphics/RectF;-><init>()V

    move-object/from16 p3, v2

    .line 80
    invoke-virtual {v9}, Lfpw;->a()Llgq;

    move-result-object v2

    move-wide/from16 v20, v6

    move-object v6, v2

    check-cast v6, Llmc;

    iget v6, v6, Llmc;->c:I

    move-object/from16 v22, v11

    const/4 v7, 0x0

    const/4 v11, 0x0

    move-object/from16 v37, v17

    move-object/from16 v17, v5

    move-object/from16 v5, v37

    :goto_4
    if-ge v7, v6, :cond_19

    .line 81
    invoke-interface {v2, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v23

    move-object/from16 v24, v2

    .line 82
    move-object/from16 v2, v23

    check-cast v2, Lfpv;

    move/from16 v23, v6

    iget-object v6, v2, Lfpv;->a:Ljava/lang/String;

    move-object/from16 v25, v12

    move-object/from16 v26, v13

    const/4 v12, 0x0

    :goto_5
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v13

    if-ge v12, v13, :cond_18

    .line 83
    invoke-virtual {v6, v12}, Ljava/lang/String;->charAt(I)C

    move-result v13

    invoke-static {v13}, Ldor;->S(C)Z

    move-result v13

    if-eqz v13, :cond_17

    iget-object v6, v2, Lfpv;->b:Landroid/graphics/Rect;

    .line 84
    invoke-virtual {v15, v6}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 85
    invoke-virtual {v4}, Lnzn;->J()Z

    move-result v6

    if-eqz v6, :cond_15

    .line 86
    invoke-virtual {v4, v15}, Lnzn;->I(Landroid/graphics/RectF;)D

    move-result-wide v12

    cmpl-double v6, v12, v18

    if-gtz v6, :cond_14

    if-nez v6, :cond_15

    if-eqz v11, :cond_15

    iget-object v6, v4, Lnzn;->c:Ljava/lang/Object;

    check-cast v6, Lfoo;

    iget-object v6, v6, Lfoo;->d:Lfpg;

    if-nez v6, :cond_10

    .line 87
    sget-object v6, Lfpg;->a:Lfpg;

    :cond_10
    move-wide/from16 v27, v12

    iget-object v12, v4, Lnzn;->c:Ljava/lang/Object;

    iget v6, v6, Lfpg;->c:F

    check-cast v12, Lfoo;

    iget-object v12, v12, Lfoo;->d:Lfpg;

    if-nez v12, :cond_11

    sget-object v13, Lfpg;->a:Lfpg;

    goto :goto_6

    :cond_11
    move-object v13, v12

    :goto_6
    iget v13, v13, Lfpg;->e:F

    const/high16 v29, 0x40000000    # 2.0f

    div-float v13, v13, v29

    add-float/2addr v6, v13

    if-nez v12, :cond_12

    sget-object v13, Lfpg;->a:Lfpg;

    goto :goto_7

    :cond_12
    move-object v13, v12

    :goto_7
    iget v13, v13, Lfpg;->d:F

    if-nez v12, :cond_13

    sget-object v12, Lfpg;->a:Lfpg;

    :cond_13
    move-object/from16 v30, v4

    float-to-double v3, v6

    iget v6, v12, Lfpg;->f:F

    div-float v6, v6, v29

    add-float/2addr v13, v6

    iget-object v6, v11, Lfpv;->b:Landroid/graphics/Rect;

    .line 88
    invoke-virtual {v6}, Landroid/graphics/Rect;->centerX()I

    move-result v6

    move-object/from16 v29, v14

    move-object/from16 v31, v15

    int-to-double v14, v6

    iget-object v6, v11, Lfpv;->b:Landroid/graphics/Rect;

    .line 89
    invoke-virtual {v6}, Landroid/graphics/Rect;->centerY()I

    move-result v6

    move-object/from16 v32, v11

    int-to-double v11, v6

    iget-object v6, v2, Lfpv;->b:Landroid/graphics/Rect;

    .line 90
    invoke-virtual {v6}, Landroid/graphics/Rect;->centerX()I

    move-result v6

    move-object/from16 v33, v1

    int-to-double v0, v6

    iget-object v6, v2, Lfpv;->b:Landroid/graphics/Rect;

    .line 91
    invoke-virtual {v6}, Landroid/graphics/Rect;->centerY()I

    move-result v6

    move-object/from16 v34, v5

    int-to-double v5, v6

    move-object/from16 v35, v8

    move-object/from16 v36, v9

    float-to-double v8, v13

    sub-double/2addr v5, v8

    sub-double/2addr v0, v3

    mul-double/2addr v0, v0

    mul-double/2addr v5, v5

    sub-double/2addr v11, v8

    sub-double/2addr v14, v3

    mul-double/2addr v14, v14

    mul-double/2addr v11, v11

    add-double/2addr v14, v11

    add-double/2addr v0, v5

    .line 92
    invoke-static {v14, v15, v0, v1}, Ljava/lang/Double;->compare(DD)I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_16

    goto :goto_8

    :cond_14
    move-object/from16 v33, v1

    move-object/from16 v30, v4

    move-object/from16 v35, v8

    move-object/from16 v36, v9

    move-wide/from16 v27, v12

    move-object/from16 v29, v14

    move-object/from16 v31, v15

    :goto_8
    iget v0, v2, Lfpv;->c:I

    iget v1, v2, Lfpv;->d:I

    new-instance v5, Lfpq;

    const/4 v3, 0x0

    invoke-direct {v5, v0, v1, v3, v3}, Lfpq;-><init>(IIZI)V

    move-object v11, v2

    move-wide/from16 v18, v27

    goto :goto_9

    :cond_15
    move-object/from16 v33, v1

    move-object/from16 v30, v4

    move-object/from16 v34, v5

    move-object/from16 v35, v8

    move-object/from16 v36, v9

    move-object/from16 v32, v11

    move-object/from16 v29, v14

    move-object/from16 v31, v15

    :cond_16
    move-object/from16 v11, v32

    move-object/from16 v5, v34

    goto :goto_9

    :cond_17
    move-object/from16 v33, v1

    move-object/from16 v30, v4

    move-object/from16 v34, v5

    move-object/from16 v35, v8

    move-object/from16 v36, v9

    move-object/from16 v32, v11

    move-object/from16 v29, v14

    move-object/from16 v31, v15

    add-int/lit8 v12, v12, 0x1

    move-object/from16 v0, p0

    move-object/from16 v3, p4

    goto/16 :goto_5

    :cond_18
    move-object/from16 v33, v1

    move-object/from16 v30, v4

    move-object/from16 v34, v5

    move-object/from16 v35, v8

    move-object/from16 v36, v9

    move-object/from16 v32, v11

    move-object/from16 v29, v14

    move-object/from16 v31, v15

    :goto_9
    add-int/lit8 v7, v7, 0x1

    move-object/from16 v0, p0

    move-object/from16 v3, p4

    move/from16 v6, v23

    move-object/from16 v2, v24

    move-object/from16 v12, v25

    move-object/from16 v13, v26

    move-object/from16 v14, v29

    move-object/from16 v4, v30

    move-object/from16 v15, v31

    move-object/from16 v1, v33

    move-object/from16 v8, v35

    move-object/from16 v9, v36

    goto/16 :goto_4

    :cond_19
    move-object/from16 v33, v1

    move-object/from16 v30, v4

    move-object/from16 v34, v5

    move-object/from16 v35, v8

    move-object/from16 v36, v9

    move-object/from16 v25, v12

    move-object/from16 v26, v13

    move-object/from16 v29, v14

    .line 93
    invoke-virtual/range {v36 .. v36}, Lfpw;->b()Ljava/lang/String;

    move-result-object v0

    iget v1, v5, Lfpy;->b:I

    if-nez v1, :cond_1a

    iget v2, v5, Lfpy;->c:I

    if-nez v2, :cond_1a

    goto :goto_c

    .line 94
    :cond_1a
    :goto_a
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-ge v1, v2, :cond_1b

    iget v2, v5, Lfpy;->c:I

    if-eq v1, v2, :cond_1b

    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v2

    invoke-static {v2}, Ldor;->S(C)Z

    move-result v2

    if-nez v2, :cond_1b

    add-int/lit8 v1, v1, 0x1

    goto :goto_a

    :cond_1b
    iget v2, v5, Lfpy;->c:I

    new-instance v3, Lfpq;

    const/4 v4, 0x0

    invoke-direct {v3, v1, v2, v4, v4}, Lfpq;-><init>(IIZI)V

    iget v1, v3, Lfpy;->c:I

    :goto_b
    if-lez v1, :cond_1c

    iget v2, v3, Lfpy;->b:I

    if-eq v1, v2, :cond_1c

    add-int/lit8 v2, v1, -0x1

    .line 96
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v4

    invoke-static {v4}, Ldor;->S(C)Z

    move-result v4

    if-nez v4, :cond_1c

    move v1, v2

    goto :goto_b

    :cond_1c
    iget v2, v3, Lfpy;->b:I

    new-instance v3, Lfpq;

    const/4 v4, 0x0

    invoke-direct {v3, v2, v1, v4, v4}, Lfpq;-><init>(IIZI)V

    .line 97
    invoke-static {v3, v0, v4}, Ldor;->Q(Lfpy;Ljava/lang/String;Z)Lfpy;

    move-result-object v1

    const/4 v2, 0x1

    .line 98
    invoke-static {v1, v0, v2}, Ldor;->Q(Lfpy;Ljava/lang/String;Z)Lfpy;

    move-result-object v0

    iget v1, v0, Lfpy;->b:I

    const/4 v2, -0x1

    if-eq v1, v2, :cond_1e

    iget v0, v0, Lfpy;->c:I

    if-ne v0, v2, :cond_1d

    goto :goto_c

    :cond_1d
    iget-boolean v2, v5, Lfpy;->d:Z

    iget v3, v5, Lfpy;->e:I

    new-instance v4, Lfpq;

    invoke-direct {v4, v1, v0, v2, v3}, Lfpq;-><init>(IIZI)V

    move-object/from16 v0, p0

    goto :goto_d

    :cond_1e
    :goto_c
    move-object/from16 v0, p0

    move-object v4, v5

    .line 99
    :goto_d
    iget-object v1, v0, Lfun;->e:Lfus;

    .line 100
    invoke-virtual/range {v36 .. v36}, Lfpw;->b()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2, v4}, Lfus;->a(Ljava/lang/String;Lfpy;)Lfpy;

    move-result-object v1

    .line 101
    invoke-virtual {v1}, Lfpy;->b()Z

    move-result v2

    if-eqz v2, :cond_1f

    .line 102
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v2

    goto :goto_e

    .line 103
    :cond_1f
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    .line 104
    :goto_e
    sget v3, Lfpk;->a:I

    .line 105
    sget-object v3, Lfnp;->a:Lfnp;

    .line 106
    invoke-virtual {v3}, Lmnz;->createBuilder()Lmns;

    move-result-object v3

    .line 107
    invoke-virtual/range {v36 .. v36}, Lfpw;->a()Llgq;

    move-result-object v4

    move-object v6, v4

    check-cast v6, Llmc;

    iget v6, v6, Llmc;->c:I

    const/4 v8, 0x0

    :goto_f
    if-ge v8, v6, :cond_29

    .line 108
    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    .line 109
    check-cast v7, Lfpv;

    .line 110
    sget-object v9, Lfow;->a:Lfow;

    .line 111
    invoke-virtual {v9}, Lmnz;->createBuilder()Lmns;

    move-result-object v9

    .line 112
    sget-object v11, Lfpg;->a:Lfpg;

    .line 113
    invoke-virtual {v11}, Lmnz;->createBuilder()Lmns;

    move-result-object v11

    iget-object v12, v7, Lfpv;->b:Landroid/graphics/Rect;

    .line 114
    iget v12, v12, Landroid/graphics/Rect;->left:I

    int-to-float v12, v12

    iget-object v13, v11, Lmns;->b:Lmnz;

    .line 115
    invoke-virtual {v13}, Lmnz;->isMutable()Z

    move-result v13

    if-nez v13, :cond_20

    .line 116
    invoke-virtual {v11}, Lmns;->o()V

    :cond_20
    iget-object v13, v11, Lmns;->b:Lmnz;

    .line 117
    check-cast v13, Lfpg;

    iget v14, v13, Lfpg;->b:I

    const/4 v15, 0x1

    or-int/2addr v14, v15

    iput v14, v13, Lfpg;->b:I

    iput v12, v13, Lfpg;->c:F

    iget-object v12, v7, Lfpv;->b:Landroid/graphics/Rect;

    .line 118
    iget v12, v12, Landroid/graphics/Rect;->top:I

    int-to-float v12, v12

    iget-object v13, v11, Lmns;->b:Lmnz;

    .line 119
    invoke-virtual {v13}, Lmnz;->isMutable()Z

    move-result v13

    if-nez v13, :cond_21

    .line 120
    invoke-virtual {v11}, Lmns;->o()V

    :cond_21
    iget-object v13, v11, Lmns;->b:Lmnz;

    .line 121
    check-cast v13, Lfpg;

    iget v14, v13, Lfpg;->b:I

    const/4 v15, 0x2

    or-int/2addr v14, v15

    iput v14, v13, Lfpg;->b:I

    iput v12, v13, Lfpg;->d:F

    iget-object v12, v7, Lfpv;->b:Landroid/graphics/Rect;

    .line 122
    invoke-virtual {v12}, Landroid/graphics/Rect;->width()I

    move-result v12

    int-to-float v12, v12

    iget-object v13, v11, Lmns;->b:Lmnz;

    .line 123
    invoke-virtual {v13}, Lmnz;->isMutable()Z

    move-result v13

    if-nez v13, :cond_22

    .line 124
    invoke-virtual {v11}, Lmns;->o()V

    :cond_22
    iget-object v13, v11, Lmns;->b:Lmnz;

    .line 125
    check-cast v13, Lfpg;

    iget v14, v13, Lfpg;->b:I

    const/4 v15, 0x4

    or-int/2addr v14, v15

    iput v14, v13, Lfpg;->b:I

    iput v12, v13, Lfpg;->e:F

    iget-object v12, v7, Lfpv;->b:Landroid/graphics/Rect;

    .line 126
    invoke-virtual {v12}, Landroid/graphics/Rect;->height()I

    move-result v12

    int-to-float v12, v12

    iget-object v13, v11, Lmns;->b:Lmnz;

    .line 127
    invoke-virtual {v13}, Lmnz;->isMutable()Z

    move-result v13

    if-nez v13, :cond_23

    .line 128
    invoke-virtual {v11}, Lmns;->o()V

    :cond_23
    iget-object v13, v11, Lmns;->b:Lmnz;

    .line 129
    check-cast v13, Lfpg;

    iget v14, v13, Lfpg;->b:I

    or-int/lit8 v14, v14, 0x8

    iput v14, v13, Lfpg;->b:I

    iput v12, v13, Lfpg;->f:F

    .line 130
    invoke-virtual {v11}, Lmns;->j()Lmnz;

    move-result-object v11

    check-cast v11, Lfpg;

    iget-object v12, v9, Lmns;->b:Lmnz;

    .line 131
    invoke-virtual {v12}, Lmnz;->isMutable()Z

    move-result v12

    if-nez v12, :cond_24

    .line 132
    invoke-virtual {v9}, Lmns;->o()V

    :cond_24
    iget-object v12, v9, Lmns;->b:Lmnz;

    .line 133
    move-object v13, v12

    check-cast v13, Lfow;

    .line 134
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v11, v13, Lfow;->c:Lfpg;

    iget v11, v13, Lfow;->b:I

    const/4 v14, 0x1

    or-int/2addr v11, v14

    iput v11, v13, Lfow;->b:I

    iget-object v11, v7, Lfpv;->a:Ljava/lang/String;

    .line 135
    invoke-virtual {v12}, Lmnz;->isMutable()Z

    move-result v12

    if-nez v12, :cond_25

    .line 136
    invoke-virtual {v9}, Lmns;->o()V

    :cond_25
    iget-object v12, v9, Lmns;->b:Lmnz;

    .line 137
    move-object v13, v12

    check-cast v13, Lfow;

    iget v14, v13, Lfow;->b:I

    const/4 v15, 0x2

    or-int/2addr v14, v15

    iput v14, v13, Lfow;->b:I

    iput-object v11, v13, Lfow;->d:Ljava/lang/String;

    iget v7, v7, Lfpv;->e:I

    .line 138
    invoke-virtual {v12}, Lmnz;->isMutable()Z

    move-result v11

    if-nez v11, :cond_26

    .line 139
    invoke-virtual {v9}, Lmns;->o()V

    :cond_26
    iget-object v11, v9, Lmns;->b:Lmnz;

    .line 140
    move-object v12, v11

    check-cast v12, Lfow;

    iget v13, v12, Lfow;->b:I

    or-int/lit8 v13, v13, 0x8

    iput v13, v12, Lfow;->b:I

    iput v7, v12, Lfow;->f:I

    .line 141
    invoke-virtual {v11}, Lmnz;->isMutable()Z

    move-result v7

    if-nez v7, :cond_27

    .line 142
    invoke-virtual {v9}, Lmns;->o()V

    :cond_27
    iget-object v7, v9, Lmns;->b:Lmnz;

    .line 143
    move-object v11, v7

    check-cast v11, Lfow;

    iget v12, v11, Lfow;->b:I

    or-int/lit8 v12, v12, 0x20

    iput v12, v11, Lfow;->b:I

    iput v10, v11, Lfow;->h:I

    .line 144
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    move-result v7

    if-nez v7, :cond_28

    .line 145
    invoke-virtual {v9}, Lmns;->o()V

    :cond_28
    iget-object v7, v9, Lmns;->b:Lmnz;

    .line 146
    check-cast v7, Lfow;

    const/4 v11, 0x1

    iput v11, v7, Lfow;->e:I

    iget v11, v7, Lfow;->b:I

    const/4 v12, 0x4

    or-int/2addr v11, v12

    iput v11, v7, Lfow;->b:I

    .line 147
    invoke-virtual {v9}, Lmns;->j()Lmnz;

    move-result-object v7

    check-cast v7, Lfow;

    .line 148
    invoke-virtual {v3, v7}, Lmns;->u(Lfow;)V

    add-int/lit8 v8, v8, 0x1

    goto/16 :goto_f

    :cond_29
    const/4 v8, 0x0

    .line 149
    :goto_10
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v4

    if-ge v8, v4, :cond_2e

    .line 150
    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lfpy;

    .line 151
    invoke-virtual {v4}, Lfpy;->b()Z

    move-result v6

    if-nez v6, :cond_2d

    move-object/from16 v6, v36

    .line 152
    invoke-static {v6, v4}, Lfpk;->c(Lfpw;Lfpy;)Ljava/util/List;

    move-result-object v7

    .line 153
    sget-object v9, Lfnt;->a:Lfnt;

    .line 154
    invoke-virtual {v9}, Lmnz;->createBuilder()Lmns;

    move-result-object v9

    .line 155
    invoke-static/range {v29 .. v29}, Ldor;->ab(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    iget-object v12, v9, Lmns;->b:Lmnz;

    .line 156
    invoke-virtual {v12}, Lmnz;->isMutable()Z

    move-result v12

    if-nez v12, :cond_2a

    .line 157
    invoke-virtual {v9}, Lmns;->o()V

    :cond_2a
    iget-object v12, v9, Lmns;->b:Lmnz;

    .line 158
    check-cast v12, Lfnt;

    iget v13, v12, Lfnt;->b:I

    const/4 v14, 0x1

    or-int/2addr v13, v14

    iput v13, v12, Lfnt;->b:I

    iput-object v11, v12, Lfnt;->d:Ljava/lang/String;

    .line 159
    invoke-virtual {v9, v7}, Lmns;->x(Ljava/lang/Iterable;)V

    iget-boolean v7, v4, Lfpy;->d:Z

    iget-object v11, v9, Lmns;->b:Lmnz;

    .line 160
    invoke-virtual {v11}, Lmnz;->isMutable()Z

    move-result v11

    if-nez v11, :cond_2b

    .line 161
    invoke-virtual {v9}, Lmns;->o()V

    :cond_2b
    iget-object v11, v9, Lmns;->b:Lmnz;

    .line 162
    move-object v12, v11

    check-cast v12, Lfnt;

    iget v13, v12, Lfnt;->b:I

    const/4 v14, 0x2

    or-int/2addr v13, v14

    iput v13, v12, Lfnt;->b:I

    iput-boolean v7, v12, Lfnt;->e:Z

    iget v4, v4, Lfpy;->e:I

    .line 163
    invoke-virtual {v11}, Lmnz;->isMutable()Z

    move-result v7

    if-nez v7, :cond_2c

    .line 164
    invoke-virtual {v9}, Lmns;->o()V

    :cond_2c
    iget-object v7, v9, Lmns;->b:Lmnz;

    .line 165
    check-cast v7, Lfnt;

    iget v11, v7, Lfnt;->b:I

    const/4 v12, 0x4

    or-int/2addr v11, v12

    iput v11, v7, Lfnt;->b:I

    iput v4, v7, Lfnt;->f:I

    .line 166
    invoke-virtual {v3, v9}, Lmns;->aj(Lmns;)V

    goto :goto_11

    :cond_2d
    move-object/from16 v6, v36

    :goto_11
    add-int/lit8 v8, v8, 0x1

    move-object/from16 v36, v6

    goto :goto_10

    :cond_2e
    move-object/from16 v6, v36

    .line 167
    invoke-virtual {v6}, Lfpw;->b()Ljava/lang/String;

    move-result-object v2

    iget-object v4, v3, Lmns;->b:Lmnz;

    .line 168
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    move-result v4

    if-nez v4, :cond_2f

    .line 169
    invoke-virtual {v3}, Lmns;->o()V

    :cond_2f
    iget-object v4, v3, Lmns;->b:Lmnz;

    .line 170
    check-cast v4, Lfnp;

    iget v7, v4, Lfnp;->b:I

    const/4 v8, 0x1

    or-int/2addr v7, v8

    iput v7, v4, Lfnp;->b:I

    iput-object v2, v4, Lfnp;->e:Ljava/lang/String;

    move-object/from16 v4, v35

    .line 171
    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget v2, v5, Lfpy;->b:I

    iget v5, v5, Lfpy;->c:I

    if-eq v2, v5, :cond_33

    iget-object v2, v3, Lmns;->b:Lmnz;

    .line 172
    check-cast v2, Lfnp;

    iget-object v2, v2, Lfnp;->d:Lmoo;

    .line 173
    invoke-interface {v2}, Lmoo;->size()I

    move-result v2

    if-lez v2, :cond_33

    iget-object v2, v3, Lmns;->b:Lmnz;

    .line 174
    check-cast v2, Lfnp;

    iget-object v2, v2, Lfnp;->d:Lmoo;

    const/4 v3, 0x0

    .line 175
    invoke-interface {v2, v3}, Lmoo;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lfnt;

    iget-object v2, v2, Lfnt;->c:Lmof;

    .line 176
    invoke-static {v6, v2}, Lfpk;->b(Lfpw;Ljava/util/List;)Lfpy;

    move-result-object v2

    if-eqz v2, :cond_31

    iget-object v5, v0, Lfun;->k:Lful;

    if-eqz v5, :cond_30

    iget-object v5, v5, Lful;->a:Ljava/lang/String;

    move-object/from16 v6, p4

    .line 177
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_32

    goto :goto_12

    :cond_30
    move-object/from16 v6, p4

    :goto_12
    new-instance v5, Lful;

    move-object/from16 v7, v33

    .line 178
    invoke-direct {v5, v6, v2, v1, v7}, Lful;-><init>(Ljava/lang/String;Lfpy;Lfpy;Ljava/util/List;)V

    iput-object v5, v0, Lfun;->k:Lful;

    goto :goto_13

    :cond_31
    move-object/from16 v6, p4

    :cond_32
    move-object/from16 v7, v33

    goto :goto_13

    :cond_33
    move-object/from16 v6, p4

    move-object/from16 v7, v33

    const/4 v3, 0x0

    :goto_13
    add-int/lit8 v10, v10, 0x1

    move-object/from16 v2, p3

    move-object v3, v6

    move-object v1, v7

    move v15, v8

    move-object/from16 v5, v17

    move-wide/from16 v6, v20

    move-object/from16 v11, v22

    move-object/from16 v12, v25

    move-object/from16 v13, v26

    move-object/from16 v14, v29

    const/4 v9, 0x4

    move-object v8, v4

    move-object/from16 v4, v30

    goto/16 :goto_3

    :cond_34
    move-object/from16 v30, v4

    move-object/from16 v17, v5

    move-wide/from16 v20, v6

    move-object v4, v8

    move-object/from16 v22, v11

    move-object/from16 v25, v12

    move-object/from16 v26, v13

    const/4 v2, -0x1

    move-object v6, v3

    const/4 v3, 0x0

    .line 179
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_41

    sget-object v1, Lfun;->a:Llph;

    invoke-virtual {v1}, Llpf;->m()Lloq;

    move-result-object v1

    const/16 v5, 0x19c

    move-object/from16 v8, v22

    move-object/from16 v9, v25

    move-object/from16 v7, v26

    .line 180
    invoke-interface {v1, v8, v9, v5, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v1

    check-cast v1, Llpe;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v5

    const-string v10, "Found %d text selections."

    invoke-interface {v1, v10, v5}, Llpe;->t(Ljava/lang/String;I)V

    .line 181
    invoke-virtual/range {v30 .. v30}, Lnzn;->J()Z

    move-result v1

    if-eqz v1, :cond_40

    .line 182
    sget v1, Lfpk;->a:I

    move v1, v3

    move-wide/from16 v10, v18

    .line 183
    :goto_14
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v5

    if-ge v1, v5, :cond_3c

    .line 184
    invoke-interface {v4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lmns;

    iget-object v12, v5, Lmns;->b:Lmnz;

    .line 185
    check-cast v12, Lfnp;

    iget-object v12, v12, Lfnp;->d:Lmoo;

    invoke-static {v12}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v12

    .line 186
    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v12

    move-wide/from16 v13, v18

    :goto_15
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_3a

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lfnt;

    iget-object v3, v5, Lmns;->b:Lmnz;

    .line 187
    check-cast v3, Lfnp;

    iget-object v3, v3, Lfnp;->c:Lmoo;

    invoke-static {v3}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v3

    .line 188
    invoke-virtual/range {v30 .. v30}, Lnzn;->J()Z

    move-result v16

    const-wide/high16 v22, -0x4010000000000000L    # -1.0

    move-object/from16 p2, v5

    if-nez v16, :cond_36

    :cond_35
    move-object/from16 p3, v12

    move-object/from16 v12, v30

    goto :goto_17

    :cond_36
    new-instance v5, Landroid/graphics/RectF;

    .line 189
    invoke-direct {v5}, Landroid/graphics/RectF;-><init>()V

    iget-object v15, v15, Lfnt;->c:Lmof;

    .line 190
    invoke-interface {v15}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v15

    :goto_16
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_35

    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Ljava/lang/Integer;

    move-object/from16 p3, v12

    .line 191
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Integer;->intValue()I

    move-result v12

    invoke-interface {v3, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lfow;

    iget-object v12, v12, Lfow;->c:Lfpg;

    if-nez v12, :cond_37

    .line 192
    sget-object v12, Lfpg;->a:Lfpg;

    .line 193
    :cond_37
    invoke-static {v12, v5}, Ldor;->Y(Lfpg;Landroid/graphics/RectF;)V

    move-object/from16 v12, v30

    .line 194
    invoke-virtual {v12, v5}, Lnzn;->I(Landroid/graphics/RectF;)D

    move-result-wide v24

    cmpl-double v16, v24, v18

    if-ltz v16, :cond_38

    cmpl-double v16, v24, v22

    if-lez v16, :cond_38

    move-wide/from16 v22, v24

    :cond_38
    move-object/from16 v30, v12

    move-object/from16 v12, p3

    goto :goto_16

    :goto_17
    cmpl-double v3, v22, v13

    if-lez v3, :cond_39

    move-wide/from16 v13, v22

    :cond_39
    move-object/from16 v5, p2

    move-object/from16 v30, v12

    const/4 v3, 0x0

    move-object/from16 v12, p3

    goto :goto_15

    :cond_3a
    move-object/from16 v12, v30

    cmpl-double v3, v13, v18

    if-lez v3, :cond_3b

    cmpl-double v3, v13, v10

    if-lez v3, :cond_3b

    move v2, v1

    move-wide v10, v13

    :cond_3b
    add-int/lit8 v1, v1, 0x1

    move-object/from16 v30, v12

    const/4 v3, 0x0

    goto/16 :goto_14

    :cond_3c
    if-gez v2, :cond_3d

    goto :goto_19

    :cond_3d
    const/4 v14, 0x0

    .line 195
    :goto_18
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v1

    if-ge v14, v1, :cond_40

    .line 196
    invoke-interface {v4, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lmns;

    if-eq v2, v14, :cond_3f

    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 197
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_3e

    .line 198
    invoke-virtual {v1}, Lmns;->o()V

    :cond_3e
    iget-object v1, v1, Lmns;->b:Lmnz;

    .line 199
    check-cast v1, Lfnp;

    sget-object v3, Lfnp;->a:Lfnp;

    .line 200
    invoke-static {}, Lfnp;->emptyProtobufList()Lmoo;

    move-result-object v3

    iput-object v3, v1, Lfnp;->d:Lmoo;

    :cond_3f
    add-int/lit8 v14, v14, 0x1

    goto :goto_18

    .line 201
    :cond_40
    :goto_19
    new-instance v1, Lfum;

    invoke-direct {v1}, Lfum;-><init>()V

    .line 202
    invoke-static {v4, v1}, Lhie;->S(Ljava/util/List;Lkza;)Ljava/util/List;

    move-result-object v1

    move-object/from16 v2, v17

    .line 203
    invoke-virtual {v2, v1}, Lmns;->v(Ljava/lang/Iterable;)V

    goto :goto_1a

    :cond_41
    move-object/from16 v2, v17

    move-object/from16 v8, v22

    move-object/from16 v9, v25

    move-object/from16 v7, v26

    :goto_1a
    sget-object v1, Lfun;->a:Llph;

    invoke-virtual {v1}, Llpf;->l()Lloq;

    move-result-object v1

    const/16 v3, 0x1a6

    .line 204
    invoke-interface {v1, v8, v9, v3, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v1

    check-cast v1, Llpe;

    const-string v3, "Extracted content - end."

    invoke-interface {v1, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 205
    invoke-virtual {v2}, Lmns;->j()Lmnz;

    move-result-object v1

    check-cast v1, Lfnq;

    .line 206
    sget-object v2, Lfmz;->a:Lfmz;

    .line 207
    invoke-virtual {v2}, Lmnz;->createBuilder()Lmns;

    move-result-object v2

    .line 208
    invoke-static {v1}, Lftc;->h(Lfnq;)Lfnd;

    move-result-object v3

    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 209
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    move-result v4

    if-nez v4, :cond_42

    .line 210
    invoke-virtual {v2}, Lmns;->o()V

    :cond_42
    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 211
    check-cast v4, Lfmz;

    .line 212
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v3, v4, Lfmz;->d:Ljava/lang/Object;

    const/4 v3, 0x4

    iput v3, v4, Lfmz;->c:I

    .line 213
    invoke-virtual/range {p1 .. p1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    move-result-object v3

    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 214
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    move-result v4

    if-nez v4, :cond_43

    .line 215
    invoke-virtual {v2}, Lmns;->o()V

    :cond_43
    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 216
    move-object v5, v4

    check-cast v5, Lfmz;

    .line 217
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v7, v5, Lfmz;->b:I

    or-int/lit8 v7, v7, 0x8

    iput v7, v5, Lfmz;->b:I

    iput-object v3, v5, Lfmz;->g:Ljava/lang/String;

    .line 218
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_44

    .line 219
    invoke-virtual {v2}, Lmns;->o()V

    :cond_44
    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 220
    move-object v4, v3

    check-cast v4, Lfmz;

    iget v5, v4, Lfmz;->b:I

    const/4 v7, 0x2

    or-int/2addr v5, v7

    iput v5, v4, Lfmz;->b:I

    iput-object v6, v4, Lfmz;->e:Ljava/lang/String;

    .line 221
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    move-result v3

    if-nez v3, :cond_45

    .line 222
    invoke-virtual {v2}, Lmns;->o()V

    :cond_45
    iget-object v3, v2, Lmns;->b:Lmnz;

    .line 223
    check-cast v3, Lfmz;

    iget v4, v3, Lfmz;->b:I

    const/4 v5, 0x4

    or-int/2addr v4, v5

    iput v4, v3, Lfmz;->b:I

    move-wide/from16 v4, v20

    iput-wide v4, v3, Lfmz;->f:J

    .line 224
    invoke-virtual {v2}, Lmns;->j()Lmnz;

    move-result-object v2

    check-cast v2, Lfmz;

    iget-object v2, v0, Lfun;->g:Ljava/util/Set;

    .line 225
    invoke-interface {v2}, Ljava/util/Set;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_47

    .line 226
    invoke-virtual {v1}, Lmnz;->toBuilder()Lmns;

    move-result-object v1

    iget-object v0, v0, Lfun;->g:Ljava/util/Set;

    check-cast v0, Llmi;

    .line 227
    invoke-virtual {v0}, Llmi;->br()Llnq;

    move-result-object v0

    .line 228
    :goto_1b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_46

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lboz;

    .line 229
    invoke-interface {v2}, Lboz;->a()V

    goto :goto_1b

    .line 230
    :cond_46
    invoke-static {v1}, Lwq;->l(Lmns;)Lfnk;

    move-result-object v0

    return-object v0

    .line 231
    :cond_47
    new-instance v0, Lfnk;

    invoke-direct {v0, v1}, Lfnk;-><init>(Lfnq;)V

    return-object v0
.end method
