.class final Lnvt;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Lnvt;->c:I

    iput-object p2, p0, Lnvt;->b:Ljava/lang/Object;

    iput-object p1, p0, Lnvt;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lnvv;Lniy;I)V
    .locals 0

    .line 2
    iput p3, p0, Lnvt;->c:I

    iput-object p2, p0, Lnvt;->a:Ljava/lang/Object;

    iput-object p1, p0, Lnvt;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget v0, p0, Lnvt;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_8

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_2

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_1

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lnvt;->b:Ljava/lang/Object;

    .line 15
    .line 16
    iget-object p0, p0, Lnvt;->a:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, Lnvv;

    .line 19
    .line 20
    iget-object p0, p0, Lnvv;->b:Lnvy;

    .line 21
    .line 22
    iget-object p0, p0, Lnvy;->v:Lnpd;

    .line 23
    .line 24
    invoke-interface {p0, v0}, Lnpd;->d(Lnxt;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    iget-object v0, p0, Lnvt;->b:Ljava/lang/Object;

    .line 29
    .line 30
    iget-object p0, p0, Lnvt;->a:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p0, Lnvv;

    .line 33
    .line 34
    iget-object p0, p0, Lnvv;->b:Lnvy;

    .line 35
    .line 36
    check-cast v0, Lnvw;

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Lnvy;->t(Lnvw;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_1
    iget-object v0, p0, Lnvt;->b:Ljava/lang/Object;

    .line 43
    .line 44
    iget-object p0, p0, Lnvt;->a:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p0, Lnvu;

    .line 47
    .line 48
    iget-object p0, p0, Lnvu;->c:Lnvv;

    .line 49
    .line 50
    iget-object p0, p0, Lnvv;->b:Lnvy;

    .line 51
    .line 52
    check-cast v0, Lnvw;

    .line 53
    .line 54
    invoke-virtual {p0, v0}, Lnvy;->t(Lnvw;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_2
    iget-object v0, p0, Lnvt;->a:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, Lnvq;

    .line 61
    .line 62
    iget-object v0, v0, Lnvq;->b:Lnvy;

    .line 63
    .line 64
    iget-object v0, v0, Lnvy;->l:Ljava/lang/Object;

    .line 65
    .line 66
    monitor-enter v0

    .line 67
    :try_start_0
    iget-object v2, p0, Lnvt;->a:Ljava/lang/Object;

    .line 68
    .line 69
    move-object v3, v2

    .line 70
    check-cast v3, Lnvq;

    .line 71
    .line 72
    iget-object v3, v3, Lnvq;->a:Lnvp;

    .line 73
    .line 74
    iget-boolean v3, v3, Lnvp;->b:Z

    .line 75
    .line 76
    const/4 v4, 0x0

    .line 77
    if-eqz v3, :cond_3

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_3
    check-cast v2, Lnvq;

    .line 81
    .line 82
    iget-object v1, v2, Lnvq;->b:Lnvy;

    .line 83
    .line 84
    iget-object v2, v1, Lnvy;->q:Lnvs;

    .line 85
    .line 86
    iget-object v3, p0, Lnvt;->b:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v3, Lnvw;

    .line 89
    .line 90
    invoke-virtual {v2, v3}, Lnvs;->a(Lnvw;)Lnvs;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    iput-object v2, v1, Lnvy;->q:Lnvs;

    .line 95
    .line 96
    iget-object v1, p0, Lnvt;->a:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v1, Lnvq;

    .line 99
    .line 100
    iget-object v1, v1, Lnvq;->b:Lnvy;

    .line 101
    .line 102
    iget-object v2, v1, Lnvy;->q:Lnvs;

    .line 103
    .line 104
    invoke-virtual {v1, v2}, Lnvy;->w(Lnvs;)Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    const/4 v2, 0x0

    .line 109
    if-eqz v1, :cond_5

    .line 110
    .line 111
    iget-object v1, p0, Lnvt;->a:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v1, Lnvq;

    .line 114
    .line 115
    iget-object v1, v1, Lnvq;->b:Lnvy;

    .line 116
    .line 117
    iget-object v1, v1, Lnvy;->o:Lnvx;

    .line 118
    .line 119
    if-eqz v1, :cond_4

    .line 120
    .line 121
    invoke-virtual {v1}, Lnvx;->a()Z

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    if-eqz v1, :cond_5

    .line 126
    .line 127
    :cond_4
    iget-object v1, p0, Lnvt;->a:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast v1, Lnvq;

    .line 130
    .line 131
    iget-object v1, v1, Lnvq;->b:Lnvy;

    .line 132
    .line 133
    new-instance v4, Lnvp;

    .line 134
    .line 135
    iget-object v3, v1, Lnvy;->l:Ljava/lang/Object;

    .line 136
    .line 137
    invoke-direct {v4, v3}, Lnvp;-><init>(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    iput-object v4, v1, Lnvy;->x:Lnvp;

    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_5
    iget-object v1, p0, Lnvt;->a:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v1, Lnvq;

    .line 146
    .line 147
    iget-object v1, v1, Lnvq;->b:Lnvy;

    .line 148
    .line 149
    iget-object v3, v1, Lnvy;->q:Lnvs;

    .line 150
    .line 151
    invoke-virtual {v3}, Lnvs;->b()Lnvs;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    iput-object v3, v1, Lnvy;->q:Lnvs;

    .line 156
    .line 157
    iget-object v1, p0, Lnvt;->a:Ljava/lang/Object;

    .line 158
    .line 159
    check-cast v1, Lnvq;

    .line 160
    .line 161
    iget-object v1, v1, Lnvq;->b:Lnvy;

    .line 162
    .line 163
    iput-object v4, v1, Lnvy;->x:Lnvp;

    .line 164
    .line 165
    :goto_0
    move v1, v2

    .line 166
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 167
    if-eqz v1, :cond_6

    .line 168
    .line 169
    iget-object v0, p0, Lnvt;->b:Ljava/lang/Object;

    .line 170
    .line 171
    iget-object v1, p0, Lnvt;->a:Ljava/lang/Object;

    .line 172
    .line 173
    check-cast v1, Lnvq;

    .line 174
    .line 175
    iget-object v1, v1, Lnvq;->b:Lnvy;

    .line 176
    .line 177
    check-cast v0, Lnvw;

    .line 178
    .line 179
    iget-object v2, v0, Lnvw;->a:Lnpb;

    .line 180
    .line 181
    new-instance v3, Lnvv;

    .line 182
    .line 183
    invoke-direct {v3, v1, v0}, Lnvv;-><init>(Lnvy;Lnvw;)V

    .line 184
    .line 185
    .line 186
    invoke-interface {v2, v3}, Lnpb;->m(Lnpd;)V

    .line 187
    .line 188
    .line 189
    iget-object p0, p0, Lnvt;->b:Ljava/lang/Object;

    .line 190
    .line 191
    check-cast p0, Lnvw;

    .line 192
    .line 193
    iget-object p0, p0, Lnvw;->a:Lnpb;

    .line 194
    .line 195
    sget-object v0, Lnkf;->c:Lnkf;

    .line 196
    .line 197
    const-string v1, "Unneeded hedging"

    .line 198
    .line 199
    invoke-virtual {v0, v1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    invoke-interface {p0, v0}, Lnpb;->c(Lnkf;)V

    .line 204
    .line 205
    .line 206
    return-void

    .line 207
    :cond_6
    if-eqz v4, :cond_7

    .line 208
    .line 209
    iget-object v0, p0, Lnvt;->a:Ljava/lang/Object;

    .line 210
    .line 211
    new-instance v1, Lnvq;

    .line 212
    .line 213
    check-cast v0, Lnvq;

    .line 214
    .line 215
    iget-object v0, v0, Lnvq;->b:Lnvy;

    .line 216
    .line 217
    invoke-direct {v1, v0, v4}, Lnvq;-><init>(Lnvy;Lnvp;)V

    .line 218
    .line 219
    .line 220
    iget-object v2, v0, Lnvy;->h:Ljava/util/concurrent/ScheduledExecutorService;

    .line 221
    .line 222
    iget-object v0, v0, Lnvy;->j:Lnri;

    .line 223
    .line 224
    iget-wide v5, v0, Lnri;->b:J

    .line 225
    .line 226
    sget-object v0, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 227
    .line 228
    invoke-interface {v2, v1, v5, v6, v0}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    invoke-virtual {v4, v0}, Lnvp;->b(Ljava/util/concurrent/Future;)V

    .line 233
    .line 234
    .line 235
    :cond_7
    iget-object v0, p0, Lnvt;->a:Ljava/lang/Object;

    .line 236
    .line 237
    iget-object p0, p0, Lnvt;->b:Ljava/lang/Object;

    .line 238
    .line 239
    check-cast v0, Lnvq;

    .line 240
    .line 241
    iget-object v0, v0, Lnvq;->b:Lnvy;

    .line 242
    .line 243
    check-cast p0, Lnvw;

    .line 244
    .line 245
    invoke-virtual {v0, p0}, Lnvy;->t(Lnvw;)V

    .line 246
    .line 247
    .line 248
    return-void

    .line 249
    :catchall_0
    move-exception p0

    .line 250
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 251
    throw p0

    .line 252
    :cond_8
    iget-object v0, p0, Lnvt;->a:Ljava/lang/Object;

    .line 253
    .line 254
    iget-object p0, p0, Lnvt;->b:Ljava/lang/Object;

    .line 255
    .line 256
    check-cast p0, Lnvv;

    .line 257
    .line 258
    iget-object p0, p0, Lnvv;->b:Lnvy;

    .line 259
    .line 260
    iget-object p0, p0, Lnvy;->v:Lnpd;

    .line 261
    .line 262
    check-cast v0, Lniy;

    .line 263
    .line 264
    invoke-interface {p0, v0}, Lnpd;->c(Lniy;)V

    .line 265
    .line 266
    .line 267
    return-void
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
