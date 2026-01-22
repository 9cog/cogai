.class public final Lbky;
.super Lhdv;
.source "PG"


# instance fields
.field public final a:Lhei;


# direct methods
.method public constructor <init>(Lhei;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lhdv;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbky;->a:Lhei;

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
.method public final synthetic a()Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, Lbky;->a:Lhei;

    .line 2
    .line 3
    sget-object v1, Lbkz;->a:Lheg;

    .line 4
    .line 5
    const-string v2, "[]"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lhei;->n(Lheg;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    :try_start_0
    new-instance v3, Lorg/json/JSONArray;

    .line 18
    .line 19
    invoke-direct {v3, v0}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    move v0, v2

    .line 23
    :goto_0
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-ge v0, v4, :cond_0

    .line 28
    .line 29
    invoke-virtual {v3, v0}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    .line 36
    add-int/lit8 v0, v0, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catch_0
    move-exception v0

    .line 40
    sget-object v3, Lfkx;->a:Llph;

    .line 41
    .line 42
    invoke-virtual {v3}, Llns;->h()Lloq;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    check-cast v3, Llpe;

    .line 47
    .line 48
    invoke-interface {v3, v0}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Llpe;

    .line 53
    .line 54
    const-string v3, "Could not parse json data"

    .line 55
    .line 56
    invoke-interface {v0, v3}, Llpe;->s(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    :cond_0
    sget-object v0, Lbku;->a:Llgq;

    .line 60
    .line 61
    new-instance v0, Lbkt;

    .line 62
    .line 63
    invoke-direct {v0}, Lbkt;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v2}, Lbkt;->c(Z)V

    .line 67
    .line 68
    .line 69
    const-string v2, "aiai/action_ranking_rp/prod"

    .line 70
    .line 71
    iput-object v2, v0, Lbkt;->b:Ljava/lang/String;

    .line 72
    .line 73
    const/16 v2, 0xe

    .line 74
    .line 75
    iput v2, v0, Lbkt;->c:I

    .line 76
    .line 77
    iget-byte v2, v0, Lbkt;->h:B

    .line 78
    .line 79
    or-int/lit8 v2, v2, 0x2

    .line 80
    .line 81
    int-to-byte v2, v2

    .line 82
    iput-byte v2, v0, Lbkt;->h:B

    .line 83
    .line 84
    sget-object v2, Lbku;->a:Llgq;

    .line 85
    .line 86
    invoke-virtual {v0, v2}, Lbkt;->b(Llgq;)V

    .line 87
    .line 88
    .line 89
    const-string v2, "verb_preserving_action_invoke_frequency"

    .line 90
    .line 91
    invoke-virtual {v0, v2}, Lbkt;->a(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    sget-object v2, Lbku;->b:Ljava/lang/Float;

    .line 95
    .line 96
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    invoke-virtual {v0, v2}, Lbkt;->e(F)V

    .line 101
    .line 102
    .line 103
    sget-object v2, Lbku;->c:Ljava/lang/Float;

    .line 104
    .line 105
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    invoke-virtual {v0, v2}, Lbkt;->d(F)V

    .line 110
    .line 111
    .line 112
    invoke-static {v1}, Llgq;->j(Ljava/util/Collection;)Llgq;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {v0, v1}, Lbkt;->b(Llgq;)V

    .line 117
    .line 118
    .line 119
    iget-object v1, p0, Lbky;->a:Lhei;

    .line 120
    .line 121
    sget-object v2, Lbkz;->b:Lheg;

    .line 122
    .line 123
    invoke-static {v1, v2}, Lhfc;->g(Lhei;Lheg;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-virtual {v0, v1}, Lbkt;->a(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    iget-object v1, p0, Lbky;->a:Lhei;

    .line 131
    .line 132
    sget-object v2, Lbkz;->c:Lhed;

    .line 133
    .line 134
    invoke-static {v1, v2}, Lhfc;->d(Lhei;Lhed;)Ljava/lang/Float;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    invoke-virtual {v0, v1}, Lbkt;->e(F)V

    .line 143
    .line 144
    .line 145
    iget-object v1, p0, Lbky;->a:Lhei;

    .line 146
    .line 147
    sget-object v2, Lbkz;->e:Lhed;

    .line 148
    .line 149
    invoke-static {v1, v2}, Lhfc;->d(Lhei;Lhed;)Ljava/lang/Float;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    invoke-virtual {v0, v1}, Lbkt;->d(F)V

    .line 158
    .line 159
    .line 160
    iget-object p0, p0, Lbky;->a:Lhei;

    .line 161
    .line 162
    sget-object v1, Lbkz;->d:Lheb;

    .line 163
    .line 164
    invoke-static {p0, v1}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 169
    .line 170
    .line 171
    move-result p0

    .line 172
    invoke-virtual {v0, p0}, Lbkt;->c(Z)V

    .line 173
    .line 174
    .line 175
    iget-byte p0, v0, Lbkt;->h:B

    .line 176
    .line 177
    const/16 v1, 0xf

    .line 178
    .line 179
    if-ne p0, v1, :cond_2

    .line 180
    .line 181
    iget-object p0, v0, Lbkt;->b:Ljava/lang/String;

    .line 182
    .line 183
    if-eqz p0, :cond_2

    .line 184
    .line 185
    iget-object p0, v0, Lbkt;->d:Llgq;

    .line 186
    .line 187
    if-eqz p0, :cond_2

    .line 188
    .line 189
    iget-object p0, v0, Lbkt;->e:Ljava/lang/String;

    .line 190
    .line 191
    if-nez p0, :cond_1

    .line 192
    .line 193
    goto :goto_1

    .line 194
    :cond_1
    new-instance p0, Lbkv;

    .line 195
    .line 196
    iget-boolean v2, v0, Lbkt;->a:Z

    .line 197
    .line 198
    iget-object v3, v0, Lbkt;->b:Ljava/lang/String;

    .line 199
    .line 200
    iget v4, v0, Lbkt;->c:I

    .line 201
    .line 202
    iget-object v5, v0, Lbkt;->d:Llgq;

    .line 203
    .line 204
    iget-object v6, v0, Lbkt;->e:Ljava/lang/String;

    .line 205
    .line 206
    iget v7, v0, Lbkt;->f:F

    .line 207
    .line 208
    iget v8, v0, Lbkt;->g:F

    .line 209
    .line 210
    move-object v1, p0

    .line 211
    invoke-direct/range {v1 .. v8}, Lbkv;-><init>(ZLjava/lang/String;ILlgq;Ljava/lang/String;FF)V

    .line 212
    .line 213
    .line 214
    return-object p0

    .line 215
    :cond_2
    :goto_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 216
    .line 217
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 218
    .line 219
    .line 220
    iget-byte v1, v0, Lbkt;->h:B

    .line 221
    .line 222
    and-int/lit8 v1, v1, 0x1

    .line 223
    .line 224
    if-nez v1, :cond_3

    .line 225
    .line 226
    const-string v1, " enableActionRankingLearning"

    .line 227
    .line 228
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    :cond_3
    iget-object v1, v0, Lbkt;->b:Ljava/lang/String;

    .line 232
    .line 233
    if-nez v1, :cond_4

    .line 234
    .line 235
    const-string v1, " learningPopulationName"

    .line 236
    .line 237
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    :cond_4
    iget-byte v1, v0, Lbkt;->h:B

    .line 241
    .line 242
    and-int/lit8 v1, v1, 0x2

    .line 243
    .line 244
    if-nez v1, :cond_5

    .line 245
    .line 246
    const-string v1, " learningExampleTtlDays"

    .line 247
    .line 248
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    :cond_5
    iget-object v1, v0, Lbkt;->d:Llgq;

    .line 252
    .line 253
    if-nez v1, :cond_6

    .line 254
    .line 255
    const-string v1, " actionRankingTypeByEntityType"

    .line 256
    .line 257
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    :cond_6
    iget-object v1, v0, Lbkt;->e:Ljava/lang/String;

    .line 261
    .line 262
    if-nez v1, :cond_7

    .line 263
    .line 264
    const-string v1, " actionRankingType"

    .line 265
    .line 266
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    :cond_7
    iget-byte v1, v0, Lbkt;->h:B

    .line 270
    .line 271
    and-int/lit8 v1, v1, 0x4

    .line 272
    .line 273
    if-nez v1, :cond_8

    .line 274
    .line 275
    const-string v1, " randomRankingProb"

    .line 276
    .line 277
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    :cond_8
    iget-byte v0, v0, Lbkt;->h:B

    .line 281
    .line 282
    and-int/lit8 v0, v0, 0x8

    .line 283
    .line 284
    if-nez v0, :cond_9

    .line 285
    .line 286
    const-string v0, " irrelevantDeviceSelectionProb"

    .line 287
    .line 288
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    :cond_9
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 292
    .line 293
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object p0

    .line 297
    const-string v1, "Missing required properties:"

    .line 298
    .line 299
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object p0

    .line 303
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    throw v0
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
