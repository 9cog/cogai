.class public final synthetic Lcxs;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcxv;

.field public final synthetic b:Lcxf;

.field public final synthetic c:Lcxl;


# direct methods
.method public synthetic constructor <init>(Lcxv;Lcxf;Lcxl;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcxs;->a:Lcxv;

    .line 5
    .line 6
    iput-object p2, p0, Lcxs;->b:Lcxf;

    .line 7
    .line 8
    iput-object p3, p0, Lcxs;->c:Lcxl;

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
.method public final run()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcxs;->a:Lcxv;

    .line 2
    .line 3
    iget-object v1, p0, Lcxs;->b:Lcxf;

    .line 4
    .line 5
    :try_start_0
    invoke-interface {v1}, Lcxf;->asBinder()Landroid/os/IBinder;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    new-instance v3, Lcxq;

    .line 10
    .line 11
    invoke-direct {v3, v0}, Lcxq;-><init>(Lcxv;)V

    .line 12
    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-interface {v2, v3, v4}, Landroid/os/IBinder;->linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V

    .line 16
    .line 17
    .line 18
    iput-object v1, v0, Lcxv;->h:Lcxf;
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    iget-object p0, p0, Lcxs;->c:Lcxl;

    .line 21
    .line 22
    iget-object v1, v0, Lcxv;->b:Lcxm;

    .line 23
    .line 24
    iget-object v2, p0, Lcxl;->b:Lchv;

    .line 25
    .line 26
    check-cast v1, Lcyh;

    .line 27
    .line 28
    iget-object v1, v1, Lcyh;->i:Lcxl;

    .line 29
    .line 30
    const-string v3, "startSession"

    .line 31
    .line 32
    const-string v4, "com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBinderImpl"

    .line 33
    .line 34
    const-string v5, "SessionServiceBinderImpl.java"

    .line 35
    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    sget-object v6, Lchv;->a:Lchv;

    .line 39
    .line 40
    invoke-virtual {v2, v6}, Lchv;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    if-eqz v6, :cond_0

    .line 45
    .line 46
    iget-object v6, v1, Lcxl;->b:Lchv;

    .line 47
    .line 48
    sget-object v7, Lchv;->a:Lchv;

    .line 49
    .line 50
    invoke-virtual {v6, v7}, Lchv;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-nez v6, :cond_1

    .line 55
    .line 56
    :cond_0
    sget-object v6, Lchv;->c:Lchv;

    .line 57
    .line 58
    invoke-virtual {v2, v6}, Lchv;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_2

    .line 63
    .line 64
    iget-object v1, v1, Lcxl;->b:Lchv;

    .line 65
    .line 66
    sget-object v2, Lchv;->c:Lchv;

    .line 67
    .line 68
    invoke-virtual {v1, v2}, Lchv;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-nez v1, :cond_1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    sget-object v1, Lcxv;->a:Llph;

    .line 76
    .line 77
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    check-cast v1, Llpe;

    .line 82
    .line 83
    const/16 v2, 0x66

    .line 84
    .line 85
    invoke-interface {v1, v4, v3, v2, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    check-cast v1, Llpe;

    .line 90
    .line 91
    iget-object v2, p0, Lcxl;->b:Lchv;

    .line 92
    .line 93
    const-string v3, "SessionServiceBinderImpl::startSession(). There is still an active session that should continue. Source: %s"

    .line 94
    .line 95
    invoke-interface {v1, v3, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    iget-object v1, v0, Lcxv;->d:Ldca;

    .line 99
    .line 100
    iget-object v2, p0, Lcxl;->b:Lchv;

    .line 101
    .line 102
    invoke-interface {v1, v2}, Ldca;->b(Lchv;)V

    .line 103
    .line 104
    .line 105
    iget-object v0, v0, Lcxv;->e:Ldhw;

    .line 106
    .line 107
    iget p0, p0, Lcxl;->a:I

    .line 108
    .line 109
    invoke-interface {v0, p0}, Ldhw;->g(I)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_2
    :goto_0
    iput-object p0, v0, Lcxv;->i:Lcxl;

    .line 114
    .line 115
    iget-object v1, v0, Lcxv;->g:Lcpc;

    .line 116
    .line 117
    invoke-interface {v1}, Lcpc;->F()Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-nez v1, :cond_3

    .line 122
    .line 123
    iget-object v1, v0, Lcxv;->g:Lcpc;

    .line 124
    .line 125
    iget-boolean v2, p0, Lcxl;->h:Z

    .line 126
    .line 127
    invoke-interface {v1, v2}, Lcpc;->p(Z)V

    .line 128
    .line 129
    .line 130
    iget-object v1, v0, Lcxv;->g:Lcpc;

    .line 131
    .line 132
    invoke-interface {v1}, Lcpc;->O()V

    .line 133
    .line 134
    .line 135
    :cond_3
    iget-object v1, v0, Lcxv;->b:Lcxm;

    .line 136
    .line 137
    move-object v2, v1

    .line 138
    check-cast v2, Lcyh;

    .line 139
    .line 140
    iget-object v2, v2, Lcyh;->i:Lcxl;

    .line 141
    .line 142
    if-eqz v2, :cond_4

    .line 143
    .line 144
    invoke-interface {v1}, Lcxm;->c()V

    .line 145
    .line 146
    .line 147
    iget-object v1, v0, Lcxv;->e:Ldhw;

    .line 148
    .line 149
    invoke-interface {v1}, Ldhw;->a()V

    .line 150
    .line 151
    .line 152
    :cond_4
    iget-object v1, v0, Lcxv;->b:Lcxm;

    .line 153
    .line 154
    invoke-interface {v1, p0}, Lcxm;->a(Lcxl;)Ljava/lang/Integer;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    if-nez v1, :cond_5

    .line 159
    .line 160
    sget-object v1, Lcxv;->a:Llph;

    .line 161
    .line 162
    invoke-virtual {v1}, Llns;->g()Lloq;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    check-cast v1, Llpe;

    .line 167
    .line 168
    const/16 v2, 0x82

    .line 169
    .line 170
    invoke-interface {v1, v4, v3, v2, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    check-cast v1, Llpe;

    .line 175
    .line 176
    iget-object p0, p0, Lcxl;->b:Lchv;

    .line 177
    .line 178
    const-string v2, "CaptionsForegroundService::onStartCommand(): Can\'t start for source %s - overlay type is undefined."

    .line 179
    .line 180
    invoke-interface {v1, v2, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v0}, Lcxv;->b()V

    .line 184
    .line 185
    .line 186
    return-void

    .line 187
    :cond_5
    sget-object v2, Lcxv;->a:Llph;

    .line 188
    .line 189
    invoke-virtual {v2}, Llns;->e()Lloq;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    check-cast v2, Llpe;

    .line 194
    .line 195
    const/16 v6, 0x8a

    .line 196
    .line 197
    invoke-interface {v2, v4, v3, v6, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 198
    .line 199
    .line 200
    move-result-object v2

    .line 201
    check-cast v2, Llpe;

    .line 202
    .line 203
    const-string v3, "SessionServiceBinder::startSession(). Overlay type: %d"

    .line 204
    .line 205
    invoke-interface {v2, v3, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    iget-object v2, v0, Lcxv;->d:Ldca;

    .line 209
    .line 210
    iget-object v3, p0, Lcxl;->b:Lchv;

    .line 211
    .line 212
    invoke-interface {v2, v3}, Ldca;->b(Lchv;)V

    .line 213
    .line 214
    .line 215
    iget-object v2, v0, Lcxv;->e:Ldhw;

    .line 216
    .line 217
    iget v3, p0, Lcxl;->a:I

    .line 218
    .line 219
    invoke-interface {v2, v3}, Ldhw;->g(I)V

    .line 220
    .line 221
    .line 222
    iget-object v2, v0, Lcxv;->e:Ldhw;

    .line 223
    .line 224
    iget-object v3, v0, Lcxv;->b:Lcxm;

    .line 225
    .line 226
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 227
    .line 228
    .line 229
    move-result v1

    .line 230
    check-cast v3, Lcyh;

    .line 231
    .line 232
    iget-object v3, v3, Lcyh;->c:Ljava/util/function/Supplier;

    .line 233
    .line 234
    invoke-interface {v2, v1, v3}, Ldhw;->f(ILjava/util/function/Supplier;)V

    .line 235
    .line 236
    .line 237
    iget-object v1, p0, Lcxl;->b:Lchv;

    .line 238
    .line 239
    invoke-static {v1}, Lchv;->a(Lchv;)Z

    .line 240
    .line 241
    .line 242
    move-result v1

    .line 243
    if-eqz v1, :cond_7

    .line 244
    .line 245
    iget-boolean v1, p0, Lcxl;->f:Z

    .line 246
    .line 247
    if-eqz v1, :cond_6

    .line 248
    .line 249
    goto :goto_1

    .line 250
    :cond_6
    return-void

    .line 251
    :cond_7
    :goto_1
    iget-object v0, v0, Lcxv;->b:Lcxm;

    .line 252
    .line 253
    invoke-interface {v0, p0}, Lcxm;->b(Lcxl;)V

    .line 254
    .line 255
    .line 256
    return-void

    .line 257
    :catch_0
    move-exception p0

    .line 258
    move-object v7, p0

    .line 259
    sget-object p0, Lcxv;->a:Llph;

    .line 260
    .line 261
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    const-string v4, "startSession"

    .line 266
    .line 267
    const/16 v5, 0x5d

    .line 268
    .line 269
    const-string v2, "SessionServiceBinder::startSession(). The calling side appears to be dead. Can\'t start session"

    .line 270
    .line 271
    const-string v3, "com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBinderImpl"

    .line 272
    .line 273
    const-string v6, "SessionServiceBinderImpl.java"

    .line 274
    .line 275
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 276
    .line 277
    .line 278
    const/4 p0, 0x0

    .line 279
    iput-object p0, v0, Lcxv;->h:Lcxf;

    .line 280
    .line 281
    return-void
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
