.class public final Lbn;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Lac;

.field public b:I

.field public final c:Lcsx;

.field private d:Z

.field private final e:Lbcc;


# direct methods
.method public constructor <init>(Lcsx;Lbcc;Lac;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lbn;->d:Z

    const/4 v0, -0x1

    iput v0, p0, Lbn;->b:I

    iput-object p1, p0, Lbn;->c:Lcsx;

    iput-object p2, p0, Lbn;->e:Lbcc;

    iput-object p3, p0, Lbn;->a:Lac;

    return-void
.end method

.method public constructor <init>(Lcsx;Lbcc;Lac;Landroid/os/Bundle;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lbn;->d:Z

    const/4 v1, -0x1

    iput v1, p0, Lbn;->b:I

    iput-object p1, p0, Lbn;->c:Lcsx;

    iput-object p2, p0, Lbn;->e:Lbcc;

    iput-object p3, p0, Lbn;->a:Lac;

    const/4 p0, 0x0

    iput-object p0, p3, Lac;->h:Landroid/util/SparseArray;

    .line 3
    iput-object p0, p3, Lac;->i:Landroid/os/Bundle;

    .line 4
    iput v0, p3, Lac;->z:I

    .line 5
    iput-boolean v0, p3, Lac;->v:Z

    .line 6
    iput-boolean v0, p3, Lac;->q:Z

    .line 7
    iget-object p1, p3, Lac;->m:Lac;

    if-eqz p1, :cond_0

    iget-object p1, p1, Lac;->k:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, p0

    :goto_0
    iput-object p1, p3, Lac;->n:Ljava/lang/String;

    .line 8
    iput-object p0, p3, Lac;->m:Lac;

    .line 9
    iput-object p4, p3, Lac;->g:Landroid/os/Bundle;

    const-string p0, "arguments"

    .line 10
    invoke-virtual {p4, p0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p0

    iput-object p0, p3, Lac;->l:Landroid/os/Bundle;

    return-void
.end method

.method public constructor <init>(Lcsx;Lbcc;Ljava/lang/ClassLoader;Lal;Landroid/os/Bundle;)V
    .locals 1

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lbn;->d:Z

    const/4 v0, -0x1

    iput v0, p0, Lbn;->b:I

    iput-object p1, p0, Lbn;->c:Lcsx;

    iput-object p2, p0, Lbn;->e:Lbcc;

    const-string p1, "state"

    invoke-virtual {p5, p1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lbl;

    iget-object p2, p1, Lbl;->a:Ljava/lang/String;

    .line 12
    invoke-virtual {p4, p2}, Lal;->b(Ljava/lang/String;)Lac;

    move-result-object p2

    iget-object p4, p1, Lbl;->b:Ljava/lang/String;

    .line 13
    iput-object p4, p2, Lac;->k:Ljava/lang/String;

    iget-boolean p4, p1, Lbl;->c:Z

    .line 14
    iput-boolean p4, p2, Lac;->u:Z

    iget-boolean p4, p1, Lbl;->d:Z

    .line 15
    iput-boolean p4, p2, Lac;->w:Z

    const/4 p4, 0x1

    .line 16
    iput-boolean p4, p2, Lac;->x:Z

    iget p4, p1, Lbl;->e:I

    .line 17
    iput p4, p2, Lac;->E:I

    iget p4, p1, Lbl;->f:I

    .line 18
    iput p4, p2, Lac;->F:I

    iget-object p4, p1, Lbl;->g:Ljava/lang/String;

    .line 19
    iput-object p4, p2, Lac;->G:Ljava/lang/String;

    iget-boolean p4, p1, Lbl;->h:Z

    .line 20
    iput-boolean p4, p2, Lac;->J:Z

    iget-boolean p4, p1, Lbl;->i:Z

    .line 21
    iput-boolean p4, p2, Lac;->r:Z

    iget-boolean p4, p1, Lbl;->j:Z

    .line 22
    iput-boolean p4, p2, Lac;->I:Z

    iget-boolean p4, p1, Lbl;->k:Z

    .line 23
    iput-boolean p4, p2, Lac;->H:Z

    .line 24
    invoke-static {}, Laay;->values()[Laay;

    move-result-object p4

    iget v0, p1, Lbl;->l:I

    aget-object p4, p4, v0

    iput-object p4, p2, Lac;->X:Laay;

    iget-object p4, p1, Lbl;->m:Ljava/lang/String;

    .line 25
    iput-object p4, p2, Lac;->n:Ljava/lang/String;

    iget p4, p1, Lbl;->n:I

    .line 26
    iput p4, p2, Lac;->o:I

    iget-boolean p1, p1, Lbl;->o:Z

    .line 27
    iput-boolean p1, p2, Lac;->R:Z

    iput-object p2, p0, Lbn;->a:Lac;

    .line 28
    iput-object p5, p2, Lac;->g:Landroid/os/Bundle;

    const-string p0, "arguments"

    .line 29
    invoke-virtual {p5, p0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 30
    invoke-virtual {p0, p3}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 31
    :cond_0
    invoke-virtual {p2, p0}, Lac;->aa(Landroid/os/Bundle;)V

    const/4 p0, 0x2

    .line 32
    invoke-static {p0}, Lbd;->V(I)Z

    move-result p0

    if-eqz p0, :cond_1

    .line 33
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    :cond_1
    return-void
.end method


# virtual methods
.method final a()V
    .locals 7

    .line 1
    iget-object v0, p0, Lbn;->a:Lac;

    .line 2
    .line 3
    iget-object v0, v0, Lac;->O:Landroid/view/ViewGroup;

    .line 4
    .line 5
    :goto_0
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    invoke-static {v0}, Lbd;->f(Landroid/view/View;)Lac;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    move-object v1, v2

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    instance-of v2, v0, Landroid/view/View;

    .line 21
    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    check-cast v0, Landroid/view/View;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    move-object v0, v1

    .line 28
    goto :goto_0

    .line 29
    :cond_2
    :goto_1
    iget-object v0, p0, Lbn;->a:Lac;

    .line 30
    .line 31
    iget-object v0, v0, Lac;->D:Lac;

    .line 32
    .line 33
    if-eqz v1, :cond_3

    .line 34
    .line 35
    invoke-virtual {v1, v0}, Lac;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_3

    .line 40
    .line 41
    iget-object v0, p0, Lbn;->a:Lac;

    .line 42
    .line 43
    iget v2, v0, Lac;->F:I

    .line 44
    .line 45
    sget v3, Lzz;->a:I

    .line 46
    .line 47
    const-string v3, "fragment"

    .line 48
    .line 49
    invoke-static {v0, v3}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    new-instance v3, Laah;

    .line 53
    .line 54
    invoke-direct {v3, v0, v1, v2}, Laah;-><init>(Lac;Lac;I)V

    .line 55
    .line 56
    .line 57
    invoke-static {v3}, Lzz;->d(Laaf;)V

    .line 58
    .line 59
    .line 60
    invoke-static {v0}, Lzz;->b(Lac;)Lzy;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    iget-object v2, v1, Lzy;->b:Ljava/util/Set;

    .line 65
    .line 66
    sget-object v4, Lzx;->e:Lzx;

    .line 67
    .line 68
    invoke-interface {v2, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    if-eqz v2, :cond_3

    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-static {v1, v0, v2}, Lzz;->e(Lzy;Ljava/lang/Class;Ljava/lang/Class;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_3

    .line 87
    .line 88
    invoke-static {v1, v3}, Lzz;->c(Lzy;Laaf;)V

    .line 89
    .line 90
    .line 91
    :cond_3
    iget-object v0, p0, Lbn;->e:Lbcc;

    .line 92
    .line 93
    iget-object v1, p0, Lbn;->a:Lac;

    .line 94
    .line 95
    iget-object v2, v1, Lac;->O:Landroid/view/ViewGroup;

    .line 96
    .line 97
    const/4 v3, -0x1

    .line 98
    if-nez v2, :cond_4

    .line 99
    .line 100
    goto :goto_4

    .line 101
    :cond_4
    iget-object v4, v0, Lbcc;->a:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v4, Ljava/util/ArrayList;

    .line 104
    .line 105
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    add-int/lit8 v4, v1, -0x1

    .line 110
    .line 111
    :goto_2
    if-ltz v4, :cond_6

    .line 112
    .line 113
    iget-object v5, v0, Lbcc;->a:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v5, Ljava/util/ArrayList;

    .line 116
    .line 117
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    check-cast v5, Lac;

    .line 122
    .line 123
    iget-object v6, v5, Lac;->O:Landroid/view/ViewGroup;

    .line 124
    .line 125
    if-ne v6, v2, :cond_5

    .line 126
    .line 127
    iget-object v5, v5, Lac;->P:Landroid/view/View;

    .line 128
    .line 129
    if-eqz v5, :cond_5

    .line 130
    .line 131
    invoke-virtual {v2, v5}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    add-int/lit8 v3, v0, 0x1

    .line 136
    .line 137
    goto :goto_4

    .line 138
    :cond_5
    add-int/lit8 v4, v4, -0x1

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_6
    :goto_3
    add-int/lit8 v1, v1, 0x1

    .line 142
    .line 143
    iget-object v4, v0, Lbcc;->a:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v4, Ljava/util/ArrayList;

    .line 146
    .line 147
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 148
    .line 149
    .line 150
    move-result v4

    .line 151
    if-ge v1, v4, :cond_8

    .line 152
    .line 153
    iget-object v4, v0, Lbcc;->a:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v4, Ljava/util/ArrayList;

    .line 156
    .line 157
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    check-cast v4, Lac;

    .line 162
    .line 163
    iget-object v5, v4, Lac;->O:Landroid/view/ViewGroup;

    .line 164
    .line 165
    if-ne v5, v2, :cond_7

    .line 166
    .line 167
    iget-object v4, v4, Lac;->P:Landroid/view/View;

    .line 168
    .line 169
    if-eqz v4, :cond_7

    .line 170
    .line 171
    invoke-virtual {v2, v4}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 172
    .line 173
    .line 174
    move-result v3

    .line 175
    goto :goto_4

    .line 176
    :cond_7
    goto :goto_3

    .line 177
    :cond_8
    :goto_4
    iget-object p0, p0, Lbn;->a:Lac;

    .line 178
    .line 179
    iget-object v0, p0, Lac;->O:Landroid/view/ViewGroup;

    .line 180
    .line 181
    iget-object p0, p0, Lac;->P:Landroid/view/View;

    .line 182
    .line 183
    invoke-virtual {v0, p0, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 184
    .line 185
    .line 186
    return-void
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

.method final b()V
    .locals 9

    .line 1
    iget-object v0, p0, Lbn;->a:Lac;

    .line 2
    .line 3
    iget-boolean v0, v0, Lac;->u:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v0, 0x3

    .line 9
    invoke-static {v0}, Lbd;->V(I)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    iget-object v1, p0, Lbn;->a:Lac;

    .line 16
    .line 17
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    :cond_1
    iget-object v1, p0, Lbn;->a:Lac;

    .line 21
    .line 22
    iget-object v1, v1, Lac;->g:Landroid/os/Bundle;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    const-string v3, "savedInstanceState"

    .line 28
    .line 29
    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    move-object v1, v2

    .line 35
    :goto_0
    iget-object v3, p0, Lbn;->a:Lac;

    .line 36
    .line 37
    invoke-virtual {v3, v1}, Lac;->G(Landroid/os/Bundle;)Landroid/view/LayoutInflater;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    iget-object v5, v3, Lac;->O:Landroid/view/ViewGroup;

    .line 42
    .line 43
    if-eqz v5, :cond_3

    .line 44
    .line 45
    move-object v2, v5

    .line 46
    goto/16 :goto_2

    .line 47
    .line 48
    :cond_3
    iget v5, v3, Lac;->F:I

    .line 49
    .line 50
    if-eqz v5, :cond_7

    .line 51
    .line 52
    const/4 v2, -0x1

    .line 53
    if-eq v5, v2, :cond_6

    .line 54
    .line 55
    iget-object v2, v3, Lac;->A:Lbd;

    .line 56
    .line 57
    iget-object v2, v2, Lbd;->m:Laj;

    .line 58
    .line 59
    invoke-virtual {v2, v5}, Laj;->a(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    check-cast v2, Landroid/view/ViewGroup;

    .line 64
    .line 65
    if-nez v2, :cond_5

    .line 66
    .line 67
    iget-object v3, p0, Lbn;->a:Lac;

    .line 68
    .line 69
    iget-boolean v5, v3, Lac;->x:Z

    .line 70
    .line 71
    if-nez v5, :cond_7

    .line 72
    .line 73
    iget-boolean v5, v3, Lac;->w:Z

    .line 74
    .line 75
    if-eqz v5, :cond_4

    .line 76
    .line 77
    goto/16 :goto_2

    .line 78
    .line 79
    :cond_4
    :try_start_0
    invoke-virtual {v3}, Lac;->w()Landroid/content/res/Resources;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    iget-object v1, p0, Lbn;->a:Lac;

    .line 84
    .line 85
    iget v1, v1, Lac;->F:I

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    goto :goto_1

    .line 92
    :catch_0
    const-string v0, "unknown"

    .line 93
    .line 94
    :goto_1
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 95
    .line 96
    new-instance v2, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    const-string v3, "No view found for id 0x"

    .line 99
    .line 100
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    iget-object v3, p0, Lbn;->a:Lac;

    .line 104
    .line 105
    iget v3, v3, Lac;->F:I

    .line 106
    .line 107
    invoke-static {v3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    const-string v3, " ("

    .line 115
    .line 116
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    const-string v0, ") for fragment "

    .line 123
    .line 124
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    iget-object p0, p0, Lbn;->a:Lac;

    .line 128
    .line 129
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    invoke-direct {v1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    throw v1

    .line 140
    :cond_5
    instance-of v3, v2, Lak;

    .line 141
    .line 142
    if-nez v3, :cond_7

    .line 143
    .line 144
    iget-object v3, p0, Lbn;->a:Lac;

    .line 145
    .line 146
    sget v5, Lzz;->a:I

    .line 147
    .line 148
    const-string v5, "fragment"

    .line 149
    .line 150
    invoke-static {v3, v5}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    new-instance v5, Laag;

    .line 154
    .line 155
    invoke-direct {v5, v3, v2}, Laag;-><init>(Lac;Landroid/view/ViewGroup;)V

    .line 156
    .line 157
    .line 158
    invoke-static {v5}, Lzz;->d(Laaf;)V

    .line 159
    .line 160
    .line 161
    invoke-static {v3}, Lzz;->b(Lac;)Lzy;

    .line 162
    .line 163
    .line 164
    move-result-object v6

    .line 165
    iget-object v7, v6, Lzy;->b:Ljava/util/Set;

    .line 166
    .line 167
    sget-object v8, Lzx;->i:Lzx;

    .line 168
    .line 169
    invoke-interface {v7, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v7

    .line 173
    if-eqz v7, :cond_7

    .line 174
    .line 175
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 180
    .line 181
    .line 182
    move-result-object v7

    .line 183
    invoke-static {v6, v3, v7}, Lzz;->e(Lzy;Ljava/lang/Class;Ljava/lang/Class;)Z

    .line 184
    .line 185
    .line 186
    move-result v3

    .line 187
    if-eqz v3, :cond_7

    .line 188
    .line 189
    invoke-static {v6, v5}, Lzz;->c(Lzy;Laaf;)V

    .line 190
    .line 191
    .line 192
    goto :goto_2

    .line 193
    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 194
    .line 195
    new-instance v1, Ljava/lang/StringBuilder;

    .line 196
    .line 197
    const-string v2, "Cannot create fragment "

    .line 198
    .line 199
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    iget-object p0, p0, Lbn;->a:Lac;

    .line 203
    .line 204
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    const-string p0, " for a container view with no id"

    .line 208
    .line 209
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    throw v0

    .line 220
    :cond_7
    :goto_2
    iget-object v3, p0, Lbn;->a:Lac;

    .line 221
    .line 222
    iput-object v2, v3, Lac;->O:Landroid/view/ViewGroup;

    .line 223
    .line 224
    invoke-virtual {v3, v4, v2, v1}, Lac;->n(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)V

    .line 225
    .line 226
    .line 227
    iget-object v3, p0, Lbn;->a:Lac;

    .line 228
    .line 229
    iget-object v3, v3, Lac;->P:Landroid/view/View;

    .line 230
    .line 231
    const/4 v4, 0x2

    .line 232
    if-eqz v3, :cond_d

    .line 233
    .line 234
    invoke-static {v0}, Lbd;->V(I)Z

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    if-eqz v0, :cond_8

    .line 239
    .line 240
    iget-object v0, p0, Lbn;->a:Lac;

    .line 241
    .line 242
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    :cond_8
    iget-object v0, p0, Lbn;->a:Lac;

    .line 246
    .line 247
    iget-object v0, v0, Lac;->P:Landroid/view/View;

    .line 248
    .line 249
    const/4 v3, 0x0

    .line 250
    invoke-virtual {v0, v3}, Landroid/view/View;->setSaveFromParentEnabled(Z)V

    .line 251
    .line 252
    .line 253
    iget-object v0, p0, Lbn;->a:Lac;

    .line 254
    .line 255
    iget-object v5, v0, Lac;->P:Landroid/view/View;

    .line 256
    .line 257
    const v6, 0x7f0a016b

    .line 258
    .line 259
    .line 260
    invoke-virtual {v5, v6, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 261
    .line 262
    .line 263
    if-eqz v2, :cond_9

    .line 264
    .line 265
    invoke-virtual {p0}, Lbn;->a()V

    .line 266
    .line 267
    .line 268
    :cond_9
    iget-object v0, p0, Lbn;->a:Lac;

    .line 269
    .line 270
    iget-boolean v2, v0, Lac;->H:Z

    .line 271
    .line 272
    if-eqz v2, :cond_a

    .line 273
    .line 274
    iget-object v0, v0, Lac;->P:Landroid/view/View;

    .line 275
    .line 276
    const/16 v2, 0x8

    .line 277
    .line 278
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 279
    .line 280
    .line 281
    :cond_a
    iget-object v0, p0, Lbn;->a:Lac;

    .line 282
    .line 283
    iget-object v0, v0, Lac;->P:Landroid/view/View;

    .line 284
    .line 285
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 286
    .line 287
    .line 288
    move-result v0

    .line 289
    if-eqz v0, :cond_b

    .line 290
    .line 291
    iget-object v0, p0, Lbn;->a:Lac;

    .line 292
    .line 293
    iget-object v0, v0, Lac;->P:Landroid/view/View;

    .line 294
    .line 295
    sget v2, Lwt;->a:I

    .line 296
    .line 297
    invoke-static {v0}, Lwl;->i(Landroid/view/View;)V

    .line 298
    .line 299
    .line 300
    goto :goto_3

    .line 301
    :cond_b
    iget-object v0, p0, Lbn;->a:Lac;

    .line 302
    .line 303
    iget-object v0, v0, Lac;->P:Landroid/view/View;

    .line 304
    .line 305
    new-instance v2, Lbm;

    .line 306
    .line 307
    invoke-direct {v2, v0}, Lbm;-><init>(Landroid/view/View;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v0, v2}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 311
    .line 312
    .line 313
    :goto_3
    iget-object v0, p0, Lbn;->a:Lac;

    .line 314
    .line 315
    invoke-virtual {v0}, Lac;->X()V

    .line 316
    .line 317
    .line 318
    iget-object v0, p0, Lbn;->c:Lcsx;

    .line 319
    .line 320
    iget-object v2, p0, Lbn;->a:Lac;

    .line 321
    .line 322
    iget-object v5, v2, Lac;->P:Landroid/view/View;

    .line 323
    .line 324
    invoke-virtual {v0, v2, v5, v1, v3}, Lcsx;->z(Lac;Landroid/view/View;Landroid/os/Bundle;Z)V

    .line 325
    .line 326
    .line 327
    iget-object v0, p0, Lbn;->a:Lac;

    .line 328
    .line 329
    iget-object v0, v0, Lac;->P:Landroid/view/View;

    .line 330
    .line 331
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 332
    .line 333
    .line 334
    move-result v0

    .line 335
    iget-object v1, p0, Lbn;->a:Lac;

    .line 336
    .line 337
    iget-object v1, v1, Lac;->P:Landroid/view/View;

    .line 338
    .line 339
    invoke-virtual {v1}, Landroid/view/View;->getAlpha()F

    .line 340
    .line 341
    .line 342
    move-result v1

    .line 343
    iget-object v2, p0, Lbn;->a:Lac;

    .line 344
    .line 345
    invoke-virtual {v2}, Lac;->y()Laa;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    iput v1, v2, Laa;->l:F

    .line 350
    .line 351
    iget-object v1, p0, Lbn;->a:Lac;

    .line 352
    .line 353
    iget-object v2, v1, Lac;->O:Landroid/view/ViewGroup;

    .line 354
    .line 355
    if-eqz v2, :cond_d

    .line 356
    .line 357
    if-nez v0, :cond_d

    .line 358
    .line 359
    iget-object v0, v1, Lac;->P:Landroid/view/View;

    .line 360
    .line 361
    invoke-virtual {v0}, Landroid/view/View;->findFocus()Landroid/view/View;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    if-eqz v0, :cond_c

    .line 366
    .line 367
    iget-object v1, p0, Lbn;->a:Lac;

    .line 368
    .line 369
    invoke-virtual {v1, v0}, Lac;->ab(Landroid/view/View;)V

    .line 370
    .line 371
    .line 372
    invoke-static {v4}, Lbd;->V(I)Z

    .line 373
    .line 374
    .line 375
    move-result v1

    .line 376
    if-eqz v1, :cond_c

    .line 377
    .line 378
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    iget-object v0, p0, Lbn;->a:Lac;

    .line 382
    .line 383
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    :cond_c
    iget-object v0, p0, Lbn;->a:Lac;

    .line 387
    .line 388
    iget-object v0, v0, Lac;->P:Landroid/view/View;

    .line 389
    .line 390
    const/4 v1, 0x0

    .line 391
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 392
    .line 393
    .line 394
    :cond_d
    iget-object p0, p0, Lbn;->a:Lac;

    .line 395
    .line 396
    iput v4, p0, Lac;->f:I

    .line 397
    .line 398
    return-void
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

.method final c()V
    .locals 5

    .line 1
    iget-object v0, p0, Lbn;->a:Lac;

    .line 2
    .line 3
    iget-boolean v1, v0, Lac;->u:Z

    .line 4
    .line 5
    if-eqz v1, :cond_3

    .line 6
    .line 7
    iget-boolean v1, v0, Lac;->v:Z

    .line 8
    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    iget-boolean v0, v0, Lac;->y:Z

    .line 12
    .line 13
    if-nez v0, :cond_3

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    invoke-static {v0}, Lbd;->V(I)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lbn;->a:Lac;

    .line 23
    .line 24
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-object v0, p0, Lbn;->a:Lac;

    .line 28
    .line 29
    iget-object v0, v0, Lac;->g:Landroid/os/Bundle;

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    const-string v2, "savedInstanceState"

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    move-object v0, v1

    .line 42
    :goto_0
    iget-object v2, p0, Lbn;->a:Lac;

    .line 43
    .line 44
    invoke-virtual {v2, v0}, Lac;->G(Landroid/os/Bundle;)Landroid/view/LayoutInflater;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v2, v3, v1, v0}, Lac;->n(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)V

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Lbn;->a:Lac;

    .line 52
    .line 53
    iget-object v1, v1, Lac;->P:Landroid/view/View;

    .line 54
    .line 55
    if-eqz v1, :cond_3

    .line 56
    .line 57
    const/4 v2, 0x0

    .line 58
    invoke-virtual {v1, v2}, Landroid/view/View;->setSaveFromParentEnabled(Z)V

    .line 59
    .line 60
    .line 61
    iget-object v1, p0, Lbn;->a:Lac;

    .line 62
    .line 63
    iget-object v3, v1, Lac;->P:Landroid/view/View;

    .line 64
    .line 65
    const v4, 0x7f0a016b

    .line 66
    .line 67
    .line 68
    invoke-virtual {v3, v4, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iget-object v1, p0, Lbn;->a:Lac;

    .line 72
    .line 73
    iget-boolean v3, v1, Lac;->H:Z

    .line 74
    .line 75
    if-eqz v3, :cond_2

    .line 76
    .line 77
    iget-object v1, v1, Lac;->P:Landroid/view/View;

    .line 78
    .line 79
    const/16 v3, 0x8

    .line 80
    .line 81
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 82
    .line 83
    .line 84
    :cond_2
    iget-object v1, p0, Lbn;->a:Lac;

    .line 85
    .line 86
    invoke-virtual {v1}, Lac;->X()V

    .line 87
    .line 88
    .line 89
    iget-object v1, p0, Lbn;->c:Lcsx;

    .line 90
    .line 91
    iget-object v3, p0, Lbn;->a:Lac;

    .line 92
    .line 93
    iget-object v4, v3, Lac;->P:Landroid/view/View;

    .line 94
    .line 95
    invoke-virtual {v1, v3, v4, v0, v2}, Lcsx;->z(Lac;Landroid/view/View;Landroid/os/Bundle;Z)V

    .line 96
    .line 97
    .line 98
    iget-object p0, p0, Lbn;->a:Lac;

    .line 99
    .line 100
    const/4 v0, 0x2

    .line 101
    iput v0, p0, Lac;->f:I

    .line 102
    .line 103
    :cond_3
    return-void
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

.method final d()V
    .locals 14

    .line 1
    iget-boolean v0, p0, Lbn;->d:Z

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    invoke-static {v1}, Lbd;->V(I)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lbn;->a:Lac;

    .line 13
    .line 14
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void

    .line 18
    :cond_1
    const/4 v0, 0x1

    .line 19
    const/4 v2, 0x0

    .line 20
    :try_start_0
    iput-boolean v0, p0, Lbn;->d:Z

    .line 21
    .line 22
    move v3, v2

    .line 23
    :goto_0
    iget-object v4, p0, Lbn;->a:Lac;

    .line 24
    .line 25
    iget-object v5, v4, Lac;->A:Lbd;

    .line 26
    .line 27
    const/4 v6, 0x6

    .line 28
    const/4 v7, 0x5

    .line 29
    const/4 v8, -0x1

    .line 30
    const/4 v9, 0x4

    .line 31
    const/4 v10, 0x3

    .line 32
    const/4 v11, 0x0

    .line 33
    if-nez v5, :cond_2

    .line 34
    .line 35
    iget v4, v4, Lac;->f:I

    .line 36
    .line 37
    goto/16 :goto_8

    .line 38
    .line 39
    :cond_2
    iget v5, p0, Lbn;->b:I

    .line 40
    .line 41
    iget-object v4, v4, Lac;->X:Laay;

    .line 42
    .line 43
    invoke-virtual {v4}, Laay;->ordinal()I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-eq v4, v0, :cond_5

    .line 48
    .line 49
    if-eq v4, v1, :cond_4

    .line 50
    .line 51
    if-eq v4, v10, :cond_3

    .line 52
    .line 53
    if-eq v4, v9, :cond_6

    .line 54
    .line 55
    invoke-static {v5, v8}, Ljava/lang/Math;->min(II)I

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    goto :goto_1

    .line 60
    :cond_3
    invoke-static {v5, v7}, Ljava/lang/Math;->min(II)I

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    goto :goto_1

    .line 65
    :cond_4
    invoke-static {v5, v0}, Ljava/lang/Math;->min(II)I

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    goto :goto_1

    .line 70
    :cond_5
    invoke-static {v5, v2}, Ljava/lang/Math;->min(II)I

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    :cond_6
    :goto_1
    iget-object v4, p0, Lbn;->a:Lac;

    .line 75
    .line 76
    iget-boolean v12, v4, Lac;->u:Z

    .line 77
    .line 78
    if-eqz v12, :cond_9

    .line 79
    .line 80
    iget-boolean v12, v4, Lac;->v:Z

    .line 81
    .line 82
    if-eqz v12, :cond_7

    .line 83
    .line 84
    iget v4, p0, Lbn;->b:I

    .line 85
    .line 86
    invoke-static {v4, v1}, Ljava/lang/Math;->max(II)I

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    iget-object v4, p0, Lbn;->a:Lac;

    .line 91
    .line 92
    iget-object v4, v4, Lac;->P:Landroid/view/View;

    .line 93
    .line 94
    if-eqz v4, :cond_9

    .line 95
    .line 96
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    if-nez v4, :cond_9

    .line 101
    .line 102
    invoke-static {v5, v1}, Ljava/lang/Math;->min(II)I

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    goto :goto_2

    .line 107
    :cond_7
    iget v12, p0, Lbn;->b:I

    .line 108
    .line 109
    if-ge v12, v9, :cond_8

    .line 110
    .line 111
    iget v4, v4, Lac;->f:I

    .line 112
    .line 113
    invoke-static {v5, v4}, Ljava/lang/Math;->min(II)I

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    goto :goto_2

    .line 118
    :cond_8
    invoke-static {v5, v0}, Ljava/lang/Math;->min(II)I

    .line 119
    .line 120
    .line 121
    move-result v5

    .line 122
    :cond_9
    :goto_2
    iget-object v4, p0, Lbn;->a:Lac;

    .line 123
    .line 124
    iget-boolean v12, v4, Lac;->w:Z

    .line 125
    .line 126
    if-eqz v12, :cond_a

    .line 127
    .line 128
    iget-object v4, v4, Lac;->O:Landroid/view/ViewGroup;

    .line 129
    .line 130
    if-nez v4, :cond_a

    .line 131
    .line 132
    invoke-static {v5, v9}, Ljava/lang/Math;->min(II)I

    .line 133
    .line 134
    .line 135
    move-result v5

    .line 136
    :cond_a
    iget-object v4, p0, Lbn;->a:Lac;

    .line 137
    .line 138
    iget-boolean v4, v4, Lac;->q:Z

    .line 139
    .line 140
    if-nez v4, :cond_b

    .line 141
    .line 142
    invoke-static {v5, v0}, Ljava/lang/Math;->min(II)I

    .line 143
    .line 144
    .line 145
    move-result v5

    .line 146
    :cond_b
    iget-object v4, p0, Lbn;->a:Lac;

    .line 147
    .line 148
    iget-object v12, v4, Lac;->O:Landroid/view/ViewGroup;

    .line 149
    .line 150
    if-eqz v12, :cond_f

    .line 151
    .line 152
    invoke-virtual {v4}, Lac;->F()Lbd;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    invoke-static {v12, v4}, Lcf;->c(Landroid/view/ViewGroup;Lbd;)Lcf;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    iget-object v12, p0, Lbn;->a:Lac;

    .line 161
    .line 162
    const-string v13, "fragmentStateManager.fragment"

    .line 163
    .line 164
    invoke-static {v12, v13}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v4, v12}, Lcf;->a(Lac;)Lce;

    .line 168
    .line 169
    .line 170
    move-result-object v13

    .line 171
    if-eqz v13, :cond_c

    .line 172
    .line 173
    iget-object v13, v13, Lce;->b:Lcc;

    .line 174
    .line 175
    goto :goto_3

    .line 176
    :cond_c
    move-object v13, v11

    .line 177
    :goto_3
    invoke-virtual {v4, v12}, Lcf;->b(Lac;)Lce;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    if-eqz v4, :cond_d

    .line 182
    .line 183
    iget-object v4, v4, Lce;->b:Lcc;

    .line 184
    .line 185
    goto :goto_4

    .line 186
    :cond_d
    move-object v4, v11

    .line 187
    :goto_4
    if-eqz v13, :cond_e

    .line 188
    .line 189
    invoke-virtual {v13}, Lcc;->ordinal()I

    .line 190
    .line 191
    .line 192
    move-result v12

    .line 193
    if-eqz v12, :cond_e

    .line 194
    .line 195
    goto :goto_5

    .line 196
    :cond_e
    move-object v13, v4

    .line 197
    goto :goto_5

    .line 198
    :cond_f
    move-object v13, v11

    .line 199
    :goto_5
    sget-object v4, Lcc;->b:Lcc;

    .line 200
    .line 201
    if-ne v13, v4, :cond_10

    .line 202
    .line 203
    invoke-static {v5, v6}, Ljava/lang/Math;->min(II)I

    .line 204
    .line 205
    .line 206
    move-result v5

    .line 207
    goto :goto_6

    .line 208
    :cond_10
    sget-object v4, Lcc;->c:Lcc;

    .line 209
    .line 210
    if-ne v13, v4, :cond_11

    .line 211
    .line 212
    invoke-static {v5, v10}, Ljava/lang/Math;->max(II)I

    .line 213
    .line 214
    .line 215
    move-result v5

    .line 216
    goto :goto_6

    .line 217
    :cond_11
    iget-object v4, p0, Lbn;->a:Lac;

    .line 218
    .line 219
    iget-boolean v12, v4, Lac;->r:Z

    .line 220
    .line 221
    if-eqz v12, :cond_13

    .line 222
    .line 223
    invoke-virtual {v4}, Lac;->al()Z

    .line 224
    .line 225
    .line 226
    move-result v4

    .line 227
    if-eqz v4, :cond_12

    .line 228
    .line 229
    invoke-static {v5, v0}, Ljava/lang/Math;->min(II)I

    .line 230
    .line 231
    .line 232
    move-result v5

    .line 233
    goto :goto_6

    .line 234
    :cond_12
    invoke-static {v5, v8}, Ljava/lang/Math;->min(II)I

    .line 235
    .line 236
    .line 237
    move-result v5

    .line 238
    :cond_13
    :goto_6
    iget-object v4, p0, Lbn;->a:Lac;

    .line 239
    .line 240
    iget-boolean v12, v4, Lac;->Q:Z

    .line 241
    .line 242
    if-eqz v12, :cond_14

    .line 243
    .line 244
    iget v4, v4, Lac;->f:I

    .line 245
    .line 246
    if-ge v4, v7, :cond_14

    .line 247
    .line 248
    invoke-static {v5, v9}, Ljava/lang/Math;->min(II)I

    .line 249
    .line 250
    .line 251
    move-result v5

    .line 252
    :cond_14
    iget-object v4, p0, Lbn;->a:Lac;

    .line 253
    .line 254
    iget-boolean v4, v4, Lac;->s:Z

    .line 255
    .line 256
    if-eqz v4, :cond_15

    .line 257
    .line 258
    invoke-static {v5, v10}, Ljava/lang/Math;->max(II)I

    .line 259
    .line 260
    .line 261
    move-result v4

    .line 262
    goto :goto_7

    .line 263
    :cond_15
    move v4, v5

    .line 264
    :goto_7
    invoke-static {v1}, Lbd;->V(I)Z

    .line 265
    .line 266
    .line 267
    move-result v5

    .line 268
    if-eqz v5, :cond_16

    .line 269
    .line 270
    iget-object v5, p0, Lbn;->a:Lac;

    .line 271
    .line 272
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    :cond_16
    :goto_8
    iget-object v5, p0, Lbn;->a:Lac;

    .line 276
    .line 277
    iget v12, v5, Lac;->f:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 278
    .line 279
    if-eq v4, v12, :cond_5b

    .line 280
    .line 281
    const-string v3, "Fragment "

    .line 282
    .line 283
    if-le v4, v12, :cond_38

    .line 284
    .line 285
    add-int/lit8 v12, v12, 0x1

    .line 286
    .line 287
    const-string v4, "savedInstanceState"

    .line 288
    .line 289
    packed-switch v12, :pswitch_data_0

    .line 290
    .line 291
    .line 292
    goto/16 :goto_12

    .line 293
    .line 294
    :pswitch_0
    :try_start_1
    invoke-static {v10}, Lbd;->V(I)Z

    .line 295
    .line 296
    .line 297
    move-result v4

    .line 298
    if-eqz v4, :cond_17

    .line 299
    .line 300
    iget-object v4, p0, Lbn;->a:Lac;

    .line 301
    .line 302
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    :cond_17
    iget-object v4, p0, Lbn;->a:Lac;

    .line 306
    .line 307
    iget-object v5, v4, Lac;->S:Laa;

    .line 308
    .line 309
    if-nez v5, :cond_18

    .line 310
    .line 311
    move-object v5, v11

    .line 312
    goto :goto_9

    .line 313
    :cond_18
    iget-object v5, v5, Laa;->m:Landroid/view/View;

    .line 314
    .line 315
    :goto_9
    if-eqz v5, :cond_1b

    .line 316
    .line 317
    iget-object v4, v4, Lac;->P:Landroid/view/View;

    .line 318
    .line 319
    if-ne v5, v4, :cond_19

    .line 320
    .line 321
    goto :goto_b

    .line 322
    :cond_19
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 323
    .line 324
    .line 325
    move-result-object v4

    .line 326
    :goto_a
    if-eqz v4, :cond_1b

    .line 327
    .line 328
    iget-object v6, p0, Lbn;->a:Lac;

    .line 329
    .line 330
    iget-object v6, v6, Lac;->P:Landroid/view/View;

    .line 331
    .line 332
    if-eq v4, v6, :cond_1a

    .line 333
    .line 334
    invoke-interface {v4}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 335
    .line 336
    .line 337
    move-result-object v4

    .line 338
    goto :goto_a

    .line 339
    :cond_1a
    :goto_b
    invoke-virtual {v5}, Landroid/view/View;->requestFocus()Z

    .line 340
    .line 341
    .line 342
    invoke-static {v1}, Lbd;->V(I)Z

    .line 343
    .line 344
    .line 345
    move-result v4

    .line 346
    if-eqz v4, :cond_1b

    .line 347
    .line 348
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    iget-object v4, p0, Lbn;->a:Lac;

    .line 352
    .line 353
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    iget-object v4, p0, Lbn;->a:Lac;

    .line 357
    .line 358
    iget-object v4, v4, Lac;->P:Landroid/view/View;

    .line 359
    .line 360
    invoke-virtual {v4}, Landroid/view/View;->findFocus()Landroid/view/View;

    .line 361
    .line 362
    .line 363
    move-result-object v4

    .line 364
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    :cond_1b
    iget-object v4, p0, Lbn;->a:Lac;

    .line 368
    .line 369
    invoke-virtual {v4, v11}, Lac;->ab(Landroid/view/View;)V

    .line 370
    .line 371
    .line 372
    iget-object v4, p0, Lbn;->a:Lac;

    .line 373
    .line 374
    iget-object v5, v4, Lac;->C:Lbd;

    .line 375
    .line 376
    invoke-virtual {v5}, Lbd;->noteStateNotSaved()V

    .line 377
    .line 378
    .line 379
    iget-object v5, v4, Lac;->C:Lbd;

    .line 380
    .line 381
    invoke-virtual {v5, v0}, Lbd;->ag(Z)V

    .line 382
    .line 383
    .line 384
    const/4 v5, 0x7

    .line 385
    iput v5, v4, Lac;->f:I

    .line 386
    .line 387
    iput-boolean v2, v4, Lac;->N:Z

    .line 388
    .line 389
    invoke-virtual {v4}, Lac;->V()V

    .line 390
    .line 391
    .line 392
    iget-boolean v5, v4, Lac;->N:Z

    .line 393
    .line 394
    if-eqz v5, :cond_1d

    .line 395
    .line 396
    iget-object v3, v4, Lac;->ac:Laaz;

    .line 397
    .line 398
    sget-object v5, Laax;->ON_RESUME:Laax;

    .line 399
    .line 400
    invoke-virtual {v3, v5}, Laaz;->b(Laax;)V

    .line 401
    .line 402
    .line 403
    iget-object v3, v4, Lac;->P:Landroid/view/View;

    .line 404
    .line 405
    if-eqz v3, :cond_1c

    .line 406
    .line 407
    iget-object v3, v4, Lac;->Y:Lbs;

    .line 408
    .line 409
    sget-object v5, Laax;->ON_RESUME:Laax;

    .line 410
    .line 411
    invoke-virtual {v3, v5}, Lbs;->a(Laax;)V

    .line 412
    .line 413
    .line 414
    :cond_1c
    iget-object v3, v4, Lac;->C:Lbd;

    .line 415
    .line 416
    invoke-virtual {v3}, Lbd;->A()V

    .line 417
    .line 418
    .line 419
    iget-object v3, p0, Lbn;->c:Lcsx;

    .line 420
    .line 421
    iget-object v4, p0, Lbn;->a:Lac;

    .line 422
    .line 423
    invoke-virtual {v3, v4, v2}, Lcsx;->v(Lac;Z)V

    .line 424
    .line 425
    .line 426
    iget-object v3, p0, Lbn;->e:Lbcc;

    .line 427
    .line 428
    iget-object v4, p0, Lbn;->a:Lac;

    .line 429
    .line 430
    iget-object v4, v4, Lac;->k:Ljava/lang/String;

    .line 431
    .line 432
    invoke-virtual {v3, v4, v11}, Lbcc;->a(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 433
    .line 434
    .line 435
    iget-object v3, p0, Lbn;->a:Lac;

    .line 436
    .line 437
    iput-object v11, v3, Lac;->g:Landroid/os/Bundle;

    .line 438
    .line 439
    iput-object v11, v3, Lac;->h:Landroid/util/SparseArray;

    .line 440
    .line 441
    iput-object v11, v3, Lac;->i:Landroid/os/Bundle;

    .line 442
    .line 443
    goto/16 :goto_12

    .line 444
    .line 445
    :cond_1d
    new-instance v0, Lcg;

    .line 446
    .line 447
    const-string v1, " did not call through to super.onResume()"

    .line 448
    .line 449
    invoke-static {v4, v3, v1}, La;->al(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object v1

    .line 453
    invoke-direct {v0, v1}, Lcg;-><init>(Ljava/lang/String;)V

    .line 454
    .line 455
    .line 456
    throw v0

    .line 457
    :pswitch_1
    iput v6, v5, Lac;->f:I

    .line 458
    .line 459
    goto/16 :goto_12

    .line 460
    .line 461
    :pswitch_2
    invoke-static {v10}, Lbd;->V(I)Z

    .line 462
    .line 463
    .line 464
    move-result v4

    .line 465
    if-eqz v4, :cond_1e

    .line 466
    .line 467
    iget-object v4, p0, Lbn;->a:Lac;

    .line 468
    .line 469
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 470
    .line 471
    .line 472
    :cond_1e
    iget-object v4, p0, Lbn;->a:Lac;

    .line 473
    .line 474
    iget-object v5, v4, Lac;->C:Lbd;

    .line 475
    .line 476
    invoke-virtual {v5}, Lbd;->noteStateNotSaved()V

    .line 477
    .line 478
    .line 479
    iget-object v5, v4, Lac;->C:Lbd;

    .line 480
    .line 481
    invoke-virtual {v5, v0}, Lbd;->ag(Z)V

    .line 482
    .line 483
    .line 484
    iput v7, v4, Lac;->f:I

    .line 485
    .line 486
    iput-boolean v2, v4, Lac;->N:Z

    .line 487
    .line 488
    invoke-virtual {v4}, Lac;->k()V

    .line 489
    .line 490
    .line 491
    iget-boolean v5, v4, Lac;->N:Z

    .line 492
    .line 493
    if-eqz v5, :cond_20

    .line 494
    .line 495
    iget-object v3, v4, Lac;->ac:Laaz;

    .line 496
    .line 497
    sget-object v5, Laax;->ON_START:Laax;

    .line 498
    .line 499
    invoke-virtual {v3, v5}, Laaz;->b(Laax;)V

    .line 500
    .line 501
    .line 502
    iget-object v3, v4, Lac;->P:Landroid/view/View;

    .line 503
    .line 504
    if-eqz v3, :cond_1f

    .line 505
    .line 506
    iget-object v3, v4, Lac;->Y:Lbs;

    .line 507
    .line 508
    sget-object v5, Laax;->ON_START:Laax;

    .line 509
    .line 510
    invoke-virtual {v3, v5}, Lbs;->a(Laax;)V

    .line 511
    .line 512
    .line 513
    :cond_1f
    iget-object v3, v4, Lac;->C:Lbd;

    .line 514
    .line 515
    invoke-virtual {v3}, Lbd;->B()V

    .line 516
    .line 517
    .line 518
    iget-object v3, p0, Lbn;->c:Lcsx;

    .line 519
    .line 520
    iget-object v4, p0, Lbn;->a:Lac;

    .line 521
    .line 522
    invoke-virtual {v3, v4, v2}, Lcsx;->x(Lac;Z)V

    .line 523
    .line 524
    .line 525
    goto/16 :goto_12

    .line 526
    .line 527
    :cond_20
    new-instance v0, Lcg;

    .line 528
    .line 529
    const-string v1, " did not call through to super.onStart()"

    .line 530
    .line 531
    invoke-static {v4, v3, v1}, La;->al(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v1

    .line 535
    invoke-direct {v0, v1}, Lcg;-><init>(Ljava/lang/String;)V

    .line 536
    .line 537
    .line 538
    throw v0

    .line 539
    :pswitch_3
    iget-object v3, v5, Lac;->P:Landroid/view/View;

    .line 540
    .line 541
    if-eqz v3, :cond_22

    .line 542
    .line 543
    iget-object v3, v5, Lac;->O:Landroid/view/ViewGroup;

    .line 544
    .line 545
    if-eqz v3, :cond_22

    .line 546
    .line 547
    invoke-virtual {v5}, Lac;->F()Lbd;

    .line 548
    .line 549
    .line 550
    move-result-object v4

    .line 551
    invoke-static {v3, v4}, Lcf;->c(Landroid/view/ViewGroup;Lbd;)Lcf;

    .line 552
    .line 553
    .line 554
    move-result-object v3

    .line 555
    iget-object v4, p0, Lbn;->a:Lac;

    .line 556
    .line 557
    iget-object v4, v4, Lac;->P:Landroid/view/View;

    .line 558
    .line 559
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    .line 560
    .line 561
    .line 562
    move-result v4

    .line 563
    invoke-static {v4}, La;->U(I)Lcd;

    .line 564
    .line 565
    .line 566
    move-result-object v4

    .line 567
    const-string v5, "finalState"

    .line 568
    .line 569
    invoke-static {v4, v5}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 570
    .line 571
    .line 572
    invoke-static {v1}, Lbd;->V(I)Z

    .line 573
    .line 574
    .line 575
    move-result v5

    .line 576
    if-eqz v5, :cond_21

    .line 577
    .line 578
    iget-object v5, p0, Lbn;->a:Lac;

    .line 579
    .line 580
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 581
    .line 582
    .line 583
    :cond_21
    sget-object v5, Lcc;->b:Lcc;

    .line 584
    .line 585
    invoke-virtual {v3, v4, v5, p0}, Lcf;->f(Lcd;Lcc;Lbn;)V

    .line 586
    .line 587
    .line 588
    :cond_22
    iget-object v3, p0, Lbn;->a:Lac;

    .line 589
    .line 590
    iput v9, v3, Lac;->f:I

    .line 591
    .line 592
    goto/16 :goto_12

    .line 593
    .line 594
    :pswitch_4
    invoke-static {v10}, Lbd;->V(I)Z

    .line 595
    .line 596
    .line 597
    move-result v5

    .line 598
    if-eqz v5, :cond_23

    .line 599
    .line 600
    iget-object v5, p0, Lbn;->a:Lac;

    .line 601
    .line 602
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 603
    .line 604
    .line 605
    :cond_23
    iget-object v5, p0, Lbn;->a:Lac;

    .line 606
    .line 607
    iget-object v5, v5, Lac;->g:Landroid/os/Bundle;

    .line 608
    .line 609
    if-eqz v5, :cond_24

    .line 610
    .line 611
    invoke-virtual {v5, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 612
    .line 613
    .line 614
    move-result-object v5

    .line 615
    goto :goto_c

    .line 616
    :cond_24
    move-object v5, v11

    .line 617
    :goto_c
    iget-object v6, p0, Lbn;->a:Lac;

    .line 618
    .line 619
    iget-object v7, v6, Lac;->C:Lbd;

    .line 620
    .line 621
    invoke-virtual {v7}, Lbd;->noteStateNotSaved()V

    .line 622
    .line 623
    .line 624
    iput v10, v6, Lac;->f:I

    .line 625
    .line 626
    iput-boolean v2, v6, Lac;->N:Z

    .line 627
    .line 628
    invoke-virtual {v6, v5}, Lac;->P(Landroid/os/Bundle;)V

    .line 629
    .line 630
    .line 631
    iget-boolean v7, v6, Lac;->N:Z

    .line 632
    .line 633
    if-eqz v7, :cond_2a

    .line 634
    .line 635
    invoke-static {v10}, Lbd;->V(I)Z

    .line 636
    .line 637
    .line 638
    move-result v7

    .line 639
    if-eqz v7, :cond_25

    .line 640
    .line 641
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 642
    .line 643
    .line 644
    :cond_25
    iget-object v7, v6, Lac;->P:Landroid/view/View;

    .line 645
    .line 646
    if-eqz v7, :cond_29

    .line 647
    .line 648
    iget-object v7, v6, Lac;->g:Landroid/os/Bundle;

    .line 649
    .line 650
    if-eqz v7, :cond_26

    .line 651
    .line 652
    invoke-virtual {v7, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 653
    .line 654
    .line 655
    move-result-object v4

    .line 656
    goto :goto_d

    .line 657
    :cond_26
    move-object v4, v11

    .line 658
    :goto_d
    iget-object v7, v6, Lac;->h:Landroid/util/SparseArray;

    .line 659
    .line 660
    if-eqz v7, :cond_27

    .line 661
    .line 662
    iget-object v8, v6, Lac;->P:Landroid/view/View;

    .line 663
    .line 664
    invoke-virtual {v8, v7}, Landroid/view/View;->restoreHierarchyState(Landroid/util/SparseArray;)V

    .line 665
    .line 666
    .line 667
    iput-object v11, v6, Lac;->h:Landroid/util/SparseArray;

    .line 668
    .line 669
    :cond_27
    iput-boolean v2, v6, Lac;->N:Z

    .line 670
    .line 671
    invoke-virtual {v6, v4}, Lac;->m(Landroid/os/Bundle;)V

    .line 672
    .line 673
    .line 674
    iget-boolean v4, v6, Lac;->N:Z

    .line 675
    .line 676
    if-eqz v4, :cond_28

    .line 677
    .line 678
    iget-object v3, v6, Lac;->P:Landroid/view/View;

    .line 679
    .line 680
    if-eqz v3, :cond_29

    .line 681
    .line 682
    iget-object v3, v6, Lac;->Y:Lbs;

    .line 683
    .line 684
    sget-object v4, Laax;->ON_CREATE:Laax;

    .line 685
    .line 686
    invoke-virtual {v3, v4}, Lbs;->a(Laax;)V

    .line 687
    .line 688
    .line 689
    goto :goto_e

    .line 690
    :cond_28
    new-instance v0, Lcg;

    .line 691
    .line 692
    const-string v1, " did not call through to super.onViewStateRestored()"

    .line 693
    .line 694
    invoke-static {v6, v3, v1}, La;->al(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 695
    .line 696
    .line 697
    move-result-object v1

    .line 698
    invoke-direct {v0, v1}, Lcg;-><init>(Ljava/lang/String;)V

    .line 699
    .line 700
    .line 701
    throw v0

    .line 702
    :cond_29
    :goto_e
    iput-object v11, v6, Lac;->g:Landroid/os/Bundle;

    .line 703
    .line 704
    iget-object v3, v6, Lac;->C:Lbd;

    .line 705
    .line 706
    invoke-virtual {v3}, Lbd;->p()V

    .line 707
    .line 708
    .line 709
    iget-object v3, p0, Lbn;->c:Lcsx;

    .line 710
    .line 711
    iget-object v4, p0, Lbn;->a:Lac;

    .line 712
    .line 713
    invoke-virtual {v3, v4, v5, v2}, Lcsx;->n(Lac;Landroid/os/Bundle;Z)V

    .line 714
    .line 715
    .line 716
    goto/16 :goto_12

    .line 717
    .line 718
    :cond_2a
    new-instance v0, Lcg;

    .line 719
    .line 720
    const-string v1, " did not call through to super.onActivityCreated()"

    .line 721
    .line 722
    invoke-static {v6, v3, v1}, La;->al(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 723
    .line 724
    .line 725
    move-result-object v1

    .line 726
    invoke-direct {v0, v1}, Lcg;-><init>(Ljava/lang/String;)V

    .line 727
    .line 728
    .line 729
    throw v0

    .line 730
    :pswitch_5
    invoke-virtual {p0}, Lbn;->c()V

    .line 731
    .line 732
    .line 733
    invoke-virtual {p0}, Lbn;->b()V

    .line 734
    .line 735
    .line 736
    goto/16 :goto_12

    .line 737
    .line 738
    :pswitch_6
    invoke-static {v10}, Lbd;->V(I)Z

    .line 739
    .line 740
    .line 741
    move-result v5

    .line 742
    if-eqz v5, :cond_2b

    .line 743
    .line 744
    iget-object v5, p0, Lbn;->a:Lac;

    .line 745
    .line 746
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 747
    .line 748
    .line 749
    :cond_2b
    iget-object v5, p0, Lbn;->a:Lac;

    .line 750
    .line 751
    iget-object v5, v5, Lac;->g:Landroid/os/Bundle;

    .line 752
    .line 753
    if-eqz v5, :cond_2c

    .line 754
    .line 755
    invoke-virtual {v5, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 756
    .line 757
    .line 758
    move-result-object v11

    .line 759
    :cond_2c
    iget-object v4, p0, Lbn;->a:Lac;

    .line 760
    .line 761
    iget-boolean v5, v4, Lac;->V:Z

    .line 762
    .line 763
    if-nez v5, :cond_2e

    .line 764
    .line 765
    iget-object v5, p0, Lbn;->c:Lcsx;

    .line 766
    .line 767
    invoke-virtual {v5, v4, v11, v2}, Lcsx;->u(Lac;Landroid/os/Bundle;Z)V

    .line 768
    .line 769
    .line 770
    iget-object v4, p0, Lbn;->a:Lac;

    .line 771
    .line 772
    iget-object v5, v4, Lac;->C:Lbd;

    .line 773
    .line 774
    invoke-virtual {v5}, Lbd;->noteStateNotSaved()V

    .line 775
    .line 776
    .line 777
    iput v0, v4, Lac;->f:I

    .line 778
    .line 779
    iput-boolean v2, v4, Lac;->N:Z

    .line 780
    .line 781
    iget-object v5, v4, Lac;->ac:Laaz;

    .line 782
    .line 783
    new-instance v6, Lz;

    .line 784
    .line 785
    invoke-direct {v6, v4}, Lz;-><init>(Lac;)V

    .line 786
    .line 787
    .line 788
    invoke-virtual {v5, v6}, Laaz;->a(Labb;)V

    .line 789
    .line 790
    .line 791
    invoke-virtual {v4, v11}, Lac;->g(Landroid/os/Bundle;)V

    .line 792
    .line 793
    .line 794
    iput-boolean v0, v4, Lac;->V:Z

    .line 795
    .line 796
    iget-boolean v5, v4, Lac;->N:Z

    .line 797
    .line 798
    if-eqz v5, :cond_2d

    .line 799
    .line 800
    iget-object v3, v4, Lac;->ac:Laaz;

    .line 801
    .line 802
    sget-object v4, Laax;->ON_CREATE:Laax;

    .line 803
    .line 804
    invoke-virtual {v3, v4}, Laaz;->b(Laax;)V

    .line 805
    .line 806
    .line 807
    iget-object v3, p0, Lbn;->c:Lcsx;

    .line 808
    .line 809
    iget-object v4, p0, Lbn;->a:Lac;

    .line 810
    .line 811
    invoke-virtual {v3, v4, v11, v2}, Lcsx;->p(Lac;Landroid/os/Bundle;Z)V

    .line 812
    .line 813
    .line 814
    goto/16 :goto_12

    .line 815
    .line 816
    :cond_2d
    new-instance v0, Lcg;

    .line 817
    .line 818
    const-string v1, " did not call through to super.onCreate()"

    .line 819
    .line 820
    invoke-static {v4, v3, v1}, La;->al(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 821
    .line 822
    .line 823
    move-result-object v1

    .line 824
    invoke-direct {v0, v1}, Lcg;-><init>(Ljava/lang/String;)V

    .line 825
    .line 826
    .line 827
    throw v0

    .line 828
    :cond_2e
    iput v0, v4, Lac;->f:I

    .line 829
    .line 830
    invoke-virtual {v4}, Lac;->Y()V

    .line 831
    .line 832
    .line 833
    goto/16 :goto_12

    .line 834
    .line 835
    :pswitch_7
    invoke-static {v10}, Lbd;->V(I)Z

    .line 836
    .line 837
    .line 838
    move-result v4

    .line 839
    if-eqz v4, :cond_2f

    .line 840
    .line 841
    iget-object v4, p0, Lbn;->a:Lac;

    .line 842
    .line 843
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 844
    .line 845
    .line 846
    :cond_2f
    iget-object v4, p0, Lbn;->a:Lac;

    .line 847
    .line 848
    iget-object v5, v4, Lac;->m:Lac;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 849
    .line 850
    const-string v6, " that does not belong to this FragmentManager!"

    .line 851
    .line 852
    const-string v7, " declared target fragment "

    .line 853
    .line 854
    if-eqz v5, :cond_31

    .line 855
    .line 856
    :try_start_2
    iget-object v4, p0, Lbn;->e:Lbcc;

    .line 857
    .line 858
    iget-object v5, v5, Lac;->k:Ljava/lang/String;

    .line 859
    .line 860
    invoke-virtual {v4, v5}, Lbcc;->d(Ljava/lang/String;)Lbn;

    .line 861
    .line 862
    .line 863
    move-result-object v4

    .line 864
    if-eqz v4, :cond_30

    .line 865
    .line 866
    iget-object v5, p0, Lbn;->a:Lac;

    .line 867
    .line 868
    iget-object v6, v5, Lac;->m:Lac;

    .line 869
    .line 870
    iget-object v6, v6, Lac;->k:Ljava/lang/String;

    .line 871
    .line 872
    iput-object v6, v5, Lac;->n:Ljava/lang/String;

    .line 873
    .line 874
    iput-object v11, v5, Lac;->m:Lac;

    .line 875
    .line 876
    move-object v11, v4

    .line 877
    goto :goto_f

    .line 878
    :cond_30
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 879
    .line 880
    new-instance v1, Ljava/lang/StringBuilder;

    .line 881
    .line 882
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 883
    .line 884
    .line 885
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 886
    .line 887
    .line 888
    iget-object v3, p0, Lbn;->a:Lac;

    .line 889
    .line 890
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 891
    .line 892
    .line 893
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 894
    .line 895
    .line 896
    iget-object v3, p0, Lbn;->a:Lac;

    .line 897
    .line 898
    iget-object v3, v3, Lac;->m:Lac;

    .line 899
    .line 900
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 901
    .line 902
    .line 903
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 904
    .line 905
    .line 906
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 907
    .line 908
    .line 909
    move-result-object v1

    .line 910
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 911
    .line 912
    .line 913
    throw v0

    .line 914
    :cond_31
    iget-object v4, v4, Lac;->n:Ljava/lang/String;

    .line 915
    .line 916
    if-eqz v4, :cond_33

    .line 917
    .line 918
    iget-object v5, p0, Lbn;->e:Lbcc;

    .line 919
    .line 920
    invoke-virtual {v5, v4}, Lbcc;->d(Ljava/lang/String;)Lbn;

    .line 921
    .line 922
    .line 923
    move-result-object v11

    .line 924
    if-eqz v11, :cond_32

    .line 925
    .line 926
    goto :goto_f

    .line 927
    :cond_32
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 928
    .line 929
    new-instance v1, Ljava/lang/StringBuilder;

    .line 930
    .line 931
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 932
    .line 933
    .line 934
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 935
    .line 936
    .line 937
    iget-object v3, p0, Lbn;->a:Lac;

    .line 938
    .line 939
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 940
    .line 941
    .line 942
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 943
    .line 944
    .line 945
    iget-object v3, p0, Lbn;->a:Lac;

    .line 946
    .line 947
    iget-object v3, v3, Lac;->n:Ljava/lang/String;

    .line 948
    .line 949
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 950
    .line 951
    .line 952
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 953
    .line 954
    .line 955
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 956
    .line 957
    .line 958
    move-result-object v1

    .line 959
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 960
    .line 961
    .line 962
    throw v0

    .line 963
    :cond_33
    :goto_f
    if-eqz v11, :cond_34

    .line 964
    .line 965
    invoke-virtual {v11}, Lbn;->d()V

    .line 966
    .line 967
    .line 968
    :cond_34
    iget-object v4, p0, Lbn;->a:Lac;

    .line 969
    .line 970
    iget-object v5, v4, Lac;->A:Lbd;

    .line 971
    .line 972
    iget-object v6, v5, Lbd;->l:Lam;

    .line 973
    .line 974
    iput-object v6, v4, Lac;->B:Lam;

    .line 975
    .line 976
    iget-object v5, v5, Lbd;->n:Lac;

    .line 977
    .line 978
    iput-object v5, v4, Lac;->D:Lac;

    .line 979
    .line 980
    iget-object v5, p0, Lbn;->c:Lcsx;

    .line 981
    .line 982
    invoke-virtual {v5, v4, v2}, Lcsx;->t(Lac;Z)V

    .line 983
    .line 984
    .line 985
    iget-object v4, p0, Lbn;->a:Lac;

    .line 986
    .line 987
    iget-object v5, v4, Lac;->ab:Ljava/util/ArrayList;

    .line 988
    .line 989
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 990
    .line 991
    .line 992
    move-result v6

    .line 993
    move v7, v2

    .line 994
    :goto_10
    if-ge v7, v6, :cond_35

    .line 995
    .line 996
    invoke-interface {v5, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 997
    .line 998
    .line 999
    move-result-object v8

    .line 1000
    check-cast v8, Lpac;

    .line 1001
    .line 1002
    invoke-virtual {v8}, Lpac;->P()V

    .line 1003
    .line 1004
    .line 1005
    add-int/lit8 v7, v7, 0x1

    .line 1006
    .line 1007
    goto :goto_10

    .line 1008
    :cond_35
    iget-object v5, v4, Lac;->ab:Ljava/util/ArrayList;

    .line 1009
    .line 1010
    invoke-virtual {v5}, Ljava/util/ArrayList;->clear()V

    .line 1011
    .line 1012
    .line 1013
    iget-object v5, v4, Lac;->C:Lbd;

    .line 1014
    .line 1015
    iget-object v6, v4, Lac;->B:Lam;

    .line 1016
    .line 1017
    invoke-virtual {v4}, Lac;->aW()Laj;

    .line 1018
    .line 1019
    .line 1020
    move-result-object v7

    .line 1021
    invoke-virtual {v5, v6, v7, v4}, Lbd;->m(Lam;Laj;Lac;)V

    .line 1022
    .line 1023
    .line 1024
    iput v2, v4, Lac;->f:I

    .line 1025
    .line 1026
    iput-boolean v2, v4, Lac;->N:Z

    .line 1027
    .line 1028
    iget-object v5, v4, Lac;->B:Lam;

    .line 1029
    .line 1030
    iget-object v5, v5, Lam;->c:Landroid/content/Context;

    .line 1031
    .line 1032
    invoke-virtual {v4, v5}, Lac;->f(Landroid/content/Context;)V

    .line 1033
    .line 1034
    .line 1035
    iget-boolean v5, v4, Lac;->N:Z

    .line 1036
    .line 1037
    if-eqz v5, :cond_37

    .line 1038
    .line 1039
    iget-object v3, v4, Lac;->A:Lbd;

    .line 1040
    .line 1041
    iget-object v3, v3, Lbd;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 1042
    .line 1043
    invoke-virtual {v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v3

    .line 1047
    :goto_11
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 1048
    .line 1049
    .line 1050
    move-result v5

    .line 1051
    if-eqz v5, :cond_36

    .line 1052
    .line 1053
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v5

    .line 1057
    check-cast v5, Lbi;

    .line 1058
    .line 1059
    invoke-interface {v5}, Lbi;->d()V

    .line 1060
    .line 1061
    .line 1062
    goto :goto_11

    .line 1063
    :cond_36
    iget-object v3, v4, Lac;->C:Lbd;

    .line 1064
    .line 1065
    iput-boolean v2, v3, Lbd;->r:Z

    .line 1066
    .line 1067
    iput-boolean v2, v3, Lbd;->s:Z

    .line 1068
    .line 1069
    iget-object v4, v3, Lbd;->u:Lbh;

    .line 1070
    .line 1071
    iput-boolean v2, v4, Lbh;->g:Z

    .line 1072
    .line 1073
    invoke-virtual {v3, v2}, Lbd;->C(I)V

    .line 1074
    .line 1075
    .line 1076
    iget-object v3, p0, Lbn;->c:Lcsx;

    .line 1077
    .line 1078
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1079
    .line 1080
    invoke-virtual {v3, v4, v2}, Lcsx;->o(Lac;Z)V

    .line 1081
    .line 1082
    .line 1083
    goto :goto_12

    .line 1084
    :cond_37
    new-instance v0, Lcg;

    .line 1085
    .line 1086
    const-string v1, " did not call through to super.onAttach()"

    .line 1087
    .line 1088
    invoke-static {v4, v3, v1}, La;->al(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1089
    .line 1090
    .line 1091
    move-result-object v1

    .line 1092
    invoke-direct {v0, v1}, Lcg;-><init>(Ljava/lang/String;)V

    .line 1093
    .line 1094
    .line 1095
    throw v0

    .line 1096
    :cond_38
    add-int/lit8 v12, v12, -0x1

    .line 1097
    .line 1098
    packed-switch v12, :pswitch_data_1

    .line 1099
    .line 1100
    .line 1101
    :goto_12
    move v3, v0

    .line 1102
    goto/16 :goto_0

    .line 1103
    .line 1104
    :pswitch_8
    invoke-static {v10}, Lbd;->V(I)Z

    .line 1105
    .line 1106
    .line 1107
    move-result v4

    .line 1108
    if-eqz v4, :cond_39

    .line 1109
    .line 1110
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1111
    .line 1112
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1113
    .line 1114
    .line 1115
    :cond_39
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1116
    .line 1117
    iget-object v5, v4, Lac;->C:Lbd;

    .line 1118
    .line 1119
    invoke-virtual {v5}, Lbd;->y()V

    .line 1120
    .line 1121
    .line 1122
    iget-object v5, v4, Lac;->P:Landroid/view/View;

    .line 1123
    .line 1124
    if-eqz v5, :cond_3a

    .line 1125
    .line 1126
    iget-object v5, v4, Lac;->Y:Lbs;

    .line 1127
    .line 1128
    sget-object v7, Laax;->ON_PAUSE:Laax;

    .line 1129
    .line 1130
    invoke-virtual {v5, v7}, Lbs;->a(Laax;)V

    .line 1131
    .line 1132
    .line 1133
    :cond_3a
    iget-object v5, v4, Lac;->ac:Laaz;

    .line 1134
    .line 1135
    sget-object v7, Laax;->ON_PAUSE:Laax;

    .line 1136
    .line 1137
    invoke-virtual {v5, v7}, Laaz;->b(Laax;)V

    .line 1138
    .line 1139
    .line 1140
    iput v6, v4, Lac;->f:I

    .line 1141
    .line 1142
    iput-boolean v2, v4, Lac;->N:Z

    .line 1143
    .line 1144
    invoke-virtual {v4}, Lac;->U()V

    .line 1145
    .line 1146
    .line 1147
    iget-boolean v5, v4, Lac;->N:Z

    .line 1148
    .line 1149
    if-eqz v5, :cond_3b

    .line 1150
    .line 1151
    iget-object v3, p0, Lbn;->c:Lcsx;

    .line 1152
    .line 1153
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1154
    .line 1155
    invoke-virtual {v3, v4, v2}, Lcsx;->s(Lac;Z)V

    .line 1156
    .line 1157
    .line 1158
    goto :goto_12

    .line 1159
    :cond_3b
    new-instance v0, Lcg;

    .line 1160
    .line 1161
    const-string v1, " did not call through to super.onPause()"

    .line 1162
    .line 1163
    invoke-static {v4, v3, v1}, La;->al(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1164
    .line 1165
    .line 1166
    move-result-object v1

    .line 1167
    invoke-direct {v0, v1}, Lcg;-><init>(Ljava/lang/String;)V

    .line 1168
    .line 1169
    .line 1170
    throw v0

    .line 1171
    :pswitch_9
    iput v7, v5, Lac;->f:I

    .line 1172
    .line 1173
    goto :goto_12

    .line 1174
    :pswitch_a
    invoke-static {v10}, Lbd;->V(I)Z

    .line 1175
    .line 1176
    .line 1177
    move-result v4

    .line 1178
    if-eqz v4, :cond_3c

    .line 1179
    .line 1180
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1181
    .line 1182
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1183
    .line 1184
    .line 1185
    :cond_3c
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1186
    .line 1187
    iget-object v5, v4, Lac;->C:Lbd;

    .line 1188
    .line 1189
    invoke-virtual {v5}, Lbd;->D()V

    .line 1190
    .line 1191
    .line 1192
    iget-object v5, v4, Lac;->P:Landroid/view/View;

    .line 1193
    .line 1194
    if-eqz v5, :cond_3d

    .line 1195
    .line 1196
    iget-object v5, v4, Lac;->Y:Lbs;

    .line 1197
    .line 1198
    sget-object v6, Laax;->ON_STOP:Laax;

    .line 1199
    .line 1200
    invoke-virtual {v5, v6}, Lbs;->a(Laax;)V

    .line 1201
    .line 1202
    .line 1203
    :cond_3d
    iget-object v5, v4, Lac;->ac:Laaz;

    .line 1204
    .line 1205
    sget-object v6, Laax;->ON_STOP:Laax;

    .line 1206
    .line 1207
    invoke-virtual {v5, v6}, Laaz;->b(Laax;)V

    .line 1208
    .line 1209
    .line 1210
    iput v9, v4, Lac;->f:I

    .line 1211
    .line 1212
    iput-boolean v2, v4, Lac;->N:Z

    .line 1213
    .line 1214
    invoke-virtual {v4}, Lac;->l()V

    .line 1215
    .line 1216
    .line 1217
    iget-boolean v5, v4, Lac;->N:Z

    .line 1218
    .line 1219
    if-eqz v5, :cond_3e

    .line 1220
    .line 1221
    iget-object v3, p0, Lbn;->c:Lcsx;

    .line 1222
    .line 1223
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1224
    .line 1225
    invoke-virtual {v3, v4, v2}, Lcsx;->y(Lac;Z)V

    .line 1226
    .line 1227
    .line 1228
    goto :goto_12

    .line 1229
    :cond_3e
    new-instance v0, Lcg;

    .line 1230
    .line 1231
    const-string v1, " did not call through to super.onStop()"

    .line 1232
    .line 1233
    invoke-static {v4, v3, v1}, La;->al(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1234
    .line 1235
    .line 1236
    move-result-object v1

    .line 1237
    invoke-direct {v0, v1}, Lcg;-><init>(Ljava/lang/String;)V

    .line 1238
    .line 1239
    .line 1240
    throw v0

    .line 1241
    :pswitch_b
    invoke-static {v10}, Lbd;->V(I)Z

    .line 1242
    .line 1243
    .line 1244
    move-result v3

    .line 1245
    if-eqz v3, :cond_3f

    .line 1246
    .line 1247
    iget-object v3, p0, Lbn;->a:Lac;

    .line 1248
    .line 1249
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1250
    .line 1251
    .line 1252
    :cond_3f
    iget-object v3, p0, Lbn;->a:Lac;

    .line 1253
    .line 1254
    iget-boolean v4, v3, Lac;->t:Z

    .line 1255
    .line 1256
    iget-object v4, v3, Lac;->P:Landroid/view/View;

    .line 1257
    .line 1258
    if-eqz v4, :cond_40

    .line 1259
    .line 1260
    iget-object v3, v3, Lac;->h:Landroid/util/SparseArray;

    .line 1261
    .line 1262
    if-nez v3, :cond_40

    .line 1263
    .line 1264
    invoke-virtual {p0}, Lbn;->f()V

    .line 1265
    .line 1266
    .line 1267
    :cond_40
    iget-object v3, p0, Lbn;->a:Lac;

    .line 1268
    .line 1269
    iget-object v4, v3, Lac;->P:Landroid/view/View;

    .line 1270
    .line 1271
    if-eqz v4, :cond_42

    .line 1272
    .line 1273
    iget-object v4, v3, Lac;->O:Landroid/view/ViewGroup;

    .line 1274
    .line 1275
    if-eqz v4, :cond_42

    .line 1276
    .line 1277
    invoke-virtual {v3}, Lac;->F()Lbd;

    .line 1278
    .line 1279
    .line 1280
    move-result-object v3

    .line 1281
    invoke-static {v4, v3}, Lcf;->c(Landroid/view/ViewGroup;Lbd;)Lcf;

    .line 1282
    .line 1283
    .line 1284
    move-result-object v3

    .line 1285
    invoke-static {v1}, Lbd;->V(I)Z

    .line 1286
    .line 1287
    .line 1288
    move-result v4

    .line 1289
    if-eqz v4, :cond_41

    .line 1290
    .line 1291
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1292
    .line 1293
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1294
    .line 1295
    .line 1296
    :cond_41
    sget-object v4, Lcd;->a:Lcd;

    .line 1297
    .line 1298
    sget-object v5, Lcc;->c:Lcc;

    .line 1299
    .line 1300
    invoke-virtual {v3, v4, v5, p0}, Lcf;->f(Lcd;Lcc;Lbn;)V

    .line 1301
    .line 1302
    .line 1303
    :cond_42
    iget-object v3, p0, Lbn;->a:Lac;

    .line 1304
    .line 1305
    iput v10, v3, Lac;->f:I

    .line 1306
    .line 1307
    goto/16 :goto_12

    .line 1308
    .line 1309
    :pswitch_c
    iput-boolean v2, v5, Lac;->v:Z

    .line 1310
    .line 1311
    iput v1, v5, Lac;->f:I

    .line 1312
    .line 1313
    goto/16 :goto_12

    .line 1314
    .line 1315
    :pswitch_d
    invoke-static {v10}, Lbd;->V(I)Z

    .line 1316
    .line 1317
    .line 1318
    move-result v4

    .line 1319
    if-eqz v4, :cond_43

    .line 1320
    .line 1321
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1322
    .line 1323
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1324
    .line 1325
    .line 1326
    :cond_43
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1327
    .line 1328
    iget-object v5, v4, Lac;->O:Landroid/view/ViewGroup;

    .line 1329
    .line 1330
    if-eqz v5, :cond_44

    .line 1331
    .line 1332
    iget-object v4, v4, Lac;->P:Landroid/view/View;

    .line 1333
    .line 1334
    if-eqz v4, :cond_44

    .line 1335
    .line 1336
    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 1337
    .line 1338
    .line 1339
    :cond_44
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1340
    .line 1341
    iget-object v5, v4, Lac;->C:Lbd;

    .line 1342
    .line 1343
    invoke-virtual {v5, v0}, Lbd;->C(I)V

    .line 1344
    .line 1345
    .line 1346
    iget-object v5, v4, Lac;->P:Landroid/view/View;

    .line 1347
    .line 1348
    if-eqz v5, :cond_45

    .line 1349
    .line 1350
    iget-object v5, v4, Lac;->Y:Lbs;

    .line 1351
    .line 1352
    invoke-virtual {v5}, Lbs;->J()Laaz;

    .line 1353
    .line 1354
    .line 1355
    move-result-object v5

    .line 1356
    iget-object v5, v5, Laaz;->a:Laay;

    .line 1357
    .line 1358
    sget-object v6, Laay;->c:Laay;

    .line 1359
    .line 1360
    invoke-virtual {v5, v6}, Laay;->a(Laay;)Z

    .line 1361
    .line 1362
    .line 1363
    move-result v5

    .line 1364
    if-eqz v5, :cond_45

    .line 1365
    .line 1366
    iget-object v5, v4, Lac;->Y:Lbs;

    .line 1367
    .line 1368
    sget-object v6, Laax;->ON_DESTROY:Laax;

    .line 1369
    .line 1370
    invoke-virtual {v5, v6}, Lbs;->a(Laax;)V

    .line 1371
    .line 1372
    .line 1373
    :cond_45
    iput v0, v4, Lac;->f:I

    .line 1374
    .line 1375
    iput-boolean v2, v4, Lac;->N:Z

    .line 1376
    .line 1377
    invoke-virtual {v4}, Lac;->h()V

    .line 1378
    .line 1379
    .line 1380
    iget-boolean v5, v4, Lac;->N:Z

    .line 1381
    .line 1382
    if-eqz v5, :cond_47

    .line 1383
    .line 1384
    invoke-static {v4}, Lacs;->a(Labc;)Lacs;

    .line 1385
    .line 1386
    .line 1387
    move-result-object v3

    .line 1388
    iget-object v3, v3, Lacs;->b:Lacw;

    .line 1389
    .line 1390
    iget-object v5, v3, Lacw;->b:Lqb;

    .line 1391
    .line 1392
    invoke-virtual {v5}, Lqb;->b()I

    .line 1393
    .line 1394
    .line 1395
    move-result v5

    .line 1396
    move v6, v2

    .line 1397
    :goto_13
    if-ge v6, v5, :cond_46

    .line 1398
    .line 1399
    iget-object v7, v3, Lacw;->b:Lqb;

    .line 1400
    .line 1401
    invoke-virtual {v7, v6}, Lqb;->c(I)Ljava/lang/Object;

    .line 1402
    .line 1403
    .line 1404
    move-result-object v7

    .line 1405
    check-cast v7, Lact;

    .line 1406
    .line 1407
    invoke-virtual {v7}, Lact;->j()V

    .line 1408
    .line 1409
    .line 1410
    add-int/lit8 v6, v6, 0x1

    .line 1411
    .line 1412
    goto :goto_13

    .line 1413
    :cond_46
    iput-boolean v2, v4, Lac;->y:Z

    .line 1414
    .line 1415
    iget-object v3, p0, Lbn;->c:Lcsx;

    .line 1416
    .line 1417
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1418
    .line 1419
    invoke-virtual {v3, v4, v2}, Lcsx;->A(Lac;Z)V

    .line 1420
    .line 1421
    .line 1422
    iget-object v3, p0, Lbn;->a:Lac;

    .line 1423
    .line 1424
    iput-object v11, v3, Lac;->O:Landroid/view/ViewGroup;

    .line 1425
    .line 1426
    iput-object v11, v3, Lac;->P:Landroid/view/View;

    .line 1427
    .line 1428
    iput-object v11, v3, Lac;->Y:Lbs;

    .line 1429
    .line 1430
    iget-object v3, v3, Lac;->Z:Labl;

    .line 1431
    .line 1432
    invoke-virtual {v3, v11}, Labl;->h(Ljava/lang/Object;)V

    .line 1433
    .line 1434
    .line 1435
    iget-object v3, p0, Lbn;->a:Lac;

    .line 1436
    .line 1437
    iput-boolean v2, v3, Lac;->v:Z

    .line 1438
    .line 1439
    iput v0, v3, Lac;->f:I

    .line 1440
    .line 1441
    goto/16 :goto_12

    .line 1442
    .line 1443
    :cond_47
    new-instance v0, Lcg;

    .line 1444
    .line 1445
    const-string v1, " did not call through to super.onDestroyView()"

    .line 1446
    .line 1447
    invoke-static {v4, v3, v1}, La;->al(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1448
    .line 1449
    .line 1450
    move-result-object v1

    .line 1451
    invoke-direct {v0, v1}, Lcg;-><init>(Ljava/lang/String;)V

    .line 1452
    .line 1453
    .line 1454
    throw v0

    .line 1455
    :pswitch_e
    iget-boolean v4, v5, Lac;->t:Z

    .line 1456
    .line 1457
    invoke-static {v10}, Lbd;->V(I)Z

    .line 1458
    .line 1459
    .line 1460
    move-result v4

    .line 1461
    if-eqz v4, :cond_48

    .line 1462
    .line 1463
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1464
    .line 1465
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1466
    .line 1467
    .line 1468
    :cond_48
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1469
    .line 1470
    iget-boolean v5, v4, Lac;->r:Z

    .line 1471
    .line 1472
    if-eqz v5, :cond_49

    .line 1473
    .line 1474
    invoke-virtual {v4}, Lac;->al()Z

    .line 1475
    .line 1476
    .line 1477
    move-result v4

    .line 1478
    if-nez v4, :cond_49

    .line 1479
    .line 1480
    move v4, v0

    .line 1481
    goto :goto_14

    .line 1482
    :cond_49
    move v4, v2

    .line 1483
    :goto_14
    if-eqz v4, :cond_4a

    .line 1484
    .line 1485
    iget-object v5, p0, Lbn;->a:Lac;

    .line 1486
    .line 1487
    iget-boolean v6, v5, Lac;->t:Z

    .line 1488
    .line 1489
    iget-object v6, p0, Lbn;->e:Lbcc;

    .line 1490
    .line 1491
    iget-object v5, v5, Lac;->k:Ljava/lang/String;

    .line 1492
    .line 1493
    invoke-virtual {v6, v5, v11}, Lbcc;->a(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 1494
    .line 1495
    .line 1496
    :cond_4a
    if-nez v4, :cond_4d

    .line 1497
    .line 1498
    iget-object v5, p0, Lbn;->e:Lbcc;

    .line 1499
    .line 1500
    iget-object v5, v5, Lbcc;->d:Ljava/lang/Object;

    .line 1501
    .line 1502
    iget-object v6, p0, Lbn;->a:Lac;

    .line 1503
    .line 1504
    check-cast v5, Lbh;

    .line 1505
    .line 1506
    invoke-virtual {v5, v6}, Lbh;->e(Lac;)Z

    .line 1507
    .line 1508
    .line 1509
    move-result v5

    .line 1510
    if-eqz v5, :cond_4b

    .line 1511
    .line 1512
    goto :goto_15

    .line 1513
    :cond_4b
    iget-object v3, p0, Lbn;->a:Lac;

    .line 1514
    .line 1515
    iget-object v3, v3, Lac;->n:Ljava/lang/String;

    .line 1516
    .line 1517
    if-eqz v3, :cond_4c

    .line 1518
    .line 1519
    iget-object v4, p0, Lbn;->e:Lbcc;

    .line 1520
    .line 1521
    invoke-virtual {v4, v3}, Lbcc;->b(Ljava/lang/String;)Lac;

    .line 1522
    .line 1523
    .line 1524
    move-result-object v3

    .line 1525
    if-eqz v3, :cond_4c

    .line 1526
    .line 1527
    iget-boolean v4, v3, Lac;->J:Z

    .line 1528
    .line 1529
    if-eqz v4, :cond_4c

    .line 1530
    .line 1531
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1532
    .line 1533
    iput-object v3, v4, Lac;->m:Lac;

    .line 1534
    .line 1535
    :cond_4c
    iget-object v3, p0, Lbn;->a:Lac;

    .line 1536
    .line 1537
    iput v2, v3, Lac;->f:I

    .line 1538
    .line 1539
    goto/16 :goto_12

    .line 1540
    .line 1541
    :cond_4d
    :goto_15
    iget-object v5, p0, Lbn;->a:Lac;

    .line 1542
    .line 1543
    iget-object v5, v5, Lac;->B:Lam;

    .line 1544
    .line 1545
    instance-of v6, v5, Lack;

    .line 1546
    .line 1547
    if-eqz v6, :cond_4e

    .line 1548
    .line 1549
    iget-object v5, p0, Lbn;->e:Lbcc;

    .line 1550
    .line 1551
    iget-object v5, v5, Lbcc;->d:Ljava/lang/Object;

    .line 1552
    .line 1553
    check-cast v5, Lbh;

    .line 1554
    .line 1555
    iget-boolean v5, v5, Lbh;->f:Z

    .line 1556
    .line 1557
    goto :goto_16

    .line 1558
    :cond_4e
    iget-object v5, v5, Lam;->c:Landroid/content/Context;

    .line 1559
    .line 1560
    check-cast v5, Landroid/app/Activity;

    .line 1561
    .line 1562
    invoke-virtual {v5}, Landroid/app/Activity;->isChangingConfigurations()Z

    .line 1563
    .line 1564
    .line 1565
    move-result v5

    .line 1566
    xor-int/2addr v5, v0

    .line 1567
    :goto_16
    if-eqz v4, :cond_4f

    .line 1568
    .line 1569
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1570
    .line 1571
    iget-boolean v4, v4, Lac;->t:Z

    .line 1572
    .line 1573
    goto :goto_17

    .line 1574
    :cond_4f
    if-eqz v5, :cond_50

    .line 1575
    .line 1576
    :goto_17
    iget-object v4, p0, Lbn;->e:Lbcc;

    .line 1577
    .line 1578
    iget-object v4, v4, Lbcc;->d:Ljava/lang/Object;

    .line 1579
    .line 1580
    iget-object v5, p0, Lbn;->a:Lac;

    .line 1581
    .line 1582
    check-cast v4, Lbh;

    .line 1583
    .line 1584
    invoke-virtual {v4, v5, v2}, Lbh;->a(Lac;Z)V

    .line 1585
    .line 1586
    .line 1587
    :cond_50
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1588
    .line 1589
    iget-object v5, v4, Lac;->C:Lbd;

    .line 1590
    .line 1591
    invoke-virtual {v5}, Lbd;->s()V

    .line 1592
    .line 1593
    .line 1594
    iget-object v5, v4, Lac;->ac:Laaz;

    .line 1595
    .line 1596
    sget-object v6, Laax;->ON_DESTROY:Laax;

    .line 1597
    .line 1598
    invoke-virtual {v5, v6}, Laaz;->b(Laax;)V

    .line 1599
    .line 1600
    .line 1601
    iput v2, v4, Lac;->f:I

    .line 1602
    .line 1603
    iput-boolean v2, v4, Lac;->N:Z

    .line 1604
    .line 1605
    iput-boolean v2, v4, Lac;->V:Z

    .line 1606
    .line 1607
    invoke-virtual {v4}, Lac;->T()V

    .line 1608
    .line 1609
    .line 1610
    iget-boolean v5, v4, Lac;->N:Z

    .line 1611
    .line 1612
    if-eqz v5, :cond_54

    .line 1613
    .line 1614
    iget-object v3, p0, Lbn;->c:Lcsx;

    .line 1615
    .line 1616
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1617
    .line 1618
    invoke-virtual {v3, v4, v2}, Lcsx;->q(Lac;Z)V

    .line 1619
    .line 1620
    .line 1621
    iget-object v3, p0, Lbn;->e:Lbcc;

    .line 1622
    .line 1623
    invoke-virtual {v3}, Lbcc;->e()Ljava/util/List;

    .line 1624
    .line 1625
    .line 1626
    move-result-object v3

    .line 1627
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1628
    .line 1629
    .line 1630
    move-result-object v3

    .line 1631
    :cond_51
    :goto_18
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 1632
    .line 1633
    .line 1634
    move-result v4

    .line 1635
    if-eqz v4, :cond_52

    .line 1636
    .line 1637
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1638
    .line 1639
    .line 1640
    move-result-object v4

    .line 1641
    check-cast v4, Lbn;

    .line 1642
    .line 1643
    if-eqz v4, :cond_51

    .line 1644
    .line 1645
    iget-object v4, v4, Lbn;->a:Lac;

    .line 1646
    .line 1647
    iget-object v5, p0, Lbn;->a:Lac;

    .line 1648
    .line 1649
    iget-object v5, v5, Lac;->k:Ljava/lang/String;

    .line 1650
    .line 1651
    iget-object v6, v4, Lac;->n:Ljava/lang/String;

    .line 1652
    .line 1653
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1654
    .line 1655
    .line 1656
    move-result v5

    .line 1657
    if-eqz v5, :cond_51

    .line 1658
    .line 1659
    iget-object v5, p0, Lbn;->a:Lac;

    .line 1660
    .line 1661
    iput-object v5, v4, Lac;->m:Lac;

    .line 1662
    .line 1663
    iput-object v11, v4, Lac;->n:Ljava/lang/String;

    .line 1664
    .line 1665
    goto :goto_18

    .line 1666
    :cond_52
    iget-object v3, p0, Lbn;->a:Lac;

    .line 1667
    .line 1668
    iget-object v4, v3, Lac;->n:Ljava/lang/String;

    .line 1669
    .line 1670
    if-eqz v4, :cond_53

    .line 1671
    .line 1672
    iget-object v5, p0, Lbn;->e:Lbcc;

    .line 1673
    .line 1674
    invoke-virtual {v5, v4}, Lbcc;->b(Ljava/lang/String;)Lac;

    .line 1675
    .line 1676
    .line 1677
    move-result-object v4

    .line 1678
    iput-object v4, v3, Lac;->m:Lac;

    .line 1679
    .line 1680
    :cond_53
    iget-object v3, p0, Lbn;->e:Lbcc;

    .line 1681
    .line 1682
    invoke-virtual {v3, p0}, Lbcc;->k(Lbn;)V

    .line 1683
    .line 1684
    .line 1685
    goto/16 :goto_12

    .line 1686
    .line 1687
    :cond_54
    new-instance v0, Lcg;

    .line 1688
    .line 1689
    const-string v1, " did not call through to super.onDestroy()"

    .line 1690
    .line 1691
    invoke-static {v4, v3, v1}, La;->al(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1692
    .line 1693
    .line 1694
    move-result-object v1

    .line 1695
    invoke-direct {v0, v1}, Lcg;-><init>(Ljava/lang/String;)V

    .line 1696
    .line 1697
    .line 1698
    throw v0

    .line 1699
    :pswitch_f
    invoke-static {v10}, Lbd;->V(I)Z

    .line 1700
    .line 1701
    .line 1702
    move-result v4

    .line 1703
    if-eqz v4, :cond_55

    .line 1704
    .line 1705
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1706
    .line 1707
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1708
    .line 1709
    .line 1710
    :cond_55
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1711
    .line 1712
    iput v8, v4, Lac;->f:I

    .line 1713
    .line 1714
    iput-boolean v2, v4, Lac;->N:Z

    .line 1715
    .line 1716
    invoke-virtual {v4}, Lac;->i()V

    .line 1717
    .line 1718
    .line 1719
    iput-object v11, v4, Lac;->U:Landroid/view/LayoutInflater;

    .line 1720
    .line 1721
    iget-boolean v5, v4, Lac;->N:Z

    .line 1722
    .line 1723
    if-eqz v5, :cond_5a

    .line 1724
    .line 1725
    iget-object v3, v4, Lac;->C:Lbd;

    .line 1726
    .line 1727
    iget-boolean v5, v3, Lbd;->t:Z

    .line 1728
    .line 1729
    if-nez v5, :cond_56

    .line 1730
    .line 1731
    invoke-virtual {v3}, Lbd;->s()V

    .line 1732
    .line 1733
    .line 1734
    new-instance v3, Lbd;

    .line 1735
    .line 1736
    invoke-direct {v3}, Lbd;-><init>()V

    .line 1737
    .line 1738
    .line 1739
    iput-object v3, v4, Lac;->C:Lbd;

    .line 1740
    .line 1741
    :cond_56
    iget-object v3, p0, Lbn;->c:Lcsx;

    .line 1742
    .line 1743
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1744
    .line 1745
    invoke-virtual {v3, v4, v2}, Lcsx;->r(Lac;Z)V

    .line 1746
    .line 1747
    .line 1748
    iget-object v3, p0, Lbn;->a:Lac;

    .line 1749
    .line 1750
    iput v8, v3, Lac;->f:I

    .line 1751
    .line 1752
    iput-object v11, v3, Lac;->B:Lam;

    .line 1753
    .line 1754
    iput-object v11, v3, Lac;->D:Lac;

    .line 1755
    .line 1756
    iput-object v11, v3, Lac;->A:Lbd;

    .line 1757
    .line 1758
    iget-boolean v4, v3, Lac;->r:Z

    .line 1759
    .line 1760
    if-eqz v4, :cond_57

    .line 1761
    .line 1762
    invoke-virtual {v3}, Lac;->al()Z

    .line 1763
    .line 1764
    .line 1765
    move-result v3

    .line 1766
    if-nez v3, :cond_57

    .line 1767
    .line 1768
    goto :goto_19

    .line 1769
    :cond_57
    iget-object v3, p0, Lbn;->e:Lbcc;

    .line 1770
    .line 1771
    iget-object v3, v3, Lbcc;->d:Ljava/lang/Object;

    .line 1772
    .line 1773
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1774
    .line 1775
    check-cast v3, Lbh;

    .line 1776
    .line 1777
    invoke-virtual {v3, v4}, Lbh;->e(Lac;)Z

    .line 1778
    .line 1779
    .line 1780
    move-result v3

    .line 1781
    if-nez v3, :cond_58

    .line 1782
    .line 1783
    goto/16 :goto_12

    .line 1784
    .line 1785
    :cond_58
    :goto_19
    invoke-static {v10}, Lbd;->V(I)Z

    .line 1786
    .line 1787
    .line 1788
    move-result v3

    .line 1789
    if-eqz v3, :cond_59

    .line 1790
    .line 1791
    iget-object v3, p0, Lbn;->a:Lac;

    .line 1792
    .line 1793
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1794
    .line 1795
    .line 1796
    :cond_59
    iget-object v3, p0, Lbn;->a:Lac;

    .line 1797
    .line 1798
    invoke-virtual {v3}, Lac;->O()V

    .line 1799
    .line 1800
    .line 1801
    goto/16 :goto_12

    .line 1802
    .line 1803
    :cond_5a
    new-instance v0, Lcg;

    .line 1804
    .line 1805
    const-string v1, " did not call through to super.onDetach()"

    .line 1806
    .line 1807
    invoke-static {v4, v3, v1}, La;->al(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1808
    .line 1809
    .line 1810
    move-result-object v1

    .line 1811
    invoke-direct {v0, v1}, Lcg;-><init>(Ljava/lang/String;)V

    .line 1812
    .line 1813
    .line 1814
    throw v0

    .line 1815
    :cond_5b
    if-nez v3, :cond_5e

    .line 1816
    .line 1817
    if-ne v12, v8, :cond_5e

    .line 1818
    .line 1819
    iget-boolean v3, v5, Lac;->r:Z

    .line 1820
    .line 1821
    if-eqz v3, :cond_5e

    .line 1822
    .line 1823
    invoke-virtual {v5}, Lac;->al()Z

    .line 1824
    .line 1825
    .line 1826
    move-result v3

    .line 1827
    if-nez v3, :cond_5e

    .line 1828
    .line 1829
    iget-object v3, p0, Lbn;->a:Lac;

    .line 1830
    .line 1831
    iget-boolean v3, v3, Lac;->t:Z

    .line 1832
    .line 1833
    invoke-static {v10}, Lbd;->V(I)Z

    .line 1834
    .line 1835
    .line 1836
    move-result v3

    .line 1837
    if-eqz v3, :cond_5c

    .line 1838
    .line 1839
    iget-object v3, p0, Lbn;->a:Lac;

    .line 1840
    .line 1841
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1842
    .line 1843
    .line 1844
    :cond_5c
    iget-object v3, p0, Lbn;->e:Lbcc;

    .line 1845
    .line 1846
    iget-object v3, v3, Lbcc;->d:Ljava/lang/Object;

    .line 1847
    .line 1848
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1849
    .line 1850
    check-cast v3, Lbh;

    .line 1851
    .line 1852
    invoke-virtual {v3, v4, v0}, Lbh;->a(Lac;Z)V

    .line 1853
    .line 1854
    .line 1855
    iget-object v3, p0, Lbn;->e:Lbcc;

    .line 1856
    .line 1857
    invoke-virtual {v3, p0}, Lbcc;->k(Lbn;)V

    .line 1858
    .line 1859
    .line 1860
    invoke-static {v10}, Lbd;->V(I)Z

    .line 1861
    .line 1862
    .line 1863
    move-result v3

    .line 1864
    if-eqz v3, :cond_5d

    .line 1865
    .line 1866
    iget-object v3, p0, Lbn;->a:Lac;

    .line 1867
    .line 1868
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1869
    .line 1870
    .line 1871
    :cond_5d
    iget-object v3, p0, Lbn;->a:Lac;

    .line 1872
    .line 1873
    invoke-virtual {v3}, Lac;->O()V

    .line 1874
    .line 1875
    .line 1876
    :cond_5e
    iget-object v3, p0, Lbn;->a:Lac;

    .line 1877
    .line 1878
    iget-boolean v4, v3, Lac;->T:Z

    .line 1879
    .line 1880
    if-eqz v4, :cond_64

    .line 1881
    .line 1882
    iget-object v4, v3, Lac;->P:Landroid/view/View;

    .line 1883
    .line 1884
    if-eqz v4, :cond_62

    .line 1885
    .line 1886
    iget-object v4, v3, Lac;->O:Landroid/view/ViewGroup;

    .line 1887
    .line 1888
    if-eqz v4, :cond_62

    .line 1889
    .line 1890
    invoke-virtual {v3}, Lac;->F()Lbd;

    .line 1891
    .line 1892
    .line 1893
    move-result-object v3

    .line 1894
    invoke-static {v4, v3}, Lcf;->c(Landroid/view/ViewGroup;Lbd;)Lcf;

    .line 1895
    .line 1896
    .line 1897
    move-result-object v3

    .line 1898
    iget-object v4, p0, Lbn;->a:Lac;

    .line 1899
    .line 1900
    iget-boolean v4, v4, Lac;->H:Z

    .line 1901
    .line 1902
    if-eqz v4, :cond_60

    .line 1903
    .line 1904
    invoke-static {v1}, Lbd;->V(I)Z

    .line 1905
    .line 1906
    .line 1907
    move-result v1

    .line 1908
    if-eqz v1, :cond_5f

    .line 1909
    .line 1910
    iget-object v1, p0, Lbn;->a:Lac;

    .line 1911
    .line 1912
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1913
    .line 1914
    .line 1915
    :cond_5f
    sget-object v1, Lcd;->c:Lcd;

    .line 1916
    .line 1917
    sget-object v4, Lcc;->a:Lcc;

    .line 1918
    .line 1919
    invoke-virtual {v3, v1, v4, p0}, Lcf;->f(Lcd;Lcc;Lbn;)V

    .line 1920
    .line 1921
    .line 1922
    goto :goto_1a

    .line 1923
    :cond_60
    invoke-static {v1}, Lbd;->V(I)Z

    .line 1924
    .line 1925
    .line 1926
    move-result v1

    .line 1927
    if-eqz v1, :cond_61

    .line 1928
    .line 1929
    iget-object v1, p0, Lbn;->a:Lac;

    .line 1930
    .line 1931
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1932
    .line 1933
    .line 1934
    :cond_61
    sget-object v1, Lcd;->b:Lcd;

    .line 1935
    .line 1936
    sget-object v4, Lcc;->a:Lcc;

    .line 1937
    .line 1938
    invoke-virtual {v3, v1, v4, p0}, Lcf;->f(Lcd;Lcc;Lbn;)V

    .line 1939
    .line 1940
    .line 1941
    :cond_62
    :goto_1a
    iget-object v1, p0, Lbn;->a:Lac;

    .line 1942
    .line 1943
    iget-object v3, v1, Lac;->A:Lbd;

    .line 1944
    .line 1945
    if-eqz v3, :cond_63

    .line 1946
    .line 1947
    iget-boolean v4, v1, Lac;->q:Z

    .line 1948
    .line 1949
    if-eqz v4, :cond_63

    .line 1950
    .line 1951
    invoke-static {v1}, Lbd;->ac(Lac;)Z

    .line 1952
    .line 1953
    .line 1954
    move-result v1

    .line 1955
    if-eqz v1, :cond_63

    .line 1956
    .line 1957
    iput-boolean v0, v3, Lbd;->q:Z

    .line 1958
    .line 1959
    :cond_63
    iget-object v0, p0, Lbn;->a:Lac;

    .line 1960
    .line 1961
    iput-boolean v2, v0, Lac;->T:Z

    .line 1962
    .line 1963
    iget-boolean v1, v0, Lac;->H:Z

    .line 1964
    .line 1965
    iget-object v0, v0, Lac;->C:Lbd;

    .line 1966
    .line 1967
    invoke-virtual {v0}, Lbd;->v()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 1968
    .line 1969
    .line 1970
    :cond_64
    iput-boolean v2, p0, Lbn;->d:Z

    .line 1971
    .line 1972
    return-void

    .line 1973
    :catchall_0
    move-exception v0

    .line 1974
    iput-boolean v2, p0, Lbn;->d:Z

    .line 1975
    .line 1976
    throw v0

    .line 1977
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 1978
    .line 1979
    .line 1980
    .line 1981
    .line 1982
    .line 1983
    .line 1984
    .line 1985
    .line 1986
    .line 1987
    .line 1988
    .line 1989
    .line 1990
    .line 1991
    .line 1992
    .line 1993
    .line 1994
    .line 1995
    .line 1996
    .line 1997
    :pswitch_data_1
    .packed-switch -0x1
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
    .end packed-switch
    .line 1998
    .line 1999
    .line 2000
    .line 2001
    .line 2002
    .line 2003
    .line 2004
    .line 2005
    .line 2006
    .line 2007
    .line 2008
    .line 2009
    .line 2010
    .line 2011
    .line 2012
    .line 2013
    .line 2014
    .line 2015
    .line 2016
    .line 2017
    .line 2018
    .line 2019
    .line 2020
    .line 2021
    .line 2022
    .line 2023
    .line 2024
    .line 2025
    .line 2026
    .line 2027
    .line 2028
    .line 2029
    .line 2030
    .line 2031
    .line 2032
    .line 2033
    .line 2034
    .line 2035
    .line 2036
    .line 2037
    .line 2038
    .line 2039
    .line 2040
    .line 2041
    .line 2042
    .line 2043
    .line 2044
    .line 2045
    .line 2046
    .line 2047
    .line 2048
    .line 2049
    .line 2050
    .line 2051
    .line 2052
    .line 2053
    .line 2054
    .line 2055
    .line 2056
    .line 2057
    .line 2058
    .line 2059
    .line 2060
    .line 2061
    .line 2062
    .line 2063
    .line 2064
    .line 2065
    .line 2066
    .line 2067
    .line 2068
    .line 2069
    .line 2070
    .line 2071
    .line 2072
    .line 2073
    .line 2074
    .line 2075
    .line 2076
    .line 2077
    .line 2078
    .line 2079
    .line 2080
    .line 2081
    .line 2082
    .line 2083
    .line 2084
    .line 2085
    .line 2086
    .line 2087
    .line 2088
    .line 2089
    .line 2090
    .line 2091
    .line 2092
    .line 2093
    .line 2094
    .line 2095
    .line 2096
    .line 2097
    .line 2098
    .line 2099
    .line 2100
    .line 2101
    .line 2102
    .line 2103
    .line 2104
    .line 2105
    .line 2106
    .line 2107
    .line 2108
    .line 2109
    .line 2110
    .line 2111
    .line 2112
    .line 2113
    .line 2114
    .line 2115
    .line 2116
    .line 2117
    .line 2118
    .line 2119
    .line 2120
    .line 2121
    .line 2122
    .line 2123
    .line 2124
    .line 2125
    .line 2126
    .line 2127
    .line 2128
    .line 2129
    .line 2130
    .line 2131
    .line 2132
    .line 2133
    .line 2134
    .line 2135
    .line 2136
    .line 2137
    .line 2138
    .line 2139
    .line 2140
    .line 2141
    .line 2142
    .line 2143
    .line 2144
    .line 2145
    .line 2146
    .line 2147
    .line 2148
    .line 2149
    .line 2150
    .line 2151
    .line 2152
    .line 2153
    .line 2154
    .line 2155
    .line 2156
    .line 2157
    .line 2158
    .line 2159
    .line 2160
    .line 2161
    .line 2162
    .line 2163
    .line 2164
    .line 2165
    .line 2166
    .line 2167
    .line 2168
    .line 2169
    .line 2170
    .line 2171
    .line 2172
    .line 2173
    .line 2174
    .line 2175
    .line 2176
    .line 2177
    .line 2178
    .line 2179
    .line 2180
    .line 2181
    .line 2182
    .line 2183
    .line 2184
    .line 2185
    .line 2186
    .line 2187
    .line 2188
    .line 2189
    .line 2190
    .line 2191
    .line 2192
    .line 2193
    .line 2194
    .line 2195
    .line 2196
    .line 2197
    .line 2198
    .line 2199
    .line 2200
    .line 2201
    .line 2202
    .line 2203
    .line 2204
    .line 2205
    .line 2206
    .line 2207
    .line 2208
    .line 2209
    .line 2210
    .line 2211
    .line 2212
    .line 2213
    .line 2214
    .line 2215
    .line 2216
    .line 2217
    .line 2218
    .line 2219
    .line 2220
    .line 2221
    .line 2222
    .line 2223
    .line 2224
    .line 2225
    .line 2226
    .line 2227
    .line 2228
    .line 2229
    .line 2230
    .line 2231
    .line 2232
    .line 2233
    .line 2234
    .line 2235
    .line 2236
    .line 2237
    .line 2238
    .line 2239
    .line 2240
    .line 2241
    .line 2242
    .line 2243
    .line 2244
    .line 2245
    .line 2246
    .line 2247
    .line 2248
    .line 2249
    .line 2250
    .line 2251
    .line 2252
    .line 2253
    .line 2254
    .line 2255
    .line 2256
    .line 2257
    .line 2258
    .line 2259
    .line 2260
    .line 2261
    .line 2262
    .line 2263
    .line 2264
    .line 2265
    .line 2266
    .line 2267
    .line 2268
    .line 2269
    .line 2270
    .line 2271
    .line 2272
    .line 2273
    .line 2274
    .line 2275
    .line 2276
    .line 2277
    .line 2278
    .line 2279
    .line 2280
    .line 2281
    .line 2282
    .line 2283
    .line 2284
    .line 2285
    .line 2286
    .line 2287
    .line 2288
    .line 2289
    .line 2290
    .line 2291
    .line 2292
    .line 2293
    .line 2294
    .line 2295
    .line 2296
    .line 2297
    .line 2298
    .line 2299
    .line 2300
    .line 2301
    .line 2302
    .line 2303
    .line 2304
    .line 2305
    .line 2306
    .line 2307
    .line 2308
    .line 2309
    .line 2310
    .line 2311
    .line 2312
    .line 2313
    .line 2314
    .line 2315
    .line 2316
    .line 2317
    .line 2318
    .line 2319
    .line 2320
    .line 2321
    .line 2322
    .line 2323
    .line 2324
    .line 2325
    .line 2326
    .line 2327
    .line 2328
    .line 2329
    .line 2330
    .line 2331
    .line 2332
    .line 2333
    .line 2334
    .line 2335
    .line 2336
    .line 2337
    .line 2338
    .line 2339
    .line 2340
    .line 2341
    .line 2342
    .line 2343
    .line 2344
    .line 2345
    .line 2346
    .line 2347
    .line 2348
    .line 2349
    .line 2350
    .line 2351
    .line 2352
    .line 2353
    .line 2354
    .line 2355
    .line 2356
    .line 2357
    .line 2358
    .line 2359
    .line 2360
    .line 2361
    .line 2362
    .line 2363
    .line 2364
    .line 2365
    .line 2366
    .line 2367
    .line 2368
    .line 2369
    .line 2370
    .line 2371
    .line 2372
    .line 2373
    .line 2374
    .line 2375
    .line 2376
    .line 2377
    .line 2378
    .line 2379
    .line 2380
    .line 2381
    .line 2382
    .line 2383
    .line 2384
    .line 2385
    .line 2386
    .line 2387
    .line 2388
.end method

.method final e(Ljava/lang/ClassLoader;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lbn;->a:Lac;

    .line 2
    .line 3
    iget-object v0, v0, Lac;->g:Landroid/os/Bundle;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    invoke-virtual {v0, p1}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lbn;->a:Lac;

    .line 12
    .line 13
    iget-object p1, p1, Lac;->g:Landroid/os/Bundle;

    .line 14
    .line 15
    const-string v0, "savedInstanceState"

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    iget-object p1, p0, Lbn;->a:Lac;

    .line 24
    .line 25
    iget-object p1, p1, Lac;->g:Landroid/os/Bundle;

    .line 26
    .line 27
    new-instance v1, Landroid/os/Bundle;

    .line 28
    .line 29
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    :try_start_0
    iget-object p1, p0, Lbn;->a:Lac;

    .line 36
    .line 37
    iget-object v0, p1, Lac;->g:Landroid/os/Bundle;

    .line 38
    .line 39
    const-string v1, "viewState"

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getSparseParcelableArray(Ljava/lang/String;)Landroid/util/SparseArray;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p1, Lac;->h:Landroid/util/SparseArray;
    :try_end_0
    .catch Landroid/os/BadParcelableException; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    iget-object p1, p0, Lbn;->a:Lac;

    .line 48
    .line 49
    iget-object v0, p1, Lac;->g:Landroid/os/Bundle;

    .line 50
    .line 51
    const-string v1, "viewRegistryState"

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iput-object v0, p1, Lac;->i:Landroid/os/Bundle;

    .line 58
    .line 59
    iget-object p1, p0, Lbn;->a:Lac;

    .line 60
    .line 61
    iget-object p1, p1, Lac;->g:Landroid/os/Bundle;

    .line 62
    .line 63
    const-string v0, "state"

    .line 64
    .line 65
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    check-cast p1, Lbl;

    .line 70
    .line 71
    if-eqz p1, :cond_3

    .line 72
    .line 73
    iget-object v0, p0, Lbn;->a:Lac;

    .line 74
    .line 75
    iget-object v1, p1, Lbl;->m:Ljava/lang/String;

    .line 76
    .line 77
    iput-object v1, v0, Lac;->n:Ljava/lang/String;

    .line 78
    .line 79
    iget v1, p1, Lbl;->n:I

    .line 80
    .line 81
    iput v1, v0, Lac;->o:I

    .line 82
    .line 83
    iget-object v1, v0, Lac;->j:Ljava/lang/Boolean;

    .line 84
    .line 85
    if-eqz v1, :cond_2

    .line 86
    .line 87
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    iput-boolean p1, v0, Lac;->R:Z

    .line 92
    .line 93
    iget-object p1, p0, Lbn;->a:Lac;

    .line 94
    .line 95
    const/4 v0, 0x0

    .line 96
    iput-object v0, p1, Lac;->j:Ljava/lang/Boolean;

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_2
    iget-boolean p1, p1, Lbl;->o:Z

    .line 100
    .line 101
    iput-boolean p1, v0, Lac;->R:Z

    .line 102
    .line 103
    :cond_3
    :goto_0
    iget-object p0, p0, Lbn;->a:Lac;

    .line 104
    .line 105
    iget-boolean p1, p0, Lac;->R:Z

    .line 106
    .line 107
    if-nez p1, :cond_4

    .line 108
    .line 109
    const/4 p1, 0x1

    .line 110
    iput-boolean p1, p0, Lac;->Q:Z

    .line 111
    .line 112
    :cond_4
    :goto_1
    return-void

    .line 113
    :catch_0
    move-exception p1

    .line 114
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 115
    .line 116
    iget-object p0, p0, Lbn;->a:Lac;

    .line 117
    .line 118
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    const-string v1, "Failed to restore view hierarchy state for fragment "

    .line 126
    .line 127
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    invoke-direct {v0, p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 132
    .line 133
    .line 134
    throw v0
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

.method final f()V
    .locals 2

    .line 1
    iget-object v0, p0, Lbn;->a:Lac;

    .line 2
    .line 3
    iget-object v0, v0, Lac;->P:Landroid/view/View;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x2

    .line 9
    invoke-static {v0}, Lbd;->V(I)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, Lbn;->a:Lac;

    .line 16
    .line 17
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lbn;->a:Lac;

    .line 21
    .line 22
    iget-object v0, v0, Lac;->P:Landroid/view/View;

    .line 23
    .line 24
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    :cond_1
    new-instance v0, Landroid/util/SparseArray;

    .line 28
    .line 29
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lbn;->a:Lac;

    .line 33
    .line 34
    iget-object v1, v1, Lac;->P:Landroid/view/View;

    .line 35
    .line 36
    invoke-virtual {v1, v0}, Landroid/view/View;->saveHierarchyState(Landroid/util/SparseArray;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-lez v1, :cond_2

    .line 44
    .line 45
    iget-object v1, p0, Lbn;->a:Lac;

    .line 46
    .line 47
    iput-object v0, v1, Lac;->h:Landroid/util/SparseArray;

    .line 48
    .line 49
    :cond_2
    new-instance v0, Landroid/os/Bundle;

    .line 50
    .line 51
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 52
    .line 53
    .line 54
    iget-object v1, p0, Lbn;->a:Lac;

    .line 55
    .line 56
    iget-object v1, v1, Lac;->Y:Lbs;

    .line 57
    .line 58
    iget-object v1, v1, Lbs;->b:Lcsx;

    .line 59
    .line 60
    invoke-virtual {v1, v0}, Lcsx;->d(Landroid/os/Bundle;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Landroid/os/Bundle;->isEmpty()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-nez v1, :cond_3

    .line 68
    .line 69
    iget-object p0, p0, Lbn;->a:Lac;

    .line 70
    .line 71
    iput-object v0, p0, Lac;->i:Landroid/os/Bundle;

    .line 72
    .line 73
    :cond_3
    :goto_0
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
.end method
