.class public Lcom/google/android/apps/miphone/aiai/AiaiApplication;
.super Lbkn;
.source "PG"

# interfaces
.implements Laos;


# static fields
.field private static final f:Llph;


# instance fields
.field public a:Lbjw;

.field public b:Lbke;

.field public c:Laql;

.field public d:Lnco;

.field public e:Lftc;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfkx;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/AiaiApplication;->f:Llph;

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
    invoke-direct {p0}, Lbkn;-><init>()V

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
.method public final a()Laot;
    .locals 2

    .line 1
    new-instance v0, Ljju;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, v1}, Ljju;-><init>([B[B)V

    .line 5
    .line 6
    .line 7
    const/16 v1, 0x3e8

    .line 8
    .line 9
    iput v1, v0, Ljju;->a:I

    .line 10
    .line 11
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/AiaiApplication;->c:Laql;

    .line 12
    .line 13
    const-string v1, "workerFactory"

    .line 14
    .line 15
    invoke-static {p0, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iput-object p0, v0, Ljju;->b:Ljava/lang/Object;

    .line 19
    .line 20
    new-instance p0, Laot;

    .line 21
    .line 22
    invoke-direct {p0, v0}, Laot;-><init>(Ljju;)V

    .line 23
    .line 24
    .line 25
    return-object p0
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

.method public final onCreate()V
    .locals 8

    .line 1
    invoke-super {p0}, Lbkn;->onCreate()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/AiaiApplication;->e:Lftc;

    .line 5
    .line 6
    iget-object v0, v0, Lftc;->a:Ljava/lang/Object;

    .line 7
    .line 8
    sget-object v1, Llqt;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-virtual {v1, v3, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_6

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    sget-object v0, Llrd;->c:Llrb;

    .line 21
    .line 22
    :cond_0
    sget-object v1, Llqz;->d:Ljava/util/concurrent/atomic/AtomicReference;

    .line 23
    .line 24
    invoke-static {v1, v0}, La;->r(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_5

    .line 29
    .line 30
    invoke-static {}, Llqz;->c()V

    .line 31
    .line 32
    .line 33
    sget-object v0, Llra;->a:Llra;

    .line 34
    .line 35
    iget-object v0, v0, Llra;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 36
    .line 37
    sget-object v1, Llrg;->a:Llre;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-static {}, Ldph;->c()Z

    .line 43
    .line 44
    .line 45
    invoke-static {}, Lcom/google/android/apps/miphone/aiai/AiaiApplication;->getProcessName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {}, Landroid/app/Application;->getProcessName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const-string v2, "com.google.android.as"

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    const-string v4, "onCreate"

    .line 60
    .line 61
    const-string v5, "com/google/android/apps/miphone/aiai/AiaiApplication"

    .line 62
    .line 63
    const-string v6, "AiaiApplication.java"

    .line 64
    .line 65
    if-nez v2, :cond_2

    .line 66
    .line 67
    const-string v2, "com.google.android.as:nonpersistent"

    .line 68
    .line 69
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-nez v2, :cond_2

    .line 74
    .line 75
    const-string v2, "com.google.android.as:captions"

    .line 76
    .line 77
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_1
    sget-object p0, Lcom/google/android/apps/miphone/aiai/AiaiApplication;->f:Llph;

    .line 85
    .line 86
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    check-cast p0, Llpe;

    .line 91
    .line 92
    const/16 v1, 0x47

    .line 93
    .line 94
    invoke-interface {p0, v5, v4, v1, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    check-cast p0, Llpe;

    .line 99
    .line 100
    const-string v1, "AiAi onCreate: process=%s => skipping AiAi init"

    .line 101
    .line 102
    invoke-interface {p0, v1, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :cond_2
    :goto_0
    sget-object v1, Lcom/google/android/apps/miphone/aiai/AiaiApplication;->f:Llph;

    .line 107
    .line 108
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    check-cast v2, Llpe;

    .line 113
    .line 114
    const/16 v7, 0x4a

    .line 115
    .line 116
    invoke-interface {v2, v5, v4, v7, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    check-cast v2, Llpe;

    .line 121
    .line 122
    const-string v7, "AiAi onCreate: process=%s, isDebug=%b"

    .line 123
    .line 124
    invoke-interface {v2, v7, v0, v3}, Llpe;->H(Ljava/lang/String;Ljava/lang/Object;Z)V

    .line 125
    .line 126
    .line 127
    iget-object v2, p0, Lcom/google/android/apps/miphone/aiai/AiaiApplication;->b:Lbke;

    .line 128
    .line 129
    invoke-static {v2}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    .line 130
    .line 131
    .line 132
    invoke-static {}, Ldph;->c()Z

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    if-eqz v2, :cond_3

    .line 137
    .line 138
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    check-cast p0, Llpe;

    .line 143
    .line 144
    const/16 v1, 0x53

    .line 145
    .line 146
    invoke-interface {p0, v5, v4, v1, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    check-cast p0, Llpe;

    .line 151
    .line 152
    const-string v1, "AiAi onCreate: process=%s => skipping AiAi init (init not required)"

    .line 153
    .line 154
    invoke-interface {p0, v1, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    return-void

    .line 158
    :cond_3
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/AiaiApplication;->a:Lbjw;

    .line 159
    .line 160
    invoke-static {}, Ldph;->d()Z

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    if-eqz v0, :cond_4

    .line 165
    .line 166
    iget-object v0, p0, Lbjw;->a:Lnco;

    .line 167
    .line 168
    sget-object v1, Lbnr;->a:Lbnr;

    .line 169
    .line 170
    sget-object v2, Lbns;->a:Lbns;

    .line 171
    .line 172
    invoke-virtual {p0, v0, v1, v2}, Lbjw;->a(Lnco;Lbnr;Lbns;)V

    .line 173
    .line 174
    .line 175
    iget-object v0, p0, Lbjw;->d:Lnco;

    .line 176
    .line 177
    sget-object v1, Lbnr;->a:Lbnr;

    .line 178
    .line 179
    sget-object v2, Lbns;->b:Lbns;

    .line 180
    .line 181
    invoke-virtual {p0, v0, v1, v2}, Lbjw;->a(Lnco;Lbnr;Lbns;)V

    .line 182
    .line 183
    .line 184
    goto :goto_1

    .line 185
    :cond_4
    iget-object v0, p0, Lbjw;->b:Lnco;

    .line 186
    .line 187
    sget-object v1, Lbnr;->b:Lbnr;

    .line 188
    .line 189
    sget-object v2, Lbns;->a:Lbns;

    .line 190
    .line 191
    invoke-virtual {p0, v0, v1, v2}, Lbjw;->a(Lnco;Lbnr;Lbns;)V

    .line 192
    .line 193
    .line 194
    iget-object v0, p0, Lbjw;->e:Lnco;

    .line 195
    .line 196
    sget-object v1, Lbnr;->b:Lbnr;

    .line 197
    .line 198
    sget-object v2, Lbns;->b:Lbns;

    .line 199
    .line 200
    invoke-virtual {p0, v0, v1, v2}, Lbjw;->a(Lnco;Lbnr;Lbns;)V

    .line 201
    .line 202
    .line 203
    :goto_1
    iget-object v0, p0, Lbjw;->c:Lnco;

    .line 204
    .line 205
    sget-object v1, Lbnr;->c:Lbnr;

    .line 206
    .line 207
    sget-object v2, Lbns;->a:Lbns;

    .line 208
    .line 209
    invoke-virtual {p0, v0, v1, v2}, Lbjw;->a(Lnco;Lbnr;Lbns;)V

    .line 210
    .line 211
    .line 212
    iget-object v0, p0, Lbjw;->f:Lnco;

    .line 213
    .line 214
    sget-object v1, Lbnr;->c:Lbnr;

    .line 215
    .line 216
    sget-object v2, Lbns;->b:Lbns;

    .line 217
    .line 218
    invoke-virtual {p0, v0, v1, v2}, Lbjw;->a(Lnco;Lbnr;Lbns;)V

    .line 219
    .line 220
    .line 221
    sget p0, Leor;->a:I

    .line 222
    .line 223
    const-string p0, "AiAi"

    .line 224
    .line 225
    invoke-static {p0}, Lilj;->a(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    return-void

    .line 229
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 230
    .line 231
    const-string v0, "Logger backends can only be configured once."

    .line 232
    .line 233
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    throw p0

    .line 237
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 238
    .line 239
    const-string v0, "Logger backend configuration may only occur once."

    .line 240
    .line 241
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    throw p0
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

.method public final onTrimMemory(I)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Lbkn;->onTrimMemory(I)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/google/android/apps/miphone/aiai/AiaiApplication;->f:Llph;

    .line 5
    .line 6
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Llpe;

    .line 11
    .line 12
    const-string v1, "onTrimMemory"

    .line 13
    .line 14
    const/16 v2, 0x61

    .line 15
    .line 16
    const-string v3, "com/google/android/apps/miphone/aiai/AiaiApplication"

    .line 17
    .line 18
    const-string v4, "AiaiApplication.java"

    .line 19
    .line 20
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Llpe;

    .line 25
    .line 26
    const-string v1, "onTrimMemory() with level %d"

    .line 27
    .line 28
    invoke-interface {v0, v1, p1}, Llpe;->t(Ljava/lang/String;I)V

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/AiaiApplication;->d:Lnco;

    .line 32
    .line 33
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Lfqf;

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lfqf;->e(I)V

    .line 40
    .line 41
    .line 42
    return-void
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
