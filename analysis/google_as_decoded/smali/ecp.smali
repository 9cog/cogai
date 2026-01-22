.class public final Lecp;
.super Lecj;
.source "PG"


# static fields
.field private static final b:Llph;


# instance fields
.field private final c:Lecy;

.field private final d:Ljava/lang/String;

.field private final e:Liwp;

.field private final f:Ljava/lang/String;

.field private final g:Ledf;

.field private h:I

.field private final i:Lcsx;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflf;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lecp;->b:Llph;

    .line 4
    .line 5
    return-void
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

.method public constructor <init>(Lecy;Ljava/lang/String;Ledf;Lcsx;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lecj;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lecp;->c:Lecy;

    .line 5
    .line 6
    invoke-interface {p1}, Lecy;->e()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lecp;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p2, p0, Lecp;->f:Ljava/lang/String;

    .line 13
    .line 14
    invoke-interface {p1}, Lecy;->a()Liwp;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lecp;->e:Liwp;

    .line 19
    .line 20
    iput-object p3, p0, Lecp;->g:Ledf;

    .line 21
    .line 22
    const/4 p1, -0x1

    .line 23
    iput p1, p0, Lecp;->h:I

    .line 24
    .line 25
    iput-object p4, p0, Lecp;->i:Lcsx;

    .line 26
    .line 27
    return-void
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


# virtual methods
.method protected final b()Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, Lecp;->c:Lecy;

    .line 2
    .line 3
    invoke-interface {v0}, Lecy;->f()Lhmg;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, -0x1

    .line 8
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v0, v2}, Lhmg;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/Integer;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const-string v2, "compute"

    .line 23
    .line 24
    const-string v3, "com/google/android/apps/miphone/aiai/common/config/FileModelReader"

    .line 25
    .line 26
    const-string v4, "FileModelReader.java"

    .line 27
    .line 28
    if-eq v0, v1, :cond_4

    .line 29
    .line 30
    iget-object v1, p0, Lecp;->c:Lecy;

    .line 31
    .line 32
    invoke-interface {v1, v0}, Lecy;->d(I)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    goto/16 :goto_0

    .line 39
    .line 40
    :cond_0
    iget-object v0, p0, Lecp;->e:Liwp;

    .line 41
    .line 42
    iget-object v1, p0, Lecp;->d:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Liwp;->b(Ljava/lang/String;)Linv;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-nez v0, :cond_1

    .line 49
    .line 50
    sget-object v0, Lecp;->b:Llph;

    .line 51
    .line 52
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Llpe;

    .line 57
    .line 58
    const/16 v1, 0x52

    .line 59
    .line 60
    invoke-interface {v0, v3, v2, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Llpe;

    .line 65
    .line 66
    iget-object v1, p0, Lecp;->d:Ljava/lang/String;

    .line 67
    .line 68
    const-string v2, "Can\'t load model pack %s; using default"

    .line 69
    .line 70
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, Lecp;->g:Ledf;

    .line 74
    .line 75
    iget v1, v0, Ledf;->b:I

    .line 76
    .line 77
    iput v1, p0, Lecp;->h:I

    .line 78
    .line 79
    iget-object p0, v0, Ledf;->a:Ljava/lang/Object;

    .line 80
    .line 81
    return-object p0

    .line 82
    :cond_1
    iget-object v1, p0, Lecp;->f:Ljava/lang/String;

    .line 83
    .line 84
    iget-object v5, v0, Linv;->b:Llgy;

    .line 85
    .line 86
    invoke-virtual {v5, v1}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    check-cast v1, Lins;

    .line 91
    .line 92
    if-nez v1, :cond_2

    .line 93
    .line 94
    sget-object v0, Lecp;->b:Llph;

    .line 95
    .line 96
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    check-cast v0, Llpe;

    .line 101
    .line 102
    const/16 v1, 0x59

    .line 103
    .line 104
    invoke-interface {v0, v3, v2, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Llpe;

    .line 109
    .line 110
    iget-object v1, p0, Lecp;->d:Ljava/lang/String;

    .line 111
    .line 112
    const-string v2, "Pack dir not found for model pack %s"

    .line 113
    .line 114
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    iget-object v0, p0, Lecp;->g:Ledf;

    .line 118
    .line 119
    iget v1, v0, Ledf;->b:I

    .line 120
    .line 121
    iput v1, p0, Lecp;->h:I

    .line 122
    .line 123
    iget-object p0, v0, Ledf;->a:Ljava/lang/Object;

    .line 124
    .line 125
    return-object p0

    .line 126
    :cond_2
    iget-object v1, v1, Lins;->b:Ljava/lang/String;

    .line 127
    .line 128
    new-instance v5, Ljava/io/File;

    .line 129
    .line 130
    invoke-direct {v5, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    :try_start_0
    sget-object v1, Lecp;->b:Llph;

    .line 134
    .line 135
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    check-cast v1, Llpe;

    .line 140
    .line 141
    const/16 v6, 0x60

    .line 142
    .line 143
    invoke-interface {v1, v3, v2, v6, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    check-cast v1, Llpe;

    .line 148
    .line 149
    const-string v6, "Reloading model for %s:%s"

    .line 150
    .line 151
    iget-object v7, p0, Lecp;->d:Ljava/lang/String;

    .line 152
    .line 153
    iget-object v8, p0, Lecp;->f:Ljava/lang/String;

    .line 154
    .line 155
    invoke-interface {v1, v6, v7, v8}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    iget-object v0, v0, Linv;->a:Linc;

    .line 159
    .line 160
    if-eqz v0, :cond_3

    .line 161
    .line 162
    invoke-virtual {v0}, Linc;->a()I

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    iput v0, p0, Lecp;->h:I

    .line 167
    .line 168
    iget-object v0, p0, Lecp;->i:Lcsx;

    .line 169
    .line 170
    invoke-virtual {v5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    iget-object v6, v0, Lcsx;->a:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast v6, Ljava/lang/String;

    .line 177
    .line 178
    filled-new-array {v6}, [Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v6

    .line 182
    invoke-static {v1, v6}, Lj$/nio/file/Path$-CC;->of(Ljava/lang/String;[Ljava/lang/String;)Lj$/nio/file/Path;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-interface {v1}, Lj$/nio/file/Path;->toFile()Ljava/io/File;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    new-instance v6, Ljava/io/FileInputStream;

    .line 191
    .line 192
    invoke-direct {v6, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 193
    .line 194
    .line 195
    new-instance v1, Ljava/io/BufferedInputStream;

    .line 196
    .line 197
    invoke-direct {v1, v6}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    .line 198
    .line 199
    .line 200
    iget-object v0, v0, Lcsx;->b:Ljava/lang/Object;

    .line 201
    .line 202
    invoke-interface {v0, v1}, Leco;->a(Ljava/io/InputStream;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    return-object p0

    .line 207
    :cond_3
    new-instance v0, Lilp;

    .line 208
    .line 209
    const-string v1, "Superpack does not have associated versioned name."

    .line 210
    .line 211
    invoke-direct {v0, v1}, Lilp;-><init>(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    throw v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 215
    :catch_0
    move-exception v0

    .line 216
    sget-object v1, Lecp;->b:Llph;

    .line 217
    .line 218
    invoke-virtual {v1}, Llns;->g()Lloq;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    check-cast v1, Llpe;

    .line 223
    .line 224
    invoke-interface {v1, v0}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    check-cast v0, Llpe;

    .line 229
    .line 230
    const/16 v1, 0x69

    .line 231
    .line 232
    invoke-interface {v0, v3, v2, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    check-cast v0, Llpe;

    .line 237
    .line 238
    iget-object v1, p0, Lecp;->f:Ljava/lang/String;

    .line 239
    .line 240
    const-string v2, "Couldn\'t read model file for %s [%s]"

    .line 241
    .line 242
    invoke-interface {v0, v2, v1, v5}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    iget-object v0, p0, Lecp;->e:Liwp;

    .line 246
    .line 247
    iget-object v1, p0, Lecp;->d:Ljava/lang/String;

    .line 248
    .line 249
    invoke-virtual {v0, v1}, Liwp;->c(Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    iget-object v0, p0, Lecp;->g:Ledf;

    .line 253
    .line 254
    iget v1, v0, Ledf;->b:I

    .line 255
    .line 256
    iput v1, p0, Lecp;->h:I

    .line 257
    .line 258
    iget-object p0, v0, Ledf;->a:Ljava/lang/Object;

    .line 259
    .line 260
    return-object p0

    .line 261
    :cond_4
    :goto_0
    sget-object v1, Lecp;->b:Llph;

    .line 262
    .line 263
    invoke-virtual {v1}, Llns;->h()Lloq;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    check-cast v1, Llpe;

    .line 268
    .line 269
    const/16 v5, 0x4b

    .line 270
    .line 271
    invoke-interface {v1, v3, v2, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    check-cast v1, Llpe;

    .line 276
    .line 277
    const-string v2, "pendingVersion[%s] is NO_VERSION or isBuiltinModel"

    .line 278
    .line 279
    invoke-interface {v1, v2, v0}, Llpe;->t(Ljava/lang/String;I)V

    .line 280
    .line 281
    .line 282
    iget-object v0, p0, Lecp;->g:Ledf;

    .line 283
    .line 284
    iget v1, v0, Ledf;->b:I

    .line 285
    .line 286
    iput v1, p0, Lecp;->h:I

    .line 287
    .line 288
    iget-object p0, v0, Ledf;->a:Ljava/lang/Object;

    .line 289
    .line 290
    return-object p0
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

.method public final f()I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lecj;->c()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iget p0, p0, Lecp;->h:I

    .line 5
    .line 6
    return p0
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
