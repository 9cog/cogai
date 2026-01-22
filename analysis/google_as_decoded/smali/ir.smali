.class final Lir;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Ljava/util/ArrayList;

.field final synthetic b:Lkt;

.field private final synthetic c:I


# direct methods
.method public constructor <init>(Lkt;Ljava/util/ArrayList;I)V
    .locals 0

    .line 1
    iput p3, p0, Lir;->c:I

    .line 2
    .line 3
    iput-object p1, p0, Lir;->b:Lkt;

    .line 4
    .line 5
    iput-object p2, p0, Lir;->a:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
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
.end method


# virtual methods
.method public final run()V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lir;->c:I

    .line 4
    .line 5
    const/high16 v2, 0x3f800000    # 1.0f

    .line 6
    .line 7
    const-wide/16 v3, 0xfa

    .line 8
    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v6, 0x0

    .line 11
    if-eqz v1, :cond_5

    .line 12
    .line 13
    const/4 v7, 0x1

    .line 14
    if-eq v1, v7, :cond_1

    .line 15
    .line 16
    iget-object v1, v0, Lir;->a:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    :goto_0
    if-ge v5, v3, :cond_0

    .line 23
    .line 24
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Llk;

    .line 29
    .line 30
    iget-object v6, v0, Lir;->b:Lkt;

    .line 31
    .line 32
    iget-object v7, v4, Llk;->a:Landroid/view/View;

    .line 33
    .line 34
    invoke-virtual {v7}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 35
    .line 36
    .line 37
    move-result-object v8

    .line 38
    iget-object v9, v6, Lkt;->i:Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-virtual {v9, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    invoke-virtual {v8, v2}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 44
    .line 45
    .line 46
    move-result-object v9

    .line 47
    const-wide/16 v10, 0x78

    .line 48
    .line 49
    invoke-virtual {v9, v10, v11}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 50
    .line 51
    .line 52
    move-result-object v9

    .line 53
    new-instance v10, Lit;

    .line 54
    .line 55
    invoke-direct {v10, v6, v4, v7, v8}, Lit;-><init>(Lkt;Llk;Landroid/view/View;Landroid/view/ViewPropertyAnimator;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v9, v10}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-virtual {v4}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 63
    .line 64
    .line 65
    add-int/lit8 v5, v5, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    iget-object v1, v0, Lir;->a:Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 71
    .line 72
    .line 73
    iget-object v1, v0, Lir;->b:Lkt;

    .line 74
    .line 75
    iget-object v0, v0, Lir;->a:Ljava/util/ArrayList;

    .line 76
    .line 77
    iget-object v1, v1, Lkt;->f:Ljava/util/ArrayList;

    .line 78
    .line 79
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :cond_1
    iget-object v1, v0, Lir;->a:Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    :goto_1
    if-ge v5, v2, :cond_4

    .line 90
    .line 91
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    check-cast v7, Liy;

    .line 96
    .line 97
    iget-object v9, v0, Lir;->b:Lkt;

    .line 98
    .line 99
    iget-object v10, v7, Liy;->a:Llk;

    .line 100
    .line 101
    iget v8, v7, Liy;->b:I

    .line 102
    .line 103
    iget v11, v7, Liy;->c:I

    .line 104
    .line 105
    iget v12, v7, Liy;->d:I

    .line 106
    .line 107
    iget v7, v7, Liy;->e:I

    .line 108
    .line 109
    iget-object v13, v10, Llk;->a:Landroid/view/View;

    .line 110
    .line 111
    sub-int/2addr v12, v8

    .line 112
    sub-int/2addr v7, v11

    .line 113
    if-eqz v12, :cond_2

    .line 114
    .line 115
    invoke-virtual {v13}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 116
    .line 117
    .line 118
    move-result-object v8

    .line 119
    invoke-virtual {v8, v6}, Landroid/view/ViewPropertyAnimator;->translationX(F)Landroid/view/ViewPropertyAnimator;

    .line 120
    .line 121
    .line 122
    :cond_2
    if-eqz v7, :cond_3

    .line 123
    .line 124
    invoke-virtual {v13}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 125
    .line 126
    .line 127
    move-result-object v8

    .line 128
    invoke-virtual {v8, v6}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    .line 129
    .line 130
    .line 131
    :cond_3
    invoke-virtual {v13}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 132
    .line 133
    .line 134
    move-result-object v14

    .line 135
    iget-object v8, v9, Lkt;->j:Ljava/util/ArrayList;

    .line 136
    .line 137
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    invoke-virtual {v14, v3, v4}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 141
    .line 142
    .line 143
    move-result-object v15

    .line 144
    new-instance v11, Liu;

    .line 145
    .line 146
    move-object v8, v11

    .line 147
    move-object v6, v11

    .line 148
    move v11, v12

    .line 149
    move-object v12, v13

    .line 150
    move v13, v7

    .line 151
    invoke-direct/range {v8 .. v14}, Liu;-><init>(Lkt;Llk;ILandroid/view/View;ILandroid/view/ViewPropertyAnimator;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v15, v6}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    .line 155
    .line 156
    .line 157
    move-result-object v6

    .line 158
    invoke-virtual {v6}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 159
    .line 160
    .line 161
    add-int/lit8 v5, v5, 0x1

    .line 162
    .line 163
    const/4 v6, 0x0

    .line 164
    goto :goto_1

    .line 165
    :cond_4
    iget-object v1, v0, Lir;->a:Ljava/util/ArrayList;

    .line 166
    .line 167
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 168
    .line 169
    .line 170
    iget-object v1, v0, Lir;->b:Lkt;

    .line 171
    .line 172
    iget-object v0, v0, Lir;->a:Ljava/util/ArrayList;

    .line 173
    .line 174
    iget-object v1, v1, Lkt;->g:Ljava/util/ArrayList;

    .line 175
    .line 176
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    return-void

    .line 180
    :cond_5
    iget-object v1, v0, Lir;->a:Ljava/util/ArrayList;

    .line 181
    .line 182
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 183
    .line 184
    .line 185
    move-result v6

    .line 186
    :goto_2
    if-ge v5, v6, :cond_a

    .line 187
    .line 188
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v7

    .line 192
    check-cast v7, Lix;

    .line 193
    .line 194
    iget-object v8, v0, Lir;->b:Lkt;

    .line 195
    .line 196
    iget-object v9, v7, Lix;->a:Llk;

    .line 197
    .line 198
    const/4 v10, 0x0

    .line 199
    if-nez v9, :cond_6

    .line 200
    .line 201
    move-object v9, v10

    .line 202
    goto :goto_3

    .line 203
    :cond_6
    iget-object v9, v9, Llk;->a:Landroid/view/View;

    .line 204
    .line 205
    :goto_3
    iget-object v11, v7, Lix;->b:Llk;

    .line 206
    .line 207
    if-eqz v11, :cond_7

    .line 208
    .line 209
    iget-object v10, v11, Llk;->a:Landroid/view/View;

    .line 210
    .line 211
    :cond_7
    if-eqz v9, :cond_8

    .line 212
    .line 213
    invoke-virtual {v9}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 214
    .line 215
    .line 216
    move-result-object v11

    .line 217
    invoke-virtual {v11, v3, v4}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 218
    .line 219
    .line 220
    move-result-object v11

    .line 221
    iget-object v12, v8, Lkt;->l:Ljava/util/ArrayList;

    .line 222
    .line 223
    iget-object v13, v7, Lix;->a:Llk;

    .line 224
    .line 225
    invoke-virtual {v12, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    iget v12, v7, Lix;->e:I

    .line 229
    .line 230
    iget v13, v7, Lix;->c:I

    .line 231
    .line 232
    sub-int/2addr v12, v13

    .line 233
    int-to-float v12, v12

    .line 234
    invoke-virtual {v11, v12}, Landroid/view/ViewPropertyAnimator;->translationX(F)Landroid/view/ViewPropertyAnimator;

    .line 235
    .line 236
    .line 237
    iget v12, v7, Lix;->f:I

    .line 238
    .line 239
    iget v13, v7, Lix;->d:I

    .line 240
    .line 241
    sub-int/2addr v12, v13

    .line 242
    int-to-float v12, v12

    .line 243
    invoke-virtual {v11, v12}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    .line 244
    .line 245
    .line 246
    const/4 v12, 0x0

    .line 247
    invoke-virtual {v11, v12}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 248
    .line 249
    .line 250
    move-result-object v13

    .line 251
    new-instance v12, Liv;

    .line 252
    .line 253
    invoke-direct {v12, v8, v7, v11, v9}, Liv;-><init>(Lkt;Lix;Landroid/view/ViewPropertyAnimator;Landroid/view/View;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v13, v12}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    .line 257
    .line 258
    .line 259
    move-result-object v9

    .line 260
    invoke-virtual {v9}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 261
    .line 262
    .line 263
    :cond_8
    if-eqz v10, :cond_9

    .line 264
    .line 265
    invoke-virtual {v10}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 266
    .line 267
    .line 268
    move-result-object v9

    .line 269
    iget-object v11, v8, Lkt;->l:Ljava/util/ArrayList;

    .line 270
    .line 271
    iget-object v12, v7, Lix;->b:Llk;

    .line 272
    .line 273
    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    const/4 v11, 0x0

    .line 277
    invoke-virtual {v9, v11}, Landroid/view/ViewPropertyAnimator;->translationX(F)Landroid/view/ViewPropertyAnimator;

    .line 278
    .line 279
    .line 280
    move-result-object v12

    .line 281
    invoke-virtual {v12, v11}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    .line 282
    .line 283
    .line 284
    move-result-object v12

    .line 285
    invoke-virtual {v12, v3, v4}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 286
    .line 287
    .line 288
    move-result-object v12

    .line 289
    invoke-virtual {v12, v2}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 290
    .line 291
    .line 292
    move-result-object v12

    .line 293
    new-instance v13, Liw;

    .line 294
    .line 295
    invoke-direct {v13, v8, v7, v9, v10}, Liw;-><init>(Lkt;Lix;Landroid/view/ViewPropertyAnimator;Landroid/view/View;)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {v12, v13}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    .line 299
    .line 300
    .line 301
    move-result-object v7

    .line 302
    invoke-virtual {v7}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 303
    .line 304
    .line 305
    goto :goto_4

    .line 306
    :cond_9
    const/4 v11, 0x0

    .line 307
    :goto_4
    add-int/lit8 v5, v5, 0x1

    .line 308
    .line 309
    goto :goto_2

    .line 310
    :cond_a
    iget-object v1, v0, Lir;->a:Ljava/util/ArrayList;

    .line 311
    .line 312
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 313
    .line 314
    .line 315
    iget-object v1, v0, Lir;->b:Lkt;

    .line 316
    .line 317
    iget-object v0, v0, Lir;->a:Ljava/util/ArrayList;

    .line 318
    .line 319
    iget-object v1, v1, Lkt;->h:Ljava/util/ArrayList;

    .line 320
    .line 321
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    return-void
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
