.class final Lkqc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# instance fields
.field final synthetic a:Lkqd;


# direct methods
.method public constructor <init>(Lkqd;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lkqc;->a:Lkqd;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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


# virtual methods
.method public final onGlobalLayout()V
    .locals 10

    .line 1
    iget-object v0, p0, Lkqc;->a:Lkqd;

    .line 2
    .line 3
    invoke-virtual {v0}, Lkqd;->a()Landroid/widget/Button;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0}, Lkqd;->b()Landroid/widget/Button;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v0, v0, Lkqd;->a:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 22
    .line 23
    iget-object v3, p0, Lkqc;->a:Lkqd;

    .line 24
    .line 25
    iget-object v3, v3, Lkqd;->a:Landroid/content/Context;

    .line 26
    .line 27
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    const v4, 0x7f050044

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    const/4 v4, 0x0

    .line 39
    if-eqz v3, :cond_1

    .line 40
    .line 41
    div-int/lit8 v0, v0, 0x2

    .line 42
    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    invoke-virtual {v1}, Landroid/widget/Button;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    check-cast v3, Landroid/widget/LinearLayout$LayoutParams;

    .line 50
    .line 51
    iget v5, v3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 52
    .line 53
    if-eqz v5, :cond_0

    .line 54
    .line 55
    iput v4, v3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 56
    .line 57
    invoke-virtual {v1, v3}, Landroid/widget/Button;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 58
    .line 59
    .line 60
    :cond_0
    iget-object v3, p0, Lkqc;->a:Lkqd;

    .line 61
    .line 62
    iget-object v3, v3, Lkqd;->f:Landroid/widget/LinearLayout;

    .line 63
    .line 64
    const v5, 0x800005

    .line 65
    .line 66
    .line 67
    invoke-virtual {v3, v5}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 68
    .line 69
    .line 70
    :cond_1
    iget-object v3, p0, Lkqc;->a:Lkqd;

    .line 71
    .line 72
    iget v5, v3, Lkqd;->j:I

    .line 73
    .line 74
    sub-int/2addr v0, v5

    .line 75
    iget v5, v3, Lkqd;->k:I

    .line 76
    .line 77
    sub-int/2addr v0, v5

    .line 78
    iget v3, v3, Lkqd;->m:I

    .line 79
    .line 80
    sub-int/2addr v0, v3

    .line 81
    div-int/lit8 v3, v0, 0x2

    .line 82
    .line 83
    const/4 v5, 0x1

    .line 84
    if-eqz v1, :cond_2

    .line 85
    .line 86
    invoke-virtual {v1}, Landroid/widget/Button;->getVisibility()I

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    if-nez v6, :cond_2

    .line 91
    .line 92
    move v6, v5

    .line 93
    goto :goto_0

    .line 94
    :cond_2
    move v6, v4

    .line 95
    :goto_0
    if-eqz v2, :cond_3

    .line 96
    .line 97
    invoke-virtual {v2}, Landroid/widget/Button;->getVisibility()I

    .line 98
    .line 99
    .line 100
    move-result v7

    .line 101
    if-nez v7, :cond_3

    .line 102
    .line 103
    move v7, v5

    .line 104
    goto :goto_1

    .line 105
    :cond_3
    move v7, v4

    .line 106
    :goto_1
    if-eqz v6, :cond_9

    .line 107
    .line 108
    if-eqz v7, :cond_9

    .line 109
    .line 110
    invoke-virtual {v1}, Landroid/widget/Button;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    check-cast v6, Landroid/widget/LinearLayout$LayoutParams;

    .line 115
    .line 116
    invoke-virtual {v2}, Landroid/widget/Button;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 117
    .line 118
    .line 119
    move-result-object v7

    .line 120
    check-cast v7, Landroid/widget/LinearLayout$LayoutParams;

    .line 121
    .line 122
    int-to-float v8, v3

    .line 123
    invoke-static {v1, v8}, Lkqd;->h(Landroid/widget/Button;F)Z

    .line 124
    .line 125
    .line 126
    move-result v9

    .line 127
    invoke-static {v2, v8}, Lkqd;->h(Landroid/widget/Button;F)Z

    .line 128
    .line 129
    .line 130
    move-result v8

    .line 131
    if-nez v9, :cond_6

    .line 132
    .line 133
    if-eqz v8, :cond_4

    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_4
    if-eqz v6, :cond_5

    .line 137
    .line 138
    iput v3, v6, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 139
    .line 140
    iget-object v0, p0, Lkqc;->a:Lkqd;

    .line 141
    .line 142
    iget v0, v0, Lkqd;->m:I

    .line 143
    .line 144
    div-int/lit8 v0, v0, 0x2

    .line 145
    .line 146
    invoke-virtual {v6, v0}, Landroid/widget/LinearLayout$LayoutParams;->setMarginStart(I)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v1, v6}, Landroid/widget/Button;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 150
    .line 151
    .line 152
    :cond_5
    if-eqz v7, :cond_14

    .line 153
    .line 154
    iput v3, v7, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 155
    .line 156
    iget-object v0, p0, Lkqc;->a:Lkqd;

    .line 157
    .line 158
    iget v0, v0, Lkqd;->m:I

    .line 159
    .line 160
    div-int/lit8 v0, v0, 0x2

    .line 161
    .line 162
    invoke-virtual {v7, v0}, Landroid/widget/LinearLayout$LayoutParams;->setMarginEnd(I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v2, v7}, Landroid/widget/Button;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 166
    .line 167
    .line 168
    goto/16 :goto_a

    .line 169
    .line 170
    :cond_6
    :goto_2
    iget-object v3, p0, Lkqc;->a:Lkqd;

    .line 171
    .line 172
    iget-object v3, v3, Lkqd;->f:Landroid/widget/LinearLayout;

    .line 173
    .line 174
    instance-of v8, v3, Lcom/google/android/setupcompat/view/ButtonBarLayout;

    .line 175
    .line 176
    if-eqz v8, :cond_8

    .line 177
    .line 178
    check-cast v3, Lcom/google/android/setupcompat/view/ButtonBarLayout;

    .line 179
    .line 180
    invoke-virtual {v3}, Lcom/google/android/setupcompat/view/ButtonBarLayout;->getContext()Landroid/content/Context;

    .line 181
    .line 182
    .line 183
    move-result-object v8

    .line 184
    invoke-static {v8}, Lkpz;->q(Landroid/content/Context;)Z

    .line 185
    .line 186
    .line 187
    move-result v8

    .line 188
    if-eqz v8, :cond_7

    .line 189
    .line 190
    iput-boolean v5, v3, Lcom/google/android/setupcompat/view/ButtonBarLayout;->a:Z

    .line 191
    .line 192
    goto :goto_3

    .line 193
    :cond_7
    iput-boolean v4, v3, Lcom/google/android/setupcompat/view/ButtonBarLayout;->a:Z

    .line 194
    .line 195
    :cond_8
    :goto_3
    iget-object v3, p0, Lkqc;->a:Lkqd;

    .line 196
    .line 197
    iget v3, v3, Lkqd;->m:I

    .line 198
    .line 199
    div-int/lit8 v3, v3, 0x2

    .line 200
    .line 201
    iput v0, v6, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 202
    .line 203
    iput v3, v6, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 204
    .line 205
    invoke-virtual {v1, v6}, Landroid/widget/Button;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 206
    .line 207
    .line 208
    iput v0, v7, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 209
    .line 210
    iput v3, v7, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 211
    .line 212
    invoke-virtual {v2, v7}, Landroid/widget/Button;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 213
    .line 214
    .line 215
    goto/16 :goto_a

    .line 216
    .line 217
    :cond_9
    const/4 v3, 0x0

    .line 218
    if-eqz v1, :cond_b

    .line 219
    .line 220
    if-nez v2, :cond_a

    .line 221
    .line 222
    move-object v6, v1

    .line 223
    move v7, v5

    .line 224
    goto :goto_5

    .line 225
    :cond_a
    move-object v6, v1

    .line 226
    goto :goto_4

    .line 227
    :cond_b
    move-object v6, v3

    .line 228
    :goto_4
    move v7, v4

    .line 229
    :goto_5
    if-eqz v6, :cond_c

    .line 230
    .line 231
    if-eqz v2, :cond_c

    .line 232
    .line 233
    invoke-virtual {v2}, Landroid/widget/Button;->getVisibility()I

    .line 234
    .line 235
    .line 236
    move-result v6

    .line 237
    if-eqz v6, :cond_c

    .line 238
    .line 239
    move v6, v5

    .line 240
    goto :goto_6

    .line 241
    :cond_c
    move v6, v4

    .line 242
    :goto_6
    if-nez v7, :cond_13

    .line 243
    .line 244
    if-eqz v6, :cond_d

    .line 245
    .line 246
    goto :goto_9

    .line 247
    :cond_d
    if-eqz v2, :cond_f

    .line 248
    .line 249
    if-nez v1, :cond_e

    .line 250
    .line 251
    move-object v3, v2

    .line 252
    move v6, v5

    .line 253
    goto :goto_7

    .line 254
    :cond_e
    move-object v3, v2

    .line 255
    :cond_f
    move v6, v4

    .line 256
    :goto_7
    if-eqz v3, :cond_10

    .line 257
    .line 258
    if-eqz v1, :cond_10

    .line 259
    .line 260
    invoke-virtual {v1}, Landroid/widget/Button;->getVisibility()I

    .line 261
    .line 262
    .line 263
    move-result v1

    .line 264
    if-eqz v1, :cond_10

    .line 265
    .line 266
    move v4, v5

    .line 267
    :cond_10
    if-nez v6, :cond_12

    .line 268
    .line 269
    if-eqz v4, :cond_11

    .line 270
    .line 271
    goto :goto_8

    .line 272
    :cond_11
    sget-object v0, Lkqd;->o:Lbdy;

    .line 273
    .line 274
    const-string v1, "There are no button visible in the footer bar."

    .line 275
    .line 276
    invoke-virtual {v0, v1}, Lbdy;->q(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    goto :goto_a

    .line 280
    :cond_12
    :goto_8
    invoke-virtual {v2}, Landroid/widget/Button;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    check-cast v1, Landroid/widget/LinearLayout$LayoutParams;

    .line 285
    .line 286
    if-eqz v1, :cond_14

    .line 287
    .line 288
    iput v0, v1, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 289
    .line 290
    invoke-virtual {v2, v1}, Landroid/widget/Button;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 291
    .line 292
    .line 293
    goto :goto_a

    .line 294
    :cond_13
    :goto_9
    invoke-virtual {v1}, Landroid/widget/Button;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 295
    .line 296
    .line 297
    move-result-object v2

    .line 298
    check-cast v2, Landroid/widget/LinearLayout$LayoutParams;

    .line 299
    .line 300
    if-eqz v2, :cond_14

    .line 301
    .line 302
    iput v0, v2, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 303
    .line 304
    invoke-virtual {v1, v2}, Landroid/widget/Button;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 305
    .line 306
    .line 307
    :cond_14
    :goto_a
    iget-object v0, p0, Lkqc;->a:Lkqd;

    .line 308
    .line 309
    iget-object v0, v0, Lkqd;->f:Landroid/widget/LinearLayout;

    .line 310
    .line 311
    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 316
    .line 317
    .line 318
    return-void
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
