.class public final Lied;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Liep;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Licd;

.field public final c:Lhvh;

.field public final d:Lhxn;

.field public final e:Lhvk;

.field public final f:Liet;

.field public final g:Lhvs;

.field public final h:I

.field public final i:J

.field public final j:Ljava/lang/String;

.field public final k:Lkzi;

.field public final l:Ljava/util/concurrent/Executor;

.field public final m:I

.field public final n:Lnzn;

.field private final o:Lhuz;


# direct methods
.method public constructor <init>(Landroid/content/Context;Licd;Lnzn;Lhvh;ILhxn;Lhvk;Liet;Lhvs;IJLjava/lang/String;Lkzi;Lhuz;Ljava/util/concurrent/Executor;)V
    .locals 3

    .line 1
    move-object v0, p0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    .line 4
    .line 5
    move-object v1, p1

    .line 6
    iput-object v1, v0, Lied;->a:Landroid/content/Context;

    .line 7
    .line 8
    move-object v1, p2

    .line 9
    iput-object v1, v0, Lied;->b:Licd;

    .line 10
    .line 11
    move-object v1, p3

    .line 12
    iput-object v1, v0, Lied;->n:Lnzn;

    .line 13
    .line 14
    move-object v1, p4

    .line 15
    iput-object v1, v0, Lied;->c:Lhvh;

    .line 16
    .line 17
    move v1, p5

    .line 18
    iput v1, v0, Lied;->m:I

    .line 19
    .line 20
    move-object v1, p6

    .line 21
    iput-object v1, v0, Lied;->d:Lhxn;

    .line 22
    .line 23
    move-object v1, p7

    .line 24
    iput-object v1, v0, Lied;->e:Lhvk;

    .line 25
    .line 26
    move-object v1, p8

    .line 27
    iput-object v1, v0, Lied;->f:Liet;

    .line 28
    .line 29
    move-object v1, p9

    .line 30
    iput-object v1, v0, Lied;->g:Lhvs;

    .line 31
    .line 32
    move v1, p10

    .line 33
    iput v1, v0, Lied;->h:I

    .line 34
    .line 35
    move-wide v1, p11

    .line 36
    iput-wide v1, v0, Lied;->i:J

    .line 37
    .line 38
    move-object/from16 v1, p13

    .line 39
    .line 40
    iput-object v1, v0, Lied;->j:Ljava/lang/String;

    .line 41
    .line 42
    move-object/from16 v1, p14

    .line 43
    .line 44
    iput-object v1, v0, Lied;->k:Lkzi;

    .line 45
    .line 46
    move-object/from16 v1, p15

    .line 47
    .line 48
    iput-object v1, v0, Lied;->o:Lhuz;

    .line 49
    .line 50
    move-object/from16 v1, p16

    .line 51
    .line 52
    iput-object v1, v0, Lied;->l:Ljava/util/concurrent/Executor;

    .line 53
    .line 54
    return-void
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
.method public final a(Landroid/net/Uri;)Lman;
    .locals 10

    .line 1
    sget v0, Liey;->a:I

    .line 2
    .line 3
    iget-object v0, p0, Lied;->n:Lnzn;

    .line 4
    .line 5
    iget-object v1, p0, Lied;->e:Lhvk;

    .line 6
    .line 7
    iget-object v1, v1, Lhvk;->e:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0, p1, v1}, Liei;->d(Lnzn;Landroid/net/Uri;Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lied;->e:Lhvk;

    .line 16
    .line 17
    iget-object v0, v0, Lhvk;->e:Ljava/lang/String;

    .line 18
    .line 19
    const-string v1, "DeltaFileDownloaderCallbackImpl"

    .line 20
    .line 21
    filled-new-array {v1, p1, v0}, [Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "%s: Downloaded delta file at uri = %s, checksum = %s verification failed"

    .line 26
    .line 27
    invoke-static {v1, v0}, Liey;->f(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lhuu;->a()Lkob;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sget-object v1, Lhut;->B:Lhut;

    .line 35
    .line 36
    iput-object v1, v0, Lkob;->d:Ljava/lang/Object;

    .line 37
    .line 38
    invoke-virtual {v0}, Lkob;->a()Lhuu;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iget-object v1, p0, Lied;->b:Licd;

    .line 43
    .line 44
    iget-object v2, p0, Lied;->c:Lhvh;

    .line 45
    .line 46
    iget v3, p0, Lied;->m:I

    .line 47
    .line 48
    iget-object v4, p0, Lied;->n:Lnzn;

    .line 49
    .line 50
    iget-object v5, p0, Lied;->e:Lhvk;

    .line 51
    .line 52
    iget-object v7, p0, Lied;->f:Liet;

    .line 53
    .line 54
    iget-object v8, p0, Lied;->o:Lhuz;

    .line 55
    .line 56
    iget-object v9, p0, Lied;->l:Ljava/util/concurrent/Executor;

    .line 57
    .line 58
    iget-object v6, v5, Lhvk;->e:Ljava/lang/String;

    .line 59
    .line 60
    move-object v5, p1

    .line 61
    invoke-static/range {v1 .. v9}, Lieh;->d(Licd;Lhvh;ILnzn;Landroid/net/Uri;Ljava/lang/String;Liet;Lhuz;Ljava/util/concurrent/Executor;)Lman;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-static {p1}, Lihe;->d(Lman;)Lihe;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    new-instance v1, Lieb;

    .line 70
    .line 71
    const/4 v2, 0x1

    .line 72
    invoke-direct {v1, v0, v2}, Lieb;-><init>(Lhuu;I)V

    .line 73
    .line 74
    .line 75
    iget-object v2, p0, Lied;->l:Ljava/util/concurrent/Executor;

    .line 76
    .line 77
    const-class v3, Ljava/io/IOException;

    .line 78
    .line 79
    invoke-virtual {p1, v3, v1, v2}, Lihe;->b(Ljava/lang/Class;Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    new-instance v1, Lieb;

    .line 84
    .line 85
    const/4 v2, 0x0

    .line 86
    invoke-direct {v1, v0, v2}, Lieb;-><init>(Lhuu;I)V

    .line 87
    .line 88
    .line 89
    iget-object p0, p0, Lied;->l:Ljava/util/concurrent/Executor;

    .line 90
    .line 91
    invoke-virtual {p1, v1, p0}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0

    .line 96
    :cond_0
    invoke-static {p1}, Lhie;->h(Landroid/net/Uri;)Landroid/net/Uri;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    sget-object v1, Lhvw;->a:Lhvw;

    .line 101
    .line 102
    invoke-virtual {v1}, Lmnz;->createBuilder()Lmns;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    iget-object v2, p0, Lied;->e:Lhvk;

    .line 107
    .line 108
    iget-object v2, v2, Lhvk;->g:Lhvf;

    .line 109
    .line 110
    if-nez v2, :cond_1

    .line 111
    .line 112
    sget-object v2, Lhvf;->a:Lhvf;

    .line 113
    .line 114
    :cond_1
    iget-object v2, v2, Lhvf;->b:Ljava/lang/String;

    .line 115
    .line 116
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 117
    .line 118
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    if-nez v3, :cond_2

    .line 123
    .line 124
    invoke-virtual {v1}, Lmns;->o()V

    .line 125
    .line 126
    .line 127
    :cond_2
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 128
    .line 129
    move-object v4, v3

    .line 130
    check-cast v4, Lhvw;

    .line 131
    .line 132
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    iget v5, v4, Lhvw;->b:I

    .line 136
    .line 137
    or-int/lit8 v5, v5, 0x4

    .line 138
    .line 139
    iput v5, v4, Lhvw;->b:I

    .line 140
    .line 141
    iput-object v2, v4, Lhvw;->e:Ljava/lang/String;

    .line 142
    .line 143
    iget v2, p0, Lied;->m:I

    .line 144
    .line 145
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    if-nez v3, :cond_3

    .line 150
    .line 151
    invoke-virtual {v1}, Lmns;->o()V

    .line 152
    .line 153
    .line 154
    :cond_3
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 155
    .line 156
    check-cast v3, Lhvw;

    .line 157
    .line 158
    add-int/lit8 v2, v2, -0x1

    .line 159
    .line 160
    iput v2, v3, Lhvw;->f:I

    .line 161
    .line 162
    iget v2, v3, Lhvw;->b:I

    .line 163
    .line 164
    or-int/lit8 v2, v2, 0x8

    .line 165
    .line 166
    iput v2, v3, Lhvw;->b:I

    .line 167
    .line 168
    invoke-virtual {v1}, Lmns;->j()Lmnz;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    check-cast v1, Lhvw;

    .line 173
    .line 174
    iget-object v2, p0, Lied;->b:Licd;

    .line 175
    .line 176
    invoke-interface {v2, v1}, Licd;->e(Lhvw;)Lman;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    new-instance v3, Liea;

    .line 181
    .line 182
    invoke-direct {v3, p0, v1, v0, p1}, Liea;-><init>(Lied;Lhvw;Landroid/net/Uri;Landroid/net/Uri;)V

    .line 183
    .line 184
    .line 185
    iget-object p1, p0, Lied;->l:Ljava/util/concurrent/Executor;

    .line 186
    .line 187
    invoke-static {v2, v3, p1}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    new-instance v1, Liec;

    .line 192
    .line 193
    invoke-direct {v1, p0, v0}, Liec;-><init>(Lied;Landroid/net/Uri;)V

    .line 194
    .line 195
    .line 196
    iget-object p0, p0, Lied;->l:Ljava/util/concurrent/Executor;

    .line 197
    .line 198
    invoke-static {p1, v1, p0}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    return-object p0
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
.end method

.method public final b(Lhuu;)Lman;
    .locals 3

    .line 1
    iget-object v0, p0, Lied;->c:Lhvh;

    .line 2
    .line 3
    iget-object v0, v0, Lhvh;->g:Ljava/lang/String;

    .line 4
    .line 5
    sget v0, Liey;->a:I

    .line 6
    .line 7
    iget-object p1, p1, Lhuu;->a:Lhut;

    .line 8
    .line 9
    sget-object v0, Lhut;->B:Lhut;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lhut;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lied;->c:Lhvh;

    .line 18
    .line 19
    iget v0, p0, Lied;->m:I

    .line 20
    .line 21
    iget-object v1, p0, Lied;->b:Licd;

    .line 22
    .line 23
    iget-object p0, p0, Lied;->l:Ljava/util/concurrent/Executor;

    .line 24
    .line 25
    sget-object v2, Lhvr;->f:Lhvr;

    .line 26
    .line 27
    invoke-static {v2, p1, v0, v1, p0}, Lieh;->c(Lhvr;Lhvh;ILicd;Ljava/util/concurrent/Executor;)Lman;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_0
    iget-object p1, p0, Lied;->c:Lhvh;

    .line 33
    .line 34
    iget v0, p0, Lied;->m:I

    .line 35
    .line 36
    iget-object v1, p0, Lied;->b:Licd;

    .line 37
    .line 38
    iget-object p0, p0, Lied;->l:Ljava/util/concurrent/Executor;

    .line 39
    .line 40
    sget-object v2, Lhvr;->d:Lhvr;

    .line 41
    .line 42
    invoke-static {v2, p1, v0, v1, p0}, Lieh;->c(Lhvr;Lhvh;ILicd;Ljava/util/concurrent/Executor;)Lman;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0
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
