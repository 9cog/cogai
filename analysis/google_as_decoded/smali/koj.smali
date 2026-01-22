.class final Lkoj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lkon;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Lkon;I)V
    .locals 0

    .line 1
    iput p2, p0, Lkoj;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Lkoj;->a:Lkon;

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
    .locals 6

    .line 1
    iget v0, p0, Lkoj;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_8

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x2

    .line 7
    if-eq v0, v1, :cond_3

    .line 8
    .line 9
    iget-object v0, p0, Lkoj;->a:Lkon;

    .line 10
    .line 11
    iget-object v0, v0, Lkon;->j:Lkom;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {v0}, Lkom;->getParent()Landroid/view/ViewParent;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v3, 0x0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object v0, p0, Lkoj;->a:Lkon;

    .line 24
    .line 25
    iget-object v0, v0, Lkon;->j:Lkom;

    .line 26
    .line 27
    invoke-virtual {v0, v3}, Lkom;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object p0, p0, Lkoj;->a:Lkon;

    .line 31
    .line 32
    iget-object v0, p0, Lkon;->j:Lkom;

    .line 33
    .line 34
    iget v0, v0, Lkom;->c:I

    .line 35
    .line 36
    if-ne v0, v1, :cond_2

    .line 37
    .line 38
    new-array v0, v2, [F

    .line 39
    .line 40
    fill-array-data v0, :array_0

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Lkon;->c([F)Landroid/animation/ValueAnimator;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    new-array v4, v2, [F

    .line 48
    .line 49
    fill-array-data v4, :array_1

    .line 50
    .line 51
    .line 52
    invoke-static {v4}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    iget-object v5, p0, Lkon;->g:Landroid/animation/TimeInterpolator;

    .line 57
    .line 58
    invoke-virtual {v4, v5}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 59
    .line 60
    .line 61
    new-instance v5, Lkod;

    .line 62
    .line 63
    invoke-direct {v5, p0, v3}, Lkod;-><init>(Lkon;I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v4, v5}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 67
    .line 68
    .line 69
    new-instance v5, Landroid/animation/AnimatorSet;

    .line 70
    .line 71
    invoke-direct {v5}, Landroid/animation/AnimatorSet;-><init>()V

    .line 72
    .line 73
    .line 74
    new-array v2, v2, [Landroid/animation/Animator;

    .line 75
    .line 76
    aput-object v0, v2, v3

    .line 77
    .line 78
    aput-object v4, v2, v1

    .line 79
    .line 80
    invoke-virtual {v5, v2}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 81
    .line 82
    .line 83
    iget v0, p0, Lkon;->c:I

    .line 84
    .line 85
    int-to-long v0, v0

    .line 86
    invoke-virtual {v5, v0, v1}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 87
    .line 88
    .line 89
    new-instance v0, Lkok;

    .line 90
    .line 91
    invoke-direct {v0, p0}, Lkok;-><init>(Lkon;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v5, v0}, Landroid/animation/AnimatorSet;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v5}, Landroid/animation/AnimatorSet;->start()V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :cond_2
    invoke-virtual {p0}, Lkon;->b()I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    iget-object v1, p0, Lkon;->j:Lkom;

    .line 106
    .line 107
    int-to-float v4, v0

    .line 108
    invoke-virtual {v1, v4}, Lkom;->setTranslationY(F)V

    .line 109
    .line 110
    .line 111
    new-instance v1, Landroid/animation/ValueAnimator;

    .line 112
    .line 113
    invoke-direct {v1}, Landroid/animation/ValueAnimator;-><init>()V

    .line 114
    .line 115
    .line 116
    filled-new-array {v0, v3}, [I

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {v1, v0}, Landroid/animation/ValueAnimator;->setIntValues([I)V

    .line 121
    .line 122
    .line 123
    iget-object v0, p0, Lkon;->f:Landroid/animation/TimeInterpolator;

    .line 124
    .line 125
    invoke-virtual {v1, v0}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 126
    .line 127
    .line 128
    iget v0, p0, Lkon;->e:I

    .line 129
    .line 130
    int-to-long v3, v0

    .line 131
    invoke-virtual {v1, v3, v4}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 132
    .line 133
    .line 134
    new-instance v0, Lkoe;

    .line 135
    .line 136
    invoke-direct {v0, p0}, Lkoe;-><init>(Lkon;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v1, v0}, Landroid/animation/ValueAnimator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 140
    .line 141
    .line 142
    new-instance v0, Lkod;

    .line 143
    .line 144
    invoke-direct {v0, p0, v2}, Lkod;-><init>(Lkon;I)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v1, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->start()V

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :cond_3
    iget-object v0, p0, Lkoj;->a:Lkon;

    .line 155
    .line 156
    iget-object v3, v0, Lkon;->j:Lkom;

    .line 157
    .line 158
    if-eqz v3, :cond_7

    .line 159
    .line 160
    iget-object v0, v0, Lkon;->i:Landroid/content/Context;

    .line 161
    .line 162
    if-nez v0, :cond_4

    .line 163
    .line 164
    goto :goto_0

    .line 165
    :cond_4
    const-string v3, "window"

    .line 166
    .line 167
    invoke-virtual {v0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    check-cast v0, Landroid/view/WindowManager;

    .line 172
    .line 173
    invoke-interface {v0}, Landroid/view/WindowManager;->getCurrentWindowMetrics()Landroid/view/WindowMetrics;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    invoke-virtual {v0}, Landroid/view/WindowMetrics;->getBounds()Landroid/graphics/Rect;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    iget-object v3, p0, Lkoj;->a:Lkon;

    .line 186
    .line 187
    iget-object v4, v3, Lkon;->j:Lkom;

    .line 188
    .line 189
    new-array v2, v2, [I

    .line 190
    .line 191
    invoke-virtual {v4, v2}, Lkom;->getLocationInWindow([I)V

    .line 192
    .line 193
    .line 194
    aget v1, v2, v1

    .line 195
    .line 196
    iget-object v2, v3, Lkon;->j:Lkom;

    .line 197
    .line 198
    invoke-virtual {v2}, Lkom;->getHeight()I

    .line 199
    .line 200
    .line 201
    move-result v2

    .line 202
    add-int/2addr v1, v2

    .line 203
    sub-int/2addr v0, v1

    .line 204
    iget-object v1, p0, Lkoj;->a:Lkon;

    .line 205
    .line 206
    iget-object v1, v1, Lkon;->j:Lkom;

    .line 207
    .line 208
    invoke-virtual {v1}, Lkom;->getTranslationY()F

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    float-to-int v1, v1

    .line 213
    iget-object v2, p0, Lkoj;->a:Lkon;

    .line 214
    .line 215
    add-int/2addr v0, v1

    .line 216
    iget v1, v2, Lkon;->o:I

    .line 217
    .line 218
    if-lt v0, v1, :cond_5

    .line 219
    .line 220
    iput v1, v2, Lkon;->p:I

    .line 221
    .line 222
    return-void

    .line 223
    :cond_5
    iget-object v1, v2, Lkon;->j:Lkom;

    .line 224
    .line 225
    invoke-virtual {v1}, Lkom;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    instance-of v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 230
    .line 231
    if-nez v2, :cond_6

    .line 232
    .line 233
    sget-object p0, Lkon;->b:Ljava/lang/String;

    .line 234
    .line 235
    const-string v0, "Unable to apply gesture inset because layout params are not MarginLayoutParams"

    .line 236
    .line 237
    invoke-static {p0, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 238
    .line 239
    .line 240
    return-void

    .line 241
    :cond_6
    iget-object v2, p0, Lkoj;->a:Lkon;

    .line 242
    .line 243
    iget v3, v2, Lkon;->o:I

    .line 244
    .line 245
    iput v3, v2, Lkon;->p:I

    .line 246
    .line 247
    check-cast v1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 248
    .line 249
    iget v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 250
    .line 251
    iget-object v3, p0, Lkoj;->a:Lkon;

    .line 252
    .line 253
    iget v3, v3, Lkon;->o:I

    .line 254
    .line 255
    sub-int/2addr v3, v0

    .line 256
    add-int/2addr v2, v3

    .line 257
    iput v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 258
    .line 259
    iget-object p0, p0, Lkoj;->a:Lkon;

    .line 260
    .line 261
    iget-object p0, p0, Lkon;->j:Lkom;

    .line 262
    .line 263
    invoke-virtual {p0}, Lkom;->requestLayout()V

    .line 264
    .line 265
    .line 266
    :cond_7
    :goto_0
    return-void

    .line 267
    :cond_8
    iget-object p0, p0, Lkoj;->a:Lkon;

    .line 268
    .line 269
    invoke-virtual {p0}, Lkon;->j()V

    .line 270
    .line 271
    .line 272
    return-void

    .line 273
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    :array_1
    .array-data 4
        0x3f4ccccd    # 0.8f
        0x3f800000    # 1.0f
    .end array-data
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
