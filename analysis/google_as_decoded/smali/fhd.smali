.class public abstract Lfhd;
.super Landroid/app/job/JobService;
.source "PG"

# interfaces
.implements Lndy;


# instance fields
.field private volatile a:Lndr;

.field private final b:Ljava/lang/Object;

.field private c:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/app/job/JobService;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lfhd;->b:Ljava/lang/Object;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lfhd;->c:Z

    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final bridge synthetic aV()Lndx;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lfhd;->h()Lndr;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final bh()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lfhd;->h()Lndr;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lndr;->bh()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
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

.method public final h()Lndr;
    .locals 2

    .line 1
    iget-object v0, p0, Lfhd;->a:Lndr;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lfhd;->b:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lfhd;->a:Lndr;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lndr;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lndr;-><init>(Landroid/app/Service;)V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lfhd;->a:Lndr;

    .line 18
    .line 19
    :cond_0
    monitor-exit v0

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p0

    .line 24
    :cond_1
    :goto_0
    iget-object p0, p0, Lfhd;->a:Lndr;

    .line 25
    .line 26
    return-object p0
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

.method public final onCreate()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lfhd;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lfhd;->c:Z

    .line 7
    .line 8
    invoke-virtual {p0}, Lfhd;->bh()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move-object v1, p0

    .line 13
    check-cast v1, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;

    .line 14
    .line 15
    check-cast v0, Lbkb;

    .line 16
    .line 17
    iget-object v2, v0, Lbkb;->e:Lbkc;

    .line 18
    .line 19
    iget-object v2, v2, Lbkc;->j:Lneh;

    .line 20
    .line 21
    invoke-interface {v2}, Lneh;->a()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Leyu;

    .line 26
    .line 27
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->d:Leyu;

    .line 28
    .line 29
    iget-object v2, v0, Lbkb;->e:Lbkc;

    .line 30
    .line 31
    iget-object v2, v2, Lbkc;->r:Lneh;

    .line 32
    .line 33
    invoke-interface {v2}, Lneh;->a()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Lfjk;

    .line 38
    .line 39
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->e:Lfjk;

    .line 40
    .line 41
    iget-object v2, v0, Lbkb;->e:Lbkc;

    .line 42
    .line 43
    invoke-virtual {v2}, Lbkc;->P()Ljava/util/Set;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->f:Ljava/util/Set;

    .line 48
    .line 49
    iget-object v2, v0, Lbkb;->e:Lbkc;

    .line 50
    .line 51
    iget-object v2, v2, Lbkc;->i:Lneh;

    .line 52
    .line 53
    invoke-interface {v2}, Lneh;->a()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    check-cast v2, Lehd;

    .line 58
    .line 59
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->g:Lehd;

    .line 60
    .line 61
    iget-object v2, v0, Lbkb;->e:Lbkc;

    .line 62
    .line 63
    iget-object v2, v2, Lbkc;->a:Lneh;

    .line 64
    .line 65
    invoke-interface {v2}, Lneh;->a()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    check-cast v2, Landroid/content/Context;

    .line 70
    .line 71
    iget-object v2, v0, Lbkb;->e:Lbkc;

    .line 72
    .line 73
    iget-object v2, v2, Lbkc;->m:Lneh;

    .line 74
    .line 75
    invoke-interface {v2}, Lneh;->a()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    check-cast v2, Lfil;

    .line 80
    .line 81
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->h:Lfil;

    .line 82
    .line 83
    iget-object v2, v0, Lbkb;->e:Lbkc;

    .line 84
    .line 85
    iget-object v2, v2, Lbkc;->l:Lneh;

    .line 86
    .line 87
    invoke-interface {v2}, Lneh;->a()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    check-cast v2, Lhdy;

    .line 92
    .line 93
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->i:Lhdy;

    .line 94
    .line 95
    iget-object v2, v0, Lbkb;->e:Lbkc;

    .line 96
    .line 97
    iget-object v2, v2, Lbkc;->gZ:Lneh;

    .line 98
    .line 99
    invoke-interface {v2}, Lneh;->a()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    check-cast v2, Lhdy;

    .line 104
    .line 105
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->j:Lhdy;

    .line 106
    .line 107
    iget-object v2, v0, Lbkb;->e:Lbkc;

    .line 108
    .line 109
    iget-object v2, v2, Lbkc;->v:Lneh;

    .line 110
    .line 111
    invoke-interface {v2}, Lneh;->a()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    check-cast v2, Lhdy;

    .line 116
    .line 117
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->k:Lhdy;

    .line 118
    .line 119
    iget-object v2, v0, Lbkb;->e:Lbkc;

    .line 120
    .line 121
    iget-object v2, v2, Lbkc;->d:Lneh;

    .line 122
    .line 123
    invoke-interface {v2}, Lneh;->a()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    check-cast v2, Lokh;

    .line 128
    .line 129
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->l:Lokh;

    .line 130
    .line 131
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->m:Lj$/util/Optional;

    .line 136
    .line 137
    iget-object v2, v0, Lbkb;->e:Lbkc;

    .line 138
    .line 139
    iget-object v2, v2, Lbkc;->hb:Lneh;

    .line 140
    .line 141
    invoke-interface {v2}, Lneh;->a()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    check-cast v2, Lfhq;

    .line 146
    .line 147
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->n:Lfhq;

    .line 148
    .line 149
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->o:Lj$/util/Optional;

    .line 154
    .line 155
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    iput-object v2, v1, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->p:Lj$/util/Optional;

    .line 160
    .line 161
    iget-object v0, v0, Lbkb;->e:Lbkc;

    .line 162
    .line 163
    iget-object v0, v0, Lbkc;->cb:Lneh;

    .line 164
    .line 165
    invoke-interface {v0}, Lneh;->a()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    check-cast v0, Leqg;

    .line 170
    .line 171
    iput-object v0, v1, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->q:Leqg;

    .line 172
    .line 173
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    iput-object v0, v1, Lcom/google/android/apps/miphone/aiai/echo/scheduler/EchoJobService;->r:Lj$/util/Optional;

    .line 178
    .line 179
    :cond_0
    invoke-super {p0}, Landroid/app/job/JobService;->onCreate()V

    .line 180
    .line 181
    .line 182
    return-void
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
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
