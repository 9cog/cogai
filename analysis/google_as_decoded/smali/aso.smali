.class final Laso;
.super Logp;
.source "PG"

# interfaces
.implements Lofi;


# instance fields
.field final synthetic a:Lask;

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Lnzn;

.field private final synthetic d:I


# direct methods
.method public constructor <init>(Lask;Ljava/lang/String;Lnzn;I)V
    .locals 0

    .line 1
    iput p4, p0, Laso;->d:I

    iput-object p1, p0, Laso;->a:Lask;

    iput-object p2, p0, Laso;->b:Ljava/lang/String;

    iput-object p3, p0, Laso;->c:Lnzn;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Logp;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lnzn;Lask;Ljava/lang/String;I)V
    .locals 0

    .line 2
    iput p4, p0, Laso;->d:I

    iput-object p1, p0, Laso;->c:Lnzn;

    iput-object p2, p0, Laso;->a:Lask;

    iput-object p3, p0, Laso;->b:Ljava/lang/String;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Logp;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final synthetic a()Ljava/lang/Object;
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Laso;->d:I

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, v0, Laso;->a:Lask;

    .line 8
    .line 9
    iget-object v2, v0, Laso;->b:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v0, v0, Laso;->c:Lnzn;

    .line 12
    .line 13
    invoke-static {v0}, Lobr;->N(Ljava/lang/Object;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v3, Larv;

    .line 18
    .line 19
    sget-object v4, Lapg;->b:Lapg;

    .line 20
    .line 21
    invoke-direct {v3, v1, v2, v4, v0}, Larv;-><init>(Lask;Ljava/lang/String;Lapg;Ljava/util/List;)V

    .line 22
    .line 23
    .line 24
    invoke-static {v3}, Laxr;->a(Larv;)V

    .line 25
    .line 26
    .line 27
    sget-object v0, Locn;->a:Locn;

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_0
    iget-object v1, v0, Laso;->b:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v2, v0, Laso;->a:Lask;

    .line 33
    .line 34
    iget-object v3, v0, Laso;->c:Lnzn;

    .line 35
    .line 36
    new-instance v4, Laso;

    .line 37
    .line 38
    const/4 v5, 0x1

    .line 39
    invoke-direct {v4, v3, v2, v1, v5}, Laso;-><init>(Lnzn;Lask;Ljava/lang/String;I)V

    .line 40
    .line 41
    .line 42
    iget-object v1, v2, Lask;->d:Landroidx/work/impl/WorkDatabase;

    .line 43
    .line 44
    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->E()Lawq;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iget-object v2, v0, Laso;->b:Ljava/lang/String;

    .line 49
    .line 50
    invoke-interface {v1, v2}, Lawq;->e(Ljava/lang/String;)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-gt v3, v5, :cond_9

    .line 59
    .line 60
    invoke-static {v2}, Lobr;->ai(Ljava/util/List;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    check-cast v2, Lawn;

    .line 65
    .line 66
    if-nez v2, :cond_1

    .line 67
    .line 68
    invoke-interface {v4}, Lofi;->a()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    goto/16 :goto_1

    .line 72
    .line 73
    :cond_1
    iget-object v3, v2, Lawn;->a:Ljava/lang/String;

    .line 74
    .line 75
    invoke-interface {v1, v3}, Lawq;->b(Ljava/lang/String;)Lawp;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    if-eqz v3, :cond_8

    .line 80
    .line 81
    invoke-virtual {v3}, Lawp;->e()Z

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-eqz v3, :cond_7

    .line 86
    .line 87
    iget-object v3, v2, Lawn;->b:Laqg;

    .line 88
    .line 89
    sget-object v5, Laqg;->f:Laqg;

    .line 90
    .line 91
    if-ne v3, v5, :cond_2

    .line 92
    .line 93
    iget-object v0, v2, Lawn;->a:Ljava/lang/String;

    .line 94
    .line 95
    invoke-interface {v1, v0}, Lawq;->f(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-interface {v4}, Lofi;->a()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    goto/16 :goto_1

    .line 102
    .line 103
    :cond_2
    iget-object v1, v0, Laso;->c:Lnzn;

    .line 104
    .line 105
    iget-object v4, v2, Lawn;->a:Ljava/lang/String;

    .line 106
    .line 107
    iget-object v1, v1, Lnzn;->a:Ljava/lang/Object;

    .line 108
    .line 109
    move-object v3, v1

    .line 110
    check-cast v3, Lawp;

    .line 111
    .line 112
    const/4 v15, 0x0

    .line 113
    const v16, 0xfffffe

    .line 114
    .line 115
    .line 116
    const/4 v5, 0x0

    .line 117
    const/4 v6, 0x0

    .line 118
    const/4 v7, 0x0

    .line 119
    const/4 v8, 0x0

    .line 120
    const-wide/16 v9, 0x0

    .line 121
    .line 122
    const/4 v11, 0x0

    .line 123
    const/4 v12, 0x0

    .line 124
    const-wide/16 v13, 0x0

    .line 125
    .line 126
    invoke-static/range {v3 .. v16}, Lawp;->f(Lawp;Ljava/lang/String;Laqg;Ljava/lang/String;Lapa;IJIIJII)Lawp;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    iget-object v2, v0, Laso;->a:Lask;

    .line 131
    .line 132
    iget-object v2, v2, Lask;->f:Larh;

    .line 133
    .line 134
    const-string v3, "processor"

    .line 135
    .line 136
    invoke-static {v2, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    iget-object v3, v0, Laso;->a:Lask;

    .line 140
    .line 141
    iget-object v3, v3, Lask;->d:Landroidx/work/impl/WorkDatabase;

    .line 142
    .line 143
    const-string v4, "workDatabase"

    .line 144
    .line 145
    invoke-static {v3, v4}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    iget-object v4, v0, Laso;->a:Lask;

    .line 149
    .line 150
    iget-object v4, v4, Lask;->c:Laot;

    .line 151
    .line 152
    const-string v5, "configuration"

    .line 153
    .line 154
    invoke-static {v4, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    iget-object v5, v0, Laso;->a:Lask;

    .line 158
    .line 159
    iget-object v5, v5, Lask;->e:Ljava/util/List;

    .line 160
    .line 161
    const-string v6, "schedulers"

    .line 162
    .line 163
    invoke-static {v5, v6}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    iget-object v0, v0, Laso;->c:Lnzn;

    .line 167
    .line 168
    iget-object v6, v1, Lawp;->a:Ljava/lang/String;

    .line 169
    .line 170
    invoke-virtual {v3}, Landroidx/work/impl/WorkDatabase;->E()Lawq;

    .line 171
    .line 172
    .line 173
    move-result-object v7

    .line 174
    invoke-interface {v7, v6}, Lawq;->b(Ljava/lang/String;)Lawp;

    .line 175
    .line 176
    .line 177
    move-result-object v7

    .line 178
    if-eqz v7, :cond_6

    .line 179
    .line 180
    iget-object v8, v7, Lawp;->b:Laqg;

    .line 181
    .line 182
    invoke-virtual {v8}, Laqg;->a()Z

    .line 183
    .line 184
    .line 185
    move-result v8

    .line 186
    if-nez v8, :cond_5

    .line 187
    .line 188
    invoke-virtual {v7}, Lawp;->e()Z

    .line 189
    .line 190
    .line 191
    move-result v8

    .line 192
    invoke-virtual {v1}, Lawp;->e()Z

    .line 193
    .line 194
    .line 195
    move-result v9

    .line 196
    xor-int/2addr v8, v9

    .line 197
    if-nez v8, :cond_4

    .line 198
    .line 199
    invoke-virtual {v2, v6}, Larh;->c(Ljava/lang/String;)Z

    .line 200
    .line 201
    .line 202
    move-result v2

    .line 203
    if-nez v2, :cond_3

    .line 204
    .line 205
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 206
    .line 207
    .line 208
    move-result-object v8

    .line 209
    :goto_0
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 210
    .line 211
    .line 212
    move-result v9

    .line 213
    if-eqz v9, :cond_3

    .line 214
    .line 215
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v9

    .line 219
    check-cast v9, Larj;

    .line 220
    .line 221
    invoke-interface {v9, v6}, Larj;->b(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    goto :goto_0

    .line 225
    :cond_3
    iget-object v0, v0, Lnzn;->c:Ljava/lang/Object;

    .line 226
    .line 227
    new-instance v8, Lasn;

    .line 228
    .line 229
    move-object/from16 v17, v8

    .line 230
    .line 231
    move-object/from16 v18, v3

    .line 232
    .line 233
    move-object/from16 v19, v7

    .line 234
    .line 235
    move-object/from16 v20, v1

    .line 236
    .line 237
    move-object/from16 v21, v5

    .line 238
    .line 239
    move-object/from16 v22, v6

    .line 240
    .line 241
    move-object/from16 v23, v0

    .line 242
    .line 243
    move/from16 v24, v2

    .line 244
    .line 245
    invoke-direct/range {v17 .. v24}, Lasn;-><init>(Landroidx/work/impl/WorkDatabase;Lawp;Lawp;Ljava/util/List;Ljava/lang/String;Ljava/util/Set;Z)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v3, v8}, Lagp;->r(Ljava/lang/Runnable;)V

    .line 249
    .line 250
    .line 251
    if-nez v2, :cond_5

    .line 252
    .line 253
    invoke-static {v4, v3, v5}, Larm;->a(Laot;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 254
    .line 255
    .line 256
    goto :goto_1

    .line 257
    :cond_4
    sget-object v0, Lasp;->a:Lasp;

    .line 258
    .line 259
    new-instance v2, Ljava/lang/UnsupportedOperationException;

    .line 260
    .line 261
    new-instance v3, Ljava/lang/StringBuilder;

    .line 262
    .line 263
    const-string v4, "Can\'t update "

    .line 264
    .line 265
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    invoke-interface {v0, v7}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v4

    .line 272
    check-cast v4, Ljava/lang/String;

    .line 273
    .line 274
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    const-string v4, " Worker to "

    .line 278
    .line 279
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    invoke-interface {v0, v1}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    check-cast v0, Ljava/lang/String;

    .line 287
    .line 288
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    const-string v0, " Worker. Update operation must preserve worker\'s type."

    .line 292
    .line 293
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    invoke-direct {v2, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    throw v2

    .line 304
    :cond_5
    :goto_1
    sget-object v0, Locn;->a:Locn;

    .line 305
    .line 306
    return-object v0

    .line 307
    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 308
    .line 309
    const-string v1, "Worker with "

    .line 310
    .line 311
    const-string v2, " doesn\'t exist"

    .line 312
    .line 313
    invoke-static {v6, v1, v2}, La;->am(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    throw v0

    .line 321
    :cond_7
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 322
    .line 323
    const-string v1, "Can\'t update OneTimeWorker to Periodic Worker. Update operation must preserve worker\'s type."

    .line 324
    .line 325
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    throw v0

    .line 329
    :cond_8
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 330
    .line 331
    new-instance v3, Ljava/lang/StringBuilder;

    .line 332
    .line 333
    const-string v4, "WorkSpec with "

    .line 334
    .line 335
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    iget-object v2, v2, Lawn;->a:Ljava/lang/String;

    .line 339
    .line 340
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 341
    .line 342
    .line 343
    const-string v2, ", that matches a name \""

    .line 344
    .line 345
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 346
    .line 347
    .line 348
    iget-object v0, v0, Laso;->b:Ljava/lang/String;

    .line 349
    .line 350
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    const-string v0, "\", wasn\'t found"

    .line 354
    .line 355
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 356
    .line 357
    .line 358
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    throw v1

    .line 366
    :cond_9
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 367
    .line 368
    const-string v1, "Can\'t apply UPDATE policy to the chains of work."

    .line 369
    .line 370
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    throw v0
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
