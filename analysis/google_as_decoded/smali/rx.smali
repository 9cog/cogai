.class public final Lrx;
.super Lsc;
.source "PG"


# direct methods
.method public constructor <init>(Lri;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lsc;-><init>(Lri;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lri;->h:Lrz;

    .line 5
    .line 6
    invoke-virtual {v0}, Lrz;->d()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p1, Lri;->i:Lsa;

    .line 10
    .line 11
    invoke-virtual {v0}, Lsa;->d()V

    .line 12
    .line 13
    .line 14
    check-cast p1, Lrl;

    .line 15
    .line 16
    iget p1, p1, Lrl;->ar:I

    .line 17
    .line 18
    iput p1, p0, Lrx;->f:I

    .line 19
    .line 20
    return-void
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method private final g(Lru;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lrx;->h:Lru;

    .line 2
    .line 3
    iget-object v0, v0, Lru;->j:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    iget-object p1, p1, Lru;->k:Ljava/util/List;

    .line 9
    .line 10
    iget-object p0, p0, Lrx;->h:Lru;

    .line 11
    .line 12
    invoke-interface {p1, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void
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
.method public final b()V
    .locals 6

    .line 1
    iget-object v0, p0, Lrx;->d:Lri;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Lrl;

    .line 5
    .line 6
    iget v2, v1, Lrl;->b:I

    .line 7
    .line 8
    iget v3, v1, Lrl;->c:I

    .line 9
    .line 10
    iget v4, v1, Lrl;->a:F

    .line 11
    .line 12
    iget v1, v1, Lrl;->ar:I

    .line 13
    .line 14
    const/4 v4, -0x1

    .line 15
    const/4 v5, 0x1

    .line 16
    if-ne v1, v5, :cond_2

    .line 17
    .line 18
    if-eq v2, v4, :cond_0

    .line 19
    .line 20
    iget-object v1, p0, Lrx;->h:Lru;

    .line 21
    .line 22
    iget-object v1, v1, Lru;->k:Ljava/util/List;

    .line 23
    .line 24
    iget-object v0, v0, Lri;->U:Lri;

    .line 25
    .line 26
    iget-object v0, v0, Lri;->h:Lrz;

    .line 27
    .line 28
    iget-object v0, v0, Lrz;->h:Lru;

    .line 29
    .line 30
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lrx;->d:Lri;

    .line 34
    .line 35
    iget-object v0, v0, Lri;->U:Lri;

    .line 36
    .line 37
    iget-object v0, v0, Lri;->h:Lrz;

    .line 38
    .line 39
    iget-object v0, v0, Lrz;->h:Lru;

    .line 40
    .line 41
    iget-object v0, v0, Lru;->j:Ljava/util/List;

    .line 42
    .line 43
    iget-object v1, p0, Lrx;->h:Lru;

    .line 44
    .line 45
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lrx;->h:Lru;

    .line 49
    .line 50
    iput v2, v0, Lru;->e:I

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    if-eq v3, v4, :cond_1

    .line 54
    .line 55
    iget-object v1, p0, Lrx;->h:Lru;

    .line 56
    .line 57
    iget-object v1, v1, Lru;->k:Ljava/util/List;

    .line 58
    .line 59
    iget-object v0, v0, Lri;->U:Lri;

    .line 60
    .line 61
    iget-object v0, v0, Lri;->h:Lrz;

    .line 62
    .line 63
    iget-object v0, v0, Lrz;->i:Lru;

    .line 64
    .line 65
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lrx;->d:Lri;

    .line 69
    .line 70
    iget-object v0, v0, Lri;->U:Lri;

    .line 71
    .line 72
    iget-object v0, v0, Lri;->h:Lrz;

    .line 73
    .line 74
    iget-object v0, v0, Lrz;->i:Lru;

    .line 75
    .line 76
    iget-object v0, v0, Lru;->j:Ljava/util/List;

    .line 77
    .line 78
    iget-object v1, p0, Lrx;->h:Lru;

    .line 79
    .line 80
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Lrx;->h:Lru;

    .line 84
    .line 85
    neg-int v1, v3

    .line 86
    iput v1, v0, Lru;->e:I

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_1
    iget-object v1, p0, Lrx;->h:Lru;

    .line 90
    .line 91
    iput-boolean v5, v1, Lru;->b:Z

    .line 92
    .line 93
    iget-object v1, v1, Lru;->k:Ljava/util/List;

    .line 94
    .line 95
    iget-object v0, v0, Lri;->U:Lri;

    .line 96
    .line 97
    iget-object v0, v0, Lri;->h:Lrz;

    .line 98
    .line 99
    iget-object v0, v0, Lrz;->i:Lru;

    .line 100
    .line 101
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    iget-object v0, p0, Lrx;->d:Lri;

    .line 105
    .line 106
    iget-object v0, v0, Lri;->U:Lri;

    .line 107
    .line 108
    iget-object v0, v0, Lri;->h:Lrz;

    .line 109
    .line 110
    iget-object v0, v0, Lrz;->i:Lru;

    .line 111
    .line 112
    iget-object v0, v0, Lru;->j:Ljava/util/List;

    .line 113
    .line 114
    iget-object v1, p0, Lrx;->h:Lru;

    .line 115
    .line 116
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    :goto_0
    iget-object v0, p0, Lrx;->d:Lri;

    .line 120
    .line 121
    iget-object v0, v0, Lri;->h:Lrz;

    .line 122
    .line 123
    iget-object v0, v0, Lrz;->h:Lru;

    .line 124
    .line 125
    invoke-direct {p0, v0}, Lrx;->g(Lru;)V

    .line 126
    .line 127
    .line 128
    iget-object v0, p0, Lrx;->d:Lri;

    .line 129
    .line 130
    iget-object v0, v0, Lri;->h:Lrz;

    .line 131
    .line 132
    iget-object v0, v0, Lrz;->i:Lru;

    .line 133
    .line 134
    invoke-direct {p0, v0}, Lrx;->g(Lru;)V

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :cond_2
    if-eq v2, v4, :cond_3

    .line 139
    .line 140
    iget-object v1, p0, Lrx;->h:Lru;

    .line 141
    .line 142
    iget-object v1, v1, Lru;->k:Ljava/util/List;

    .line 143
    .line 144
    iget-object v0, v0, Lri;->U:Lri;

    .line 145
    .line 146
    iget-object v0, v0, Lri;->i:Lsa;

    .line 147
    .line 148
    iget-object v0, v0, Lsa;->h:Lru;

    .line 149
    .line 150
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    iget-object v0, p0, Lrx;->d:Lri;

    .line 154
    .line 155
    iget-object v0, v0, Lri;->U:Lri;

    .line 156
    .line 157
    iget-object v0, v0, Lri;->i:Lsa;

    .line 158
    .line 159
    iget-object v0, v0, Lsa;->h:Lru;

    .line 160
    .line 161
    iget-object v0, v0, Lru;->j:Ljava/util/List;

    .line 162
    .line 163
    iget-object v1, p0, Lrx;->h:Lru;

    .line 164
    .line 165
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    iget-object v0, p0, Lrx;->h:Lru;

    .line 169
    .line 170
    iput v2, v0, Lru;->e:I

    .line 171
    .line 172
    goto :goto_1

    .line 173
    :cond_3
    if-eq v3, v4, :cond_4

    .line 174
    .line 175
    iget-object v1, p0, Lrx;->h:Lru;

    .line 176
    .line 177
    iget-object v1, v1, Lru;->k:Ljava/util/List;

    .line 178
    .line 179
    iget-object v0, v0, Lri;->U:Lri;

    .line 180
    .line 181
    iget-object v0, v0, Lri;->i:Lsa;

    .line 182
    .line 183
    iget-object v0, v0, Lsa;->i:Lru;

    .line 184
    .line 185
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    iget-object v0, p0, Lrx;->d:Lri;

    .line 189
    .line 190
    iget-object v0, v0, Lri;->U:Lri;

    .line 191
    .line 192
    iget-object v0, v0, Lri;->i:Lsa;

    .line 193
    .line 194
    iget-object v0, v0, Lsa;->i:Lru;

    .line 195
    .line 196
    iget-object v0, v0, Lru;->j:Ljava/util/List;

    .line 197
    .line 198
    iget-object v1, p0, Lrx;->h:Lru;

    .line 199
    .line 200
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    iget-object v0, p0, Lrx;->h:Lru;

    .line 204
    .line 205
    neg-int v1, v3

    .line 206
    iput v1, v0, Lru;->e:I

    .line 207
    .line 208
    goto :goto_1

    .line 209
    :cond_4
    iget-object v1, p0, Lrx;->h:Lru;

    .line 210
    .line 211
    iput-boolean v5, v1, Lru;->b:Z

    .line 212
    .line 213
    iget-object v1, v1, Lru;->k:Ljava/util/List;

    .line 214
    .line 215
    iget-object v0, v0, Lri;->U:Lri;

    .line 216
    .line 217
    iget-object v0, v0, Lri;->i:Lsa;

    .line 218
    .line 219
    iget-object v0, v0, Lsa;->i:Lru;

    .line 220
    .line 221
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    iget-object v0, p0, Lrx;->d:Lri;

    .line 225
    .line 226
    iget-object v0, v0, Lri;->U:Lri;

    .line 227
    .line 228
    iget-object v0, v0, Lri;->i:Lsa;

    .line 229
    .line 230
    iget-object v0, v0, Lsa;->i:Lru;

    .line 231
    .line 232
    iget-object v0, v0, Lru;->j:Ljava/util/List;

    .line 233
    .line 234
    iget-object v1, p0, Lrx;->h:Lru;

    .line 235
    .line 236
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    :goto_1
    iget-object v0, p0, Lrx;->d:Lri;

    .line 240
    .line 241
    iget-object v0, v0, Lri;->i:Lsa;

    .line 242
    .line 243
    iget-object v0, v0, Lsa;->h:Lru;

    .line 244
    .line 245
    invoke-direct {p0, v0}, Lrx;->g(Lru;)V

    .line 246
    .line 247
    .line 248
    iget-object v0, p0, Lrx;->d:Lri;

    .line 249
    .line 250
    iget-object v0, v0, Lri;->i:Lsa;

    .line 251
    .line 252
    iget-object v0, v0, Lsa;->i:Lru;

    .line 253
    .line 254
    invoke-direct {p0, v0}, Lrx;->g(Lru;)V

    .line 255
    .line 256
    .line 257
    return-void
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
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

.method public final c()V
    .locals 3

    .line 1
    iget-object v0, p0, Lrx;->d:Lri;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Lrl;

    .line 5
    .line 6
    iget v1, v1, Lrl;->ar:I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-ne v1, v2, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lrx;->h:Lru;

    .line 12
    .line 13
    iget p0, p0, Lru;->f:I

    .line 14
    .line 15
    iput p0, v0, Lri;->Z:I

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object p0, p0, Lrx;->h:Lru;

    .line 19
    .line 20
    iget p0, p0, Lru;->f:I

    .line 21
    .line 22
    iput p0, v0, Lri;->aa:I

    .line 23
    .line 24
    return-void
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
.end method

.method public final d()V
    .locals 0

    .line 1
    iget-object p0, p0, Lrx;->h:Lru;

    .line 2
    .line 3
    invoke-virtual {p0}, Lru;->b()V

    .line 4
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
.end method

.method public final e()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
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

.method public final f()V
    .locals 2

    .line 1
    iget-object v0, p0, Lrx;->h:Lru;

    .line 2
    .line 3
    iget-boolean v1, v0, Lru;->c:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-boolean v1, v0, Lru;->i:Z

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    iget-object v0, v0, Lru;->k:Ljava/util/List;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lru;

    .line 20
    .line 21
    iget-object v1, p0, Lrx;->d:Lri;

    .line 22
    .line 23
    check-cast v1, Lrl;

    .line 24
    .line 25
    iget v0, v0, Lru;->f:I

    .line 26
    .line 27
    int-to-float v0, v0

    .line 28
    iget v1, v1, Lrl;->a:F

    .line 29
    .line 30
    mul-float/2addr v0, v1

    .line 31
    iget-object p0, p0, Lrx;->h:Lru;

    .line 32
    .line 33
    const/high16 v1, 0x3f000000    # 0.5f

    .line 34
    .line 35
    add-float/2addr v0, v1

    .line 36
    float-to-int v0, v0

    .line 37
    invoke-virtual {p0, v0}, Lru;->c(I)V

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_0
    return-void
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
.end method
