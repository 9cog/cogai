.class public final Lkm;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Landroid/support/v7/widget/RecyclerView;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Landroid/support/v7/widget/RecyclerView;I)V
    .locals 0

    .line 1
    iput p2, p0, Lkm;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Lkm;->a:Landroid/support/v7/widget/RecyclerView;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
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


# virtual methods
.method public final run()V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lkm;->b:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_4

    .line 7
    .line 8
    iget-object v1, v0, Lkm;->a:Landroid/support/v7/widget/RecyclerView;

    .line 9
    .line 10
    iget-boolean v3, v1, Landroid/support/v7/widget/RecyclerView;->u:Z

    .line 11
    .line 12
    if-eqz v3, :cond_3

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/support/v7/widget/RecyclerView;->isLayoutRequested()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v0, v0, Lkm;->a:Landroid/support/v7/widget/RecyclerView;

    .line 22
    .line 23
    iget-boolean v1, v0, Landroid/support/v7/widget/RecyclerView;->s:Z

    .line 24
    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/support/v7/widget/RecyclerView;->requestLayout()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    iget-boolean v1, v0, Landroid/support/v7/widget/RecyclerView;->w:Z

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    iput-boolean v2, v0, Landroid/support/v7/widget/RecyclerView;->v:Z

    .line 36
    .line 37
    return-void

    .line 38
    :cond_2
    invoke-virtual {v0}, Landroid/support/v7/widget/RecyclerView;->v()V

    .line 39
    .line 40
    .line 41
    :cond_3
    :goto_0
    return-void

    .line 42
    :cond_4
    iget-object v1, v0, Lkm;->a:Landroid/support/v7/widget/RecyclerView;

    .line 43
    .line 44
    iget-object v1, v1, Landroid/support/v7/widget/RecyclerView;->E:Lkt;

    .line 45
    .line 46
    if-eqz v1, :cond_10

    .line 47
    .line 48
    iget-object v4, v1, Lkt;->b:Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    xor-int/lit8 v5, v4, 0x1

    .line 55
    .line 56
    iget-object v6, v1, Lkt;->d:Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    iget-object v7, v1, Lkt;->e:Ljava/util/ArrayList;

    .line 63
    .line 64
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 65
    .line 66
    .line 67
    move-result v7

    .line 68
    xor-int/lit8 v8, v7, 0x1

    .line 69
    .line 70
    iget-object v9, v1, Lkt;->c:Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 73
    .line 74
    .line 75
    move-result v9

    .line 76
    if-eqz v4, :cond_5

    .line 77
    .line 78
    if-eqz v6, :cond_5

    .line 79
    .line 80
    if-eqz v9, :cond_5

    .line 81
    .line 82
    if-nez v7, :cond_10

    .line 83
    .line 84
    move v8, v2

    .line 85
    :cond_5
    iget-object v7, v1, Lkt;->b:Ljava/util/ArrayList;

    .line 86
    .line 87
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 88
    .line 89
    .line 90
    move-result v10

    .line 91
    const/4 v11, 0x0

    .line 92
    :goto_1
    const-wide/16 v12, 0x78

    .line 93
    .line 94
    if-ge v11, v10, :cond_6

    .line 95
    .line 96
    invoke-interface {v7, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v14

    .line 100
    check-cast v14, Llk;

    .line 101
    .line 102
    iget-object v15, v14, Llk;->a:Landroid/view/View;

    .line 103
    .line 104
    invoke-virtual {v15}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    iget-object v2, v1, Lkt;->k:Ljava/util/ArrayList;

    .line 109
    .line 110
    invoke-virtual {v2, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    invoke-virtual {v3, v12, v13}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    const/4 v12, 0x0

    .line 118
    invoke-virtual {v2, v12}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    new-instance v12, Lis;

    .line 123
    .line 124
    invoke-direct {v12, v1, v14, v3, v15}, Lis;-><init>(Lkt;Llk;Landroid/view/ViewPropertyAnimator;Landroid/view/View;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v2, v12}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-virtual {v2}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 132
    .line 133
    .line 134
    add-int/lit8 v11, v11, 0x1

    .line 135
    .line 136
    const/4 v2, 0x1

    .line 137
    goto :goto_1

    .line 138
    :cond_6
    iget-object v2, v1, Lkt;->b:Ljava/util/ArrayList;

    .line 139
    .line 140
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 141
    .line 142
    .line 143
    if-nez v6, :cond_8

    .line 144
    .line 145
    new-instance v2, Ljava/util/ArrayList;

    .line 146
    .line 147
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 148
    .line 149
    .line 150
    iget-object v3, v1, Lkt;->d:Ljava/util/ArrayList;

    .line 151
    .line 152
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 153
    .line 154
    .line 155
    iget-object v3, v1, Lkt;->g:Ljava/util/ArrayList;

    .line 156
    .line 157
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    iget-object v3, v1, Lkt;->d:Ljava/util/ArrayList;

    .line 161
    .line 162
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 163
    .line 164
    .line 165
    new-instance v3, Lir;

    .line 166
    .line 167
    const/4 v7, 0x1

    .line 168
    invoke-direct {v3, v1, v2, v7}, Lir;-><init>(Lkt;Ljava/util/ArrayList;I)V

    .line 169
    .line 170
    .line 171
    if-nez v4, :cond_7

    .line 172
    .line 173
    const/4 v7, 0x0

    .line 174
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    check-cast v2, Liy;

    .line 179
    .line 180
    iget-object v2, v2, Liy;->a:Llk;

    .line 181
    .line 182
    iget-object v2, v2, Llk;->a:Landroid/view/View;

    .line 183
    .line 184
    sget v7, Lwt;->a:I

    .line 185
    .line 186
    invoke-virtual {v2, v3, v12, v13}, Landroid/view/View;->postOnAnimationDelayed(Ljava/lang/Runnable;J)V

    .line 187
    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_7
    invoke-interface {v3}, Ljava/lang/Runnable;->run()V

    .line 191
    .line 192
    .line 193
    :cond_8
    :goto_2
    if-eqz v8, :cond_a

    .line 194
    .line 195
    new-instance v2, Ljava/util/ArrayList;

    .line 196
    .line 197
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 198
    .line 199
    .line 200
    iget-object v3, v1, Lkt;->e:Ljava/util/ArrayList;

    .line 201
    .line 202
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 203
    .line 204
    .line 205
    iget-object v3, v1, Lkt;->h:Ljava/util/ArrayList;

    .line 206
    .line 207
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    iget-object v3, v1, Lkt;->e:Ljava/util/ArrayList;

    .line 211
    .line 212
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 213
    .line 214
    .line 215
    new-instance v3, Lir;

    .line 216
    .line 217
    const/4 v7, 0x0

    .line 218
    invoke-direct {v3, v1, v2, v7}, Lir;-><init>(Lkt;Ljava/util/ArrayList;I)V

    .line 219
    .line 220
    .line 221
    if-nez v4, :cond_9

    .line 222
    .line 223
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    check-cast v2, Lix;

    .line 228
    .line 229
    iget-object v2, v2, Lix;->a:Llk;

    .line 230
    .line 231
    iget-object v2, v2, Llk;->a:Landroid/view/View;

    .line 232
    .line 233
    sget v7, Lwt;->a:I

    .line 234
    .line 235
    invoke-virtual {v2, v3, v12, v13}, Landroid/view/View;->postOnAnimationDelayed(Ljava/lang/Runnable;J)V

    .line 236
    .line 237
    .line 238
    goto :goto_3

    .line 239
    :cond_9
    invoke-interface {v3}, Ljava/lang/Runnable;->run()V

    .line 240
    .line 241
    .line 242
    :cond_a
    :goto_3
    if-nez v9, :cond_10

    .line 243
    .line 244
    new-instance v2, Ljava/util/ArrayList;

    .line 245
    .line 246
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 247
    .line 248
    .line 249
    iget-object v3, v1, Lkt;->c:Ljava/util/ArrayList;

    .line 250
    .line 251
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 252
    .line 253
    .line 254
    iget-object v3, v1, Lkt;->f:Ljava/util/ArrayList;

    .line 255
    .line 256
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    iget-object v3, v1, Lkt;->c:Ljava/util/ArrayList;

    .line 260
    .line 261
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 262
    .line 263
    .line 264
    new-instance v3, Lir;

    .line 265
    .line 266
    const/4 v7, 0x2

    .line 267
    invoke-direct {v3, v1, v2, v7}, Lir;-><init>(Lkt;Ljava/util/ArrayList;I)V

    .line 268
    .line 269
    .line 270
    if-eqz v4, :cond_c

    .line 271
    .line 272
    if-eqz v6, :cond_c

    .line 273
    .line 274
    if-eqz v8, :cond_b

    .line 275
    .line 276
    goto :goto_4

    .line 277
    :cond_b
    invoke-interface {v3}, Ljava/lang/Runnable;->run()V

    .line 278
    .line 279
    .line 280
    goto :goto_6

    .line 281
    :cond_c
    :goto_4
    const-wide/16 v9, 0x0

    .line 282
    .line 283
    const/4 v1, 0x1

    .line 284
    if-eq v1, v5, :cond_d

    .line 285
    .line 286
    move-wide v12, v9

    .line 287
    :cond_d
    const-wide/16 v4, 0xfa

    .line 288
    .line 289
    if-nez v6, :cond_e

    .line 290
    .line 291
    move-wide v6, v4

    .line 292
    goto :goto_5

    .line 293
    :cond_e
    move-wide v6, v9

    .line 294
    :goto_5
    if-eqz v8, :cond_f

    .line 295
    .line 296
    move-wide v9, v4

    .line 297
    :cond_f
    invoke-static {v6, v7, v9, v10}, Ljava/lang/Math;->max(JJ)J

    .line 298
    .line 299
    .line 300
    move-result-wide v4

    .line 301
    add-long/2addr v12, v4

    .line 302
    const/4 v1, 0x0

    .line 303
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v2

    .line 307
    check-cast v2, Llk;

    .line 308
    .line 309
    iget-object v2, v2, Llk;->a:Landroid/view/View;

    .line 310
    .line 311
    sget v4, Lwt;->a:I

    .line 312
    .line 313
    invoke-virtual {v2, v3, v12, v13}, Landroid/view/View;->postOnAnimationDelayed(Ljava/lang/Runnable;J)V

    .line 314
    .line 315
    .line 316
    goto :goto_7

    .line 317
    :cond_10
    :goto_6
    const/4 v1, 0x0

    .line 318
    :goto_7
    iget-object v0, v0, Lkm;->a:Landroid/support/v7/widget/RecyclerView;

    .line 319
    .line 320
    iput-boolean v1, v0, Landroid/support/v7/widget/RecyclerView;->O:Z

    .line 321
    .line 322
    return-void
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
