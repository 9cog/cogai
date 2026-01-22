.class public final synthetic Lijm;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Likf;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Likf;Ljava/util/List;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lijm;->a:Likf;

    .line 5
    .line 6
    iput-object p2, p0, Lijm;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lijm;->c:Ljava/lang/String;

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
.method public final call()Ljava/lang/Object;
    .locals 11

    .line 1
    iget-object v0, p0, Lijm;->c:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lijm;->b:Ljava/util/List;

    .line 4
    .line 5
    iget-object p0, p0, Lijm;->a:Likf;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    :try_start_0
    const-string v4, "Cancellation request for pack \'%s\' failed"

    .line 10
    .line 11
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    invoke-static {v1, v4, v5}, Likx;->a(Ljava/util/Collection;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    move v4, v3

    .line 23
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    if-eqz v5, :cond_0

    .line 28
    .line 29
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    check-cast v5, Lman;

    .line 34
    .line 35
    invoke-static {v5}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    check-cast v5, Ljava/lang/Boolean;

    .line 40
    .line 41
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    or-int/2addr v4, v5

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    if-eqz v4, :cond_1

    .line 48
    .line 49
    iget-object v1, p0, Likf;->j:Lilm;

    .line 50
    .line 51
    new-instance v4, Lijk;

    .line 52
    .line 53
    invoke-direct {v4, v0, v2}, Lijk;-><init>(Ljava/lang/Object;I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v4}, Lilm;->c(Lihn;)V

    .line 57
    .line 58
    .line 59
    :cond_1
    iget-object v1, p0, Likf;->b:Liox;

    .line 60
    .line 61
    invoke-interface {v1, v0, v3}, Liox;->a(Ljava/lang/String;Z)Liow;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-nez v1, :cond_2

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_2
    iget-object v1, v1, Liow;->a:Llgq;

    .line 69
    .line 70
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    if-nez v4, :cond_5

    .line 75
    .line 76
    iget-object v4, p0, Likf;->e:Lips;

    .line 77
    .line 78
    invoke-static {v1}, Lilz;->c(Ljava/util/Collection;)Ljava/util/Set;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    iget-object v5, p0, Likf;->c:Likh;

    .line 83
    .line 84
    invoke-virtual {v5, v0}, Likh;->a(Ljava/lang/String;)I

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    const/4 v6, 0x2

    .line 89
    if-ne v5, v6, :cond_3

    .line 90
    .line 91
    move v5, v2

    .line 92
    goto :goto_1

    .line 93
    :cond_3
    move v5, v3

    .line 94
    :goto_1
    iget-object v6, v4, Lips;->b:Ljava/lang/Object;

    .line 95
    .line 96
    monitor-enter v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 97
    :try_start_1
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 102
    .line 103
    .line 104
    move-result v7

    .line 105
    if-eqz v7, :cond_4

    .line 106
    .line 107
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    check-cast v7, Lily;

    .line 112
    .line 113
    invoke-virtual {v4, v7, v5}, Lips;->m(Lily;Z)V

    .line 114
    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_4
    monitor-exit v6

    .line 118
    goto :goto_3

    .line 119
    :catchall_0
    move-exception v1

    .line 120
    monitor-exit v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 121
    :try_start_2
    throw v1

    .line 122
    :cond_5
    :goto_3
    iget-object v1, p0, Likf;->b:Liox;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 123
    .line 124
    :try_start_3
    move-object v4, v1

    .line 125
    check-cast v4, Lipg;

    .line 126
    .line 127
    iget-object v4, v4, Lipg;->a:Liod;

    .line 128
    .line 129
    invoke-interface {v4}, Liod;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    const-string v5, "selected_packs"

    .line 134
    .line 135
    const-string v6, "superpack_name=?"

    .line 136
    .line 137
    filled-new-array {v0}, [Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    invoke-virtual {v4, v5, v6, v7}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 142
    .line 143
    .line 144
    :goto_4
    :try_start_4
    iget-object v1, p0, Likf;->m:Liib;

    .line 145
    .line 146
    invoke-static {}, Ljava/util/Collections;->emptySet()Ljava/util/Set;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    invoke-virtual {v1, v0, v4, v3}, Liib;->c(Ljava/lang/String;Ljava/util/Set;I)V

    .line 151
    .line 152
    .line 153
    iget-object v1, p0, Likf;->h:Lioj;

    .line 154
    .line 155
    invoke-interface {v1, v0}, Lioj;->c(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    iget-object v1, p0, Likf;->m:Liib;

    .line 159
    .line 160
    iget-object v1, v1, Liib;->a:Liis;

    .line 161
    .line 162
    invoke-virtual {v1, v0}, Liis;->b(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    iget-object v1, p0, Likf;->e:Lips;

    .line 166
    .line 167
    sget-object v4, Lits;->e:Lits;

    .line 168
    .line 169
    sget-object v5, Lilj;->a:Llph;

    .line 170
    .line 171
    invoke-virtual {v5}, Llpf;->l()Lloq;

    .line 172
    .line 173
    .line 174
    move-result-object v5

    .line 175
    const-string v6, "com/google/android/libraries/micore/superpacks/gc/FileManager"

    .line 176
    .line 177
    const-string v7, "deleteNamespaceFiles"

    .line 178
    .line 179
    const-string v8, "FileManager.java"

    .line 180
    .line 181
    const/16 v9, 0x246

    .line 182
    .line 183
    invoke-interface {v5, v6, v7, v9, v8}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 184
    .line 185
    .line 186
    move-result-object v5

    .line 187
    check-cast v5, Llpe;

    .line 188
    .line 189
    const-string v6, "Deleting all files in namespace %s"

    .line 190
    .line 191
    invoke-interface {v5, v6, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v1, v0}, Lips;->h(Ljava/lang/String;)Ljava/io/File;

    .line 195
    .line 196
    .line 197
    move-result-object v5

    .line 198
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    .line 199
    .line 200
    .line 201
    move-result v6

    .line 202
    if-nez v6, :cond_6

    .line 203
    .line 204
    goto :goto_6

    .line 205
    :cond_6
    iget-object v6, v1, Lips;->g:Lilg;

    .line 206
    .line 207
    invoke-static {v5}, Lilg;->e(Ljava/io/File;)Ljava/util/List;

    .line 208
    .line 209
    .line 210
    move-result-object v6

    .line 211
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    :goto_5
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 216
    .line 217
    .line 218
    move-result v7

    .line 219
    if-eqz v7, :cond_7

    .line 220
    .line 221
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v7

    .line 225
    check-cast v7, Ljava/io/File;

    .line 226
    .line 227
    invoke-virtual {v7}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v7

    .line 231
    sget v8, Lily;->c:I

    .line 232
    .line 233
    new-instance v8, Likq;

    .line 234
    .line 235
    invoke-direct {v8, v0, v7}, Likq;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v1, v8, v4, v2}, Lips;->r(Lily;Lits;Z)Z

    .line 239
    .line 240
    .line 241
    goto :goto_5

    .line 242
    :cond_7
    iget-object v6, v1, Lips;->e:Lioh;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 243
    .line 244
    :try_start_5
    move-object v7, v6

    .line 245
    check-cast v7, Lipa;

    .line 246
    .line 247
    iget-object v7, v7, Lipa;->b:Liod;

    .line 248
    .line 249
    invoke-interface {v7}, Liod;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 250
    .line 251
    .line 252
    move-result-object v7

    .line 253
    const-string v8, "file_metadata"

    .line 254
    .line 255
    const-string v9, "namespace=?"

    .line 256
    .line 257
    filled-new-array {v0}, [Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v10

    .line 261
    invoke-virtual {v7, v8, v9, v10}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_5
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 262
    .line 263
    .line 264
    :try_start_6
    iget-object v1, v1, Lips;->g:Lilg;

    .line 265
    .line 266
    invoke-virtual {v1, v0, v5, v4}, Lilg;->b(Ljava/lang/String;Ljava/io/File;Lits;)Z

    .line 267
    .line 268
    .line 269
    :goto_6
    iget-object v1, p0, Likf;->j:Lilm;

    .line 270
    .line 271
    new-instance v4, Lijk;

    .line 272
    .line 273
    invoke-direct {v4, v0, v3}, Lijk;-><init>(Ljava/lang/Object;I)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v1, v4}, Lilm;->c(Lihn;)V

    .line 277
    .line 278
    .line 279
    const/4 p0, 0x0

    .line 280
    return-object p0

    .line 281
    :catch_0
    move-exception v1

    .line 282
    check-cast v6, Lipa;

    .line 283
    .line 284
    iget-object v4, v6, Lipa;->b:Liod;

    .line 285
    .line 286
    new-instance v5, Ljava/io/IOException;

    .line 287
    .line 288
    const-string v6, "SqliteFileMetadataTable#removeNamespace, SQL delete failed, namespace: "

    .line 289
    .line 290
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v7

    .line 294
    invoke-virtual {v6, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v6

    .line 298
    invoke-direct {v5, v6, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 299
    .line 300
    .line 301
    invoke-interface {v4, v5}, Liod;->a(Ljava/io/IOException;)V

    .line 302
    .line 303
    .line 304
    throw v5

    .line 305
    :catch_1
    move-exception v4

    .line 306
    check-cast v1, Lipg;

    .line 307
    .line 308
    iget-object v1, v1, Lipg;->a:Liod;

    .line 309
    .line 310
    new-instance v5, Ljava/io/IOException;

    .line 311
    .line 312
    const-string v6, "SqliteSelectedPacks#remove, SQL delete failed, superpackName: "

    .line 313
    .line 314
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v7

    .line 318
    invoke-virtual {v6, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v6

    .line 322
    invoke-direct {v5, v6, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 323
    .line 324
    .line 325
    invoke-interface {v1, v5}, Liod;->a(Ljava/io/IOException;)V

    .line 326
    .line 327
    .line 328
    throw v5
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 329
    :catchall_1
    move-exception v1

    .line 330
    iget-object v4, p0, Likf;->j:Lilm;

    .line 331
    .line 332
    new-instance v5, Lijl;

    .line 333
    .line 334
    invoke-direct {v5, v0, v1, v2}, Lijl;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {v4, v5}, Lilm;->c(Lihn;)V

    .line 338
    .line 339
    .line 340
    iget-object p0, p0, Likf;->j:Lilm;

    .line 341
    .line 342
    new-instance v2, Lijl;

    .line 343
    .line 344
    invoke-direct {v2, v0, v1, v3}, Lijl;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {p0, v2}, Lilm;->c(Lihn;)V

    .line 348
    .line 349
    .line 350
    throw v1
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
