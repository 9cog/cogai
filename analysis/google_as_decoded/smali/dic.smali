.class public final synthetic Ldic;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Labm;


# instance fields
.field public final synthetic a:Ldit;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ldit;I)V
    .locals 0

    .line 1
    iput p2, p0, Ldic;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ldic;->a:Ldit;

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
.method public final a(Ljava/lang/Object;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Ldic;->b:I

    .line 4
    .line 5
    if-eqz v1, :cond_19

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const-string v3, "com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner"

    .line 9
    .line 10
    const-string v4, "AbstractCaptionOverlayLifecycleOwner.java"

    .line 11
    .line 12
    if-eq v1, v2, :cond_12

    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    if-eq v1, v2, :cond_11

    .line 16
    .line 17
    const/4 v2, 0x3

    .line 18
    if-eq v1, v2, :cond_e

    .line 19
    .line 20
    const/4 v2, 0x4

    .line 21
    const-string v5, "com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionTextBoxStyleManager"

    .line 22
    .line 23
    const-string v6, "CaptionTextBoxStyleManager.java"

    .line 24
    .line 25
    if-eq v1, v2, :cond_1

    .line 26
    .line 27
    iget-object v0, v0, Ldic;->a:Ldit;

    .line 28
    .line 29
    iget-object v1, v0, Ldit;->H:Landroid/content/Context;

    .line 30
    .line 31
    move-object/from16 v2, p1

    .line 32
    .line 33
    check-cast v2, Ljava/lang/Float;

    .line 34
    .line 35
    iget-object v3, v0, Ldit;->s:Ldjz;

    .line 36
    .line 37
    invoke-static {v1, v2}, Ldor;->b(Landroid/content/Context;Ljava/lang/Float;)F

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    iget v2, v3, Ldjz;->f:F

    .line 42
    .line 43
    cmpl-float v2, v1, v2

    .line 44
    .line 45
    if-eqz v2, :cond_0

    .line 46
    .line 47
    sget-object v2, Ldjz;->a:Llph;

    .line 48
    .line 49
    invoke-virtual {v2}, Llns;->e()Lloq;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Llpe;

    .line 54
    .line 55
    const-string v4, "setTextSizePixels"

    .line 56
    .line 57
    const/16 v7, 0x3e

    .line 58
    .line 59
    invoke-interface {v2, v5, v4, v7, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    check-cast v2, Llpe;

    .line 64
    .line 65
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    const-string v5, "setTextSizePixels(): Updating size to %fpx"

    .line 70
    .line 71
    invoke-interface {v2, v5, v4}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    iget-object v2, v3, Ldjz;->g:Ldjy;

    .line 75
    .line 76
    invoke-interface {v2, v1}, Ldjy;->ab(F)V

    .line 77
    .line 78
    .line 79
    iput v1, v3, Ldjz;->f:F

    .line 80
    .line 81
    :cond_0
    invoke-virtual {v0}, Ldit;->U()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0}, Ldit;->R()V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_1
    move-object/from16 v1, p1

    .line 89
    .line 90
    check-cast v1, Landroid/view/accessibility/CaptioningManager$CaptionStyle;

    .line 91
    .line 92
    iget-object v0, v0, Ldic;->a:Ldit;

    .line 93
    .line 94
    iget-object v2, v0, Ldit;->s:Ldjz;

    .line 95
    .line 96
    iget-object v7, v2, Ldjz;->b:Landroid/content/Context;

    .line 97
    .line 98
    const/4 v8, 0x0

    .line 99
    if-nez v1, :cond_2

    .line 100
    .line 101
    move-object v9, v8

    .line 102
    goto :goto_0

    .line 103
    :cond_2
    invoke-virtual {v1}, Landroid/view/accessibility/CaptioningManager$CaptionStyle;->getTypeface()Landroid/graphics/Typeface;

    .line 104
    .line 105
    .line 106
    move-result-object v9

    .line 107
    :goto_0
    if-eqz v9, :cond_3

    .line 108
    .line 109
    sget-object v10, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    .line 110
    .line 111
    invoke-virtual {v9, v10}, Landroid/graphics/Typeface;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v10

    .line 115
    if-nez v10, :cond_3

    .line 116
    .line 117
    sget-object v10, Landroid/graphics/Typeface;->SANS_SERIF:Landroid/graphics/Typeface;

    .line 118
    .line 119
    invoke-virtual {v9, v10}, Landroid/graphics/Typeface;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v10

    .line 123
    if-eqz v10, :cond_4

    .line 124
    .line 125
    :cond_3
    invoke-static {v7}, Ldor;->c(Landroid/content/Context;)Landroid/graphics/Typeface;

    .line 126
    .line 127
    .line 128
    move-result-object v9

    .line 129
    :cond_4
    iget-object v7, v2, Ldjz;->c:Landroid/graphics/Typeface;

    .line 130
    .line 131
    invoke-static {v9, v7}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v7

    .line 135
    if-nez v7, :cond_5

    .line 136
    .line 137
    iget-object v7, v2, Ldjz;->g:Ldjy;

    .line 138
    .line 139
    invoke-interface {v7, v9}, Ldjy;->ac(Landroid/graphics/Typeface;)V

    .line 140
    .line 141
    .line 142
    iput-object v9, v2, Ldjz;->c:Landroid/graphics/Typeface;

    .line 143
    .line 144
    :cond_5
    if-eqz v1, :cond_7

    .line 145
    .line 146
    invoke-virtual {v1}, Landroid/view/accessibility/CaptioningManager$CaptionStyle;->hasForegroundColor()Z

    .line 147
    .line 148
    .line 149
    move-result v7

    .line 150
    if-eqz v7, :cond_6

    .line 151
    .line 152
    iget v7, v1, Landroid/view/accessibility/CaptioningManager$CaptionStyle;->foregroundColor:I

    .line 153
    .line 154
    move-object v8, v1

    .line 155
    goto :goto_1

    .line 156
    :cond_6
    move-object v8, v1

    .line 157
    :cond_7
    iget-object v7, v2, Ldjz;->b:Landroid/content/Context;

    .line 158
    .line 159
    const v9, 0x1010036

    .line 160
    .line 161
    .line 162
    invoke-static {v7, v9}, Lws;->p(Landroid/content/Context;I)I

    .line 163
    .line 164
    .line 165
    move-result v7

    .line 166
    :goto_1
    iget v9, v2, Ldjz;->d:I

    .line 167
    .line 168
    if-eq v9, v7, :cond_8

    .line 169
    .line 170
    sget-object v9, Ldjz;->a:Llph;

    .line 171
    .line 172
    invoke-virtual {v9}, Llns;->e()Lloq;

    .line 173
    .line 174
    .line 175
    move-result-object v9

    .line 176
    check-cast v9, Llpe;

    .line 177
    .line 178
    const-string v10, "setForegroundColor"

    .line 179
    .line 180
    const/16 v11, 0x4c

    .line 181
    .line 182
    invoke-interface {v9, v5, v10, v11, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 183
    .line 184
    .line 185
    move-result-object v9

    .line 186
    check-cast v9, Llpe;

    .line 187
    .line 188
    const-string v10, "setCaptionStyle(): Setting foreground color to %d"

    .line 189
    .line 190
    invoke-interface {v9, v10, v7}, Llpe;->t(Ljava/lang/String;I)V

    .line 191
    .line 192
    .line 193
    iget-object v9, v2, Ldjz;->g:Ldjy;

    .line 194
    .line 195
    invoke-interface {v9, v7}, Ldjy;->aa(I)V

    .line 196
    .line 197
    .line 198
    iput v7, v2, Ldjz;->d:I

    .line 199
    .line 200
    :cond_8
    const v7, 0x7f04014a

    .line 201
    .line 202
    .line 203
    if-eqz v8, :cond_9

    .line 204
    .line 205
    invoke-virtual {v8}, Landroid/view/accessibility/CaptioningManager$CaptionStyle;->hasBackgroundColor()Z

    .line 206
    .line 207
    .line 208
    move-result v9

    .line 209
    if-eqz v9, :cond_9

    .line 210
    .line 211
    iget v8, v8, Landroid/view/accessibility/CaptioningManager$CaptionStyle;->backgroundColor:I

    .line 212
    .line 213
    goto :goto_2

    .line 214
    :cond_9
    iget-object v8, v2, Ldjz;->h:Lcpc;

    .line 215
    .line 216
    invoke-interface {v8}, Lcpc;->A()Z

    .line 217
    .line 218
    .line 219
    move-result v8

    .line 220
    if-eqz v8, :cond_a

    .line 221
    .line 222
    const/4 v8, 0x0

    .line 223
    goto :goto_2

    .line 224
    :cond_a
    iget-object v8, v2, Ldjz;->b:Landroid/content/Context;

    .line 225
    .line 226
    invoke-static {v8, v7}, Lws;->p(Landroid/content/Context;I)I

    .line 227
    .line 228
    .line 229
    move-result v8

    .line 230
    :goto_2
    iget v9, v2, Ldjz;->e:I

    .line 231
    .line 232
    if-eq v9, v8, :cond_b

    .line 233
    .line 234
    sget-object v9, Ldjz;->a:Llph;

    .line 235
    .line 236
    invoke-virtual {v9}, Llns;->e()Lloq;

    .line 237
    .line 238
    .line 239
    move-result-object v9

    .line 240
    check-cast v9, Llpe;

    .line 241
    .line 242
    const-string v10, "setBackgroundColor"

    .line 243
    .line 244
    const/16 v11, 0x55

    .line 245
    .line 246
    invoke-interface {v9, v5, v10, v11, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 247
    .line 248
    .line 249
    move-result-object v5

    .line 250
    check-cast v5, Llpe;

    .line 251
    .line 252
    const-string v6, "setCaptionStyle(): Setting background color to %d"

    .line 253
    .line 254
    invoke-interface {v5, v6, v8}, Llpe;->t(Ljava/lang/String;I)V

    .line 255
    .line 256
    .line 257
    iget-object v5, v2, Ldjz;->g:Ldjy;

    .line 258
    .line 259
    invoke-interface {v5, v8}, Ldjy;->Z(I)V

    .line 260
    .line 261
    .line 262
    iput v8, v2, Ldjz;->e:I

    .line 263
    .line 264
    :cond_b
    invoke-virtual {v0}, Ldit;->V()Z

    .line 265
    .line 266
    .line 267
    move-result v2

    .line 268
    if-nez v2, :cond_c

    .line 269
    .line 270
    goto :goto_3

    .line 271
    :cond_c
    const-string v2, "updateOverlayBackground"

    .line 272
    .line 273
    if-eqz v1, :cond_d

    .line 274
    .line 275
    invoke-virtual {v1}, Landroid/view/accessibility/CaptioningManager$CaptionStyle;->hasBackgroundColor()Z

    .line 276
    .line 277
    .line 278
    move-result v5

    .line 279
    if-eqz v5, :cond_d

    .line 280
    .line 281
    sget-object v5, Ldit;->a:Llph;

    .line 282
    .line 283
    invoke-virtual {v5}, Llns;->e()Lloq;

    .line 284
    .line 285
    .line 286
    move-result-object v5

    .line 287
    check-cast v5, Llpe;

    .line 288
    .line 289
    const/16 v6, 0x3a0

    .line 290
    .line 291
    invoke-interface {v5, v3, v2, v6, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 292
    .line 293
    .line 294
    move-result-object v2

    .line 295
    check-cast v2, Llpe;

    .line 296
    .line 297
    iget v3, v1, Landroid/view/accessibility/CaptioningManager$CaptionStyle;->backgroundColor:I

    .line 298
    .line 299
    const-string v4, "updateOverlayBackground(): Setting background color to %d"

    .line 300
    .line 301
    invoke-interface {v2, v4, v3}, Llpe;->t(Ljava/lang/String;I)V

    .line 302
    .line 303
    .line 304
    iget-object v2, v0, Ldit;->p:Landroid/view/ViewGroup;

    .line 305
    .line 306
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 307
    .line 308
    .line 309
    move-result-object v2

    .line 310
    check-cast v2, Landroid/graphics/drawable/GradientDrawable;

    .line 311
    .line 312
    iget v1, v1, Landroid/view/accessibility/CaptioningManager$CaptionStyle;->backgroundColor:I

    .line 313
    .line 314
    invoke-virtual {v2, v1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 315
    .line 316
    .line 317
    goto :goto_3

    .line 318
    :cond_d
    sget-object v1, Ldit;->a:Llph;

    .line 319
    .line 320
    invoke-virtual {v1}, Llns;->e()Lloq;

    .line 321
    .line 322
    .line 323
    move-result-object v1

    .line 324
    check-cast v1, Llpe;

    .line 325
    .line 326
    const/16 v5, 0x3a6

    .line 327
    .line 328
    invoke-interface {v1, v3, v2, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    check-cast v1, Llpe;

    .line 333
    .line 334
    const-string v2, "updateOverlayBackground(): No background color: setting to default"

    .line 335
    .line 336
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 337
    .line 338
    .line 339
    iget-object v1, v0, Ldit;->p:Landroid/view/ViewGroup;

    .line 340
    .line 341
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 342
    .line 343
    .line 344
    move-result-object v1

    .line 345
    check-cast v1, Landroid/graphics/drawable/GradientDrawable;

    .line 346
    .line 347
    iget-object v2, v0, Ldit;->H:Landroid/content/Context;

    .line 348
    .line 349
    invoke-static {v2, v7}, Lws;->p(Landroid/content/Context;I)I

    .line 350
    .line 351
    .line 352
    move-result v2

    .line 353
    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 354
    .line 355
    .line 356
    :goto_3
    invoke-virtual {v0}, Ldit;->U()V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v0}, Ldit;->R()V

    .line 360
    .line 361
    .line 362
    return-void

    .line 363
    :cond_e
    move-object/from16 v1, p1

    .line 364
    .line 365
    check-cast v1, Ljava/lang/Boolean;

    .line 366
    .line 367
    const-string v2, "setupIsAnimatingObserver"

    .line 368
    .line 369
    if-nez v1, :cond_f

    .line 370
    .line 371
    sget-object v0, Ldit;->a:Llph;

    .line 372
    .line 373
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    check-cast v0, Llpe;

    .line 378
    .line 379
    const/16 v1, 0x278

    .line 380
    .line 381
    invoke-interface {v0, v3, v2, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    check-cast v0, Llpe;

    .line 386
    .line 387
    const-string v1, "onCreate(): Unexpected null animating"

    .line 388
    .line 389
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    return-void

    .line 393
    :cond_f
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 394
    .line 395
    .line 396
    move-result v1

    .line 397
    if-nez v1, :cond_10

    .line 398
    .line 399
    iget-object v0, v0, Ldic;->a:Ldit;

    .line 400
    .line 401
    sget-object v1, Ldit;->a:Llph;

    .line 402
    .line 403
    invoke-virtual {v1}, Llns;->e()Lloq;

    .line 404
    .line 405
    .line 406
    move-result-object v1

    .line 407
    check-cast v1, Llpe;

    .line 408
    .line 409
    const/16 v5, 0x27d

    .line 410
    .line 411
    invoke-interface {v1, v3, v2, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 412
    .line 413
    .line 414
    move-result-object v1

    .line 415
    check-cast v1, Llpe;

    .line 416
    .line 417
    const-string v2, "onCreate(): Animation\'s over - scrolling down"

    .line 418
    .line 419
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 420
    .line 421
    .line 422
    invoke-virtual {v0}, Ldit;->G()V

    .line 423
    .line 424
    .line 425
    :cond_10
    return-void

    .line 426
    :cond_11
    move-object/from16 v1, p1

    .line 427
    .line 428
    check-cast v1, Ljava/lang/Boolean;

    .line 429
    .line 430
    iget-object v0, v0, Ldic;->a:Ldit;

    .line 431
    .line 432
    iget-object v0, v0, Ldit;->g:Ldki;

    .line 433
    .line 434
    invoke-interface {v0, v1}, Ldki;->r(Ljava/lang/Boolean;)V

    .line 435
    .line 436
    .line 437
    return-void

    .line 438
    :cond_12
    move-object/from16 v1, p1

    .line 439
    .line 440
    check-cast v1, Ljava/lang/Integer;

    .line 441
    .line 442
    const-string v5, "onCaptionBoxSpanYChanged"

    .line 443
    .line 444
    if-nez v1, :cond_13

    .line 445
    .line 446
    sget-object v0, Ldit;->a:Llph;

    .line 447
    .line 448
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 449
    .line 450
    .line 451
    move-result-object v0

    .line 452
    const/16 v1, 0x2ef

    .line 453
    .line 454
    invoke-interface {v0, v3, v5, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 455
    .line 456
    .line 457
    move-result-object v0

    .line 458
    check-cast v0, Llpe;

    .line 459
    .line 460
    const-string v1, "onCaptionBoxSpanYChanged(): Unexpected null value"

    .line 461
    .line 462
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 463
    .line 464
    .line 465
    return-void

    .line 466
    :cond_13
    iget-object v0, v0, Ldic;->a:Ldit;

    .line 467
    .line 468
    iget-object v6, v0, Ldit;->t:Ldlc;

    .line 469
    .line 470
    invoke-static {v6}, Lhgz;->at(Ljava/lang/Object;)V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v0}, Ldit;->r()I

    .line 474
    .line 475
    .line 476
    move-result v6

    .line 477
    invoke-virtual {v0}, Ldit;->t()I

    .line 478
    .line 479
    .line 480
    move-result v7

    .line 481
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 482
    .line 483
    .line 484
    move-result v1

    .line 485
    iget-object v8, v0, Ldit;->g:Ldki;

    .line 486
    .line 487
    iget-object v9, v0, Ldit;->H:Landroid/content/Context;

    .line 488
    .line 489
    invoke-interface {v8, v9}, Ldki;->d(Landroid/content/Context;)I

    .line 490
    .line 491
    .line 492
    move-result v8

    .line 493
    sub-int v9, v6, v8

    .line 494
    .line 495
    iget-object v10, v0, Ldit;->g:Ldki;

    .line 496
    .line 497
    iget-object v11, v0, Ldit;->H:Landroid/content/Context;

    .line 498
    .line 499
    invoke-interface {v10, v11}, Ldki;->c(Landroid/content/Context;)I

    .line 500
    .line 501
    .line 502
    move-result v10

    .line 503
    sub-int/2addr v9, v10

    .line 504
    iget-object v11, v0, Ldit;->z:Ljzm;

    .line 505
    .line 506
    invoke-virtual {v0, v2}, Ldit;->z(Z)Ldkb;

    .line 507
    .line 508
    .line 509
    invoke-virtual {v0}, Ldit;->Y()V

    .line 510
    .line 511
    .line 512
    iget-object v2, v11, Ljzm;->g:Ljava/lang/Object;

    .line 513
    .line 514
    check-cast v2, Landroid/widget/TextView;

    .line 515
    .line 516
    invoke-static {v2}, Lftc;->G(Landroid/widget/TextView;)I

    .line 517
    .line 518
    .line 519
    move-result v11

    .line 520
    int-to-double v11, v11

    .line 521
    invoke-static {v2}, Lftc;->H(Landroid/widget/TextView;)I

    .line 522
    .line 523
    .line 524
    move-result v2

    .line 525
    int-to-double v13, v2

    .line 526
    move/from16 p0, v6

    .line 527
    .line 528
    move/from16 p1, v7

    .line 529
    .line 530
    int-to-double v6, v9

    .line 531
    sub-double/2addr v6, v11

    .line 532
    div-double/2addr v6, v13

    .line 533
    sget-object v2, Ljava/math/RoundingMode;->FLOOR:Ljava/math/RoundingMode;

    .line 534
    .line 535
    invoke-static {v6, v7, v2}, Llxl;->a(DLjava/math/RoundingMode;)I

    .line 536
    .line 537
    .line 538
    move-result v2

    .line 539
    move-object v9, v3

    .line 540
    move-object v15, v4

    .line 541
    int-to-double v3, v1

    .line 542
    div-double/2addr v3, v13

    .line 543
    add-double/2addr v6, v3

    .line 544
    sget-object v3, Ljava/math/RoundingMode;->FLOOR:Ljava/math/RoundingMode;

    .line 545
    .line 546
    invoke-static {v6, v7, v3}, Llxl;->a(DLjava/math/RoundingMode;)I

    .line 547
    .line 548
    .line 549
    move-result v3

    .line 550
    if-lez v1, :cond_15

    .line 551
    .line 552
    sub-int v4, v3, v2

    .line 553
    .line 554
    if-gtz v4, :cond_14

    .line 555
    .line 556
    goto :goto_4

    .line 557
    :cond_14
    move v1, v3

    .line 558
    goto :goto_5

    .line 559
    :cond_15
    :goto_4
    if-gez v1, :cond_16

    .line 560
    .line 561
    move v1, v3

    .line 562
    int-to-double v3, v2

    .line 563
    sub-double/2addr v6, v3

    .line 564
    const-wide/high16 v3, -0x4020000000000000L    # -0.5

    .line 565
    .line 566
    cmpg-double v3, v6, v3

    .line 567
    .line 568
    if-gez v3, :cond_16

    .line 569
    .line 570
    :goto_5
    move v2, v1

    .line 571
    :cond_16
    int-to-double v1, v2

    .line 572
    mul-double/2addr v13, v1

    .line 573
    add-double/2addr v13, v11

    .line 574
    sget-object v1, Ljava/math/RoundingMode;->FLOOR:Ljava/math/RoundingMode;

    .line 575
    .line 576
    invoke-static {v13, v14, v1}, Llxl;->a(DLjava/math/RoundingMode;)I

    .line 577
    .line 578
    .line 579
    move-result v1

    .line 580
    add-int/2addr v8, v1

    .line 581
    add-int/2addr v8, v10

    .line 582
    sget-object v1, Ldit;->a:Llph;

    .line 583
    .line 584
    invoke-virtual {v1}, Llns;->e()Lloq;

    .line 585
    .line 586
    .line 587
    move-result-object v1

    .line 588
    check-cast v1, Llpe;

    .line 589
    .line 590
    const/16 v2, 0x2f9

    .line 591
    .line 592
    move-object v3, v15

    .line 593
    invoke-interface {v1, v9, v5, v2, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 594
    .line 595
    .line 596
    move-result-object v1

    .line 597
    check-cast v1, Llpe;

    .line 598
    .line 599
    invoke-static/range {p0 .. p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 600
    .line 601
    .line 602
    move-result-object v2

    .line 603
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 604
    .line 605
    .line 606
    move-result-object v3

    .line 607
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 608
    .line 609
    .line 610
    move-result-object v4

    .line 611
    const-string v5, "onCaptionBoxSpanYChanged(): %d, %d, %d"

    .line 612
    .line 613
    invoke-interface {v1, v5, v2, v3, v4}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 614
    .line 615
    .line 616
    move/from16 v1, p1

    .line 617
    .line 618
    invoke-static {v1, v8}, Ljava/lang/Math;->max(II)I

    .line 619
    .line 620
    .line 621
    move-result v1

    .line 622
    iget-object v2, v0, Ldit;->t:Ldlc;

    .line 623
    .line 624
    sget-object v3, Ldlc;->a:Llph;

    .line 625
    .line 626
    invoke-virtual {v3}, Llns;->e()Lloq;

    .line 627
    .line 628
    .line 629
    move-result-object v3

    .line 630
    check-cast v3, Llpe;

    .line 631
    .line 632
    const-string v4, "setHeight"

    .line 633
    .line 634
    const/16 v5, 0x59

    .line 635
    .line 636
    const-string v6, "com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsResizeManager"

    .line 637
    .line 638
    const-string v7, "CaptionsResizeManager.java"

    .line 639
    .line 640
    invoke-interface {v3, v6, v4, v5, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 641
    .line 642
    .line 643
    move-result-object v3

    .line 644
    check-cast v3, Llpe;

    .line 645
    .line 646
    iget-object v4, v2, Ldlc;->b:Landroid/view/ViewGroup;

    .line 647
    .line 648
    invoke-virtual {v4}, Landroid/view/ViewGroup;->getHeight()I

    .line 649
    .line 650
    .line 651
    move-result v4

    .line 652
    const-string v5, "CaptionsResizeManager::setHeight(%d), currentHeight:%d"

    .line 653
    .line 654
    invoke-interface {v3, v5, v1, v4}, Llpe;->x(Ljava/lang/String;II)V

    .line 655
    .line 656
    .line 657
    iget-object v3, v2, Ldlc;->b:Landroid/view/ViewGroup;

    .line 658
    .line 659
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getHeight()I

    .line 660
    .line 661
    .line 662
    move-result v3

    .line 663
    sub-int v3, v1, v3

    .line 664
    .line 665
    iget-object v4, v2, Ldlc;->b:Landroid/view/ViewGroup;

    .line 666
    .line 667
    invoke-virtual {v4}, Landroid/view/ViewGroup;->isAttachedToWindow()Z

    .line 668
    .line 669
    .line 670
    move-result v4

    .line 671
    if-eqz v4, :cond_17

    .line 672
    .line 673
    if-eqz v3, :cond_18

    .line 674
    .line 675
    :cond_17
    iget-object v3, v2, Ldlc;->b:Landroid/view/ViewGroup;

    .line 676
    .line 677
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 678
    .line 679
    .line 680
    move-result-object v3

    .line 681
    check-cast v3, Landroid/widget/RelativeLayout$LayoutParams;

    .line 682
    .line 683
    iput v1, v3, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    .line 684
    .line 685
    iget-object v2, v2, Ldlc;->b:Landroid/view/ViewGroup;

    .line 686
    .line 687
    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 688
    .line 689
    .line 690
    :cond_18
    invoke-virtual {v0, v1}, Ldit;->S(I)V

    .line 691
    .line 692
    .line 693
    return-void

    .line 694
    :cond_19
    move-object/from16 v1, p1

    .line 695
    .line 696
    check-cast v1, Ldkb;

    .line 697
    .line 698
    iget-object v0, v0, Ldic;->a:Ldit;

    .line 699
    .line 700
    invoke-virtual {v0, v1}, Ldit;->N(Ldkb;)V

    .line 701
    .line 702
    .line 703
    return-void
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
    .line 1341
    .line 1342
    .line 1343
    .line 1344
    .line 1345
    .line 1346
    .line 1347
    .line 1348
    .line 1349
    .line 1350
    .line 1351
    .line 1352
    .line 1353
    .line 1354
    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    .line 1360
    .line 1361
    .line 1362
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
.end method
