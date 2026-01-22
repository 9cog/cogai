.class public final Lbzh;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbrk;


# static fields
.field private static final a:Llph;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfmi;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lbzh;->a:Llph;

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

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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


# virtual methods
.method public final synthetic a(Lbqq;Lbqj;Ldyt;)V
    .locals 6

    .line 1
    sget-object p0, Lbqw;->r:Lbqw;

    .line 2
    .line 3
    check-cast p2, Lbqx;

    .line 4
    .line 5
    iget-object p2, p2, Lbqx;->a:Lbqw;

    .line 6
    .line 7
    if-eq p2, p0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_1

    .line 10
    .line 11
    :cond_0
    sget-object p0, Lbzi;->a:Ldyt;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lbqq;->b(Ldyt;)Ldyw;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lbzi;

    .line 18
    .line 19
    if-eqz p0, :cond_9

    .line 20
    .line 21
    invoke-interface {p1}, Lbqq;->a()Lbrc;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-interface {p2}, Lbrc;->d()Lbqu;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-object p2, p2, Lbqu;->b:Landroid/content/ComponentName;

    .line 30
    .line 31
    invoke-static {p2}, Lboq;->c(Landroid/content/ComponentName;)Lboq;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    new-instance p3, Lndp;

    .line 36
    .line 37
    invoke-direct {p3}, Lndp;-><init>()V

    .line 38
    .line 39
    .line 40
    sget-object v0, Ljcf;->a:Ljcf;

    .line 41
    .line 42
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {p2}, Ldor;->m(Lboq;)Ljcn;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 51
    .line 52
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-nez v2, :cond_1

    .line 57
    .line 58
    invoke-virtual {v0}, Lmns;->o()V

    .line 59
    .line 60
    .line 61
    :cond_1
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 62
    .line 63
    check-cast v2, Ljcf;

    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    iput-object v1, v2, Ljcf;->c:Ljcn;

    .line 69
    .line 70
    iget v1, v2, Ljcf;->b:I

    .line 71
    .line 72
    or-int/lit8 v1, v1, 0x1

    .line 73
    .line 74
    iput v1, v2, Ljcf;->b:I

    .line 75
    .line 76
    iget-object v1, p0, Lbzi;->b:Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Lmns;->X(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 82
    .line 83
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-nez v1, :cond_2

    .line 88
    .line 89
    invoke-virtual {v0}, Lmns;->o()V

    .line 90
    .line 91
    .line 92
    :cond_2
    iget-wide v1, p0, Lbzi;->c:J

    .line 93
    .line 94
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 95
    .line 96
    move-object v4, v3

    .line 97
    check-cast v4, Ljcf;

    .line 98
    .line 99
    iget v5, v4, Ljcf;->b:I

    .line 100
    .line 101
    or-int/lit8 v5, v5, 0x4

    .line 102
    .line 103
    iput v5, v4, Ljcf;->b:I

    .line 104
    .line 105
    iput-wide v1, v4, Ljcf;->f:J

    .line 106
    .line 107
    sget-object v1, Ljce;->a:Ljce;

    .line 108
    .line 109
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-nez v2, :cond_3

    .line 114
    .line 115
    invoke-virtual {v0}, Lmns;->o()V

    .line 116
    .line 117
    .line 118
    :cond_3
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 119
    .line 120
    check-cast v2, Ljcf;

    .line 121
    .line 122
    invoke-virtual {v1}, Ljce;->a()I

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    iput v1, v2, Ljcf;->e:I

    .line 127
    .line 128
    iget v1, v2, Ljcf;->b:I

    .line 129
    .line 130
    or-int/lit8 v1, v1, 0x2

    .line 131
    .line 132
    iput v1, v2, Ljcf;->b:I

    .line 133
    .line 134
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    check-cast v0, Ljcf;

    .line 139
    .line 140
    invoke-virtual {p3, v0}, Lndp;->f(Ljcf;)V

    .line 141
    .line 142
    .line 143
    sget-object v0, Lbzm;->a:Ldyt;

    .line 144
    .line 145
    invoke-virtual {p3}, Lndp;->e()Lbzm;

    .line 146
    .line 147
    .line 148
    move-result-object p3

    .line 149
    invoke-interface {p1, v0, p3}, Lbqq;->d(Ldyt;Ldyw;)V

    .line 150
    .line 151
    .line 152
    invoke-interface {p1}, Lbqq;->a()Lbrc;

    .line 153
    .line 154
    .line 155
    move-result-object p3

    .line 156
    invoke-interface {p3}, Lbrc;->e()Lbra;

    .line 157
    .line 158
    .line 159
    move-result-object p3

    .line 160
    iget-object v0, p0, Lbzi;->b:Ljava/lang/String;

    .line 161
    .line 162
    invoke-interface {p3, v0}, Lbra;->c(Ljava/lang/String;)Lhdg;

    .line 163
    .line 164
    .line 165
    move-result-object p3

    .line 166
    if-eqz p3, :cond_6

    .line 167
    .line 168
    iget-object p3, p3, Lhdg;->b:Lbrb;

    .line 169
    .line 170
    invoke-virtual {p3}, Lbrb;->D()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object p3

    .line 174
    invoke-static {p3}, Lhgz;->ay(Ljava/lang/String;)Z

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    if-nez v0, :cond_7

    .line 179
    .line 180
    sget-object v0, Lbzm;->b:Ldyt;

    .line 181
    .line 182
    new-instance v1, Lndp;

    .line 183
    .line 184
    invoke-direct {v1}, Lndp;-><init>()V

    .line 185
    .line 186
    .line 187
    sget-object v2, Ljcf;->a:Ljcf;

    .line 188
    .line 189
    invoke-virtual {v2}, Lmnz;->createBuilder()Lmns;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    invoke-static {p2, p3}, Ldor;->n(Lboq;Ljava/lang/String;)Ljcn;

    .line 194
    .line 195
    .line 196
    move-result-object p2

    .line 197
    iget-object p3, v2, Lmns;->b:Lmnz;

    .line 198
    .line 199
    invoke-virtual {p3}, Lmnz;->isMutable()Z

    .line 200
    .line 201
    .line 202
    move-result p3

    .line 203
    if-nez p3, :cond_4

    .line 204
    .line 205
    invoke-virtual {v2}, Lmns;->o()V

    .line 206
    .line 207
    .line 208
    :cond_4
    iget-object p3, v2, Lmns;->b:Lmnz;

    .line 209
    .line 210
    check-cast p3, Ljcf;

    .line 211
    .line 212
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 213
    .line 214
    .line 215
    iput-object p2, p3, Ljcf;->c:Ljcn;

    .line 216
    .line 217
    iget p2, p3, Ljcf;->b:I

    .line 218
    .line 219
    or-int/lit8 p2, p2, 0x1

    .line 220
    .line 221
    iput p2, p3, Ljcf;->b:I

    .line 222
    .line 223
    iget-object p2, p0, Lbzi;->b:Ljava/lang/String;

    .line 224
    .line 225
    invoke-virtual {v2, p2}, Lmns;->X(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    sget-object p2, Ljce;->b:Ljce;

    .line 229
    .line 230
    iget-object p3, v2, Lmns;->b:Lmnz;

    .line 231
    .line 232
    invoke-virtual {p3}, Lmnz;->isMutable()Z

    .line 233
    .line 234
    .line 235
    move-result p3

    .line 236
    if-nez p3, :cond_5

    .line 237
    .line 238
    invoke-virtual {v2}, Lmns;->o()V

    .line 239
    .line 240
    .line 241
    :cond_5
    iget-object p3, v2, Lmns;->b:Lmnz;

    .line 242
    .line 243
    check-cast p3, Ljcf;

    .line 244
    .line 245
    invoke-virtual {p2}, Ljce;->a()I

    .line 246
    .line 247
    .line 248
    move-result p2

    .line 249
    iput p2, p3, Ljcf;->e:I

    .line 250
    .line 251
    iget p2, p3, Ljcf;->b:I

    .line 252
    .line 253
    or-int/lit8 p2, p2, 0x2

    .line 254
    .line 255
    iput p2, p3, Ljcf;->b:I

    .line 256
    .line 257
    invoke-virtual {v2}, Lmns;->j()Lmnz;

    .line 258
    .line 259
    .line 260
    move-result-object p2

    .line 261
    check-cast p2, Ljcf;

    .line 262
    .line 263
    invoke-virtual {v1, p2}, Lndp;->f(Ljcf;)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v1}, Lndp;->e()Lbzm;

    .line 267
    .line 268
    .line 269
    move-result-object p2

    .line 270
    invoke-interface {p1, v0, p2}, Lbqq;->d(Ldyt;Ldyw;)V

    .line 271
    .line 272
    .line 273
    goto :goto_0

    .line 274
    :cond_6
    sget-object p2, Lbzh;->a:Llph;

    .line 275
    .line 276
    invoke-virtual {p2}, Llpf;->l()Lloq;

    .line 277
    .line 278
    .line 279
    move-result-object p2

    .line 280
    const-string p3, "annotate"

    .line 281
    .line 282
    const/16 v0, 0x4b

    .line 283
    .line 284
    const-string v1, "com/google/android/apps/miphone/aiai/autofill/screencontext/visualcortex/AFContextRequestAnnotator"

    .line 285
    .line 286
    const-string v2, "AFContextRequestAnnotator.java"

    .line 287
    .line 288
    invoke-interface {p2, v1, p3, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 289
    .line 290
    .line 291
    move-result-object p2

    .line 292
    check-cast p2, Llpe;

    .line 293
    .line 294
    iget-object p3, p0, Lbzi;->b:Ljava/lang/String;

    .line 295
    .line 296
    const-string v0, "AFContextRequestAnnotator - can\'t find the visual node for autofillId: %s"

    .line 297
    .line 298
    invoke-interface {p2, v0, p3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 299
    .line 300
    .line 301
    :cond_7
    :goto_0
    invoke-interface {p1}, Lbqq;->a()Lbrc;

    .line 302
    .line 303
    .line 304
    move-result-object p2

    .line 305
    sget-object p3, Lbzk;->a:Ldyt;

    .line 306
    .line 307
    invoke-interface {p1, p2, p3}, Lbqq;->c(Lbrc;Ldyt;)Ldyw;

    .line 308
    .line 309
    .line 310
    move-result-object p2

    .line 311
    check-cast p2, Lbzk;

    .line 312
    .line 313
    if-nez p2, :cond_8

    .line 314
    .line 315
    new-instance p2, Lbzk;

    .line 316
    .line 317
    invoke-direct {p2}, Lbzk;-><init>()V

    .line 318
    .line 319
    .line 320
    :cond_8
    iget-object p0, p0, Lbzi;->b:Ljava/lang/String;

    .line 321
    .line 322
    iget-object p3, p2, Lbzk;->b:Ljava/util/Set;

    .line 323
    .line 324
    invoke-interface {p3, p0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    sget-object p0, Lbzk;->a:Ldyt;

    .line 328
    .line 329
    invoke-interface {p1, p0, p2}, Lbqq;->e(Ldyt;Ldyw;)V

    .line 330
    .line 331
    .line 332
    :cond_9
    :goto_1
    return-void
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
