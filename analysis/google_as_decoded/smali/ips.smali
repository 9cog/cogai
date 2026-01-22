.class public final Lips;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Limj;


# static fields
.field static final a:Lkzk;

.field public static final synthetic o:I

.field private static final p:J


# instance fields
.field public final b:Ljava/lang/Object;

.field public final d:Ljava/util/Map;

.field public final e:Lioh;

.field public final f:Limm;

.field public final g:Lilg;

.field public final h:Ljava/io/File;

.field public final i:Lipv;

.field public final j:Lilm;

.field public final k:Ljava/util/Map;

.field public final l:J

.field public m:J

.field final n:Likh;

.field private final q:Lilf;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lipn;

    .line 2
    .line 3
    invoke-direct {v0}, Lipn;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lips;->a:Lkzk;

    .line 7
    .line 8
    sget-object v0, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    const-wide/16 v1, 0x2

    .line 11
    .line 12
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    sput-wide v0, Lips;->p:J

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>(Ljava/io/File;Lioh;Limm;Lilg;Likh;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
    iput-object v0, p0, Lips;->b:Ljava/lang/Object;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lips;->d:Ljava/util/Map;

    .line 17
    .line 18
    new-instance v0, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lips;->k:Ljava/util/Map;

    .line 24
    .line 25
    sget-wide v0, Lips;->p:J

    .line 26
    .line 27
    iput-wide v0, p0, Lips;->l:J

    .line 28
    .line 29
    iput-object p3, p0, Lips;->f:Limm;

    .line 30
    .line 31
    iput-object p4, p0, Lips;->g:Lilg;

    .line 32
    .line 33
    iput-object p1, p0, Lips;->h:Ljava/io/File;

    .line 34
    .line 35
    iput-object p2, p0, Lips;->e:Lioh;

    .line 36
    .line 37
    iput-object p5, p0, Lips;->n:Likh;

    .line 38
    .line 39
    sget-object p2, Llzj;->a:Llzj;

    .line 40
    .line 41
    new-instance p3, Lilm;

    .line 42
    .line 43
    invoke-direct {p3, p2}, Lilm;-><init>(Ljava/util/concurrent/Executor;)V

    .line 44
    .line 45
    .line 46
    iput-object p3, p0, Lips;->j:Lilm;

    .line 47
    .line 48
    new-instance p2, Lpac;

    .line 49
    .line 50
    const/4 p3, 0x0

    .line 51
    invoke-direct {p2, p0, p3}, Lpac;-><init>(Ljava/lang/Object;[B)V

    .line 52
    .line 53
    .line 54
    new-instance p3, Lipm;

    .line 55
    .line 56
    invoke-direct {p3}, Lipm;-><init>()V

    .line 57
    .line 58
    .line 59
    new-instance p5, Lipv;

    .line 60
    .line 61
    invoke-direct {p5, p2, p3}, Lipv;-><init>(Lpac;Lkza;)V

    .line 62
    .line 63
    .line 64
    iput-object p5, p0, Lips;->i:Lipv;

    .line 65
    .line 66
    new-instance p2, Lilf;

    .line 67
    .line 68
    invoke-direct {p2, p1, p4}, Lilf;-><init>(Ljava/io/File;Lilg;)V

    .line 69
    .line 70
    .line 71
    iput-object p2, p0, Lips;->q:Lilf;

    .line 72
    .line 73
    return-void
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
.end method

.method private static u(Liqc;)Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Lkzh;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lkzh;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "reserved all"

    .line 9
    .line 10
    invoke-virtual {p0}, Liqc;->a()J

    .line 11
    .line 12
    .line 13
    move-result-wide v2

    .line 14
    invoke-virtual {v0, v1, v2, v3}, Lkzh;->f(Ljava/lang/String;J)V

    .line 15
    .line 16
    .line 17
    const-string v1, "reserved ns"

    .line 18
    .line 19
    invoke-virtual {p0}, Liqc;->b()J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    invoke-virtual {v0, v1, v2, v3}, Lkzh;->f(Ljava/lang/String;J)V

    .line 24
    .line 25
    .line 26
    const-string v1, "used all"

    .line 27
    .line 28
    invoke-virtual {p0}, Liqc;->c()J

    .line 29
    .line 30
    .line 31
    move-result-wide v2

    .line 32
    invoke-virtual {v0, v1, v2, v3}, Lkzh;->f(Ljava/lang/String;J)V

    .line 33
    .line 34
    .line 35
    const-string v1, "used ns"

    .line 36
    .line 37
    invoke-virtual {p0}, Liqc;->d()J

    .line 38
    .line 39
    .line 40
    move-result-wide v2

    .line 41
    invoke-virtual {v0, v1, v2, v3}, Lkzh;->f(Ljava/lang/String;J)V

    .line 42
    .line 43
    .line 44
    const-string v1, "cum. used"

    .line 45
    .line 46
    iget-wide v2, p0, Liqc;->h:J

    .line 47
    .line 48
    invoke-virtual {v0, v1, v2, v3}, Lkzh;->f(Ljava/lang/String;J)V

    .line 49
    .line 50
    .line 51
    const-string v1, "cum. deleted"

    .line 52
    .line 53
    iget-wide v2, p0, Liqc;->i:J

    .line 54
    .line 55
    invoke-virtual {v0, v1, v2, v3}, Lkzh;->f(Ljava/lang/String;J)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Lkzh;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method


# virtual methods
.method public final a(Lily;)I
    .locals 0

    .line 1
    iget-object p0, p0, Lips;->e:Lioh;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lioh;->a(Lily;)Liog;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Linz;

    .line 8
    .line 9
    iget p0, p0, Linz;->g:I

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-static {p1, p0}, Ljava/lang/Math;->max(II)I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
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

.method public final b(Ljava/lang/String;)Likz;
    .locals 1

    .line 1
    iget-object v0, p0, Lips;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Lips;->k:Ljava/util/Map;

    .line 5
    .line 6
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Likz;

    .line 11
    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    sget-object p0, Likz;->a:Likz;

    .line 15
    .line 16
    :cond_0
    monitor-exit v0

    .line 17
    return-object p0

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw p0
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final c(Lily;)Linc;
    .locals 0

    .line 1
    iget-object p0, p0, Lips;->e:Lioh;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lioh;->a(Lily;)Liog;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Linz;

    .line 8
    .line 9
    iget-object p0, p0, Linz;->a:Linc;

    .line 10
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

.method public final e(Ljava/lang/String;)Liqb;
    .locals 0

    .line 1
    iget-object p0, p0, Lips;->d:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Liqb;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const-string p0, "Namespace is not registered: "

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 19
    .line 20
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1
    .line 24
    .line 25
.end method

.method public final f(Lily;)Ljava/io/File;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lips;->g(Lily;)Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/io/File;->mkdirs()Z

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_0
    new-instance p0, Ljava/io/IOException;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const-string v0, "Failed to make directories for path: "

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p0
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
.end method

.method public final g(Lily;)Ljava/io/File;
    .locals 2

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-virtual {p1}, Lily;->b()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0, v1}, Lips;->h(Ljava/lang/String;)Ljava/io/File;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p1}, Lily;->a()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-direct {v0, p0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object v0
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final h(Ljava/lang/String;)Ljava/io/File;
    .locals 1

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    iget-object p0, p0, Lips;->h:Ljava/io/File;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final i(Lily;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lips;->e:Lioh;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lioh;->a(Lily;)Liog;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Linz;

    .line 8
    .line 9
    iget-object p0, p0, Linz;->f:Ljava/lang/String;

    .line 10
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

.method public final j(Lily;)Ljava/lang/String;
    .locals 4

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Lips;->i(Lily;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p0

    .line 6
    :catch_0
    move-exception p0

    .line 7
    sget-object v0, Lilj;->a:Llph;

    .line 8
    .line 9
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Llpe;

    .line 14
    .line 15
    invoke-interface {v0, p0}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Llpe;

    .line 20
    .line 21
    const-string v0, "getSourceOrLog"

    .line 22
    .line 23
    const/16 v1, 0x1e5

    .line 24
    .line 25
    const-string v2, "com/google/android/libraries/micore/superpacks/gc/FileManager"

    .line 26
    .line 27
    const-string v3, "FileManager.java"

    .line 28
    .line 29
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Llpe;

    .line 34
    .line 35
    invoke-virtual {p1}, Lily;->e()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const-string v0, "Failed to get source for %s"

    .line 40
    .line 41
    invoke-interface {p0, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    const/4 p0, 0x0

    .line 45
    return-object p0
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
.end method

.method public final k(Ljava/lang/String;JZ)Ljava/util/List;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lips;->d:Ljava/util/Map;

    .line 6
    .line 7
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    check-cast v2, Liqb;

    .line 12
    .line 13
    const-string v3, "com/google/android/libraries/micore/superpacks/gc/FileManager"

    .line 14
    .line 15
    const-string v4, "FileManager.java"

    .line 16
    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    sget-object v0, Lilj;->a:Llph;

    .line 20
    .line 21
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Llpe;

    .line 26
    .line 27
    const-string v2, "findGcCandidates"

    .line 28
    .line 29
    const/16 v5, 0x3cb

    .line 30
    .line 31
    invoke-interface {v0, v3, v2, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Llpe;

    .line 36
    .line 37
    const-string v2, "Skipping unregistered directory found during GC: %s"

    .line 38
    .line 39
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    return-object v0

    .line 47
    :cond_0
    iget-boolean v2, v2, Liqb;->c:Z

    .line 48
    .line 49
    if-eqz v2, :cond_1

    .line 50
    .line 51
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    return-object v0

    .line 56
    :cond_1
    invoke-virtual/range {p0 .. p1}, Lips;->h(Ljava/lang/String;)Ljava/io/File;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-static {v2}, Lilg;->e(Ljava/io/File;)Ljava/util/List;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    new-instance v5, Ljava/util/ArrayList;

    .line 65
    .line 66
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    if-eqz v6, :cond_2

    .line 82
    .line 83
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    check-cast v6, Ljava/io/File;

    .line 88
    .line 89
    invoke-virtual {v6}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    sget v7, Lily;->c:I

    .line 94
    .line 95
    new-instance v7, Likq;

    .line 96
    .line 97
    invoke-direct {v7, v1, v6}, Likq;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-interface {v5, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_2
    iget-object v2, v0, Lips;->n:Likh;

    .line 105
    .line 106
    invoke-virtual {v2, v1}, Likh;->e(Ljava/lang/String;)Likg;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    iget-object v1, v1, Likg;->c:Lija;

    .line 111
    .line 112
    sget-object v1, Llmi;->a:Llmi;

    .line 113
    .line 114
    new-instance v2, Ljava/util/LinkedList;

    .line 115
    .line 116
    invoke-direct {v2}, Ljava/util/LinkedList;-><init>()V

    .line 117
    .line 118
    .line 119
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 120
    .line 121
    .line 122
    move-result v6

    .line 123
    const/4 v8, 0x0

    .line 124
    :goto_1
    if-ge v8, v6, :cond_7

    .line 125
    .line 126
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v9

    .line 130
    check-cast v9, Lily;

    .line 131
    .line 132
    invoke-interface {v1, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v10

    .line 136
    if-eqz v10, :cond_3

    .line 137
    .line 138
    goto :goto_3

    .line 139
    :cond_3
    invoke-virtual {v0, v9}, Lips;->g(Lily;)Ljava/io/File;

    .line 140
    .line 141
    .line 142
    move-result-object v10

    .line 143
    iget-object v11, v0, Lips;->i:Lipv;

    .line 144
    .line 145
    invoke-virtual {v11, v10}, Lipv;->b(Ljava/io/File;)Z

    .line 146
    .line 147
    .line 148
    move-result v11

    .line 149
    if-nez v11, :cond_6

    .line 150
    .line 151
    iget-object v11, v0, Lips;->n:Likh;

    .line 152
    .line 153
    invoke-virtual {v9}, Lily;->b()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v12

    .line 157
    invoke-virtual {v11, v12}, Likh;->a(Ljava/lang/String;)I

    .line 158
    .line 159
    .line 160
    move-result v11

    .line 161
    if-eqz p4, :cond_4

    .line 162
    .line 163
    const/4 v12, 0x2

    .line 164
    if-ne v11, v12, :cond_6

    .line 165
    .line 166
    :cond_4
    iget-object v11, v0, Lips;->e:Lioh;

    .line 167
    .line 168
    invoke-interface {v11, v9}, Lioh;->a(Lily;)Liog;

    .line 169
    .line 170
    .line 171
    move-result-object v11

    .line 172
    check-cast v11, Linz;

    .line 173
    .line 174
    iget v12, v11, Linz;->d:I

    .line 175
    .line 176
    if-nez v12, :cond_6

    .line 177
    .line 178
    iget-wide v11, v11, Linz;->e:J

    .line 179
    .line 180
    invoke-virtual {v10}, Ljava/io/File;->lastModified()J

    .line 181
    .line 182
    .line 183
    move-result-wide v13

    .line 184
    invoke-static {v11, v12, v13, v14}, Ljava/lang/Math;->max(JJ)J

    .line 185
    .line 186
    .line 187
    move-result-wide v15

    .line 188
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 189
    .line 190
    .line 191
    move-result-wide v17

    .line 192
    sub-long v17, v17, v15

    .line 193
    .line 194
    cmp-long v10, v17, p2

    .line 195
    .line 196
    if-ltz v10, :cond_5

    .line 197
    .line 198
    const/4 v10, 0x1

    .line 199
    move/from16 v19, v10

    .line 200
    .line 201
    goto :goto_2

    .line 202
    :cond_5
    const/16 v19, 0x0

    .line 203
    .line 204
    :goto_2
    sget-object v10, Lilj;->a:Llph;

    .line 205
    .line 206
    invoke-virtual {v10}, Llpf;->l()Lloq;

    .line 207
    .line 208
    .line 209
    move-result-object v10

    .line 210
    const-string v15, "shouldBeGarbageCollected"

    .line 211
    .line 212
    const/16 v7, 0x42e

    .line 213
    .line 214
    invoke-interface {v10, v3, v15, v7, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 215
    .line 216
    .line 217
    move-result-object v7

    .line 218
    move-object v10, v7

    .line 219
    check-cast v10, Llpe;

    .line 220
    .line 221
    invoke-static {v11, v12}, Lina;->e(J)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v7

    .line 225
    invoke-static {v13, v14}, Lina;->e(J)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v14

    .line 229
    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 230
    .line 231
    .line 232
    move-result-object v15

    .line 233
    invoke-static/range {p2 .. p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 234
    .line 235
    .line 236
    move-result-object v16

    .line 237
    invoke-static/range {v19 .. v19}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 238
    .line 239
    .line 240
    move-result-object v17

    .line 241
    const-string v11, "GC candidate: %s, last access: %s, modified: %s, age: %d, ttl: %d, delete: %b"

    .line 242
    .line 243
    move-object v12, v9

    .line 244
    move-object v13, v7

    .line 245
    invoke-interface/range {v10 .. v17}, Llpe;->N(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    if-eqz v19, :cond_6

    .line 249
    .line 250
    :goto_3
    invoke-interface {v2, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    :cond_6
    add-int/lit8 v8, v8, 0x1

    .line 254
    .line 255
    goto/16 :goto_1

    .line 256
    .line 257
    :cond_7
    invoke-static {v2}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    return-object v0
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
.end method

.method public final l(Ljava/lang/String;Lkzk;)Ljava/util/Map;
    .locals 6

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lips;->h(Ljava/lang/String;)Ljava/io/File;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-static {v1}, Lilg;->e(Ljava/io/File;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Ljava/io/File;

    .line 35
    .line 36
    new-instance v3, Ljgx;

    .line 37
    .line 38
    invoke-direct {v3}, Ljgx;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    sget v5, Lily;->c:I

    .line 46
    .line 47
    new-instance v5, Likq;

    .line 48
    .line 49
    invoke-direct {v5, p1, v4}, Likq;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    iput-object v5, v3, Ljgx;->b:Ljava/lang/Object;

    .line 53
    .line 54
    iput-object v2, v3, Ljgx;->e:Ljava/lang/Object;

    .line 55
    .line 56
    invoke-virtual {p0, p1}, Lips;->b(Ljava/lang/String;)Likz;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    iput-object v2, v3, Ljgx;->a:Ljava/lang/Object;

    .line 61
    .line 62
    iget-object v2, p0, Lips;->e:Lioh;

    .line 63
    .line 64
    iput-object v2, v3, Ljgx;->d:Ljava/lang/Object;

    .line 65
    .line 66
    iget-object v2, p0, Lips;->g:Lilg;

    .line 67
    .line 68
    iput-object v2, v3, Ljgx;->c:Ljava/lang/Object;

    .line 69
    .line 70
    invoke-virtual {v3}, Ljgx;->a()Lipk;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    iget-object v3, v2, Lipk;->a:Lily;

    .line 75
    .line 76
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_0
    iget-object v1, p0, Lips;->e:Lioh;

    .line 81
    .line 82
    check-cast v1, Lipa;

    .line 83
    .line 84
    invoke-virtual {v1, p1}, Lipa;->d(Ljava/lang/String;)Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-eqz v2, :cond_2

    .line 97
    .line 98
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    check-cast v2, Liog;

    .line 103
    .line 104
    invoke-virtual {v2}, Liog;->b()I

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    invoke-interface {p2, v3}, Lkzk;->a(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    if-eqz v3, :cond_1

    .line 117
    .line 118
    invoke-virtual {v2}, Liog;->f()Lily;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    new-instance v4, Ljgx;

    .line 123
    .line 124
    invoke-direct {v4}, Ljgx;-><init>()V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0, v3}, Lips;->g(Lily;)Ljava/io/File;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    iput-object v5, v4, Ljgx;->e:Ljava/lang/Object;

    .line 132
    .line 133
    iput-object v3, v4, Ljgx;->b:Ljava/lang/Object;

    .line 134
    .line 135
    invoke-virtual {p0, p1}, Lips;->b(Ljava/lang/String;)Likz;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    iput-object v5, v4, Ljgx;->a:Ljava/lang/Object;

    .line 140
    .line 141
    iput-object v2, v4, Ljgx;->f:Ljava/lang/Object;

    .line 142
    .line 143
    iget-object v2, p0, Lips;->g:Lilg;

    .line 144
    .line 145
    iput-object v2, v4, Ljgx;->c:Ljava/lang/Object;

    .line 146
    .line 147
    invoke-virtual {v4}, Ljgx;->a()Lipk;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_2
    return-object v0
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

.method public final m(Lily;Z)V
    .locals 1

    .line 1
    sget-object v0, Lits;->i:Lits;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lips;->n(Lily;ZLits;)V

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

.method public final n(Lily;ZLits;)V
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
    const-string v1, "FileManager.java"

    .line 8
    .line 9
    const-string v2, "com/google/android/libraries/micore/superpacks/gc/FileManager"

    .line 10
    .line 11
    const-string v3, "release"

    .line 12
    .line 13
    const/16 v4, 0x21f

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
    const-string v1, "Releasing file %s, delete: %b"

    .line 22
    .line 23
    invoke-interface {v0, v1, p1, p2}, Llpe;->H(Ljava/lang/String;Ljava/lang/Object;Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1}, Lips;->g(Lily;)Ljava/io/File;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lips;->b:Ljava/lang/Object;

    .line 31
    .line 32
    monitor-enter v1

    .line 33
    if-eqz p2, :cond_1

    .line 34
    .line 35
    :try_start_0
    iget-object p2, p0, Lips;->i:Lipv;

    .line 36
    .line 37
    invoke-virtual {p2, v0}, Lipv;->b(Ljava/io/File;)Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-nez p2, :cond_0

    .line 42
    .line 43
    const/4 p2, 0x1

    .line 44
    invoke-virtual {p0, p1, p3, p2}, Lips;->r(Lily;Lits;Z)Z

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    sget-object p2, Lilj;->a:Llph;

    .line 49
    .line 50
    invoke-virtual {p2}, Llpf;->m()Lloq;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    const-string p3, "com/google/android/libraries/micore/superpacks/gc/FileManager"

    .line 55
    .line 56
    const-string v2, "release"

    .line 57
    .line 58
    const-string v3, "FileManager.java"

    .line 59
    .line 60
    const/16 v4, 0x227

    .line 61
    .line 62
    invoke-interface {p2, p3, v2, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    check-cast p2, Llpe;

    .line 67
    .line 68
    const-string p3, "Released file %s is referenced, postponing deletion"

    .line 69
    .line 70
    invoke-interface {p2, p3, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    :cond_1
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    if-eqz p2, :cond_2

    .line 78
    .line 79
    iget-object p0, p0, Lips;->e:Lioh;

    .line 80
    .line 81
    const/4 p2, 0x0

    .line 82
    invoke-interface {p0, p1, p2}, Lioh;->c(Lily;I)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_2
    iget-object p0, p0, Lips;->e:Lioh;

    .line 87
    .line 88
    invoke-interface {p0, p1}, Lioh;->b(Lily;)V

    .line 89
    .line 90
    .line 91
    :goto_0
    monitor-exit v1

    .line 92
    return-void

    .line 93
    :catchall_0
    move-exception p0

    .line 94
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    throw p0
    .line 96
    .line 97
.end method

.method public final o(Ljava/util/List;)V
    .locals 41

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/4 v8, 0x0

    .line 13
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lipx;

    .line 18
    .line 19
    invoke-virtual {v1}, Lipx;->e()Lily;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Likq;

    .line 24
    .line 25
    iget-object v9, v1, Likq;->a:Ljava/lang/String;

    .line 26
    .line 27
    :try_start_0
    iget-object v10, v7, Lips;->b:Ljava/lang/Object;

    .line 28
    .line 29
    monitor-enter v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_6

    .line 30
    :try_start_1
    invoke-virtual {v7, v9}, Lips;->e(Ljava/lang/String;)Liqb;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v3}, Liqb;->a()V

    .line 35
    .line 36
    .line 37
    new-instance v1, Lipq;

    .line 38
    .line 39
    const/4 v11, 0x1

    .line 40
    invoke-direct {v1, v11}, Lipq;-><init>(I)V

    .line 41
    .line 42
    .line 43
    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 44
    .line 45
    .line 46
    iget-object v1, v3, Liqb;->a:Ljava/lang/String;

    .line 47
    .line 48
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    const/4 v4, 0x0

    .line 53
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-eqz v5, :cond_4

    .line 58
    .line 59
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    check-cast v5, Lipx;

    .line 64
    .line 65
    invoke-virtual {v5}, Lipx;->e()Lily;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    invoke-virtual {v5, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    if-nez v6, :cond_3

    .line 74
    .line 75
    move-object v6, v5

    .line 76
    check-cast v6, Likq;

    .line 77
    .line 78
    iget-object v6, v6, Likq;->a:Ljava/lang/String;

    .line 79
    .line 80
    if-eqz v4, :cond_2

    .line 81
    .line 82
    invoke-static {v6, v1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    if-eqz v4, :cond_1

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 90
    .line 91
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 92
    .line 93
    const-string v3, "All files in the reservation block need to be in the same namespace. Found: %s, other: %s"

    .line 94
    .line 95
    filled-new-array {v6, v1}, [Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-static {v2, v3, v1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    throw v0

    .line 107
    :cond_2
    :goto_1
    move-object v4, v5

    .line 108
    goto :goto_0

    .line 109
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 110
    .line 111
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    const-string v2, "Found duplicate reservation for "

    .line 116
    .line 117
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw v0

    .line 125
    :cond_4
    new-instance v1, Lipq;

    .line 126
    .line 127
    invoke-direct {v1, v8}, Lipq;-><init>(I)V

    .line 128
    .line 129
    .line 130
    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 131
    .line 132
    .line 133
    iget-object v1, v7, Lips;->h:Ljava/io/File;

    .line 134
    .line 135
    invoke-static {v1}, Limm;->a(Ljava/io/File;)J

    .line 136
    .line 137
    .line 138
    move-result-wide v5

    .line 139
    new-instance v15, Liqc;

    .line 140
    .line 141
    move-object v1, v15

    .line 142
    move-object/from16 v2, p0

    .line 143
    .line 144
    move-object/from16 v4, p1

    .line 145
    .line 146
    invoke-direct/range {v1 .. v6}, Liqc;-><init>(Lips;Liqb;Ljava/util/List;J)V

    .line 147
    .line 148
    .line 149
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 154
    .line 155
    .line 156
    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 157
    if-eqz v1, :cond_19

    .line 158
    .line 159
    :try_start_2
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    check-cast v1, Lipx;

    .line 164
    .line 165
    invoke-virtual {v1}, Lipx;->e()Lily;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    move-object v5, v4

    .line 170
    check-cast v5, Likq;

    .line 171
    .line 172
    iget-object v5, v5, Likq;->a:Ljava/lang/String;

    .line 173
    .line 174
    new-instance v6, Ljgx;

    .line 175
    .line 176
    invoke-direct {v6}, Ljgx;-><init>()V

    .line 177
    .line 178
    .line 179
    iput-object v4, v6, Ljgx;->b:Ljava/lang/Object;

    .line 180
    .line 181
    invoke-virtual {v7, v4}, Lips;->g(Lily;)Ljava/io/File;

    .line 182
    .line 183
    .line 184
    move-result-object v12

    .line 185
    iput-object v12, v6, Ljgx;->e:Ljava/lang/Object;

    .line 186
    .line 187
    invoke-virtual {v7, v5}, Lips;->b(Ljava/lang/String;)Likz;

    .line 188
    .line 189
    .line 190
    move-result-object v12

    .line 191
    iput-object v12, v6, Ljgx;->a:Ljava/lang/Object;

    .line 192
    .line 193
    iget-object v12, v7, Lips;->e:Lioh;

    .line 194
    .line 195
    iput-object v12, v6, Ljgx;->d:Ljava/lang/Object;

    .line 196
    .line 197
    iget-object v12, v7, Lips;->g:Lilg;

    .line 198
    .line 199
    iput-object v12, v6, Ljgx;->c:Ljava/lang/Object;

    .line 200
    .line 201
    invoke-virtual {v6}, Ljgx;->a()Lipk;

    .line 202
    .line 203
    .line 204
    move-result-object v6

    .line 205
    invoke-virtual {v6}, Lipk;->c()Liog;

    .line 206
    .line 207
    .line 208
    move-result-object v12

    .line 209
    invoke-virtual {v1}, Lipx;->c()J

    .line 210
    .line 211
    .line 212
    move-result-wide v13

    .line 213
    invoke-virtual {v12}, Liog;->b()I

    .line 214
    .line 215
    .line 216
    move-result v8

    .line 217
    if-eq v8, v11, :cond_17

    .line 218
    .line 219
    const/4 v11, 0x2

    .line 220
    if-ne v8, v11, :cond_5

    .line 221
    .line 222
    goto/16 :goto_a

    .line 223
    .line 224
    :cond_5
    invoke-virtual {v7, v5}, Lips;->e(Ljava/lang/String;)Liqb;

    .line 225
    .line 226
    .line 227
    move-result-object v5

    .line 228
    iget-wide v11, v5, Liqb;->b:J

    .line 229
    .line 230
    sget-object v5, Lilj;->a:Llph;

    .line 231
    .line 232
    invoke-virtual {v5}, Llpf;->m()Lloq;

    .line 233
    .line 234
    .line 235
    move-result-object v5

    .line 236
    const-string v8, "com/google/android/libraries/micore/superpacks/gc/FileManager"

    .line 237
    .line 238
    const-string v2, "reserveInternal"

    .line 239
    .line 240
    const-string v3, "FileManager.java"

    .line 241
    .line 242
    move-object/from16 p1, v0

    .line 243
    .line 244
    const/16 v0, 0x4dd

    .line 245
    .line 246
    invoke-interface {v5, v8, v2, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    move-object/from16 v16, v0

    .line 251
    .line 252
    check-cast v16, Llpe;

    .line 253
    .line 254
    const-string v17, "Attempting to reserve %s, requested: %s, namespace quota: %s, global quota: %s, context: %s"

    .line 255
    .line 256
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 257
    .line 258
    .line 259
    move-result-object v19

    .line 260
    invoke-static {v11, v12}, Lina;->d(J)Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v20

    .line 264
    const-wide v2, 0x7fffffffffffffffL

    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    invoke-static {v2, v3}, Lina;->d(J)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v21

    .line 273
    invoke-static {v15}, Lips;->u(Liqc;)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v22

    .line 277
    move-object/from16 v18, v4

    .line 278
    .line 279
    invoke-interface/range {v16 .. v22}, Llpe;->M(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v1}, Lipx;->c()J

    .line 283
    .line 284
    .line 285
    move-result-wide v18

    .line 286
    invoke-virtual {v15}, Liqc;->b()J

    .line 287
    .line 288
    .line 289
    move-result-wide v13
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 290
    add-long v13, v13, v18

    .line 291
    .line 292
    sub-long/2addr v13, v11

    .line 293
    const-wide/16 v16, 0x0

    .line 294
    .line 295
    cmp-long v0, v13, v16

    .line 296
    .line 297
    if-lez v0, :cond_7

    .line 298
    .line 299
    :try_start_3
    sget-object v0, Lilj;->a:Llph;

    .line 300
    .line 301
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    check-cast v0, Llpe;

    .line 306
    .line 307
    const-string v5, "com/google/android/libraries/micore/superpacks/gc/FileManager"

    .line 308
    .line 309
    const-string v8, "checkNamespaceQuota"

    .line 310
    .line 311
    const-string v2, "FileManager.java"

    .line 312
    .line 313
    const/16 v3, 0x50b

    .line 314
    .line 315
    invoke-interface {v0, v5, v8, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    check-cast v0, Llpe;

    .line 320
    .line 321
    const-string v2, "An extra %d bytes are needed to stay under namespace reservation quota for  %s, quota: %d"

    .line 322
    .line 323
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 324
    .line 325
    .line 326
    move-result-object v3

    .line 327
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 328
    .line 329
    .line 330
    move-result-object v5

    .line 331
    invoke-interface {v0, v2, v3, v1, v5}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 332
    .line 333
    .line 334
    const/16 v16, 0x1

    .line 335
    .line 336
    const/16 v17, 0x1

    .line 337
    .line 338
    move-wide v2, v11

    .line 339
    move-object v12, v15

    .line 340
    move-object v0, v15

    .line 341
    move-object v15, v1

    .line 342
    invoke-virtual/range {v12 .. v17}, Liqc;->e(JLipx;II)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {v0}, Liqc;->b()J

    .line 346
    .line 347
    .line 348
    move-result-wide v11

    .line 349
    add-long v11, v11, v18

    .line 350
    .line 351
    sub-long/2addr v11, v2

    .line 352
    const-wide/16 v13, 0x0

    .line 353
    .line 354
    cmp-long v5, v11, v13

    .line 355
    .line 356
    if-gtz v5, :cond_6

    .line 357
    .line 358
    goto :goto_3

    .line 359
    :cond_6
    new-instance v0, Lilq;

    .line 360
    .line 361
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v1

    .line 365
    new-instance v4, Ljava/lang/StringBuilder;

    .line 366
    .line 367
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 368
    .line 369
    .line 370
    const-string v5, "Not enough namespace quota ("

    .line 371
    .line 372
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 373
    .line 374
    .line 375
    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 376
    .line 377
    .line 378
    const-string v2, ") for "

    .line 379
    .line 380
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 381
    .line 382
    .line 383
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 384
    .line 385
    .line 386
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v1

    .line 390
    invoke-direct {v0, v1}, Lilq;-><init>(Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 394
    :cond_7
    move-wide v2, v11

    .line 395
    move-object v0, v15

    .line 396
    :goto_3
    :try_start_4
    invoke-virtual {v1}, Lipx;->c()J

    .line 397
    .line 398
    .line 399
    move-result-wide v18

    .line 400
    invoke-virtual {v0}, Liqc;->a()J

    .line 401
    .line 402
    .line 403
    move-result-wide v11
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 404
    add-long v11, v11, v18

    .line 405
    .line 406
    const-wide v23, -0x7fffffffffffffffL    # -4.9E-324

    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    add-long v11, v11, v23

    .line 412
    .line 413
    move-wide v13, v11

    .line 414
    const/4 v5, 0x0

    .line 415
    :goto_4
    const-wide/16 v11, 0x0

    .line 416
    .line 417
    cmp-long v8, v13, v11

    .line 418
    .line 419
    if-lez v8, :cond_8

    .line 420
    .line 421
    const/4 v11, 0x1

    .line 422
    if-gt v5, v11, :cond_8

    .line 423
    .line 424
    :try_start_5
    sget-object v8, Lilj;->a:Llph;

    .line 425
    .line 426
    invoke-virtual {v8}, Llns;->f()Lloq;

    .line 427
    .line 428
    .line 429
    move-result-object v8

    .line 430
    check-cast v8, Llpe;

    .line 431
    .line 432
    const-string v11, "com/google/android/libraries/micore/superpacks/gc/FileManager"

    .line 433
    .line 434
    const-string v12, "checkGlobalQuota"

    .line 435
    .line 436
    const-string v15, "FileManager.java"
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 437
    .line 438
    move-object/from16 v25, v9

    .line 439
    .line 440
    const/16 v9, 0x526

    .line 441
    .line 442
    :try_start_6
    invoke-interface {v8, v11, v12, v9, v15}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 443
    .line 444
    .line 445
    move-result-object v8

    .line 446
    check-cast v8, Llpe;

    .line 447
    .line 448
    const-string v9, "An extra %d bytes are needed to stay under global quota for %s, quota: %d"

    .line 449
    .line 450
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 451
    .line 452
    .line 453
    move-result-object v11

    .line 454
    const-wide v15, 0x7fffffffffffffffL

    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 460
    .line 461
    .line 462
    move-result-object v12

    .line 463
    invoke-interface {v8, v9, v11, v1, v12}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 464
    .line 465
    .line 466
    const/16 v16, 0x3

    .line 467
    .line 468
    move-object v12, v0

    .line 469
    move-object v15, v1

    .line 470
    move/from16 v17, v5

    .line 471
    .line 472
    invoke-virtual/range {v12 .. v17}, Liqc;->e(JLipx;II)V

    .line 473
    .line 474
    .line 475
    invoke-virtual {v0}, Liqc;->a()J

    .line 476
    .line 477
    .line 478
    move-result-wide v8
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 479
    add-long v8, v8, v18

    .line 480
    .line 481
    add-long v13, v8, v23

    .line 482
    .line 483
    add-int/lit8 v5, v5, 0x1

    .line 484
    .line 485
    move-object/from16 v9, v25

    .line 486
    .line 487
    goto :goto_4

    .line 488
    :cond_8
    move-object/from16 v25, v9

    .line 489
    .line 490
    if-gtz v8, :cond_16

    .line 491
    .line 492
    :try_start_7
    invoke-virtual {v1}, Lipx;->c()J

    .line 493
    .line 494
    .line 495
    move-result-wide v8

    .line 496
    invoke-virtual {v6}, Lipk;->b()J

    .line 497
    .line 498
    .line 499
    move-result-wide v11

    .line 500
    sub-long/2addr v8, v11

    .line 501
    const-wide/16 v11, 0x0

    .line 502
    .line 503
    cmp-long v5, v8, v11

    .line 504
    .line 505
    if-gtz v5, :cond_a

    .line 506
    .line 507
    :cond_9
    move-object/from16 v18, v4

    .line 508
    .line 509
    goto :goto_5

    .line 510
    :cond_a
    invoke-virtual {v0}, Liqc;->d()J

    .line 511
    .line 512
    .line 513
    move-result-wide v13

    .line 514
    add-long v15, v13, v8

    .line 515
    .line 516
    sub-long/2addr v15, v2

    .line 517
    cmp-long v5, v15, v11

    .line 518
    .line 519
    if-lez v5, :cond_9

    .line 520
    .line 521
    sget-object v5, Lilj;->a:Llph;

    .line 522
    .line 523
    invoke-virtual {v5}, Llns;->f()Lloq;

    .line 524
    .line 525
    .line 526
    move-result-object v5

    .line 527
    check-cast v5, Llpe;

    .line 528
    .line 529
    const-string v11, "com/google/android/libraries/micore/superpacks/gc/FileManager"

    .line 530
    .line 531
    const-string v12, "checkActualSizeAgainstNamespaceQuota"

    .line 532
    .line 533
    const-string v7, "FileManager.java"

    .line 534
    .line 535
    move-object/from16 v18, v4

    .line 536
    .line 537
    const/16 v4, 0x544

    .line 538
    .line 539
    invoke-interface {v5, v11, v12, v4, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 540
    .line 541
    .line 542
    move-result-object v4

    .line 543
    move-object/from16 v26, v4

    .line 544
    .line 545
    check-cast v26, Llpe;

    .line 546
    .line 547
    const-string v27, "An extra %d bytes are needed to stay under actual usage quota, total used: %d, namespace quota: %d, requested: %d"

    .line 548
    .line 549
    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 550
    .line 551
    .line 552
    move-result-object v28

    .line 553
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 554
    .line 555
    .line 556
    move-result-object v29

    .line 557
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 558
    .line 559
    .line 560
    move-result-object v30

    .line 561
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 562
    .line 563
    .line 564
    move-result-object v31

    .line 565
    invoke-interface/range {v26 .. v31}, Llpe;->L(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 566
    .line 567
    .line 568
    const/4 v4, 0x2

    .line 569
    const/16 v17, 0x0

    .line 570
    .line 571
    move-object v12, v0

    .line 572
    move-wide v13, v15

    .line 573
    move-object v15, v1

    .line 574
    move/from16 v16, v4

    .line 575
    .line 576
    invoke-virtual/range {v12 .. v17}, Liqc;->e(JLipx;II)V

    .line 577
    .line 578
    .line 579
    invoke-virtual {v0}, Liqc;->d()J

    .line 580
    .line 581
    .line 582
    move-result-wide v4

    .line 583
    add-long/2addr v4, v8

    .line 584
    sub-long/2addr v4, v2

    .line 585
    const-wide/16 v7, 0x0

    .line 586
    .line 587
    cmp-long v9, v4, v7

    .line 588
    .line 589
    if-lez v9, :cond_b

    .line 590
    .line 591
    sget-object v7, Lilj;->a:Llph;

    .line 592
    .line 593
    invoke-virtual {v7}, Llns;->h()Lloq;

    .line 594
    .line 595
    .line 596
    move-result-object v7

    .line 597
    check-cast v7, Llpe;

    .line 598
    .line 599
    const-string v8, "com/google/android/libraries/micore/superpacks/gc/FileManager"

    .line 600
    .line 601
    const-string v9, "checkActualSizeAgainstNamespaceQuota"

    .line 602
    .line 603
    const-string v11, "FileManager.java"

    .line 604
    .line 605
    const/16 v12, 0x553

    .line 606
    .line 607
    invoke-interface {v7, v8, v9, v12, v11}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 608
    .line 609
    .line 610
    move-result-object v7

    .line 611
    check-cast v7, Llpe;

    .line 612
    .line 613
    const-string v8, "Extra space needed is still needed for namespace, this should not happen: %d"

    .line 614
    .line 615
    invoke-interface {v7, v8, v4, v5}, Llpe;->u(Ljava/lang/String;J)V

    .line 616
    .line 617
    .line 618
    :cond_b
    :goto_5
    invoke-virtual {v1}, Lipx;->c()J

    .line 619
    .line 620
    .line 621
    move-result-wide v4

    .line 622
    invoke-virtual {v6}, Lipk;->b()J

    .line 623
    .line 624
    .line 625
    move-result-wide v6

    .line 626
    sub-long v6, v4, v6

    .line 627
    .line 628
    const-wide/16 v8, 0x0

    .line 629
    .line 630
    cmp-long v11, v6, v8

    .line 631
    .line 632
    if-gtz v11, :cond_c

    .line 633
    .line 634
    move-wide/from16 v28, v2

    .line 635
    .line 636
    goto/16 :goto_7

    .line 637
    .line 638
    :cond_c
    invoke-virtual {v0}, Liqc;->c()J

    .line 639
    .line 640
    .line 641
    move-result-wide v26

    .line 642
    add-long v11, v26, v6

    .line 643
    .line 644
    add-long v11, v11, v23

    .line 645
    .line 646
    move-wide v13, v11

    .line 647
    const/4 v11, 0x0

    .line 648
    :goto_6
    cmp-long v12, v13, v8

    .line 649
    .line 650
    if-lez v12, :cond_d

    .line 651
    .line 652
    const/4 v8, 0x1

    .line 653
    if-gt v11, v8, :cond_d

    .line 654
    .line 655
    sget-object v8, Lilj;->a:Llph;

    .line 656
    .line 657
    invoke-virtual {v8}, Llns;->f()Lloq;

    .line 658
    .line 659
    .line 660
    move-result-object v8

    .line 661
    check-cast v8, Llpe;

    .line 662
    .line 663
    const-string v9, "com/google/android/libraries/micore/superpacks/gc/FileManager"

    .line 664
    .line 665
    const-string v12, "checkActualSizeAgainstGlobalQuota"

    .line 666
    .line 667
    const-string v15, "FileManager.java"

    .line 668
    .line 669
    move-wide/from16 v28, v2

    .line 670
    .line 671
    const/16 v2, 0x56d

    .line 672
    .line 673
    invoke-interface {v8, v9, v12, v2, v15}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 674
    .line 675
    .line 676
    move-result-object v2

    .line 677
    move-object/from16 v30, v2

    .line 678
    .line 679
    check-cast v30, Llpe;

    .line 680
    .line 681
    const-string v31, "An extra %d bytes are needed to stay under actual usage quota, total used: %d, quota: %d, requested: %d"

    .line 682
    .line 683
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 684
    .line 685
    .line 686
    move-result-object v32

    .line 687
    invoke-static/range {v26 .. v27}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 688
    .line 689
    .line 690
    move-result-object v33

    .line 691
    const-wide v2, 0x7fffffffffffffffL

    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 697
    .line 698
    .line 699
    move-result-object v34

    .line 700
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 701
    .line 702
    .line 703
    move-result-object v35

    .line 704
    invoke-interface/range {v30 .. v35}, Llpe;->L(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 705
    .line 706
    .line 707
    const/16 v16, 0x3

    .line 708
    .line 709
    move-object v12, v0

    .line 710
    move-object v15, v1

    .line 711
    move/from16 v17, v11

    .line 712
    .line 713
    invoke-virtual/range {v12 .. v17}, Liqc;->e(JLipx;II)V

    .line 714
    .line 715
    .line 716
    invoke-virtual {v0}, Liqc;->a()J

    .line 717
    .line 718
    .line 719
    move-result-wide v2

    .line 720
    add-long/2addr v2, v4

    .line 721
    add-long v13, v2, v23

    .line 722
    .line 723
    add-int/lit8 v11, v11, 0x1

    .line 724
    .line 725
    move-wide/from16 v2, v28

    .line 726
    .line 727
    const-wide/16 v8, 0x0

    .line 728
    .line 729
    goto :goto_6

    .line 730
    :cond_d
    move-wide/from16 v28, v2

    .line 731
    .line 732
    if-lez v12, :cond_e

    .line 733
    .line 734
    sget-object v2, Lilj;->a:Llph;

    .line 735
    .line 736
    invoke-virtual {v2}, Llns;->h()Lloq;

    .line 737
    .line 738
    .line 739
    move-result-object v2

    .line 740
    check-cast v2, Llpe;

    .line 741
    .line 742
    const-string v3, "com/google/android/libraries/micore/superpacks/gc/FileManager"

    .line 743
    .line 744
    const-string v4, "checkActualSizeAgainstGlobalQuota"

    .line 745
    .line 746
    const-string v5, "FileManager.java"

    .line 747
    .line 748
    const/16 v6, 0x57d

    .line 749
    .line 750
    invoke-interface {v2, v3, v4, v6, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 751
    .line 752
    .line 753
    move-result-object v2

    .line 754
    check-cast v2, Llpe;

    .line 755
    .line 756
    const-string v3, "Extra space needed is still needed for all namespaces, this should not happen: %d"

    .line 757
    .line 758
    invoke-interface {v2, v3, v13, v14}, Llpe;->u(Ljava/lang/String;J)V

    .line 759
    .line 760
    .line 761
    :cond_e
    :goto_7
    invoke-virtual {v1}, Lipx;->c()J

    .line 762
    .line 763
    .line 764
    move-result-wide v2

    .line 765
    iget-wide v4, v0, Liqc;->g:J

    .line 766
    .line 767
    sub-long v4, v2, v4

    .line 768
    .line 769
    iget-wide v6, v0, Liqc;->h:J

    .line 770
    .line 771
    add-long/2addr v4, v6

    .line 772
    move-wide v13, v4

    .line 773
    const/4 v4, 0x0

    .line 774
    :goto_8
    const-wide/16 v5, 0x0

    .line 775
    .line 776
    cmp-long v7, v13, v5

    .line 777
    .line 778
    if-lez v7, :cond_f

    .line 779
    .line 780
    const/4 v5, 0x1

    .line 781
    if-gt v4, v5, :cond_f

    .line 782
    .line 783
    sget-object v5, Lilj;->a:Llph;

    .line 784
    .line 785
    invoke-virtual {v5}, Llns;->f()Lloq;

    .line 786
    .line 787
    .line 788
    move-result-object v5

    .line 789
    check-cast v5, Llpe;

    .line 790
    .line 791
    const-string v6, "com/google/android/libraries/micore/superpacks/gc/FileManager"

    .line 792
    .line 793
    const-string v7, "checkDiskSpace"

    .line 794
    .line 795
    const-string v8, "FileManager.java"

    .line 796
    .line 797
    const/16 v9, 0x58f

    .line 798
    .line 799
    invoke-interface {v5, v6, v7, v9, v8}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 800
    .line 801
    .line 802
    move-result-object v5

    .line 803
    check-cast v5, Llpe;

    .line 804
    .line 805
    const-string v6, "An extra %d bytes are needed to fit within disk space"

    .line 806
    .line 807
    invoke-interface {v5, v6, v13, v14}, Llpe;->u(Ljava/lang/String;J)V

    .line 808
    .line 809
    .line 810
    const/16 v16, 0x3

    .line 811
    .line 812
    move-object v12, v0

    .line 813
    move-object v15, v1

    .line 814
    move/from16 v17, v4

    .line 815
    .line 816
    invoke-virtual/range {v12 .. v17}, Liqc;->e(JLipx;II)V

    .line 817
    .line 818
    .line 819
    iget-wide v5, v0, Liqc;->g:J

    .line 820
    .line 821
    sub-long v5, v2, v5

    .line 822
    .line 823
    iget-wide v7, v0, Liqc;->h:J

    .line 824
    .line 825
    add-long v13, v5, v7

    .line 826
    .line 827
    add-int/lit8 v4, v4, 0x1

    .line 828
    .line 829
    goto :goto_8

    .line 830
    :cond_f
    if-gtz v7, :cond_15

    .line 831
    .line 832
    invoke-virtual {v1}, Lipx;->e()Lily;

    .line 833
    .line 834
    .line 835
    move-result-object v2

    .line 836
    iget-object v3, v0, Liqc;->f:Lipz;

    .line 837
    .line 838
    invoke-virtual {v1}, Lipx;->e()Lily;

    .line 839
    .line 840
    .line 841
    move-result-object v4

    .line 842
    invoke-virtual {v1}, Lipx;->f()I

    .line 843
    .line 844
    .line 845
    move-result v5

    .line 846
    invoke-virtual {v1}, Lipx;->b()I

    .line 847
    .line 848
    .line 849
    move-result v6

    .line 850
    invoke-virtual {v1}, Lipx;->c()J

    .line 851
    .line 852
    .line 853
    move-result-wide v7

    .line 854
    iget-object v9, v3, Lipz;->b:Ljava/util/Map;

    .line 855
    .line 856
    monitor-enter v9
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 857
    :try_start_8
    iget-object v11, v3, Lipz;->b:Ljava/util/Map;

    .line 858
    .line 859
    invoke-interface {v11, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 860
    .line 861
    .line 862
    move-result-object v11

    .line 863
    check-cast v11, Liqa;

    .line 864
    .line 865
    if-nez v11, :cond_10

    .line 866
    .line 867
    sget-object v11, Lipz;->a:Liog;

    .line 868
    .line 869
    new-instance v12, Liqa;

    .line 870
    .line 871
    move-object v13, v11

    .line 872
    check-cast v13, Linz;

    .line 873
    .line 874
    iget-wide v13, v13, Linz;->b:J

    .line 875
    .line 876
    move-object v15, v11

    .line 877
    check-cast v15, Linz;

    .line 878
    .line 879
    iget v15, v15, Linz;->c:I

    .line 880
    .line 881
    move-object/from16 v16, v1

    .line 882
    .line 883
    move-object v1, v11

    .line 884
    check-cast v1, Linz;

    .line 885
    .line 886
    iget v1, v1, Linz;->d:I

    .line 887
    .line 888
    move-object/from16 v23, v0

    .line 889
    .line 890
    move-object v0, v11

    .line 891
    check-cast v0, Linz;

    .line 892
    .line 893
    move-wide/from16 v26, v7

    .line 894
    .line 895
    iget-wide v7, v0, Linz;->e:J

    .line 896
    .line 897
    move-object v0, v11

    .line 898
    check-cast v0, Linz;

    .line 899
    .line 900
    iget-object v0, v0, Linz;->f:Ljava/lang/String;

    .line 901
    .line 902
    move-object/from16 v17, v2

    .line 903
    .line 904
    move-object v2, v11

    .line 905
    check-cast v2, Linz;

    .line 906
    .line 907
    iget-object v2, v2, Linz;->a:Linc;

    .line 908
    .line 909
    check-cast v11, Linz;

    .line 910
    .line 911
    iget v11, v11, Linz;->g:I

    .line 912
    .line 913
    move-object/from16 v30, v12

    .line 914
    .line 915
    move-object/from16 v31, v4

    .line 916
    .line 917
    move-wide/from16 v32, v13

    .line 918
    .line 919
    move/from16 v34, v15

    .line 920
    .line 921
    move/from16 v35, v1

    .line 922
    .line 923
    move-wide/from16 v36, v7

    .line 924
    .line 925
    move-object/from16 v38, v0

    .line 926
    .line 927
    move-object/from16 v39, v2

    .line 928
    .line 929
    move/from16 v40, v11

    .line 930
    .line 931
    invoke-direct/range {v30 .. v40}, Liqa;-><init>(Lily;JIIJLjava/lang/String;Linc;I)V

    .line 932
    .line 933
    .line 934
    iget-object v0, v3, Lipz;->b:Ljava/util/Map;

    .line 935
    .line 936
    invoke-interface {v0, v4, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 937
    .line 938
    .line 939
    move-object v11, v12

    .line 940
    goto :goto_9

    .line 941
    :cond_10
    move-object/from16 v23, v0

    .line 942
    .line 943
    move-object/from16 v16, v1

    .line 944
    .line 945
    move-object/from16 v17, v2

    .line 946
    .line 947
    move-wide/from16 v26, v7

    .line 948
    .line 949
    :goto_9
    monitor-exit v9
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 950
    :try_start_9
    iget v0, v11, Liqa;->c:I

    .line 951
    .line 952
    if-eq v5, v0, :cond_11

    .line 953
    .line 954
    iput v5, v11, Liqa;->c:I

    .line 955
    .line 956
    invoke-virtual {v11}, Liqa;->a()V

    .line 957
    .line 958
    .line 959
    :cond_11
    iget v0, v11, Liqa;->d:I

    .line 960
    .line 961
    if-eq v6, v0, :cond_12

    .line 962
    .line 963
    iput v6, v11, Liqa;->d:I

    .line 964
    .line 965
    invoke-virtual {v11}, Liqa;->a()V

    .line 966
    .line 967
    .line 968
    :cond_12
    iget-wide v0, v11, Liqa;->b:J

    .line 969
    .line 970
    cmp-long v0, v26, v0

    .line 971
    .line 972
    if-eqz v0, :cond_13

    .line 973
    .line 974
    move-wide/from16 v0, v26

    .line 975
    .line 976
    iput-wide v0, v11, Liqa;->b:J

    .line 977
    .line 978
    invoke-virtual {v11}, Liqa;->a()V

    .line 979
    .line 980
    .line 981
    :cond_13
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 982
    .line 983
    .line 984
    move-result-wide v0

    .line 985
    iget-wide v2, v11, Liqa;->e:J

    .line 986
    .line 987
    cmp-long v2, v0, v2

    .line 988
    .line 989
    if-eqz v2, :cond_14

    .line 990
    .line 991
    iput-wide v0, v11, Liqa;->e:J

    .line 992
    .line 993
    invoke-virtual {v11}, Liqa;->a()V

    .line 994
    .line 995
    .line 996
    :cond_14
    new-instance v0, Ljgx;

    .line 997
    .line 998
    invoke-direct {v0}, Ljgx;-><init>()V

    .line 999
    .line 1000
    .line 1001
    move-object/from16 v1, v17

    .line 1002
    .line 1003
    iput-object v1, v0, Ljgx;->b:Ljava/lang/Object;

    .line 1004
    .line 1005
    move-object/from16 v4, v23

    .line 1006
    .line 1007
    iget-object v2, v4, Liqc;->a:Lips;

    .line 1008
    .line 1009
    invoke-virtual {v2, v1}, Lips;->g(Lily;)Ljava/io/File;

    .line 1010
    .line 1011
    .line 1012
    move-result-object v2

    .line 1013
    iput-object v2, v0, Ljgx;->e:Ljava/lang/Object;

    .line 1014
    .line 1015
    iget-object v2, v4, Liqc;->a:Lips;

    .line 1016
    .line 1017
    move-object v3, v1

    .line 1018
    check-cast v3, Likq;

    .line 1019
    .line 1020
    iget-object v3, v3, Likq;->a:Ljava/lang/String;

    .line 1021
    .line 1022
    invoke-virtual {v2, v3}, Lips;->b(Ljava/lang/String;)Likz;

    .line 1023
    .line 1024
    .line 1025
    move-result-object v2

    .line 1026
    iput-object v2, v0, Ljgx;->a:Ljava/lang/Object;

    .line 1027
    .line 1028
    iget-object v2, v4, Liqc;->f:Lipz;

    .line 1029
    .line 1030
    iput-object v2, v0, Ljgx;->d:Ljava/lang/Object;

    .line 1031
    .line 1032
    iget-object v2, v4, Liqc;->a:Lips;

    .line 1033
    .line 1034
    iget-object v2, v2, Lips;->g:Lilg;

    .line 1035
    .line 1036
    iput-object v2, v0, Ljgx;->c:Ljava/lang/Object;

    .line 1037
    .line 1038
    invoke-virtual {v0}, Ljgx;->a()Lipk;

    .line 1039
    .line 1040
    .line 1041
    move-result-object v0

    .line 1042
    iget-object v2, v4, Liqc;->e:Ljava/util/Map;

    .line 1043
    .line 1044
    invoke-interface {v2, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1045
    .line 1046
    .line 1047
    iget-object v2, v4, Liqc;->d:Ljava/util/Map;

    .line 1048
    .line 1049
    invoke-interface {v2, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1050
    .line 1051
    .line 1052
    iget-wide v1, v4, Liqc;->h:J

    .line 1053
    .line 1054
    invoke-virtual/range {v16 .. v16}, Lipx;->c()J

    .line 1055
    .line 1056
    .line 1057
    move-result-wide v5

    .line 1058
    invoke-virtual {v0}, Lipk;->b()J

    .line 1059
    .line 1060
    .line 1061
    move-result-wide v7

    .line 1062
    sub-long/2addr v5, v7

    .line 1063
    const-wide/16 v7, 0x0

    .line 1064
    .line 1065
    invoke-static {v7, v8, v5, v6}, Ljava/lang/Math;->max(JJ)J

    .line 1066
    .line 1067
    .line 1068
    move-result-wide v5

    .line 1069
    add-long/2addr v1, v5

    .line 1070
    iput-wide v1, v4, Liqc;->h:J

    .line 1071
    .line 1072
    sget-object v0, Lilj;->a:Llph;

    .line 1073
    .line 1074
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 1075
    .line 1076
    .line 1077
    move-result-object v0

    .line 1078
    const-string v1, "com/google/android/libraries/micore/superpacks/gc/FileManager"

    .line 1079
    .line 1080
    const-string v2, "reserveInternal"

    .line 1081
    .line 1082
    const-string v3, "FileManager.java"

    .line 1083
    .line 1084
    const/16 v5, 0x4f7

    .line 1085
    .line 1086
    invoke-interface {v0, v1, v2, v5, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1087
    .line 1088
    .line 1089
    move-result-object v0

    .line 1090
    move-object/from16 v16, v0

    .line 1091
    .line 1092
    check-cast v16, Llpe;

    .line 1093
    .line 1094
    const-string v17, "File %s successfully reserved (uncommitted), used : %s, reserved: %s, namespace quota: %s, global quota: %s"

    .line 1095
    .line 1096
    invoke-virtual {v4}, Liqc;->d()J

    .line 1097
    .line 1098
    .line 1099
    move-result-wide v0

    .line 1100
    invoke-static {v0, v1}, Lina;->d(J)Ljava/lang/String;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v19

    .line 1104
    invoke-virtual {v4}, Liqc;->b()J

    .line 1105
    .line 1106
    .line 1107
    move-result-wide v0

    .line 1108
    invoke-static {v0, v1}, Lina;->d(J)Ljava/lang/String;

    .line 1109
    .line 1110
    .line 1111
    move-result-object v0

    .line 1112
    invoke-static/range {v28 .. v29}, Lina;->d(J)Ljava/lang/String;

    .line 1113
    .line 1114
    .line 1115
    move-result-object v1

    .line 1116
    const-wide v2, 0x7fffffffffffffffL

    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    invoke-static {v2, v3}, Lina;->d(J)Ljava/lang/String;

    .line 1122
    .line 1123
    .line 1124
    move-result-object v22

    .line 1125
    move-object/from16 v20, v0

    .line 1126
    .line 1127
    move-object/from16 v21, v1

    .line 1128
    .line 1129
    invoke-interface/range {v16 .. v22}, Llpe;->M(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 1130
    .line 1131
    .line 1132
    goto/16 :goto_b

    .line 1133
    .line 1134
    :catchall_0
    move-exception v0

    .line 1135
    :try_start_a
    monitor-exit v9
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 1136
    :try_start_b
    throw v0

    .line 1137
    :cond_15
    move-object v4, v0

    .line 1138
    new-instance v0, Lilr;

    .line 1139
    .line 1140
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 1141
    .line 1142
    const-string v5, "Not enough available space (%d) for reservation of %d bytes."

    .line 1143
    .line 1144
    iget-wide v6, v4, Liqc;->g:J

    .line 1145
    .line 1146
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1147
    .line 1148
    .line 1149
    move-result-object v4

    .line 1150
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1151
    .line 1152
    .line 1153
    move-result-object v2

    .line 1154
    filled-new-array {v4, v2}, [Ljava/lang/Object;

    .line 1155
    .line 1156
    .line 1157
    move-result-object v2

    .line 1158
    invoke-static {v1, v5, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1159
    .line 1160
    .line 1161
    move-result-object v1

    .line 1162
    invoke-direct {v0, v1}, Lilr;-><init>(Ljava/lang/String;)V

    .line 1163
    .line 1164
    .line 1165
    throw v0

    .line 1166
    :cond_16
    move-object/from16 v16, v1

    .line 1167
    .line 1168
    new-instance v0, Lilq;

    .line 1169
    .line 1170
    invoke-static/range {v16 .. v16}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 1171
    .line 1172
    .line 1173
    move-result-object v1

    .line 1174
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1175
    .line 1176
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 1177
    .line 1178
    .line 1179
    const-string v3, "Not enough global quota ("

    .line 1180
    .line 1181
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1182
    .line 1183
    .line 1184
    const-wide v3, 0x7fffffffffffffffL

    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 1190
    .line 1191
    .line 1192
    const-string v3, ") for "

    .line 1193
    .line 1194
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1195
    .line 1196
    .line 1197
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1198
    .line 1199
    .line 1200
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1201
    .line 1202
    .line 1203
    move-result-object v1

    .line 1204
    invoke-direct {v0, v1}, Lilq;-><init>(Ljava/lang/String;)V

    .line 1205
    .line 1206
    .line 1207
    throw v0

    .line 1208
    :cond_17
    :goto_a
    move-object/from16 p1, v0

    .line 1209
    .line 1210
    move-object/from16 v18, v4

    .line 1211
    .line 1212
    move-object/from16 v25, v9

    .line 1213
    .line 1214
    move-object v4, v15

    .line 1215
    invoke-virtual {v12}, Liog;->e()J

    .line 1216
    .line 1217
    .line 1218
    move-result-wide v0

    .line 1219
    cmp-long v2, v13, v0

    .line 1220
    .line 1221
    if-nez v2, :cond_18

    .line 1222
    .line 1223
    sget-object v0, Lilj;->a:Llph;

    .line 1224
    .line 1225
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 1226
    .line 1227
    .line 1228
    move-result-object v0

    .line 1229
    const-string v1, "com/google/android/libraries/micore/superpacks/gc/FileManager"

    .line 1230
    .line 1231
    const-string v2, "reserveInternal"

    .line 1232
    .line 1233
    const-string v3, "FileManager.java"

    .line 1234
    .line 1235
    const/16 v5, 0x4d4

    .line 1236
    .line 1237
    invoke-interface {v0, v1, v2, v5, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1238
    .line 1239
    .line 1240
    move-result-object v0

    .line 1241
    check-cast v0, Llpe;

    .line 1242
    .line 1243
    const-string v1, "File %s was already reserved"

    .line 1244
    .line 1245
    move-object/from16 v2, v18

    .line 1246
    .line 1247
    invoke-interface {v0, v1, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1248
    .line 1249
    .line 1250
    :goto_b
    move-object/from16 v7, p0

    .line 1251
    .line 1252
    move-object/from16 v0, p1

    .line 1253
    .line 1254
    move-object v15, v4

    .line 1255
    move-object/from16 v9, v25

    .line 1256
    .line 1257
    const/4 v8, 0x0

    .line 1258
    const/4 v11, 0x1

    .line 1259
    goto/16 :goto_2

    .line 1260
    .line 1261
    :cond_18
    move-object/from16 v2, v18

    .line 1262
    .line 1263
    new-instance v3, Ljava/lang/IllegalArgumentException;

    .line 1264
    .line 1265
    sget-object v4, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 1266
    .line 1267
    const-string v5, "File %s is already reserved with a different size of %d, new size: %d"

    .line 1268
    .line 1269
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1270
    .line 1271
    .line 1272
    move-result-object v0

    .line 1273
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1274
    .line 1275
    .line 1276
    move-result-object v1

    .line 1277
    filled-new-array {v2, v0, v1}, [Ljava/lang/Object;

    .line 1278
    .line 1279
    .line 1280
    move-result-object v0

    .line 1281
    invoke-static {v4, v5, v0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1282
    .line 1283
    .line 1284
    move-result-object v0

    .line 1285
    invoke-direct {v3, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1286
    .line 1287
    .line 1288
    throw v3

    .line 1289
    :catchall_1
    move-exception v0

    .line 1290
    move-object/from16 v25, v9

    .line 1291
    .line 1292
    goto/16 :goto_e

    .line 1293
    .line 1294
    :cond_19
    move-object/from16 v25, v9

    .line 1295
    .line 1296
    move-object v4, v15

    .line 1297
    const-wide/16 v7, 0x0

    .line 1298
    .line 1299
    iget-object v0, v4, Liqc;->c:Ljava/util/List;

    .line 1300
    .line 1301
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1302
    .line 1303
    .line 1304
    move-result-object v1

    .line 1305
    move-wide v2, v7

    .line 1306
    :goto_c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1307
    .line 1308
    .line 1309
    move-result v5

    .line 1310
    if-eqz v5, :cond_1a

    .line 1311
    .line 1312
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1313
    .line 1314
    .line 1315
    move-result-object v5

    .line 1316
    check-cast v5, Lipk;

    .line 1317
    .line 1318
    invoke-virtual {v5}, Lipk;->b()J

    .line 1319
    .line 1320
    .line 1321
    move-result-wide v6

    .line 1322
    add-long/2addr v2, v6

    .line 1323
    iget-object v5, v5, Lipk;->a:Lily;

    .line 1324
    .line 1325
    sget-object v6, Lits;->c:Lits;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 1326
    .line 1327
    const/4 v8, 0x1

    .line 1328
    move-object/from16 v7, p0

    .line 1329
    .line 1330
    :try_start_c
    invoke-virtual {v7, v5, v6, v8}, Lips;->r(Lily;Lits;Z)Z

    .line 1331
    .line 1332
    .line 1333
    goto :goto_c

    .line 1334
    :cond_1a
    move-object/from16 v7, p0

    .line 1335
    .line 1336
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 1337
    .line 1338
    .line 1339
    move-result v1

    .line 1340
    if-nez v1, :cond_1b

    .line 1341
    .line 1342
    sget-object v1, Lilj;->a:Llph;

    .line 1343
    .line 1344
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 1345
    .line 1346
    .line 1347
    move-result-object v1

    .line 1348
    check-cast v1, Llpe;

    .line 1349
    .line 1350
    const-string v5, "com/google/android/libraries/micore/superpacks/gc/FileManager"

    .line 1351
    .line 1352
    const-string v6, "commitReservation"

    .line 1353
    .line 1354
    const-string v8, "FileManager.java"

    .line 1355
    .line 1356
    const/16 v9, 0x49f

    .line 1357
    .line 1358
    invoke-interface {v1, v5, v6, v9, v8}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1359
    .line 1360
    .line 1361
    move-result-object v1

    .line 1362
    check-cast v1, Llpe;

    .line 1363
    .line 1364
    const-string v5, "%d files were deleted to commit the reservation, total size: %d bytes"

    .line 1365
    .line 1366
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1367
    .line 1368
    .line 1369
    move-result v0

    .line 1370
    invoke-interface {v1, v5, v0, v2, v3}, Llpe;->y(Ljava/lang/String;IJ)V

    .line 1371
    .line 1372
    .line 1373
    :cond_1b
    sget-object v0, Lilj;->a:Llph;

    .line 1374
    .line 1375
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 1376
    .line 1377
    .line 1378
    move-result-object v0

    .line 1379
    const-string v1, "com/google/android/libraries/micore/superpacks/gc/FileManager"

    .line 1380
    .line 1381
    const-string v2, "commitReservation"

    .line 1382
    .line 1383
    const-string v3, "FileManager.java"

    .line 1384
    .line 1385
    const/16 v5, 0x4a7

    .line 1386
    .line 1387
    invoke-interface {v0, v1, v2, v5, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1388
    .line 1389
    .line 1390
    move-result-object v0

    .line 1391
    check-cast v0, Llpe;

    .line 1392
    .line 1393
    const-string v1, "Successfully committed reservation: %s"

    .line 1394
    .line 1395
    invoke-static {v4}, Lips;->u(Liqc;)Ljava/lang/String;

    .line 1396
    .line 1397
    .line 1398
    move-result-object v2

    .line 1399
    invoke-interface {v0, v1, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1400
    .line 1401
    .line 1402
    iget-object v0, v4, Liqc;->b:Ljava/util/List;

    .line 1403
    .line 1404
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1405
    .line 1406
    .line 1407
    move-result-object v0

    .line 1408
    :goto_d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1409
    .line 1410
    .line 1411
    move-result v1

    .line 1412
    if-eqz v1, :cond_1c

    .line 1413
    .line 1414
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1415
    .line 1416
    .line 1417
    move-result-object v1

    .line 1418
    check-cast v1, Lipx;

    .line 1419
    .line 1420
    iget-object v2, v7, Lips;->e:Lioh;

    .line 1421
    .line 1422
    invoke-virtual {v1}, Lipx;->e()Lily;

    .line 1423
    .line 1424
    .line 1425
    move-result-object v3

    .line 1426
    invoke-virtual {v1}, Lipx;->f()I

    .line 1427
    .line 1428
    .line 1429
    move-result v4

    .line 1430
    invoke-virtual {v1}, Lipx;->b()I

    .line 1431
    .line 1432
    .line 1433
    move-result v5

    .line 1434
    invoke-virtual {v1}, Lipx;->c()J

    .line 1435
    .line 1436
    .line 1437
    move-result-wide v8

    .line 1438
    new-instance v1, Landroid/content/ContentValues;

    .line 1439
    .line 1440
    const/4 v6, 0x6

    .line 1441
    invoke-direct {v1, v6}, Landroid/content/ContentValues;-><init>(I)V

    .line 1442
    .line 1443
    .line 1444
    const-string v6, "namespace"

    .line 1445
    .line 1446
    move-object v11, v3

    .line 1447
    check-cast v11, Likq;

    .line 1448
    .line 1449
    iget-object v11, v11, Likq;->a:Ljava/lang/String;

    .line 1450
    .line 1451
    invoke-virtual {v1, v6, v11}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 1452
    .line 1453
    .line 1454
    const-string v6, "name"

    .line 1455
    .line 1456
    move-object v11, v3

    .line 1457
    check-cast v11, Likq;

    .line 1458
    .line 1459
    iget-object v11, v11, Likq;->b:Ljava/lang/String;

    .line 1460
    .line 1461
    invoke-virtual {v1, v6, v11}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 1462
    .line 1463
    .line 1464
    const-string v6, "gc_priority"

    .line 1465
    .line 1466
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1467
    .line 1468
    .line 1469
    move-result-object v4

    .line 1470
    invoke-virtual {v1, v6, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 1471
    .line 1472
    .line 1473
    const-string v4, "reservation_state"

    .line 1474
    .line 1475
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1476
    .line 1477
    .line 1478
    move-result-object v5

    .line 1479
    invoke-virtual {v1, v4, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 1480
    .line 1481
    .line 1482
    const-string v4, "reserved_size"

    .line 1483
    .line 1484
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1485
    .line 1486
    .line 1487
    move-result-object v5

    .line 1488
    invoke-virtual {v1, v4, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 1489
    .line 1490
    .line 1491
    const-string v4, "last_access_millis"

    .line 1492
    .line 1493
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1494
    .line 1495
    .line 1496
    move-result-wide v5

    .line 1497
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1498
    .line 1499
    .line 1500
    move-result-object v5

    .line 1501
    invoke-virtual {v1, v4, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 1502
    .line 1503
    .line 1504
    check-cast v2, Lipa;

    .line 1505
    .line 1506
    invoke-virtual {v2, v3, v1}, Lipa;->e(Lily;Landroid/content/ContentValues;)V

    .line 1507
    .line 1508
    .line 1509
    goto :goto_d

    .line 1510
    :cond_1c
    monitor-exit v10

    .line 1511
    return-void

    .line 1512
    :catchall_2
    move-exception v0

    .line 1513
    :goto_e
    move-object/from16 v7, p0

    .line 1514
    .line 1515
    goto :goto_f

    .line 1516
    :catchall_3
    move-exception v0

    .line 1517
    move-object/from16 v25, v9

    .line 1518
    .line 1519
    :goto_f
    monitor-exit v10
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    .line 1520
    :try_start_d
    throw v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_4

    .line 1521
    :catchall_4
    move-exception v0

    .line 1522
    goto :goto_10

    .line 1523
    :catchall_5
    move-exception v0

    .line 1524
    goto :goto_f

    .line 1525
    :catchall_6
    move-exception v0

    .line 1526
    move-object/from16 v25, v9

    .line 1527
    .line 1528
    :goto_10
    iget-object v1, v7, Lips;->j:Lilm;

    .line 1529
    .line 1530
    new-instance v2, Lipo;

    .line 1531
    .line 1532
    move-object/from16 v3, v25

    .line 1533
    .line 1534
    invoke-direct {v2, v3, v0}, Lipo;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1535
    .line 1536
    .line 1537
    invoke-virtual {v1, v2}, Lilm;->c(Lihn;)V

    .line 1538
    .line 1539
    .line 1540
    throw v0
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
.end method

.method public final p(Lily;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/ContentValues;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Landroid/content/ContentValues;-><init>(I)V

    .line 5
    .line 6
    .line 7
    const-string v1, "source"

    .line 8
    .line 9
    invoke-virtual {v0, v1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lips;->e:Lioh;

    .line 13
    .line 14
    check-cast p0, Lipa;

    .line 15
    .line 16
    invoke-virtual {p0, p1, v0}, Lipa;->e(Lily;Landroid/content/ContentValues;)V

    .line 17
    .line 18
    .line 19
    return-void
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

.method public final q(Lily;Linc;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/ContentValues;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Landroid/content/ContentValues;-><init>(I)V

    .line 5
    .line 6
    .line 7
    const-string v1, "superpack_name"

    .line 8
    .line 9
    invoke-virtual {p2}, Linc;->b()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Linc;->a()I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    const-string v1, "superpack_version"

    .line 25
    .line 26
    invoke-virtual {v0, v1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lips;->e:Lioh;

    .line 30
    .line 31
    check-cast p0, Lipa;

    .line 32
    .line 33
    invoke-virtual {p0, p1, v0}, Lipa;->e(Lily;Landroid/content/ContentValues;)V

    .line 34
    .line 35
    .line 36
    return-void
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

.method public final r(Lily;Lits;Z)Z
    .locals 6

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-virtual {p1}, Lily;->b()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0, v1}, Lips;->h(Ljava/lang/String;)Ljava/io/File;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1}, Lily;->a()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lips;->i:Lipv;

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Lipv;->b(Ljava/io/File;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    sget-object v1, Lilj;->a:Llph;

    .line 27
    .line 28
    invoke-virtual {v1}, Llns;->h()Lloq;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Llpe;

    .line 33
    .line 34
    const-string v2, "deleteFile"

    .line 35
    .line 36
    const/16 v3, 0x343

    .line 37
    .line 38
    const-string v4, "com/google/android/libraries/micore/superpacks/gc/FileManager"

    .line 39
    .line 40
    const-string v5, "FileManager.java"

    .line 41
    .line 42
    invoke-interface {v1, v4, v2, v3, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Llpe;

    .line 47
    .line 48
    invoke-virtual {p1}, Lily;->b()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-static {v0}, Lina;->g(Ljava/io/File;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-static {v2, v3}, Lina;->k(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    const-string v3, "Deleting referenced file %s!"

    .line 61
    .line 62
    invoke-interface {v1, v3, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    :cond_0
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    const/4 v2, 0x0

    .line 70
    if-eqz v1, :cond_1

    .line 71
    .line 72
    iget-object v1, p0, Lips;->g:Lilg;

    .line 73
    .line 74
    invoke-virtual {p1}, Lily;->b()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v1, v3, v0, p2}, Lilg;->b(Ljava/lang/String;Ljava/io/File;Lits;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_1

    .line 83
    .line 84
    iget-object v0, p0, Lips;->j:Lilm;

    .line 85
    .line 86
    new-instance v1, Lipp;

    .line 87
    .line 88
    invoke-direct {v1, p0, p1, p2}, Lipp;-><init>(Lips;Lily;Lits;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v1}, Lilm;->c(Lihn;)V

    .line 92
    .line 93
    .line 94
    const/4 v2, 0x1

    .line 95
    :cond_1
    if-eqz p3, :cond_2

    .line 96
    .line 97
    iget-object p0, p0, Lips;->e:Lioh;

    .line 98
    .line 99
    invoke-interface {p0, p1}, Lioh;->b(Lily;)V

    .line 100
    .line 101
    .line 102
    :cond_2
    return v2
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
.end method

.method public final s(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lips;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Lips;->d:Ljava/util/Map;

    .line 5
    .line 6
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Liqb;

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    iget-boolean p0, p0, Liqb;->c:Z

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    :cond_0
    monitor-exit v0

    .line 21
    return p1

    .line 22
    :catchall_0
    move-exception p0

    .line 23
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    throw p0
    .line 25
.end method

.method public final t(Ljava/util/List;Lits;)I
    .locals 3

    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lily;

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {p0, v1, p2, v2}, Lips;->r(Lily;Lits;Z)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    add-int/lit8 v0, v0, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    return v0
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

.method public final v(Ljava/io/PrintWriter;Z)V
    .locals 11

    .line 1
    iget-object v0, p0, Lips;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    const-string v1, "## FileManager status report"

    .line 5
    .line 6
    invoke-virtual {p1, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 10
    .line 11
    const-string v2, "- root dir: %s\n"

    .line 12
    .line 13
    iget-object v3, p0, Lips;->h:Ljava/io/File;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {p1, v1, v2, v3}, Ljava/io/PrintWriter;->printf(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/PrintWriter;

    .line 24
    .line 25
    .line 26
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 27
    .line 28
    const-string v2, "- gc min ttl: %d ms\n"

    .line 29
    .line 30
    iget-wide v3, p0, Lips;->l:J

    .line 31
    .line 32
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {p1, v1, v2, v3}, Ljava/io/PrintWriter;->printf(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/PrintWriter;

    .line 41
    .line 42
    .line 43
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 44
    .line 45
    const-string v2, "- last gc: %s\n"

    .line 46
    .line 47
    iget-wide v3, p0, Lips;->m:J

    .line 48
    .line 49
    const-wide/16 v5, 0x0

    .line 50
    .line 51
    cmp-long v5, v3, v5

    .line 52
    .line 53
    if-nez v5, :cond_0

    .line 54
    .line 55
    const-string v3, "never"

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    invoke-static {v3, v4}, Lina;->e(J)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    :goto_0
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-virtual {p1, v1, v2, v3}, Ljava/io/PrintWriter;->printf(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/PrintWriter;

    .line 67
    .line 68
    .line 69
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 70
    .line 71
    const-string v2, "- free space on device storage: %s\n"

    .line 72
    .line 73
    iget-object v3, p0, Lips;->h:Ljava/io/File;

    .line 74
    .line 75
    invoke-static {v3}, Limm;->a(Ljava/io/File;)J

    .line 76
    .line 77
    .line 78
    move-result-wide v3

    .line 79
    invoke-static {v3, v4}, Lina;->d(J)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-virtual {p1, v1, v2, v3}, Ljava/io/PrintWriter;->printf(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/PrintWriter;

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1}, Ljava/io/PrintWriter;->println()V

    .line 91
    .line 92
    .line 93
    iget-object v1, p0, Lips;->i:Lipv;

    .line 94
    .line 95
    invoke-virtual {v1, p1, p2}, Lipv;->v(Ljava/io/PrintWriter;Z)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1}, Ljava/io/PrintWriter;->println()V

    .line 99
    .line 100
    .line 101
    const-string v1, "## Namespace table"

    .line 102
    .line 103
    invoke-virtual {p1, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-static {}, Limq;->a()Limp;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    const/16 v2, 0x7c

    .line 111
    .line 112
    invoke-virtual {v1, v2}, Limp;->b(C)V

    .line 113
    .line 114
    .line 115
    invoke-static {}, Lina;->a()Limo;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    const-string v3, "namespace"

    .line 120
    .line 121
    iput-object v3, v1, Limp;->a:Ljava/lang/String;

    .line 122
    .line 123
    invoke-virtual {v1}, Limp;->a()Limq;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-virtual {v2, v3}, Limo;->b(Limq;)V

    .line 128
    .line 129
    .line 130
    const-string v3, "quota"

    .line 131
    .line 132
    iput-object v3, v1, Limp;->a:Ljava/lang/String;

    .line 133
    .line 134
    invoke-virtual {v1}, Limp;->a()Limq;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    invoke-virtual {v2, v3}, Limo;->b(Limq;)V

    .line 139
    .line 140
    .line 141
    const-string v3, "total reserved"

    .line 142
    .line 143
    iput-object v3, v1, Limp;->a:Ljava/lang/String;

    .line 144
    .line 145
    invoke-virtual {v1}, Limp;->a()Limq;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    invoke-virtual {v2, v3}, Limo;->b(Limq;)V

    .line 150
    .line 151
    .line 152
    const-string v3, "total used"

    .line 153
    .line 154
    iput-object v3, v1, Limp;->a:Ljava/lang/String;

    .line 155
    .line 156
    invoke-virtual {v1}, Limp;->a()Limq;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    invoke-virtual {v2, v3}, Limo;->b(Limq;)V

    .line 161
    .line 162
    .line 163
    const-string v3, "gc prio"

    .line 164
    .line 165
    iput-object v3, v1, Limp;->a:Ljava/lang/String;

    .line 166
    .line 167
    invoke-virtual {v1}, Limp;->a()Limq;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    invoke-virtual {v2, v3}, Limo;->b(Limq;)V

    .line 172
    .line 173
    .line 174
    const-string v3, "gc behavior"

    .line 175
    .line 176
    iput-object v3, v1, Limp;->a:Ljava/lang/String;

    .line 177
    .line 178
    invoke-virtual {v1}, Limp;->a()Limq;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    invoke-virtual {v2, v1}, Limo;->b(Limq;)V

    .line 183
    .line 184
    .line 185
    const-string v1, "-There are no registered namespaces-"

    .line 186
    .line 187
    iput-object v1, v2, Limo;->b:Ljava/lang/String;

    .line 188
    .line 189
    iget-object v1, p0, Lips;->d:Ljava/util/Map;

    .line 190
    .line 191
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 200
    .line 201
    .line 202
    move-result v3

    .line 203
    if-eqz v3, :cond_2

    .line 204
    .line 205
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    check-cast v3, Liqb;

    .line 210
    .line 211
    iget-boolean v4, v3, Liqb;->c:Z

    .line 212
    .line 213
    if-eqz v4, :cond_1

    .line 214
    .line 215
    const-string v4, "(detached)"

    .line 216
    .line 217
    :goto_2
    move-object v6, v4

    .line 218
    goto :goto_3

    .line 219
    :cond_1
    iget-wide v4, v3, Liqb;->b:J

    .line 220
    .line 221
    invoke-static {v4, v5}, Lina;->i(J)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    goto :goto_2

    .line 226
    :goto_3
    const-string v4, ""

    .line 227
    .line 228
    const-string v5, ""
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 229
    .line 230
    :try_start_1
    iget-object v7, v3, Liqb;->a:Ljava/lang/String;

    .line 231
    .line 232
    sget-object v8, Lips;->a:Lkzk;

    .line 233
    .line 234
    invoke-virtual {p0, v7, v8}, Lips;->l(Ljava/lang/String;Lkzk;)Ljava/util/Map;

    .line 235
    .line 236
    .line 237
    move-result-object v7

    .line 238
    invoke-interface {v7}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 239
    .line 240
    .line 241
    move-result-object v8

    .line 242
    invoke-static {v8}, Lhgz;->q(Ljava/util/Collection;)J

    .line 243
    .line 244
    .line 245
    move-result-wide v8

    .line 246
    invoke-static {v8, v9}, Lina;->d(J)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v4

    .line 250
    invoke-interface {v7}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 251
    .line 252
    .line 253
    move-result-object v7

    .line 254
    invoke-static {v7}, Lhgz;->r(Ljava/util/Collection;)J

    .line 255
    .line 256
    .line 257
    move-result-wide v7

    .line 258
    invoke-static {v7, v8}, Lina;->d(J)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v5
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 262
    goto :goto_4

    .line 263
    :catch_0
    move-exception v7

    .line 264
    :try_start_2
    sget-object v8, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 265
    .line 266
    const-string v9, "Error reading file stats: %s\n"

    .line 267
    .line 268
    invoke-virtual {v7}, Ljava/io/IOException;->toString()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v7

    .line 272
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v7

    .line 276
    invoke-virtual {p1, v8, v9, v7}, Ljava/io/PrintWriter;->printf(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/PrintWriter;

    .line 277
    .line 278
    .line 279
    :goto_4
    move-object v7, v4

    .line 280
    move-object v8, v5

    .line 281
    iget-object v5, v3, Liqb;->a:Ljava/lang/String;

    .line 282
    .line 283
    invoke-virtual {p0, v5}, Lips;->b(Ljava/lang/String;)Likz;

    .line 284
    .line 285
    .line 286
    move-result-object v9

    .line 287
    iget-object v3, p0, Lips;->n:Likh;

    .line 288
    .line 289
    invoke-virtual {v3, v5}, Likh;->a(Ljava/lang/String;)I

    .line 290
    .line 291
    .line 292
    move-result v3

    .line 293
    invoke-static {v3}, Lina;->f(I)Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v10

    .line 297
    filled-new-array/range {v5 .. v10}, [Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v3

    .line 301
    invoke-virtual {v2, v3}, Limo;->c([Ljava/lang/Object;)V

    .line 302
    .line 303
    .line 304
    goto :goto_1

    .line 305
    :cond_2
    invoke-virtual {v2}, Limo;->a()Limt;

    .line 306
    .line 307
    .line 308
    move-result-object v1

    .line 309
    invoke-virtual {v1, p1}, Limt;->m(Ljava/io/PrintWriter;)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {p1}, Ljava/io/PrintWriter;->println()V

    .line 313
    .line 314
    .line 315
    iget-object v1, p0, Lips;->e:Lioh;

    .line 316
    .line 317
    check-cast v1, Lipa;

    .line 318
    .line 319
    iget-object v1, v1, Lipa;->c:Limj;

    .line 320
    .line 321
    invoke-interface {v1, p1, p2}, Limj;->v(Ljava/io/PrintWriter;Z)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {p1}, Ljava/io/PrintWriter;->println()V

    .line 325
    .line 326
    .line 327
    iget-object p0, p0, Lips;->q:Lilf;

    .line 328
    .line 329
    invoke-virtual {p0, p1, p2}, Lilf;->v(Ljava/io/PrintWriter;Z)V

    .line 330
    .line 331
    .line 332
    monitor-exit v0

    .line 333
    return-void

    .line 334
    :catchall_0
    move-exception p0

    .line 335
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 336
    throw p0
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
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
.end method
