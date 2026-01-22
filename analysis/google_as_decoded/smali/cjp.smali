.class public final Lcjp;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcji;


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Lcjr;

.field public final c:Ljava/util/concurrent/atomic/AtomicReference;

.field public final d:Ljava/util/concurrent/atomic/AtomicReference;

.field public final e:Ljava/util/concurrent/atomic/AtomicReference;

.field public final f:Ljava/util/concurrent/atomic/AtomicReference;

.field public final g:Ljava/util/Set;

.field private final h:Landroid/content/Context;

.field private final i:Lebv;

.field private final j:Lj$/util/Optional;

.field private final k:Ljava/util/concurrent/atomic/AtomicReference;

.field private final l:Lj$/util/Optional;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcjp;->a:Llph;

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

.method public constructor <init>(Landroid/content/Context;Lcjr;Lj$/util/Optional;Lj$/util/Optional;Lebv;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcjp;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 11
    .line 12
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcjp;->d:Ljava/util/concurrent/atomic/AtomicReference;

    .line 18
    .line 19
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 20
    .line 21
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcjp;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 25
    .line 26
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 27
    .line 28
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcjp;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 32
    .line 33
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 34
    .line 35
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcjp;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 39
    .line 40
    invoke-static {}, Lhie;->u()Ljava/util/Set;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Lcjp;->g:Ljava/util/Set;

    .line 45
    .line 46
    iput-object p1, p0, Lcjp;->h:Landroid/content/Context;

    .line 47
    .line 48
    iput-object p2, p0, Lcjp;->b:Lcjr;

    .line 49
    .line 50
    iput-object p3, p0, Lcjp;->j:Lj$/util/Optional;

    .line 51
    .line 52
    iput-object p4, p0, Lcjp;->l:Lj$/util/Optional;

    .line 53
    .line 54
    iput-object p5, p0, Lcjp;->i:Lebv;

    .line 55
    .line 56
    new-instance p1, Lcjo;

    .line 57
    .line 58
    invoke-direct {p1, p0}, Lcjo;-><init>(Lcjp;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p2, p1}, Lhdv;->g(Lhel;)V

    .line 62
    .line 63
    .line 64
    return-void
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

.method private final an(Z)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {v0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcjk;

    .line 8
    .line 9
    iget-boolean v0, v0, Lcjk;->ao:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    return p0

    .line 15
    :cond_0
    if-nez p1, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, Lcjp;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-nez p1, :cond_2

    .line 24
    .line 25
    :cond_1
    invoke-virtual {p0}, Lcjp;->B()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iget-object v0, p0, Lcjp;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 30
    .line 31
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    iget-object p0, p0, Lcjp;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 39
    .line 40
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 45
    .line 46
    invoke-static {p0, p1}, La;->m(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    return p0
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


# virtual methods
.method public final A(Lcjh;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->g:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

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
.end method

.method public final B()Z
    .locals 10

    .line 1
    iget-object v0, p0, Lcjp;->h:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 16
    .line 17
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Lcjk;

    .line 22
    .line 23
    iget-object p0, p0, Lcjk;->at:Ljava/lang/String;

    .line 24
    .line 25
    sget-object v1, Lcju;->a:Llph;

    .line 26
    .line 27
    const-string v1, "All"

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    const/4 v2, 0x1

    .line 34
    const-string v3, "isSupportedLanguagesAvailableForEc"

    .line 35
    .line 36
    const-string v4, "com/google/android/apps/miphone/aiai/captions/config/util/CaptionsConfigUtil"

    .line 37
    .line 38
    const-string v5, "CaptionsConfigUtil.java"

    .line 39
    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    sget-object p0, Lcju;->a:Llph;

    .line 43
    .line 44
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast p0, Llpe;

    .line 49
    .line 50
    const/16 v0, 0x5d

    .line 51
    .line 52
    invoke-interface {p0, v4, v3, v0, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    check-cast p0, Llpe;

    .line 57
    .line 58
    const-string v0, "isSupportedLanguagesAvailableForEc(): All languages are supported for EC"

    .line 59
    .line 60
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    goto/16 :goto_1

    .line 64
    .line 65
    :cond_0
    invoke-static {p0}, Lcju;->a(Ljava/lang/String;)Llhz;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    const/4 v1, 0x0

    .line 70
    move v6, v1

    .line 71
    :goto_0
    invoke-virtual {v0}, Landroid/os/LocaleList;->size()I

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    if-ge v6, v7, :cond_3

    .line 76
    .line 77
    invoke-virtual {v0, v6}, Landroid/os/LocaleList;->get(I)Ljava/util/Locale;

    .line 78
    .line 79
    .line 80
    move-result-object v7

    .line 81
    new-instance v8, Ljava/util/Locale$Builder;

    .line 82
    .line 83
    invoke-direct {v8}, Ljava/util/Locale$Builder;-><init>()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v7}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v9

    .line 90
    invoke-virtual {v8, v9}, Ljava/util/Locale$Builder;->setLanguage(Ljava/lang/String;)Ljava/util/Locale$Builder;

    .line 91
    .line 92
    .line 93
    move-result-object v8

    .line 94
    invoke-virtual {v7}, Ljava/util/Locale;->getScript()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v9

    .line 98
    invoke-virtual {v8, v9}, Ljava/util/Locale$Builder;->setScript(Ljava/lang/String;)Ljava/util/Locale$Builder;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    invoke-virtual {v7}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v7

    .line 106
    invoke-virtual {v8, v7}, Ljava/util/Locale$Builder;->setRegion(Ljava/lang/String;)Ljava/util/Locale$Builder;

    .line 107
    .line 108
    .line 109
    move-result-object v7

    .line 110
    invoke-virtual {v7}, Ljava/util/Locale$Builder;->build()Ljava/util/Locale;

    .line 111
    .line 112
    .line 113
    move-result-object v7

    .line 114
    invoke-virtual {v7}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v8

    .line 118
    invoke-virtual {p0, v8}, Llhz;->contains(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v8

    .line 122
    if-eqz v8, :cond_1

    .line 123
    .line 124
    sget-object p0, Lcju;->a:Llph;

    .line 125
    .line 126
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    check-cast p0, Llpe;

    .line 131
    .line 132
    const/16 v0, 0x67

    .line 133
    .line 134
    invoke-interface {p0, v4, v3, v0, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    check-cast p0, Llpe;

    .line 139
    .line 140
    invoke-virtual {v7}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    const-string v1, "isSupportedLanguagesAvailableForEc(): locale: %s is supported for EC"

    .line 145
    .line 146
    invoke-interface {p0, v1, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_1
    invoke-virtual {v7}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v8

    .line 154
    invoke-virtual {p0, v8}, Llhz;->contains(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v8

    .line 158
    if-eqz v8, :cond_2

    .line 159
    .line 160
    sget-object p0, Lcju;->a:Llph;

    .line 161
    .line 162
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    check-cast p0, Llpe;

    .line 167
    .line 168
    const/16 v0, 0x6c

    .line 169
    .line 170
    invoke-interface {p0, v4, v3, v0, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    check-cast p0, Llpe;

    .line 175
    .line 176
    invoke-virtual {v7}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    const-string v1, "isSupportedLanguagesAvailableForEc(): language: %s is supported for EC"

    .line 181
    .line 182
    invoke-interface {p0, v1, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    goto :goto_1

    .line 186
    :cond_2
    add-int/lit8 v6, v6, 0x1

    .line 187
    .line 188
    goto :goto_0

    .line 189
    :cond_3
    sget-object p0, Lcju;->a:Llph;

    .line 190
    .line 191
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    check-cast p0, Llpe;

    .line 196
    .line 197
    const/16 v0, 0x72

    .line 198
    .line 199
    invoke-interface {p0, v4, v3, v0, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    check-cast p0, Llpe;

    .line 204
    .line 205
    const-string v0, "isSupportedLanguagesAvailableForEc(): No language is supported for EC"

    .line 206
    .line 207
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    move v2, v1

    .line 211
    :goto_1
    return v2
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

.method public final C()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->ai:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final D()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->f:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final E()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->p:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final F()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->au:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final G()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->af:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final H()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->ae:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final I()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->d:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final J()Z
    .locals 6

    .line 1
    iget-object v0, p0, Lcjp;->h:Landroid/content/Context;

    .line 2
    .line 3
    const-class v1, Landroid/view/accessibility/CaptioningManager;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/view/accessibility/CaptioningManager;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/accessibility/CaptioningManager;->isCallCaptioningEnabled()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    sget-object v1, Lcjp;->a:Llph;

    .line 16
    .line 17
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Llpe;

    .line 22
    .line 23
    const-string v2, "shouldEnableCaptionsForCalls"

    .line 24
    .line 25
    const/16 v3, 0x8f

    .line 26
    .line 27
    const-string v4, "com/google/android/apps/miphone/aiai/captions/config/impl/CaptionsConfigImpl"

    .line 28
    .line 29
    const-string v5, "CaptionsConfigImpl.java"

    .line 30
    .line 31
    invoke-interface {v1, v4, v2, v3, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Llpe;

    .line 36
    .line 37
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const-string v3, "shouldEnableCaptionsForCalls: isCallCaptioningEnabled is %b"

    .line 42
    .line 43
    invoke-interface {v1, v3, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    const/4 p0, 0x1

    .line 49
    return p0

    .line 50
    :cond_0
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 51
    .line 52
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    check-cast p0, Lcjk;

    .line 57
    .line 58
    iget-boolean p0, p0, Lcjk;->e:Z

    .line 59
    .line 60
    return p0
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
.end method

.method public final K()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->A:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final L()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->o:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final M()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->ah:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final N()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->y:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final O()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcjp;->an(Z)Z

    .line 3
    .line 4
    .line 5
    move-result p0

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

.method public final P()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->ao:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final Q()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcjp;->an(Z)Z

    .line 3
    .line 4
    .line 5
    move-result p0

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

.method public final R()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->q:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final S()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->s:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final T()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {v0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcjk;

    .line 8
    .line 9
    iget-boolean v0, v0, Lcjk;->w:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcjp;->am()V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x1

    .line 19
    return p0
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
.end method

.method public final synthetic U()Z
    .locals 1

    .line 1
    invoke-interface {p0}, Lcji;->T()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, Lcji;->am()V

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final V()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->aj:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final W()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->z:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final X()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->l:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final Y()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->t:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final Z()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->u:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final a()F
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget p0, p0, Lcjk;->ar:F

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final aa()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->i:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final ab()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->ak:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final ac()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->g:Z

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x1

    .line 16
    return p0
    .line 17
    .line 18
.end method

.method public final ad()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->r:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final ae()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->C:Z

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x1

    .line 16
    return p0
    .line 17
    .line 18
.end method

.method public final af()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->k:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final ag()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->j:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final ah()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->aw:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final ai()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcjk;->av:Z

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final aj()Z
    .locals 8

    .line 1
    const-string v0, "isOnDeviceModelManagerAvailable"

    .line 2
    .line 3
    const-string v1, "com/google/android/libraries/speech/transcription/TranscriptionUtils"

    .line 4
    .line 5
    const-string v2, "TranscriptionUtils.java"

    .line 6
    .line 7
    iget-object v3, p0, Lcjp;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 8
    .line 9
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    check-cast v3, Ljava/lang/Boolean;

    .line 14
    .line 15
    if-nez v3, :cond_1

    .line 16
    .line 17
    iget-object v3, p0, Lcjp;->b:Lcjr;

    .line 18
    .line 19
    invoke-virtual {v3}, Lhdv;->f()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Lcjk;

    .line 24
    .line 25
    iget-boolean v3, v3, Lcjk;->ad:Z

    .line 26
    .line 27
    iget-object v3, p0, Lcjp;->h:Landroid/content/Context;

    .line 28
    .line 29
    sget-object v4, Ljry;->a:Llob;

    .line 30
    .line 31
    invoke-static {v3}, Landroid/speech/SpeechRecognizer;->isOnDeviceRecognitionAvailable(Landroid/content/Context;)Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    const/4 v5, 0x0

    .line 36
    if-eqz v4, :cond_0

    .line 37
    .line 38
    :try_start_0
    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    const-string v4, "com.google.android.as"

    .line 43
    .line 44
    invoke-virtual {v3, v4, v5}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v3}, Landroid/content/pm/PackageInfo;->getLongVersionCode()J

    .line 49
    .line 50
    .line 51
    move-result-wide v3

    .line 52
    sget-object v6, Ljry;->a:Llob;

    .line 53
    .line 54
    invoke-virtual {v6}, Llns;->c()Lloq;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    check-cast v6, Llnz;

    .line 59
    .line 60
    const/16 v7, 0xfe

    .line 61
    .line 62
    invoke-interface {v6, v1, v0, v7, v2}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    check-cast v6, Llnz;

    .line 67
    .line 68
    const-string v7, "AiAi version: %d"

    .line 69
    .line 70
    invoke-interface {v6, v7, v3, v4}, Llnz;->u(Ljava/lang/String;J)V
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :catch_0
    move-exception v3

    .line 75
    sget-object v4, Ljry;->a:Llob;

    .line 76
    .line 77
    invoke-virtual {v4}, Llns;->g()Lloq;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    check-cast v4, Llnz;

    .line 82
    .line 83
    invoke-interface {v4, v3}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    check-cast v3, Llnz;

    .line 88
    .line 89
    const/16 v4, 0x101

    .line 90
    .line 91
    invoke-interface {v3, v1, v0, v4, v2}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    check-cast v0, Llnz;

    .line 96
    .line 97
    const-string v1, "Error fetching AiAi version code"

    .line 98
    .line 99
    invoke-interface {v0, v1}, Llnz;->s(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    :cond_0
    :goto_0
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    iget-object p0, p0, Lcjp;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 107
    .line 108
    invoke-static {p0, v3}, La;->r(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    sget-object p0, Lcjp;->a:Llph;

    .line 112
    .line 113
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    check-cast p0, Llpe;

    .line 118
    .line 119
    const-string v0, "useAiAiForSpeechRecognition"

    .line 120
    .line 121
    const/16 v1, 0x161

    .line 122
    .line 123
    const-string v2, "com/google/android/apps/miphone/aiai/captions/config/impl/CaptionsConfigImpl"

    .line 124
    .line 125
    const-string v4, "CaptionsConfigImpl.java"

    .line 126
    .line 127
    invoke-interface {p0, v2, v0, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    check-cast p0, Llpe;

    .line 132
    .line 133
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    const-string v0, "Live Caption will use %s for model mgt and audio transcription."

    .line 137
    .line 138
    const-string v1, "SP"

    .line 139
    .line 140
    invoke-interface {p0, v0, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    :cond_1
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 144
    .line 145
    .line 146
    move-result p0

    .line 147
    return p0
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

.method public final ak()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcjk;->b()V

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
.end method

.method public final al()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->l:Lj$/util/Optional;

    .line 2
    .line 3
    invoke-virtual {p0}, Lj$/util/Optional;->isPresent()Z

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
.end method

.method public final am()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->j:Lj$/util/Optional;

    .line 2
    .line 3
    invoke-virtual {p0}, Lj$/util/Optional;->isPresent()Z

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
.end method

.method public final b()F
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget p0, p0, Lcjk;->O:F

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final c()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget p0, p0, Lcjk;->M:I

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget p0, p0, Lcjk;->S:I

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final e()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget p0, p0, Lcjk;->ax:I

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final f()I
    .locals 2

    .line 1
    new-instance v0, Lcjl;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lcjl;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcjp;->l:Lj$/util/Optional;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    new-instance v0, Lcjl;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-direct {v0, v1}, Lcjl;-><init>(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const/4 v0, -0x1

    .line 24
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p0, v0}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, Ljava/lang/Integer;

    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0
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
.end method

.method public final g()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget p0, p0, Lcjk;->W:I

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final h()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget p0, p0, Lcjk;->V:I

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final i()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcjp;->i:Lebv;

    .line 2
    .line 3
    invoke-virtual {v0}, Lebv;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x2

    .line 8
    if-eq v0, v1, :cond_3

    .line 9
    .line 10
    const/4 v1, 0x3

    .line 11
    if-eq v0, v1, :cond_2

    .line 12
    .line 13
    const/4 v1, 0x4

    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v0, p0, Lcjp;->b:Lcjr;

    .line 18
    .line 19
    invoke-virtual {v0}, Lhdv;->f()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lcjk;

    .line 24
    .line 25
    iget-boolean v0, v0, Lcjk;->I:Z

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 30
    .line 31
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    check-cast p0, Lcjk;

    .line 36
    .line 37
    iget p0, p0, Lcjk;->H:I

    .line 38
    .line 39
    return p0

    .line 40
    :cond_1
    :goto_0
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 41
    .line 42
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Lcjk;

    .line 47
    .line 48
    iget p0, p0, Lcjk;->E:I

    .line 49
    .line 50
    return p0

    .line 51
    :cond_2
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 52
    .line 53
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    check-cast p0, Lcjk;

    .line 58
    .line 59
    iget p0, p0, Lcjk;->G:I

    .line 60
    .line 61
    return p0

    .line 62
    :cond_3
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 63
    .line 64
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    check-cast p0, Lcjk;

    .line 69
    .line 70
    iget p0, p0, Lcjk;->F:I

    .line 71
    .line 72
    return p0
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
.end method

.method public final j()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget p0, p0, Lcjk;->ag:I

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final k()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget p0, p0, Lcjk;->P:I

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final l()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget p0, p0, Lcjk;->K:I

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final m()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget p0, p0, Lcjk;->L:I

    .line 10
    .line 11
    return p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final n()Llgy;
    .locals 7

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-object p0, p0, Lcjk;->as:Ljava/lang/String;

    .line 10
    .line 11
    sget-object v0, Lcju;->a:Llph;

    .line 12
    .line 13
    new-instance v0, Llgu;

    .line 14
    .line 15
    invoke-direct {v0}, Llgu;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v1, ";"

    .line 19
    .line 20
    invoke-static {p0, v1}, Landroid/text/TextUtils;->split(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    array-length v1, p0

    .line 25
    const/4 v2, 0x0

    .line 26
    move v3, v2

    .line 27
    :goto_0
    if-ge v3, v1, :cond_1

    .line 28
    .line 29
    aget-object v4, p0, v3

    .line 30
    .line 31
    const-string v5, "\\|"

    .line 32
    .line 33
    invoke-static {v4, v5}, Landroid/text/TextUtils;->split(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    array-length v5, v4

    .line 38
    const/4 v6, 0x2

    .line 39
    if-ne v5, v6, :cond_0

    .line 40
    .line 41
    :try_start_0
    aget-object v5, v4, v2

    .line 42
    .line 43
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    const/4 v6, 0x1

    .line 52
    aget-object v4, v4, v6

    .line 53
    .line 54
    invoke-static {v4}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-virtual {v0, v5, v4}, Llgu;->h(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :catch_0
    move-exception p0

    .line 67
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 68
    .line 69
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    throw v0

    .line 73
    :cond_0
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    invoke-virtual {v0}, Llgu;->b()Llgy;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    return-object p0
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
.end method

.method public final o()Llhz;
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-object p0, p0, Lcjk;->B:Llhz;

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
.end method

.method public final p()Llhz;
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-object p0, p0, Lcjk;->ay:Llhz;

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
.end method

.method public final q()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-object p0, p0, Lcjk;->N:Ljava/lang/String;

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
.end method

.method public final r()Ljava/lang/String;
    .locals 6

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-object p0, p0, Lcjk;->am:Ljava/lang/String;

    .line 10
    .line 11
    sget-object v0, Lcju;->a:Llph;

    .line 12
    .line 13
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const-string v1, ""

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    const/4 v0, 0x2

    .line 23
    :try_start_0
    invoke-static {p0, v0}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    array-length v0, p0

    .line 28
    add-int/lit8 v0, v0, -0x1

    .line 29
    .line 30
    aget-byte v2, p0, v0

    .line 31
    .line 32
    new-array v3, v0, [B

    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    :goto_0
    if-ge v4, v0, :cond_1

    .line 36
    .line 37
    aget-byte v5, p0, v4

    .line 38
    .line 39
    xor-int/2addr v5, v2

    .line 40
    int-to-byte v5, v5

    .line 41
    aput-byte v5, v3, v4

    .line 42
    .line 43
    add-int/lit8 v4, v4, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/String;

    .line 47
    .line 48
    invoke-direct {p0, v3}, Ljava/lang/String;-><init>([B)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    .line 50
    .line 51
    move-object v1, p0

    .line 52
    :catch_0
    :goto_1
    return-object v1
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final s()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-object p0, p0, Lcjk;->al:Ljava/lang/String;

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
.end method

.method public final bridge synthetic t()Ljava/util/Set;
    .locals 2

    .line 1
    new-instance v0, Lcjn;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcjn;-><init>(Lcjp;I)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcjp;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 8
    .line 9
    invoke-static {p0, v0}, Lj$/util/concurrent/atomic/DesugarAtomicReference;->updateAndGet(Ljava/util/concurrent/atomic/AtomicReference;Ljava/util/function/UnaryOperator;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Llhz;

    .line 14
    .line 15
    invoke-static {p0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public final u()Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-object p0, p0, Lcjk;->ab:Llhz;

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
.end method

.method public final bridge synthetic v()Ljava/util/Set;
    .locals 2

    .line 1
    new-instance v0, Lcjn;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, p0, v1}, Lcjn;-><init>(Lcjp;I)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcjp;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 8
    .line 9
    invoke-static {p0, v0}, Lj$/util/concurrent/atomic/DesugarAtomicReference;->updateAndGet(Ljava/util/concurrent/atomic/AtomicReference;Ljava/util/function/UnaryOperator;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Llhz;

    .line 14
    .line 15
    invoke-static {p0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public final bridge synthetic w()Ljava/util/Set;
    .locals 2

    .line 1
    new-instance v0, Lcjn;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p0, v1}, Lcjn;-><init>(Lcjp;I)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcjp;->d:Ljava/util/concurrent/atomic/AtomicReference;

    .line 8
    .line 9
    invoke-static {p0, v0}, Lj$/util/concurrent/atomic/DesugarAtomicReference;->updateAndGet(Ljava/util/concurrent/atomic/AtomicReference;Ljava/util/function/UnaryOperator;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Llhz;

    .line 14
    .line 15
    invoke-static {p0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public final synthetic x()Ljava/util/Set;
    .locals 1

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-object p0, p0, Lcjk;->Q:Llhz;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashSet;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 14
    .line 15
    .line 16
    return-object v0
    .line 17
    .line 18
.end method

.method public final synthetic y()Ljava/util/Set;
    .locals 1

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-object p0, p0, Lcjk;->R:Llhz;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashSet;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 14
    .line 15
    .line 16
    return-object v0
    .line 17
    .line 18
.end method

.method public final z()Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Lcjp;->b:Lcjr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhdv;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcjk;

    .line 8
    .line 9
    iget-object p0, p0, Lcjk;->h:Llhz;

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
.end method
