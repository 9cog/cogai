.class final Lgme;
.super Lgmt;
.source "PG"


# instance fields
.field public a:Ljava/lang/String;

.field public b:I

.field public c:J

.field public d:Llgy;

.field public e:Lbhr;

.field public f:Lbhr;

.field public g:Lbhr;

.field public h:Lbhr;

.field public i:Llgy;

.field public j:Llgy;

.field public k:S

.field private l:I

.field private m:Ljux;

.field private n:Ljava/lang/String;

.field private o:J

.field private p:Z

.field private q:I

.field private r:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lgmt;-><init>()V

    return-void
.end method

.method public constructor <init>(Lgmu;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Lgmt;-><init>()V

    check-cast p1, Lgmf;

    iget v0, p1, Lgmf;->a:I

    iput v0, p0, Lgme;->l:I

    iget-object v0, p1, Lgmf;->b:Ljava/lang/String;

    iput-object v0, p0, Lgme;->a:Ljava/lang/String;

    iget-object v0, p1, Lgmf;->c:Ljux;

    iput-object v0, p0, Lgme;->m:Ljux;

    iget v0, p1, Lgmf;->d:I

    iput v0, p0, Lgme;->b:I

    iget-object v0, p1, Lgmf;->e:Ljava/lang/String;

    iput-object v0, p0, Lgme;->n:Ljava/lang/String;

    iget-wide v0, p1, Lgmf;->f:J

    iput-wide v0, p0, Lgme;->c:J

    iget-wide v0, p1, Lgmf;->g:J

    iput-wide v0, p0, Lgme;->o:J

    iget-boolean v0, p1, Lgmf;->h:Z

    iput-boolean v0, p0, Lgme;->p:Z

    iget v0, p1, Lgmf;->i:I

    iput v0, p0, Lgme;->q:I

    iget-object v0, p1, Lgmf;->j:Llgy;

    iput-object v0, p0, Lgme;->d:Llgy;

    iget-object v0, p1, Lgmf;->k:Lbhr;

    iput-object v0, p0, Lgme;->e:Lbhr;

    iget-object v0, p1, Lgmf;->l:Lbhr;

    iput-object v0, p0, Lgme;->f:Lbhr;

    iget-object v0, p1, Lgmf;->m:Lbhr;

    iput-object v0, p0, Lgme;->g:Lbhr;

    iget-object v0, p1, Lgmf;->n:Lbhr;

    iput-object v0, p0, Lgme;->h:Lbhr;

    iget-object v0, p1, Lgmf;->o:Llgy;

    iput-object v0, p0, Lgme;->i:Llgy;

    iget-object v0, p1, Lgmf;->p:Llgy;

    iput-object v0, p0, Lgme;->j:Llgy;

    iget-boolean p1, p1, Lgmf;->q:Z

    iput-boolean p1, p0, Lgme;->r:Z

    const/16 p1, 0x7fff

    iput-short p1, p0, Lgme;->k:S

    return-void
.end method


# virtual methods
.method public final a()Lgmu;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-short v1, v0, Lgme;->k:S

    .line 4
    .line 5
    const/16 v2, 0x7fff

    .line 6
    .line 7
    if-ne v1, v2, :cond_1

    .line 8
    .line 9
    iget-object v5, v0, Lgme;->a:Ljava/lang/String;

    .line 10
    .line 11
    if-eqz v5, :cond_1

    .line 12
    .line 13
    iget-object v6, v0, Lgme;->m:Ljux;

    .line 14
    .line 15
    if-eqz v6, :cond_1

    .line 16
    .line 17
    iget-object v8, v0, Lgme;->n:Ljava/lang/String;

    .line 18
    .line 19
    if-eqz v8, :cond_1

    .line 20
    .line 21
    iget-object v15, v0, Lgme;->d:Llgy;

    .line 22
    .line 23
    if-eqz v15, :cond_1

    .line 24
    .line 25
    iget-object v1, v0, Lgme;->e:Lbhr;

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    iget-object v2, v0, Lgme;->f:Lbhr;

    .line 30
    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    iget-object v14, v0, Lgme;->g:Lbhr;

    .line 34
    .line 35
    if-eqz v14, :cond_1

    .line 36
    .line 37
    iget-object v13, v0, Lgme;->h:Lbhr;

    .line 38
    .line 39
    if-eqz v13, :cond_1

    .line 40
    .line 41
    iget-object v11, v0, Lgme;->i:Llgy;

    .line 42
    .line 43
    if-eqz v11, :cond_1

    .line 44
    .line 45
    iget-object v12, v0, Lgme;->j:Llgy;

    .line 46
    .line 47
    if-nez v12, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    new-instance v23, Lgmf;

    .line 51
    .line 52
    move-object/from16 v3, v23

    .line 53
    .line 54
    iget v4, v0, Lgme;->l:I

    .line 55
    .line 56
    iget v7, v0, Lgme;->b:I

    .line 57
    .line 58
    iget-wide v9, v0, Lgme;->c:J

    .line 59
    .line 60
    move-object/from16 v16, v11

    .line 61
    .line 62
    move-object/from16 v17, v12

    .line 63
    .line 64
    iget-wide v11, v0, Lgme;->o:J

    .line 65
    .line 66
    move-object/from16 v20, v16

    .line 67
    .line 68
    move-object/from16 v21, v17

    .line 69
    .line 70
    move-object/from16 v16, v13

    .line 71
    .line 72
    iget-boolean v13, v0, Lgme;->p:Z

    .line 73
    .line 74
    move-object/from16 v19, v16

    .line 75
    .line 76
    move-object/from16 v16, v14

    .line 77
    .line 78
    iget v14, v0, Lgme;->q:I

    .line 79
    .line 80
    move-object/from16 v18, v16

    .line 81
    .line 82
    iget-boolean v0, v0, Lgme;->r:Z

    .line 83
    .line 84
    move/from16 v22, v0

    .line 85
    .line 86
    move-object/from16 v16, v1

    .line 87
    .line 88
    move-object/from16 v17, v2

    .line 89
    .line 90
    invoke-direct/range {v3 .. v22}, Lgmf;-><init>(ILjava/lang/String;Ljux;ILjava/lang/String;JJZILlgy;Lbhr;Lbhr;Lbhr;Lbhr;Llgy;Llgy;Z)V

    .line 91
    .line 92
    .line 93
    return-object v23

    .line 94
    :cond_1
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 97
    .line 98
    .line 99
    iget-short v2, v0, Lgme;->k:S

    .line 100
    .line 101
    and-int/lit8 v2, v2, 0x1

    .line 102
    .line 103
    if-nez v2, :cond_2

    .line 104
    .line 105
    const-string v2, " modelVersion"

    .line 106
    .line 107
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    :cond_2
    iget-object v2, v0, Lgme;->a:Ljava/lang/String;

    .line 111
    .line 112
    if-nez v2, :cond_3

    .line 113
    .line 114
    const-string v2, " locale"

    .line 115
    .line 116
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    :cond_3
    iget-object v2, v0, Lgme;->m:Ljux;

    .line 120
    .line 121
    if-nez v2, :cond_4

    .line 122
    .line 123
    const-string v2, " personalizationInfo"

    .line 124
    .line 125
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    :cond_4
    iget-short v2, v0, Lgme;->k:S

    .line 129
    .line 130
    and-int/lit8 v2, v2, 0x2

    .line 131
    .line 132
    if-nez v2, :cond_5

    .line 133
    .line 134
    const-string v2, " callerUid"

    .line 135
    .line 136
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    :cond_5
    iget-object v2, v0, Lgme;->n:Ljava/lang/String;

    .line 140
    .line 141
    if-nez v2, :cond_6

    .line 142
    .line 143
    const-string v2, " callingPackageName"

    .line 144
    .line 145
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    :cond_6
    iget-short v2, v0, Lgme;->k:S

    .line 149
    .line 150
    and-int/lit8 v2, v2, 0x4

    .line 151
    .line 152
    if-nez v2, :cond_7

    .line 153
    .line 154
    const-string v2, " startTimeMs"

    .line 155
    .line 156
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    :cond_7
    iget-short v2, v0, Lgme;->k:S

    .line 160
    .line 161
    and-int/lit8 v2, v2, 0x8

    .line 162
    .line 163
    if-nez v2, :cond_8

    .line 164
    .line 165
    const-string v2, " endTimeMs"

    .line 166
    .line 167
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    :cond_8
    iget-short v2, v0, Lgme;->k:S

    .line 171
    .line 172
    and-int/lit8 v2, v2, 0x10

    .line 173
    .line 174
    if-nez v2, :cond_9

    .line 175
    .line 176
    const-string v2, " sodaFirstWordTranscriptionMs"

    .line 177
    .line 178
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    :cond_9
    iget-short v2, v0, Lgme;->k:S

    .line 182
    .line 183
    and-int/lit8 v2, v2, 0x20

    .line 184
    .line 185
    if-nez v2, :cond_a

    .line 186
    .line 187
    const-string v2, " firstTranscriptionSnapshotLatencyMs"

    .line 188
    .line 189
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    :cond_a
    iget-short v2, v0, Lgme;->k:S

    .line 193
    .line 194
    and-int/lit8 v2, v2, 0x40

    .line 195
    .line 196
    if-nez v2, :cond_b

    .line 197
    .line 198
    const-string v2, " isRestart"

    .line 199
    .line 200
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    :cond_b
    iget-short v2, v0, Lgme;->k:S

    .line 204
    .line 205
    and-int/lit16 v2, v2, 0x80

    .line 206
    .line 207
    if-nez v2, :cond_c

    .line 208
    .line 209
    const-string v2, " error"

    .line 210
    .line 211
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    :cond_c
    iget-short v2, v0, Lgme;->k:S

    .line 215
    .line 216
    and-int/lit16 v2, v2, 0x100

    .line 217
    .line 218
    if-nez v2, :cond_d

    .line 219
    .line 220
    const-string v2, " sodaUnstableWordsCount"

    .line 221
    .line 222
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    :cond_d
    iget-short v2, v0, Lgme;->k:S

    .line 226
    .line 227
    and-int/lit16 v2, v2, 0x200

    .line 228
    .line 229
    if-nez v2, :cond_e

    .line 230
    .line 231
    const-string v2, " clientUnstableWordsCount"

    .line 232
    .line 233
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    :cond_e
    iget-short v2, v0, Lgme;->k:S

    .line 237
    .line 238
    and-int/lit16 v2, v2, 0x400

    .line 239
    .line 240
    if-nez v2, :cond_f

    .line 241
    .line 242
    const-string v2, " asrSessionCount"

    .line 243
    .line 244
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    :cond_f
    iget-short v2, v0, Lgme;->k:S

    .line 248
    .line 249
    and-int/lit16 v2, v2, 0x800

    .line 250
    .line 251
    if-nez v2, :cond_10

    .line 252
    .line 253
    const-string v2, " asrSegmentsCount"

    .line 254
    .line 255
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    :cond_10
    iget-short v2, v0, Lgme;->k:S

    .line 259
    .line 260
    and-int/lit16 v2, v2, 0x1000

    .line 261
    .line 262
    if-nez v2, :cond_11

    .line 263
    .line 264
    const-string v2, " moreThan2SecondsOfDecoderSilence"

    .line 265
    .line 266
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    :cond_11
    iget-short v2, v0, Lgme;->k:S

    .line 270
    .line 271
    and-int/lit16 v2, v2, 0x2000

    .line 272
    .line 273
    if-nez v2, :cond_12

    .line 274
    .line 275
    const-string v2, " moreThan5SecondsOfDecoderSilence"

    .line 276
    .line 277
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    :cond_12
    iget-object v2, v0, Lgme;->d:Llgy;

    .line 281
    .line 282
    if-nez v2, :cond_13

    .line 283
    .line 284
    const-string v2, " sameWordAtLeastThreeTimesInARow"

    .line 285
    .line 286
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    :cond_13
    iget-object v2, v0, Lgme;->e:Lbhr;

    .line 290
    .line 291
    if-nez v2, :cond_14

    .line 292
    .line 293
    const-string v2, " wordTranscriptionStats"

    .line 294
    .line 295
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 296
    .line 297
    .line 298
    :cond_14
    iget-object v2, v0, Lgme;->f:Lbhr;

    .line 299
    .line 300
    if-nez v2, :cond_15

    .line 301
    .line 302
    const-string v2, " punctuationTranscriptionStats"

    .line 303
    .line 304
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    :cond_15
    iget-object v2, v0, Lgme;->g:Lbhr;

    .line 308
    .line 309
    if-nez v2, :cond_16

    .line 310
    .line 311
    const-string v2, " predictedPunctuationTranscriptionStats"

    .line 312
    .line 313
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    :cond_16
    iget-object v2, v0, Lgme;->h:Lbhr;

    .line 317
    .line 318
    if-nez v2, :cond_17

    .line 319
    .line 320
    const-string v2, " emojiTranscriptionStats"

    .line 321
    .line 322
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    :cond_17
    iget-object v2, v0, Lgme;->i:Llgy;

    .line 326
    .line 327
    if-nez v2, :cond_18

    .line 328
    .line 329
    const-string v2, " biasedPhrasesTranscriptionStats"

    .line 330
    .line 331
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 332
    .line 333
    .line 334
    :cond_18
    iget-object v2, v0, Lgme;->j:Llgy;

    .line 335
    .line 336
    if-nez v2, :cond_19

    .line 337
    .line 338
    const-string v2, " biasedPhrasesEditStats"

    .line 339
    .line 340
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 341
    .line 342
    .line 343
    :cond_19
    iget-short v0, v0, Lgme;->k:S

    .line 344
    .line 345
    and-int/lit16 v0, v0, 0x4000

    .line 346
    .line 347
    if-nez v0, :cond_1a

    .line 348
    .line 349
    const-string v0, " isSmartDictation"

    .line 350
    .line 351
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 352
    .line 353
    .line 354
    :cond_1a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 355
    .line 356
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v1

    .line 360
    const-string v2, "Missing required properties:"

    .line 361
    .line 362
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v1

    .line 366
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 367
    .line 368
    .line 369
    throw v0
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

.method public final b(Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lgme;->n:Ljava/lang/String;

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 7
    .line 8
    const-string p1, "Null callingPackageName"

    .line 9
    .line 10
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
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

.method public final c(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lgme;->o:J

    .line 2
    .line 3
    iget-short p1, p0, Lgme;->k:S

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x8

    .line 6
    .line 7
    int-to-short p1, p1

    .line 8
    iput-short p1, p0, Lgme;->k:S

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
.end method

.method public final d(I)V
    .locals 0

    .line 1
    iput p1, p0, Lgme;->q:I

    .line 2
    .line 3
    iget-short p1, p0, Lgme;->k:S

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x80

    .line 6
    .line 7
    int-to-short p1, p1

    .line 8
    iput-short p1, p0, Lgme;->k:S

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
.end method

.method public final e(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lgme;->p:Z

    .line 2
    .line 3
    iget-short p1, p0, Lgme;->k:S

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x40

    .line 6
    .line 7
    int-to-short p1, p1

    .line 8
    iput-short p1, p0, Lgme;->k:S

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
.end method

.method public final f(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lgme;->r:Z

    .line 2
    .line 3
    iget-short p1, p0, Lgme;->k:S

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x4000

    .line 6
    .line 7
    int-to-short p1, p1

    .line 8
    iput-short p1, p0, Lgme;->k:S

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
.end method

.method public final g(I)V
    .locals 0

    .line 1
    iput p1, p0, Lgme;->l:I

    .line 2
    .line 3
    iget-short p1, p0, Lgme;->k:S

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    int-to-short p1, p1

    .line 8
    iput-short p1, p0, Lgme;->k:S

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
.end method

.method public final h(Ljux;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lgme;->m:Ljux;

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 7
    .line 8
    const-string p1, "Null personalizationInfo"

    .line 9
    .line 10
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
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
