.class public final Lask;
.super Laqi;
.source "PG"


# static fields
.field public static final a:Ljava/lang/Object;

.field private static l:Lask;

.field private static m:Lask;


# instance fields
.field public b:Landroid/content/Context;

.field public c:Laot;

.field public d:Landroidx/work/impl/WorkDatabase;

.field public e:Ljava/util/List;

.field public f:Larh;

.field public g:Z

.field public h:Landroid/content/BroadcastReceiver$PendingResult;

.field public i:Lbdx;

.field public j:Lanm;

.field public final k:Losh;

.field private final n:Lokh;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "WorkManagerImpl"

    .line 2
    .line 3
    invoke-static {v0}, Lapt;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    sput-object v0, Lask;->l:Lask;

    .line 8
    .line 9
    sput-object v0, Lask;->m:Lask;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/Object;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lask;->a:Ljava/lang/Object;

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Laot;Lanm;Landroidx/work/impl/WorkDatabase;Ljava/util/List;Larh;Losh;)V
    .locals 8

    .line 1
    invoke-direct {p0}, Laqi;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lask;->g:Z

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->isDeviceProtectedStorage()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_6

    .line 16
    .line 17
    new-instance v1, Lapt;

    .line 18
    .line 19
    invoke-direct {v1}, Lapt;-><init>()V

    .line 20
    .line 21
    .line 22
    sget-object v2, Lapt;->a:Ljava/lang/Object;

    .line 23
    .line 24
    monitor-enter v2

    .line 25
    :try_start_0
    sget-object v3, Lapt;->b:Lapt;

    .line 26
    .line 27
    if-nez v3, :cond_0

    .line 28
    .line 29
    sput-object v1, Lapt;->b:Lapt;

    .line 30
    .line 31
    :cond_0
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    iput-object p1, p0, Lask;->b:Landroid/content/Context;

    .line 33
    .line 34
    iput-object p3, p0, Lask;->j:Lanm;

    .line 35
    .line 36
    iput-object p4, p0, Lask;->d:Landroidx/work/impl/WorkDatabase;

    .line 37
    .line 38
    iput-object p6, p0, Lask;->f:Larh;

    .line 39
    .line 40
    iput-object p7, p0, Lask;->k:Losh;

    .line 41
    .line 42
    iput-object p2, p0, Lask;->c:Laot;

    .line 43
    .line 44
    iput-object p5, p0, Lask;->e:Ljava/util/List;

    .line 45
    .line 46
    const-string p6, "taskExecutor"

    .line 47
    .line 48
    invoke-static {p3, p6}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iget-object p6, p3, Lanm;->c:Ljava/lang/Object;

    .line 52
    .line 53
    const-string p7, "taskExecutor.taskCoroutineDispatcher"

    .line 54
    .line 55
    invoke-static {p6, p7}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-static {p6}, Logy;->U(Loeo;)Lokh;

    .line 59
    .line 60
    .line 61
    move-result-object p6

    .line 62
    iput-object p6, p0, Lask;->n:Lokh;

    .line 63
    .line 64
    new-instance p7, Lbdx;

    .line 65
    .line 66
    iget-object v1, p0, Lask;->d:Landroidx/work/impl/WorkDatabase;

    .line 67
    .line 68
    const/4 v2, 0x0

    .line 69
    invoke-direct {p7, v1, v2}, Lbdx;-><init>(Ljava/lang/Object;[B)V

    .line 70
    .line 71
    .line 72
    iput-object p7, p0, Lask;->i:Lbdx;

    .line 73
    .line 74
    iget-object p7, p0, Lask;->f:Larh;

    .line 75
    .line 76
    iget-object p3, p3, Lanm;->d:Ljava/lang/Object;

    .line 77
    .line 78
    sget v3, Larm;->a:I

    .line 79
    .line 80
    new-instance v3, Lark;

    .line 81
    .line 82
    invoke-direct {v3, p3, p5, p2, v1}, Lark;-><init>(Ljava/util/concurrent/Executor;Ljava/util/List;Laot;Landroidx/work/impl/WorkDatabase;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p7, v3}, Larh;->a(Laqt;)V

    .line 86
    .line 87
    .line 88
    iget-object p3, p0, Lask;->j:Lanm;

    .line 89
    .line 90
    new-instance p5, Laxs;

    .line 91
    .line 92
    invoke-direct {p5, p1, p0}, Laxs;-><init>(Landroid/content/Context;Lask;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p3, p5}, Lanm;->n(Ljava/lang/Runnable;)V

    .line 96
    .line 97
    .line 98
    iget-object p0, p0, Lask;->b:Landroid/content/Context;

    .line 99
    .line 100
    sget-object p1, Lart;->a:Ljava/lang/String;

    .line 101
    .line 102
    const-string p1, "appContext"

    .line 103
    .line 104
    invoke-static {p0, p1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    const-string p1, "db"

    .line 108
    .line 109
    invoke-static {p4, p1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-static {p0, p2}, Laxx;->a(Landroid/content/Context;Laot;)Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    if-eqz p1, :cond_5

    .line 117
    .line 118
    invoke-virtual {p4}, Landroidx/work/impl/WorkDatabase;->E()Lawq;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    const-string p2, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1"

    .line 123
    .line 124
    invoke-static {p2, v0}, Lagx;->a(Ljava/lang/String;I)Lagx;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    check-cast p1, Laxj;

    .line 129
    .line 130
    iget-object p3, p1, Laxj;->a:Lagp;

    .line 131
    .line 132
    const-string p4, "workspec"

    .line 133
    .line 134
    filled-new-array {p4}, [Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p4

    .line 138
    new-instance p5, Laxb;

    .line 139
    .line 140
    invoke-direct {p5, p1, p2}, Laxb;-><init>(Laxj;Lagx;)V

    .line 141
    .line 142
    .line 143
    new-instance p1, Lafm;

    .line 144
    .line 145
    invoke-direct {p1, p5}, Lafm;-><init>(Ljava/util/concurrent/Callable;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p3}, Lagp;->b()Lagc;

    .line 149
    .line 150
    .line 151
    move-result-object p2

    .line 152
    const/4 p5, 0x1

    .line 153
    invoke-static {p4, p5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p4

    .line 157
    check-cast p4, [Ljava/lang/String;

    .line 158
    .line 159
    const-string p5, "tables"

    .line 160
    .line 161
    invoke-static {p4, p5}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    iget-object p5, p2, Lagc;->b:Laht;

    .line 165
    .line 166
    const-string p7, "names"

    .line 167
    .line 168
    invoke-static {p4, p7}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    new-instance p7, Lody;

    .line 172
    .line 173
    invoke-direct {p7}, Lody;-><init>()V

    .line 174
    .line 175
    .line 176
    array-length v1, p4

    .line 177
    move v3, v0

    .line 178
    :goto_0
    if-ge v3, v1, :cond_2

    .line 179
    .line 180
    aget-object v4, p4, v3

    .line 181
    .line 182
    iget-object v5, p5, Laht;->b:Ljava/util/Map;

    .line 183
    .line 184
    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 185
    .line 186
    invoke-virtual {v4, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v6

    .line 190
    const-string v7, "this as java.lang.String).toLowerCase(Locale.ROOT)"

    .line 191
    .line 192
    invoke-static {v6, v7}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    check-cast v5, Ljava/util/Set;

    .line 200
    .line 201
    if-eqz v5, :cond_1

    .line 202
    .line 203
    invoke-interface {p7, v5}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 204
    .line 205
    .line 206
    goto :goto_1

    .line 207
    :cond_1
    invoke-interface {p7, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 211
    .line 212
    goto :goto_0

    .line 213
    :cond_2
    invoke-static {p7}, Lobr;->x(Ljava/util/Set;)Ljava/util/Set;

    .line 214
    .line 215
    .line 216
    move-result-object p4

    .line 217
    new-array p7, v0, [Ljava/lang/String;

    .line 218
    .line 219
    invoke-interface {p4, p7}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object p4

    .line 223
    check-cast p4, [Ljava/lang/String;

    .line 224
    .line 225
    array-length p7, p4

    .line 226
    new-array v1, p7, [I

    .line 227
    .line 228
    :goto_2
    if-ge v0, p7, :cond_4

    .line 229
    .line 230
    aget-object v3, p4, v0

    .line 231
    .line 232
    iget-object v4, p5, Laht;->c:Ljava/util/Map;

    .line 233
    .line 234
    sget-object v5, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 235
    .line 236
    invoke-virtual {v3, v5}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v5

    .line 240
    const-string v6, "this as java.lang.String).toLowerCase(Locale.ROOT)"

    .line 241
    .line 242
    invoke-static {v5, v6}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v4

    .line 249
    check-cast v4, Ljava/lang/Integer;

    .line 250
    .line 251
    if-eqz v4, :cond_3

    .line 252
    .line 253
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 254
    .line 255
    .line 256
    move-result v3

    .line 257
    aput v3, v1, v0

    .line 258
    .line 259
    add-int/lit8 v0, v0, 0x1

    .line 260
    .line 261
    goto :goto_2

    .line 262
    :cond_3
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    const-string p1, "There is no table with name "

    .line 267
    .line 268
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 269
    .line 270
    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object p0

    .line 274
    invoke-direct {p2, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    throw p2

    .line 278
    :cond_4
    new-instance p5, Locb;

    .line 279
    .line 280
    invoke-direct {p5, p4, v1}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 281
    .line 282
    .line 283
    iget-object p4, p5, Locb;->a:Ljava/lang/Object;

    .line 284
    .line 285
    check-cast p4, [Ljava/lang/String;

    .line 286
    .line 287
    iget-object p5, p5, Locb;->b:Ljava/lang/Object;

    .line 288
    .line 289
    check-cast p5, [I

    .line 290
    .line 291
    iget-object p7, p2, Lagc;->b:Laht;

    .line 292
    .line 293
    const-string v0, "resolvedTableNames"

    .line 294
    .line 295
    invoke-static {p4, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    const-string v0, "tableIds"

    .line 299
    .line 300
    invoke-static {p5, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    new-instance v0, Lahk;

    .line 304
    .line 305
    invoke-direct {v0, p7, p5, p4, v2}, Lahk;-><init>(Laht;[I[Ljava/lang/String;Loei;)V

    .line 306
    .line 307
    .line 308
    new-instance p4, Lont;

    .line 309
    .line 310
    invoke-direct {p4, v0}, Lont;-><init>(Lofx;)V

    .line 311
    .line 312
    .line 313
    iget-object p2, p2, Lagc;->h:Lws;

    .line 314
    .line 315
    invoke-static {p4}, Logy;->an(Looa;)Looa;

    .line 316
    .line 317
    .line 318
    move-result-object p2

    .line 319
    new-instance p4, Lahx;

    .line 320
    .line 321
    invoke-direct {p4, p2, p3, p1}, Lahx;-><init>(Looa;Lagp;Loft;)V

    .line 322
    .line 323
    .line 324
    new-instance p1, Larr;

    .line 325
    .line 326
    invoke-direct {p1, v2}, Larr;-><init>(Loei;)V

    .line 327
    .line 328
    .line 329
    new-instance p2, Loon;

    .line 330
    .line 331
    invoke-direct {p2, p4, p1}, Loon;-><init>(Looa;Lofz;)V

    .line 332
    .line 333
    .line 334
    invoke-static {p2}, Logy;->an(Looa;)Looa;

    .line 335
    .line 336
    .line 337
    move-result-object p1

    .line 338
    invoke-static {p1}, Looi;->a(Looa;)Looa;

    .line 339
    .line 340
    .line 341
    move-result-object p1

    .line 342
    new-instance p2, Lars;

    .line 343
    .line 344
    invoke-direct {p2, p0, v2}, Lars;-><init>(Landroid/content/Context;Loei;)V

    .line 345
    .line 346
    .line 347
    new-instance p0, Loos;

    .line 348
    .line 349
    invoke-direct {p0, p1, p2}, Loos;-><init>(Looa;Lofx;)V

    .line 350
    .line 351
    .line 352
    invoke-static {p0, p6}, Logo;->w(Looa;Lokh;)V

    .line 353
    .line 354
    .line 355
    :cond_5
    return-void

    .line 356
    :catchall_0
    move-exception p0

    .line 357
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 358
    throw p0

    .line 359
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 360
    .line 361
    const-string p1, "Cannot initialize WorkManager in direct boot mode"

    .line 362
    .line 363
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    throw p0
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
.end method

.method public static c(Landroid/content/Context;)Lask;
    .locals 2

    .line 1
    sget-object v0, Lask;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 5
    :try_start_1
    sget-object v1, Lask;->l:Lask;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    monitor-exit v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    sget-object v1, Lask;->m:Lask;

    .line 12
    .line 13
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    :goto_0
    if-nez v1, :cond_2

    .line 15
    .line 16
    :try_start_2
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    instance-of v1, p0, Laos;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    move-object v1, p0

    .line 25
    check-cast v1, Laos;

    .line 26
    .line 27
    invoke-interface {v1}, Laos;->a()Laot;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {p0, v1}, Lask;->d(Landroid/content/Context;Laot;)V

    .line 32
    .line 33
    .line 34
    invoke-static {p0}, Lask;->c(Landroid/content/Context;)Lask;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 40
    .line 41
    const-string v1, "WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider."

    .line 42
    .line 43
    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p0

    .line 47
    :cond_2
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 48
    return-object v1

    .line 49
    :catchall_0
    move-exception p0

    .line 50
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 51
    :try_start_4
    throw p0

    .line 52
    :catchall_1
    move-exception p0

    .line 53
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 54
    throw p0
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

.method public static d(Landroid/content/Context;Laot;)V
    .locals 20

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    sget-object v9, Lask;->a:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v9

    .line 6
    :try_start_0
    sget-object v1, Lask;->l:Lask;

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    sget-object v2, Lask;->m:Lask;

    .line 11
    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string v1, "WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information."

    .line 18
    .line 19
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw v0

    .line 23
    :cond_1
    :goto_0
    if-nez v1, :cond_4

    .line 24
    .line 25
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v8

    .line 29
    sget-object v1, Lask;->m:Lask;

    .line 30
    .line 31
    if-nez v1, :cond_3

    .line 32
    .line 33
    const-string v1, "context"

    .line 34
    .line 35
    invoke-static {v8, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    new-instance v10, Lanm;

    .line 39
    .line 40
    iget-object v1, v0, Laot;->c:Ljava/util/concurrent/Executor;

    .line 41
    .line 42
    invoke-direct {v10, v1}, Lanm;-><init>(Ljava/util/concurrent/Executor;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v8}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const-string v2, "context.applicationContext"

    .line 50
    .line 51
    invoke-static {v1, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget-object v2, v10, Lanm;->d:Ljava/lang/Object;

    .line 55
    .line 56
    const-string v3, "workTaskExecutor.serialTaskExecutor"

    .line 57
    .line 58
    invoke-static {v2, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    const v4, 0x7f050047

    .line 66
    .line 67
    .line 68
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    const-string v4, "context"

    .line 73
    .line 74
    invoke-static {v1, v4}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    const-string v4, "queryExecutor"

    .line 78
    .line 79
    invoke-static {v2, v4}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    const/4 v11, 0x1

    .line 83
    if-eqz v3, :cond_2

    .line 84
    .line 85
    const-class v3, Landroidx/work/impl/WorkDatabase;

    .line 86
    .line 87
    const-string v4, "context"

    .line 88
    .line 89
    invoke-static {v1, v4}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    new-instance v4, Lagm;

    .line 93
    .line 94
    const/4 v5, 0x0

    .line 95
    invoke-direct {v4, v1, v3, v5}, Lagm;-><init>(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    iput-boolean v11, v4, Lagm;->d:Z

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_2
    const-class v3, Landroidx/work/impl/WorkDatabase;

    .line 102
    .line 103
    const-string v4, "androidx.work.workdb"

    .line 104
    .line 105
    invoke-static {v1, v3, v4}, Lxf;->f(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)Lagm;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    new-instance v3, Larw;

    .line 110
    .line 111
    invoke-direct {v3, v1}, Larw;-><init>(Landroid/content/Context;)V

    .line 112
    .line 113
    .line 114
    iput-object v3, v4, Lagm;->c:Lajq;

    .line 115
    .line 116
    :goto_1
    const-string v3, "executor"

    .line 117
    .line 118
    invoke-static {v2, v3}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    iput-object v2, v4, Lagm;->b:Ljava/util/concurrent/Executor;

    .line 122
    .line 123
    new-instance v2, Laqs;

    .line 124
    .line 125
    invoke-direct {v2}, Laqs;-><init>()V

    .line 126
    .line 127
    .line 128
    iget-object v3, v4, Lagm;->a:Ljava/util/List;

    .line 129
    .line 130
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    new-array v2, v11, [Laij;

    .line 134
    .line 135
    sget-object v3, Laqy;->c:Laqy;

    .line 136
    .line 137
    const/4 v5, 0x0

    .line 138
    aput-object v3, v2, v5

    .line 139
    .line 140
    invoke-virtual {v4, v2}, Lagm;->b([Laij;)V

    .line 141
    .line 142
    .line 143
    new-array v2, v11, [Laij;

    .line 144
    .line 145
    new-instance v3, Lari;

    .line 146
    .line 147
    const/4 v6, 0x3

    .line 148
    const/4 v7, 0x2

    .line 149
    invoke-direct {v3, v1, v7, v6}, Lari;-><init>(Landroid/content/Context;II)V

    .line 150
    .line 151
    .line 152
    aput-object v3, v2, v5

    .line 153
    .line 154
    invoke-virtual {v4, v2}, Lagm;->b([Laij;)V

    .line 155
    .line 156
    .line 157
    new-array v2, v11, [Laij;

    .line 158
    .line 159
    sget-object v3, Laqz;->c:Laqz;

    .line 160
    .line 161
    aput-object v3, v2, v5

    .line 162
    .line 163
    invoke-virtual {v4, v2}, Lagm;->b([Laij;)V

    .line 164
    .line 165
    .line 166
    new-array v2, v11, [Laij;

    .line 167
    .line 168
    sget-object v3, Lara;->c:Lara;

    .line 169
    .line 170
    aput-object v3, v2, v5

    .line 171
    .line 172
    invoke-virtual {v4, v2}, Lagm;->b([Laij;)V

    .line 173
    .line 174
    .line 175
    new-array v2, v11, [Laij;

    .line 176
    .line 177
    new-instance v3, Lari;

    .line 178
    .line 179
    const/4 v6, 0x5

    .line 180
    const/4 v12, 0x6

    .line 181
    invoke-direct {v3, v1, v6, v12}, Lari;-><init>(Landroid/content/Context;II)V

    .line 182
    .line 183
    .line 184
    aput-object v3, v2, v5

    .line 185
    .line 186
    invoke-virtual {v4, v2}, Lagm;->b([Laij;)V

    .line 187
    .line 188
    .line 189
    new-array v2, v11, [Laij;

    .line 190
    .line 191
    sget-object v3, Larb;->c:Larb;

    .line 192
    .line 193
    aput-object v3, v2, v5

    .line 194
    .line 195
    invoke-virtual {v4, v2}, Lagm;->b([Laij;)V

    .line 196
    .line 197
    .line 198
    new-array v2, v11, [Laij;

    .line 199
    .line 200
    sget-object v3, Larc;->c:Larc;

    .line 201
    .line 202
    aput-object v3, v2, v5

    .line 203
    .line 204
    invoke-virtual {v4, v2}, Lagm;->b([Laij;)V

    .line 205
    .line 206
    .line 207
    new-array v2, v11, [Laij;

    .line 208
    .line 209
    sget-object v3, Lard;->c:Lard;

    .line 210
    .line 211
    aput-object v3, v2, v5

    .line 212
    .line 213
    invoke-virtual {v4, v2}, Lagm;->b([Laij;)V

    .line 214
    .line 215
    .line 216
    new-array v2, v11, [Laij;

    .line 217
    .line 218
    new-instance v3, Lasl;

    .line 219
    .line 220
    invoke-direct {v3, v1}, Lasl;-><init>(Landroid/content/Context;)V

    .line 221
    .line 222
    .line 223
    aput-object v3, v2, v5

    .line 224
    .line 225
    invoke-virtual {v4, v2}, Lagm;->b([Laij;)V

    .line 226
    .line 227
    .line 228
    new-array v2, v11, [Laij;

    .line 229
    .line 230
    new-instance v3, Lari;

    .line 231
    .line 232
    const/16 v6, 0xa

    .line 233
    .line 234
    const/16 v12, 0xb

    .line 235
    .line 236
    invoke-direct {v3, v1, v6, v12}, Lari;-><init>(Landroid/content/Context;II)V

    .line 237
    .line 238
    .line 239
    aput-object v3, v2, v5

    .line 240
    .line 241
    invoke-virtual {v4, v2}, Lagm;->b([Laij;)V

    .line 242
    .line 243
    .line 244
    new-array v2, v11, [Laij;

    .line 245
    .line 246
    sget-object v3, Laqu;->c:Laqu;

    .line 247
    .line 248
    aput-object v3, v2, v5

    .line 249
    .line 250
    invoke-virtual {v4, v2}, Lagm;->b([Laij;)V

    .line 251
    .line 252
    .line 253
    new-array v2, v11, [Laij;

    .line 254
    .line 255
    sget-object v3, Laqv;->c:Laqv;

    .line 256
    .line 257
    aput-object v3, v2, v5

    .line 258
    .line 259
    invoke-virtual {v4, v2}, Lagm;->b([Laij;)V

    .line 260
    .line 261
    .line 262
    new-array v2, v11, [Laij;

    .line 263
    .line 264
    sget-object v3, Laqw;->c:Laqw;

    .line 265
    .line 266
    aput-object v3, v2, v5

    .line 267
    .line 268
    invoke-virtual {v4, v2}, Lagm;->b([Laij;)V

    .line 269
    .line 270
    .line 271
    new-array v2, v11, [Laij;

    .line 272
    .line 273
    sget-object v3, Laqx;->c:Laqx;

    .line 274
    .line 275
    aput-object v3, v2, v5

    .line 276
    .line 277
    invoke-virtual {v4, v2}, Lagm;->b([Laij;)V

    .line 278
    .line 279
    .line 280
    new-array v2, v11, [Laij;

    .line 281
    .line 282
    new-instance v3, Lari;

    .line 283
    .line 284
    const/16 v6, 0x15

    .line 285
    .line 286
    const/16 v12, 0x16

    .line 287
    .line 288
    invoke-direct {v3, v1, v6, v12}, Lari;-><init>(Landroid/content/Context;II)V

    .line 289
    .line 290
    .line 291
    aput-object v3, v2, v5

    .line 292
    .line 293
    invoke-virtual {v4, v2}, Lagm;->b([Laij;)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v4}, Lagm;->c()V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v4}, Lagm;->a()Lagp;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    move-object v12, v1

    .line 304
    check-cast v12, Landroidx/work/impl/WorkDatabase;

    .line 305
    .line 306
    new-instance v19, Losh;

    .line 307
    .line 308
    invoke-virtual {v8}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 309
    .line 310
    .line 311
    move-result-object v14

    .line 312
    const-string v1, "context.applicationContext"

    .line 313
    .line 314
    invoke-static {v14, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    new-instance v15, Lauy;

    .line 318
    .line 319
    invoke-virtual {v14}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    const-string v2, "context.applicationContext"

    .line 324
    .line 325
    invoke-static {v1, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    invoke-direct {v15, v1, v10}, Lauy;-><init>(Landroid/content/Context;Lanm;)V

    .line 329
    .line 330
    .line 331
    new-instance v1, Lava;

    .line 332
    .line 333
    invoke-virtual {v14}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 334
    .line 335
    .line 336
    move-result-object v2

    .line 337
    const-string v3, "context.applicationContext"

    .line 338
    .line 339
    invoke-static {v2, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    invoke-direct {v1, v2, v10}, Lava;-><init>(Landroid/content/Context;Lanm;)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {v14}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    const-string v3, "context.applicationContext"

    .line 350
    .line 351
    invoke-static {v2, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 352
    .line 353
    .line 354
    sget-object v3, Lavk;->a:Ljava/lang/String;

    .line 355
    .line 356
    const-string v3, "context"

    .line 357
    .line 358
    invoke-static {v2, v3}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    new-instance v3, Lavj;

    .line 362
    .line 363
    invoke-direct {v3, v2, v10}, Lavj;-><init>(Landroid/content/Context;Lanm;)V

    .line 364
    .line 365
    .line 366
    new-instance v2, Lavl;

    .line 367
    .line 368
    invoke-virtual {v14}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 369
    .line 370
    .line 371
    move-result-object v4

    .line 372
    const-string v6, "context.applicationContext"

    .line 373
    .line 374
    invoke-static {v4, v6}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 375
    .line 376
    .line 377
    invoke-direct {v2, v4, v10}, Lavl;-><init>(Landroid/content/Context;Lanm;)V

    .line 378
    .line 379
    .line 380
    move-object/from16 v13, v19

    .line 381
    .line 382
    move-object/from16 v16, v1

    .line 383
    .line 384
    move-object/from16 v17, v3

    .line 385
    .line 386
    move-object/from16 v18, v2

    .line 387
    .line 388
    invoke-direct/range {v13 .. v18}, Losh;-><init>(Landroid/content/Context;Lavg;Lava;Lavg;Lavg;)V

    .line 389
    .line 390
    .line 391
    new-instance v13, Larh;

    .line 392
    .line 393
    invoke-virtual {v8}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 394
    .line 395
    .line 396
    move-result-object v1

    .line 397
    invoke-direct {v13, v1, v0, v10, v12}, Larh;-><init>(Landroid/content/Context;Laot;Lanm;Landroidx/work/impl/WorkDatabase;)V

    .line 398
    .line 399
    .line 400
    const-string v1, "context"

    .line 401
    .line 402
    invoke-static {v8, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 403
    .line 404
    .line 405
    const-string v1, "workDatabase"

    .line 406
    .line 407
    invoke-static {v12, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 408
    .line 409
    .line 410
    const-string v1, "p0"

    .line 411
    .line 412
    invoke-static {v8, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    const-string v1, "p3"

    .line 416
    .line 417
    invoke-static {v12, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    new-array v14, v7, [Larj;

    .line 421
    .line 422
    sget v1, Larm;->a:I

    .line 423
    .line 424
    new-instance v1, Latv;

    .line 425
    .line 426
    invoke-direct {v1, v8, v12, v0}, Latv;-><init>(Landroid/content/Context;Landroidx/work/impl/WorkDatabase;Laot;)V

    .line 427
    .line 428
    .line 429
    const-class v2, Landroidx/work/impl/background/systemjob/SystemJobService;

    .line 430
    .line 431
    invoke-static {v8, v2, v11}, Laxw;->a(Landroid/content/Context;Ljava/lang/Class;Z)V

    .line 432
    .line 433
    .line 434
    invoke-static {}, Lapt;->b()V

    .line 435
    .line 436
    .line 437
    aput-object v1, v14, v5

    .line 438
    .line 439
    new-instance v15, Late;

    .line 440
    .line 441
    new-instance v6, Lcsx;

    .line 442
    .line 443
    invoke-direct {v6, v13, v10}, Lcsx;-><init>(Larh;Lanm;)V

    .line 444
    .line 445
    .line 446
    move-object v1, v15

    .line 447
    move-object v2, v8

    .line 448
    move-object/from16 v3, p1

    .line 449
    .line 450
    move-object/from16 v4, v19

    .line 451
    .line 452
    move-object v5, v13

    .line 453
    move-object v7, v10

    .line 454
    invoke-direct/range {v1 .. v7}, Late;-><init>(Landroid/content/Context;Laot;Losh;Larh;Lcsx;Lanm;)V

    .line 455
    .line 456
    .line 457
    aput-object v15, v14, v11

    .line 458
    .line 459
    invoke-static {v14}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 460
    .line 461
    .line 462
    move-result-object v6

    .line 463
    new-instance v11, Lask;

    .line 464
    .line 465
    invoke-virtual {v8}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 466
    .line 467
    .line 468
    move-result-object v2

    .line 469
    move-object v1, v11

    .line 470
    move-object/from16 v3, p1

    .line 471
    .line 472
    move-object v4, v10

    .line 473
    move-object v5, v12

    .line 474
    move-object v7, v13

    .line 475
    move-object/from16 v8, v19

    .line 476
    .line 477
    invoke-direct/range {v1 .. v8}, Lask;-><init>(Landroid/content/Context;Laot;Lanm;Landroidx/work/impl/WorkDatabase;Ljava/util/List;Larh;Losh;)V

    .line 478
    .line 479
    .line 480
    sput-object v11, Lask;->m:Lask;

    .line 481
    .line 482
    :cond_3
    sget-object v0, Lask;->m:Lask;

    .line 483
    .line 484
    sput-object v0, Lask;->l:Lask;

    .line 485
    .line 486
    :cond_4
    monitor-exit v9

    .line 487
    return-void

    .line 488
    :catchall_0
    move-exception v0

    .line 489
    monitor-exit v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 490
    throw v0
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


# virtual methods
.method public final a(Ljava/lang/String;)Lapz;
    .locals 4

    .line 1
    iget-object v0, p0, Lask;->c:Laot;

    .line 2
    .line 3
    iget-object v0, v0, Laot;->i:Lxm;

    .line 4
    .line 5
    iget-object v1, p0, Lask;->j:Lanm;

    .line 6
    .line 7
    iget-object v1, v1, Lanm;->d:Ljava/lang/Object;

    .line 8
    .line 9
    const-string v2, "workManagerImpl.workTask\u2026ecutor.serialTaskExecutor"

    .line 10
    .line 11
    invoke-static {v1, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance v2, Laxp;

    .line 15
    .line 16
    const/4 v3, 0x2

    .line 17
    invoke-direct {v2, p0, p1, v3}, Laxp;-><init>(Lask;Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    const-string p0, "CancelWorkByTag_"

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-static {v0, p0, v1, v2}, Laaw;->f(Lxm;Ljava/lang/String;Ljava/util/concurrent/Executor;Lofi;)Lapz;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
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

.method public final b(Ljava/lang/String;ILnzn;)Lapz;
    .locals 3

    .line 1
    const/4 v0, 0x3

    .line 2
    if-eq p2, v0, :cond_1

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-ne p2, v0, :cond_0

    .line 6
    .line 7
    sget-object p2, Lapg;->b:Lapg;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object p2, Lapg;->a:Lapg;

    .line 11
    .line 12
    :goto_0
    new-instance v0, Larv;

    .line 13
    .line 14
    invoke-static {p3}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    invoke-direct {v0, p0, p1, p2, p3}, Larv;-><init>(Lask;Ljava/lang/String;Lapg;Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Larv;->h()Lapz;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_1
    iget-object p2, p0, Lask;->c:Laot;

    .line 27
    .line 28
    iget-object p2, p2, Laot;->i:Lxm;

    .line 29
    .line 30
    iget-object v0, p0, Lask;->j:Lanm;

    .line 31
    .line 32
    iget-object v0, v0, Lanm;->d:Ljava/lang/Object;

    .line 33
    .line 34
    const-string v1, "workTaskExecutor.serialTaskExecutor"

    .line 35
    .line 36
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    new-instance v1, Laso;

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    invoke-direct {v1, p0, p1, p3, v2}, Laso;-><init>(Lask;Ljava/lang/String;Lnzn;I)V

    .line 43
    .line 44
    .line 45
    const-string p0, "enqueueUniquePeriodic_"

    .line 46
    .line 47
    invoke-virtual {p0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-static {p2, p0, v0, v1}, Laaw;->f(Lxm;Ljava/lang/String;Ljava/util/concurrent/Executor;Lofi;)Lapz;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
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

.method public final e()V
    .locals 2

    .line 1
    sget-object v0, Lask;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x1

    .line 5
    :try_start_0
    iput-boolean v1, p0, Lask;->g:Z

    .line 6
    .line 7
    iget-object v1, p0, Lask;->h:Landroid/content/BroadcastReceiver$PendingResult;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    iput-object v1, p0, Lask;->h:Landroid/content/BroadcastReceiver$PendingResult;

    .line 16
    .line 17
    :cond_0
    monitor-exit v0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p0

    .line 20
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw p0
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
.end method

.method public final f()V
    .locals 2

    .line 1
    iget-object v0, p0, Lask;->c:Laot;

    .line 2
    .line 3
    iget-object v0, v0, Laot;->i:Lxm;

    .line 4
    .line 5
    new-instance v0, Lasj;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lasj;-><init>(Lask;)V

    .line 8
    .line 9
    .line 10
    const-string p0, "ReschedulingWork"

    .line 11
    .line 12
    invoke-static {}, Landroid/os/Trace;->isEnabled()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    :try_start_0
    invoke-static {p0}, Lwr;->l(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-interface {v0}, Lofi;->a()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void

    .line 30
    :catchall_0
    move-exception p0

    .line 31
    if-nez v1, :cond_2

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 35
    .line 36
    .line 37
    :goto_0
    throw p0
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

.method public final g(Lawe;I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lask;->j:Lanm;

    .line 2
    .line 3
    new-instance v1, Layc;

    .line 4
    .line 5
    iget-object p0, p0, Lask;->f:Larh;

    .line 6
    .line 7
    new-instance v2, Lbdx;

    .line 8
    .line 9
    invoke-direct {v2, p1}, Lbdx;-><init>(Lawe;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    invoke-direct {v1, p0, v2, p1, p2}, Layc;-><init>(Larh;Lbdx;ZI)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lanm;->n(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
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
