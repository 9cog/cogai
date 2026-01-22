.class public final Landroidx/work/impl/workers/ConstraintTrackingWorker;
.super Landroidx/work/CoroutineWorker;
.source "PG"


# instance fields
.field private final f:Landroidx/work/WorkerParameters;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 1

    .line 1
    const-string v0, "appContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "workerParameters"

    .line 7
    .line 8
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker;->f:Landroidx/work/WorkerParameters;

    .line 15
    .line 16
    return-void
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
.method public final b(Loei;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p0}, Laps;->d()Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "backgroundExecutor"

    .line 6
    .line 7
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lokl;->p(Ljava/util/concurrent/Executor;)Lokd;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Layn;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v1, p0, v2}, Layn;-><init>(Landroidx/work/impl/workers/ConstraintTrackingWorker;Loei;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0, v1, p1}, Logo;->u(Loeo;Lofx;Loei;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
    .line 25
.end method

.method public final g(Loei;)Ljava/lang/Object;
    .locals 13

    .line 1
    instance-of v1, p1, Layq;

    .line 2
    .line 3
    if-eqz v1, :cond_0

    .line 4
    .line 5
    move-object v1, p1

    .line 6
    check-cast v1, Layq;

    .line 7
    .line 8
    iget v2, v1, Layq;->d:I

    .line 9
    .line 10
    const/high16 v3, -0x80000000

    .line 11
    .line 12
    and-int v4, v2, v3

    .line 13
    .line 14
    if-eqz v4, :cond_0

    .line 15
    .line 16
    sub-int/2addr v2, v3

    .line 17
    iput v2, v1, Layq;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v1, Layq;

    .line 21
    .line 22
    invoke-direct {v1, p0, p1}, Layq;-><init>(Landroidx/work/impl/workers/ConstraintTrackingWorker;Loei;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    move-object v0, v1

    .line 26
    iget-object v1, v0, Layq;->b:Ljava/lang/Object;

    .line 27
    .line 28
    sget-object v8, Loeq;->a:Loeq;

    .line 29
    .line 30
    iget v2, v0, Layq;->d:I

    .line 31
    .line 32
    const/4 v9, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v9, :cond_1

    .line 36
    .line 37
    iget-object v2, v0, Layq;->a:Ljava/lang/Object;

    .line 38
    .line 39
    iget-object v3, v0, Layq;->e:Landroidx/work/impl/workers/ConstraintTrackingWorker;

    .line 40
    .line 41
    :try_start_0
    invoke-static {v1}, Lobr;->k(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    goto/16 :goto_1

    .line 45
    .line 46
    :catch_0
    move-exception v0

    .line 47
    goto/16 :goto_2

    .line 48
    .line 49
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw v0

    .line 57
    :cond_2
    invoke-static {v1}, Lobr;->k(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Laps;->c()Lapa;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    const-string v2, "androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME"

    .line 65
    .line 66
    invoke-virtual {v1, v2}, Lapa;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    if-eqz v1, :cond_c

    .line 71
    .line 72
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-nez v2, :cond_3

    .line 77
    .line 78
    goto/16 :goto_5

    .line 79
    .line 80
    :cond_3
    iget-object v2, p0, Laps;->b:Landroid/content/Context;

    .line 81
    .line 82
    invoke-static {v2}, Lask;->c(Landroid/content/Context;)Lask;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    iget-object v3, v2, Lask;->d:Landroidx/work/impl/WorkDatabase;

    .line 87
    .line 88
    invoke-virtual {v3}, Landroidx/work/impl/WorkDatabase;->E()Lawq;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    iget-object v4, p0, Laps;->c:Landroidx/work/WorkerParameters;

    .line 93
    .line 94
    iget-object v4, v4, Landroidx/work/WorkerParameters;->a:Ljava/util/UUID;

    .line 95
    .line 96
    invoke-virtual {v4}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    const-string v5, "id.toString()"

    .line 101
    .line 102
    invoke-static {v4, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-interface {v3, v4}, Lawq;->b(Ljava/lang/String;)Lawp;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    if-nez v5, :cond_4

    .line 110
    .line 111
    new-instance v0, Lapp;

    .line 112
    .line 113
    invoke-direct {v0}, Lapp;-><init>()V

    .line 114
    .line 115
    .line 116
    return-object v0

    .line 117
    :cond_4
    iget-object v2, v2, Lask;->k:Losh;

    .line 118
    .line 119
    new-instance v4, Lbdx;

    .line 120
    .line 121
    invoke-direct {v4, v2}, Lbdx;-><init>(Losh;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v4, v5}, Lbdx;->g(Lawp;)Z

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    if-nez v2, :cond_5

    .line 129
    .line 130
    sget-object v0, Layx;->a:Ljava/lang/String;

    .line 131
    .line 132
    invoke-static {}, Lapt;->b()V

    .line 133
    .line 134
    .line 135
    new-instance v0, Lapq;

    .line 136
    .line 137
    invoke-direct {v0}, Lapq;-><init>()V

    .line 138
    .line 139
    .line 140
    return-object v0

    .line 141
    :cond_5
    sget-object v2, Layx;->a:Ljava/lang/String;

    .line 142
    .line 143
    invoke-static {}, Lapt;->b()V

    .line 144
    .line 145
    .line 146
    :try_start_1
    iget-object v2, p0, Laps;->c:Landroidx/work/WorkerParameters;

    .line 147
    .line 148
    iget-object v2, v2, Landroidx/work/WorkerParameters;->e:Laql;

    .line 149
    .line 150
    iget-object v3, p0, Laps;->b:Landroid/content/Context;

    .line 151
    .line 152
    const-string v6, "applicationContext"

    .line 153
    .line 154
    invoke-static {v3, v6}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    iget-object v6, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker;->f:Landroidx/work/WorkerParameters;

    .line 158
    .line 159
    invoke-virtual {v2, v3, v1, v6}, Laql;->c(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Laps;

    .line 160
    .line 161
    .line 162
    move-result-object v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 163
    iget-object v1, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker;->f:Landroidx/work/WorkerParameters;

    .line 164
    .line 165
    iget-object v1, v1, Landroidx/work/WorkerParameters;->g:Lanm;

    .line 166
    .line 167
    iget-object v1, v1, Lanm;->a:Ljava/lang/Object;

    .line 168
    .line 169
    const-string v2, "workerParameters.taskExecutor.mainThreadExecutor"

    .line 170
    .line 171
    invoke-static {v1, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    :try_start_2
    invoke-static {v1}, Lokl;->p(Ljava/util/concurrent/Executor;)Lokd;

    .line 175
    .line 176
    .line 177
    move-result-object v11

    .line 178
    new-instance v12, Layr;

    .line 179
    .line 180
    const/4 v6, 0x0

    .line 181
    const/4 v7, 0x0

    .line 182
    move-object v1, v12

    .line 183
    move-object v2, p0

    .line 184
    move-object v3, v10

    .line 185
    invoke-direct/range {v1 .. v7}, Layr;-><init>(Landroidx/work/impl/workers/ConstraintTrackingWorker;Laps;Lbdx;Lawp;Loei;I)V

    .line 186
    .line 187
    .line 188
    iput-object p0, v0, Layq;->e:Landroidx/work/impl/workers/ConstraintTrackingWorker;

    .line 189
    .line 190
    iput-object v10, v0, Layq;->a:Ljava/lang/Object;

    .line 191
    .line 192
    iput v9, v0, Layq;->d:I

    .line 193
    .line 194
    invoke-static {v11, v12, v0}, Logo;->u(Loeo;Lofx;Loei;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v1
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1

    .line 198
    if-eq v1, v8, :cond_6

    .line 199
    .line 200
    move-object v3, p0

    .line 201
    move-object v2, v10

    .line 202
    :goto_1
    :try_start_3
    check-cast v1, Lyf;
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_0

    .line 203
    .line 204
    goto :goto_4

    .line 205
    :cond_6
    return-object v8

    .line 206
    :catch_1
    move-exception v0

    .line 207
    move-object v3, p0

    .line 208
    move-object v2, v10

    .line 209
    :goto_2
    invoke-virtual {v3}, Laps;->f()Z

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    if-nez v1, :cond_7

    .line 214
    .line 215
    instance-of v1, v0, Laym;

    .line 216
    .line 217
    if-eqz v1, :cond_9

    .line 218
    .line 219
    :cond_7
    invoke-virtual {v3}, Laps;->f()Z

    .line 220
    .line 221
    .line 222
    move-result v1

    .line 223
    if-eqz v1, :cond_8

    .line 224
    .line 225
    iget-object v1, v3, Laps;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 226
    .line 227
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 228
    .line 229
    .line 230
    move-result v1

    .line 231
    goto :goto_3

    .line 232
    :cond_8
    instance-of v1, v0, Laym;

    .line 233
    .line 234
    if-eqz v1, :cond_b

    .line 235
    .line 236
    move-object v1, v0

    .line 237
    check-cast v1, Laym;

    .line 238
    .line 239
    iget v1, v1, Laym;->a:I

    .line 240
    .line 241
    :goto_3
    check-cast v2, Laps;

    .line 242
    .line 243
    invoke-virtual {v2, v1}, Laps;->e(I)V

    .line 244
    .line 245
    .line 246
    :cond_9
    instance-of v1, v0, Laym;

    .line 247
    .line 248
    if-eqz v1, :cond_a

    .line 249
    .line 250
    new-instance v1, Lapq;

    .line 251
    .line 252
    invoke-direct {v1}, Lapq;-><init>()V

    .line 253
    .line 254
    .line 255
    :goto_4
    return-object v1

    .line 256
    :cond_a
    throw v0

    .line 257
    :cond_b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 258
    .line 259
    const-string v1, "Unreachable"

    .line 260
    .line 261
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    throw v0

    .line 265
    :catchall_0
    invoke-static {}, Lapt;->b()V

    .line 266
    .line 267
    .line 268
    new-instance v0, Lapp;

    .line 269
    .line 270
    invoke-direct {v0}, Lapp;-><init>()V

    .line 271
    .line 272
    .line 273
    return-object v0

    .line 274
    :cond_c
    :goto_5
    sget-object v0, Layx;->a:Ljava/lang/String;

    .line 275
    .line 276
    invoke-static {}, Lapt;->b()V

    .line 277
    .line 278
    .line 279
    const-string v1, "No worker to delegate to."

    .line 280
    .line 281
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 282
    .line 283
    .line 284
    new-instance v0, Lapp;

    .line 285
    .line 286
    invoke-direct {v0}, Lapp;-><init>()V

    .line 287
    .line 288
    .line 289
    return-object v0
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
.end method

.method public final h(Laps;Lbdx;Lawp;Loei;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p4, Layo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Layo;

    .line 7
    .line 8
    iget v1, v0, Layo;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Layo;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Layo;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Layo;-><init>(Landroidx/work/impl/workers/ConstraintTrackingWorker;Loei;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Layo;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p4, Loeq;->a:Loeq;

    .line 28
    .line 29
    iget v1, v0, Layo;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lobr;->k(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lobr;->k(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance p0, Layp;

    .line 52
    .line 53
    const/4 v1, 0x0

    .line 54
    invoke-direct {p0, p1, p2, p3, v1}, Layp;-><init>(Laps;Lbdx;Lawp;Loei;)V

    .line 55
    .line 56
    .line 57
    iput v2, v0, Layo;->c:I

    .line 58
    .line 59
    invoke-static {p0, v0}, Logy;->T(Lofx;Loei;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    if-ne p0, p4, :cond_3

    .line 64
    .line 65
    return-object p4

    .line 66
    :cond_3
    :goto_1
    const-string p1, "delegate: ListenableWork\u2026.cancel()\n        }\n    }"

    .line 67
    .line 68
    invoke-static {p0, p1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    return-object p0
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
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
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
.end method
