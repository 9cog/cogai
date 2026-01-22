.class public final synthetic Lkch;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lkbj;


# direct methods
.method public synthetic constructor <init>(Lkbj;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lkch;->a:Lkbj;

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
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    new-instance v0, Lkcs;

    .line 2
    .line 3
    invoke-direct {v0}, Lkcs;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lkch;->a:Lkbj;

    .line 7
    .line 8
    iget-object v1, p0, Lkbj;->b:Ljava/lang/Object;

    .line 9
    .line 10
    iget-object v2, p0, Lkbj;->c:Ljava/lang/Object;

    .line 11
    .line 12
    iget-object p0, p0, Lkbj;->a:Ljava/lang/Object;

    .line 13
    .line 14
    sget-object v3, Lkbk;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 15
    .line 16
    monitor-enter v3

    .line 17
    :try_start_0
    move-object v4, v2

    .line 18
    check-cast v4, Lmpe;

    .line 19
    .line 20
    iget-object v4, v4, Lmpe;->b:Ljava/lang/Object;

    .line 21
    .line 22
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    const-string p0, "SurveyController"

    .line 29
    .line 30
    const-string v0, "No trigger ID set, ignoring show request."

    .line 31
    .line 32
    invoke-static {p0, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    sget-object p0, Lkbg;->d:Lkbg;

    .line 36
    .line 37
    move-object v0, v2

    .line 38
    check-cast v0, Lmpe;

    .line 39
    .line 40
    iget-object v0, v0, Lmpe;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v2, Lmpe;

    .line 43
    .line 44
    iget-object v1, v2, Lmpe;->b:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v1, Ljava/lang/String;

    .line 47
    .line 48
    check-cast v0, Leqc;

    .line 49
    .line 50
    invoke-virtual {v0, v1, p0}, Leqc;->a(Ljava/lang/String;Lkbg;)V

    .line 51
    .line 52
    .line 53
    monitor-exit v3

    .line 54
    return-void

    .line 55
    :cond_0
    invoke-static {}, Lhnd;->K()Lj$/time/Instant;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-virtual {v4}, Lj$/time/Instant;->toEpochMilli()J

    .line 60
    .line 61
    .line 62
    move-result-wide v4

    .line 63
    move-object v6, v1

    .line 64
    check-cast v6, Lkbk;

    .line 65
    .line 66
    iput-wide v4, v6, Lkbk;->g:J

    .line 67
    .line 68
    check-cast v1, Lkbk;

    .line 69
    .line 70
    iget-object v1, v1, Lkbk;->c:Lkbl;

    .line 71
    .line 72
    move-object v4, v2

    .line 73
    check-cast v4, Lmpe;

    .line 74
    .line 75
    iget-object v4, v4, Lmpe;->b:Ljava/lang/Object;

    .line 76
    .line 77
    invoke-static {}, Lhnd;->K()Lj$/time/Instant;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    invoke-virtual {v5}, Lj$/time/Instant;->toEpochMilli()J

    .line 82
    .line 83
    .line 84
    move-result-wide v5

    .line 85
    iget-object v1, v1, Lkbl;->c:Ljava/util/Map;

    .line 86
    .line 87
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    invoke-interface {v1, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    sget-object v1, Lmxg;->a:Lmxg;

    .line 95
    .line 96
    invoke-virtual {v1}, Lmnz;->createBuilder()Lmns;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    move-object v4, v2

    .line 101
    check-cast v4, Lmpe;

    .line 102
    .line 103
    iget-object v4, v4, Lmpe;->b:Ljava/lang/Object;

    .line 104
    .line 105
    iget-object v5, v1, Lmns;->b:Lmnz;

    .line 106
    .line 107
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 108
    .line 109
    .line 110
    move-result v5

    .line 111
    if-nez v5, :cond_1

    .line 112
    .line 113
    invoke-virtual {v1}, Lmns;->o()V

    .line 114
    .line 115
    .line 116
    :cond_1
    iget-object v5, v1, Lmns;->b:Lmnz;

    .line 117
    .line 118
    check-cast v5, Lmxg;

    .line 119
    .line 120
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    .line 122
    .line 123
    check-cast v4, Ljava/lang/String;

    .line 124
    .line 125
    iput-object v4, v5, Lmxg;->b:Ljava/lang/String;

    .line 126
    .line 127
    sget-object v4, Lkcr;->c:Lkgj;

    .line 128
    .line 129
    sget-object v4, Lkcr;->b:Landroid/content/Context;

    .line 130
    .line 131
    invoke-static {}, Lkcr;->d()V

    .line 132
    .line 133
    .line 134
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    invoke-virtual {v4}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    sget-object v4, Lkcr;->c:Lkgj;

    .line 142
    .line 143
    sget-object v4, Lkcr;->b:Landroid/content/Context;

    .line 144
    .line 145
    invoke-static {}, Lkcr;->b()V

    .line 146
    .line 147
    .line 148
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 149
    .line 150
    .line 151
    move-result-object v4

    .line 152
    invoke-virtual {v4}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    invoke-static {v4}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    iget-object v5, v1, Lmns;->b:Lmnz;

    .line 161
    .line 162
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 163
    .line 164
    .line 165
    move-result v5

    .line 166
    if-nez v5, :cond_2

    .line 167
    .line 168
    invoke-virtual {v1}, Lmns;->o()V

    .line 169
    .line 170
    .line 171
    :cond_2
    iget-object v5, v1, Lmns;->b:Lmnz;

    .line 172
    .line 173
    check-cast v5, Lmxg;

    .line 174
    .line 175
    iget-object v6, v5, Lmxg;->c:Lmoo;

    .line 176
    .line 177
    invoke-interface {v6}, Lmoo;->c()Z

    .line 178
    .line 179
    .line 180
    move-result v7

    .line 181
    if-nez v7, :cond_3

    .line 182
    .line 183
    invoke-static {v6}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 184
    .line 185
    .line 186
    move-result-object v6

    .line 187
    iput-object v6, v5, Lmxg;->c:Lmoo;

    .line 188
    .line 189
    :cond_3
    iget-object v5, v5, Lmxg;->c:Lmoo;

    .line 190
    .line 191
    invoke-static {v4, v5}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 192
    .line 193
    .line 194
    iget-object v4, v1, Lmns;->b:Lmnz;

    .line 195
    .line 196
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 197
    .line 198
    .line 199
    move-result v4

    .line 200
    if-nez v4, :cond_4

    .line 201
    .line 202
    invoke-virtual {v1}, Lmns;->o()V

    .line 203
    .line 204
    .line 205
    :cond_4
    iget-object v4, v1, Lmns;->b:Lmnz;

    .line 206
    .line 207
    check-cast v4, Lmxg;

    .line 208
    .line 209
    const/4 v5, 0x0

    .line 210
    iput-boolean v5, v4, Lmxg;->d:Z

    .line 211
    .line 212
    invoke-virtual {v1}, Lmns;->j()Lmnz;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    check-cast v1, Lmxg;

    .line 217
    .line 218
    move-object v4, v2

    .line 219
    check-cast v4, Lmpe;

    .line 220
    .line 221
    iget-object v4, v4, Lmpe;->d:Ljava/lang/Object;

    .line 222
    .line 223
    check-cast v4, Landroid/content/Context;

    .line 224
    .line 225
    invoke-static {v4}, Lkcu;->d(Landroid/content/Context;)Lmvr;

    .line 226
    .line 227
    .line 228
    move-result-object v4

    .line 229
    sget-object v6, Lmvi;->a:Lmvi;

    .line 230
    .line 231
    invoke-virtual {v6}, Lmnz;->createBuilder()Lmns;

    .line 232
    .line 233
    .line 234
    move-result-object v6

    .line 235
    iget-object v7, v6, Lmns;->b:Lmnz;

    .line 236
    .line 237
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 238
    .line 239
    .line 240
    move-result v7

    .line 241
    if-nez v7, :cond_5

    .line 242
    .line 243
    invoke-virtual {v6}, Lmns;->o()V

    .line 244
    .line 245
    .line 246
    :cond_5
    iget-object v7, v6, Lmns;->b:Lmnz;

    .line 247
    .line 248
    move-object v8, v7

    .line 249
    check-cast v8, Lmvi;

    .line 250
    .line 251
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 252
    .line 253
    .line 254
    iput-object v1, v8, Lmvi;->c:Lmxg;

    .line 255
    .line 256
    iget v1, v8, Lmvi;->b:I

    .line 257
    .line 258
    or-int/lit8 v1, v1, 0x1

    .line 259
    .line 260
    iput v1, v8, Lmvi;->b:I

    .line 261
    .line 262
    invoke-virtual {v7}, Lmnz;->isMutable()Z

    .line 263
    .line 264
    .line 265
    move-result v1

    .line 266
    if-nez v1, :cond_6

    .line 267
    .line 268
    invoke-virtual {v6}, Lmns;->o()V

    .line 269
    .line 270
    .line 271
    :cond_6
    iget-object v1, v6, Lmns;->b:Lmnz;

    .line 272
    .line 273
    check-cast v1, Lmvi;

    .line 274
    .line 275
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 276
    .line 277
    .line 278
    iput-object v4, v1, Lmvi;->d:Lmvr;

    .line 279
    .line 280
    iget v4, v1, Lmvi;->b:I

    .line 281
    .line 282
    const/4 v7, 0x2

    .line 283
    or-int/2addr v4, v7

    .line 284
    iput v4, v1, Lmvi;->b:I

    .line 285
    .line 286
    invoke-virtual {v6}, Lmns;->j()Lmnz;

    .line 287
    .line 288
    .line 289
    move-result-object v1

    .line 290
    check-cast v1, Lmvi;

    .line 291
    .line 292
    new-instance v4, Lkcs;

    .line 293
    .line 294
    invoke-direct {v4}, Lkcs;-><init>()V

    .line 295
    .line 296
    .line 297
    if-nez v1, :cond_7

    .line 298
    .line 299
    const-string p0, "NetworkCallerHttp"

    .line 300
    .line 301
    const-string v1, "Survey trigger request event was null"

    .line 302
    .line 303
    invoke-static {p0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 304
    .line 305
    .line 306
    goto :goto_0

    .line 307
    :cond_7
    invoke-static {}, Lkbv;->a()Ljava/util/concurrent/Executor;

    .line 308
    .line 309
    .line 310
    move-result-object v6

    .line 311
    new-instance v8, Lkbz;

    .line 312
    .line 313
    check-cast p0, Lkcj;

    .line 314
    .line 315
    invoke-direct {v8, p0, v1, v4, v7}, Lkbz;-><init>(Lkcj;Lmnz;Lkcs;I)V

    .line 316
    .line 317
    .line 318
    invoke-interface {v6, v8}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 319
    .line 320
    .line 321
    :goto_0
    sget-object p0, Lmty;->a:Lmty;

    .line 322
    .line 323
    invoke-virtual {p0}, Lmnz;->createBuilder()Lmns;

    .line 324
    .line 325
    .line 326
    move-result-object p0

    .line 327
    move-object v1, v2

    .line 328
    check-cast v1, Lmpe;

    .line 329
    .line 330
    iget-object v1, v1, Lmpe;->b:Ljava/lang/Object;

    .line 331
    .line 332
    iget-object v4, p0, Lmns;->b:Lmnz;

    .line 333
    .line 334
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 335
    .line 336
    .line 337
    move-result v4

    .line 338
    if-nez v4, :cond_8

    .line 339
    .line 340
    invoke-virtual {p0}, Lmns;->o()V

    .line 341
    .line 342
    .line 343
    :cond_8
    iget-object v4, p0, Lmns;->b:Lmnz;

    .line 344
    .line 345
    move-object v6, v4

    .line 346
    check-cast v6, Lmty;

    .line 347
    .line 348
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 349
    .line 350
    .line 351
    check-cast v1, Ljava/lang/String;

    .line 352
    .line 353
    iput-object v1, v6, Lmty;->b:Ljava/lang/String;

    .line 354
    .line 355
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 356
    .line 357
    .line 358
    move-result v1

    .line 359
    if-nez v1, :cond_9

    .line 360
    .line 361
    invoke-virtual {p0}, Lmns;->o()V

    .line 362
    .line 363
    .line 364
    :cond_9
    iget-object v1, p0, Lmns;->b:Lmnz;

    .line 365
    .line 366
    move-object v4, v1

    .line 367
    check-cast v4, Lmty;

    .line 368
    .line 369
    iput-boolean v5, v4, Lmty;->c:Z

    .line 370
    .line 371
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 372
    .line 373
    .line 374
    move-result v1

    .line 375
    if-nez v1, :cond_a

    .line 376
    .line 377
    invoke-virtual {p0}, Lmns;->o()V

    .line 378
    .line 379
    .line 380
    :cond_a
    iget-object v1, p0, Lmns;->b:Lmnz;

    .line 381
    .line 382
    check-cast v1, Lmty;

    .line 383
    .line 384
    iput-boolean v5, v1, Lmty;->d:Z

    .line 385
    .line 386
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 387
    .line 388
    .line 389
    move-result-object p0

    .line 390
    check-cast p0, Lmty;

    .line 391
    .line 392
    check-cast v2, Lmpe;

    .line 393
    .line 394
    iget-object v1, v2, Lmpe;->d:Ljava/lang/Object;

    .line 395
    .line 396
    sget-object v2, Lkcr;->c:Lkgj;

    .line 397
    .line 398
    sget-object v2, Lkcr;->b:Landroid/content/Context;

    .line 399
    .line 400
    invoke-static {}, Lkcr;->d()V

    .line 401
    .line 402
    .line 403
    invoke-static {}, Llzt;->e()Llzt;

    .line 404
    .line 405
    .line 406
    move-result-object v2

    .line 407
    sget-object v4, Lmtz;->a:Lmtz;

    .line 408
    .line 409
    invoke-virtual {v4}, Lmnz;->createBuilder()Lmns;

    .line 410
    .line 411
    .line 412
    move-result-object v4

    .line 413
    iget-object v5, v4, Lmns;->b:Lmnz;

    .line 414
    .line 415
    invoke-virtual {v5}, Lmnz;->isMutable()Z

    .line 416
    .line 417
    .line 418
    move-result v5

    .line 419
    if-nez v5, :cond_b

    .line 420
    .line 421
    invoke-virtual {v4}, Lmns;->o()V

    .line 422
    .line 423
    .line 424
    :cond_b
    iget-object v5, v4, Lmns;->b:Lmnz;

    .line 425
    .line 426
    check-cast v5, Lmtz;

    .line 427
    .line 428
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 429
    .line 430
    .line 431
    iput-object p0, v5, Lmtz;->c:Ljava/lang/Object;

    .line 432
    .line 433
    const/4 p0, 0x3

    .line 434
    iput p0, v5, Lmtz;->b:I

    .line 435
    .line 436
    invoke-virtual {v4}, Lmns;->j()Lmnz;

    .line 437
    .line 438
    .line 439
    move-result-object p0

    .line 440
    check-cast p0, Lmtz;

    .line 441
    .line 442
    invoke-virtual {v0}, Lkcs;->b()Lmqg;

    .line 443
    .line 444
    .line 445
    move-result-object v4

    .line 446
    invoke-virtual {v0}, Lkcs;->a()Lmnj;

    .line 447
    .line 448
    .line 449
    move-result-object v0

    .line 450
    check-cast v1, Landroid/content/Context;

    .line 451
    .line 452
    invoke-virtual {v2, p0, v4, v0, v1}, Llzt;->c(Lmtz;Lmqg;Lmnj;Landroid/content/Context;)V

    .line 453
    .line 454
    .line 455
    monitor-exit v3

    .line 456
    return-void

    .line 457
    :catchall_0
    move-exception p0

    .line 458
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 459
    throw p0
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
