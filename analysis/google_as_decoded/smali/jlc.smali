.class public final synthetic Ljlc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lman;

.field public final synthetic b:Lman;

.field public final synthetic c:Ljno;


# direct methods
.method public synthetic constructor <init>(Lman;Lman;Ljno;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljlc;->a:Lman;

    .line 5
    .line 6
    iput-object p2, p0, Ljlc;->b:Lman;

    .line 7
    .line 8
    iput-object p3, p0, Ljlc;->c:Ljno;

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
.method public final call()Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Ljlc;->a:Lman;

    .line 4
    .line 5
    invoke-static {v1}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Llgq;

    .line 10
    .line 11
    iget-object v2, v0, Ljlc;->b:Lman;

    .line 12
    .line 13
    invoke-static {v2}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Llgq;

    .line 18
    .line 19
    invoke-static {v2}, Logo;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    const/4 v5, 0x1

    .line 36
    const/4 v6, 0x0

    .line 37
    if-eqz v4, :cond_5

    .line 38
    .line 39
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    move-object v7, v4

    .line 44
    check-cast v7, Ljkw;

    .line 45
    .line 46
    invoke-virtual {v1}, Llgq;->isEmpty()Z

    .line 47
    .line 48
    .line 49
    move-result v8

    .line 50
    if-eqz v8, :cond_1

    .line 51
    .line 52
    sget-object v5, Ljlp;->a:Llph;

    .line 53
    .line 54
    invoke-virtual {v5}, Llns;->g()Lloq;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    check-cast v5, Llpe;

    .line 59
    .line 60
    const-string v6, "No downloadable packs available. Return installed packs."

    .line 61
    .line 62
    invoke-interface {v5, v6}, Llpe;->s(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_1
    invoke-static {v1}, Logo;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    instance-of v8, v1, Ljava/util/Collection;

    .line 70
    .line 71
    if-eqz v8, :cond_3

    .line 72
    .line 73
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 74
    .line 75
    .line 76
    move-result v8

    .line 77
    if-eqz v8, :cond_3

    .line 78
    .line 79
    :cond_2
    move v5, v6

    .line 80
    goto :goto_1

    .line 81
    :cond_3
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 82
    .line 83
    .line 84
    move-result-object v8

    .line 85
    :cond_4
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    .line 87
    .line 88
    move-result v9

    .line 89
    if-eqz v9, :cond_2

    .line 90
    .line 91
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v9

    .line 95
    check-cast v9, Ljkw;

    .line 96
    .line 97
    iget-object v10, v9, Ljkw;->a:Ljava/util/Locale;

    .line 98
    .line 99
    iget-object v11, v7, Ljkw;->a:Ljava/util/Locale;

    .line 100
    .line 101
    invoke-virtual {v10, v11}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v10

    .line 105
    if-eqz v10, :cond_4

    .line 106
    .line 107
    iget v9, v9, Ljkw;->b:I

    .line 108
    .line 109
    iget v10, v7, Ljkw;->b:I

    .line 110
    .line 111
    if-lt v9, v10, :cond_4

    .line 112
    .line 113
    :goto_1
    sget-object v6, Ljlp;->a:Llph;

    .line 114
    .line 115
    invoke-virtual {v6}, Llns;->b()Lloq;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    check-cast v6, Llpe;

    .line 120
    .line 121
    invoke-virtual {v7}, Ljkw;->b()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v7

    .line 125
    const-string v8, "Due to rollback enablement, inspecting validity of pack %s. Result: %b"

    .line 126
    .line 127
    invoke-interface {v6, v8, v7, v5}, Llpe;->H(Ljava/lang/String;Ljava/lang/Object;Z)V

    .line 128
    .line 129
    .line 130
    if-eqz v5, :cond_0

    .line 131
    .line 132
    :goto_2
    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_5
    new-instance v2, Ljava/util/ArrayList;

    .line 137
    .line 138
    invoke-static {v3}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 139
    .line 140
    .line 141
    move-result v4

    .line 142
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 143
    .line 144
    .line 145
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 150
    .line 151
    .line 152
    move-result v4

    .line 153
    if-eqz v4, :cond_f

    .line 154
    .line 155
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    check-cast v4, Ljkw;

    .line 160
    .line 161
    invoke-static {v1}, Logo;->b(Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    const-string v7, "installedPack"

    .line 165
    .line 166
    invoke-static {v4, v7}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    const-string v7, "downloadablePacks"

    .line 170
    .line 171
    invoke-static {v1, v7}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    iget-object v7, v4, Ljkw;->d:Llgy;

    .line 175
    .line 176
    invoke-virtual {v7}, Llgy;->isEmpty()Z

    .line 177
    .line 178
    .line 179
    move-result v7

    .line 180
    if-eqz v7, :cond_e

    .line 181
    .line 182
    new-instance v7, Ljava/util/ArrayList;

    .line 183
    .line 184
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 185
    .line 186
    .line 187
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 188
    .line 189
    .line 190
    move-result-object v8

    .line 191
    :cond_6
    :goto_4
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 192
    .line 193
    .line 194
    move-result v9

    .line 195
    if-eqz v9, :cond_7

    .line 196
    .line 197
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v9

    .line 201
    move-object v10, v9

    .line 202
    check-cast v10, Ljkw;

    .line 203
    .line 204
    invoke-virtual {v10, v4}, Ljkw;->d(Ljkw;)Z

    .line 205
    .line 206
    .line 207
    move-result v10

    .line 208
    if-eqz v10, :cond_6

    .line 209
    .line 210
    invoke-interface {v7, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    goto :goto_4

    .line 214
    :cond_7
    new-instance v8, Ljava/util/ArrayList;

    .line 215
    .line 216
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 217
    .line 218
    .line 219
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 220
    .line 221
    .line 222
    move-result-object v7

    .line 223
    :cond_8
    :goto_5
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 224
    .line 225
    .line 226
    move-result v9

    .line 227
    if-eqz v9, :cond_9

    .line 228
    .line 229
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v9

    .line 233
    move-object v10, v9

    .line 234
    check-cast v10, Ljkw;

    .line 235
    .line 236
    invoke-virtual {v10}, Ljkw;->c()Z

    .line 237
    .line 238
    .line 239
    move-result v10

    .line 240
    if-eqz v10, :cond_8

    .line 241
    .line 242
    invoke-interface {v8, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    goto :goto_5

    .line 246
    :cond_9
    new-instance v7, Ljava/util/ArrayList;

    .line 247
    .line 248
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 249
    .line 250
    .line 251
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 252
    .line 253
    .line 254
    move-result-object v8

    .line 255
    :cond_a
    :goto_6
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 256
    .line 257
    .line 258
    move-result v9

    .line 259
    if-eqz v9, :cond_b

    .line 260
    .line 261
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v9

    .line 265
    move-object v10, v9

    .line 266
    check-cast v10, Ljkw;

    .line 267
    .line 268
    iget-object v10, v10, Ljkw;->d:Llgy;

    .line 269
    .line 270
    invoke-virtual {v10}, Llgy;->isEmpty()Z

    .line 271
    .line 272
    .line 273
    move-result v10

    .line 274
    if-nez v10, :cond_a

    .line 275
    .line 276
    invoke-interface {v7, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    goto :goto_6

    .line 280
    :cond_b
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 281
    .line 282
    .line 283
    move-result v8

    .line 284
    if-eqz v8, :cond_c

    .line 285
    .line 286
    sget-object v7, Ljlp;->a:Llph;

    .line 287
    .line 288
    invoke-virtual {v7}, Llns;->b()Lloq;

    .line 289
    .line 290
    .line 291
    move-result-object v7

    .line 292
    check-cast v7, Llpe;

    .line 293
    .line 294
    iget-object v8, v4, Ljkw;->a:Ljava/util/Locale;

    .line 295
    .line 296
    iget v9, v4, Ljkw;->b:I

    .line 297
    .line 298
    const-string v10, "No feature-containing match found for [%s, %d]."

    .line 299
    .line 300
    invoke-interface {v7, v10, v8, v9}, Llpe;->E(Ljava/lang/String;Ljava/lang/Object;I)V

    .line 301
    .line 302
    .line 303
    goto :goto_7

    .line 304
    :cond_c
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 305
    .line 306
    .line 307
    move-result v8

    .line 308
    if-le v8, v5, :cond_d

    .line 309
    .line 310
    sget-object v8, Ljlp;->a:Llph;

    .line 311
    .line 312
    invoke-virtual {v8}, Llns;->f()Lloq;

    .line 313
    .line 314
    .line 315
    move-result-object v8

    .line 316
    check-cast v8, Llpe;

    .line 317
    .line 318
    iget-object v9, v4, Ljkw;->a:Ljava/util/Locale;

    .line 319
    .line 320
    iget v10, v4, Ljkw;->b:I

    .line 321
    .line 322
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 323
    .line 324
    .line 325
    move-result-object v10

    .line 326
    invoke-interface {v7, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v11

    .line 330
    const-string v12, "Multiple downloadable packs found for [%s %d] which could perform a feature override. Merging configs with one of them arbitrarily: %s"

    .line 331
    .line 332
    invoke-interface {v8, v12, v9, v10, v11}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 333
    .line 334
    .line 335
    :cond_d
    invoke-interface {v7, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v7

    .line 339
    check-cast v7, Ljkw;

    .line 340
    .line 341
    iget-object v13, v7, Ljkw;->d:Llgy;

    .line 342
    .line 343
    iget-object v9, v4, Ljkw;->a:Ljava/util/Locale;

    .line 344
    .line 345
    iget v10, v4, Ljkw;->b:I

    .line 346
    .line 347
    iget v11, v4, Ljkw;->h:I

    .line 348
    .line 349
    iget-object v12, v4, Ljkw;->c:Llhz;

    .line 350
    .line 351
    iget-wide v14, v4, Ljkw;->e:J

    .line 352
    .line 353
    iget-object v7, v4, Ljkw;->f:Lkzi;

    .line 354
    .line 355
    iget-object v4, v4, Ljkw;->g:Lkzi;

    .line 356
    .line 357
    new-instance v18, Ljkw;

    .line 358
    .line 359
    move-object/from16 v8, v18

    .line 360
    .line 361
    move-object/from16 v16, v7

    .line 362
    .line 363
    move-object/from16 v17, v4

    .line 364
    .line 365
    invoke-direct/range {v8 .. v17}, Ljkw;-><init>(Ljava/util/Locale;IILlhz;Llgy;JLkzi;Lkzi;)V

    .line 366
    .line 367
    .line 368
    move-object/from16 v4, v18

    .line 369
    .line 370
    :cond_e
    :goto_7
    invoke-interface {v2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    goto/16 :goto_3

    .line 374
    .line 375
    :cond_f
    iget-object v0, v0, Ljlc;->c:Ljno;

    .line 376
    .line 377
    invoke-static {v2}, Lhgz;->C(Ljava/util/Collection;)Llgq;

    .line 378
    .line 379
    .line 380
    move-result-object v1

    .line 381
    invoke-static {v1, v0}, Ljro;->l(Llgh;Ljno;)Llhz;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    invoke-static {v0}, Ljro;->k(Llgh;)Llhz;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    return-object v0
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
