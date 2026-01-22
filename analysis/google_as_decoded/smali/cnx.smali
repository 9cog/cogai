.class public final synthetic Lcnx;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcoa;Lcns;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcnx;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcnx;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcnx;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcoa;Lmns;I)V
    .locals 0

    .line 2
    iput p3, p0, Lcnx;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcnx;->a:Ljava/lang/Object;

    iput-object p2, p0, Lcnx;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget v0, p0, Lcnx;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_10

    .line 4
    .line 5
    iget-object v0, p0, Lcnx;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lcoa;

    .line 8
    .line 9
    iget-object v1, v0, Lcoa;->c:Lcpc;

    .line 10
    .line 11
    invoke-interface {v1}, Lcpc;->y()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    sget-object p0, Lcoa;->a:Llph;

    .line 18
    .line 19
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Llpe;

    .line 24
    .line 25
    const-string v0, "logCaptionsSessionEnded"

    .line 26
    .line 27
    const/16 v1, 0x93

    .line 28
    .line 29
    const-string v2, "com/google/android/apps/miphone/aiai/captions/logging/impl/ClearcutCaptionsEventLogger"

    .line 30
    .line 31
    const-string v3, "ClearcutCaptionsEventLogger.java"

    .line 32
    .line 33
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Llpe;

    .line 38
    .line 39
    const-string v0, "logCaptionsSessionEnded(): threshold reached, will not log."

    .line 40
    .line 41
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_0
    iget-object p0, p0, Lcnx;->a:Ljava/lang/Object;

    .line 46
    .line 47
    iget-object v1, v0, Lcoa;->c:Lcpc;

    .line 48
    .line 49
    invoke-interface {v1}, Lcpc;->l()V

    .line 50
    .line 51
    .line 52
    const/16 v1, 0xa

    .line 53
    .line 54
    invoke-static {v1}, Lcoa;->F(I)Lmns;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    check-cast p0, Lcns;

    .line 59
    .line 60
    iget-wide v2, p0, Lcns;->a:J

    .line 61
    .line 62
    invoke-static {v2, v3}, Ldor;->w(J)I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 67
    .line 68
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-nez v3, :cond_1

    .line 73
    .line 74
    invoke-virtual {v1}, Lmns;->o()V

    .line 75
    .line 76
    .line 77
    :cond_1
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 78
    .line 79
    check-cast v3, Lfmr;

    .line 80
    .line 81
    sget-object v4, Lfmr;->a:Lfmr;

    .line 82
    .line 83
    add-int/lit8 v2, v2, -0x1

    .line 84
    .line 85
    iput v2, v3, Lfmr;->e:I

    .line 86
    .line 87
    iget v2, v3, Lfmr;->b:I

    .line 88
    .line 89
    or-int/lit8 v2, v2, 0x4

    .line 90
    .line 91
    iput v2, v3, Lfmr;->b:I

    .line 92
    .line 93
    iget v2, p0, Lcns;->b:I

    .line 94
    .line 95
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 96
    .line 97
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    if-nez v3, :cond_2

    .line 102
    .line 103
    invoke-virtual {v1}, Lmns;->o()V

    .line 104
    .line 105
    .line 106
    :cond_2
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 107
    .line 108
    move-object v4, v3

    .line 109
    check-cast v4, Lfmr;

    .line 110
    .line 111
    iget v5, v4, Lfmr;->b:I

    .line 112
    .line 113
    or-int/lit8 v5, v5, 0x10

    .line 114
    .line 115
    iput v5, v4, Lfmr;->b:I

    .line 116
    .line 117
    iput v2, v4, Lfmr;->g:I

    .line 118
    .line 119
    iget v2, p0, Lcns;->c:I

    .line 120
    .line 121
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 122
    .line 123
    .line 124
    move-result v3

    .line 125
    if-nez v3, :cond_3

    .line 126
    .line 127
    invoke-virtual {v1}, Lmns;->o()V

    .line 128
    .line 129
    .line 130
    :cond_3
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 131
    .line 132
    move-object v4, v3

    .line 133
    check-cast v4, Lfmr;

    .line 134
    .line 135
    iget v5, v4, Lfmr;->b:I

    .line 136
    .line 137
    or-int/lit16 v5, v5, 0x80

    .line 138
    .line 139
    iput v5, v4, Lfmr;->b:I

    .line 140
    .line 141
    iput v2, v4, Lfmr;->j:I

    .line 142
    .line 143
    iget v2, p0, Lcns;->e:I

    .line 144
    .line 145
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    if-nez v3, :cond_4

    .line 150
    .line 151
    invoke-virtual {v1}, Lmns;->o()V

    .line 152
    .line 153
    .line 154
    :cond_4
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 155
    .line 156
    check-cast v3, Lfmr;

    .line 157
    .line 158
    iget v4, v3, Lfmr;->b:I

    .line 159
    .line 160
    or-int/lit16 v4, v4, 0x100

    .line 161
    .line 162
    iput v4, v3, Lfmr;->b:I

    .line 163
    .line 164
    iput v2, v3, Lfmr;->k:I

    .line 165
    .line 166
    iget v2, p0, Lcns;->G:I

    .line 167
    .line 168
    sget-object v3, Lchv;->a:Lchv;

    .line 169
    .line 170
    add-int/lit8 v3, v2, -0x1

    .line 171
    .line 172
    if-eqz v2, :cond_f

    .line 173
    .line 174
    const/4 v2, 0x3

    .line 175
    const/4 v4, 0x2

    .line 176
    const/4 v5, 0x1

    .line 177
    if-eq v3, v5, :cond_6

    .line 178
    .line 179
    if-eq v3, v4, :cond_5

    .line 180
    .line 181
    move v3, v5

    .line 182
    goto :goto_0

    .line 183
    :cond_5
    move v3, v2

    .line 184
    goto :goto_0

    .line 185
    :cond_6
    move v3, v4

    .line 186
    :goto_0
    iget-object v6, v1, Lmns;->b:Lmnz;

    .line 187
    .line 188
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 189
    .line 190
    .line 191
    move-result v6

    .line 192
    if-nez v6, :cond_7

    .line 193
    .line 194
    invoke-virtual {v1}, Lmns;->o()V

    .line 195
    .line 196
    .line 197
    :cond_7
    iget-object v6, v1, Lmns;->b:Lmnz;

    .line 198
    .line 199
    check-cast v6, Lfmr;

    .line 200
    .line 201
    add-int/lit8 v3, v3, -0x1

    .line 202
    .line 203
    iput v3, v6, Lfmr;->i:I

    .line 204
    .line 205
    iget v3, v6, Lfmr;->b:I

    .line 206
    .line 207
    or-int/lit8 v3, v3, 0x40

    .line 208
    .line 209
    iput v3, v6, Lfmr;->b:I

    .line 210
    .line 211
    iget-object v3, p0, Lcns;->f:Lchv;

    .line 212
    .line 213
    invoke-virtual {v3}, Lchv;->ordinal()I

    .line 214
    .line 215
    .line 216
    move-result v3

    .line 217
    if-eqz v3, :cond_9

    .line 218
    .line 219
    if-eq v3, v5, :cond_8

    .line 220
    .line 221
    if-eq v3, v4, :cond_a

    .line 222
    .line 223
    goto :goto_1

    .line 224
    :cond_8
    move v2, v4

    .line 225
    goto :goto_2

    .line 226
    :cond_9
    :goto_1
    move v2, v5

    .line 227
    :cond_a
    :goto_2
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 228
    .line 229
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 230
    .line 231
    .line 232
    move-result v3

    .line 233
    if-nez v3, :cond_b

    .line 234
    .line 235
    invoke-virtual {v1}, Lmns;->o()V

    .line 236
    .line 237
    .line 238
    :cond_b
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 239
    .line 240
    check-cast v3, Lfmr;

    .line 241
    .line 242
    add-int/lit8 v2, v2, -0x1

    .line 243
    .line 244
    iput v2, v3, Lfmr;->l:I

    .line 245
    .line 246
    iget v2, v3, Lfmr;->b:I

    .line 247
    .line 248
    or-int/lit16 v2, v2, 0x200

    .line 249
    .line 250
    iput v2, v3, Lfmr;->b:I

    .line 251
    .line 252
    iget-object v2, v0, Lcoa;->f:Legq;

    .line 253
    .line 254
    iget-wide v3, p0, Lcns;->g:J

    .line 255
    .line 256
    invoke-static {v2, v3, v4}, Lcnw;->a(Legq;J)J

    .line 257
    .line 258
    .line 259
    move-result-wide v2

    .line 260
    iget-object v4, v1, Lmns;->b:Lmnz;

    .line 261
    .line 262
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 263
    .line 264
    .line 265
    move-result v4

    .line 266
    if-nez v4, :cond_c

    .line 267
    .line 268
    invoke-virtual {v1}, Lmns;->o()V

    .line 269
    .line 270
    .line 271
    :cond_c
    iget-object v4, v1, Lmns;->b:Lmnz;

    .line 272
    .line 273
    check-cast v4, Lfmr;

    .line 274
    .line 275
    iget v5, v4, Lfmr;->b:I

    .line 276
    .line 277
    or-int/lit16 v5, v5, 0x400

    .line 278
    .line 279
    iput v5, v4, Lfmr;->b:I

    .line 280
    .line 281
    iput-wide v2, v4, Lfmr;->m:J

    .line 282
    .line 283
    iget-object v2, p0, Lcns;->d:Lj$/util/Optional;

    .line 284
    .line 285
    invoke-virtual {v2}, Lj$/util/Optional;->isPresent()Z

    .line 286
    .line 287
    .line 288
    move-result v2

    .line 289
    if-eqz v2, :cond_e

    .line 290
    .line 291
    iget-object v2, v0, Lcoa;->g:Lfqf;

    .line 292
    .line 293
    iget-object p0, p0, Lcns;->d:Lj$/util/Optional;

    .line 294
    .line 295
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object p0

    .line 299
    check-cast p0, Ljava/lang/String;

    .line 300
    .line 301
    invoke-static {v2, p0}, Lcnw;->c(Lfqf;Ljava/lang/String;)Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object p0

    .line 305
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 306
    .line 307
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 308
    .line 309
    .line 310
    move-result v2

    .line 311
    if-nez v2, :cond_d

    .line 312
    .line 313
    invoke-virtual {v1}, Lmns;->o()V

    .line 314
    .line 315
    .line 316
    :cond_d
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 317
    .line 318
    check-cast v2, Lfmr;

    .line 319
    .line 320
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 321
    .line 322
    .line 323
    iget v3, v2, Lfmr;->b:I

    .line 324
    .line 325
    or-int/lit8 v3, v3, 0x8

    .line 326
    .line 327
    iput v3, v2, Lfmr;->b:I

    .line 328
    .line 329
    iput-object p0, v2, Lfmr;->f:Ljava/lang/String;

    .line 330
    .line 331
    :cond_e
    invoke-virtual {v0, v1}, Lcoa;->E(Lmns;)V

    .line 332
    .line 333
    .line 334
    return-void

    .line 335
    :cond_f
    const/4 p0, 0x0

    .line 336
    throw p0

    .line 337
    :cond_10
    iget-object v0, p0, Lcnx;->a:Ljava/lang/Object;

    .line 338
    .line 339
    check-cast v0, Lcoa;

    .line 340
    .line 341
    iget-object v0, v0, Lcoa;->b:Lnco;

    .line 342
    .line 343
    invoke-interface {v0}, Lnco;->a()Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v0

    .line 347
    check-cast v0, Ldor;

    .line 348
    .line 349
    sget-object v0, Lfmz;->a:Lfmz;

    .line 350
    .line 351
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    iget-object p0, p0, Lcnx;->b:Ljava/lang/Object;

    .line 356
    .line 357
    check-cast p0, Lmns;

    .line 358
    .line 359
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 360
    .line 361
    .line 362
    move-result-object p0

    .line 363
    check-cast p0, Lfmr;

    .line 364
    .line 365
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 366
    .line 367
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 368
    .line 369
    .line 370
    move-result v1

    .line 371
    if-nez v1, :cond_11

    .line 372
    .line 373
    invoke-virtual {v0}, Lmns;->o()V

    .line 374
    .line 375
    .line 376
    :cond_11
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 377
    .line 378
    check-cast v1, Lfmz;

    .line 379
    .line 380
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 381
    .line 382
    .line 383
    iput-object p0, v1, Lfmz;->d:Ljava/lang/Object;

    .line 384
    .line 385
    const/16 p0, 0xf

    .line 386
    .line 387
    iput p0, v1, Lfmz;->c:I

    .line 388
    .line 389
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 390
    .line 391
    .line 392
    move-result-object p0

    .line 393
    check-cast p0, Lfmz;

    .line 394
    .line 395
    return-void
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
