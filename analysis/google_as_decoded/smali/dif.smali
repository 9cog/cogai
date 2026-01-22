.class public final synthetic Ldif;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Ldif;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ldif;->a:Ljava/lang/Object;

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
    .locals 11

    .line 1
    iget v0, p0, Ldif;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eq v0, v1, :cond_4

    .line 8
    .line 9
    const/4 v3, 0x2

    .line 10
    if-eq v0, v3, :cond_3

    .line 11
    .line 12
    sget-object v0, Ldit;->a:Llph;

    .line 13
    .line 14
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Llpe;

    .line 19
    .line 20
    const-string v4, "showTooltip"

    .line 21
    .line 22
    const/16 v5, 0x545

    .line 23
    .line 24
    const-string v6, "com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner$TooltipControl"

    .line 25
    .line 26
    const-string v7, "AbstractCaptionOverlayLifecycleOwner.java"

    .line 27
    .line 28
    invoke-interface {v0, v6, v4, v5, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Llpe;

    .line 33
    .line 34
    iget-object p0, p0, Ldif;->a:Ljava/lang/Object;

    .line 35
    .line 36
    move-object v4, p0

    .line 37
    check-cast v4, Ldis;

    .line 38
    .line 39
    const-string v5, "showTooltip(), %s"

    .line 40
    .line 41
    iget-object v8, v4, Ldis;->d:Ldir;

    .line 42
    .line 43
    invoke-interface {v0, v5, v8}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    sget-object v0, Ldit;->a:Llph;

    .line 47
    .line 48
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Llpe;

    .line 53
    .line 54
    const-string v5, "initializeTooltip"

    .line 55
    .line 56
    const/16 v8, 0x54f

    .line 57
    .line 58
    invoke-interface {v0, v6, v5, v8, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Llpe;

    .line 63
    .line 64
    const-string v5, "initializeTooltip(), %s"

    .line 65
    .line 66
    iget-object v8, v4, Ldis;->d:Ldir;

    .line 67
    .line 68
    invoke-interface {v0, v5, v8}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iget-object v0, v4, Ldis;->b:Landroid/content/Context;

    .line 72
    .line 73
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    const v5, 0x7f0d017b

    .line 78
    .line 79
    .line 80
    const/4 v8, 0x0

    .line 81
    invoke-virtual {v0, v5, v8}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    const v5, 0x7f0a0384

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    check-cast v5, Landroid/widget/TextView;

    .line 93
    .line 94
    iput-object v5, v4, Ldis;->g:Landroid/widget/TextView;

    .line 95
    .line 96
    iget v5, v4, Ldis;->e:I

    .line 97
    .line 98
    iget-object v8, v4, Ldis;->g:Landroid/widget/TextView;

    .line 99
    .line 100
    invoke-virtual {v8, v5}, Landroid/widget/TextView;->setText(I)V

    .line 101
    .line 102
    .line 103
    iget-object v5, v4, Ldis;->h:Lj$/util/Optional;

    .line 104
    .line 105
    new-instance v8, Lftc;

    .line 106
    .line 107
    invoke-virtual {v5}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    check-cast v5, Landroid/view/View;

    .line 112
    .line 113
    iget-object v9, v4, Ldis;->b:Landroid/content/Context;

    .line 114
    .line 115
    const v10, 0x7f060aad

    .line 116
    .line 117
    .line 118
    invoke-virtual {v9, v10}, Landroid/content/Context;->getColor(I)I

    .line 119
    .line 120
    .line 121
    move-result v9

    .line 122
    iget v10, v4, Ldis;->f:I

    .line 123
    .line 124
    invoke-direct {v8, v0, v10, v5, v9}, Lftc;-><init>(Landroid/view/View;ILandroid/view/View;I)V

    .line 125
    .line 126
    .line 127
    iput-object v8, v4, Ldis;->j:Lftc;

    .line 128
    .line 129
    iget-object v0, v4, Ldis;->j:Lftc;

    .line 130
    .line 131
    new-instance v5, Ldip;

    .line 132
    .line 133
    invoke-direct {v5, p0, v2}, Ldip;-><init>(Ljava/lang/Object;I)V

    .line 134
    .line 135
    .line 136
    iget-object v0, v0, Lftc;->a:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast v0, Leqi;

    .line 139
    .line 140
    invoke-virtual {v0, v5}, Leqi;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 141
    .line 142
    .line 143
    iget-object v0, v4, Ldis;->j:Lftc;

    .line 144
    .line 145
    new-instance v5, Ldiq;

    .line 146
    .line 147
    invoke-direct {v5, v4}, Ldiq;-><init>(Ldis;)V

    .line 148
    .line 149
    .line 150
    iget-object v0, v0, Lftc;->a:Ljava/lang/Object;

    .line 151
    .line 152
    check-cast v0, Leqi;

    .line 153
    .line 154
    iget-object v0, v0, Leqi;->d:Landroid/widget/PopupWindow;

    .line 155
    .line 156
    if-eqz v0, :cond_0

    .line 157
    .line 158
    invoke-virtual {v0, v5}, Landroid/widget/PopupWindow;->setOnDismissListener(Landroid/widget/PopupWindow$OnDismissListener;)V

    .line 159
    .line 160
    .line 161
    :cond_0
    iget-object v0, v4, Ldis;->j:Lftc;

    .line 162
    .line 163
    iget-object v0, v0, Lftc;->a:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast v0, Leqi;

    .line 166
    .line 167
    iput-boolean v1, v0, Leqi;->e:Z

    .line 168
    .line 169
    invoke-virtual {v4}, Ldis;->f()Z

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    if-eqz v0, :cond_2

    .line 174
    .line 175
    invoke-virtual {v4}, Ldis;->e()Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-nez v0, :cond_2

    .line 180
    .line 181
    sget-object v0, Ldit;->a:Llph;

    .line 182
    .line 183
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    check-cast v0, Llpe;

    .line 188
    .line 189
    const-string v1, "showTooltipInternal"

    .line 190
    .line 191
    const/16 v5, 0x561

    .line 192
    .line 193
    invoke-interface {v0, v6, v1, v5, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    check-cast v0, Llpe;

    .line 198
    .line 199
    iget-object v1, v4, Ldis;->d:Ldir;

    .line 200
    .line 201
    const-string v5, "showTooltipInternal(), %s"

    .line 202
    .line 203
    invoke-interface {v0, v5, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    iget-object v0, v4, Ldis;->j:Lftc;

    .line 207
    .line 208
    if-eqz v0, :cond_1

    .line 209
    .line 210
    :try_start_0
    iget-object v0, v0, Lftc;->a:Ljava/lang/Object;

    .line 211
    .line 212
    move-object v1, v0

    .line 213
    check-cast v1, Leqi;

    .line 214
    .line 215
    iget-object v1, v1, Leqi;->d:Landroid/widget/PopupWindow;

    .line 216
    .line 217
    invoke-virtual {v1, v2}, Landroid/widget/PopupWindow;->setClippingEnabled(Z)V

    .line 218
    .line 219
    .line 220
    move-object v1, v0

    .line 221
    check-cast v1, Leqi;

    .line 222
    .line 223
    iget-object v1, v1, Leqi;->d:Landroid/widget/PopupWindow;

    .line 224
    .line 225
    const/high16 v5, 0x1030000

    .line 226
    .line 227
    invoke-virtual {v1, v5}, Landroid/widget/PopupWindow;->setAnimationStyle(I)V

    .line 228
    .line 229
    .line 230
    move-object v1, v0

    .line 231
    check-cast v1, Leqi;

    .line 232
    .line 233
    iget-object v1, v1, Leqi;->d:Landroid/widget/PopupWindow;

    .line 234
    .line 235
    new-instance v5, Landroid/graphics/drawable/BitmapDrawable;

    .line 236
    .line 237
    move-object v6, v0

    .line 238
    check-cast v6, Leqi;

    .line 239
    .line 240
    iget-object v6, v6, Leqi;->h:Landroid/view/View;

    .line 241
    .line 242
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 243
    .line 244
    .line 245
    move-result-object v6

    .line 246
    const-string v7, ""

    .line 247
    .line 248
    invoke-direct {v5, v6, v7}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v1, v5}, Landroid/widget/PopupWindow;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 252
    .line 253
    .line 254
    move-object v1, v0

    .line 255
    check-cast v1, Leqi;

    .line 256
    .line 257
    iget-object v1, v1, Leqi;->d:Landroid/widget/PopupWindow;

    .line 258
    .line 259
    move-object v5, v0

    .line 260
    check-cast v5, Leqi;

    .line 261
    .line 262
    iget-boolean v5, v5, Leqi;->e:Z

    .line 263
    .line 264
    invoke-virtual {v1, v5}, Landroid/widget/PopupWindow;->setOutsideTouchable(Z)V

    .line 265
    .line 266
    .line 267
    move-object v1, v0

    .line 268
    check-cast v1, Leqi;

    .line 269
    .line 270
    iget-object v1, v1, Leqi;->d:Landroid/widget/PopupWindow;

    .line 271
    .line 272
    move-object v5, v0

    .line 273
    check-cast v5, Leqi;

    .line 274
    .line 275
    iget-object v5, v5, Leqi;->h:Landroid/view/View;

    .line 276
    .line 277
    move-object v6, v0

    .line 278
    check-cast v6, Leqi;

    .line 279
    .line 280
    iget-object v6, v6, Leqi;->i:Landroid/graphics/Rect;

    .line 281
    .line 282
    iget v6, v6, Landroid/graphics/Rect;->left:I

    .line 283
    .line 284
    check-cast v0, Leqi;

    .line 285
    .line 286
    iget-object v0, v0, Leqi;->i:Landroid/graphics/Rect;

    .line 287
    .line 288
    iget v0, v0, Landroid/graphics/Rect;->top:I

    .line 289
    .line 290
    invoke-virtual {v1, v5, v2, v6, v0}, Landroid/widget/PopupWindow;->showAtLocation(Landroid/view/View;III)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 291
    .line 292
    .line 293
    :catchall_0
    iget-object v0, v4, Ldis;->j:Lftc;

    .line 294
    .line 295
    iget-object v0, v0, Lftc;->a:Ljava/lang/Object;

    .line 296
    .line 297
    check-cast v0, Leqi;

    .line 298
    .line 299
    iget-object v0, v0, Leqi;->h:Landroid/view/View;

    .line 300
    .line 301
    new-instance v1, Ldif;

    .line 302
    .line 303
    invoke-direct {v1, p0, v3}, Ldif;-><init>(Ljava/lang/Object;I)V

    .line 304
    .line 305
    .line 306
    sget-object p0, Ldit;->b:Lj$/time/Duration;

    .line 307
    .line 308
    invoke-virtual {p0}, Lj$/time/Duration;->toMillis()J

    .line 309
    .line 310
    .line 311
    move-result-wide v2

    .line 312
    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 313
    .line 314
    .line 315
    :cond_1
    iget-object p0, v4, Ldis;->c:Ldki;

    .line 316
    .line 317
    sget-object v0, Ldit;->b:Lj$/time/Duration;

    .line 318
    .line 319
    invoke-virtual {v0}, Lj$/time/Duration;->toMillis()J

    .line 320
    .line 321
    .line 322
    move-result-wide v0

    .line 323
    invoke-interface {p0, v0, v1}, Ldki;->g(J)V

    .line 324
    .line 325
    .line 326
    :cond_2
    return-void

    .line 327
    :cond_3
    iget-object p0, p0, Ldif;->a:Ljava/lang/Object;

    .line 328
    .line 329
    check-cast p0, Ldis;

    .line 330
    .line 331
    invoke-virtual {p0, v2}, Ldis;->d(Z)V

    .line 332
    .line 333
    .line 334
    return-void

    .line 335
    :cond_4
    iget-object p0, p0, Ldif;->a:Ljava/lang/Object;

    .line 336
    .line 337
    check-cast p0, Ldit;

    .line 338
    .line 339
    iget-object v0, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 340
    .line 341
    const/4 v1, 0x4

    .line 342
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setVisibility(I)V

    .line 343
    .line 344
    .line 345
    iget-object v0, p0, Ldit;->m:Ldmg;

    .line 346
    .line 347
    iget-object v1, p0, Ldit;->n:Landroid/view/ViewGroup;

    .line 348
    .line 349
    invoke-virtual {v0, v1}, Ldmg;->a(Landroid/view/View;)V

    .line 350
    .line 351
    .line 352
    iput v2, p0, Ldit;->u:I

    .line 353
    .line 354
    return-void

    .line 355
    :cond_5
    sget-object v0, Ldit;->a:Llph;

    .line 356
    .line 357
    iget-object p0, p0, Ldif;->a:Ljava/lang/Object;

    .line 358
    .line 359
    check-cast p0, Landroid/widget/ImageButton;

    .line 360
    .line 361
    const/16 v0, 0x8

    .line 362
    .line 363
    invoke-virtual {p0, v0}, Landroid/widget/ImageButton;->setVisibility(I)V

    .line 364
    .line 365
    .line 366
    return-void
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
