.class public final synthetic Ldvn;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Ldvn;->c:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ldvn;->a:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p2, p0, Ldvn;->b:Ljava/lang/Object;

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
    .locals 10

    .line 1
    iget v0, p0, Ldvn;->c:I

    .line 2
    .line 3
    const-string v1, "AiAiExecutors.java"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Ldwy;->a:Llph;

    .line 8
    .line 9
    iget-object v0, p0, Ldvn;->a:Ljava/lang/Object;

    .line 10
    .line 11
    :try_start_0
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    iget-object p0, p0, Ldvn;->b:Ljava/lang/Object;

    .line 17
    .line 18
    sget-object v2, Ldwy;->a:Llph;

    .line 19
    .line 20
    invoke-virtual {v2}, Llns;->g()Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Llpe;

    .line 25
    .line 26
    invoke-interface {v2, v0}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Llpe;

    .line 31
    .line 32
    const-string v2, "runIn"

    .line 33
    .line 34
    const/16 v3, 0x293

    .line 35
    .line 36
    const-string v4, "com/google/android/apps/miphone/aiai/common/AiAiExecutors"

    .line 37
    .line 38
    invoke-interface {v0, v4, v2, v3, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Llpe;

    .line 43
    .line 44
    const-string v1, "AiAiExecutor: found uncaught exception in %s executor"

    .line 45
    .line 46
    invoke-interface {v0, v1, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_0
    iget-object v0, p0, Ldvn;->a:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v0, Ldvo;

    .line 53
    .line 54
    iget v2, v0, Ldvo;->c:I

    .line 55
    .line 56
    const/4 v3, 0x5

    .line 57
    if-gt v2, v3, :cond_4

    .line 58
    .line 59
    sget-boolean v2, Lcom/google/android/apps/miphone/aiai/common/cpu/CpuUtils;->b:Z

    .line 60
    .line 61
    const-string v3, "newThread"

    .line 62
    .line 63
    const-string v4, "com/google/android/apps/miphone/aiai/common/AiAiExecutors$CoreAffinityThreadFactory"

    .line 64
    .line 65
    const-string v5, "setAffinityToSmallCores"

    .line 66
    .line 67
    const-string v6, "com/google/android/apps/miphone/aiai/common/cpu/CpuUtils"

    .line 68
    .line 69
    const-string v7, "CpuUtils.java"

    .line 70
    .line 71
    if-nez v2, :cond_1

    .line 72
    .line 73
    sget-object v2, Lcom/google/android/apps/miphone/aiai/common/cpu/CpuUtils;->a:Llph;

    .line 74
    .line 75
    invoke-virtual {v2}, Llns;->g()Lloq;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    check-cast v2, Llpe;

    .line 80
    .line 81
    sget-object v8, Llpd;->b:Llpd;

    .line 82
    .line 83
    invoke-interface {v2, v8}, Llpe;->k(Llpd;)Lloq;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    check-cast v2, Llpe;

    .line 88
    .line 89
    const/16 v8, 0x52

    .line 90
    .line 91
    invoke-interface {v2, v6, v5, v8, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    check-cast v2, Llpe;

    .line 96
    .line 97
    const-string v5, "Failed to load cpu native lib."

    .line 98
    .line 99
    invoke-interface {v2, v5}, Llpe;->s(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_1
    const/4 v2, 0x0

    .line 104
    sget v8, Lcom/google/android/apps/miphone/aiai/common/cpu/CpuUtils;->c:I

    .line 105
    .line 106
    invoke-static {v2, v8}, Lcom/google/android/apps/miphone/aiai/common/cpu/CpuUtils;->setAffinityToSpecifiedCores(II)I

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    if-nez v2, :cond_2

    .line 111
    .line 112
    sget-object v2, Ldvo;->a:Llph;

    .line 113
    .line 114
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    const/16 v5, 0x411

    .line 119
    .line 120
    invoke-interface {v2, v4, v3, v5, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    check-cast v1, Llpe;

    .line 125
    .line 126
    iget-object v0, v0, Ldvo;->b:Ljava/lang/String;

    .line 127
    .line 128
    const-string v2, "Thread %s set to cpu affinity small cores successfully."

    .line 129
    .line 130
    invoke-interface {v1, v2, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_2
    const/4 v8, -0x1

    .line 135
    if-ne v2, v8, :cond_3

    .line 136
    .line 137
    sget-object v2, Lcom/google/android/apps/miphone/aiai/common/cpu/CpuUtils;->a:Llph;

    .line 138
    .line 139
    invoke-virtual {v2}, Llns;->g()Lloq;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    check-cast v2, Llpe;

    .line 144
    .line 145
    sget-object v8, Llpd;->b:Llpd;

    .line 146
    .line 147
    invoke-interface {v2, v8}, Llpe;->k(Llpd;)Lloq;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    check-cast v2, Llpe;

    .line 152
    .line 153
    const/16 v8, 0x5a

    .line 154
    .line 155
    invoke-interface {v2, v6, v5, v8, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    check-cast v2, Llpe;

    .line 160
    .line 161
    const-string v5, "Unknown config given to cpu native lib."

    .line 162
    .line 163
    invoke-interface {v2, v5}, Llpe;->s(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    goto :goto_0

    .line 167
    :cond_3
    sget-object v8, Lcom/google/android/apps/miphone/aiai/common/cpu/CpuUtils;->a:Llph;

    .line 168
    .line 169
    invoke-virtual {v8}, Llns;->g()Lloq;

    .line 170
    .line 171
    .line 172
    move-result-object v8

    .line 173
    check-cast v8, Llpe;

    .line 174
    .line 175
    sget-object v9, Llpd;->b:Llpd;

    .line 176
    .line 177
    invoke-interface {v8, v9}, Llpe;->k(Llpd;)Lloq;

    .line 178
    .line 179
    .line 180
    move-result-object v8

    .line 181
    check-cast v8, Llpe;

    .line 182
    .line 183
    const/16 v9, 0x5e

    .line 184
    .line 185
    invoke-interface {v8, v6, v5, v9, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    check-cast v5, Llpe;

    .line 190
    .line 191
    const-string v6, "Set cpu affinity failed with errno %d."

    .line 192
    .line 193
    invoke-interface {v5, v6, v2}, Llpe;->t(Ljava/lang/String;I)V

    .line 194
    .line 195
    .line 196
    :goto_0
    sget-object v2, Ldvo;->a:Llph;

    .line 197
    .line 198
    invoke-virtual {v2}, Llns;->g()Lloq;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    check-cast v2, Llpe;

    .line 203
    .line 204
    const/16 v5, 0x414

    .line 205
    .line 206
    invoke-interface {v2, v4, v3, v5, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    check-cast v1, Llpe;

    .line 211
    .line 212
    iget-object v0, v0, Ldvo;->b:Ljava/lang/String;

    .line 213
    .line 214
    const-string v2, "Error setting cpu affinity for thread %s."

    .line 215
    .line 216
    invoke-interface {v1, v2, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    :cond_4
    :goto_1
    iget-object p0, p0, Ldvn;->b:Ljava/lang/Object;

    .line 220
    .line 221
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 222
    .line 223
    .line 224
    return-void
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
