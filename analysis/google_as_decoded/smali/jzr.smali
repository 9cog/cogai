.class public final synthetic Ljzr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzb;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field private final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Ljzx;Landroid/net/Uri;Lbdy;I)V
    .locals 0

    .line 1
    iput p4, p0, Ljzr;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ljzr;->a:Ljava/lang/Object;

    iput-object p2, p0, Ljzr;->b:Ljava/lang/Object;

    iput-object p3, p0, Ljzr;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljzx;Llzc;Ljava/util/concurrent/Executor;I)V
    .locals 0

    .line 2
    iput p4, p0, Ljzr;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ljzr;->b:Ljava/lang/Object;

    iput-object p2, p0, Ljzr;->c:Ljava/lang/Object;

    iput-object p3, p0, Ljzr;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a()Lman;
    .locals 9

    .line 1
    iget v0, p0, Ljzr;->d:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    iget-object v0, p0, Ljzr;->b:Ljava/lang/Object;

    .line 7
    .line 8
    move-object v2, v0

    .line 9
    check-cast v2, Ljzx;

    .line 10
    .line 11
    iget-object v3, v2, Ljzx;->a:Lman;

    .line 12
    .line 13
    invoke-static {v3}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Landroid/net/Uri;

    .line 18
    .line 19
    iget-object v4, p0, Ljzr;->a:Ljava/lang/Object;

    .line 20
    .line 21
    iget-object p0, p0, Ljzr;->c:Ljava/lang/Object;

    .line 22
    .line 23
    :try_start_0
    move-object v5, v0

    .line 24
    check-cast v5, Ljzx;

    .line 25
    .line 26
    iget-object v5, v5, Ljzx;->i:Lnzn;

    .line 27
    .line 28
    new-instance v6, Ljyo;

    .line 29
    .line 30
    invoke-direct {v6, v1}, Ljyo;-><init>(Z)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v5, v3, v6}, Lnzn;->j(Landroid/net/Uri;Ljxh;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    check-cast v5, Ljava/io/Closeable;
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_1

    .line 38
    .line 39
    new-instance v2, Ljxx;

    .line 40
    .line 41
    invoke-direct {v2, v5}, Ljxx;-><init>(Ljava/io/Closeable;)V

    .line 42
    .line 43
    .line 44
    :try_start_1
    move-object v5, v0

    .line 45
    check-cast v5, Ljzx;

    .line 46
    .line 47
    invoke-virtual {v5, v3}, Ljzx;->c(Landroid/net/Uri;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-static {v5}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 52
    .line 53
    .line 54
    move-result-object v3
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception p0

    .line 57
    goto/16 :goto_1

    .line 58
    .line 59
    :catch_0
    move-exception v5

    .line 60
    :try_start_2
    move-object v6, v0

    .line 61
    check-cast v6, Ljzx;

    .line 62
    .line 63
    iget-object v6, v6, Ljzx;->c:Lkzi;

    .line 64
    .line 65
    invoke-virtual {v6}, Lkzi;->e()Z

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    if-nez v6, :cond_0

    .line 70
    .line 71
    invoke-static {v5}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    goto :goto_0

    .line 76
    :cond_0
    invoke-static {v5}, Ljzx;->g(Ljava/io/IOException;)Z

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    if-eqz v6, :cond_1

    .line 81
    .line 82
    invoke-static {v5}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    goto :goto_0

    .line 87
    :cond_1
    move-object v6, v0

    .line 88
    check-cast v6, Ljzx;

    .line 89
    .line 90
    iget-object v6, v6, Ljzx;->c:Lkzi;

    .line 91
    .line 92
    invoke-virtual {v6}, Lkzi;->b()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    move-object v7, v0

    .line 97
    check-cast v7, Ljzx;

    .line 98
    .line 99
    iget-object v7, v7, Ljzx;->g:Ljzw;

    .line 100
    .line 101
    check-cast v6, Lbdy;

    .line 102
    .line 103
    invoke-virtual {v6, v5, v7}, Lbdy;->y(Ljava/io/IOException;Ljzd;)Lman;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    new-instance v6, Ljzq;

    .line 108
    .line 109
    move-object v7, v0

    .line 110
    check-cast v7, Ljzx;

    .line 111
    .line 112
    const/4 v8, 0x1

    .line 113
    invoke-direct {v6, v7, v3, v8}, Ljzq;-><init>(Ljzx;Landroid/net/Uri;I)V

    .line 114
    .line 115
    .line 116
    invoke-static {v6}, Lkwy;->c(Llzc;)Llzc;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    move-object v6, v0

    .line 121
    check-cast v6, Ljzx;

    .line 122
    .line 123
    iget-object v6, v6, Ljzx;->b:Ljava/util/concurrent/Executor;

    .line 124
    .line 125
    invoke-static {v5, v3, v6}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    :goto_0
    invoke-static {v3}, Lmaf;->q(Lman;)Lmaf;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    invoke-static {p0}, Lkwy;->c(Llzc;)Llzc;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    invoke-static {v5, p0, v4}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    new-instance v4, Ljzq;

    .line 142
    .line 143
    move-object v5, v0

    .line 144
    check-cast v5, Ljzx;

    .line 145
    .line 146
    invoke-direct {v4, v5, v3, v1}, Ljzq;-><init>(Ljzx;Lman;I)V

    .line 147
    .line 148
    .line 149
    invoke-static {v4}, Lkwy;->c(Llzc;)Llzc;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    move-object v3, v0

    .line 154
    check-cast v3, Ljzx;

    .line 155
    .line 156
    iget-object v3, v3, Ljzx;->b:Ljava/util/concurrent/Executor;

    .line 157
    .line 158
    invoke-static {p0, v1, v3}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    invoke-virtual {v2}, Ljxx;->a()Ljava/io/Closeable;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    check-cast v0, Ljzx;

    .line 167
    .line 168
    iget-object v0, v0, Ljzx;->b:Ljava/util/concurrent/Executor;

    .line 169
    .line 170
    invoke-static {p0, v1, v0}, Ljzx;->b(Lman;Ljava/io/Closeable;Ljava/util/concurrent/Executor;)Lman;

    .line 171
    .line 172
    .line 173
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 174
    invoke-virtual {v2}, Ljxx;->close()V

    .line 175
    .line 176
    .line 177
    return-object p0

    .line 178
    :goto_1
    :try_start_3
    invoke-virtual {v2}, Ljxx;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 179
    .line 180
    .line 181
    goto :goto_2

    .line 182
    :catchall_1
    move-exception v0

    .line 183
    invoke-virtual {p0, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 184
    .line 185
    .line 186
    :goto_2
    throw p0

    .line 187
    :catch_1
    move-exception p0

    .line 188
    iget-object v0, v2, Ljzx;->i:Lnzn;

    .line 189
    .line 190
    const-string v1, ".lock"

    .line 191
    .line 192
    invoke-static {v3, v1}, Lhfc;->y(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    iget-object v2, v2, Ljzx;->f:Ljava/lang/String;

    .line 197
    .line 198
    invoke-static {v0, v1, p0, v2}, Lhfc;->G(Lnzn;Landroid/net/Uri;Ljava/io/IOException;Ljava/lang/String;)Ljava/io/IOException;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    throw p0

    .line 203
    :cond_2
    new-instance v0, Ljyo;

    .line 204
    .line 205
    invoke-direct {v0, v1}, Ljyo;-><init>(Z)V

    .line 206
    .line 207
    .line 208
    iget-object v1, p0, Ljzr;->a:Ljava/lang/Object;

    .line 209
    .line 210
    move-object v2, v1

    .line 211
    check-cast v2, Ljzx;

    .line 212
    .line 213
    iget-object v2, v2, Ljzx;->i:Lnzn;

    .line 214
    .line 215
    iget-object v3, p0, Ljzr;->b:Ljava/lang/Object;

    .line 216
    .line 217
    move-object v4, v3

    .line 218
    check-cast v4, Landroid/net/Uri;

    .line 219
    .line 220
    invoke-virtual {v2, v4, v0}, Lnzn;->j(Landroid/net/Uri;Ljxh;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    check-cast v0, Ljava/io/Closeable;

    .line 225
    .line 226
    new-instance v2, Ljxx;

    .line 227
    .line 228
    invoke-direct {v2, v0}, Ljxx;-><init>(Ljava/io/Closeable;)V

    .line 229
    .line 230
    .line 231
    iget-object p0, p0, Ljzr;->c:Ljava/lang/Object;

    .line 232
    .line 233
    :try_start_4
    check-cast v3, Landroid/net/Uri;

    .line 234
    .line 235
    move-object v0, v1

    .line 236
    check-cast v0, Ljzx;

    .line 237
    .line 238
    invoke-virtual {v0, v3}, Ljzx;->c(Landroid/net/Uri;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    sget-object p0, Lmai;->a:Lman;
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 242
    .line 243
    goto :goto_3

    .line 244
    :catchall_2
    move-exception p0

    .line 245
    goto :goto_4

    .line 246
    :catch_2
    move-exception v0

    .line 247
    :try_start_5
    invoke-static {v0}, Ljzx;->g(Ljava/io/IOException;)Z

    .line 248
    .line 249
    .line 250
    move-result v3

    .line 251
    if-eqz v3, :cond_3

    .line 252
    .line 253
    invoke-static {v0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 254
    .line 255
    .line 256
    move-result-object p0

    .line 257
    goto :goto_3

    .line 258
    :cond_3
    move-object v3, v1

    .line 259
    check-cast v3, Ljzx;

    .line 260
    .line 261
    iget-object v3, v3, Ljzx;->g:Ljzw;

    .line 262
    .line 263
    check-cast p0, Lbdy;

    .line 264
    .line 265
    invoke-virtual {p0, v0, v3}, Lbdy;->y(Ljava/io/IOException;Ljzd;)Lman;

    .line 266
    .line 267
    .line 268
    move-result-object p0

    .line 269
    :goto_3
    invoke-virtual {v2}, Ljxx;->a()Ljava/io/Closeable;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    check-cast v1, Ljzx;

    .line 274
    .line 275
    iget-object v1, v1, Ljzx;->b:Ljava/util/concurrent/Executor;

    .line 276
    .line 277
    invoke-static {p0, v0, v1}, Ljzx;->b(Lman;Ljava/io/Closeable;Ljava/util/concurrent/Executor;)Lman;

    .line 278
    .line 279
    .line 280
    move-result-object p0

    .line 281
    invoke-static {p0}, Lhfc;->z(Lman;)Lman;

    .line 282
    .line 283
    .line 284
    move-result-object p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 285
    invoke-virtual {v2}, Ljxx;->close()V

    .line 286
    .line 287
    .line 288
    return-object p0

    .line 289
    :goto_4
    :try_start_6
    invoke-virtual {v2}, Ljxx;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 290
    .line 291
    .line 292
    goto :goto_5

    .line 293
    :catchall_3
    move-exception v0

    .line 294
    invoke-virtual {p0, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 295
    .line 296
    .line 297
    :goto_5
    throw p0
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
