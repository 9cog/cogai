.class public Lbin;
.super Lah;
.source "PG"


# instance fields
.field private p:Lbio;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lah;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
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


# virtual methods
.method public final e()Lbio;
    .locals 3

    .line 1
    iget-object v0, p0, Lbin;->p:Lbio;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lbio;

    .line 6
    .line 7
    new-instance v1, Lpac;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v1, p0, v2}, Lpac;-><init>(Ljava/lang/Object;[B)V

    .line 11
    .line 12
    .line 13
    invoke-direct {v0, v1}, Lbio;-><init>(Lpac;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lbin;->p:Lbio;

    .line 17
    .line 18
    :cond_0
    iget-object p0, p0, Lbin;->p:Lbio;

    .line 19
    .line 20
    return-object p0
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

.method public onBackPressed()V
    .locals 1

    .line 1
    invoke-super {p0}, Lah;->onBackPressed()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lah;->bj()Lbd;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lbd;->a()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lbin;->finishAfterTransition()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
    .line 18
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 10

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x23

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    sget v0, Lnl;->a:I

    .line 9
    .line 10
    sget-object v0, Lnz;->a:Lnz;

    .line 11
    .line 12
    new-instance v4, Loa;

    .line 13
    .line 14
    invoke-direct {v4, v2, v2, v0}, Loa;-><init>(IILoft;)V

    .line 15
    .line 16
    .line 17
    sget v1, Lnl;->a:I

    .line 18
    .line 19
    sget v3, Lnl;->b:I

    .line 20
    .line 21
    new-instance v5, Loa;

    .line 22
    .line 23
    invoke-direct {v5, v1, v3, v0}, Loa;-><init>(IILoft;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lni;->getWindow()Landroid/view/Window;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    const-string v0, "window.decorView"

    .line 35
    .line 36
    invoke-static {v7, v0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, v4, Loa;->c:Ljava/lang/Object;

    .line 40
    .line 41
    invoke-virtual {v7}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    const-string v3, "view.resources"

    .line 46
    .line 47
    invoke-static {v1, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v0, v1}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Ljava/lang/Boolean;

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 57
    .line 58
    .line 59
    move-result v8

    .line 60
    iget-object v0, v5, Loa;->c:Ljava/lang/Object;

    .line 61
    .line 62
    invoke-virtual {v7}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-static {v1, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-interface {v0, v1}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Ljava/lang/Boolean;

    .line 74
    .line 75
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 76
    .line 77
    .line 78
    move-result v9

    .line 79
    new-instance v0, Lnp;

    .line 80
    .line 81
    invoke-direct {v0}, Lnp;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Lni;->getWindow()Landroid/view/Window;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    const-string v1, "window"

    .line 89
    .line 90
    invoke-static {v6, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    move-object v3, v0

    .line 94
    invoke-virtual/range {v3 .. v9}, La;->ah(Loa;Loa;Landroid/view/Window;Landroid/view/View;ZZ)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Lni;->getWindow()Landroid/view/Window;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-static {v3, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v3}, La;->ag(Landroid/view/Window;)V

    .line 105
    .line 106
    .line 107
    const v0, 0x1020002

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0, v0}, Lni;->findViewById(I)Landroid/view/View;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    new-instance v1, Lbip;

    .line 115
    .line 116
    invoke-direct {v1, p0}, Lbip;-><init>(Lni;)V

    .line 117
    .line 118
    .line 119
    sget v3, Lwt;->a:I

    .line 120
    .line 121
    invoke-static {v0, v1}, Lwn;->i(Landroid/view/View;Lwd;)V

    .line 122
    .line 123
    .line 124
    :cond_0
    invoke-super {p0, p1}, Lah;->onCreate(Landroid/os/Bundle;)V

    .line 125
    .line 126
    .line 127
    invoke-static {p0}, Lbjd;->a(Landroid/content/Context;)Z

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    if-eqz p1, :cond_1

    .line 132
    .line 133
    const p1, 0x7f1405f4

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0, p1}, Lbin;->setTheme(I)V

    .line 137
    .line 138
    .line 139
    :cond_1
    invoke-virtual {p0}, Lbin;->e()Lbio;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-virtual {p0}, Lbin;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    iget-boolean v1, p1, Lbio;->e:Z

    .line 148
    .line 149
    invoke-static {p0}, Lbjd;->a(Landroid/content/Context;)Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    iput-boolean v1, p1, Lbio;->f:Z

    .line 154
    .line 155
    const/4 v3, 0x1

    .line 156
    if-eq v3, v1, :cond_2

    .line 157
    .line 158
    const v1, 0x7f0d0040

    .line 159
    .line 160
    .line 161
    goto :goto_0

    .line 162
    :cond_2
    const v1, 0x7f0d00c0

    .line 163
    .line 164
    .line 165
    :goto_0
    const/4 v4, 0x0

    .line 166
    invoke-virtual {v0, v1, v4, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    instance-of v1, v0, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 171
    .line 172
    if-eqz v1, :cond_3

    .line 173
    .line 174
    move-object v1, v0

    .line 175
    check-cast v1, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 176
    .line 177
    :cond_3
    const v1, 0x7f0a00d4

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    check-cast v1, Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 185
    .line 186
    iput-object v1, p1, Lbio;->a:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 187
    .line 188
    const v1, 0x7f0a0068

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    check-cast v1, Lcom/google/android/material/appbar/AppBarLayout;

    .line 196
    .line 197
    iput-object v1, p1, Lbio;->b:Lcom/google/android/material/appbar/AppBarLayout;

    .line 198
    .line 199
    iget-object v1, p1, Lbio;->a:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 200
    .line 201
    if-eqz v1, :cond_4

    .line 202
    .line 203
    iget-object v1, v1, Lcom/google/android/material/appbar/CollapsingToolbarLayout;->a:Lkkt;

    .line 204
    .line 205
    const v2, 0x3f8ccccd    # 1.1f

    .line 206
    .line 207
    .line 208
    iput v2, v1, Lkkt;->s:F

    .line 209
    .line 210
    const/4 v2, 0x3

    .line 211
    iput v2, v1, Lkkt;->t:I

    .line 212
    .line 213
    new-instance v2, Lwp;

    .line 214
    .line 215
    invoke-direct {v2, v4}, Lwp;-><init>([B)V

    .line 216
    .line 217
    .line 218
    iget-object v5, v1, Lkkt;->w:Lwp;

    .line 219
    .line 220
    if-eq v5, v2, :cond_4

    .line 221
    .line 222
    iput-object v2, v1, Lkkt;->w:Lwp;

    .line 223
    .line 224
    invoke-virtual {v1, v3}, Lkkt;->g(Z)V

    .line 225
    .line 226
    .line 227
    :cond_4
    iget-object v1, p1, Lbio;->b:Lcom/google/android/material/appbar/AppBarLayout;

    .line 228
    .line 229
    if-eqz v1, :cond_5

    .line 230
    .line 231
    invoke-virtual {v1}, Lcom/google/android/material/appbar/AppBarLayout;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    check-cast v1, Ltd;

    .line 236
    .line 237
    new-instance v2, Lcom/google/android/material/appbar/AppBarLayout$Behavior;

    .line 238
    .line 239
    invoke-direct {v2}, Lcom/google/android/material/appbar/AppBarLayout$Behavior;-><init>()V

    .line 240
    .line 241
    .line 242
    new-instance v5, Lkjt;

    .line 243
    .line 244
    invoke-direct {v5, v4}, Lkjt;-><init>([B)V

    .line 245
    .line 246
    .line 247
    iput-object v5, v2, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;->b:Lkjt;

    .line 248
    .line 249
    invoke-virtual {v1, v2}, Ltd;->b(Lta;)V

    .line 250
    .line 251
    .line 252
    :cond_5
    const v1, 0x7f0a00dd

    .line 253
    .line 254
    .line 255
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    check-cast v1, Landroid/widget/FrameLayout;

    .line 260
    .line 261
    iput-object v1, p1, Lbio;->d:Landroid/widget/FrameLayout;

    .line 262
    .line 263
    const v1, 0x7f0a0034

    .line 264
    .line 265
    .line 266
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    check-cast v1, Landroid/widget/Toolbar;

    .line 271
    .line 272
    iput-object v1, p1, Lbio;->c:Landroid/widget/Toolbar;

    .line 273
    .line 274
    iget-object v1, p1, Lbio;->g:Lpac;

    .line 275
    .line 276
    iget-object v2, p1, Lbio;->c:Landroid/widget/Toolbar;

    .line 277
    .line 278
    iget-object v4, v1, Lpac;->a:Ljava/lang/Object;

    .line 279
    .line 280
    check-cast v4, Lah;

    .line 281
    .line 282
    invoke-super {v4, v2}, Lah;->setActionBar(Landroid/widget/Toolbar;)V

    .line 283
    .line 284
    .line 285
    iget-object v1, v1, Lpac;->a:Ljava/lang/Object;

    .line 286
    .line 287
    check-cast v1, Lah;

    .line 288
    .line 289
    invoke-super {v1}, Lah;->getActionBar()Landroid/app/ActionBar;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    if-eqz v1, :cond_7

    .line 294
    .line 295
    invoke-virtual {v1, v3}, Landroid/app/ActionBar;->setDisplayHomeAsUpEnabled(Z)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {v1, v3}, Landroid/app/ActionBar;->setHomeButtonEnabled(Z)V

    .line 299
    .line 300
    .line 301
    iget-boolean p1, p1, Lbio;->f:Z

    .line 302
    .line 303
    if-eqz p1, :cond_6

    .line 304
    .line 305
    const p1, 0x7f080219

    .line 306
    .line 307
    .line 308
    invoke-virtual {v1, p1}, Landroid/app/ActionBar;->setHomeAsUpIndicator(I)V

    .line 309
    .line 310
    .line 311
    :cond_6
    invoke-virtual {v1, v3}, Landroid/app/ActionBar;->setDisplayShowTitleEnabled(Z)V

    .line 312
    .line 313
    .line 314
    :cond_7
    invoke-super {p0, v0}, Lah;->setContentView(Landroid/view/View;)V

    .line 315
    .line 316
    .line 317
    return-void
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

.method public final onNavigateUp()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lah;->bj()Lbd;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lbd;->a()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lah;->bj()Lbd;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lbd;->Z()Z

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lah;->bj()Lbd;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lbd;->a()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lbin;->finishAfterTransition()V

    .line 29
    .line 30
    .line 31
    :cond_1
    const/4 p0, 0x1

    .line 32
    return p0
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

.method public final setContentView(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lbin;->p:Lbio;

    if-nez v0, :cond_0

    const v0, 0x7f0a00dd

    invoke-virtual {p0, v0}, Lbin;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    goto :goto_0

    .line 2
    :cond_0
    iget-object v0, v0, Lbio;->d:Landroid/widget/FrameLayout;

    :goto_0
    if-eqz v0, :cond_1

    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 4
    :cond_1
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p0

    invoke-virtual {p0, p1, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    return-void
.end method

.method public final setContentView(Landroid/view/View;)V
    .locals 1

    .line 5
    iget-object v0, p0, Lbin;->p:Lbio;

    if-nez v0, :cond_0

    const v0, 0x7f0a00dd

    invoke-virtual {p0, v0}, Lbin;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/view/ViewGroup;

    goto :goto_0

    .line 6
    :cond_0
    iget-object p0, v0, Lbio;->d:Landroid/widget/FrameLayout;

    :goto_0
    if-eqz p0, :cond_1

    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    :cond_1
    return-void
.end method

.method public final setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 1

    .line 7
    iget-object v0, p0, Lbin;->p:Lbio;

    if-nez v0, :cond_0

    const v0, 0x7f0a00dd

    invoke-virtual {p0, v0}, Lbin;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/view/ViewGroup;

    goto :goto_0

    .line 8
    :cond_0
    iget-object p0, v0, Lbio;->d:Landroid/widget/FrameLayout;

    :goto_0
    if-eqz p0, :cond_1

    invoke-virtual {p0, p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    :cond_1
    return-void
.end method

.method public final setTitle(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lbin;->getText(I)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p0, p1}, Lbin;->setTitle(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final setTitle(Ljava/lang/CharSequence;)V
    .locals 1

    .line 2
    invoke-virtual {p0}, Lbin;->e()Lbio;

    move-result-object p0

    iget-object v0, p0, Lbio;->a:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/appbar/CollapsingToolbarLayout;->e(Ljava/lang/CharSequence;)V

    :cond_0
    iget-object p0, p0, Lbio;->g:Lpac;

    iget-object p0, p0, Lpac;->a:Ljava/lang/Object;

    check-cast p0, Lah;

    .line 4
    invoke-super {p0, p1}, Lah;->setTitle(Ljava/lang/CharSequence;)V

    return-void
.end method
