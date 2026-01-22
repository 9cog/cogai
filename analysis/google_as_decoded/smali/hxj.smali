.class public final Lhxj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lhwb;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Liet;

.field public final c:Lkzi;

.field public final d:Liba;

.field public final e:Ljava/util/concurrent/Executor;

.field public final f:Lkzi;

.field public final g:Lkzi;

.field public final h:Llzc;

.field public final i:Lizc;

.field public final j:Lizc;

.field public final k:Lnzn;

.field private final l:Ljava/util/List;

.field private final m:Lggp;

.field private final n:Lnzn;


# direct methods
.method public constructor <init>(Landroid/content/Context;Liet;Liba;Ljava/util/concurrent/Executor;Ljava/util/List;Lkzi;Lnzn;Lkzi;Lkzi;Lnzn;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lggp;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1, v1}, Lggp;-><init>([B[B)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lhxj;->m:Lggp;

    .line 11
    .line 12
    iput-object p1, p0, Lhxj;->a:Landroid/content/Context;

    .line 13
    .line 14
    iput-object p2, p0, Lhxj;->b:Liet;

    .line 15
    .line 16
    iput-object p5, p0, Lhxj;->l:Ljava/util/List;

    .line 17
    .line 18
    iput-object p6, p0, Lhxj;->c:Lkzi;

    .line 19
    .line 20
    iput-object p4, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 21
    .line 22
    iput-object p3, p0, Lhxj;->d:Liba;

    .line 23
    .line 24
    iput-object p7, p0, Lhxj;->k:Lnzn;

    .line 25
    .line 26
    iput-object p8, p0, Lhxj;->f:Lkzi;

    .line 27
    .line 28
    iput-object p9, p0, Lhxj;->g:Lkzi;

    .line 29
    .line 30
    iput-object p10, p0, Lhxj;->n:Lnzn;

    .line 31
    .line 32
    new-instance p2, Lhwt;

    .line 33
    .line 34
    const/4 p3, 0x2

    .line 35
    invoke-direct {p2, p3}, Lhwt;-><init>(I)V

    .line 36
    .line 37
    .line 38
    iput-object p2, p0, Lhxj;->h:Llzc;

    .line 39
    .line 40
    invoke-static {p4}, Lizc;->j(Ljava/util/concurrent/Executor;)Lizc;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    iput-object p2, p0, Lhxj;->j:Lizc;

    .line 45
    .line 46
    new-instance p2, Lhxg;

    .line 47
    .line 48
    invoke-direct {p2, p9, p1}, Lhxg;-><init>(Lkzi;Landroid/content/Context;)V

    .line 49
    .line 50
    .line 51
    new-instance p1, Lizc;

    .line 52
    .line 53
    invoke-direct {p1, p4, p2}, Lizc;-><init>(Ljava/util/concurrent/Executor;Ligh;)V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, Lhxj;->i:Lizc;

    .line 57
    .line 58
    return-void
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

.method public static k(Ljava/lang/String;JJLjava/lang/String;Lmmm;Z)Lhue;
    .locals 4

    .line 1
    sget-object v0, Lhue;->a:Lhue;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lmnu;

    .line 8
    .line 9
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 10
    .line 11
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lmns;->o()V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v1, v0, Lmnu;->b:Lmnz;

    .line 21
    .line 22
    check-cast v1, Lhue;

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    iget v2, v1, Lhue;->b:I

    .line 28
    .line 29
    or-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    iput v2, v1, Lhue;->b:I

    .line 32
    .line 33
    iput-object p0, v1, Lhue;->c:Ljava/lang/String;

    .line 34
    .line 35
    long-to-int p0, p1

    .line 36
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 37
    .line 38
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_1

    .line 43
    .line 44
    invoke-virtual {v0}, Lmns;->o()V

    .line 45
    .line 46
    .line 47
    :cond_1
    iget-object v1, v0, Lmnu;->b:Lmnz;

    .line 48
    .line 49
    check-cast v1, Lhue;

    .line 50
    .line 51
    iget v2, v1, Lhue;->b:I

    .line 52
    .line 53
    or-int/lit8 v2, v2, 0x4

    .line 54
    .line 55
    iput v2, v1, Lhue;->b:I

    .line 56
    .line 57
    iput p0, v1, Lhue;->e:I

    .line 58
    .line 59
    iget-object p0, v0, Lmns;->b:Lmnz;

    .line 60
    .line 61
    invoke-virtual {p0}, Lmnz;->isMutable()Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    if-nez p0, :cond_2

    .line 66
    .line 67
    invoke-virtual {v0}, Lmns;->o()V

    .line 68
    .line 69
    .line 70
    :cond_2
    iget-object p0, v0, Lmnu;->b:Lmnz;

    .line 71
    .line 72
    check-cast p0, Lhue;

    .line 73
    .line 74
    iget v1, p0, Lhue;->b:I

    .line 75
    .line 76
    or-int/lit8 v1, v1, 0x20

    .line 77
    .line 78
    iput v1, p0, Lhue;->b:I

    .line 79
    .line 80
    iput-boolean p7, p0, Lhue;->h:Z

    .line 81
    .line 82
    const-wide/16 v1, 0x0

    .line 83
    .line 84
    cmp-long p0, p3, v1

    .line 85
    .line 86
    if-lez p0, :cond_4

    .line 87
    .line 88
    iget-object p0, v0, Lmns;->b:Lmnz;

    .line 89
    .line 90
    invoke-virtual {p0}, Lmnz;->isMutable()Z

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    if-nez p0, :cond_3

    .line 95
    .line 96
    invoke-virtual {v0}, Lmns;->o()V

    .line 97
    .line 98
    .line 99
    :cond_3
    long-to-int p0, p3

    .line 100
    iget-object p7, v0, Lmnu;->b:Lmnz;

    .line 101
    .line 102
    check-cast p7, Lhue;

    .line 103
    .line 104
    iget v1, p7, Lhue;->b:I

    .line 105
    .line 106
    or-int/lit8 v1, v1, 0x8

    .line 107
    .line 108
    iput v1, p7, Lhue;->b:I

    .line 109
    .line 110
    iput p0, p7, Lhue;->f:I

    .line 111
    .line 112
    :cond_4
    const-wide/32 v1, 0x7fffffff

    .line 113
    .line 114
    .line 115
    cmp-long p0, p1, v1

    .line 116
    .line 117
    if-gtz p0, :cond_5

    .line 118
    .line 119
    cmp-long p0, p3, v1

    .line 120
    .line 121
    if-lez p0, :cond_8

    .line 122
    .line 123
    :cond_5
    sget-object p0, Lhuh;->b:Lmnx;

    .line 124
    .line 125
    sget-object p7, Lhuh;->a:Lhuh;

    .line 126
    .line 127
    invoke-virtual {p7}, Lmnz;->createBuilder()Lmns;

    .line 128
    .line 129
    .line 130
    move-result-object p7

    .line 131
    iget-object v1, p7, Lmns;->b:Lmnz;

    .line 132
    .line 133
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-nez v1, :cond_6

    .line 138
    .line 139
    invoke-virtual {p7}, Lmns;->o()V

    .line 140
    .line 141
    .line 142
    :cond_6
    iget-object v1, p7, Lmns;->b:Lmnz;

    .line 143
    .line 144
    move-object v2, v1

    .line 145
    check-cast v2, Lhuh;

    .line 146
    .line 147
    iget v3, v2, Lhuh;->c:I

    .line 148
    .line 149
    or-int/lit8 v3, v3, 0x1

    .line 150
    .line 151
    iput v3, v2, Lhuh;->c:I

    .line 152
    .line 153
    iput-wide p1, v2, Lhuh;->d:J

    .line 154
    .line 155
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 156
    .line 157
    .line 158
    move-result p1

    .line 159
    if-nez p1, :cond_7

    .line 160
    .line 161
    invoke-virtual {p7}, Lmns;->o()V

    .line 162
    .line 163
    .line 164
    :cond_7
    iget-object p1, p7, Lmns;->b:Lmnz;

    .line 165
    .line 166
    check-cast p1, Lhuh;

    .line 167
    .line 168
    iget p2, p1, Lhuh;->c:I

    .line 169
    .line 170
    or-int/lit8 p2, p2, 0x2

    .line 171
    .line 172
    iput p2, p1, Lhuh;->c:I

    .line 173
    .line 174
    iput-wide p3, p1, Lhuh;->e:J

    .line 175
    .line 176
    invoke-virtual {p7}, Lmns;->j()Lmnz;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    check-cast p1, Lhuh;

    .line 181
    .line 182
    invoke-virtual {v0, p0, p1}, Lmnu;->as(Lmic;Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    :cond_8
    if-eqz p5, :cond_a

    .line 186
    .line 187
    iget-object p0, v0, Lmns;->b:Lmnz;

    .line 188
    .line 189
    invoke-virtual {p0}, Lmnz;->isMutable()Z

    .line 190
    .line 191
    .line 192
    move-result p0

    .line 193
    if-nez p0, :cond_9

    .line 194
    .line 195
    invoke-virtual {v0}, Lmns;->o()V

    .line 196
    .line 197
    .line 198
    :cond_9
    iget-object p0, v0, Lmnu;->b:Lmnz;

    .line 199
    .line 200
    check-cast p0, Lhue;

    .line 201
    .line 202
    iget p1, p0, Lhue;->b:I

    .line 203
    .line 204
    or-int/lit8 p1, p1, 0x2

    .line 205
    .line 206
    iput p1, p0, Lhue;->b:I

    .line 207
    .line 208
    iput-object p5, p0, Lhue;->d:Ljava/lang/String;

    .line 209
    .line 210
    :cond_a
    if-eqz p6, :cond_c

    .line 211
    .line 212
    iget-object p0, v0, Lmns;->b:Lmnz;

    .line 213
    .line 214
    invoke-virtual {p0}, Lmnz;->isMutable()Z

    .line 215
    .line 216
    .line 217
    move-result p0

    .line 218
    if-nez p0, :cond_b

    .line 219
    .line 220
    invoke-virtual {v0}, Lmns;->o()V

    .line 221
    .line 222
    .line 223
    :cond_b
    iget-object p0, v0, Lmnu;->b:Lmnz;

    .line 224
    .line 225
    check-cast p0, Lhue;

    .line 226
    .line 227
    iput-object p6, p0, Lhue;->g:Lmmm;

    .line 228
    .line 229
    iget p1, p0, Lhue;->b:I

    .line 230
    .line 231
    or-int/lit8 p1, p1, 0x10

    .line 232
    .line 233
    iput p1, p0, Lhue;->b:I

    .line 234
    .line 235
    :cond_c
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 236
    .line 237
    .line 238
    move-result-object p0

    .line 239
    check-cast p0, Lhue;

    .line 240
    .line 241
    return-object p0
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
.end method

.method public static l(Lhug;)Llwo;
    .locals 5

    .line 1
    sget-object v0, Llwo;->a:Llwo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lhug;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 10
    .line 11
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lmns;->o()V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 21
    .line 22
    move-object v3, v2

    .line 23
    check-cast v3, Llwo;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    iget v4, v3, Llwo;->b:I

    .line 29
    .line 30
    or-int/lit8 v4, v4, 0x1

    .line 31
    .line 32
    iput v4, v3, Llwo;->b:I

    .line 33
    .line 34
    iput-object v1, v3, Llwo;->c:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v1, p0, Lhug;->d:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-nez v2, :cond_1

    .line 43
    .line 44
    invoke-virtual {v0}, Lmns;->o()V

    .line 45
    .line 46
    .line 47
    :cond_1
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 48
    .line 49
    move-object v3, v2

    .line 50
    check-cast v3, Llwo;

    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    iget v4, v3, Llwo;->b:I

    .line 56
    .line 57
    or-int/lit8 v4, v4, 0x4

    .line 58
    .line 59
    iput v4, v3, Llwo;->b:I

    .line 60
    .line 61
    iput-object v1, v3, Llwo;->e:Ljava/lang/String;

    .line 62
    .line 63
    iget v1, p0, Lhug;->f:I

    .line 64
    .line 65
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-nez v2, :cond_2

    .line 70
    .line 71
    invoke-virtual {v0}, Lmns;->o()V

    .line 72
    .line 73
    .line 74
    :cond_2
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 75
    .line 76
    check-cast v2, Llwo;

    .line 77
    .line 78
    iget v3, v2, Llwo;->b:I

    .line 79
    .line 80
    or-int/lit8 v3, v3, 0x2

    .line 81
    .line 82
    iput v3, v2, Llwo;->b:I

    .line 83
    .line 84
    iput v1, v2, Llwo;->d:I

    .line 85
    .line 86
    iget-object v1, p0, Lhug;->h:Lmoo;

    .line 87
    .line 88
    invoke-interface {v1}, Lmoo;->size()I

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 93
    .line 94
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    if-nez v2, :cond_3

    .line 99
    .line 100
    invoke-virtual {v0}, Lmns;->o()V

    .line 101
    .line 102
    .line 103
    :cond_3
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 104
    .line 105
    move-object v3, v2

    .line 106
    check-cast v3, Llwo;

    .line 107
    .line 108
    iget v4, v3, Llwo;->b:I

    .line 109
    .line 110
    or-int/lit8 v4, v4, 0x8

    .line 111
    .line 112
    iput v4, v3, Llwo;->b:I

    .line 113
    .line 114
    iput v1, v3, Llwo;->f:I

    .line 115
    .line 116
    iget-object v1, p0, Lhug;->j:Ljava/lang/String;

    .line 117
    .line 118
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    if-nez v2, :cond_4

    .line 123
    .line 124
    invoke-virtual {v0}, Lmns;->o()V

    .line 125
    .line 126
    .line 127
    :cond_4
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 128
    .line 129
    move-object v3, v2

    .line 130
    check-cast v3, Llwo;

    .line 131
    .line 132
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    iget v4, v3, Llwo;->b:I

    .line 136
    .line 137
    or-int/lit16 v4, v4, 0x80

    .line 138
    .line 139
    iput v4, v3, Llwo;->b:I

    .line 140
    .line 141
    iput-object v1, v3, Llwo;->j:Ljava/lang/String;

    .line 142
    .line 143
    iget-wide v3, p0, Lhug;->i:J

    .line 144
    .line 145
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 146
    .line 147
    .line 148
    move-result p0

    .line 149
    if-nez p0, :cond_5

    .line 150
    .line 151
    invoke-virtual {v0}, Lmns;->o()V

    .line 152
    .line 153
    .line 154
    :cond_5
    iget-object p0, v0, Lmns;->b:Lmnz;

    .line 155
    .line 156
    check-cast p0, Llwo;

    .line 157
    .line 158
    iget v1, p0, Llwo;->b:I

    .line 159
    .line 160
    or-int/lit8 v1, v1, 0x40

    .line 161
    .line 162
    iput v1, p0, Llwo;->b:I

    .line 163
    .line 164
    iput-wide v3, p0, Llwo;->i:J

    .line 165
    .line 166
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    check-cast p0, Llwo;

    .line 171
    .line 172
    return-object p0
    .line 173
    .line 174
.end method

.method public static p(Lhvj;)Lkzi;
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lhvj;->t:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {p0}, Lkzi;->h(Ljava/lang/Object;)Lkzi;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object p0, Lkyi;->a:Lkyi;

    .line 11
    .line 12
    :goto_0
    return-object p0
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

.method public static q(Lnzn;Landroid/net/Uri;Ljava/lang/String;)Ljava/util/List;
    .locals 8

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lnzn;->i(Landroid/net/Uri;)Ljava/lang/Iterable;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_7

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroid/net/Uri;

    .line 25
    .line 26
    invoke-virtual {p0, v1}, Lnzn;->p(Landroid/net/Uri;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    invoke-static {p0, v1, p2}, Lhxj;->q(Lnzn;Landroid/net/Uri;Ljava/lang/String;)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {v1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    if-eqz v2, :cond_0

    .line 45
    .line 46
    invoke-virtual {p0, v1}, Lnzn;->h(Landroid/net/Uri;)J

    .line 47
    .line 48
    .line 49
    move-result-wide v3

    .line 50
    sget-object v5, Lhue;->a:Lhue;

    .line 51
    .line 52
    invoke-virtual {v5}, Lmnz;->createBuilder()Lmns;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    check-cast v5, Lmnu;

    .line 57
    .line 58
    const-string v6, ""

    .line 59
    .line 60
    invoke-virtual {v2, p2, v6}, Ljava/lang/String;->replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    iget-object v6, v5, Lmns;->b:Lmnz;

    .line 65
    .line 66
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    if-nez v6, :cond_2

    .line 71
    .line 72
    invoke-virtual {v5}, Lmns;->o()V

    .line 73
    .line 74
    .line 75
    :cond_2
    iget-object v6, v5, Lmnu;->b:Lmnz;

    .line 76
    .line 77
    check-cast v6, Lhue;

    .line 78
    .line 79
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    iget v7, v6, Lhue;->b:I

    .line 83
    .line 84
    or-int/lit8 v7, v7, 0x1

    .line 85
    .line 86
    iput v7, v6, Lhue;->b:I

    .line 87
    .line 88
    iput-object v2, v6, Lhue;->c:Ljava/lang/String;

    .line 89
    .line 90
    long-to-int v2, v3

    .line 91
    iget-object v6, v5, Lmns;->b:Lmnz;

    .line 92
    .line 93
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    if-nez v6, :cond_3

    .line 98
    .line 99
    invoke-virtual {v5}, Lmns;->o()V

    .line 100
    .line 101
    .line 102
    :cond_3
    iget-object v6, v5, Lmnu;->b:Lmnz;

    .line 103
    .line 104
    check-cast v6, Lhue;

    .line 105
    .line 106
    iget v7, v6, Lhue;->b:I

    .line 107
    .line 108
    or-int/lit8 v7, v7, 0x4

    .line 109
    .line 110
    iput v7, v6, Lhue;->b:I

    .line 111
    .line 112
    iput v2, v6, Lhue;->e:I

    .line 113
    .line 114
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    iget-object v2, v5, Lmns;->b:Lmnz;

    .line 119
    .line 120
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    if-nez v2, :cond_4

    .line 125
    .line 126
    invoke-virtual {v5}, Lmns;->o()V

    .line 127
    .line 128
    .line 129
    :cond_4
    iget-object v2, v5, Lmnu;->b:Lmnz;

    .line 130
    .line 131
    check-cast v2, Lhue;

    .line 132
    .line 133
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    iget v6, v2, Lhue;->b:I

    .line 137
    .line 138
    or-int/lit8 v6, v6, 0x2

    .line 139
    .line 140
    iput v6, v2, Lhue;->b:I

    .line 141
    .line 142
    iput-object v1, v2, Lhue;->d:Ljava/lang/String;

    .line 143
    .line 144
    const-wide/32 v1, 0x7fffffff

    .line 145
    .line 146
    .line 147
    cmp-long v1, v3, v1

    .line 148
    .line 149
    if-lez v1, :cond_6

    .line 150
    .line 151
    sget-object v1, Lhuh;->b:Lmnx;

    .line 152
    .line 153
    sget-object v2, Lhuh;->a:Lhuh;

    .line 154
    .line 155
    invoke-virtual {v2}, Lmnz;->createBuilder()Lmns;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    iget-object v6, v2, Lmns;->b:Lmnz;

    .line 160
    .line 161
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 162
    .line 163
    .line 164
    move-result v6

    .line 165
    if-nez v6, :cond_5

    .line 166
    .line 167
    invoke-virtual {v2}, Lmns;->o()V

    .line 168
    .line 169
    .line 170
    :cond_5
    iget-object v6, v2, Lmns;->b:Lmnz;

    .line 171
    .line 172
    check-cast v6, Lhuh;

    .line 173
    .line 174
    iget v7, v6, Lhuh;->c:I

    .line 175
    .line 176
    or-int/lit8 v7, v7, 0x1

    .line 177
    .line 178
    iput v7, v6, Lhuh;->c:I

    .line 179
    .line 180
    iput-wide v3, v6, Lhuh;->d:J

    .line 181
    .line 182
    invoke-virtual {v2}, Lmns;->j()Lmnz;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    check-cast v2, Lhuh;

    .line 187
    .line 188
    invoke-virtual {v5, v1, v2}, Lmnu;->as(Lmic;Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    :cond_6
    invoke-virtual {v5}, Lmns;->j()Lmnz;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    check-cast v1, Lhue;

    .line 196
    .line 197
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    goto/16 :goto_0

    .line 201
    .line 202
    :cond_7
    return-object v0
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

.method public static r(Lhvj;Lkzi;Ljava/lang/String;IZZLiba;Ljava/util/concurrent/Executor;Lnzn;)Lman;
    .locals 15

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v1, p2

    .line 3
    .line 4
    move/from16 v2, p3

    .line 5
    .line 6
    move/from16 v3, p5

    .line 7
    .line 8
    move-object/from16 v4, p6

    .line 9
    .line 10
    move-object/from16 v5, p7

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-static {v0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_0
    sget-object v6, Lhug;->a:Lhug;

    .line 21
    .line 22
    invoke-virtual {v6}, Lmnz;->createBuilder()Lmns;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    iget-object v7, v0, Lhvj;->d:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v8, v6, Lmns;->b:Lmnz;

    .line 29
    .line 30
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    .line 31
    .line 32
    .line 33
    move-result v8

    .line 34
    if-nez v8, :cond_1

    .line 35
    .line 36
    invoke-virtual {v6}, Lmns;->o()V

    .line 37
    .line 38
    .line 39
    :cond_1
    iget-object v8, v6, Lmns;->b:Lmnz;

    .line 40
    .line 41
    move-object v9, v8

    .line 42
    check-cast v9, Lhug;

    .line 43
    .line 44
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    iget v10, v9, Lhug;->b:I

    .line 48
    .line 49
    const/4 v11, 0x1

    .line 50
    or-int/2addr v10, v11

    .line 51
    iput v10, v9, Lhug;->b:I

    .line 52
    .line 53
    iput-object v7, v9, Lhug;->c:Ljava/lang/String;

    .line 54
    .line 55
    iget-object v7, v0, Lhvj;->e:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    .line 58
    .line 59
    .line 60
    move-result v8

    .line 61
    if-nez v8, :cond_2

    .line 62
    .line 63
    invoke-virtual {v6}, Lmns;->o()V

    .line 64
    .line 65
    .line 66
    :cond_2
    iget-object v8, v6, Lmns;->b:Lmnz;

    .line 67
    .line 68
    move-object v9, v8

    .line 69
    check-cast v9, Lhug;

    .line 70
    .line 71
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    iget v10, v9, Lhug;->b:I

    .line 75
    .line 76
    const/4 v12, 0x2

    .line 77
    or-int/2addr v10, v12

    .line 78
    iput v10, v9, Lhug;->b:I

    .line 79
    .line 80
    iput-object v7, v9, Lhug;->d:Ljava/lang/String;

    .line 81
    .line 82
    iget v7, v0, Lhvj;->f:I

    .line 83
    .line 84
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    .line 85
    .line 86
    .line 87
    move-result v8

    .line 88
    if-nez v8, :cond_3

    .line 89
    .line 90
    invoke-virtual {v6}, Lmns;->o()V

    .line 91
    .line 92
    .line 93
    :cond_3
    iget-object v8, v6, Lmns;->b:Lmnz;

    .line 94
    .line 95
    check-cast v8, Lhug;

    .line 96
    .line 97
    iget v9, v8, Lhug;->b:I

    .line 98
    .line 99
    const/16 v10, 0x8

    .line 100
    .line 101
    or-int/2addr v9, v10

    .line 102
    iput v9, v8, Lhug;->b:I

    .line 103
    .line 104
    iput v7, v8, Lhug;->f:I

    .line 105
    .line 106
    iget-object v7, v0, Lhvj;->g:Lmmm;

    .line 107
    .line 108
    if-nez v7, :cond_4

    .line 109
    .line 110
    sget-object v7, Lmmm;->a:Lmmm;

    .line 111
    .line 112
    :cond_4
    iget-object v8, v6, Lmns;->b:Lmnz;

    .line 113
    .line 114
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    .line 115
    .line 116
    .line 117
    move-result v8

    .line 118
    if-nez v8, :cond_5

    .line 119
    .line 120
    invoke-virtual {v6}, Lmns;->o()V

    .line 121
    .line 122
    .line 123
    :cond_5
    iget-object v8, v6, Lmns;->b:Lmnz;

    .line 124
    .line 125
    move-object v9, v8

    .line 126
    check-cast v9, Lhug;

    .line 127
    .line 128
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    .line 130
    .line 131
    iput-object v7, v9, Lhug;->l:Lmmm;

    .line 132
    .line 133
    iget v7, v9, Lhug;->b:I

    .line 134
    .line 135
    or-int/lit16 v7, v7, 0x80

    .line 136
    .line 137
    iput v7, v9, Lhug;->b:I

    .line 138
    .line 139
    iget-wide v13, v0, Lhvj;->s:J

    .line 140
    .line 141
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    .line 142
    .line 143
    .line 144
    move-result v7

    .line 145
    if-nez v7, :cond_6

    .line 146
    .line 147
    invoke-virtual {v6}, Lmns;->o()V

    .line 148
    .line 149
    .line 150
    :cond_6
    iget-object v7, v6, Lmns;->b:Lmnz;

    .line 151
    .line 152
    move-object v8, v7

    .line 153
    check-cast v8, Lhug;

    .line 154
    .line 155
    iget v9, v8, Lhug;->b:I

    .line 156
    .line 157
    or-int/lit8 v9, v9, 0x20

    .line 158
    .line 159
    iput v9, v8, Lhug;->b:I

    .line 160
    .line 161
    iput-wide v13, v8, Lhug;->i:J

    .line 162
    .line 163
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 164
    .line 165
    .line 166
    move-result v7

    .line 167
    if-nez v7, :cond_7

    .line 168
    .line 169
    invoke-virtual {v6}, Lmns;->o()V

    .line 170
    .line 171
    .line 172
    :cond_7
    iget-object v7, v6, Lmns;->b:Lmnz;

    .line 173
    .line 174
    move-object v8, v7

    .line 175
    check-cast v8, Lhug;

    .line 176
    .line 177
    add-int/lit8 v9, v2, -0x1

    .line 178
    .line 179
    iput v9, v8, Lhug;->g:I

    .line 180
    .line 181
    iget v9, v8, Lhug;->b:I

    .line 182
    .line 183
    or-int/lit8 v9, v9, 0x10

    .line 184
    .line 185
    iput v9, v8, Lhug;->b:I

    .line 186
    .line 187
    iget-object v8, v0, Lhvj;->u:Lmoo;

    .line 188
    .line 189
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 190
    .line 191
    .line 192
    move-result v7

    .line 193
    if-nez v7, :cond_8

    .line 194
    .line 195
    invoke-virtual {v6}, Lmns;->o()V

    .line 196
    .line 197
    .line 198
    :cond_8
    iget-object v7, v6, Lmns;->b:Lmnz;

    .line 199
    .line 200
    check-cast v7, Lhug;

    .line 201
    .line 202
    iget-object v9, v7, Lhug;->k:Lmoo;

    .line 203
    .line 204
    invoke-interface {v9}, Lmoo;->c()Z

    .line 205
    .line 206
    .line 207
    move-result v13

    .line 208
    if-nez v13, :cond_9

    .line 209
    .line 210
    invoke-static {v9}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 211
    .line 212
    .line 213
    move-result-object v9

    .line 214
    iput-object v9, v7, Lhug;->k:Lmoo;

    .line 215
    .line 216
    :cond_9
    iget-object v7, v7, Lhug;->k:Lmoo;

    .line 217
    .line 218
    invoke-static {v8, v7}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual/range {p1 .. p1}, Lkzi;->e()Z

    .line 222
    .line 223
    .line 224
    move-result v7

    .line 225
    if-eqz v7, :cond_b

    .line 226
    .line 227
    invoke-virtual/range {p1 .. p1}, Lkzi;->b()Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v7

    .line 231
    iget-object v8, v6, Lmns;->b:Lmnz;

    .line 232
    .line 233
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    .line 234
    .line 235
    .line 236
    move-result v8

    .line 237
    if-nez v8, :cond_a

    .line 238
    .line 239
    invoke-virtual {v6}, Lmns;->o()V

    .line 240
    .line 241
    .line 242
    :cond_a
    iget-object v8, v6, Lmns;->b:Lmnz;

    .line 243
    .line 244
    check-cast v8, Lhug;

    .line 245
    .line 246
    iget v9, v8, Lhug;->b:I

    .line 247
    .line 248
    or-int/lit8 v9, v9, 0x40

    .line 249
    .line 250
    iput v9, v8, Lhug;->b:I

    .line 251
    .line 252
    check-cast v7, Ljava/lang/String;

    .line 253
    .line 254
    iput-object v7, v8, Lhug;->j:Ljava/lang/String;

    .line 255
    .line 256
    :cond_b
    const/4 v7, 0x4

    .line 257
    if-eqz v1, :cond_d

    .line 258
    .line 259
    iget-object v8, v6, Lmns;->b:Lmnz;

    .line 260
    .line 261
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    .line 262
    .line 263
    .line 264
    move-result v8

    .line 265
    if-nez v8, :cond_c

    .line 266
    .line 267
    invoke-virtual {v6}, Lmns;->o()V

    .line 268
    .line 269
    .line 270
    :cond_c
    iget-object v8, v6, Lmns;->b:Lmnz;

    .line 271
    .line 272
    check-cast v8, Lhug;

    .line 273
    .line 274
    iget v9, v8, Lhug;->b:I

    .line 275
    .line 276
    or-int/2addr v9, v7

    .line 277
    iput v9, v8, Lhug;->b:I

    .line 278
    .line 279
    iput-object v1, v8, Lhug;->e:Ljava/lang/String;

    .line 280
    .line 281
    :cond_d
    iget v1, v0, Lhvj;->b:I

    .line 282
    .line 283
    and-int/lit8 v1, v1, 0x20

    .line 284
    .line 285
    if-eqz v1, :cond_10

    .line 286
    .line 287
    iget-object v1, v0, Lhvj;->h:Lmmm;

    .line 288
    .line 289
    if-nez v1, :cond_e

    .line 290
    .line 291
    sget-object v1, Lmmm;->a:Lmmm;

    .line 292
    .line 293
    :cond_e
    iget-object v8, v6, Lmns;->b:Lmnz;

    .line 294
    .line 295
    invoke-virtual {v8}, Lmnz;->isMutable()Z

    .line 296
    .line 297
    .line 298
    move-result v8

    .line 299
    if-nez v8, :cond_f

    .line 300
    .line 301
    invoke-virtual {v6}, Lmns;->o()V

    .line 302
    .line 303
    .line 304
    :cond_f
    iget-object v8, v6, Lmns;->b:Lmnz;

    .line 305
    .line 306
    check-cast v8, Lhug;

    .line 307
    .line 308
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 309
    .line 310
    .line 311
    iput-object v1, v8, Lhug;->m:Lmmm;

    .line 312
    .line 313
    iget v1, v8, Lhug;->b:I

    .line 314
    .line 315
    or-int/lit16 v1, v1, 0x100

    .line 316
    .line 317
    iput v1, v8, Lhug;->b:I

    .line 318
    .line 319
    :cond_10
    iget-object v1, v0, Lhvj;->o:Lmoo;

    .line 320
    .line 321
    sget-object v8, Lmai;->a:Lman;

    .line 322
    .line 323
    const/4 v8, 0x3

    .line 324
    if-eq v2, v12, :cond_11

    .line 325
    .line 326
    iget-object v2, v4, Liba;->d:Lhzv;

    .line 327
    .line 328
    iget-object v3, v0, Lhvj;->o:Lmoo;

    .line 329
    .line 330
    invoke-static {v3}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 331
    .line 332
    .line 333
    move-result-object v3

    .line 334
    invoke-static {v3}, Lihe;->d(Lman;)Lihe;

    .line 335
    .line 336
    .line 337
    move-result-object v3

    .line 338
    new-instance v4, Lhzh;

    .line 339
    .line 340
    invoke-direct {v4, p0, v8}, Lhzh;-><init>(Ljava/lang/Object;I)V

    .line 341
    .line 342
    .line 343
    iget-object v0, v2, Lhzv;->e:Ljava/util/concurrent/Executor;

    .line 344
    .line 345
    invoke-virtual {v3, v4, v0}, Lihe;->e(Lkza;Ljava/util/concurrent/Executor;)Lihe;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    new-instance v3, Lhyt;

    .line 350
    .line 351
    const/16 v4, 0xa

    .line 352
    .line 353
    invoke-direct {v3, v2, v4}, Lhyt;-><init>(Ljava/lang/Object;I)V

    .line 354
    .line 355
    .line 356
    iget-object v4, v2, Lhzv;->e:Ljava/util/concurrent/Executor;

    .line 357
    .line 358
    invoke-virtual {v0, v3, v4}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 359
    .line 360
    .line 361
    move-result-object v3

    .line 362
    new-instance v4, Lhyt;

    .line 363
    .line 364
    const/16 v9, 0xb

    .line 365
    .line 366
    invoke-direct {v4, v0, v9}, Lhyt;-><init>(Ljava/lang/Object;I)V

    .line 367
    .line 368
    .line 369
    iget-object v0, v2, Lhzv;->e:Ljava/util/concurrent/Executor;

    .line 370
    .line 371
    invoke-virtual {v3, v4, v0}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    invoke-static {v0}, Lihe;->d(Lman;)Lihe;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    new-instance v2, Lhwj;

    .line 380
    .line 381
    invoke-direct {v2, v1, v6, v10}, Lhwj;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v0, v2, v5}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    goto/16 :goto_0

    .line 389
    .line 390
    :cond_11
    iget-boolean v2, v0, Lhvj;->n:Z

    .line 391
    .line 392
    if-eqz v2, :cond_13

    .line 393
    .line 394
    invoke-static {v11}, Lhgz;->aa(Z)V

    .line 395
    .line 396
    .line 397
    iget-object v2, v4, Liba;->b:Landroid/content/Context;

    .line 398
    .line 399
    iget-object v9, v4, Liba;->i:Lkzi;

    .line 400
    .line 401
    invoke-static {v2, v9, p0}, Lhjl;->j(Landroid/content/Context;Lkzi;Lhvj;)Landroid/net/Uri;

    .line 402
    .line 403
    .line 404
    move-result-object v2

    .line 405
    invoke-virtual {v2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v2

    .line 409
    iget-object v9, v6, Lmns;->b:Lmnz;

    .line 410
    .line 411
    invoke-virtual {v9}, Lmnz;->isMutable()Z

    .line 412
    .line 413
    .line 414
    move-result v9

    .line 415
    if-nez v9, :cond_12

    .line 416
    .line 417
    invoke-virtual {v6}, Lmns;->o()V

    .line 418
    .line 419
    .line 420
    :cond_12
    iget-object v9, v6, Lmns;->b:Lmnz;

    .line 421
    .line 422
    check-cast v9, Lhug;

    .line 423
    .line 424
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 425
    .line 426
    .line 427
    iget v10, v9, Lhug;->b:I

    .line 428
    .line 429
    or-int/lit16 v10, v10, 0x400

    .line 430
    .line 431
    iput v10, v9, Lhug;->b:I

    .line 432
    .line 433
    iput-object v2, v9, Lhug;->n:Ljava/lang/String;

    .line 434
    .line 435
    :cond_13
    sget v2, Liey;->a:I

    .line 436
    .line 437
    invoke-static {p0}, Lhjl;->p(Lhvj;)Z

    .line 438
    .line 439
    .line 440
    move-result v2

    .line 441
    new-instance v9, Llgu;

    .line 442
    .line 443
    invoke-direct {v9}, Llgu;-><init>()V

    .line 444
    .line 445
    .line 446
    if-eqz v2, :cond_14

    .line 447
    .line 448
    iget-object v10, v4, Liba;->d:Lhzv;

    .line 449
    .line 450
    invoke-virtual {v10, p0}, Lhzv;->b(Lhvj;)Llgy;

    .line 451
    .line 452
    .line 453
    move-result-object v10

    .line 454
    invoke-virtual {v9, v10}, Llgu;->f(Ljava/util/Map;)V

    .line 455
    .line 456
    .line 457
    :cond_14
    invoke-virtual {v9}, Llgu;->d()Llgy;

    .line 458
    .line 459
    .line 460
    move-result-object v9

    .line 461
    invoke-virtual/range {p6 .. p6}, Liba;->e()Lman;

    .line 462
    .line 463
    .line 464
    move-result-object v10

    .line 465
    invoke-static {v10}, Lihe;->d(Lman;)Lihe;

    .line 466
    .line 467
    .line 468
    move-result-object v10

    .line 469
    new-instance v11, Liaz;

    .line 470
    .line 471
    invoke-direct {v11, v4, v2, v3, p0}, Liaz;-><init>(Liba;ZZLhvj;)V

    .line 472
    .line 473
    .line 474
    iget-object v0, v4, Liba;->j:Ljava/util/concurrent/Executor;

    .line 475
    .line 476
    invoke-virtual {v10, v11, v0}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    new-instance v10, Liao;

    .line 481
    .line 482
    invoke-direct {v10, v4, v2, v3, v9}, Liao;-><init>(Liba;ZZLlgy;)V

    .line 483
    .line 484
    .line 485
    iget-object v2, v4, Liba;->j:Ljava/util/concurrent/Executor;

    .line 486
    .line 487
    invoke-virtual {v0, v10, v2}, Lihe;->e(Lkza;Ljava/util/concurrent/Executor;)Lihe;

    .line 488
    .line 489
    .line 490
    move-result-object v0

    .line 491
    new-instance v2, Liap;

    .line 492
    .line 493
    const/4 v3, 0x0

    .line 494
    invoke-direct {v2, v4, v3}, Liap;-><init>(Ljava/lang/Object;I)V

    .line 495
    .line 496
    .line 497
    iget-object v3, v4, Liba;->j:Ljava/util/concurrent/Executor;

    .line 498
    .line 499
    invoke-virtual {v0, v2, v3}, Lihe;->e(Lkza;Ljava/util/concurrent/Executor;)Lihe;

    .line 500
    .line 501
    .line 502
    move-result-object v0

    .line 503
    invoke-static {v0}, Lihe;->d(Lman;)Lihe;

    .line 504
    .line 505
    .line 506
    move-result-object v0

    .line 507
    new-instance v2, Lhwy;

    .line 508
    .line 509
    move/from16 v3, p4

    .line 510
    .line 511
    move-object/from16 v4, p8

    .line 512
    .line 513
    invoke-direct {v2, v1, v3, v4, v6}, Lhwy;-><init>(Ljava/util/List;ZLnzn;Lmns;)V

    .line 514
    .line 515
    .line 516
    invoke-virtual {v0, v2, v5}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 517
    .line 518
    .line 519
    move-result-object v0

    .line 520
    :goto_0
    invoke-static {v0}, Lihe;->d(Lman;)Lihe;

    .line 521
    .line 522
    .line 523
    move-result-object v0

    .line 524
    new-instance v1, Lhwq;

    .line 525
    .line 526
    invoke-direct {v1, v6, v7}, Lhwq;-><init>(Ljava/lang/Object;I)V

    .line 527
    .line 528
    .line 529
    invoke-virtual {v0, v1, v5}, Lihe;->e(Lkza;Ljava/util/concurrent/Executor;)Lihe;

    .line 530
    .line 531
    .line 532
    move-result-object v0

    .line 533
    new-instance v1, Lhwp;

    .line 534
    .line 535
    invoke-direct {v1, v8}, Lhwp;-><init>(I)V

    .line 536
    .line 537
    .line 538
    const-class v2, Lhuu;

    .line 539
    .line 540
    invoke-virtual {v0, v2, v1, v5}, Lihe;->a(Ljava/lang/Class;Lkza;Ljava/util/concurrent/Executor;)Lihe;

    .line 541
    .line 542
    .line 543
    move-result-object v0

    .line 544
    return-object v0
.end method

.method private final s(Z)Lman;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lhxj;->o()Lman;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lihe;->d(Lman;)Lihe;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lhwe;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-direct {v1, p0, p1, v2}, Lhwe;-><init>(Lhxj;ZI)V

    .line 13
    .line 14
    .line 15
    iget-object v3, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 16
    .line 17
    invoke-virtual {v0, v1, v3}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Lhwg;

    .line 22
    .line 23
    invoke-direct {v1, p0, v2}, Lhwg;-><init>(Ljava/lang/Object;I)V

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 27
    .line 28
    invoke-virtual {v0, v1, v2}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, Lhwe;

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    invoke-direct {v1, p0, p1, v2}, Lhwe;-><init>(Lhxj;ZI)V

    .line 36
    .line 37
    .line 38
    iget-object p0, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 39
    .line 40
    invoke-virtual {v0, v1, p0}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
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

.method private final t(ILman;JLlwo;Lhxi;Lhxh;)V
    .locals 11

    .line 1
    new-instance v10, Lhwn;

    .line 2
    .line 3
    const/4 v9, 0x1

    .line 4
    move-object v0, v10

    .line 5
    move-object v1, p0

    .line 6
    move-wide v2, p3

    .line 7
    move-object/from16 v4, p5

    .line 8
    .line 9
    move-object v5, p2

    .line 10
    move-object/from16 v6, p7

    .line 11
    .line 12
    move-object/from16 v7, p6

    .line 13
    .line 14
    move v8, p1

    .line 15
    invoke-direct/range {v0 .. v9}, Lhwn;-><init>(Lhxj;JLlwo;Lman;Lhxh;Lhxi;II)V

    .line 16
    .line 17
    .line 18
    invoke-static {v10}, Lkwy;->d(Ljava/lang/Runnable;)Ljava/lang/Runnable;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget-object v1, Llzj;->a:Llzj;

    .line 23
    .line 24
    move-object v2, p2

    .line 25
    invoke-interface {p2, v0, v1}, Lman;->c(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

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
.end method


# virtual methods
.method public final a(Lhui;)Lman;
    .locals 10

    .line 1
    invoke-static {}, Lhqu;->a()J

    .line 2
    .line 3
    .line 4
    move-result-wide v3

    .line 5
    new-instance v0, Lhwh;

    .line 6
    .line 7
    const/4 v1, 0x4

    .line 8
    invoke-direct {v0, p0, p1, v1}, Lhwh;-><init>(Lhxj;Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 12
    .line 13
    iget-object v5, p0, Lhxj;->m:Lggp;

    .line 14
    .line 15
    invoke-virtual {v5, v0, v2}, Lggp;->p(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 16
    .line 17
    .line 18
    move-result-object v8

    .line 19
    sget-object v0, Llwo;->a:Llwo;

    .line 20
    .line 21
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v2, p1, Lhui;->a:Lhum;

    .line 26
    .line 27
    iget-object v2, v2, Lhum;->c:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v5, v0, Lmns;->b:Lmnz;

    .line 30
    .line 31
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-nez v5, :cond_0

    .line 36
    .line 37
    invoke-virtual {v0}, Lmns;->o()V

    .line 38
    .line 39
    .line 40
    :cond_0
    iget-object v5, v0, Lmns;->b:Lmnz;

    .line 41
    .line 42
    move-object v6, v5

    .line 43
    check-cast v6, Llwo;

    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    iget v7, v6, Llwo;->b:I

    .line 49
    .line 50
    or-int/lit8 v7, v7, 0x1

    .line 51
    .line 52
    iput v7, v6, Llwo;->b:I

    .line 53
    .line 54
    iput-object v2, v6, Llwo;->c:Ljava/lang/String;

    .line 55
    .line 56
    iget-object v2, p1, Lhui;->a:Lhum;

    .line 57
    .line 58
    iget-wide v6, v2, Lhum;->i:J

    .line 59
    .line 60
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-nez v2, :cond_1

    .line 65
    .line 66
    invoke-virtual {v0}, Lmns;->o()V

    .line 67
    .line 68
    .line 69
    :cond_1
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 70
    .line 71
    move-object v5, v2

    .line 72
    check-cast v5, Llwo;

    .line 73
    .line 74
    iget v9, v5, Llwo;->b:I

    .line 75
    .line 76
    or-int/lit8 v9, v9, 0x40

    .line 77
    .line 78
    iput v9, v5, Llwo;->b:I

    .line 79
    .line 80
    iput-wide v6, v5, Llwo;->i:J

    .line 81
    .line 82
    iget-object v5, p1, Lhui;->a:Lhum;

    .line 83
    .line 84
    iget-object v5, v5, Lhum;->j:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-nez v2, :cond_2

    .line 91
    .line 92
    invoke-virtual {v0}, Lmns;->o()V

    .line 93
    .line 94
    .line 95
    :cond_2
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 96
    .line 97
    move-object v6, v2

    .line 98
    check-cast v6, Llwo;

    .line 99
    .line 100
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    iget v7, v6, Llwo;->b:I

    .line 104
    .line 105
    or-int/lit16 v7, v7, 0x80

    .line 106
    .line 107
    iput v7, v6, Llwo;->b:I

    .line 108
    .line 109
    iput-object v5, v6, Llwo;->j:Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    if-nez v2, :cond_3

    .line 116
    .line 117
    invoke-virtual {v0}, Lmns;->o()V

    .line 118
    .line 119
    .line 120
    :cond_3
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 121
    .line 122
    move-object v5, v2

    .line 123
    check-cast v5, Llwo;

    .line 124
    .line 125
    iget v6, v5, Llwo;->b:I

    .line 126
    .line 127
    or-int/lit8 v6, v6, 0x20

    .line 128
    .line 129
    iput v6, v5, Llwo;->b:I

    .line 130
    .line 131
    const/4 v6, 0x0

    .line 132
    iput-boolean v6, v5, Llwo;->h:Z

    .line 133
    .line 134
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    if-nez v2, :cond_4

    .line 139
    .line 140
    invoke-virtual {v0}, Lmns;->o()V

    .line 141
    .line 142
    .line 143
    :cond_4
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 144
    .line 145
    move-object v5, v2

    .line 146
    check-cast v5, Llwo;

    .line 147
    .line 148
    iget v7, v5, Llwo;->b:I

    .line 149
    .line 150
    or-int/lit16 v7, v7, 0x100

    .line 151
    .line 152
    iput v7, v5, Llwo;->b:I

    .line 153
    .line 154
    iput-boolean v6, v5, Llwo;->k:Z

    .line 155
    .line 156
    iget-object v5, p1, Lhui;->a:Lhum;

    .line 157
    .line 158
    iget v5, v5, Lhum;->e:I

    .line 159
    .line 160
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    if-nez v2, :cond_5

    .line 165
    .line 166
    invoke-virtual {v0}, Lmns;->o()V

    .line 167
    .line 168
    .line 169
    :cond_5
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 170
    .line 171
    move-object v7, v2

    .line 172
    check-cast v7, Llwo;

    .line 173
    .line 174
    iget v9, v7, Llwo;->b:I

    .line 175
    .line 176
    or-int/lit8 v9, v9, 0x2

    .line 177
    .line 178
    iput v9, v7, Llwo;->b:I

    .line 179
    .line 180
    iput v5, v7, Llwo;->d:I

    .line 181
    .line 182
    iget-object v5, p1, Lhui;->a:Lhum;

    .line 183
    .line 184
    iget-object v5, v5, Lhum;->d:Ljava/lang/String;

    .line 185
    .line 186
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    if-nez v2, :cond_6

    .line 191
    .line 192
    invoke-virtual {v0}, Lmns;->o()V

    .line 193
    .line 194
    .line 195
    :cond_6
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 196
    .line 197
    check-cast v2, Llwo;

    .line 198
    .line 199
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    .line 201
    .line 202
    iget v7, v2, Llwo;->b:I

    .line 203
    .line 204
    or-int/2addr v1, v7

    .line 205
    iput v1, v2, Llwo;->b:I

    .line 206
    .line 207
    iput-object v5, v2, Llwo;->e:Ljava/lang/String;

    .line 208
    .line 209
    iget-object p1, p1, Lhui;->a:Lhum;

    .line 210
    .line 211
    iget-object p1, p1, Lhum;->h:Lmoo;

    .line 212
    .line 213
    invoke-interface {p1}, Lmoo;->size()I

    .line 214
    .line 215
    .line 216
    move-result p1

    .line 217
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 218
    .line 219
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 220
    .line 221
    .line 222
    move-result v1

    .line 223
    if-nez v1, :cond_7

    .line 224
    .line 225
    invoke-virtual {v0}, Lmns;->o()V

    .line 226
    .line 227
    .line 228
    :cond_7
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 229
    .line 230
    check-cast v1, Llwo;

    .line 231
    .line 232
    iget v2, v1, Llwo;->b:I

    .line 233
    .line 234
    or-int/lit8 v2, v2, 0x8

    .line 235
    .line 236
    iput v2, v1, Llwo;->b:I

    .line 237
    .line 238
    iput p1, v1, Llwo;->f:I

    .line 239
    .line 240
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    move-object v5, p1

    .line 245
    check-cast v5, Llwo;

    .line 246
    .line 247
    new-instance p1, Lhww;

    .line 248
    .line 249
    invoke-direct {p1, v5}, Lhww;-><init>(Llwo;)V

    .line 250
    .line 251
    .line 252
    new-instance v7, Lhwx;

    .line 253
    .line 254
    invoke-direct {v7, v6}, Lhwx;-><init>(I)V

    .line 255
    .line 256
    .line 257
    const/4 v1, 0x3

    .line 258
    move-object v0, p0

    .line 259
    move-object v2, v8

    .line 260
    move-object v6, p1

    .line 261
    invoke-direct/range {v0 .. v7}, Lhxj;->t(ILman;JLlwo;Lhxi;Lhxh;)V

    .line 262
    .line 263
    .line 264
    return-object v8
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
.end method

.method public final b()Lman;
    .locals 2

    .line 1
    new-instance v0, Lhwu;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lhwu;-><init>(Lhxj;I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 8
    .line 9
    iget-object p0, p0, Lhxj;->m:Lggp;

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1}, Lggp;->o(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
    .line 16
    .line 17
    .line 18
.end method

.method public final c(Lhuw;)Lman;
    .locals 2

    .line 1
    new-instance v0, Lhwh;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p0, p1, v1}, Lhwh;-><init>(Lhxj;Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 8
    .line 9
    invoke-static {v0, p0}, Lknj;->B(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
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

.method public final d(Lhuw;)Lman;
    .locals 2

    .line 1
    iget-object v0, p0, Lhxj;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    sget v0, Liey;->a:I

    .line 7
    .line 8
    new-instance v0, Lhwh;

    .line 9
    .line 10
    const/4 v1, 0x5

    .line 11
    invoke-direct {v0, p0, p1, v1}, Lhwh;-><init>(Lhxj;Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 15
    .line 16
    invoke-static {v0, p0}, Lknj;->B(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final e(Lhvb;)Lman;
    .locals 9

    .line 1
    invoke-static {}, Lhqu;->a()J

    .line 2
    .line 3
    .line 4
    move-result-wide v3

    .line 5
    new-instance v0, Lhwh;

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    invoke-direct {v0, p0, p1, v1}, Lhwh;-><init>(Lhxj;Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Lhxj;->m:Lggp;

    .line 12
    .line 13
    iget-object v5, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 14
    .line 15
    invoke-virtual {v2, v0, v5}, Lggp;->p(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 16
    .line 17
    .line 18
    move-result-object v8

    .line 19
    sget-object v0, Llwo;->a:Llwo;

    .line 20
    .line 21
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 26
    .line 27
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_0

    .line 32
    .line 33
    invoke-virtual {v0}, Lmns;->o()V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object p1, p1, Lhvb;->a:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 39
    .line 40
    move-object v5, v2

    .line 41
    check-cast v5, Llwo;

    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    iget v6, v5, Llwo;->b:I

    .line 47
    .line 48
    const/4 v7, 0x1

    .line 49
    or-int/2addr v6, v7

    .line 50
    iput v6, v5, Llwo;->b:I

    .line 51
    .line 52
    iput-object p1, v5, Llwo;->c:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-nez p1, :cond_1

    .line 59
    .line 60
    invoke-virtual {v0}, Lmns;->o()V

    .line 61
    .line 62
    .line 63
    :cond_1
    iget-object p1, v0, Lmns;->b:Lmnz;

    .line 64
    .line 65
    move-object v2, p1

    .line 66
    check-cast v2, Llwo;

    .line 67
    .line 68
    iget v5, v2, Llwo;->b:I

    .line 69
    .line 70
    or-int/lit8 v5, v5, 0x20

    .line 71
    .line 72
    iput v5, v2, Llwo;->b:I

    .line 73
    .line 74
    const/4 v5, 0x0

    .line 75
    iput-boolean v5, v2, Llwo;->h:Z

    .line 76
    .line 77
    invoke-virtual {p1}, Lmnz;->isMutable()Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-nez p1, :cond_2

    .line 82
    .line 83
    invoke-virtual {v0}, Lmns;->o()V

    .line 84
    .line 85
    .line 86
    :cond_2
    iget-object p1, v0, Lmns;->b:Lmnz;

    .line 87
    .line 88
    move-object v2, p1

    .line 89
    check-cast v2, Llwo;

    .line 90
    .line 91
    iget v5, v2, Llwo;->b:I

    .line 92
    .line 93
    or-int/2addr v1, v5

    .line 94
    iput v1, v2, Llwo;->b:I

    .line 95
    .line 96
    const/4 v1, -0x1

    .line 97
    iput v1, v2, Llwo;->d:I

    .line 98
    .line 99
    invoke-virtual {p1}, Lmnz;->isMutable()Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-nez p1, :cond_3

    .line 104
    .line 105
    invoke-virtual {v0}, Lmns;->o()V

    .line 106
    .line 107
    .line 108
    :cond_3
    iget-object p1, v0, Lmns;->b:Lmnz;

    .line 109
    .line 110
    check-cast p1, Llwo;

    .line 111
    .line 112
    iget v1, p1, Llwo;->b:I

    .line 113
    .line 114
    or-int/lit8 v1, v1, 0x40

    .line 115
    .line 116
    iput v1, p1, Llwo;->b:I

    .line 117
    .line 118
    const-wide/16 v1, -0x1

    .line 119
    .line 120
    iput-wide v1, p1, Llwo;->i:J

    .line 121
    .line 122
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    move-object v5, p1

    .line 127
    check-cast v5, Llwo;

    .line 128
    .line 129
    new-instance v6, Lhwi;

    .line 130
    .line 131
    invoke-direct {v6}, Lhwi;-><init>()V

    .line 132
    .line 133
    .line 134
    new-instance p1, Lhwx;

    .line 135
    .line 136
    invoke-direct {p1, v7}, Lhwx;-><init>(I)V

    .line 137
    .line 138
    .line 139
    const/4 v1, 0x4

    .line 140
    move-object v0, p0

    .line 141
    move-object v2, v8

    .line 142
    move-object v7, p1

    .line 143
    invoke-direct/range {v0 .. v7}, Lhxj;->t(ILman;JLlwo;Lhxi;Lhxh;)V

    .line 144
    .line 145
    .line 146
    return-object v8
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
.end method

.method public final f(Lhvd;)Lman;
    .locals 2

    .line 1
    new-instance v0, Lhwh;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, Lhwh;-><init>(Lhxj;Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 8
    .line 9
    iget-object p0, p0, Lhxj;->m:Lggp;

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1}, Lggp;->p(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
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

.method public final g(Lhxl;)Lman;
    .locals 2

    .line 1
    new-instance v0, Lhwh;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, p0, p1, v1}, Lhwh;-><init>(Lhxj;Lhxl;I)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 8
    .line 9
    iget-object p0, p0, Lhxj;->m:Lggp;

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1}, Lggp;->p(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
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

.method public final h()Lman;
    .locals 2

    .line 1
    new-instance v0, Lhwu;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p0, v1}, Lhwu;-><init>(Lhxj;I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 8
    .line 9
    iget-object p0, p0, Lhxj;->m:Lggp;

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1}, Lggp;->o(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
    .line 16
    .line 17
    .line 18
.end method

.method public final i(Ljava/lang/String;)V
    .locals 3

    .line 1
    sget v0, Liey;->a:I

    .line 2
    .line 3
    iget-object v0, p0, Lhxj;->i:Lizc;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lizc;->h(Ljava/lang/String;)Lman;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lhwt;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, v2}, Lhwt;-><init>(I)V

    .line 13
    .line 14
    .line 15
    iget-object v2, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 16
    .line 17
    invoke-static {v0, v1, v2}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lhxj;->n:Lnzn;

    .line 21
    .line 22
    iget-object v0, p0, Lnzn;->a:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lizc;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lizc;->g(Ljava/lang/String;)Lman;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, Ligs;

    .line 31
    .line 32
    invoke-direct {v1, p0, p1}, Ligs;-><init>(Lnzn;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lnzn;->c:Ljava/lang/Object;

    .line 36
    .line 37
    invoke-static {v0, v1, p1}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    new-instance v0, Ligr;

    .line 42
    .line 43
    invoke-direct {v0}, Ligr;-><init>()V

    .line 44
    .line 45
    .line 46
    iget-object p0, p0, Lnzn;->c:Ljava/lang/Object;

    .line 47
    .line 48
    invoke-static {p1, v0, p0}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 49
    .line 50
    .line 51
    return-void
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

.method public final j(Ljava/lang/String;)Lman;
    .locals 5

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x3

    .line 6
    const/4 v2, 0x2

    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    sparse-switch v0, :sswitch_data_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :sswitch_0
    const-string v0, "MDD.WIFI.CHARGING.PERIODIC.TASK"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    move v0, v1

    .line 22
    goto :goto_1

    .line 23
    :sswitch_1
    const-string v0, "MDD.CHARGING.PERIODIC.TASK"

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    move v0, v3

    .line 32
    goto :goto_1

    .line 33
    :sswitch_2
    const-string v0, "MDD.CELLULAR.CHARGING.PERIODIC.TASK"

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    move v0, v2

    .line 42
    goto :goto_1

    .line 43
    :sswitch_3
    const-string v0, "MDD.MAINTENANCE.PERIODIC.GCM.TASK"

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_0

    .line 50
    .line 51
    move v0, v4

    .line 52
    goto :goto_1

    .line 53
    :cond_0
    :goto_0
    const/4 v0, -0x1

    .line 54
    :goto_1
    if-eqz v0, :cond_4

    .line 55
    .line 56
    if-eq v0, v3, :cond_3

    .line 57
    .line 58
    if-eq v0, v2, :cond_2

    .line 59
    .line 60
    if-eq v0, v1, :cond_1

    .line 61
    .line 62
    sget v0, Liey;->a:I

    .line 63
    .line 64
    const-string v0, "Unknown task tag sent to MDD.handleTask() "

    .line 65
    .line 66
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 71
    .line 72
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-static {v1}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    goto :goto_2

    .line 80
    :cond_1
    invoke-direct {p0, v3}, Lhxj;->s(Z)Lman;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    goto :goto_2

    .line 85
    :cond_2
    invoke-direct {p0, v4}, Lhxj;->s(Z)Lman;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    goto :goto_2

    .line 90
    :cond_3
    invoke-virtual {p0}, Lhxj;->o()Lman;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    new-instance v1, Lhwg;

    .line 95
    .line 96
    invoke-direct {v1, p0, v4}, Lhwg;-><init>(Ljava/lang/Object;I)V

    .line 97
    .line 98
    .line 99
    invoke-static {v1}, Lkwy;->c(Llzc;)Llzc;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    iget-object v3, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 104
    .line 105
    invoke-static {v0, v1, v3}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    goto :goto_2

    .line 110
    :cond_4
    iget-object v0, p0, Lhxj;->m:Lggp;

    .line 111
    .line 112
    iget-object v1, p0, Lhxj;->d:Liba;

    .line 113
    .line 114
    invoke-static {v1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    new-instance v3, Lhwf;

    .line 118
    .line 119
    invoke-direct {v3, v1}, Lhwf;-><init>(Liba;)V

    .line 120
    .line 121
    .line 122
    iget-object v1, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 123
    .line 124
    invoke-virtual {v0, v3, v1}, Lggp;->p(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    :goto_2
    invoke-static {v0}, Lihe;->d(Lman;)Lihe;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    new-instance v1, Lhwj;

    .line 133
    .line 134
    invoke-direct {v1, p0, p1, v4}, Lhwj;-><init>(Lhxj;Ljava/lang/Object;I)V

    .line 135
    .line 136
    .line 137
    iget-object v3, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 138
    .line 139
    invoke-virtual {v0, v1, v3}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    new-instance v1, Lhwj;

    .line 144
    .line 145
    invoke-direct {v1, p0, p1, v2}, Lhwj;-><init>(Lhxj;Ljava/lang/Object;I)V

    .line 146
    .line 147
    .line 148
    iget-object p0, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 149
    .line 150
    const-class p1, Ljava/lang/Exception;

    .line 151
    .line 152
    invoke-virtual {v0, p1, v1, p0}, Lihe;->b(Ljava/lang/Class;Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    return-object p0

    .line 157
    :sswitch_data_0
    .sparse-switch
        -0x7d805687 -> :sswitch_3
        -0x47b0cb22 -> :sswitch_2
        -0x41ed244 -> :sswitch_1
        0x1a1ace53 -> :sswitch_0
    .end sparse-switch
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
.end method

.method public final m(Lhvs;Lhvj;ZZZ)Lman;
    .locals 9

    .line 1
    invoke-static {p2}, Lhxj;->p(Lhvj;)Lkzi;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    iget v0, p1, Lhvs;->b:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x4

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p1, p1, Lhvs;->e:Ljava/lang/String;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    :goto_0
    move-object v2, p1

    .line 16
    const/4 p1, 0x1

    .line 17
    if-eq p1, p3, :cond_1

    .line 18
    .line 19
    const/4 p1, 0x3

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    const/4 p1, 0x2

    .line 22
    :goto_1
    move v3, p1

    .line 23
    iget-object v6, p0, Lhxj;->d:Liba;

    .line 24
    .line 25
    iget-object v7, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 26
    .line 27
    iget-object v8, p0, Lhxj;->k:Lnzn;

    .line 28
    .line 29
    move-object v0, p2

    .line 30
    move v4, p4

    .line 31
    move v5, p5

    .line 32
    invoke-static/range {v0 .. v8}, Lhxj;->r(Lhvj;Lkzi;Ljava/lang/String;IZZLiba;Ljava/util/concurrent/Executor;Lnzn;)Lman;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    new-instance p2, Lhwq;

    .line 37
    .line 38
    const/4 p3, 0x0

    .line 39
    invoke-direct {p2, p0, p3}, Lhwq;-><init>(Ljava/lang/Object;I)V

    .line 40
    .line 41
    .line 42
    iget-object p0, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 43
    .line 44
    invoke-static {p1, p2, p0}, Lknj;->C(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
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
.end method

.method public final n(Lhuw;)Lman;
    .locals 9

    .line 1
    iget-object v0, p1, Lhuw;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lhxw;->a(Ljava/lang/String;)Lhxw;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    sget-object v0, Lhvs;->a:Lhvs;

    .line 8
    .line 9
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 14
    .line 15
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Lmns;->o()V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v7, p1, Lhuw;->a:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 27
    .line 28
    check-cast v1, Lhvs;

    .line 29
    .line 30
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    iget v2, v1, Lhvs;->b:I

    .line 34
    .line 35
    or-int/lit8 v2, v2, 0x1

    .line 36
    .line 37
    iput v2, v1, Lhvs;->b:I

    .line 38
    .line 39
    iput-object v7, v1, Lhvs;->c:Ljava/lang/String;

    .line 40
    .line 41
    iget-object v1, p0, Lhxj;->a:Landroid/content/Context;

    .line 42
    .line 43
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 48
    .line 49
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-nez v2, :cond_1

    .line 54
    .line 55
    invoke-virtual {v0}, Lmns;->o()V

    .line 56
    .line 57
    .line 58
    :cond_1
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 59
    .line 60
    check-cast v2, Lhvs;

    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    iget v4, v2, Lhvs;->b:I

    .line 66
    .line 67
    or-int/lit8 v4, v4, 0x2

    .line 68
    .line 69
    iput v4, v2, Lhvs;->b:I

    .line 70
    .line 71
    iput-object v1, v2, Lhvs;->d:Ljava/lang/String;

    .line 72
    .line 73
    iget-object v1, p1, Lhuw;->h:Lkzi;

    .line 74
    .line 75
    invoke-virtual {v1}, Lkzi;->e()Z

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    move-object v4, v0

    .line 84
    check-cast v4, Lhvs;

    .line 85
    .line 86
    iget-object v0, p0, Lhxj;->m:Lggp;

    .line 87
    .line 88
    new-instance v8, Lhwk;

    .line 89
    .line 90
    move-object v1, v8

    .line 91
    move-object v2, p0

    .line 92
    move-object v6, p1

    .line 93
    invoke-direct/range {v1 .. v7}, Lhwk;-><init>(Lhxj;Lhxw;Lhvs;ZLhuw;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    iget-object p0, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 97
    .line 98
    invoke-virtual {v0, v8, p0}, Lggp;->p(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    return-object p0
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
.end method

.method public final o()Lman;
    .locals 3

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lhxj;->l:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lhuy;

    .line 23
    .line 24
    invoke-interface {v2}, Lhuy;->a()Lman;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-static {v0}, Lgsc;->H(Ljava/lang/Iterable;)Lggp;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-instance v1, Lhwr;

    .line 37
    .line 38
    const/4 v2, 0x2

    .line 39
    invoke-direct {v1, v2}, Lhwr;-><init>(I)V

    .line 40
    .line 41
    .line 42
    iget-object p0, p0, Lhxj;->e:Ljava/util/concurrent/Executor;

    .line 43
    .line 44
    invoke-virtual {v0, v1, p0}, Lggp;->m(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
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
