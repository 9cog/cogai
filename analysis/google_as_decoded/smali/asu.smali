.class public final synthetic Lasu;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Licw;

.field public final synthetic b:Lwn;


# direct methods
.method public synthetic constructor <init>(Lwn;Licw;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lasu;->b:Lwn;

    .line 5
    .line 6
    iput-object p2, p0, Lasu;->a:Licw;

    .line 7
    .line 8
    return-void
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
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, Lasu;->a:Licw;

    .line 2
    .line 3
    iget-object p0, p0, Lasu;->b:Lwn;

    .line 4
    .line 5
    instance-of v1, p0, Lass;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    if-eqz v1, :cond_9

    .line 10
    .line 11
    check-cast p0, Lass;

    .line 12
    .line 13
    iget-object p0, p0, Lass;->a:Lyf;

    .line 14
    .line 15
    iget-object v1, v0, Licw;->c:Ljava/lang/Object;

    .line 16
    .line 17
    iget-object v4, v0, Licw;->e:Ljava/lang/Object;

    .line 18
    .line 19
    iget-object v5, v0, Licw;->a:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v4, Ljava/lang/String;

    .line 22
    .line 23
    invoke-interface {v1, v4}, Lawq;->a(Ljava/lang/String;)Laqg;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v5, Landroidx/work/impl/WorkDatabase;

    .line 28
    .line 29
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->D()Lawi;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-interface {v5, v4}, Lawi;->a(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    if-nez v1, :cond_0

    .line 37
    .line 38
    goto/16 :goto_2

    .line 39
    .line 40
    :cond_0
    sget-object v4, Laqg;->b:Laqg;

    .line 41
    .line 42
    if-ne v1, v4, :cond_8

    .line 43
    .line 44
    instance-of v1, p0, Lapr;

    .line 45
    .line 46
    if-eqz v1, :cond_4

    .line 47
    .line 48
    sget-object v1, Lata;->a:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {}, Lapt;->b()V

    .line 51
    .line 52
    .line 53
    iget-object v4, v0, Licw;->j:Ljava/lang/Object;

    .line 54
    .line 55
    const-string v5, "Worker result SUCCESS for "

    .line 56
    .line 57
    check-cast v4, Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v5, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-static {v1, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 64
    .line 65
    .line 66
    iget-object v1, v0, Licw;->g:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v1, Lawp;

    .line 69
    .line 70
    invoke-virtual {v1}, Lawp;->e()Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_1

    .line 75
    .line 76
    invoke-virtual {v0}, Licw;->c()V

    .line 77
    .line 78
    .line 79
    goto/16 :goto_2

    .line 80
    .line 81
    :cond_1
    iget-object v1, v0, Licw;->c:Ljava/lang/Object;

    .line 82
    .line 83
    iget-object v4, v0, Licw;->e:Ljava/lang/Object;

    .line 84
    .line 85
    sget-object v5, Laqg;->c:Laqg;

    .line 86
    .line 87
    check-cast v4, Ljava/lang/String;

    .line 88
    .line 89
    invoke-interface {v1, v5, v4}, Lawq;->m(Laqg;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    const-string v1, "null cannot be cast to non-null type androidx.work.ListenableWorker.Result.Success"

    .line 93
    .line 94
    invoke-static {p0, v1}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    check-cast p0, Lapr;

    .line 98
    .line 99
    iget-object p0, p0, Lapr;->a:Lapa;

    .line 100
    .line 101
    const-string v1, "success.outputData"

    .line 102
    .line 103
    invoke-static {p0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    iget-object v1, v0, Licw;->c:Ljava/lang/Object;

    .line 107
    .line 108
    iget-object v4, v0, Licw;->e:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v4, Ljava/lang/String;

    .line 111
    .line 112
    invoke-interface {v1, v4, p0}, Lawq;->i(Ljava/lang/String;Lapa;)V

    .line 113
    .line 114
    .line 115
    iget-object p0, v0, Licw;->k:Ljava/lang/Object;

    .line 116
    .line 117
    iget-object v1, v0, Licw;->e:Ljava/lang/Object;

    .line 118
    .line 119
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 120
    .line 121
    .line 122
    move-result-wide v4

    .line 123
    check-cast v1, Ljava/lang/String;

    .line 124
    .line 125
    invoke-interface {p0, v1}, Lavq;->a(Ljava/lang/String;)Ljava/util/List;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    :cond_2
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-eqz v1, :cond_a

    .line 138
    .line 139
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    check-cast v1, Ljava/lang/String;

    .line 144
    .line 145
    iget-object v6, v0, Licw;->c:Ljava/lang/Object;

    .line 146
    .line 147
    invoke-interface {v6, v1}, Lawq;->a(Ljava/lang/String;)Laqg;

    .line 148
    .line 149
    .line 150
    move-result-object v6

    .line 151
    sget-object v7, Laqg;->e:Laqg;

    .line 152
    .line 153
    if-ne v6, v7, :cond_2

    .line 154
    .line 155
    iget-object v6, v0, Licw;->k:Ljava/lang/Object;

    .line 156
    .line 157
    const-string v7, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)"

    .line 158
    .line 159
    invoke-static {v7, v2}, Lagx;->a(Ljava/lang/String;I)Lagx;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    invoke-virtual {v7, v2, v1}, Lagx;->g(ILjava/lang/String;)V

    .line 164
    .line 165
    .line 166
    check-cast v6, Lavs;

    .line 167
    .line 168
    iget-object v8, v6, Lavs;->a:Lagp;

    .line 169
    .line 170
    invoke-virtual {v8}, Lagp;->o()V

    .line 171
    .line 172
    .line 173
    iget-object v6, v6, Lavs;->a:Lagp;

    .line 174
    .line 175
    invoke-static {v6, v7, v3}, Lwl;->p(Lagp;Lajt;Z)Landroid/database/Cursor;

    .line 176
    .line 177
    .line 178
    move-result-object v6

    .line 179
    :try_start_0
    invoke-interface {v6}, Landroid/database/Cursor;->moveToFirst()Z

    .line 180
    .line 181
    .line 182
    move-result v8

    .line 183
    if-eqz v8, :cond_3

    .line 184
    .line 185
    invoke-interface {v6, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 186
    .line 187
    .line 188
    move-result v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 189
    if-eqz v8, :cond_3

    .line 190
    .line 191
    move v8, v2

    .line 192
    goto :goto_1

    .line 193
    :cond_3
    move v8, v3

    .line 194
    :goto_1
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v7}, Lagx;->j()V

    .line 198
    .line 199
    .line 200
    if-eqz v8, :cond_2

    .line 201
    .line 202
    sget-object v6, Lata;->a:Ljava/lang/String;

    .line 203
    .line 204
    invoke-static {}, Lapt;->b()V

    .line 205
    .line 206
    .line 207
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v7

    .line 211
    const-string v8, "Setting status to enqueued for "

    .line 212
    .line 213
    invoke-virtual {v8, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v7

    .line 217
    invoke-static {v6, v7}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 218
    .line 219
    .line 220
    iget-object v6, v0, Licw;->c:Ljava/lang/Object;

    .line 221
    .line 222
    sget-object v7, Laqg;->a:Laqg;

    .line 223
    .line 224
    invoke-interface {v6, v7, v1}, Lawq;->m(Laqg;Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    iget-object v6, v0, Licw;->c:Ljava/lang/Object;

    .line 228
    .line 229
    invoke-interface {v6, v1, v4, v5}, Lawq;->h(Ljava/lang/String;J)V

    .line 230
    .line 231
    .line 232
    goto :goto_0

    .line 233
    :catchall_0
    move-exception p0

    .line 234
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v7}, Lagx;->j()V

    .line 238
    .line 239
    .line 240
    throw p0

    .line 241
    :cond_4
    instance-of v1, p0, Lapq;

    .line 242
    .line 243
    if-eqz v1, :cond_5

    .line 244
    .line 245
    sget-object p0, Lata;->a:Ljava/lang/String;

    .line 246
    .line 247
    invoke-static {}, Lapt;->b()V

    .line 248
    .line 249
    .line 250
    iget-object v1, v0, Licw;->j:Ljava/lang/Object;

    .line 251
    .line 252
    const-string v3, "Worker result RETRY for "

    .line 253
    .line 254
    check-cast v1, Ljava/lang/String;

    .line 255
    .line 256
    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    invoke-static {p0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 261
    .line 262
    .line 263
    const/16 p0, -0x100

    .line 264
    .line 265
    invoke-virtual {v0, p0}, Licw;->b(I)V

    .line 266
    .line 267
    .line 268
    goto/16 :goto_3

    .line 269
    .line 270
    :cond_5
    sget-object v1, Lata;->a:Ljava/lang/String;

    .line 271
    .line 272
    invoke-static {}, Lapt;->b()V

    .line 273
    .line 274
    .line 275
    iget-object v2, v0, Licw;->j:Ljava/lang/Object;

    .line 276
    .line 277
    const-string v4, "Worker result FAILURE for "

    .line 278
    .line 279
    check-cast v2, Ljava/lang/String;

    .line 280
    .line 281
    invoke-virtual {v4, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 286
    .line 287
    .line 288
    iget-object v1, v0, Licw;->g:Ljava/lang/Object;

    .line 289
    .line 290
    check-cast v1, Lawp;

    .line 291
    .line 292
    invoke-virtual {v1}, Lawp;->e()Z

    .line 293
    .line 294
    .line 295
    move-result v1

    .line 296
    if-eqz v1, :cond_6

    .line 297
    .line 298
    invoke-virtual {v0}, Licw;->c()V

    .line 299
    .line 300
    .line 301
    goto :goto_2

    .line 302
    :cond_6
    if-nez p0, :cond_7

    .line 303
    .line 304
    new-instance p0, Lapp;

    .line 305
    .line 306
    invoke-direct {p0}, Lapp;-><init>()V

    .line 307
    .line 308
    .line 309
    :cond_7
    invoke-virtual {v0, p0}, Licw;->d(Lyf;)V

    .line 310
    .line 311
    .line 312
    goto :goto_2

    .line 313
    :cond_8
    invoke-virtual {v1}, Laqg;->a()Z

    .line 314
    .line 315
    .line 316
    move-result p0

    .line 317
    if-nez p0, :cond_a

    .line 318
    .line 319
    const/16 p0, -0x200

    .line 320
    .line 321
    invoke-virtual {v0, p0}, Licw;->b(I)V

    .line 322
    .line 323
    .line 324
    goto :goto_3

    .line 325
    :cond_9
    instance-of v1, p0, Lasr;

    .line 326
    .line 327
    if-eqz v1, :cond_b

    .line 328
    .line 329
    check-cast p0, Lasr;

    .line 330
    .line 331
    iget-object p0, p0, Lasr;->a:Lyf;

    .line 332
    .line 333
    invoke-virtual {v0, p0}, Licw;->d(Lyf;)V

    .line 334
    .line 335
    .line 336
    :cond_a
    :goto_2
    move v2, v3

    .line 337
    goto :goto_3

    .line 338
    :cond_b
    instance-of v1, p0, Last;

    .line 339
    .line 340
    if-eqz v1, :cond_d

    .line 341
    .line 342
    check-cast p0, Last;

    .line 343
    .line 344
    iget p0, p0, Last;->a:I

    .line 345
    .line 346
    iget-object v1, v0, Licw;->c:Ljava/lang/Object;

    .line 347
    .line 348
    iget-object v4, v0, Licw;->e:Ljava/lang/Object;

    .line 349
    .line 350
    check-cast v4, Ljava/lang/String;

    .line 351
    .line 352
    invoke-interface {v1, v4}, Lawq;->a(Ljava/lang/String;)Laqg;

    .line 353
    .line 354
    .line 355
    move-result-object v1

    .line 356
    if-eqz v1, :cond_c

    .line 357
    .line 358
    invoke-virtual {v1}, Laqg;->a()Z

    .line 359
    .line 360
    .line 361
    move-result v4

    .line 362
    if-nez v4, :cond_c

    .line 363
    .line 364
    sget-object v3, Lata;->a:Ljava/lang/String;

    .line 365
    .line 366
    invoke-static {}, Lapt;->b()V

    .line 367
    .line 368
    .line 369
    iget-object v3, v0, Licw;->e:Ljava/lang/Object;

    .line 370
    .line 371
    check-cast v3, Ljava/lang/String;

    .line 372
    .line 373
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    iget-object v1, v0, Licw;->c:Ljava/lang/Object;

    .line 377
    .line 378
    iget-object v3, v0, Licw;->e:Ljava/lang/Object;

    .line 379
    .line 380
    sget-object v4, Laqg;->a:Laqg;

    .line 381
    .line 382
    check-cast v3, Ljava/lang/String;

    .line 383
    .line 384
    invoke-interface {v1, v4, v3}, Lawq;->m(Laqg;Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    iget-object v1, v0, Licw;->c:Ljava/lang/Object;

    .line 388
    .line 389
    iget-object v3, v0, Licw;->e:Ljava/lang/Object;

    .line 390
    .line 391
    check-cast v3, Ljava/lang/String;

    .line 392
    .line 393
    invoke-interface {v1, v3, p0}, Lawq;->j(Ljava/lang/String;I)V

    .line 394
    .line 395
    .line 396
    iget-object p0, v0, Licw;->c:Ljava/lang/Object;

    .line 397
    .line 398
    iget-object v0, v0, Licw;->e:Ljava/lang/Object;

    .line 399
    .line 400
    check-cast v0, Ljava/lang/String;

    .line 401
    .line 402
    const-wide/16 v3, -0x1

    .line 403
    .line 404
    invoke-interface {p0, v0, v3, v4}, Lawq;->l(Ljava/lang/String;J)V

    .line 405
    .line 406
    .line 407
    goto :goto_3

    .line 408
    :cond_c
    sget-object p0, Lata;->a:Ljava/lang/String;

    .line 409
    .line 410
    invoke-static {}, Lapt;->b()V

    .line 411
    .line 412
    .line 413
    iget-object p0, v0, Licw;->e:Ljava/lang/Object;

    .line 414
    .line 415
    check-cast p0, Ljava/lang/String;

    .line 416
    .line 417
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    goto :goto_2

    .line 421
    :goto_3
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 422
    .line 423
    .line 424
    move-result-object p0

    .line 425
    return-object p0

    .line 426
    :cond_d
    new-instance p0, Lobz;

    .line 427
    .line 428
    invoke-direct {p0}, Lobz;-><init>()V

    .line 429
    .line 430
    .line 431
    throw p0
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
