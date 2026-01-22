.class public final Lbue;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbrj;


# instance fields
.field private final a:Lnco;

.field private final b:Ledg;

.field private final c:Lhnd;


# direct methods
.method public constructor <init>(Lnco;Lhnd;Ledg;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbue;->a:Lnco;

    .line 5
    .line 6
    iput-object p2, p0, Lbue;->c:Lhnd;

    .line 7
    .line 8
    iput-object p3, p0, Lbue;->b:Ledg;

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
.method public final a()Lbri;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static {}, Lbri;->a()Lnqj;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sget v2, Llgq;->d:I

    .line 8
    .line 9
    iget-object v2, v0, Lbue;->b:Ledg;

    .line 10
    .line 11
    sget-object v3, Llmc;->a:Llgq;

    .line 12
    .line 13
    sget-object v4, Lecm;->a:Lecm;

    .line 14
    .line 15
    invoke-interface {v2}, Ledg;->b()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lbvx;

    .line 20
    .line 21
    iget-object v2, v2, Lbvx;->e:Losh;

    .line 22
    .line 23
    iget-object v5, v2, Losh;->b:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v5, Llgq;

    .line 26
    .line 27
    invoke-virtual {v5}, Llgq;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    if-eqz v5, :cond_0

    .line 32
    .line 33
    iget-object v5, v2, Losh;->a:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v5, Llgq;

    .line 36
    .line 37
    invoke-virtual {v5}, Llgq;->isEmpty()Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-eqz v5, :cond_0

    .line 42
    .line 43
    iget-object v2, v2, Losh;->c:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v2, Llhz;

    .line 46
    .line 47
    invoke-virtual {v2}, Llhz;->isEmpty()Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_0

    .line 52
    .line 53
    goto/16 :goto_0

    .line 54
    .line 55
    :cond_0
    iget-object v2, v0, Lbue;->b:Ledg;

    .line 56
    .line 57
    invoke-interface {v2}, Ledg;->b()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    check-cast v2, Lbvx;

    .line 62
    .line 63
    iget-object v3, v2, Lbvx;->e:Losh;

    .line 64
    .line 65
    iget-object v4, v2, Lbvx;->b:Lgaw;

    .line 66
    .line 67
    iget-object v4, v4, Lgaw;->e:Lgbi;

    .line 68
    .line 69
    if-nez v4, :cond_1

    .line 70
    .line 71
    sget-object v4, Lgbi;->a:Lgbi;

    .line 72
    .line 73
    :cond_1
    iget-object v5, v3, Losh;->b:Ljava/lang/Object;

    .line 74
    .line 75
    new-instance v6, Leqv;

    .line 76
    .line 77
    const-string v7, "autofill"

    .line 78
    .line 79
    invoke-direct {v6, v7, v5}, Leqv;-><init>(Ljava/lang/String;Ljava/util/Collection;)V

    .line 80
    .line 81
    .line 82
    new-instance v5, Lnqj;

    .line 83
    .line 84
    invoke-direct {v5}, Lnqj;-><init>()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v5, v6}, Lnqj;->r(Lbre;)V

    .line 88
    .line 89
    .line 90
    const/4 v7, 0x1

    .line 91
    new-array v8, v7, [Ldyt;

    .line 92
    .line 93
    sget-object v9, Leqp;->a:Ldyt;

    .line 94
    .line 95
    const/4 v10, 0x0

    .line 96
    aput-object v9, v8, v10

    .line 97
    .line 98
    invoke-static {v8}, Lbql;->a([Ldyt;)Lbql;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    iput-object v8, v5, Lnqj;->b:Ljava/lang/Object;

    .line 103
    .line 104
    iget-object v8, v6, Leqv;->a:Ldyt;

    .line 105
    .line 106
    new-array v9, v7, [Ldyt;

    .line 107
    .line 108
    aput-object v8, v9, v10

    .line 109
    .line 110
    invoke-static {v9}, Lbrf;->a([Ldyt;)Lbrf;

    .line 111
    .line 112
    .line 113
    move-result-object v8

    .line 114
    invoke-virtual {v5, v8}, Lnqj;->s(Lbrf;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v5}, Lnqj;->q()Lbrg;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    new-instance v8, Lnqj;

    .line 122
    .line 123
    invoke-direct {v8}, Lnqj;-><init>()V

    .line 124
    .line 125
    .line 126
    iget-object v9, v3, Losh;->d:Ljava/lang/Object;

    .line 127
    .line 128
    new-instance v11, Lbuf;

    .line 129
    .line 130
    invoke-direct {v11, v9}, Lbuf;-><init>(Ljava/util/Collection;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v8, v11}, Lnqj;->r(Lbre;)V

    .line 134
    .line 135
    .line 136
    iget-object v6, v6, Leqv;->a:Ldyt;

    .line 137
    .line 138
    new-array v9, v7, [Ldyt;

    .line 139
    .line 140
    aput-object v6, v9, v10

    .line 141
    .line 142
    invoke-static {v9}, Lbql;->a([Ldyt;)Lbql;

    .line 143
    .line 144
    .line 145
    move-result-object v6

    .line 146
    iput-object v6, v8, Lnqj;->b:Ljava/lang/Object;

    .line 147
    .line 148
    new-array v6, v7, [Ldyt;

    .line 149
    .line 150
    sget-object v9, Leqt;->a:Ldyt;

    .line 151
    .line 152
    aput-object v9, v6, v10

    .line 153
    .line 154
    invoke-static {v6}, Lbrf;->a([Ldyt;)Lbrf;

    .line 155
    .line 156
    .line 157
    move-result-object v6

    .line 158
    invoke-virtual {v8, v6}, Lnqj;->s(Lbrf;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v8}, Lnqj;->q()Lbrg;

    .line 162
    .line 163
    .line 164
    move-result-object v6

    .line 165
    new-instance v8, Lnqj;

    .line 166
    .line 167
    invoke-direct {v8}, Lnqj;-><init>()V

    .line 168
    .line 169
    .line 170
    iget v12, v4, Lgbi;->c:I

    .line 171
    .line 172
    iget v13, v4, Lgbi;->d:I

    .line 173
    .line 174
    iget v14, v4, Lgbi;->e:I

    .line 175
    .line 176
    iget v4, v4, Lgbi;->f:I

    .line 177
    .line 178
    move-object/from16 v19, v8

    .line 179
    .line 180
    int-to-long v7, v4

    .line 181
    new-instance v4, Leqt;

    .line 182
    .line 183
    sget-object v17, Leqt;->b:Ldyt;

    .line 184
    .line 185
    sget-object v18, Leqo;->a:Ldyt;

    .line 186
    .line 187
    move-object v11, v4

    .line 188
    move-wide v15, v7

    .line 189
    invoke-direct/range {v11 .. v18}, Leqt;-><init>(IIIJLdyt;Ldyt;)V

    .line 190
    .line 191
    .line 192
    move-object/from16 v7, v19

    .line 193
    .line 194
    invoke-virtual {v7, v4}, Lnqj;->r(Lbre;)V

    .line 195
    .line 196
    .line 197
    const/4 v4, 0x1

    .line 198
    new-array v8, v4, [Ldyt;

    .line 199
    .line 200
    sget-object v9, Leqt;->a:Ldyt;

    .line 201
    .line 202
    aput-object v9, v8, v10

    .line 203
    .line 204
    invoke-static {v8}, Lbql;->a([Ldyt;)Lbql;

    .line 205
    .line 206
    .line 207
    move-result-object v8

    .line 208
    iput-object v8, v7, Lnqj;->b:Ljava/lang/Object;

    .line 209
    .line 210
    new-array v8, v4, [Ldyt;

    .line 211
    .line 212
    sget-object v4, Leqt;->b:Ldyt;

    .line 213
    .line 214
    aput-object v4, v8, v10

    .line 215
    .line 216
    invoke-static {v8}, Lbrf;->a([Ldyt;)Lbrf;

    .line 217
    .line 218
    .line 219
    move-result-object v4

    .line 220
    invoke-virtual {v7, v4}, Lnqj;->s(Lbrf;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v7}, Lnqj;->q()Lbrg;

    .line 224
    .line 225
    .line 226
    move-result-object v4

    .line 227
    new-instance v7, Lnqj;

    .line 228
    .line 229
    invoke-direct {v7}, Lnqj;-><init>()V

    .line 230
    .line 231
    .line 232
    iget-object v8, v0, Lbue;->a:Lnco;

    .line 233
    .line 234
    invoke-interface {v8}, Lnco;->a()Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v8

    .line 238
    check-cast v8, Lbpq;

    .line 239
    .line 240
    iget-object v11, v3, Losh;->c:Ljava/lang/Object;

    .line 241
    .line 242
    new-instance v12, Lequ;

    .line 243
    .line 244
    check-cast v11, Llhz;

    .line 245
    .line 246
    invoke-direct {v12, v8, v11}, Lequ;-><init>(Lbpq;Llhz;)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {v7, v12}, Lnqj;->r(Lbre;)V

    .line 250
    .line 251
    .line 252
    const/4 v8, 0x2

    .line 253
    new-array v8, v8, [Ldyt;

    .line 254
    .line 255
    sget-object v11, Leqt;->b:Ldyt;

    .line 256
    .line 257
    aput-object v11, v8, v10

    .line 258
    .line 259
    sget-object v11, Leqp;->a:Ldyt;

    .line 260
    .line 261
    const/4 v9, 0x1

    .line 262
    aput-object v11, v8, v9

    .line 263
    .line 264
    invoke-static {v8}, Lbql;->a([Ldyt;)Lbql;

    .line 265
    .line 266
    .line 267
    move-result-object v8

    .line 268
    iput-object v8, v7, Lnqj;->b:Ljava/lang/Object;

    .line 269
    .line 270
    new-array v8, v9, [Ldyt;

    .line 271
    .line 272
    sget-object v11, Lequ;->a:Ldyt;

    .line 273
    .line 274
    aput-object v11, v8, v10

    .line 275
    .line 276
    invoke-static {v8}, Lbrf;->a([Ldyt;)Lbrf;

    .line 277
    .line 278
    .line 279
    move-result-object v8

    .line 280
    invoke-virtual {v7, v8}, Lnqj;->s(Lbrf;)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {v7}, Lnqj;->q()Lbrg;

    .line 284
    .line 285
    .line 286
    move-result-object v7

    .line 287
    new-instance v8, Lnqj;

    .line 288
    .line 289
    invoke-direct {v8}, Lnqj;-><init>()V

    .line 290
    .line 291
    .line 292
    iget-object v3, v3, Losh;->c:Ljava/lang/Object;

    .line 293
    .line 294
    new-instance v11, Lbud;

    .line 295
    .line 296
    invoke-direct {v11, v3}, Lbud;-><init>(Ljava/util/Set;)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v8, v11}, Lnqj;->r(Lbre;)V

    .line 300
    .line 301
    .line 302
    const/4 v3, 0x1

    .line 303
    new-array v9, v3, [Ldyt;

    .line 304
    .line 305
    sget-object v11, Lequ;->a:Ldyt;

    .line 306
    .line 307
    aput-object v11, v9, v10

    .line 308
    .line 309
    invoke-static {v9}, Lbql;->a([Ldyt;)Lbql;

    .line 310
    .line 311
    .line 312
    move-result-object v9

    .line 313
    iput-object v9, v8, Lnqj;->b:Ljava/lang/Object;

    .line 314
    .line 315
    new-array v11, v3, [Ldyt;

    .line 316
    .line 317
    sget-object v3, Lebh;->a:Ldyt;

    .line 318
    .line 319
    aput-object v3, v11, v10

    .line 320
    .line 321
    invoke-static {v11}, Lbrf;->a([Ldyt;)Lbrf;

    .line 322
    .line 323
    .line 324
    move-result-object v3

    .line 325
    invoke-virtual {v8, v3}, Lnqj;->s(Lbrf;)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v8}, Lnqj;->q()Lbrg;

    .line 329
    .line 330
    .line 331
    move-result-object v3

    .line 332
    invoke-static {v5, v6, v4, v7, v3}, Llgq;->q(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Llgq;

    .line 333
    .line 334
    .line 335
    move-result-object v3

    .line 336
    new-instance v4, Lnqj;

    .line 337
    .line 338
    invoke-direct {v4}, Lnqj;-><init>()V

    .line 339
    .line 340
    .line 341
    iget-object v2, v2, Lbvx;->d:Ljava/util/regex/Pattern;

    .line 342
    .line 343
    new-instance v5, Leqs;

    .line 344
    .line 345
    invoke-direct {v5, v2}, Leqs;-><init>(Ljava/util/regex/Pattern;)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {v4, v5}, Lnqj;->r(Lbre;)V

    .line 349
    .line 350
    .line 351
    const/4 v2, 0x1

    .line 352
    new-array v5, v2, [Ldyt;

    .line 353
    .line 354
    sget-object v6, Leqp;->a:Ldyt;

    .line 355
    .line 356
    aput-object v6, v5, v10

    .line 357
    .line 358
    invoke-static {v5}, Lbql;->a([Ldyt;)Lbql;

    .line 359
    .line 360
    .line 361
    move-result-object v5

    .line 362
    iput-object v5, v4, Lnqj;->b:Ljava/lang/Object;

    .line 363
    .line 364
    new-array v2, v2, [Ldyt;

    .line 365
    .line 366
    sget-object v5, Leqk;->a:Ldyt;

    .line 367
    .line 368
    aput-object v5, v2, v10

    .line 369
    .line 370
    invoke-static {v2}, Lbrf;->a([Ldyt;)Lbrf;

    .line 371
    .line 372
    .line 373
    move-result-object v2

    .line 374
    invoke-virtual {v4, v2}, Lnqj;->s(Lbrf;)V

    .line 375
    .line 376
    .line 377
    invoke-virtual {v4}, Lnqj;->q()Lbrg;

    .line 378
    .line 379
    .line 380
    move-result-object v2

    .line 381
    invoke-static {v2}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 382
    .line 383
    .line 384
    move-result-object v2

    .line 385
    new-instance v4, Llgl;

    .line 386
    .line 387
    invoke-direct {v4}, Llgl;-><init>()V

    .line 388
    .line 389
    .line 390
    invoke-virtual {v4, v3}, Llgl;->i(Ljava/lang/Iterable;)V

    .line 391
    .line 392
    .line 393
    invoke-virtual {v4, v2}, Llgl;->i(Ljava/lang/Iterable;)V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v4}, Llgl;->g()Llgq;

    .line 397
    .line 398
    .line 399
    move-result-object v3

    .line 400
    iget-object v0, v0, Lbue;->b:Ledg;

    .line 401
    .line 402
    invoke-interface {v0}, Ledg;->b()Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    check-cast v0, Lbvx;

    .line 407
    .line 408
    iget-object v0, v0, Lbvx;->e:Losh;

    .line 409
    .line 410
    new-instance v2, Llhx;

    .line 411
    .line 412
    invoke-direct {v2}, Llhx;-><init>()V

    .line 413
    .line 414
    .line 415
    iget-object v4, v0, Losh;->a:Ljava/lang/Object;

    .line 416
    .line 417
    invoke-static {v4}, Ldor;->g(Ljava/util/Collection;)Ljava/util/Set;

    .line 418
    .line 419
    .line 420
    move-result-object v4

    .line 421
    invoke-virtual {v2, v4}, Llhx;->i(Ljava/lang/Iterable;)V

    .line 422
    .line 423
    .line 424
    iget-object v0, v0, Losh;->b:Ljava/lang/Object;

    .line 425
    .line 426
    invoke-static {v0}, Ldor;->g(Ljava/util/Collection;)Ljava/util/Set;

    .line 427
    .line 428
    .line 429
    move-result-object v0

    .line 430
    invoke-virtual {v2, v0}, Llhx;->i(Ljava/lang/Iterable;)V

    .line 431
    .line 432
    .line 433
    invoke-virtual {v2}, Llhx;->g()Llhz;

    .line 434
    .line 435
    .line 436
    move-result-object v0

    .line 437
    invoke-static {v0}, Lecm;->a(Ljava/util/Collection;)Lecm;

    .line 438
    .line 439
    .line 440
    move-result-object v4

    .line 441
    :goto_0
    invoke-virtual {v1, v3}, Lnqj;->p(Ljava/util/List;)V

    .line 442
    .line 443
    .line 444
    invoke-virtual {v1, v4}, Lnqj;->o(Lecm;)V

    .line 445
    .line 446
    .line 447
    invoke-virtual {v1}, Lnqj;->n()Lbri;

    .line 448
    .line 449
    .line 450
    move-result-object v0

    .line 451
    return-object v0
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

.method public final b()Lbrm;
    .locals 0

    .line 1
    sget-object p0, Lbrm;->l:Lbrm;

    .line 2
    .line 3
    return-object p0
    .line 4
    .line 5
    .line 6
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
.end method
