.class final Ldco;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final a:Landroid/media/AudioRecord;

.field private final b:Ljava/util/List;

.field private final c:Ldcg;


# direct methods
.method public constructor <init>(Landroid/media/AudioRecord;Ljava/util/List;Ldcg;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldco;->a:Landroid/media/AudioRecord;

    .line 5
    .line 6
    iput-object p2, p0, Ldco;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Ldco;->c:Ldcg;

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
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v2, "PlaybackAudioTeeImpl.java"

    .line 4
    .line 5
    const-string v3, "runInternal"

    .line 6
    .line 7
    const-string v4, "com/google/android/apps/miphone/aiai/captions/tee/impl/PlaybackAudioTeeImpl$TeeRunnable"

    .line 8
    .line 9
    new-instance v5, Lcib;

    .line 10
    .line 11
    invoke-direct {v5}, Lcib;-><init>()V

    .line 12
    .line 13
    .line 14
    :try_start_0
    sget-object v0, Ldcp;->a:Llph;

    .line 15
    .line 16
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Llpe;

    .line 21
    .line 22
    const/16 v6, 0xbf

    .line 23
    .line 24
    invoke-interface {v0, v4, v3, v6, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Llpe;

    .line 29
    .line 30
    const-string v6, "run(): Tee read loop starting"

    .line 31
    .line 32
    invoke-interface {v0, v6}, Llpe;->s(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const/16 v6, 0x800

    .line 36
    .line 37
    new-array v7, v6, [B

    .line 38
    .line 39
    iget-object v0, v1, Ldco;->a:Landroid/media/AudioRecord;

    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/media/AudioRecord;->startRecording()V

    .line 42
    .line 43
    .line 44
    iget-object v0, v1, Ldco;->a:Landroid/media/AudioRecord;

    .line 45
    .line 46
    invoke-virtual {v0}, Landroid/media/AudioRecord;->getRecordingState()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    const/4 v8, 0x3

    .line 51
    const/4 v9, 0x0

    .line 52
    if-eq v0, v8, :cond_0

    .line 53
    .line 54
    sget-object v10, Ldcp;->a:Llph;

    .line 55
    .line 56
    invoke-virtual {v10}, Llns;->g()Lloq;

    .line 57
    .line 58
    .line 59
    move-result-object v10

    .line 60
    check-cast v10, Llpe;

    .line 61
    .line 62
    const/16 v11, 0xc6

    .line 63
    .line 64
    invoke-interface {v10, v4, v3, v11, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 65
    .line 66
    .line 67
    move-result-object v10

    .line 68
    check-cast v10, Llpe;

    .line 69
    .line 70
    const-string v11, "run(): Failed to initialize audio record sink: %d"

    .line 71
    .line 72
    invoke-interface {v10, v11, v0}, Llpe;->t(Ljava/lang/String;I)V

    .line 73
    .line 74
    .line 75
    :cond_0
    move v0, v9

    .line 76
    :cond_1
    :goto_0
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 77
    .line 78
    .line 79
    move-result v10

    .line 80
    if-nez v10, :cond_5

    .line 81
    .line 82
    iget-object v10, v1, Ldco;->a:Landroid/media/AudioRecord;

    .line 83
    .line 84
    invoke-virtual {v10}, Landroid/media/AudioRecord;->getRecordingState()I

    .line 85
    .line 86
    .line 87
    move-result v10

    .line 88
    if-ne v10, v8, :cond_5

    .line 89
    .line 90
    iget-object v10, v1, Ldco;->a:Landroid/media/AudioRecord;

    .line 91
    .line 92
    invoke-virtual {v10, v7, v9, v6, v9}, Landroid/media/AudioRecord;->read([BIII)I

    .line 93
    .line 94
    .line 95
    move-result v10

    .line 96
    sget-object v11, Ldcp;->a:Llph;

    .line 97
    .line 98
    invoke-virtual {v11}, Llns;->e()Lloq;

    .line 99
    .line 100
    .line 101
    move-result-object v11

    .line 102
    check-cast v11, Llpe;

    .line 103
    .line 104
    const/16 v12, 0xce

    .line 105
    .line 106
    invoke-interface {v11, v4, v3, v12, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 107
    .line 108
    .line 109
    move-result-object v11

    .line 110
    check-cast v11, Llpe;

    .line 111
    .line 112
    const-string v12, "run(): Read %d bytes from system audio out"

    .line 113
    .line 114
    invoke-interface {v11, v12, v10}, Llpe;->t(Ljava/lang/String;I)V

    .line 115
    .line 116
    .line 117
    if-eqz v10, :cond_1

    .line 118
    .line 119
    if-nez v0, :cond_2

    .line 120
    .line 121
    invoke-static {v7, v10}, La;->t([BI)Z

    .line 122
    .line 123
    .line 124
    move-result v11

    .line 125
    if-nez v11, :cond_1

    .line 126
    .line 127
    iget-object v0, v1, Ldco;->c:Ldcg;

    .line 128
    .line 129
    invoke-interface {v0}, Ldcg;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 130
    .line 131
    .line 132
    :cond_2
    const/4 v11, 0x1

    .line 133
    :try_start_1
    iget-object v0, v1, Ldco;->b:Ljava/util/List;

    .line 134
    .line 135
    check-cast v0, Llgq;

    .line 136
    .line 137
    invoke-virtual {v0}, Llgq;->D()Llnr;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 142
    .line 143
    .line 144
    move-result v12

    .line 145
    if-eqz v12, :cond_3

    .line 146
    .line 147
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v12

    .line 151
    check-cast v12, Ljava/io/OutputStream;

    .line 152
    .line 153
    invoke-virtual {v12, v7, v9, v10}, Ljava/io/OutputStream;->write([BII)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 154
    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_3
    :goto_2
    move v0, v11

    .line 158
    goto :goto_0

    .line 159
    :catch_0
    move-exception v0

    .line 160
    move-object/from16 v19, v0

    .line 161
    .line 162
    :try_start_2
    const-string v0, "Pipe closed"

    .line 163
    .line 164
    invoke-virtual/range {v19 .. v19}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v10

    .line 168
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    if-eqz v0, :cond_4

    .line 173
    .line 174
    sget-object v0, Ldcp;->a:Llph;

    .line 175
    .line 176
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    check-cast v0, Llpe;

    .line 181
    .line 182
    const/16 v10, 0xe2

    .line 183
    .line 184
    invoke-interface {v0, v4, v3, v10, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    check-cast v0, Llpe;

    .line 189
    .line 190
    const-string v10, "run(): Pipe closed"

    .line 191
    .line 192
    invoke-interface {v0, v10}, Llpe;->s(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    goto :goto_2

    .line 196
    :cond_4
    sget-object v0, Ldcp;->a:Llph;

    .line 197
    .line 198
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 199
    .line 200
    .line 201
    move-result-object v13

    .line 202
    const-string v15, "com/google/android/apps/miphone/aiai/captions/tee/impl/PlaybackAudioTeeImpl$TeeRunnable"

    .line 203
    .line 204
    const-string v16, "runInternal"

    .line 205
    .line 206
    const-string v18, "PlaybackAudioTeeImpl.java"

    .line 207
    .line 208
    const-string v14, "run(): IO error writing to pipe"

    .line 209
    .line 210
    const/16 v17, 0xe4

    .line 211
    .line 212
    invoke-static/range {v13 .. v19}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 213
    .line 214
    .line 215
    goto :goto_2

    .line 216
    :cond_5
    iget-object v0, v1, Ldco;->a:Landroid/media/AudioRecord;

    .line 217
    .line 218
    invoke-virtual {v0}, Landroid/media/AudioRecord;->getRecordingState()I

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    if-ne v0, v8, :cond_6

    .line 223
    .line 224
    iget-object v0, v1, Ldco;->a:Landroid/media/AudioRecord;

    .line 225
    .line 226
    invoke-virtual {v0}, Landroid/media/AudioRecord;->stop()V

    .line 227
    .line 228
    .line 229
    :cond_6
    iget-object v0, v1, Ldco;->a:Landroid/media/AudioRecord;

    .line 230
    .line 231
    invoke-virtual {v0}, Landroid/media/AudioRecord;->release()V

    .line 232
    .line 233
    .line 234
    sget-object v0, Ldcp;->a:Llph;

    .line 235
    .line 236
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    check-cast v0, Llpe;

    .line 241
    .line 242
    const/16 v1, 0xed

    .line 243
    .line 244
    invoke-interface {v0, v4, v3, v1, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    check-cast v0, Llpe;

    .line 249
    .line 250
    const-string v1, "run(): Tee read loop finishing"

    .line 251
    .line 252
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 253
    .line 254
    .line 255
    invoke-virtual {v5}, Lcib;->close()V

    .line 256
    .line 257
    .line 258
    return-void

    .line 259
    :catchall_0
    move-exception v0

    .line 260
    move-object v1, v0

    .line 261
    :try_start_3
    invoke-virtual {v5}, Lcib;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 262
    .line 263
    .line 264
    goto :goto_3

    .line 265
    :catchall_1
    move-exception v0

    .line 266
    move-object v2, v0

    .line 267
    invoke-virtual {v1, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 268
    .line 269
    .line 270
    :goto_3
    throw v1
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
