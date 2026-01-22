.class public final Likf;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Liox;

.field public final c:Likh;

.field public final d:Lism;

.field public final e:Lips;

.field public final f:Lmaq;

.field public final g:Liod;

.field public final h:Lioj;

.field public final i:Lilm;

.field public final j:Lilm;

.field public final k:I

.field public final l:Limj;

.field public final m:Liib;

.field public final n:Lict;

.field private final o:Liot;

.field private final p:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(Like;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    sget-object v2, Llzj;->a:Llzj;

    .line 9
    .line 10
    new-instance v3, Lilm;

    .line 11
    .line 12
    invoke-direct {v3, v2}, Lilm;-><init>(Ljava/util/concurrent/Executor;)V

    .line 13
    .line 14
    .line 15
    iput-object v3, v0, Likf;->i:Lilm;

    .line 16
    .line 17
    sget-object v2, Llzj;->a:Llzj;

    .line 18
    .line 19
    new-instance v3, Lilm;

    .line 20
    .line 21
    invoke-direct {v3, v2}, Lilm;-><init>(Ljava/util/concurrent/Executor;)V

    .line 22
    .line 23
    .line 24
    iput-object v3, v0, Likf;->j:Lilm;

    .line 25
    .line 26
    new-instance v2, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-direct {v2, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 30
    .line 31
    .line 32
    iput-object v2, v0, Likf;->p:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 33
    .line 34
    iget-object v2, v1, Like;->a:Landroid/content/Context;

    .line 35
    .line 36
    iput-object v2, v0, Likf;->a:Landroid/content/Context;

    .line 37
    .line 38
    invoke-static {v2}, Lipi;->b(Landroid/content/Context;)Lipi;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    iput-object v2, v0, Likf;->g:Liod;

    .line 43
    .line 44
    iget-object v4, v1, Like;->f:Lmaq;

    .line 45
    .line 46
    if-nez v4, :cond_0

    .line 47
    .line 48
    sget-object v4, Limk;->a:Lmar;

    .line 49
    .line 50
    :cond_0
    iput-object v4, v0, Likf;->f:Lmaq;

    .line 51
    .line 52
    sget-object v8, Limm;->a:Limm;

    .line 53
    .line 54
    sget-object v11, Lilg;->a:Lilg;

    .line 55
    .line 56
    iget v5, v1, Like;->g:I

    .line 57
    .line 58
    new-instance v15, Likh;

    .line 59
    .line 60
    invoke-direct {v15, v5}, Likh;-><init>(I)V

    .line 61
    .line 62
    .line 63
    iput-object v15, v0, Likf;->c:Likh;

    .line 64
    .line 65
    new-instance v6, Ljava/io/File;

    .line 66
    .line 67
    iget-object v5, v1, Like;->a:Landroid/content/Context;

    .line 68
    .line 69
    invoke-virtual {v5}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    const-string v7, "superpacks"

    .line 74
    .line 75
    invoke-direct {v6, v5, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    new-instance v5, Lpac;

    .line 79
    .line 80
    invoke-direct {v5, v0}, Lpac;-><init>(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    new-instance v7, Lipa;

    .line 84
    .line 85
    invoke-direct {v7, v2, v5}, Lipa;-><init>(Liod;Lpac;)V

    .line 86
    .line 87
    .line 88
    new-instance v14, Lips;

    .line 89
    .line 90
    move-object v5, v14

    .line 91
    move-object v9, v11

    .line 92
    move-object v10, v15

    .line 93
    invoke-direct/range {v5 .. v10}, Lips;-><init>(Ljava/io/File;Lioh;Limm;Lilg;Likh;)V

    .line 94
    .line 95
    .line 96
    iput-object v14, v0, Likf;->e:Lips;

    .line 97
    .line 98
    iget-object v5, v14, Lips;->b:Ljava/lang/Object;

    .line 99
    .line 100
    const-string v6, "manifests"

    .line 101
    .line 102
    monitor-enter v5

    .line 103
    :try_start_0
    iget-object v7, v14, Lips;->d:Ljava/util/Map;

    .line 104
    .line 105
    invoke-interface {v7, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v7

    .line 109
    if-nez v7, :cond_7

    .line 110
    .line 111
    iget-object v7, v14, Lips;->d:Ljava/util/Map;

    .line 112
    .line 113
    new-instance v8, Liqb;

    .line 114
    .line 115
    const-wide/16 v9, 0x0

    .line 116
    .line 117
    const/4 v12, 0x1

    .line 118
    invoke-direct {v8, v6, v9, v10, v12}, Liqb;-><init>(Ljava/lang/String;JZ)V

    .line 119
    .line 120
    .line 121
    invoke-interface {v7, v6, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    monitor-exit v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 125
    iget-object v5, v1, Like;->j:Liiq;

    .line 126
    .line 127
    if-nez v5, :cond_1

    .line 128
    .line 129
    new-instance v5, Lilw;

    .line 130
    .line 131
    invoke-direct {v5}, Lilw;-><init>()V

    .line 132
    .line 133
    .line 134
    iget-object v6, v1, Like;->i:Llgq;

    .line 135
    .line 136
    invoke-virtual {v5, v6}, Lilw;->e(Llgq;)V

    .line 137
    .line 138
    .line 139
    sget-object v6, Liiq;->b:Lhfc;

    .line 140
    .line 141
    iput-object v6, v5, Lilw;->a:Ljava/lang/Object;

    .line 142
    .line 143
    invoke-virtual {v5}, Lilw;->d()Liiq;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    :cond_1
    iget-object v6, v1, Like;->e:Ljava/util/Map;

    .line 148
    .line 149
    new-instance v7, Liis;

    .line 150
    .line 151
    const/4 v8, 0x0

    .line 152
    invoke-direct {v7, v5, v6, v8}, Liis;-><init>(Liiq;Ljava/util/Map;[B)V

    .line 153
    .line 154
    .line 155
    new-instance v5, Liib;

    .line 156
    .line 157
    invoke-direct {v5, v14, v7}, Liib;-><init>(Lips;Liis;)V

    .line 158
    .line 159
    .line 160
    iput-object v5, v0, Likf;->m:Liib;

    .line 161
    .line 162
    new-instance v5, Lipe;

    .line 163
    .line 164
    invoke-direct {v5, v2}, Lipe;-><init>(Liod;)V

    .line 165
    .line 166
    .line 167
    iput-object v5, v0, Likf;->o:Liot;

    .line 168
    .line 169
    new-instance v6, Lilu;

    .line 170
    .line 171
    iget-object v7, v1, Like;->b:Lilu;

    .line 172
    .line 173
    invoke-direct {v6, v7}, Lilu;-><init>(Lilu;)V

    .line 174
    .line 175
    .line 176
    new-instance v7, Lilu;

    .line 177
    .line 178
    iget-object v9, v1, Like;->c:Lilu;

    .line 179
    .line 180
    invoke-direct {v7, v9}, Lilu;-><init>(Lilu;)V

    .line 181
    .line 182
    .line 183
    new-instance v9, Lilu;

    .line 184
    .line 185
    iget-object v10, v1, Like;->d:Lilu;

    .line 186
    .line 187
    invoke-direct {v9, v10}, Lilu;-><init>(Lilu;)V

    .line 188
    .line 189
    .line 190
    if-nez v4, :cond_2

    .line 191
    .line 192
    new-instance v4, Lnhh;

    .line 193
    .line 194
    invoke-direct {v4, v8, v8}, Lnhh;-><init>([B[B)V

    .line 195
    .line 196
    .line 197
    const-string v10, "superpacks-packs-control-%d"

    .line 198
    .line 199
    invoke-virtual {v4, v10}, Lnhh;->h(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    invoke-static {v4}, Lnhh;->j(Lnhh;)Ljava/util/concurrent/ThreadFactory;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    invoke-static {v4}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    .line 207
    .line 208
    .line 209
    move-result-object v4

    .line 210
    invoke-static {v4}, Lmgb;->B(Ljava/util/concurrent/ExecutorService;)Lmaq;

    .line 211
    .line 212
    .line 213
    move-result-object v4

    .line 214
    :cond_2
    move-object/from16 v17, v4

    .line 215
    .line 216
    iget-object v4, v1, Like;->i:Llgq;

    .line 217
    .line 218
    new-instance v10, Lism;

    .line 219
    .line 220
    move-object v12, v10

    .line 221
    move-object v13, v14

    .line 222
    move-object v8, v14

    .line 223
    move-object v14, v6

    .line 224
    move-object v6, v15

    .line 225
    move-object v15, v7

    .line 226
    move-object/from16 v16, v9

    .line 227
    .line 228
    move-object/from16 v18, v5

    .line 229
    .line 230
    move-object/from16 v19, v6

    .line 231
    .line 232
    move-object/from16 v20, v4

    .line 233
    .line 234
    invoke-direct/range {v12 .. v20}, Lism;-><init>(Lips;Lilu;Lilu;Lilu;Lmaq;Liot;Likh;Llgq;)V

    .line 235
    .line 236
    .line 237
    iput-object v10, v0, Likf;->d:Lism;

    .line 238
    .line 239
    new-instance v4, Lipg;

    .line 240
    .line 241
    invoke-direct {v4, v2}, Lipg;-><init>(Liod;)V

    .line 242
    .line 243
    .line 244
    iput-object v4, v0, Likf;->b:Liox;

    .line 245
    .line 246
    new-instance v4, Lipc;

    .line 247
    .line 248
    invoke-direct {v4, v2}, Lipc;-><init>(Liod;)V

    .line 249
    .line 250
    .line 251
    new-instance v5, Liob;

    .line 252
    .line 253
    invoke-direct {v5, v4}, Liob;-><init>(Lipc;)V

    .line 254
    .line 255
    .line 256
    iput-object v5, v0, Likf;->h:Lioj;

    .line 257
    .line 258
    const/16 v4, 0x20

    .line 259
    .line 260
    iput v4, v0, Likf;->k:I

    .line 261
    .line 262
    new-instance v4, Lict;

    .line 263
    .line 264
    invoke-direct {v4, v8, v11}, Lict;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    iput-object v4, v0, Likf;->n:Lict;

    .line 268
    .line 269
    new-instance v4, Liii;

    .line 270
    .line 271
    invoke-direct {v4, v3}, Liii;-><init>(Lilm;)V

    .line 272
    .line 273
    .line 274
    iget-object v5, v8, Lips;->j:Lilm;

    .line 275
    .line 276
    invoke-interface {v5, v4}, Lilk;->a(Ljava/lang/Object;)V

    .line 277
    .line 278
    .line 279
    move-object v5, v2

    .line 280
    check-cast v5, Lipi;

    .line 281
    .line 282
    iget-object v2, v2, Lipi;->a:Lilm;

    .line 283
    .line 284
    invoke-interface {v2, v4}, Lilk;->a(Ljava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    iget-object v2, v10, Lism;->k:Losh;

    .line 288
    .line 289
    iget-object v2, v2, Losh;->d:Ljava/lang/Object;

    .line 290
    .line 291
    invoke-interface {v2, v4}, Lilk;->a(Ljava/lang/Object;)V

    .line 292
    .line 293
    .line 294
    iget-object v1, v1, Like;->h:Liki;

    .line 295
    .line 296
    if-eqz v1, :cond_3

    .line 297
    .line 298
    invoke-virtual {v3, v1}, Lilm;->a(Ljava/lang/Object;)V

    .line 299
    .line 300
    .line 301
    :cond_3
    iget-object v1, v10, Lism;->l:Lpac;

    .line 302
    .line 303
    invoke-virtual {v1}, Lpac;->n()Ljava/lang/Iterable;

    .line 304
    .line 305
    .line 306
    move-result-object v1

    .line 307
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    :cond_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 312
    .line 313
    .line 314
    move-result v2

    .line 315
    if-eqz v2, :cond_5

    .line 316
    .line 317
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    move-result-object v2

    .line 321
    check-cast v2, Linj;

    .line 322
    .line 323
    instance-of v3, v2, Livf;

    .line 324
    .line 325
    if-eqz v3, :cond_4

    .line 326
    .line 327
    move-object v8, v2

    .line 328
    check-cast v8, Livf;

    .line 329
    .line 330
    goto :goto_0

    .line 331
    :cond_5
    const/4 v8, 0x0

    .line 332
    :goto_0
    if-eqz v8, :cond_6

    .line 333
    .line 334
    iget-object v1, v8, Livf;->b:Lidq;

    .line 335
    .line 336
    iget-object v2, v0, Likf;->n:Lict;

    .line 337
    .line 338
    iget-object v3, v0, Likf;->m:Liib;

    .line 339
    .line 340
    new-instance v4, Lijc;

    .line 341
    .line 342
    invoke-direct {v4, v1, v2, v3}, Lijc;-><init>(Lidq;Lict;Liib;)V

    .line 343
    .line 344
    .line 345
    goto :goto_1

    .line 346
    :cond_6
    sget-object v4, Limj;->c:Limj;

    .line 347
    .line 348
    :goto_1
    iput-object v4, v0, Likf;->l:Limj;

    .line 349
    .line 350
    return-void

    .line 351
    :cond_7
    :try_start_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 352
    .line 353
    const-string v1, "Namespace is already registered: "

    .line 354
    .line 355
    invoke-static {v6, v1}, La;->aq(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v1

    .line 359
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 360
    .line 361
    .line 362
    throw v0

    .line 363
    :catchall_0
    move-exception v0

    .line 364
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 365
    throw v0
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

.method public static d(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "-manifest"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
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
.method public final a(Ljava/lang/String;ILjava/lang/String;)Lijj;
    .locals 10

    .line 1
    const-string v0, "getSuperpackManifest"

    .line 2
    .line 3
    const-string v1, "com/google/android/libraries/micore/superpacks/Superpacks"

    .line 4
    .line 5
    const-string v2, "Superpacks.java"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-ltz p2, :cond_0

    .line 9
    .line 10
    :try_start_0
    iget-object v4, p0, Likf;->m:Liib;

    .line 11
    .line 12
    invoke-virtual {v4, p1, p2}, Liib;->a(Ljava/lang/String;I)Lijj;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-nez v3, :cond_0

    .line 17
    .line 18
    sget-object v4, Lilj;->a:Llph;

    .line 19
    .line 20
    invoke-virtual {v4}, Llns;->h()Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    check-cast v4, Llpe;

    .line 25
    .line 26
    const/16 v5, 0x77b

    .line 27
    .line 28
    invoke-interface {v4, v1, v0, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    check-cast v4, Llpe;

    .line 33
    .line 34
    const-string v5, "Manifest for %s is not available, version: %d"

    .line 35
    .line 36
    invoke-interface {v4, v5, p1, p2}, Llpe;->E(Ljava/lang/String;Ljava/lang/Object;I)V
    :try_end_0
    .catch Liiv; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catch_0
    move-exception v4

    .line 41
    move-object v8, v4

    .line 42
    sget-object v4, Lilj;->a:Llph;

    .line 43
    .line 44
    invoke-virtual {v4}, Llns;->h()Lloq;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    check-cast v4, Llpe;

    .line 49
    .line 50
    invoke-interface {v4, v8}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    check-cast v4, Llpe;

    .line 55
    .line 56
    const/16 v5, 0x783

    .line 57
    .line 58
    invoke-interface {v4, v1, v0, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Llpe;

    .line 63
    .line 64
    const-string v1, "Failed to parse manifest for %s, version: %d"

    .line 65
    .line 66
    invoke-interface {v0, v1, p1, p2}, Llpe;->E(Ljava/lang/String;Ljava/lang/Object;I)V

    .line 67
    .line 68
    .line 69
    iget-object p0, p0, Likf;->j:Lilm;

    .line 70
    .line 71
    new-instance v0, Likb;

    .line 72
    .line 73
    const/4 v9, 0x1

    .line 74
    move-object v4, v0

    .line 75
    move-object v5, p1

    .line 76
    move v6, p2

    .line 77
    move-object v7, p3

    .line 78
    invoke-direct/range {v4 .. v9}, Likb;-><init>(Ljava/lang/String;ILjava/lang/String;Liiv;I)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v0}, Lilm;->c(Lihn;)V

    .line 82
    .line 83
    .line 84
    :cond_0
    :goto_0
    return-object v3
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

.method public final b(Ljava/lang/String;)Lman;
    .locals 5

    .line 1
    sget-object v0, Lilj;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "release"

    .line 8
    .line 9
    const/16 v2, 0x402

    .line 10
    .line 11
    const-string v3, "com/google/android/libraries/micore/superpacks/Superpacks"

    .line 12
    .line 13
    const-string v4, "Superpacks.java"

    .line 14
    .line 15
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Llpe;

    .line 20
    .line 21
    const-string v1, "Releasing superpack %s"

    .line 22
    .line 23
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    new-instance v0, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 29
    .line 30
    .line 31
    :try_start_0
    iget-object v1, p0, Likf;->d:Lism;

    .line 32
    .line 33
    iget-object v2, p0, Likf;->b:Liox;

    .line 34
    .line 35
    invoke-interface {v2, p1}, Liox;->c(Ljava/lang/String;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-static {v2}, Lilz;->c(Ljava/util/Collection;)Ljava/util/Set;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v1, p1, v2}, Lism;->a(Ljava/lang/String;Ljava/util/Set;)Lman;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :catch_0
    move-exception v1

    .line 52
    invoke-static {v1}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    :goto_0
    iget-object v1, p0, Likf;->d:Lism;

    .line 60
    .line 61
    invoke-static {p1}, Likf;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-static {}, Ljava/util/Collections;->emptySet()Ljava/util/Set;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {v1, v2, v3}, Lism;->a(Ljava/lang/String;Ljava/util/Set;)Lman;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    if-eqz v1, :cond_0

    .line 81
    .line 82
    const/4 p0, 0x0

    .line 83
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    goto :goto_1

    .line 88
    :cond_0
    invoke-static {v0}, Lmgb;->S(Ljava/lang/Iterable;)Lngw;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    new-instance v2, Lijm;

    .line 93
    .line 94
    invoke-direct {v2, p0, v0, p1}, Lijm;-><init>(Likf;Ljava/util/List;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    iget-object p0, p0, Likf;->f:Lmaq;

    .line 98
    .line 99
    invoke-virtual {v1, v2, p0}, Lngw;->a(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    :goto_1
    return-object p0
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
.end method

.method public final c(Ljava/util/Collection;)Lman;
    .locals 1

    .line 1
    new-instance v0, Lijx;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lijx;-><init>(Likf;Ljava/util/Collection;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Likf;->f:Lmaq;

    .line 7
    .line 8
    invoke-static {v0, p0}, Lmgb;->N(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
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

.method public final e(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Likf;->m:Liib;

    .line 7
    .line 8
    iget-object v1, v1, Liib;->b:Ljava/util/concurrent/locks/ReentrantLock;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 11
    .line 12
    .line 13
    :try_start_0
    check-cast p2, Llgq;

    .line 14
    .line 15
    invoke-virtual {p2}, Llgq;->D()Llnr;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_3

    .line 24
    .line 25
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lilz;

    .line 30
    .line 31
    invoke-virtual {v1}, Lilz;->a()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    const-string v3, "openPacks"

    .line 36
    .line 37
    invoke-virtual {p0, p1, v2, v3}, Likf;->a(Ljava/lang/String;ILjava/lang/String;)Lijj;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    if-eqz v2, :cond_2

    .line 42
    .line 43
    invoke-virtual {v1}, Lilz;->b()Lily;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    check-cast v3, Likq;

    .line 48
    .line 49
    iget-object v3, v3, Likq;->b:Ljava/lang/String;

    .line 50
    .line 51
    move-object v4, v2

    .line 52
    check-cast v4, Lihw;

    .line 53
    .line 54
    iget-object v4, v4, Lihw;->c:Llgy;

    .line 55
    .line 56
    invoke-virtual {v4, v3}, Llgy;->containsKey(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-nez v4, :cond_1

    .line 61
    .line 62
    move-object v4, v2

    .line 63
    check-cast v4, Lihw;

    .line 64
    .line 65
    iget-object v4, v4, Lihw;->c:Llgy;

    .line 66
    .line 67
    invoke-static {v3}, Lino;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-virtual {v4, v3}, Llgy;->containsKey(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_0

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_0
    new-instance p1, Lilp;

    .line 79
    .line 80
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    new-instance v0, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    const-string v1, "The manifest does not contain "

    .line 90
    .line 91
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    invoke-direct {p1, p2}, Lilp;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    throw p1

    .line 105
    :cond_1
    :goto_1
    invoke-virtual {v1}, Lilz;->b()Lily;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-virtual {v2, v1}, Lijj;->g(Lily;)Lino;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_2
    new-instance p1, Lilp;

    .line 118
    .line 119
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    new-instance v0, Ljava/lang/StringBuilder;

    .line 124
    .line 125
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 126
    .line 127
    .line 128
    const-string v1, "A manifest could not be found for "

    .line 129
    .line 130
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p2

    .line 140
    invoke-direct {p1, p2}, Lilp;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    throw p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 144
    :cond_3
    iget-object p0, p0, Likf;->m:Liib;

    .line 145
    .line 146
    iget-object p0, p0, Liib;->b:Ljava/util/concurrent/locks/ReentrantLock;

    .line 147
    .line 148
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 149
    .line 150
    .line 151
    return-object v0

    .line 152
    :catchall_0
    move-exception p1

    .line 153
    iget-object p0, p0, Likf;->m:Liib;

    .line 154
    .line 155
    iget-object p0, p0, Liib;->b:Ljava/util/concurrent/locks/ReentrantLock;

    .line 156
    .line 157
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 158
    .line 159
    .line 160
    throw p1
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
.end method

.method public final f()Ljava/util/Set;
    .locals 5

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Likf;->o:Liot;

    .line 7
    .line 8
    invoke-interface {v1}, Liot;->a()Ljava/util/Collection;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Ljava/lang/String;

    .line 27
    .line 28
    const-string v3, "-manifest"

    .line 29
    .line 30
    const-string v4, ""

    .line 31
    .line 32
    invoke-virtual {v2, v3, v4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-interface {v0, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object v1, p0, Likf;->b:Liox;

    .line 41
    .line 42
    invoke-interface {v1}, Liox;->b()Ljava/util/Collection;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-interface {v0, v1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 47
    .line 48
    .line 49
    iget-object v1, p0, Likf;->m:Liib;

    .line 50
    .line 51
    new-instance v2, Ljava/util/HashSet;

    .line 52
    .line 53
    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 54
    .line 55
    .line 56
    new-instance v3, Lihz;

    .line 57
    .line 58
    const/4 v4, 0x1

    .line 59
    invoke-direct {v3, v2, v4}, Lihz;-><init>(Ljava/util/HashSet;I)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1, v3}, Liib;->e(Lihn;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v0, v2}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 66
    .line 67
    .line 68
    iget-object p0, p0, Likf;->h:Lioj;

    .line 69
    .line 70
    invoke-interface {p0}, Lioj;->b()Ljava/util/Collection;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_1

    .line 83
    .line 84
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Linc;

    .line 89
    .line 90
    invoke-virtual {v1}, Linc;->b()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_1
    return-object v0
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
.end method

.method public final g()V
    .locals 2

    .line 1
    iget-object v0, p0, Likf;->p:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object p0, p0, Likf;->g:Liod;

    .line 12
    .line 13
    invoke-interface {p0}, Liod;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 14
    .line 15
    .line 16
    return-void
    .line 17
    .line 18
.end method

.method public final h(Ljava/lang/String;Likz;)V
    .locals 5

    .line 1
    sget-object v0, Lilj;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "setBaseDownloadPriority"

    .line 8
    .line 9
    const/16 v2, 0x153

    .line 10
    .line 11
    const-string v3, "com/google/android/libraries/micore/superpacks/Superpacks"

    .line 12
    .line 13
    const-string v4, "Superpacks.java"

    .line 14
    .line 15
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Llpe;

    .line 20
    .line 21
    const-string v1, "Setting base download priority for %s to %s"

    .line 22
    .line 23
    invoke-interface {v0, v1, p1, p2}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Likf;->d:Lism;

    .line 27
    .line 28
    iget-object p0, p0, Lism;->h:Ljava/util/Map;

    .line 29
    .line 30
    invoke-interface {p0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    return-void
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

.method public final i(Ljava/lang/String;I)V
    .locals 5

    .line 1
    sget-object v0, Lilj;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "setGcBehavior"

    .line 8
    .line 9
    const/16 v2, 0x145

    .line 10
    .line 11
    const-string v3, "com/google/android/libraries/micore/superpacks/Superpacks"

    .line 12
    .line 13
    const-string v4, "Superpacks.java"

    .line 14
    .line 15
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Llpe;

    .line 20
    .line 21
    invoke-static {p2}, Lina;->f(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v2, "Setting GC behavior for %s: %s"

    .line 26
    .line 27
    invoke-interface {v0, v2, p1, v1}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, Likf;->c:Likh;

    .line 31
    .line 32
    invoke-virtual {p0, p1, p2}, Likh;->f(Ljava/lang/String;I)V

    .line 33
    .line 34
    .line 35
    return-void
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

.method public final j(Ljava/lang/String;J)V
    .locals 7

    .line 1
    sget-object v0, Lilj;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "Superpacks.java"

    .line 8
    .line 9
    const-string v2, "com/google/android/libraries/micore/superpacks/Superpacks"

    .line 10
    .line 11
    const-string v3, "setQuota"

    .line 12
    .line 13
    const/16 v4, 0x13a

    .line 14
    .line 15
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Llpe;

    .line 20
    .line 21
    invoke-static {p2, p3}, Lina;->i(J)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v2, "Setting quota for %s to %s"

    .line 26
    .line 27
    invoke-interface {v0, v2, p1, v1}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    const-wide/16 v0, 0x0

    .line 31
    .line 32
    cmp-long v0, p2, v0

    .line 33
    .line 34
    if-ltz v0, :cond_2

    .line 35
    .line 36
    iget-object p0, p0, Likf;->e:Lips;

    .line 37
    .line 38
    iget-object v0, p0, Lips;->b:Ljava/lang/Object;

    .line 39
    .line 40
    monitor-enter v0

    .line 41
    :try_start_0
    iget-object v1, p0, Lips;->d:Ljava/util/Map;

    .line 42
    .line 43
    invoke-interface {v1, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_1

    .line 48
    .line 49
    iget-object p0, p0, Lips;->d:Ljava/util/Map;

    .line 50
    .line 51
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    check-cast p0, Liqb;

    .line 56
    .line 57
    iget-wide v1, p0, Liqb;->b:J

    .line 58
    .line 59
    cmp-long p0, v1, p2

    .line 60
    .line 61
    if-eqz p0, :cond_0

    .line 62
    .line 63
    sget-object p0, Lilj;->a:Llph;

    .line 64
    .line 65
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    check-cast p0, Llpe;

    .line 70
    .line 71
    const-string v3, "com/google/android/libraries/micore/superpacks/gc/FileManager"

    .line 72
    .line 73
    const-string v4, "registerNamespace"

    .line 74
    .line 75
    const-string v5, "FileManager.java"

    .line 76
    .line 77
    const/16 v6, 0xd7

    .line 78
    .line 79
    invoke-interface {p0, v3, v4, v6, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    check-cast p0, Llpe;

    .line 84
    .line 85
    const-string v3, "Namespace %s is already registered with different quota!(%s instead of the requested %s). The new quota will be ignored as this operation is not yet supported"

    .line 86
    .line 87
    invoke-static {v1, v2}, Lina;->i(J)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-static {p2, p3}, Lina;->i(J)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    invoke-interface {p0, v3, p1, v1, p2}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_0
    monitor-exit v0

    .line 99
    return-void

    .line 100
    :cond_1
    iget-object p0, p0, Lips;->d:Ljava/util/Map;

    .line 101
    .line 102
    new-instance v1, Liqb;

    .line 103
    .line 104
    const/4 v2, 0x0

    .line 105
    invoke-direct {v1, p1, p2, p3, v2}, Liqb;-><init>(Ljava/lang/String;JZ)V

    .line 106
    .line 107
    .line 108
    invoke-interface {p0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    monitor-exit v0

    .line 112
    return-void

    .line 113
    :catchall_0
    move-exception p0

    .line 114
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 115
    throw p0

    .line 116
    :cond_2
    const-string p0, "Quota must be larger or equal than zero, value: "

    .line 117
    .line 118
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 119
    .line 120
    invoke-static {p2, p3, p0}, La;->as(JLjava/lang/String;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    throw p1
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
.end method

.method public final k(Ljava/lang/String;Ljava/util/List;)V
    .locals 0

    .line 1
    iget-object p0, p0, Likf;->c:Likh;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Likh;->c(Ljava/lang/String;)Lija;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget-object p1, Lija;->a:Lija;

    .line 8
    .line 9
    if-ne p0, p1, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Lino;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    :goto_1
    return-void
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
