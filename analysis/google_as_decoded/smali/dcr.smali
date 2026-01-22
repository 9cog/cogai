.class final Ldcr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final a:Landroid/media/AudioRecord;

.field private final b:Ljava/util/List;

.field private final c:Landroid/media/AudioTrack;

.field private final d:Ldcg;


# direct methods
.method public constructor <init>(Landroid/media/AudioRecord;Ljava/util/List;Landroid/media/AudioTrack;Ldcg;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldcr;->a:Landroid/media/AudioRecord;

    .line 5
    .line 6
    iput-object p2, p0, Ldcr;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Ldcr;->c:Landroid/media/AudioTrack;

    .line 9
    .line 10
    iput-object p4, p0, Ldcr;->d:Ldcg;

    .line 11
    .line 12
    return-void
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
.end method


# virtual methods
.method public final run()V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v2, "RoutingAudioTeeImpl.java"

    .line 4
    .line 5
    const-string v3, "runInternal"

    .line 6
    .line 7
    const-string v4, "com/google/android/apps/miphone/aiai/captions/tee/impl/RoutingAudioTeeImpl$TeeRunnable"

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
    sget-object v0, Ldcs;->a:Llph;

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
    const/16 v6, 0x101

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
    iget-object v0, v1, Ldcr;->c:Landroid/media/AudioTrack;

    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/media/AudioTrack;->play()V

    .line 42
    .line 43
    .line 44
    iget-object v0, v1, Ldcr;->a:Landroid/media/AudioRecord;

    .line 45
    .line 46
    invoke-virtual {v0}, Landroid/media/AudioRecord;->startRecording()V

    .line 47
    .line 48
    .line 49
    iget-object v0, v1, Ldcr;->a:Landroid/media/AudioRecord;

    .line 50
    .line 51
    invoke-virtual {v0}, Landroid/media/AudioRecord;->getRecordingState()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    const/4 v8, 0x3

    .line 56
    const/4 v9, 0x0

    .line 57
    if-eq v0, v8, :cond_0

    .line 58
    .line 59
    sget-object v10, Ldcs;->a:Llph;

    .line 60
    .line 61
    invoke-virtual {v10}, Llns;->g()Lloq;

    .line 62
    .line 63
    .line 64
    move-result-object v10

    .line 65
    check-cast v10, Llpe;

    .line 66
    .line 67
    const/16 v11, 0x109

    .line 68
    .line 69
    invoke-interface {v10, v4, v3, v11, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 70
    .line 71
    .line 72
    move-result-object v10

    .line 73
    check-cast v10, Llpe;

    .line 74
    .line 75
    const-string v11, "run(): Failed to initialize audio record sink: %d"

    .line 76
    .line 77
    invoke-interface {v10, v11, v0}, Llpe;->t(Ljava/lang/String;I)V

    .line 78
    .line 79
    .line 80
    :cond_0
    move v0, v9

    .line 81
    :cond_1
    :goto_0
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 82
    .line 83
    .line 84
    move-result v10

    .line 85
    if-nez v10, :cond_6

    .line 86
    .line 87
    iget-object v10, v1, Ldcr;->a:Landroid/media/AudioRecord;

    .line 88
    .line 89
    invoke-virtual {v10}, Landroid/media/AudioRecord;->getRecordingState()I

    .line 90
    .line 91
    .line 92
    move-result v10

    .line 93
    if-ne v10, v8, :cond_6

    .line 94
    .line 95
    iget-object v10, v1, Ldcr;->a:Landroid/media/AudioRecord;

    .line 96
    .line 97
    invoke-virtual {v10, v7, v9, v6, v9}, Landroid/media/AudioRecord;->read([BIII)I

    .line 98
    .line 99
    .line 100
    move-result v10

    .line 101
    sget-object v11, Ldcs;->a:Llph;

    .line 102
    .line 103
    invoke-virtual {v11}, Llns;->e()Lloq;

    .line 104
    .line 105
    .line 106
    move-result-object v11

    .line 107
    check-cast v11, Llpe;

    .line 108
    .line 109
    const/16 v12, 0x111

    .line 110
    .line 111
    invoke-interface {v11, v4, v3, v12, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 112
    .line 113
    .line 114
    move-result-object v11

    .line 115
    check-cast v11, Llpe;

    .line 116
    .line 117
    const-string v12, "run(): Read %d bytes from system audio out"

    .line 118
    .line 119
    invoke-interface {v11, v12, v10}, Llpe;->t(Ljava/lang/String;I)V

    .line 120
    .line 121
    .line 122
    if-eqz v10, :cond_1

    .line 123
    .line 124
    if-nez v0, :cond_2

    .line 125
    .line 126
    invoke-static {v7, v10}, La;->t([BI)Z

    .line 127
    .line 128
    .line 129
    move-result v11

    .line 130
    if-nez v11, :cond_1

    .line 131
    .line 132
    iget-object v0, v1, Ldcr;->d:Ldcg;

    .line 133
    .line 134
    invoke-interface {v0}, Ldcg;->a()V

    .line 135
    .line 136
    .line 137
    :cond_2
    iget-object v0, v1, Ldcr;->c:Landroid/media/AudioTrack;

    .line 138
    .line 139
    invoke-virtual {v0, v7, v9, v10}, Landroid/media/AudioTrack;->write([BII)I

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    if-gez v0, :cond_3

    .line 144
    .line 145
    sget-object v11, Ldcs;->a:Llph;

    .line 146
    .line 147
    invoke-virtual {v11}, Llns;->g()Lloq;

    .line 148
    .line 149
    .line 150
    move-result-object v11

    .line 151
    check-cast v11, Llpe;

    .line 152
    .line 153
    const/16 v12, 0x121

    .line 154
    .line 155
    invoke-interface {v11, v4, v3, v12, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 156
    .line 157
    .line 158
    move-result-object v11

    .line 159
    check-cast v11, Llpe;

    .line 160
    .line 161
    const-string v12, "run(): Error %d playing audio back out"

    .line 162
    .line 163
    invoke-interface {v11, v12, v0}, Llpe;->t(Ljava/lang/String;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 164
    .line 165
    .line 166
    :cond_3
    const/4 v11, 0x1

    .line 167
    :try_start_1
    iget-object v0, v1, Ldcr;->b:Ljava/util/List;

    .line 168
    .line 169
    check-cast v0, Llgq;

    .line 170
    .line 171
    invoke-virtual {v0}, Llgq;->D()Llnr;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 176
    .line 177
    .line 178
    move-result v12

    .line 179
    if-eqz v12, :cond_4

    .line 180
    .line 181
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v12

    .line 185
    check-cast v12, Ljava/io/OutputStream;

    .line 186
    .line 187
    invoke-virtual {v12, v7, v9, v10}, Ljava/io/OutputStream;->write([BII)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 188
    .line 189
    .line 190
    goto :goto_1

    .line 191
    :cond_4
    :goto_2
    move v0, v11

    .line 192
    goto :goto_0

    .line 193
    :catch_0
    move-exception v0

    .line 194
    move-object/from16 v19, v0

    .line 195
    .line 196
    :try_start_2
    const-string v0, "Pipe closed"

    .line 197
    .line 198
    invoke-virtual/range {v19 .. v19}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v10

    .line 202
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v0

    .line 206
    if-eqz v0, :cond_5

    .line 207
    .line 208
    sget-object v0, Ldcs;->a:Llph;

    .line 209
    .line 210
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    check-cast v0, Llpe;

    .line 215
    .line 216
    const/16 v10, 0x129

    .line 217
    .line 218
    invoke-interface {v0, v4, v3, v10, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    check-cast v0, Llpe;

    .line 223
    .line 224
    const-string v10, "run(): Pipe closed"

    .line 225
    .line 226
    invoke-interface {v0, v10}, Llpe;->s(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    goto :goto_2

    .line 230
    :cond_5
    sget-object v0, Ldcs;->a:Llph;

    .line 231
    .line 232
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 233
    .line 234
    .line 235
    move-result-object v13

    .line 236
    const-string v15, "com/google/android/apps/miphone/aiai/captions/tee/impl/RoutingAudioTeeImpl$TeeRunnable"

    .line 237
    .line 238
    const-string v16, "runInternal"

    .line 239
    .line 240
    const-string v18, "RoutingAudioTeeImpl.java"

    .line 241
    .line 242
    const-string v14, "run(): IO error writing to pipe"

    .line 243
    .line 244
    const/16 v17, 0x12b

    .line 245
    .line 246
    invoke-static/range {v13 .. v19}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 247
    .line 248
    .line 249
    goto :goto_2

    .line 250
    :cond_6
    iget-object v0, v1, Ldcr;->a:Landroid/media/AudioRecord;

    .line 251
    .line 252
    invoke-virtual {v0}, Landroid/media/AudioRecord;->getRecordingState()I

    .line 253
    .line 254
    .line 255
    move-result v0

    .line 256
    if-ne v0, v8, :cond_7

    .line 257
    .line 258
    iget-object v0, v1, Ldcr;->a:Landroid/media/AudioRecord;

    .line 259
    .line 260
    invoke-virtual {v0}, Landroid/media/AudioRecord;->stop()V

    .line 261
    .line 262
    .line 263
    :cond_7
    iget-object v0, v1, Ldcr;->a:Landroid/media/AudioRecord;

    .line 264
    .line 265
    invoke-virtual {v0}, Landroid/media/AudioRecord;->release()V

    .line 266
    .line 267
    .line 268
    sget-object v0, Ldcs;->a:Llph;

    .line 269
    .line 270
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    check-cast v0, Llpe;

    .line 275
    .line 276
    const/16 v1, 0x134

    .line 277
    .line 278
    invoke-interface {v0, v4, v3, v1, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    check-cast v0, Llpe;

    .line 283
    .line 284
    const-string v1, "run(): Tee read loop finishing"

    .line 285
    .line 286
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 287
    .line 288
    .line 289
    invoke-virtual {v5}, Lcib;->close()V

    .line 290
    .line 291
    .line 292
    return-void

    .line 293
    :catchall_0
    move-exception v0

    .line 294
    move-object v1, v0

    .line 295
    :try_start_3
    invoke-virtual {v5}, Lcib;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 296
    .line 297
    .line 298
    goto :goto_3

    .line 299
    :catchall_1
    move-exception v0

    .line 300
    move-object v2, v0

    .line 301
    invoke-virtual {v1, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 302
    .line 303
    .line 304
    :goto_3
    throw v1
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
