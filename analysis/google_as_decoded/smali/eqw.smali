.class public final Leqw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbrk;


# instance fields
.field private final a:Lera;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lera;

    .line 5
    .line 6
    invoke-direct {v0}, Lera;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Leqw;->a:Lera;

    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method private static c(Lbqw;)Z
    .locals 1

    .line 1
    sget-object v0, Lbqw;->b:Lbqw;

    .line 2
    .line 3
    if-eq p0, v0, :cond_1

    .line 4
    .line 5
    sget-object v0, Lbqw;->d:Lbqw;

    .line 6
    .line 7
    if-eq p0, v0, :cond_1

    .line 8
    .line 9
    sget-object v0, Lbqw;->e:Lbqw;

    .line 10
    .line 11
    if-eq p0, v0, :cond_1

    .line 12
    .line 13
    sget-object v0, Lbqw;->f:Lbqw;

    .line 14
    .line 15
    if-eq p0, v0, :cond_1

    .line 16
    .line 17
    sget-object v0, Lbqw;->g:Lbqw;

    .line 18
    .line 19
    if-ne p0, v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0

    .line 24
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 25
    return p0
.end method

.method private static d(Lbqw;)Z
    .locals 1

    .line 1
    sget-object v0, Lbqw;->h:Lbqw;

    .line 2
    .line 3
    if-eq p0, v0, :cond_1

    .line 4
    .line 5
    sget-object v0, Lbqw;->i:Lbqw;

    .line 6
    .line 7
    if-eq p0, v0, :cond_1

    .line 8
    .line 9
    sget-object v0, Lbqw;->j:Lbqw;

    .line 10
    .line 11
    if-eq p0, v0, :cond_1

    .line 12
    .line 13
    sget-object v0, Lbqw;->k:Lbqw;

    .line 14
    .line 15
    if-ne p0, v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0

    .line 20
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 21
    return p0
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final synthetic a(Lbqq;Lbqj;Ldyt;)V
    .locals 11

    .line 1
    check-cast p2, Lbqx;

    .line 2
    .line 3
    iget-object p3, p2, Lbqx;->a:Lbqw;

    .line 4
    .line 5
    invoke-static {p3}, Leqw;->c(Lbqw;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {p3}, Leqw;->d(Lbqw;)Z

    .line 12
    .line 13
    .line 14
    move-result p3

    .line 15
    if-eqz p3, :cond_12

    .line 16
    .line 17
    :cond_0
    invoke-interface {p1}, Lbqq;->a()Lbrc;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    invoke-interface {p3}, Lbrc;->d()Lbqu;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object p3, p2, Lbqx;->a:Lbqw;

    .line 26
    .line 27
    iget-wide v2, p2, Lbqx;->b:J

    .line 28
    .line 29
    invoke-interface {p1}, Lbqq;->a()Lbrc;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-interface {p1}, Lbrc;->a()J

    .line 34
    .line 35
    .line 36
    move-result-wide v9

    .line 37
    invoke-static {p3}, Leqw;->c(Lbqw;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_f

    .line 42
    .line 43
    iget-object p0, p0, Leqw;->a:Lera;

    .line 44
    .line 45
    iget-object p1, v1, Lbqu;->b:Landroid/content/ComponentName;

    .line 46
    .line 47
    iget-object p2, p0, Lera;->a:Ljava/util/Map;

    .line 48
    .line 49
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    check-cast p1, Leqz;

    .line 54
    .line 55
    const/4 p2, 0x0

    .line 56
    if-nez p1, :cond_7

    .line 57
    .line 58
    new-instance p1, Leqz;

    .line 59
    .line 60
    invoke-direct {p1, v1}, Leqz;-><init>(Lbqu;)V

    .line 61
    .line 62
    .line 63
    :goto_0
    iget-object v0, p0, Lera;->a:Ljava/util/Map;

    .line 64
    .line 65
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    const/16 v2, 0x14

    .line 70
    .line 71
    if-lt v0, v2, :cond_6

    .line 72
    .line 73
    iget-object v0, p0, Lera;->a:Ljava/util/Map;

    .line 74
    .line 75
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    move-object v2, p2

    .line 84
    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    if-eqz v3, :cond_4

    .line 89
    .line 90
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    check-cast v3, Leqz;

    .line 95
    .line 96
    iget-object v4, v3, Leqz;->b:Lbqw;

    .line 97
    .line 98
    sget-object v5, Lbqw;->g:Lbqw;

    .line 99
    .line 100
    if-eq v4, v5, :cond_2

    .line 101
    .line 102
    iget-object v4, p0, Lera;->a:Ljava/util/Map;

    .line 103
    .line 104
    invoke-interface {v4}, Ljava/util/Map;->size()I

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    const/16 v5, 0x28

    .line 109
    .line 110
    if-lt v4, v5, :cond_1

    .line 111
    .line 112
    :cond_2
    if-eqz v2, :cond_3

    .line 113
    .line 114
    iget-wide v4, v3, Leqz;->e:J

    .line 115
    .line 116
    iget-wide v6, v2, Leqz;->e:J

    .line 117
    .line 118
    cmp-long v4, v4, v6

    .line 119
    .line 120
    if-gez v4, :cond_1

    .line 121
    .line 122
    :cond_3
    move-object v2, v3

    .line 123
    goto :goto_1

    .line 124
    :cond_4
    if-nez v2, :cond_5

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_5
    iget-object v0, p0, Lera;->a:Ljava/util/Map;

    .line 128
    .line 129
    iget-object v2, v2, Leqz;->a:Lbqu;

    .line 130
    .line 131
    iget-object v2, v2, Lbqu;->b:Landroid/content/ComponentName;

    .line 132
    .line 133
    invoke-interface {v0, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_6
    :goto_2
    iget-object v0, p0, Lera;->a:Ljava/util/Map;

    .line 138
    .line 139
    iget-object v2, v1, Lbqu;->b:Landroid/content/ComponentName;

    .line 140
    .line 141
    invoke-interface {v0, v2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    :cond_7
    iget-object v0, p1, Leqz;->b:Lbqw;

    .line 145
    .line 146
    if-ne v0, p3, :cond_8

    .line 147
    .line 148
    goto/16 :goto_6

    .line 149
    .line 150
    :cond_8
    invoke-virtual {p1, p3, v9, v10}, Leqz;->a(Lbqw;J)V

    .line 151
    .line 152
    .line 153
    sget-object p1, Lbqw;->d:Lbqw;

    .line 154
    .line 155
    if-ne p3, p1, :cond_b

    .line 156
    .line 157
    iput-object v1, p0, Lera;->d:Lbqu;

    .line 158
    .line 159
    new-instance p1, Lbqe;

    .line 160
    .line 161
    const/4 v2, 0x0

    .line 162
    const-wide v5, 0x7fffffffffffffffL

    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    move-object v0, p1

    .line 168
    move-wide v3, v9

    .line 169
    invoke-direct/range {v0 .. v6}, Lbqe;-><init>(Lbqu;ZJJ)V

    .line 170
    .line 171
    .line 172
    :goto_3
    iget-object p2, p0, Lera;->b:Ljava/util/ArrayList;

    .line 173
    .line 174
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 175
    .line 176
    .line 177
    move-result p2

    .line 178
    const/16 p3, 0x64

    .line 179
    .line 180
    if-lt p2, p3, :cond_9

    .line 181
    .line 182
    iget-object p2, p0, Lera;->b:Ljava/util/ArrayList;

    .line 183
    .line 184
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 185
    .line 186
    .line 187
    move-result p3

    .line 188
    add-int/lit8 p3, p3, -0x1

    .line 189
    .line 190
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    goto :goto_3

    .line 194
    :cond_9
    const/4 p2, 0x0

    .line 195
    :goto_4
    iget-object p3, p0, Lera;->b:Ljava/util/ArrayList;

    .line 196
    .line 197
    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    .line 198
    .line 199
    .line 200
    move-result p3

    .line 201
    if-ge p2, p3, :cond_a

    .line 202
    .line 203
    iget-object p3, p0, Lera;->b:Ljava/util/ArrayList;

    .line 204
    .line 205
    invoke-virtual {p3, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object p3

    .line 209
    check-cast p3, Lbqe;

    .line 210
    .line 211
    iget-wide v0, p3, Lbqe;->c:J

    .line 212
    .line 213
    iget-wide v2, p1, Lbqe;->c:J

    .line 214
    .line 215
    cmp-long p3, v0, v2

    .line 216
    .line 217
    if-lez p3, :cond_a

    .line 218
    .line 219
    add-int/lit8 p2, p2, 0x1

    .line 220
    .line 221
    goto :goto_4

    .line 222
    :cond_a
    iget-object p0, p0, Lera;->b:Ljava/util/ArrayList;

    .line 223
    .line 224
    invoke-virtual {p0, p2, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    return-void

    .line 228
    :cond_b
    sget-object p1, Lbqw;->e:Lbqw;

    .line 229
    .line 230
    if-eq p3, p1, :cond_d

    .line 231
    .line 232
    iget-object p1, p0, Lera;->d:Lbqu;

    .line 233
    .line 234
    if-ne p1, v1, :cond_c

    .line 235
    .line 236
    goto :goto_5

    .line 237
    :cond_c
    sget-object p1, Lbqw;->g:Lbqw;

    .line 238
    .line 239
    if-ne p3, p1, :cond_12

    .line 240
    .line 241
    iget-object p0, p0, Lera;->a:Ljava/util/Map;

    .line 242
    .line 243
    iget-object p1, v1, Lbqu;->b:Landroid/content/ComponentName;

    .line 244
    .line 245
    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    return-void

    .line 249
    :cond_d
    :goto_5
    iget-object p1, p0, Lera;->d:Lbqu;

    .line 250
    .line 251
    if-ne p1, v1, :cond_e

    .line 252
    .line 253
    iput-object p2, p0, Lera;->d:Lbqu;

    .line 254
    .line 255
    :cond_e
    invoke-virtual {p0, v1}, Lera;->a(Lbqu;)Lbqe;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    if-eqz p1, :cond_12

    .line 260
    .line 261
    iget-wide p2, p1, Lbqe;->d:J

    .line 262
    .line 263
    const-wide v0, 0x7fffffffffffffffL

    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    cmp-long p2, p2, v0

    .line 269
    .line 270
    if-nez p2, :cond_12

    .line 271
    .line 272
    iget-object p0, p0, Lera;->b:Ljava/util/ArrayList;

    .line 273
    .line 274
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 275
    .line 276
    .line 277
    move-result p2

    .line 278
    iget-object v5, p1, Lbqe;->a:Lbqu;

    .line 279
    .line 280
    iget-boolean v6, p1, Lbqe;->b:Z

    .line 281
    .line 282
    iget-wide v7, p1, Lbqe;->c:J

    .line 283
    .line 284
    new-instance p1, Lbqe;

    .line 285
    .line 286
    move-object v4, p1

    .line 287
    invoke-direct/range {v4 .. v10}, Lbqe;-><init>(Lbqu;ZJJ)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {p0, p2, p1}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    return-void

    .line 294
    :cond_f
    invoke-static {p3}, Leqw;->d(Lbqw;)Z

    .line 295
    .line 296
    .line 297
    move-result p1

    .line 298
    if-eqz p1, :cond_12

    .line 299
    .line 300
    iget-object p0, p0, Leqw;->a:Lera;

    .line 301
    .line 302
    const-wide/16 p1, 0x0

    .line 303
    .line 304
    cmp-long p1, v2, p1

    .line 305
    .line 306
    if-lez p1, :cond_10

    .line 307
    .line 308
    iget-wide p1, p0, Lera;->c:J

    .line 309
    .line 310
    const-wide/16 v4, 0x2

    .line 311
    .line 312
    div-long/2addr p1, v4

    .line 313
    sub-long/2addr v9, v2

    .line 314
    div-long/2addr v9, v4

    .line 315
    add-long/2addr p1, v9

    .line 316
    iput-wide p1, p0, Lera;->c:J

    .line 317
    .line 318
    :cond_10
    sget-object p1, Lbqw;->j:Lbqw;

    .line 319
    .line 320
    if-eq p3, p1, :cond_11

    .line 321
    .line 322
    sget-object p1, Lbqw;->k:Lbqw;

    .line 323
    .line 324
    if-ne p3, p1, :cond_12

    .line 325
    .line 326
    :cond_11
    invoke-virtual {p0, v1}, Lera;->a(Lbqu;)Lbqe;

    .line 327
    .line 328
    .line 329
    move-result-object p1

    .line 330
    if-eqz p1, :cond_12

    .line 331
    .line 332
    const-wide/16 p2, 0x3e8

    .line 333
    .line 334
    add-long/2addr p2, v2

    .line 335
    iget-wide v0, p1, Lbqe;->c:J

    .line 336
    .line 337
    cmp-long p2, p2, v0

    .line 338
    .line 339
    if-ltz p2, :cond_12

    .line 340
    .line 341
    const-wide/16 p2, -0x3e8

    .line 342
    .line 343
    add-long/2addr v2, p2

    .line 344
    iget-wide p2, p1, Lbqe;->d:J

    .line 345
    .line 346
    cmp-long p2, v2, p2

    .line 347
    .line 348
    if-gtz p2, :cond_12

    .line 349
    .line 350
    iget-object p0, p0, Lera;->b:Ljava/util/ArrayList;

    .line 351
    .line 352
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 353
    .line 354
    .line 355
    move-result p2

    .line 356
    iget-object v1, p1, Lbqe;->a:Lbqu;

    .line 357
    .line 358
    iget-wide v3, p1, Lbqe;->c:J

    .line 359
    .line 360
    iget-wide v5, p1, Lbqe;->d:J

    .line 361
    .line 362
    new-instance p1, Lbqe;

    .line 363
    .line 364
    const/4 v2, 0x1

    .line 365
    move-object v0, p1

    .line 366
    invoke-direct/range {v0 .. v6}, Lbqe;-><init>(Lbqu;ZJJ)V

    .line 367
    .line 368
    .line 369
    invoke-virtual {p0, p2, p1}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    :cond_12
    :goto_6
    return-void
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
.end method

.method public final synthetic b()V
    .locals 0

    .line 1
    invoke-static {p0}, Lwr;->u(Lbre;)V

    .line 2
    .line 3
    .line 4
    return-void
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
