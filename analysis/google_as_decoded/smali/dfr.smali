.class public final Ldfr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcul;


# static fields
.field public static final a:Llph;


# instance fields
.field private A:Lclw;

.field private final B:Lndp;

.field public final b:Lcuh;

.field public final c:Z

.field public final d:Lddx;

.field public final e:Lmar;

.field public final f:Landroid/content/Context;

.field public final g:Lcxl;

.field public final h:Z

.field public i:Lj$/util/Optional;

.field public j:Lj$/util/Optional;

.field public k:Lj$/util/Optional;

.field final l:Lcuh;

.field final m:Ldfq;

.field public final n:Lcul;

.field public final o:Ldft;

.field public final p:Ljava/util/concurrent/atomic/AtomicReference;

.field public final q:Ljava/util/concurrent/atomic/AtomicReference;

.field public final r:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final s:Ljava/lang/Object;

.field public final t:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public u:Z

.field public v:Z

.field public volatile w:Z

.field private final x:Lchv;

.field private final y:Z

.field private final z:Lj$/util/Optional;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Ldfr;->a:Llph;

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

.method public constructor <init>(Lcuh;Lddx;Lcub;Lcxl;Lmar;Landroid/content/Context;Lcji;Lndp;Lj$/util/Optional;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Ldfr;->i:Lj$/util/Optional;

    .line 9
    .line 10
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Ldfr;->j:Lj$/util/Optional;

    .line 15
    .line 16
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Ldfr;->k:Lj$/util/Optional;

    .line 21
    .line 22
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 23
    .line 24
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 25
    .line 26
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Ldfr;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 30
    .line 31
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 32
    .line 33
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 34
    .line 35
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Ldfr;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 39
    .line 40
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Ldfr;->r:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 47
    .line 48
    new-instance v0, Ljava/lang/Object;

    .line 49
    .line 50
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Ldfr;->s:Ljava/lang/Object;

    .line 54
    .line 55
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 56
    .line 57
    const/4 v2, 0x1

    .line 58
    invoke-direct {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 59
    .line 60
    .line 61
    iput-object v0, p0, Ldfr;->t:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 62
    .line 63
    iput-boolean v2, p0, Ldfr;->u:Z

    .line 64
    .line 65
    iput-boolean v1, p0, Ldfr;->v:Z

    .line 66
    .line 67
    iput-object p1, p0, Ldfr;->b:Lcuh;

    .line 68
    .line 69
    iput-object p2, p0, Ldfr;->d:Lddx;

    .line 70
    .line 71
    iput-object p4, p0, Ldfr;->g:Lcxl;

    .line 72
    .line 73
    iget-object p2, p4, Lcxl;->b:Lchv;

    .line 74
    .line 75
    iput-object p2, p0, Ldfr;->x:Lchv;

    .line 76
    .line 77
    iget-object v0, p4, Lcxl;->c:Lj$/util/Optional;

    .line 78
    .line 79
    invoke-interface {p7}, Lcji;->aa()Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-eqz v3, :cond_1

    .line 84
    .line 85
    sget-object v3, Lchv;->c:Lchv;

    .line 86
    .line 87
    if-ne p2, v3, :cond_1

    .line 88
    .line 89
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    if-eqz v3, :cond_0

    .line 94
    .line 95
    invoke-interface {p7}, Lcji;->z()Ljava/util/Set;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-interface {v3, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-nez v0, :cond_1

    .line 108
    .line 109
    :cond_0
    move v0, v2

    .line 110
    goto :goto_0

    .line 111
    :cond_1
    move v0, v1

    .line 112
    :goto_0
    iput-boolean v0, p0, Ldfr;->c:Z

    .line 113
    .line 114
    iput-object p5, p0, Ldfr;->e:Lmar;

    .line 115
    .line 116
    iput-object p6, p0, Ldfr;->f:Landroid/content/Context;

    .line 117
    .line 118
    iput-object p8, p0, Ldfr;->B:Lndp;

    .line 119
    .line 120
    iput-object p9, p0, Ldfr;->z:Lj$/util/Optional;

    .line 121
    .line 122
    xor-int/lit8 p8, v0, 0x1

    .line 123
    .line 124
    iput-boolean p8, p0, Ldfr;->w:Z

    .line 125
    .line 126
    new-instance p8, Ldfq;

    .line 127
    .line 128
    invoke-direct {p8, p0}, Ldfq;-><init>(Ldfr;)V

    .line 129
    .line 130
    .line 131
    iput-object p8, p0, Ldfr;->m:Ldfq;

    .line 132
    .line 133
    invoke-interface {p7}, Lcji;->ac()Z

    .line 134
    .line 135
    .line 136
    move-result p8

    .line 137
    if-eqz p8, :cond_2

    .line 138
    .line 139
    iget-boolean p8, p4, Lcxl;->i:Z

    .line 140
    .line 141
    if-eqz p8, :cond_2

    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_2
    move v2, v1

    .line 145
    :goto_1
    iput-boolean v2, p0, Ldfr;->y:Z

    .line 146
    .line 147
    new-instance p8, Ldft;

    .line 148
    .line 149
    invoke-virtual {p6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 150
    .line 151
    .line 152
    move-result-object p6

    .line 153
    const p9, 0x7f0b008c

    .line 154
    .line 155
    .line 156
    invoke-virtual {p6, p9}, Landroid/content/res/Resources;->getInteger(I)I

    .line 157
    .line 158
    .line 159
    move-result p6

    .line 160
    invoke-direct {p8, p5, p1, p6}, Ldft;-><init>(Lmar;Lcuh;I)V

    .line 161
    .line 162
    .line 163
    iput-object p8, p0, Ldfr;->o:Ldft;

    .line 164
    .line 165
    invoke-interface {p7}, Lcji;->T()Z

    .line 166
    .line 167
    .line 168
    move-result p1

    .line 169
    iput-boolean p1, p0, Ldfr;->h:Z

    .line 170
    .line 171
    new-instance p1, Ldfo;

    .line 172
    .line 173
    invoke-direct {p1, p0}, Ldfo;-><init>(Ldfr;)V

    .line 174
    .line 175
    .line 176
    iput-object p1, p0, Ldfr;->l:Lcuh;

    .line 177
    .line 178
    invoke-interface {p3, p1, v0}, Lcub;->a(Lcuh;Z)Lcul;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    iput-object p1, p0, Ldfr;->n:Lcul;

    .line 183
    .line 184
    if-eqz v2, :cond_3

    .line 185
    .line 186
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    invoke-static {p1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 191
    .line 192
    .line 193
    move-result-object p3

    .line 194
    iput-object p3, p0, Ldfr;->i:Lj$/util/Optional;

    .line 195
    .line 196
    invoke-static {p1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 197
    .line 198
    .line 199
    move-result-object p3

    .line 200
    iput-object p3, p0, Ldfr;->j:Lj$/util/Optional;

    .line 201
    .line 202
    invoke-static {p1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    iput-object p1, p0, Ldfr;->k:Lj$/util/Optional;

    .line 207
    .line 208
    :cond_3
    sget-object p0, Ldfr;->a:Llph;

    .line 209
    .line 210
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    check-cast p0, Llpe;

    .line 215
    .line 216
    const-string p1, "<init>"

    .line 217
    .line 218
    const/16 p3, 0x94

    .line 219
    .line 220
    const-string p5, "com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl"

    .line 221
    .line 222
    const-string p6, "CallSessionImpl.java"

    .line 223
    .line 224
    invoke-interface {p0, p5, p1, p3, p6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    check-cast p0, Llpe;

    .line 229
    .line 230
    iget-object p1, p4, Lcxl;->c:Lj$/util/Optional;

    .line 231
    .line 232
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 233
    .line 234
    .line 235
    move-result-object p3

    .line 236
    const-string p4, "CallSessionImpl: Created for audioSource: %s, package: %s, detectStreamStart: %s"

    .line 237
    .line 238
    invoke-interface {p0, p4, p2, p1, p3}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    return-void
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
.end method


# virtual methods
.method public final A()Z
    .locals 0

    .line 1
    iget-object p0, p0, Ldfr;->n:Lcul;

    .line 2
    .line 3
    invoke-interface {p0}, Lcul;->A()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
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

.method public final B()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ldfr;->s:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean p0, p0, Ldfr;->u:Z

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return p0

    .line 8
    :catchall_0
    move-exception p0

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw p0
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final C()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ldfr;->s:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean p0, p0, Ldfr;->v:Z

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return p0

    .line 8
    :catchall_0
    move-exception p0

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw p0
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final D()V
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "CallSessionImpl::enableAsr() is not supported."

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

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
.end method

.method public final E()V
    .locals 0

    .line 1
    iget-object p0, p0, Ldfr;->n:Lcul;

    .line 2
    .line 3
    invoke-interface {p0}, Lcul;->E()V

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

.method public final F(Lder;)V
    .locals 4

    .line 1
    iget-object v0, p1, Lder;->a:Ldeq;

    .line 2
    .line 3
    iget-object v1, p1, Lder;->c:Lj$/util/Optional;

    .line 4
    .line 5
    invoke-virtual {v1}, Lj$/util/Optional;->isPresent()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Ldfr;->B:Lndp;

    .line 12
    .line 13
    new-instance v1, Ldfl;

    .line 14
    .line 15
    invoke-direct {v1, v0, p1}, Ldfl;-><init>(Ldeq;Lder;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lndp;->a:Ljava/lang/Object;

    .line 19
    .line 20
    invoke-static {v1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    new-instance p1, Lcrd;

    .line 24
    .line 25
    invoke-direct {p1, v1}, Lcrd;-><init>(Ljava/util/function/Consumer;)V

    .line 26
    .line 27
    .line 28
    check-cast p0, Lj$/util/Optional;

    .line 29
    .line 30
    invoke-virtual {p0, p1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    sget-object p0, Ldfr;->a:Llph;

    .line 35
    .line 36
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Llpe;

    .line 41
    .line 42
    const-string p1, "notifyListenerPlaybackProgress"

    .line 43
    .line 44
    const/16 v1, 0x235

    .line 45
    .line 46
    const-string v2, "com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl"

    .line 47
    .line 48
    const-string v3, "CallSessionImpl.java"

    .line 49
    .line 50
    invoke-interface {p0, v2, p1, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    check-cast p0, Llpe;

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const-string v0, "notifyListenerPlaybackProgress(): Unexpected empty progress for request type: %s"

    .line 65
    .line 66
    invoke-interface {p0, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final G()V
    .locals 5

    .line 1
    sget-object v0, Ldfr;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "startCallAnsweredSession"

    .line 10
    .line 11
    const/16 v2, 0x1f0

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl"

    .line 14
    .line 15
    const-string v4, "CallSessionImpl.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "CallSessionImpl::startCallAnsweredSession()"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Ldfr;->d:Lddx;

    .line 29
    .line 30
    iget-object v1, p0, Ldfr;->x:Lchv;

    .line 31
    .line 32
    invoke-interface {v0, v1}, Lddx;->c(Lchv;)Lman;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {v0}, Lmaf;->q(Lman;)Lmaf;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    new-instance v1, Ldfj;

    .line 41
    .line 42
    const/4 v2, 0x1

    .line 43
    invoke-direct {v1, p0, v2}, Ldfj;-><init>(Ldfr;I)V

    .line 44
    .line 45
    .line 46
    iget-object v2, p0, Ldfr;->e:Lmar;

    .line 47
    .line 48
    invoke-static {v0, v1, v2}, Llys;->g(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    new-instance v1, Ldfm;

    .line 53
    .line 54
    const/4 v2, 0x2

    .line 55
    invoke-direct {v1, p0, v2}, Ldfm;-><init>(Ldfr;I)V

    .line 56
    .line 57
    .line 58
    iget-object p0, p0, Ldfr;->e:Lmar;

    .line 59
    .line 60
    invoke-static {v0, v1, p0}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 61
    .line 62
    .line 63
    return-void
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

.method public final a()I
    .locals 0

    .line 1
    iget-object p0, p0, Ldfr;->n:Lcul;

    .line 2
    .line 3
    invoke-interface {p0}, Lcul;->a()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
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

.method public final synthetic b()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
    .line 3
    .line 4
    .line 5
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

.method public final c()I
    .locals 0

    .line 1
    iget-object p0, p0, Ldfr;->n:Lcul;

    .line 2
    .line 3
    invoke-interface {p0}, Lcul;->c()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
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

.method public final close()V
    .locals 6

    .line 1
    iget-object v0, p0, Ldfr;->s:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Ldfr;->u:Z

    .line 5
    .line 6
    if-nez v1, :cond_2

    .line 7
    .line 8
    iget-boolean v1, p0, Ldfr;->v:Z

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x1

    .line 14
    iput-boolean v1, p0, Ldfr;->v:Z

    .line 15
    .line 16
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    sget-object v0, Ldfr;->a:Llph;

    .line 18
    .line 19
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Llpe;

    .line 24
    .line 25
    const-string v2, "CallSessionImpl.java"

    .line 26
    .line 27
    const-string v3, "com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl"

    .line 28
    .line 29
    const-string v4, "close"

    .line 30
    .line 31
    const/16 v5, 0xd2

    .line 32
    .line 33
    invoke-interface {v0, v3, v4, v5, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Llpe;

    .line 38
    .line 39
    const-string v2, "CallSessionImpl::close(): Shutting down call pipeline."

    .line 40
    .line 41
    invoke-interface {v0, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Ldfr;->n:Lcul;

    .line 45
    .line 46
    invoke-interface {v0}, Lcul;->close()V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Ldfr;->t:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Ldfr;->o:Ldft;

    .line 55
    .line 56
    invoke-virtual {v0}, Ldft;->close()V

    .line 57
    .line 58
    .line 59
    iget-boolean v0, p0, Ldfr;->h:Z

    .line 60
    .line 61
    if-eqz v0, :cond_1

    .line 62
    .line 63
    iget-object v0, p0, Ldfr;->A:Lclw;

    .line 64
    .line 65
    if-eqz v0, :cond_1

    .line 66
    .line 67
    iget-object v2, p0, Ldfr;->z:Lj$/util/Optional;

    .line 68
    .line 69
    new-instance v3, Ldfk;

    .line 70
    .line 71
    invoke-direct {v3, v0, v1}, Ldfk;-><init>(Lclw;I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2, v3}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 75
    .line 76
    .line 77
    :cond_1
    iget-object v0, p0, Ldfr;->d:Lddx;

    .line 78
    .line 79
    invoke-interface {v0}, Lddx;->d()Lman;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {v0}, Lmaf;->q(Lman;)Lmaf;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    new-instance v2, Ldfj;

    .line 88
    .line 89
    const/4 v3, 0x0

    .line 90
    invoke-direct {v2, p0, v3}, Ldfj;-><init>(Ldfr;I)V

    .line 91
    .line 92
    .line 93
    iget-object v3, p0, Ldfr;->e:Lmar;

    .line 94
    .line 95
    invoke-static {v0, v2, v3}, Llys;->g(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    new-instance v2, Ldfm;

    .line 100
    .line 101
    invoke-direct {v2, p0, v1}, Ldfm;-><init>(Ldfr;I)V

    .line 102
    .line 103
    .line 104
    iget-object p0, p0, Ldfr;->e:Lmar;

    .line 105
    .line 106
    invoke-static {v0, v2, p0}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :cond_2
    :goto_0
    :try_start_1
    sget-object p0, Ldfr;->a:Llph;

    .line 111
    .line 112
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    check-cast p0, Llpe;

    .line 117
    .line 118
    const-string v1, "com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl"

    .line 119
    .line 120
    const-string v2, "close"

    .line 121
    .line 122
    const-string v3, "CallSessionImpl.java"

    .line 123
    .line 124
    const/16 v4, 0xcd

    .line 125
    .line 126
    invoke-interface {p0, v1, v2, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    check-cast p0, Llpe;

    .line 131
    .line 132
    const-string v1, "CallSessionImpl::close(): Is already closed or closing, aborting."

    .line 133
    .line 134
    invoke-interface {p0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    monitor-exit v0

    .line 138
    return-void

    .line 139
    :catchall_0
    move-exception p0

    .line 140
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 141
    throw p0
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

.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, Ldfr;->n:Lcul;

    .line 2
    .line 3
    invoke-interface {p0}, Lcul;->d()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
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

.method public final e()I
    .locals 0

    .line 1
    iget-object p0, p0, Ldfr;->n:Lcul;

    .line 2
    .line 3
    invoke-interface {p0}, Lcul;->e()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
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

.method public final synthetic f()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
    .line 3
    .line 4
    .line 5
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

.method public final synthetic g()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
    .line 3
    .line 4
    .line 5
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

.method public final synthetic h()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
    .line 3
    .line 4
    .line 5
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

.method public final i()J
    .locals 2

    .line 1
    iget-object p0, p0, Ldfr;->n:Lcul;

    .line 2
    .line 3
    invoke-interface {p0}, Lcul;->i()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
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

.method public final j()Lcuk;
    .locals 0

    .line 1
    iget-object p0, p0, Ldfr;->n:Lcul;

    .line 2
    .line 3
    invoke-interface {p0}, Lcul;->j()Lcuk;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public final synthetic k()Llgq;
    .locals 0

    .line 1
    sget p0, Llgq;->d:I

    .line 2
    .line 3
    sget-object p0, Llmc;->a:Llgq;

    .line 4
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
.end method

.method public final synthetic l()Llgq;
    .locals 0

    .line 1
    sget p0, Llgq;->d:I

    .line 2
    .line 3
    sget-object p0, Llmc;->a:Llgq;

    .line 4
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
.end method

.method public final m()Lj$/util/Optional;
    .locals 0

    .line 1
    iget-object p0, p0, Ldfr;->m:Ldfq;

    .line 2
    .line 3
    invoke-static {p0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public final n()Lj$/util/Optional;
    .locals 0

    .line 1
    iget-object p0, p0, Ldfr;->j:Lj$/util/Optional;

    .line 2
    .line 3
    return-object p0
    .line 4
    .line 5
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

.method public final o()Lj$/util/Optional;
    .locals 0

    .line 1
    iget-object p0, p0, Ldfr;->k:Lj$/util/Optional;

    .line 2
    .line 3
    return-object p0
    .line 4
    .line 5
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

.method public final p()Lj$/util/Optional;
    .locals 0

    .line 1
    iget-object p0, p0, Ldfr;->i:Lj$/util/Optional;

    .line 2
    .line 3
    return-object p0
    .line 4
    .line 5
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

.method public final q()Ljava/util/Locale;
    .locals 0

    .line 1
    iget-object p0, p0, Ldfr;->n:Lcul;

    .line 2
    .line 3
    invoke-interface {p0}, Lcul;->q()Ljava/util/Locale;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public final r()Ljava/util/Locale;
    .locals 0

    .line 1
    iget-object p0, p0, Ldfr;->n:Lcul;

    .line 2
    .line 3
    invoke-interface {p0}, Lcul;->r()Ljava/util/Locale;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public final s()Ljava/util/Locale;
    .locals 0

    .line 1
    iget-object p0, p0, Ldfr;->n:Lcul;

    .line 2
    .line 3
    invoke-interface {p0}, Lcul;->s()Ljava/util/Locale;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public final t()Ljava/util/Locale;
    .locals 0

    .line 1
    iget-object p0, p0, Ldfr;->n:Lcul;

    .line 2
    .line 3
    invoke-interface {p0}, Lcul;->t()Ljava/util/Locale;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public final u()Ljava/util/Locale;
    .locals 0

    .line 1
    iget-object p0, p0, Ldfr;->n:Lcul;

    .line 2
    .line 3
    invoke-interface {p0}, Lcul;->u()Ljava/util/Locale;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public final v()Ljava/util/Locale;
    .locals 0

    .line 1
    iget-object p0, p0, Ldfr;->n:Lcul;

    .line 2
    .line 3
    invoke-interface {p0}, Lcul;->v()Ljava/util/Locale;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public final w()Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Ldfr;->n:Lcul;

    .line 2
    .line 3
    invoke-interface {p0}, Lcul;->w()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public final x(ZLjava/util/Locale;Z)V
    .locals 5

    .line 1
    sget-object p1, Ldfr;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    check-cast p3, Llpe;

    .line 8
    .line 9
    const-string v0, "CallSessionImpl.java"

    .line 10
    .line 11
    const-string v1, "com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl"

    .line 12
    .line 13
    const-string v2, "start"

    .line 14
    .line 15
    const/16 v3, 0x9c

    .line 16
    .line 17
    invoke-interface {p3, v1, v2, v3, v0}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    check-cast p3, Llpe;

    .line 22
    .line 23
    const-string v0, "CallSessionImpl::start(): starting CallSessionImpl. Audio source: %s. Should detect stream start: %s"

    .line 24
    .line 25
    iget-object v1, p0, Ldfr;->x:Lchv;

    .line 26
    .line 27
    iget-boolean v2, p0, Ldfr;->c:Z

    .line 28
    .line 29
    invoke-interface {p3, v0, v1, v2}, Llpe;->H(Ljava/lang/String;Ljava/lang/Object;Z)V

    .line 30
    .line 31
    .line 32
    iget-object p3, p0, Ldfr;->s:Ljava/lang/Object;

    .line 33
    .line 34
    monitor-enter p3

    .line 35
    :try_start_0
    iget-boolean v0, p0, Ldfr;->v:Z

    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p0, Llpe;

    .line 44
    .line 45
    const-string p1, "com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl"

    .line 46
    .line 47
    const-string p2, "start"

    .line 48
    .line 49
    const-string v0, "CallSessionImpl.java"

    .line 50
    .line 51
    const/16 v1, 0xa3

    .line 52
    .line 53
    invoke-interface {p0, p1, p2, v1, v0}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    check-cast p0, Llpe;

    .line 58
    .line 59
    const-string p1, "CallSessionImpl::start(): called while session is in closing state"

    .line 60
    .line 61
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    monitor-exit p3

    .line 65
    return-void

    .line 66
    :cond_0
    const/4 v0, 0x0

    .line 67
    iput-boolean v0, p0, Ldfr;->u:Z

    .line 68
    .line 69
    monitor-exit p3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    invoke-virtual {p1}, Llns;->e()Lloq;

    .line 71
    .line 72
    .line 73
    move-result-object p3

    .line 74
    check-cast p3, Llpe;

    .line 75
    .line 76
    const-string v1, "CallSessionImpl.java"

    .line 77
    .line 78
    const-string v2, "com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl"

    .line 79
    .line 80
    const-string v3, "start"

    .line 81
    .line 82
    const/16 v4, 0xaa

    .line 83
    .line 84
    invoke-interface {p3, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 85
    .line 86
    .line 87
    move-result-object p3

    .line 88
    check-cast p3, Llpe;

    .line 89
    .line 90
    iget-boolean v1, p0, Ldfr;->w:Z

    .line 91
    .line 92
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    const-string v2, "CallSessionImpl::start(): stream started: %s."

    .line 97
    .line 98
    invoke-interface {p3, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    iget-boolean p3, p0, Ldfr;->h:Z

    .line 102
    .line 103
    if-eqz p3, :cond_2

    .line 104
    .line 105
    iget-object p3, p0, Ldfr;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 106
    .line 107
    invoke-virtual {p3, p2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    iget-object p2, p0, Ldfr;->A:Lclw;

    .line 111
    .line 112
    if-nez p2, :cond_1

    .line 113
    .line 114
    new-instance p2, Ldfn;

    .line 115
    .line 116
    invoke-direct {p2, p0}, Ldfn;-><init>(Ldfr;)V

    .line 117
    .line 118
    .line 119
    iput-object p2, p0, Ldfr;->A:Lclw;

    .line 120
    .line 121
    :cond_1
    iget-object p2, p0, Ldfr;->A:Lclw;

    .line 122
    .line 123
    iget-object p3, p0, Ldfr;->z:Lj$/util/Optional;

    .line 124
    .line 125
    new-instance v1, Ldfk;

    .line 126
    .line 127
    invoke-direct {v1, p2, v0}, Ldfk;-><init>(Lclw;I)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p3, v1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 131
    .line 132
    .line 133
    :cond_2
    iget-boolean p2, p0, Ldfr;->w:Z

    .line 134
    .line 135
    if-eqz p2, :cond_3

    .line 136
    .line 137
    invoke-virtual {p0}, Ldfr;->G()V

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :cond_3
    invoke-virtual {p1}, Llns;->e()Lloq;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    check-cast p1, Llpe;

    .line 146
    .line 147
    const-string p2, "CallSessionImpl.java"

    .line 148
    .line 149
    const-string p3, "com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl"

    .line 150
    .line 151
    const-string v1, "start"

    .line 152
    .line 153
    const/16 v2, 0xbd

    .line 154
    .line 155
    invoke-interface {p1, p3, v1, v2, p2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    check-cast p1, Llpe;

    .line 160
    .line 161
    const-string p2, "CallSessionImpl::start(): stream start is not detected. Starting captions session for detection process."

    .line 162
    .line 163
    invoke-interface {p1, p2}, Llpe;->s(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    iget-object p0, p0, Ldfr;->n:Lcul;

    .line 167
    .line 168
    sget-object p1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 169
    .line 170
    const/4 p2, 0x1

    .line 171
    invoke-interface {p0, v0, p1, p2}, Lcul;->x(ZLjava/util/Locale;Z)V

    .line 172
    .line 173
    .line 174
    return-void

    .line 175
    :catchall_0
    move-exception p0

    .line 176
    :try_start_1
    monitor-exit p3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 177
    throw p0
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

.method public final synthetic y()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
    .line 3
    .line 4
    .line 5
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

.method public final z()Z
    .locals 0

    .line 1
    iget-object p0, p0, Ldfr;->n:Lcul;

    .line 2
    .line 3
    invoke-interface {p0}, Lcul;->z()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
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
