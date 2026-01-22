.class public final Lbud;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbrk;


# static fields
.field private static final a:Llph;


# instance fields
.field private final b:Llhz;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfmi;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lbud;->a:Llph;

    .line 4
    .line 5
    return-void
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

.method public constructor <init>(Ljava/util/Set;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Llhz;->G(Ljava/util/Collection;)Llhz;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lbud;->b:Llhz;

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


# virtual methods
.method public final synthetic a(Lbqq;Lbqj;Ldyt;)V
    .locals 9

    .line 1
    sget-object p2, Lequ;->a:Ldyt;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Lbqq;->b(Ldyt;)Ldyw;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    check-cast p2, Leqm;

    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    sget-object p0, Lbud;->a:Llph;

    .line 12
    .line 13
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Llpe;

    .line 18
    .line 19
    const-string p1, "annotate"

    .line 20
    .line 21
    const/16 p2, 0x3b

    .line 22
    .line 23
    const-string p3, "com/google/android/apps/miphone/aiai/autofill/annotators/AutofillEntityConsumer"

    .line 24
    .line 25
    const-string v0, "AutofillEntityConsumer.java"

    .line 26
    .line 27
    invoke-interface {p0, p3, p1, p2, v0}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Llpe;

    .line 32
    .line 33
    const-string p1, "No annotation found."

    .line 34
    .line 35
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    invoke-interface {p1}, Lbqq;->a()Lbrc;

    .line 40
    .line 41
    .line 42
    move-result-object p3

    .line 43
    invoke-interface {p3}, Lbrc;->d()Lbqu;

    .line 44
    .line 45
    .line 46
    move-result-object p3

    .line 47
    iget-object p3, p3, Lbqu;->b:Landroid/content/ComponentName;

    .line 48
    .line 49
    invoke-static {p3}, Lboq;->c(Landroid/content/ComponentName;)Lboq;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    sget v0, Llgq;->d:I

    .line 54
    .line 55
    new-instance v0, Llgl;

    .line 56
    .line 57
    invoke-direct {v0}, Llgl;-><init>()V

    .line 58
    .line 59
    .line 60
    iget-object p2, p2, Leqm;->a:Ljava/util/List;

    .line 61
    .line 62
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    :cond_1
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_9

    .line 71
    .line 72
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Leql;

    .line 77
    .line 78
    iget-object v2, v1, Leql;->a:Lbpv;

    .line 79
    .line 80
    iget-object v2, v2, Lbpv;->c:Llgq;

    .line 81
    .line 82
    invoke-virtual {v2}, Llgq;->isEmpty()Z

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    if-nez v2, :cond_1

    .line 87
    .line 88
    iget-object v2, v1, Leql;->a:Lbpv;

    .line 89
    .line 90
    iget-object v2, v2, Lbpv;->c:Llgq;

    .line 91
    .line 92
    const/4 v3, 0x0

    .line 93
    invoke-virtual {v2, v3}, Llgq;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    check-cast v2, Lbpg;

    .line 98
    .line 99
    iget-object v3, v2, Lbpg;->a:Ljava/lang/String;

    .line 100
    .line 101
    const-string v4, "entity"

    .line 102
    .line 103
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    if-eqz v3, :cond_2

    .line 108
    .line 109
    iget-object v3, v2, Lbpg;->d:Llhz;

    .line 110
    .line 111
    invoke-static {v3, v4}, Lhgz;->u(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    check-cast v3, Ljava/lang/String;

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_2
    iget-object v3, v2, Lbpg;->a:Ljava/lang/String;

    .line 119
    .line 120
    :goto_1
    iget-object v4, p0, Lbud;->b:Llhz;

    .line 121
    .line 122
    invoke-virtual {v4, v3}, Llhz;->contains(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    if-eqz v4, :cond_1

    .line 127
    .line 128
    iget-object v4, v1, Leql;->c:Liir;

    .line 129
    .line 130
    iget-object v4, v4, Liir;->c:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast v4, Ljava/lang/String;

    .line 133
    .line 134
    invoke-static {p3, v4}, Lboq;->e(Lboq;Ljava/lang/String;)Lboq;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    sget-object v5, Ljbw;->a:Ljbw;

    .line 139
    .line 140
    invoke-virtual {v5}, Lmnz;->createBuilder()Lmns;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    invoke-static {v4}, Ldor;->m(Lboq;)Ljcn;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    iget-object v6, v5, Lmns;->b:Lmnz;

    .line 149
    .line 150
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 151
    .line 152
    .line 153
    move-result v6

    .line 154
    if-nez v6, :cond_3

    .line 155
    .line 156
    invoke-virtual {v5}, Lmns;->o()V

    .line 157
    .line 158
    .line 159
    :cond_3
    iget-object v6, v5, Lmns;->b:Lmnz;

    .line 160
    .line 161
    move-object v7, v6

    .line 162
    check-cast v7, Ljbw;

    .line 163
    .line 164
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 165
    .line 166
    .line 167
    iput-object v4, v7, Ljbw;->c:Ljcn;

    .line 168
    .line 169
    iget v4, v7, Ljbw;->b:I

    .line 170
    .line 171
    or-int/lit8 v4, v4, 0x1

    .line 172
    .line 173
    iput v4, v7, Ljbw;->b:I

    .line 174
    .line 175
    iget-object v4, v1, Leql;->c:Liir;

    .line 176
    .line 177
    iget-wide v7, v4, Liir;->a:J

    .line 178
    .line 179
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 180
    .line 181
    .line 182
    move-result v4

    .line 183
    if-nez v4, :cond_4

    .line 184
    .line 185
    invoke-virtual {v5}, Lmns;->o()V

    .line 186
    .line 187
    .line 188
    :cond_4
    iget-object v4, v5, Lmns;->b:Lmnz;

    .line 189
    .line 190
    check-cast v4, Ljbw;

    .line 191
    .line 192
    iget v6, v4, Ljbw;->b:I

    .line 193
    .line 194
    or-int/lit8 v6, v6, 0x2

    .line 195
    .line 196
    iput v6, v4, Ljbw;->b:I

    .line 197
    .line 198
    iput-wide v7, v4, Ljbw;->d:J

    .line 199
    .line 200
    iget-object v4, v1, Leql;->b:Ljava/lang/String;

    .line 201
    .line 202
    iget-object v1, v1, Leql;->a:Lbpv;

    .line 203
    .line 204
    iget v6, v1, Lbpv;->a:I

    .line 205
    .line 206
    iget v1, v1, Lbpv;->b:I

    .line 207
    .line 208
    invoke-virtual {v4, v6, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    iget-object v4, v5, Lmns;->b:Lmnz;

    .line 213
    .line 214
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 215
    .line 216
    .line 217
    move-result v4

    .line 218
    if-nez v4, :cond_5

    .line 219
    .line 220
    invoke-virtual {v5}, Lmns;->o()V

    .line 221
    .line 222
    .line 223
    :cond_5
    iget-object v4, v5, Lmns;->b:Lmnz;

    .line 224
    .line 225
    move-object v6, v4

    .line 226
    check-cast v6, Ljbw;

    .line 227
    .line 228
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 229
    .line 230
    .line 231
    iget v7, v6, Ljbw;->b:I

    .line 232
    .line 233
    or-int/lit8 v7, v7, 0x4

    .line 234
    .line 235
    iput v7, v6, Ljbw;->b:I

    .line 236
    .line 237
    iput-object v1, v6, Ljbw;->e:Ljava/lang/String;

    .line 238
    .line 239
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 240
    .line 241
    .line 242
    move-result v1

    .line 243
    if-nez v1, :cond_6

    .line 244
    .line 245
    invoke-virtual {v5}, Lmns;->o()V

    .line 246
    .line 247
    .line 248
    :cond_6
    iget-object v1, v5, Lmns;->b:Lmnz;

    .line 249
    .line 250
    check-cast v1, Ljbw;

    .line 251
    .line 252
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 253
    .line 254
    .line 255
    iget v4, v1, Ljbw;->b:I

    .line 256
    .line 257
    or-int/lit8 v4, v4, 0x8

    .line 258
    .line 259
    iput v4, v1, Ljbw;->b:I

    .line 260
    .line 261
    iput-object v3, v1, Ljbw;->f:Ljava/lang/String;

    .line 262
    .line 263
    iget-object v1, v2, Lbpg;->e:Lj$/util/Optional;

    .line 264
    .line 265
    invoke-virtual {v1}, Lj$/util/Optional;->isPresent()Z

    .line 266
    .line 267
    .line 268
    move-result v1

    .line 269
    if-eqz v1, :cond_8

    .line 270
    .line 271
    iget-object v1, v2, Lbpg;->e:Lj$/util/Optional;

    .line 272
    .line 273
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    check-cast v1, Ljava/lang/String;

    .line 278
    .line 279
    iget-object v2, v5, Lmns;->b:Lmnz;

    .line 280
    .line 281
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 282
    .line 283
    .line 284
    move-result v2

    .line 285
    if-nez v2, :cond_7

    .line 286
    .line 287
    invoke-virtual {v5}, Lmns;->o()V

    .line 288
    .line 289
    .line 290
    :cond_7
    iget-object v2, v5, Lmns;->b:Lmnz;

    .line 291
    .line 292
    check-cast v2, Ljbw;

    .line 293
    .line 294
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 295
    .line 296
    .line 297
    iget v3, v2, Ljbw;->b:I

    .line 298
    .line 299
    or-int/lit8 v3, v3, 0x10

    .line 300
    .line 301
    iput v3, v2, Ljbw;->b:I

    .line 302
    .line 303
    iput-object v1, v2, Ljbw;->g:Ljava/lang/String;

    .line 304
    .line 305
    :cond_8
    invoke-virtual {v5}, Lmns;->j()Lmnz;

    .line 306
    .line 307
    .line 308
    move-result-object v1

    .line 309
    check-cast v1, Ljbw;

    .line 310
    .line 311
    invoke-virtual {v0, v1}, Llgl;->h(Ljava/lang/Object;)V

    .line 312
    .line 313
    .line 314
    goto/16 :goto_0

    .line 315
    .line 316
    :cond_9
    invoke-virtual {v0}, Llgl;->g()Llgq;

    .line 317
    .line 318
    .line 319
    move-result-object p0

    .line 320
    new-instance p2, Lebh;

    .line 321
    .line 322
    invoke-direct {p2, p0}, Lebh;-><init>(Llgq;)V

    .line 323
    .line 324
    .line 325
    sget-object p0, Lebh;->a:Ldyt;

    .line 326
    .line 327
    invoke-interface {p1, p0, p2}, Lbqq;->d(Ldyt;Ldyw;)V

    .line 328
    .line 329
    .line 330
    return-void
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
.end method

.method public final b()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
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
