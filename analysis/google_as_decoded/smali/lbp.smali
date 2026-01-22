.class public final Llbp;
.super Llbq;
.source "PG"

# interfaces
.implements Llas;


# static fields
.field private static final serialVersionUID:J = 0x1L


# direct methods
.method public constructor <init>(Llap;Lpac;)V
    .locals 1

    .line 1
    new-instance v0, Llco;

    .line 2
    .line 3
    invoke-static {p2}, Lhgz;->at(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p1, p2}, Llco;-><init>(Llap;Lpac;)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, v0}, Llbq;-><init>(Llco;)V

    .line 10
    .line 11
    .line 12
    return-void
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

.method private readObject(Ljava/io/ObjectInputStream;)V
    .locals 0

    .line 1
    new-instance p0, Ljava/io/InvalidObjectException;

    .line 2
    .line 3
    const-string p1, "Use LoadingSerializationProxy"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/io/InvalidObjectException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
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
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Llbp;->c(Ljava/lang/Object;)Ljava/lang/Object;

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    invoke-static/range {p1 .. p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p0

    .line 7
    .line 8
    iget-object v1, v1, Llbp;->a:Llco;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Llco;->a(Ljava/lang/Object;)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-virtual {v1, v2}, Llco;->b(I)Llbu;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-static/range {p1 .. p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, v1, Llco;->w:Lpac;

    .line 22
    .line 23
    invoke-static {v1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :try_start_0
    iget v4, v3, Llbu;->b:I

    .line 27
    .line 28
    if-eqz v4, :cond_1

    .line 29
    .line 30
    invoke-virtual {v3, v0, v2}, Llbu;->b(Ljava/lang/Object;I)Llcp;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    iget-object v5, v3, Llbu;->a:Llco;

    .line 37
    .line 38
    iget-object v5, v5, Llco;->q:Llai;

    .line 39
    .line 40
    invoke-virtual {v5}, Llai;->a()J

    .line 41
    .line 42
    .line 43
    move-result-wide v5

    .line 44
    invoke-virtual {v3, v4, v5, v6}, Llbu;->h(Llcp;J)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    if-eqz v7, :cond_0

    .line 49
    .line 50
    invoke-virtual {v3, v4, v5, v6}, Llbu;->r(Llcp;J)V

    .line 51
    .line 52
    .line 53
    iget-object v0, v3, Llbu;->n:Lhgz;

    .line 54
    .line 55
    goto/16 :goto_5

    .line 56
    .line 57
    :cond_0
    invoke-interface {v4}, Llcp;->d()Llcd;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    invoke-interface {v5}, Llcd;->g()Z

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    if-eqz v6, :cond_1

    .line 66
    .line 67
    invoke-virtual {v3, v4, v0, v5}, Llbu;->j(Llcp;Ljava/lang/Object;Llcd;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    goto/16 :goto_5

    .line 72
    .line 73
    :cond_1
    invoke-virtual {v3}, Llbu;->lock()V
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 74
    .line 75
    .line 76
    :try_start_1
    iget-object v4, v3, Llbu;->a:Llco;

    .line 77
    .line 78
    iget-object v4, v4, Llco;->q:Llai;

    .line 79
    .line 80
    invoke-virtual {v4}, Llai;->a()J

    .line 81
    .line 82
    .line 83
    move-result-wide v4

    .line 84
    invoke-virtual {v3, v4, v5}, Llbu;->t(J)V

    .line 85
    .line 86
    .line 87
    iget v6, v3, Llbu;->b:I

    .line 88
    .line 89
    add-int/lit8 v6, v6, -0x1

    .line 90
    .line 91
    iget-object v7, v3, Llbu;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 92
    .line 93
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 94
    .line 95
    .line 96
    move-result v8

    .line 97
    add-int/lit8 v8, v8, -0x1

    .line 98
    .line 99
    and-int/2addr v8, v2

    .line 100
    invoke-virtual {v7, v8}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v9

    .line 104
    check-cast v9, Llcp;

    .line 105
    .line 106
    move-object v10, v9

    .line 107
    :goto_0
    const/4 v12, 0x0

    .line 108
    if-eqz v10, :cond_6

    .line 109
    .line 110
    invoke-interface {v10}, Llcp;->j()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v13

    .line 114
    invoke-interface {v10}, Llcp;->a()I

    .line 115
    .line 116
    .line 117
    move-result v14

    .line 118
    if-ne v14, v2, :cond_5

    .line 119
    .line 120
    if-eqz v13, :cond_5

    .line 121
    .line 122
    iget-object v14, v3, Llbu;->a:Llco;

    .line 123
    .line 124
    iget-object v14, v14, Llco;->h:Lkyz;

    .line 125
    .line 126
    invoke-virtual {v14, v0, v13}, Lkyz;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v14

    .line 130
    if-eqz v14, :cond_5

    .line 131
    .line 132
    invoke-interface {v10}, Llcp;->d()Llcd;

    .line 133
    .line 134
    .line 135
    move-result-object v14

    .line 136
    invoke-interface {v14}, Llcd;->g()Z

    .line 137
    .line 138
    .line 139
    move-result v15

    .line 140
    if-eqz v15, :cond_2

    .line 141
    .line 142
    const/4 v11, 0x0

    .line 143
    goto :goto_3

    .line 144
    :cond_2
    invoke-interface {v14}, Llcd;->get()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v15

    .line 148
    if-nez v15, :cond_3

    .line 149
    .line 150
    invoke-interface {v14}, Llcd;->a()I

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    sget-object v5, Llcq;->c:Llcq;

    .line 155
    .line 156
    invoke-virtual {v3, v13, v12, v4, v5}, Llbu;->y(Ljava/lang/Object;Ljava/lang/Object;ILlcq;)V

    .line 157
    .line 158
    .line 159
    goto :goto_1

    .line 160
    :cond_3
    iget-object v11, v3, Llbu;->a:Llco;

    .line 161
    .line 162
    invoke-virtual {v11, v10, v4, v5}, Llco;->k(Llcp;J)Z

    .line 163
    .line 164
    .line 165
    move-result v11

    .line 166
    if-eqz v11, :cond_4

    .line 167
    .line 168
    invoke-interface {v14}, Llcd;->a()I

    .line 169
    .line 170
    .line 171
    move-result v4

    .line 172
    sget-object v5, Llcq;->d:Llcq;

    .line 173
    .line 174
    invoke-virtual {v3, v13, v15, v4, v5}, Llbu;->y(Ljava/lang/Object;Ljava/lang/Object;ILlcq;)V

    .line 175
    .line 176
    .line 177
    :goto_1
    iget-object v4, v3, Llbu;->l:Ljava/util/Queue;

    .line 178
    .line 179
    invoke-interface {v4, v10}, Ljava/util/Queue;->remove(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    iget-object v4, v3, Llbu;->m:Ljava/util/Queue;

    .line 183
    .line 184
    invoke-interface {v4, v10}, Ljava/util/Queue;->remove(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    iput v6, v3, Llbu;->b:I

    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_4
    invoke-virtual {v3, v10, v4, v5}, Llbu;->q(Llcp;J)V

    .line 191
    .line 192
    .line 193
    iget-object v0, v3, Llbu;->n:Lhgz;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 194
    .line 195
    :try_start_2
    invoke-virtual {v3}, Llbu;->unlock()V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v3}, Llbu;->u()V
    :try_end_2
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 199
    .line 200
    .line 201
    move-object v7, v15

    .line 202
    goto :goto_5

    .line 203
    :cond_5
    :try_start_3
    invoke-interface {v10}, Llcp;->e()Llcp;

    .line 204
    .line 205
    .line 206
    move-result-object v10

    .line 207
    goto :goto_0

    .line 208
    :cond_6
    move-object v14, v12

    .line 209
    :goto_2
    const/4 v11, 0x1

    .line 210
    :goto_3
    if-eqz v11, :cond_8

    .line 211
    .line 212
    new-instance v12, Llbo;

    .line 213
    .line 214
    invoke-direct {v12}, Llbo;-><init>()V

    .line 215
    .line 216
    .line 217
    if-nez v10, :cond_7

    .line 218
    .line 219
    invoke-virtual {v3, v0, v2, v9}, Llbu;->d(Ljava/lang/Object;ILlcp;)Llcp;

    .line 220
    .line 221
    .line 222
    move-result-object v10

    .line 223
    invoke-interface {v10, v12}, Llcp;->p(Llcd;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v7, v8, v10}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    goto :goto_4

    .line 230
    :cond_7
    invoke-interface {v10, v12}, Llcp;->p(Llcd;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 231
    .line 232
    .line 233
    :cond_8
    :goto_4
    :try_start_4
    invoke-virtual {v3}, Llbu;->unlock()V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v3}, Llbu;->u()V
    :try_end_4
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 237
    .line 238
    .line 239
    if-eqz v11, :cond_9

    .line 240
    .line 241
    :try_start_5
    monitor-enter v10
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 242
    :try_start_6
    invoke-virtual {v12, v0, v1}, Llbo;->k(Ljava/lang/Object;Lpac;)Lman;

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    invoke-virtual {v3, v0, v2, v12, v1}, Llbu;->g(Ljava/lang/Object;ILlbo;Lman;)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v7

    .line 250
    monitor-exit v10
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 251
    :try_start_7
    iget-object v0, v3, Llbu;->n:Lhgz;
    :try_end_7
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 252
    .line 253
    goto :goto_5

    .line 254
    :catchall_0
    move-exception v0

    .line 255
    :try_start_8
    monitor-exit v10
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 256
    :try_start_9
    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 257
    :catchall_1
    move-exception v0

    .line 258
    :try_start_a
    iget-object v1, v3, Llbu;->n:Lhgz;

    .line 259
    .line 260
    throw v0

    .line 261
    :cond_9
    invoke-virtual {v3, v10, v0, v14}, Llbu;->j(Llcp;Ljava/lang/Object;Llcd;)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v7
    :try_end_a
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_a .. :try_end_a} :catch_0
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 265
    :goto_5
    invoke-virtual {v3}, Llbu;->p()V

    .line 266
    .line 267
    .line 268
    return-object v7

    .line 269
    :catchall_2
    move-exception v0

    .line 270
    :try_start_b
    invoke-virtual {v3}, Llbu;->unlock()V

    .line 271
    .line 272
    .line 273
    invoke-virtual {v3}, Llbu;->u()V

    .line 274
    .line 275
    .line 276
    throw v0
    :try_end_b
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_b .. :try_end_b} :catch_0
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 277
    :catchall_3
    move-exception v0

    .line 278
    goto :goto_6

    .line 279
    :catch_0
    move-exception v0

    .line 280
    :try_start_c
    invoke-virtual {v0}, Ljava/util/concurrent/ExecutionException;->getCause()Ljava/lang/Throwable;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    instance-of v2, v1, Ljava/lang/Error;

    .line 285
    .line 286
    if-nez v2, :cond_b

    .line 287
    .line 288
    instance-of v2, v1, Ljava/lang/RuntimeException;

    .line 289
    .line 290
    if-eqz v2, :cond_a

    .line 291
    .line 292
    new-instance v0, Lmbk;

    .line 293
    .line 294
    invoke-direct {v0, v1}, Lmbk;-><init>(Ljava/lang/Throwable;)V

    .line 295
    .line 296
    .line 297
    throw v0

    .line 298
    :cond_a
    throw v0

    .line 299
    :cond_b
    new-instance v0, Llzl;

    .line 300
    .line 301
    check-cast v1, Ljava/lang/Error;

    .line 302
    .line 303
    invoke-direct {v0, v1}, Llzl;-><init>(Ljava/lang/Error;)V

    .line 304
    .line 305
    .line 306
    throw v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 307
    :goto_6
    invoke-virtual {v3}, Llbu;->p()V

    .line 308
    .line 309
    .line 310
    throw v0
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
.end method

.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Llbp;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p0

    .line 6
    :catch_0
    move-exception p0

    .line 7
    new-instance p1, Lmbk;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/util/concurrent/ExecutionException;->getCause()Ljava/lang/Throwable;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-direct {p1, p0}, Lmbk;-><init>(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    throw p1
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

.method writeReplace()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Llbm;

    .line 2
    .line 3
    iget-object p0, p0, Llbp;->a:Llco;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Llbm;-><init>(Llco;)V

    .line 6
    .line 7
    .line 8
    return-object v0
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
