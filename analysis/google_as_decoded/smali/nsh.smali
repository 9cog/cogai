.class final Lnsh;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lnsi;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Lnsi;I)V
    .locals 0

    .line 1
    iput p2, p0, Lnsh;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Lnsh;->a:Lnsi;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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


# virtual methods
.method public final run()V
    .locals 13

    .line 1
    iget v0, p0, Lnsh;->b:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Lnsh;->a:Lnsi;

    .line 8
    .line 9
    monitor-enter v0

    .line 10
    :try_start_0
    iget-object v3, p0, Lnsh;->a:Lnsi;

    .line 11
    .line 12
    iget v4, v3, Lnsi;->j:I

    .line 13
    .line 14
    const/4 v5, 0x6

    .line 15
    if-eq v4, v5, :cond_0

    .line 16
    .line 17
    iput v5, v3, Lnsi;->j:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v1, v2

    .line 21
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    iget-object p0, p0, Lnsh;->a:Lnsi;

    .line 25
    .line 26
    sget-object v0, Lnkf;->k:Lnkf;

    .line 27
    .line 28
    const-string v1, "Keepalive failed. The connection is likely gone"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object p0, p0, Lnsi;->k:Lnzl;

    .line 35
    .line 36
    iget-object p0, p0, Lnzl;->a:Ljava/lang/Object;

    .line 37
    .line 38
    invoke-interface {p0, v0}, Lnpn;->p(Lnkf;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void

    .line 42
    :catchall_0
    move-exception p0

    .line 43
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    throw p0

    .line 45
    :cond_2
    iget-object v0, p0, Lnsh;->a:Lnsi;

    .line 46
    .line 47
    monitor-enter v0

    .line 48
    :try_start_2
    iget-object v3, p0, Lnsh;->a:Lnsi;

    .line 49
    .line 50
    const/4 v4, 0x0

    .line 51
    iput-object v4, v3, Lnsi;->e:Ljava/util/concurrent/ScheduledFuture;

    .line 52
    .line 53
    iget v5, v3, Lnsi;->j:I

    .line 54
    .line 55
    const/4 v6, 0x2

    .line 56
    if-ne v5, v6, :cond_3

    .line 57
    .line 58
    const/4 v5, 0x4

    .line 59
    iput v5, v3, Lnsi;->j:I

    .line 60
    .line 61
    iget-object v5, v3, Lnsi;->b:Ljava/util/concurrent/ScheduledExecutorService;

    .line 62
    .line 63
    iget-object v6, v3, Lnsi;->f:Ljava/lang/Runnable;

    .line 64
    .line 65
    iget-wide v7, v3, Lnsi;->i:J

    .line 66
    .line 67
    sget-object v9, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 68
    .line 69
    invoke-interface {v5, v6, v7, v8, v9}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    iput-object v5, v3, Lnsi;->d:Ljava/util/concurrent/ScheduledFuture;

    .line 74
    .line 75
    move v3, v1

    .line 76
    goto :goto_1

    .line 77
    :cond_3
    const/4 v7, 0x3

    .line 78
    if-ne v5, v7, :cond_4

    .line 79
    .line 80
    iget-object v5, v3, Lnsi;->b:Ljava/util/concurrent/ScheduledExecutorService;

    .line 81
    .line 82
    iget-object v7, v3, Lnsi;->g:Ljava/lang/Runnable;

    .line 83
    .line 84
    iget-wide v8, v3, Lnsi;->h:J

    .line 85
    .line 86
    iget-object v10, v3, Lnsi;->c:Lkzz;

    .line 87
    .line 88
    sget-object v11, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 89
    .line 90
    invoke-virtual {v10, v11}, Lkzz;->a(Ljava/util/concurrent/TimeUnit;)J

    .line 91
    .line 92
    .line 93
    move-result-wide v10

    .line 94
    sub-long/2addr v8, v10

    .line 95
    sget-object v10, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 96
    .line 97
    invoke-interface {v5, v7, v8, v9, v10}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    iput-object v5, v3, Lnsi;->e:Ljava/util/concurrent/ScheduledFuture;

    .line 102
    .line 103
    iget-object v3, p0, Lnsh;->a:Lnsi;

    .line 104
    .line 105
    iput v6, v3, Lnsi;->j:I

    .line 106
    .line 107
    :cond_4
    move v3, v2

    .line 108
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 109
    if-eqz v3, :cond_b

    .line 110
    .line 111
    iget-object p0, p0, Lnsh;->a:Lnsi;

    .line 112
    .line 113
    iget-object p0, p0, Lnsi;->k:Lnzl;

    .line 114
    .line 115
    iget-object v0, p0, Lnzl;->a:Ljava/lang/Object;

    .line 116
    .line 117
    new-instance v3, Lpac;

    .line 118
    .line 119
    invoke-direct {v3, p0, v4}, Lpac;-><init>(Ljava/lang/Object;[B)V

    .line 120
    .line 121
    .line 122
    move-object p0, v0

    .line 123
    check-cast p0, Lnyu;

    .line 124
    .line 125
    iget-object p0, p0, Lnyu;->j:Ljava/lang/Object;

    .line 126
    .line 127
    sget-object v4, Llzj;->a:Llzj;

    .line 128
    .line 129
    monitor-enter p0

    .line 130
    :try_start_3
    move-object v5, v0

    .line 131
    check-cast v5, Lnyu;

    .line 132
    .line 133
    iget-object v5, v5, Lnyu;->h:Lnye;

    .line 134
    .line 135
    if-eqz v5, :cond_5

    .line 136
    .line 137
    move v5, v1

    .line 138
    goto :goto_2

    .line 139
    :cond_5
    move v5, v2

    .line 140
    :goto_2
    invoke-static {v5}, Lhgz;->am(Z)V

    .line 141
    .line 142
    .line 143
    move-object v5, v0

    .line 144
    check-cast v5, Lnyu;

    .line 145
    .line 146
    iget-boolean v5, v5, Lnyu;->r:Z

    .line 147
    .line 148
    if-eqz v5, :cond_6

    .line 149
    .line 150
    check-cast v0, Lnyu;

    .line 151
    .line 152
    invoke-virtual {v0}, Lnyu;->g()Ljava/lang/Throwable;

    .line 153
    .line 154
    .line 155
    invoke-static {v3, v4}, Lnrn;->b(Lpac;Ljava/util/concurrent/Executor;)V

    .line 156
    .line 157
    .line 158
    monitor-exit p0

    .line 159
    return-void

    .line 160
    :cond_6
    move-object v5, v0

    .line 161
    check-cast v5, Lnyu;

    .line 162
    .line 163
    iget-object v5, v5, Lnyu;->q:Lnrn;

    .line 164
    .line 165
    if-eqz v5, :cond_7

    .line 166
    .line 167
    const-wide/16 v6, 0x0

    .line 168
    .line 169
    move v1, v2

    .line 170
    goto :goto_3

    .line 171
    :cond_7
    move-object v5, v0

    .line 172
    check-cast v5, Lnyu;

    .line 173
    .line 174
    iget-object v5, v5, Lnyu;->e:Ljava/util/Random;

    .line 175
    .line 176
    invoke-virtual {v5}, Ljava/util/Random;->nextLong()J

    .line 177
    .line 178
    .line 179
    move-result-wide v6

    .line 180
    new-instance v5, Lkzz;

    .line 181
    .line 182
    invoke-direct {v5}, Lkzz;-><init>()V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v5}, Lkzz;->d()V

    .line 186
    .line 187
    .line 188
    new-instance v8, Lnrn;

    .line 189
    .line 190
    invoke-direct {v8, v6, v7, v5}, Lnrn;-><init>(JLkzz;)V

    .line 191
    .line 192
    .line 193
    move-object v5, v0

    .line 194
    check-cast v5, Lnyu;

    .line 195
    .line 196
    iput-object v8, v5, Lnyu;->q:Lnrn;

    .line 197
    .line 198
    move-object v5, v0

    .line 199
    check-cast v5, Lnyu;

    .line 200
    .line 201
    iget-object v5, v5, Lnyu;->D:Lnxx;

    .line 202
    .line 203
    iget-wide v9, v5, Lnxx;->e:J

    .line 204
    .line 205
    const-wide/16 v11, 0x1

    .line 206
    .line 207
    add-long/2addr v9, v11

    .line 208
    iput-wide v9, v5, Lnxx;->e:J

    .line 209
    .line 210
    move-object v5, v8

    .line 211
    :goto_3
    if-eqz v1, :cond_8

    .line 212
    .line 213
    check-cast v0, Lnyu;

    .line 214
    .line 215
    iget-object v0, v0, Lnyu;->h:Lnye;

    .line 216
    .line 217
    const/16 v1, 0x20

    .line 218
    .line 219
    ushr-long v8, v6, v1

    .line 220
    .line 221
    long-to-int v1, v8

    .line 222
    long-to-int v6, v6

    .line 223
    invoke-virtual {v0, v2, v1, v6}, Lnye;->d(ZII)V

    .line 224
    .line 225
    .line 226
    :cond_8
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 227
    monitor-enter v5

    .line 228
    :try_start_4
    iget-boolean p0, v5, Lnrn;->d:Z

    .line 229
    .line 230
    if-nez p0, :cond_9

    .line 231
    .line 232
    iget-object p0, v5, Lnrn;->c:Ljava/util/Map;

    .line 233
    .line 234
    invoke-interface {p0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    monitor-exit v5

    .line 238
    return-void

    .line 239
    :cond_9
    iget-object p0, v5, Lnrn;->e:Ljava/lang/Throwable;

    .line 240
    .line 241
    if-eqz p0, :cond_a

    .line 242
    .line 243
    new-instance p0, Lnrm;

    .line 244
    .line 245
    invoke-direct {p0, v3}, Lnrm;-><init>(Lpac;)V

    .line 246
    .line 247
    .line 248
    goto :goto_4

    .line 249
    :cond_a
    new-instance p0, Lnrl;

    .line 250
    .line 251
    invoke-direct {p0}, Lnrl;-><init>()V

    .line 252
    .line 253
    .line 254
    :goto_4
    monitor-exit v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 255
    invoke-static {v4, p0}, Lnrn;->a(Ljava/util/concurrent/Executor;Ljava/lang/Runnable;)V

    .line 256
    .line 257
    .line 258
    return-void

    .line 259
    :catchall_1
    move-exception p0

    .line 260
    :try_start_5
    monitor-exit v5
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 261
    throw p0

    .line 262
    :catchall_2
    move-exception v0

    .line 263
    :try_start_6
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 264
    throw v0

    .line 265
    :cond_b
    return-void

    .line 266
    :catchall_3
    move-exception p0

    .line 267
    :try_start_7
    monitor-exit v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 268
    throw p0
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
