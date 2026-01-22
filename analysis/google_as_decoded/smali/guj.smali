.class public final synthetic Lguj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Labm;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lguj;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lguj;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;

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
    .locals 13

    .line 1
    iget v0, p0, Lguj;->b:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const-string v2, "com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity"

    .line 5
    .line 6
    const-string v3, "LiveCaptionLanguagePortalActivity.java"

    .line 7
    .line 8
    if-eqz v0, :cond_6

    .line 9
    .line 10
    const/4 v4, 0x1

    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v6, 0x2

    .line 13
    if-eq v0, v4, :cond_2

    .line 14
    .line 15
    if-eq v0, v6, :cond_1

    .line 16
    .line 17
    if-eq v0, v1, :cond_0

    .line 18
    .line 19
    check-cast p1, Lgsf;

    .line 20
    .line 21
    sget-object v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->q:Llph;

    .line 22
    .line 23
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "observeLanguageChange"

    .line 28
    .line 29
    const/16 v4, 0x125

    .line 30
    .line 31
    invoke-interface {v0, v2, v1, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Llpe;

    .line 36
    .line 37
    iget-object v1, p1, Lgsf;->a:Ljava/lang/String;

    .line 38
    .line 39
    const-string v2, "language update %s"

    .line 40
    .line 41
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-object p0, p0, Lguj;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;

    .line 45
    .line 46
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->v:Lin;

    .line 47
    .line 48
    invoke-virtual {p0}, Lin;->f()Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-static {p0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    new-instance v0, Lguh;

    .line 57
    .line 58
    invoke-direct {v0, p1, v5}, Lguh;-><init>(Ljava/lang/Object;I)V

    .line 59
    .line 60
    .line 61
    invoke-interface {p0, v0}, Lj$/util/stream/Stream;->forEach(Ljava/util/function/Consumer;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_0
    check-cast p1, Lgsf;

    .line 66
    .line 67
    sget-object v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->q:Llph;

    .line 68
    .line 69
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Llpe;

    .line 74
    .line 75
    const-string v1, "downloadLanguageByEntity"

    .line 76
    .line 77
    const/16 v4, 0x153

    .line 78
    .line 79
    invoke-interface {v0, v2, v1, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, Llpe;

    .line 84
    .line 85
    iget-object v1, p1, Lgsf;->a:Ljava/lang/String;

    .line 86
    .line 87
    const-string v2, "downloadLanguageByEntity() %s"

    .line 88
    .line 89
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, p1, Lgsf;->a:Ljava/lang/String;

    .line 93
    .line 94
    iget-wide v1, p1, Lgsf;->c:J

    .line 95
    .line 96
    iget-object p0, p0, Lguj;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;

    .line 97
    .line 98
    invoke-virtual {p0, v0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->r(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_1
    check-cast p1, Ljava/lang/Boolean;

    .line 103
    .line 104
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 105
    .line 106
    .line 107
    sget-object v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->q:Llph;

    .line 108
    .line 109
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    check-cast v0, Llpe;

    .line 114
    .line 115
    const-string v1, "downloadCompletedFillLanguages"

    .line 116
    .line 117
    const/16 v4, 0x120

    .line 118
    .line 119
    invoke-interface {v0, v2, v1, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    check-cast v0, Llpe;

    .line 124
    .line 125
    const-string v1, "downloadCompletedFillLanguages %b"

    .line 126
    .line 127
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    iget-object p0, p0, Lguj;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;

    .line 131
    .line 132
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->u:Lgut;

    .line 133
    .line 134
    invoke-virtual {p0}, Lgut;->e()V

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :cond_2
    iget-object p0, p0, Lguj;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;

    .line 139
    .line 140
    check-cast p1, Lgsf;

    .line 141
    .line 142
    const v0, 0x7f0a0264

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0, v0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->requireViewById(I)Landroid/view/View;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    check-cast v0, Landroid/widget/TextView;

    .line 150
    .line 151
    const v1, 0x7f0a0265

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0, v1}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->requireViewById(I)Landroid/view/View;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    const v7, 0x7f0a0266

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0, v7}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->requireViewById(I)Landroid/view/View;

    .line 162
    .line 163
    .line 164
    move-result-object v7

    .line 165
    check-cast v7, Landroid/widget/TextView;

    .line 166
    .line 167
    const v8, 0x7f130351

    .line 168
    .line 169
    .line 170
    const/4 v9, 0x4

    .line 171
    if-eqz p1, :cond_5

    .line 172
    .line 173
    sget-object v10, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->q:Llph;

    .line 174
    .line 175
    invoke-virtual {v10}, Llns;->c()Lloq;

    .line 176
    .line 177
    .line 178
    move-result-object v10

    .line 179
    check-cast v10, Llpe;

    .line 180
    .line 181
    const-string v11, "updatePrimaryLanguage"

    .line 182
    .line 183
    const/16 v12, 0x109

    .line 184
    .line 185
    invoke-interface {v10, v2, v11, v12, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    check-cast v2, Llpe;

    .line 190
    .line 191
    const-string v3, "LiveCaption portal: Default Language %s"

    .line 192
    .line 193
    iget-object v10, p1, Lgsf;->a:Ljava/lang/String;

    .line 194
    .line 195
    invoke-interface {v2, v3, v10}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    iget v2, p1, Lgsf;->g:I

    .line 199
    .line 200
    and-int/2addr v2, v6

    .line 201
    if-ne v2, v6, :cond_4

    .line 202
    .line 203
    iget-object v2, p1, Lgsf;->a:Ljava/lang/String;

    .line 204
    .line 205
    invoke-static {v2}, Lgvo;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setVisibility(I)V

    .line 213
    .line 214
    .line 215
    iget p1, p1, Lgsf;->b:I

    .line 216
    .line 217
    invoke-static {p1}, Lgvo;->d(I)Z

    .line 218
    .line 219
    .line 220
    move-result p1

    .line 221
    if-eq v4, p1, :cond_3

    .line 222
    .line 223
    move v5, v9

    .line 224
    :cond_3
    invoke-virtual {v1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 225
    .line 226
    .line 227
    const p1, 0x7f13027f

    .line 228
    .line 229
    .line 230
    invoke-virtual {v7, p1}, Landroid/widget/TextView;->setText(I)V

    .line 231
    .line 232
    .line 233
    goto :goto_0

    .line 234
    :cond_4
    invoke-virtual {v7, v8}, Landroid/widget/TextView;->setText(I)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v0, v9}, Landroid/widget/TextView;->setVisibility(I)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v1, v9}, Landroid/view/View;->setVisibility(I)V

    .line 241
    .line 242
    .line 243
    goto :goto_0

    .line 244
    :cond_5
    invoke-virtual {v7, v8}, Landroid/widget/TextView;->setText(I)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v0, v9}, Landroid/widget/TextView;->setVisibility(I)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v1, v9}, Landroid/view/View;->setVisibility(I)V

    .line 251
    .line 252
    .line 253
    :goto_0
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->u:Lgut;

    .line 254
    .line 255
    invoke-virtual {p0}, Lgut;->g()V

    .line 256
    .line 257
    .line 258
    return-void

    .line 259
    :cond_6
    check-cast p1, Ljava/util/List;

    .line 260
    .line 261
    sget-object v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->q:Llph;

    .line 262
    .line 263
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    check-cast v0, Llpe;

    .line 268
    .line 269
    const-string v4, "inUseLanguageList"

    .line 270
    .line 271
    const/16 v5, 0x131

    .line 272
    .line 273
    invoke-interface {v0, v2, v4, v5, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    check-cast v0, Llpe;

    .line 278
    .line 279
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 280
    .line 281
    .line 282
    move-result v2

    .line 283
    const-string v3, "LiveCaptionLanguagePortalActivity: Languages enabled for Live Caption: Language count %d"

    .line 284
    .line 285
    invoke-interface {v0, v3, v2}, Llpe;->t(Ljava/lang/String;I)V

    .line 286
    .line 287
    .line 288
    iget-object p0, p0, Lguj;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;

    .line 289
    .line 290
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->v:Lin;

    .line 291
    .line 292
    invoke-virtual {v0}, Lin;->f()Ljava/util/List;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    invoke-static {v0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    new-instance v2, Lguh;

    .line 301
    .line 302
    invoke-direct {v2, p1, v1}, Lguh;-><init>(Ljava/lang/Object;I)V

    .line 303
    .line 304
    .line 305
    invoke-interface {v0, v2}, Lj$/util/stream/Stream;->forEach(Ljava/util/function/Consumer;)V

    .line 306
    .line 307
    .line 308
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->v:Lin;

    .line 309
    .line 310
    invoke-virtual {p0}, Lkp;->o()V

    .line 311
    .line 312
    .line 313
    return-void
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
.end method
