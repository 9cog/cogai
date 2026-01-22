.class public final synthetic Lhqa;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lhqd;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lhqd;I)V
    .locals 0

    .line 1
    iput p2, p0, Lhqa;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lhqa;->a:Lhqd;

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
    .locals 8

    .line 1
    iget v0, p0, Lhqa;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object p0, p0, Lhqa;->a:Lhqd;

    .line 6
    .line 7
    iget-boolean v0, p0, Lhqd;->e:Z

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lhqd;->g:Lhpp;

    .line 12
    .line 13
    invoke-virtual {p0}, Lhqd;->c()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object p0, p0, Lhqd;->c:Lhpw;

    .line 18
    .line 19
    sget-object v2, Lhpp;->a:Llob;

    .line 20
    .line 21
    invoke-virtual {v2}, Llns;->f()Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Llnz;

    .line 26
    .line 27
    const-string v3, "ConcurrentSodaManager.java"

    .line 28
    .line 29
    const-string v4, "com/google/android/libraries/assistant/soda/ConcurrentSodaManager"

    .line 30
    .line 31
    const-string v5, "stopDetection"

    .line 32
    .line 33
    const/16 v6, 0x196

    .line 34
    .line 35
    invoke-interface {v2, v4, v5, v6, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Llnz;

    .line 40
    .line 41
    const-string v3, "#stopDetection"

    .line 42
    .line 43
    invoke-interface {v2, v3}, Llnz;->s(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-object v2, v0, Lhpp;->h:Ljava/lang/Object;

    .line 47
    .line 48
    monitor-enter v2

    .line 49
    :try_start_0
    invoke-virtual {v0, v1, p0}, Lhpp;->b(Ljava/lang/String;Lhpw;)Lhqi;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    if-eqz p0, :cond_0

    .line 54
    .line 55
    invoke-interface {p0}, Lhqi;->q()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_0

    .line 60
    .line 61
    sget-object v3, Lhpp;->a:Llob;

    .line 62
    .line 63
    invoke-virtual {v3}, Llns;->c()Lloq;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    check-cast v3, Llnz;

    .line 68
    .line 69
    const-string v4, "com/google/android/libraries/assistant/soda/ConcurrentSodaManager"

    .line 70
    .line 71
    const-string v5, "stopDetection"

    .line 72
    .line 73
    const-string v6, "ConcurrentSodaManager.java"

    .line 74
    .line 75
    const/16 v7, 0x19a

    .line 76
    .line 77
    invoke-interface {v3, v4, v5, v7, v6}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    check-cast v3, Llnz;

    .line 82
    .line 83
    const-string v4, "Stopping SODA"

    .line 84
    .line 85
    invoke-interface {v3, v4}, Llnz;->s(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    iget-object v3, v0, Lhpp;->j:Ljava/util/Map;

    .line 89
    .line 90
    new-instance v4, Lhpm;

    .line 91
    .line 92
    invoke-direct {v4, v0, v1}, Lhpm;-><init>(Lhpp;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-static {v4}, Lkr;->y(Lqq;)Lman;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 100
    .line 101
    iget-object v0, v0, Lhpp;->d:Lmar;

    .line 102
    .line 103
    const-wide/16 v6, 0x1f4

    .line 104
    .line 105
    invoke-static {v4, v6, v7, v5, v0}, Lmgb;->O(Lman;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)Lman;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-interface {v3, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 110
    .line 111
    .line 112
    :try_start_1
    invoke-interface {p0}, Lhqi;->n()V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :catch_0
    move-exception p0

    .line 117
    :try_start_2
    sget-object v0, Lhpp;->a:Llob;

    .line 118
    .line 119
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    check-cast v0, Llnz;

    .line 124
    .line 125
    invoke-interface {v0, p0}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    check-cast p0, Llnz;

    .line 130
    .line 131
    const-string v0, "com/google/android/libraries/assistant/soda/ConcurrentSodaManager"

    .line 132
    .line 133
    const-string v1, "stopDetection"

    .line 134
    .line 135
    const-string v3, "ConcurrentSodaManager.java"

    .line 136
    .line 137
    const/16 v4, 0x1ae

    .line 138
    .line 139
    invoke-interface {p0, v0, v1, v4, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    check-cast p0, Llnz;

    .line 144
    .line 145
    const-string v0, "SODA failed to stop capturing."

    .line 146
    .line 147
    invoke-interface {p0, v0}, Llnz;->s(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    :cond_0
    :goto_0
    monitor-exit v2

    .line 151
    return-void

    .line 152
    :catchall_0
    move-exception p0

    .line 153
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 154
    throw p0

    .line 155
    :cond_1
    invoke-virtual {p0}, Lhqd;->g()Z

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    if-eqz v0, :cond_2

    .line 160
    .line 161
    sget-object v0, Lhqd;->a:Llob;

    .line 162
    .line 163
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    check-cast v0, Llnz;

    .line 168
    .line 169
    const-string v1, "SodaDetectionHandler.java"

    .line 170
    .line 171
    const-string v2, "com/google/android/libraries/assistant/soda/SodaDetectionHandler"

    .line 172
    .line 173
    const-string v3, "stopDetection"

    .line 174
    .line 175
    const/16 v4, 0x256

    .line 176
    .line 177
    invoke-interface {v0, v2, v3, v4, v1}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    check-cast v0, Llnz;

    .line 182
    .line 183
    const-string v1, "Stopping SODA"

    .line 184
    .line 185
    invoke-interface {v0, v1}, Llnz;->s(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    :try_start_3
    iget-object p0, p0, Lhqd;->f:Lkzi;

    .line 189
    .line 190
    invoke-virtual {p0}, Lkzi;->b()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object p0

    .line 194
    check-cast p0, Lhqi;

    .line 195
    .line 196
    invoke-interface {p0}, Lhqi;->n()V
    :try_end_3
    .catch Ljava/lang/IllegalStateException; {:try_start_3 .. :try_end_3} :catch_1

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :catch_1
    move-exception p0

    .line 201
    sget-object v0, Lhqd;->a:Llob;

    .line 202
    .line 203
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    check-cast v0, Llnz;

    .line 208
    .line 209
    invoke-interface {v0, p0}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    check-cast p0, Llnz;

    .line 214
    .line 215
    const-string v0, "SodaDetectionHandler.java"

    .line 216
    .line 217
    const-string v1, "com/google/android/libraries/assistant/soda/SodaDetectionHandler"

    .line 218
    .line 219
    const-string v2, "stopDetection"

    .line 220
    .line 221
    const/16 v3, 0x25a

    .line 222
    .line 223
    invoke-interface {p0, v1, v2, v3, v0}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    check-cast p0, Llnz;

    .line 228
    .line 229
    const-string v0, "SODA failed to stop capturing."

    .line 230
    .line 231
    invoke-interface {p0, v0}, Llnz;->s(Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    :cond_2
    return-void

    .line 235
    :cond_3
    iget-object p0, p0, Lhqa;->a:Lhqd;

    .line 236
    .line 237
    iget-object p0, p0, Lhqd;->f:Lkzi;

    .line 238
    .line 239
    invoke-virtual {p0}, Lkzi;->b()Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object p0

    .line 243
    check-cast p0, Lhqi;

    .line 244
    .line 245
    invoke-interface {p0}, Lhqi;->k()V

    .line 246
    .line 247
    .line 248
    return-void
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
