.class public final synthetic Ljul;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Ljun;

.field public final synthetic b:Lhqk;


# direct methods
.method public synthetic constructor <init>(Ljun;Lhqk;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljul;->a:Ljun;

    .line 5
    .line 6
    iput-object p2, p0, Ljul;->b:Lhqk;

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
.method public final call()Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Ljuo;->a:Llob;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llnz;

    .line 8
    .line 9
    const/16 v1, 0x365

    .line 10
    .line 11
    const-string v2, "com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer$SodaCallbackImpl"

    .line 12
    .line 13
    const-string v3, "handleStop"

    .line 14
    .line 15
    const-string v4, "SodaSpeechRecognizer.java"

    .line 16
    .line 17
    invoke-interface {v0, v2, v3, v1, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llnz;

    .line 22
    .line 23
    iget-object v1, p0, Ljul;->b:Lhqk;

    .line 24
    .line 25
    const-string v5, "#handleStop: %s"

    .line 26
    .line 27
    invoke-interface {v0, v5, v1}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, Ljul;->a:Ljun;

    .line 31
    .line 32
    iget-object v0, p0, Ljun;->b:Ljuo;

    .line 33
    .line 34
    iget-object v0, v0, Ljuo;->b:Ljtf;

    .line 35
    .line 36
    invoke-interface {v0}, Ljtf;->g()V

    .line 37
    .line 38
    .line 39
    sget-object v0, Lhqk;->d:Lhqk;

    .line 40
    .line 41
    if-ne v1, v0, :cond_0

    .line 42
    .line 43
    iget-object v0, p0, Ljun;->b:Ljuo;

    .line 44
    .line 45
    new-instance v5, Ljsi;

    .line 46
    .line 47
    const/4 v6, 0x3

    .line 48
    invoke-direct {v5, v6}, Ljsi;-><init>(I)V

    .line 49
    .line 50
    .line 51
    iget-object v0, v0, Ljuo;->l:Ljur;

    .line 52
    .line 53
    invoke-interface {v0, v5}, Ljur;->e(Ljsk;)V

    .line 54
    .line 55
    .line 56
    goto/16 :goto_1

    .line 57
    .line 58
    :cond_0
    iget-object v0, p0, Ljun;->b:Ljuo;

    .line 59
    .line 60
    sget-object v5, Ljto;->a:Llob;

    .line 61
    .line 62
    invoke-virtual {v5}, Llns;->f()Lloq;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    check-cast v5, Llnz;

    .line 67
    .line 68
    const/16 v6, 0x11c

    .line 69
    .line 70
    const-string v7, "com/google/android/libraries/speech/transcription/recognition/RecognitionClient$SpeechAndMicrophoneListener"

    .line 71
    .line 72
    const-string v8, "onRecognitionFinished"

    .line 73
    .line 74
    const-string v9, "RecognitionClient.java"

    .line 75
    .line 76
    invoke-interface {v5, v7, v8, v6, v9}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    check-cast v5, Llnz;

    .line 81
    .line 82
    const-string v6, "#onRecognitionFinished"

    .line 83
    .line 84
    invoke-interface {v5, v6}, Llnz;->s(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    iget-object v0, v0, Ljuo;->l:Ljur;

    .line 88
    .line 89
    check-cast v0, Ljtn;

    .line 90
    .line 91
    iget-object v5, v0, Ljtn;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 92
    .line 93
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    if-nez v5, :cond_1

    .line 98
    .line 99
    sget-object v5, Ljto;->a:Llob;

    .line 100
    .line 101
    invoke-virtual {v5}, Llns;->h()Lloq;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    check-cast v5, Llnz;

    .line 106
    .line 107
    const/16 v6, 0x11e

    .line 108
    .line 109
    invoke-interface {v5, v7, v8, v6, v9}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    check-cast v5, Llnz;

    .line 114
    .line 115
    const-string v6, "#onRecognitionFinished no speech - erroring"

    .line 116
    .line 117
    invoke-interface {v5, v6}, Llnz;->s(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    new-instance v5, Ljsg;

    .line 121
    .line 122
    invoke-direct {v5}, Ljsg;-><init>()V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, v5}, Ljtn;->e(Ljsk;)V

    .line 126
    .line 127
    .line 128
    goto/16 :goto_1

    .line 129
    .line 130
    :cond_1
    iget-object v5, v0, Ljtn;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 131
    .line 132
    const/4 v6, 0x0

    .line 133
    const/4 v10, 0x1

    .line 134
    invoke-virtual {v5, v6, v10}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 135
    .line 136
    .line 137
    move-result v5

    .line 138
    if-nez v5, :cond_2

    .line 139
    .line 140
    sget-object v0, Ljto;->a:Llob;

    .line 141
    .line 142
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    check-cast v0, Llnz;

    .line 147
    .line 148
    const/16 v5, 0x124

    .line 149
    .line 150
    invoke-interface {v0, v7, v8, v5, v9}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    check-cast v0, Llnz;

    .line 155
    .line 156
    const-string v5, "#onRecognitionFinished already finished - ignoring"

    .line 157
    .line 158
    invoke-interface {v0, v5}, Llnz;->s(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    goto/16 :goto_1

    .line 162
    .line 163
    :cond_2
    iget-object v5, v0, Ljtn;->f:Ljto;

    .line 164
    .line 165
    iget-object v5, v5, Ljto;->f:Ljuu;

    .line 166
    .line 167
    invoke-interface {v5}, Ljuu;->d()V

    .line 168
    .line 169
    .line 170
    iget-object v5, v0, Ljtn;->f:Ljto;

    .line 171
    .line 172
    invoke-virtual {v5}, Ljto;->c()Z

    .line 173
    .line 174
    .line 175
    move-result v5

    .line 176
    if-eqz v5, :cond_3

    .line 177
    .line 178
    iget-object v5, v0, Ljtn;->f:Ljto;

    .line 179
    .line 180
    iget-object v5, v5, Ljto;->h:Licq;

    .line 181
    .line 182
    iget-object v7, v5, Licq;->b:Ljava/lang/Object;

    .line 183
    .line 184
    check-cast v7, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 185
    .line 186
    invoke-virtual {v7, v6, v10}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 187
    .line 188
    .line 189
    move-result v7

    .line 190
    if-eqz v7, :cond_3

    .line 191
    .line 192
    iget-object v5, v5, Licq;->a:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast v5, Ljsb;

    .line 195
    .line 196
    const v7, 0x7f120019

    .line 197
    .line 198
    .line 199
    invoke-virtual {v5, v7}, Ljsb;->a(I)V

    .line 200
    .line 201
    .line 202
    :cond_3
    iget-object v0, v0, Ljtn;->f:Ljto;

    .line 203
    .line 204
    sget-object v5, Ljvm;->a:Llob;

    .line 205
    .line 206
    invoke-virtual {v5}, Llns;->f()Lloq;

    .line 207
    .line 208
    .line 209
    move-result-object v5

    .line 210
    check-cast v5, Llnz;

    .line 211
    .line 212
    const-string v7, "com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceImpl$2"

    .line 213
    .line 214
    const/16 v9, 0x17e

    .line 215
    .line 216
    const-string v11, "RecognitionServiceImpl.java"

    .line 217
    .line 218
    invoke-interface {v5, v7, v8, v9, v11}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 219
    .line 220
    .line 221
    move-result-object v5

    .line 222
    check-cast v5, Llnz;

    .line 223
    .line 224
    const-string v7, "RecognitionService#onEndRecognitionSession"

    .line 225
    .line 226
    invoke-interface {v5, v7}, Llnz;->s(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    iget-object v0, v0, Ljto;->e:Ljur;

    .line 230
    .line 231
    check-cast v0, Ljvl;

    .line 232
    .line 233
    iget-object v5, v0, Ljvl;->b:Ljut;

    .line 234
    .line 235
    iget-boolean v5, v5, Ljut;->i:Z

    .line 236
    .line 237
    if-eqz v5, :cond_5

    .line 238
    .line 239
    iget-object v5, v0, Ljvl;->d:Lkbj;

    .line 240
    .line 241
    iget-object v7, v5, Lkbj;->c:Ljava/lang/Object;

    .line 242
    .line 243
    check-cast v7, Landroid/content/Intent;

    .line 244
    .line 245
    invoke-static {v7}, Ljtd;->c(Landroid/content/Intent;)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v7

    .line 249
    if-nez v7, :cond_4

    .line 250
    .line 251
    iget-object v6, v5, Lkbj;->a:Ljava/lang/Object;

    .line 252
    .line 253
    new-instance v7, Ljvt;

    .line 254
    .line 255
    check-cast v6, Landroid/speech/RecognitionService$Callback;

    .line 256
    .line 257
    invoke-direct {v7, v6, v10}, Ljvt;-><init>(Landroid/speech/RecognitionService$Callback;I)V

    .line 258
    .line 259
    .line 260
    invoke-static {v7}, Lkbj;->c(Ljvu;)V

    .line 261
    .line 262
    .line 263
    goto :goto_0

    .line 264
    :cond_4
    sget v7, Lus;->a:I

    .line 265
    .line 266
    iget-object v7, v5, Lkbj;->a:Ljava/lang/Object;

    .line 267
    .line 268
    invoke-static {v7}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    new-instance v8, Ljvt;

    .line 272
    .line 273
    check-cast v7, Landroid/speech/RecognitionService$Callback;

    .line 274
    .line 275
    invoke-direct {v8, v7, v6}, Ljvt;-><init>(Landroid/speech/RecognitionService$Callback;I)V

    .line 276
    .line 277
    .line 278
    invoke-static {v8}, Lkbj;->c(Ljvu;)V

    .line 279
    .line 280
    .line 281
    :goto_0
    iget-object v6, v5, Lkbj;->b:Ljava/lang/Object;

    .line 282
    .line 283
    iget-object v5, v5, Lkbj;->a:Ljava/lang/Object;

    .line 284
    .line 285
    check-cast v6, Ljvv;

    .line 286
    .line 287
    iget-object v6, v6, Ljvv;->b:Lj$/util/concurrent/ConcurrentHashMap;

    .line 288
    .line 289
    invoke-virtual {v6, v5}, Lj$/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    :cond_5
    iget-object v5, v0, Ljvl;->c:Ljvm;

    .line 293
    .line 294
    iget-object v6, v0, Ljvl;->d:Lkbj;

    .line 295
    .line 296
    iget-object v5, v5, Ljvm;->d:Lj$/util/concurrent/ConcurrentHashMap;

    .line 297
    .line 298
    invoke-virtual {v5, v6}, Lj$/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    iget-object v5, v0, Ljvl;->c:Ljvm;

    .line 302
    .line 303
    iget-object v0, v0, Ljvl;->a:Ljava/lang/String;

    .line 304
    .line 305
    new-instance v6, Ljvi;

    .line 306
    .line 307
    invoke-direct {v6, v0, v10}, Ljvi;-><init>(Ljava/lang/String;I)V

    .line 308
    .line 309
    .line 310
    iget-object v0, v5, Ljvm;->f:Lj$/util/Optional;

    .line 311
    .line 312
    invoke-virtual {v0, v6}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 313
    .line 314
    .line 315
    :goto_1
    iget-object v0, p0, Ljun;->b:Ljuo;

    .line 316
    .line 317
    iget-object v0, v0, Ljuo;->f:Lkzi;

    .line 318
    .line 319
    invoke-virtual {v0}, Lkzi;->e()Z

    .line 320
    .line 321
    .line 322
    move-result v5

    .line 323
    if-eqz v5, :cond_6

    .line 324
    .line 325
    invoke-virtual {v0}, Lkzi;->b()Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    check-cast v0, Ljsl;

    .line 330
    .line 331
    invoke-interface {v0}, Ljsl;->b()V

    .line 332
    .line 333
    .line 334
    :cond_6
    iget-object v0, p0, Ljun;->a:Lkzi;

    .line 335
    .line 336
    invoke-virtual {v0}, Lkzi;->e()Z

    .line 337
    .line 338
    .line 339
    move-result v5

    .line 340
    if-eqz v5, :cond_7

    .line 341
    .line 342
    invoke-virtual {v0}, Lkzi;->b()Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    check-cast v0, Ljtx;

    .line 347
    .line 348
    invoke-interface {v0, v1}, Ljtx;->d(Lhqk;)V

    .line 349
    .line 350
    .line 351
    :cond_7
    iget-object v0, p0, Ljun;->b:Ljuo;

    .line 352
    .line 353
    iget-object v0, v0, Ljuo;->w:Lhqd;

    .line 354
    .line 355
    if-eqz v0, :cond_9

    .line 356
    .line 357
    sget-object v0, Ljuo;->a:Llob;

    .line 358
    .line 359
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    check-cast v0, Llnz;

    .line 364
    .line 365
    const/16 v1, 0x374

    .line 366
    .line 367
    invoke-interface {v0, v2, v3, v1, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    check-cast v0, Llnz;

    .line 372
    .line 373
    const-string v1, "#handleStop: scheduleSodaTimeout"

    .line 374
    .line 375
    invoke-interface {v0, v1}, Llnz;->s(Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    iget-object p0, p0, Ljun;->b:Ljuo;

    .line 379
    .line 380
    iget-object v0, p0, Ljuo;->g:Lmnj;

    .line 381
    .line 382
    iget-wide v1, v0, Lmnj;->b:J

    .line 383
    .line 384
    const-wide/16 v3, -0x1

    .line 385
    .line 386
    cmp-long v1, v1, v3

    .line 387
    .line 388
    if-nez v1, :cond_8

    .line 389
    .line 390
    iget-object p0, p0, Ljuo;->w:Lhqd;

    .line 391
    .line 392
    sget-object v0, Lmra;->a:Lmnj;

    .line 393
    .line 394
    invoke-static {v0}, Lmra;->c(Lmnj;)V

    .line 395
    .line 396
    .line 397
    invoke-virtual {p0, v0}, Lhqd;->e(Lmnj;)V

    .line 398
    .line 399
    .line 400
    goto :goto_2

    .line 401
    :cond_8
    iget-object p0, p0, Ljuo;->w:Lhqd;

    .line 402
    .line 403
    invoke-virtual {p0, v0}, Lhqd;->e(Lmnj;)V

    .line 404
    .line 405
    .line 406
    :cond_9
    :goto_2
    const/4 p0, 0x0

    .line 407
    return-object p0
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
