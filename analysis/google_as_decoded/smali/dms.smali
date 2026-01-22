.class public final synthetic Ldms;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Ldnn;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Ldms;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldms;->a:Ljava/lang/Object;

    iput-object p2, p0, Ldms;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p3, p0, Ldms;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldms;->b:Ljava/lang/Object;

    iput-object p2, p0, Ldms;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget v0, p0, Ldms;->c:I

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const-string v3, "com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper$MultilangLanguageManagerListener"

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    const-string v5, "MultilangCaptionsBoxLayoutHelper.java"

    .line 10
    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    sget-object v0, Ldnn;->a:Llph;

    .line 15
    .line 16
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v1, "onUserSelectedAudioLanguageChanged"

    .line 21
    .line 22
    const/16 v2, 0x6b6

    .line 23
    .line 24
    invoke-interface {v0, v3, v1, v2, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Llpe;

    .line 29
    .line 30
    iget-object v1, p0, Ldms;->a:Ljava/lang/Object;

    .line 31
    .line 32
    const-string v2, "Active language changed: %s"

    .line 33
    .line 34
    invoke-interface {v0, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, Ldms;->b:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p0, Ldnk;

    .line 40
    .line 41
    check-cast v1, Ljava/util/Locale;

    .line 42
    .line 43
    invoke-virtual {p0, v1, v4}, Ldnk;->e(Ljava/util/Locale;Z)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :pswitch_0
    sget-object v0, Ldnn;->a:Llph;

    .line 48
    .line 49
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const/16 v1, 0x6c2

    .line 54
    .line 55
    const-string v2, "onLanguageStatesChanged"

    .line 56
    .line 57
    invoke-interface {v0, v3, v2, v1, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Llpe;

    .line 62
    .line 63
    iget-object v1, p0, Ldms;->a:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v1, Llgy;

    .line 66
    .line 67
    const-string v4, "onLanguageStatesChanged: %d languages"

    .line 68
    .line 69
    invoke-virtual {v1}, Llgy;->size()I

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    invoke-interface {v0, v4, v6}, Llpe;->t(Ljava/lang/String;I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1}, Llgy;->o()Llhz;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0}, Llhz;->br()Llnq;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    if-eqz v4, :cond_0

    .line 89
    .line 90
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    check-cast v4, Ljava/util/Map$Entry;

    .line 95
    .line 96
    sget-object v6, Ldnn;->a:Llph;

    .line 97
    .line 98
    invoke-virtual {v6}, Llpf;->l()Lloq;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    const/16 v7, 0x6c4

    .line 103
    .line 104
    invoke-interface {v6, v3, v2, v7, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    check-cast v6, Llpe;

    .line 109
    .line 110
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v7

    .line 114
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    const-string v8, "  %s: %s"

    .line 119
    .line 120
    invoke-interface {v6, v8, v7, v4}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_0
    iget-object p0, p0, Ldms;->b:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast p0, Ldnk;

    .line 127
    .line 128
    iget-object p0, p0, Ldnk;->b:Ldnn;

    .line 129
    .line 130
    iget-object p0, p0, Ldnn;->o:Ldmm;

    .line 131
    .line 132
    invoke-virtual {p0, v1}, Ldmm;->aY(Llgy;)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :pswitch_1
    iget-object v0, p0, Ldms;->b:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast v0, Ldni;

    .line 139
    .line 140
    iget-object v1, v0, Ldni;->a:Ldnl;

    .line 141
    .line 142
    iget-object v0, v0, Ldni;->b:Ldnn;

    .line 143
    .line 144
    iget-object p0, p0, Ldms;->a:Ljava/lang/Object;

    .line 145
    .line 146
    check-cast p0, Ljava/util/Locale;

    .line 147
    .line 148
    invoke-virtual {v0, p0, v1}, Ldnn;->R(Ljava/util/Locale;Ldnl;)V

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :pswitch_2
    iget-object v0, p0, Ldms;->b:Ljava/lang/Object;

    .line 153
    .line 154
    iget-object p0, p0, Ldms;->a:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast p0, Ldnn;

    .line 157
    .line 158
    check-cast v0, Ldnl;

    .line 159
    .line 160
    invoke-virtual {p0, v0}, Ldnn;->X(Ldnl;)V

    .line 161
    .line 162
    .line 163
    return-void

    .line 164
    :pswitch_3
    iget-object v0, p0, Ldms;->a:Ljava/lang/Object;

    .line 165
    .line 166
    check-cast v0, Ldnn;

    .line 167
    .line 168
    iget-object v3, v0, Ldnn;->b:Lclx;

    .line 169
    .line 170
    invoke-interface {v3}, Lclx;->p()V

    .line 171
    .line 172
    .line 173
    iget-object v3, v0, Ldnn;->c:Lcpc;

    .line 174
    .line 175
    invoke-interface {v3}, Lcpc;->k()V

    .line 176
    .line 177
    .line 178
    iget-object v3, v0, Ldnn;->c:Lcpc;

    .line 179
    .line 180
    invoke-interface {v3}, Lcpc;->a()I

    .line 181
    .line 182
    .line 183
    move-result v3

    .line 184
    if-lt v3, v2, :cond_1

    .line 185
    .line 186
    iget-object v2, v0, Ldnn;->c:Lcpc;

    .line 187
    .line 188
    invoke-interface {v2, v4}, Lcpc;->s(Z)V

    .line 189
    .line 190
    .line 191
    iget-object v2, v0, Ldnn;->e:Lcnt;

    .line 192
    .line 193
    invoke-interface {v2}, Lcnt;->q()V

    .line 194
    .line 195
    .line 196
    :cond_1
    iget-object p0, p0, Ldms;->b:Ljava/lang/Object;

    .line 197
    .line 198
    check-cast p0, Ldnl;

    .line 199
    .line 200
    iget-object v2, p0, Ldnl;->a:Landroid/view/ViewGroup;

    .line 201
    .line 202
    const v3, 0x7f0a0215

    .line 203
    .line 204
    .line 205
    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 210
    .line 211
    .line 212
    sget-object v1, Ldnm;->b:Ldnm;

    .line 213
    .line 214
    invoke-virtual {v0, v1, p0}, Ldnn;->P(Ldnm;Ldnl;)V

    .line 215
    .line 216
    .line 217
    return-void

    .line 218
    :pswitch_4
    sget-object v0, Ldnn;->a:Llph;

    .line 219
    .line 220
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    check-cast v0, Llpe;

    .line 225
    .line 226
    const-string v1, "onDownloadCancelled"

    .line 227
    .line 228
    const/16 v2, 0x4e4

    .line 229
    .line 230
    const-string v3, "com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper"

    .line 231
    .line 232
    invoke-interface {v0, v3, v1, v2, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    check-cast v0, Llpe;

    .line 237
    .line 238
    const-string v1, "onDownloadCancelled(): Pending download cancelled externally, exiting language picking"

    .line 239
    .line 240
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    iget-object v0, p0, Ldms;->b:Ljava/lang/Object;

    .line 244
    .line 245
    iget-object p0, p0, Ldms;->a:Ljava/lang/Object;

    .line 246
    .line 247
    check-cast p0, Ldnn;

    .line 248
    .line 249
    check-cast v0, Ldnl;

    .line 250
    .line 251
    invoke-virtual {p0, v0}, Ldnn;->I(Ldnl;)V

    .line 252
    .line 253
    .line 254
    return-void

    .line 255
    :pswitch_5
    iget-object v0, p0, Ldms;->b:Ljava/lang/Object;

    .line 256
    .line 257
    check-cast v0, Ldnl;

    .line 258
    .line 259
    iget-object v2, v0, Ldnl;->a:Landroid/view/ViewGroup;

    .line 260
    .line 261
    const v3, 0x7f0a011d

    .line 262
    .line 263
    .line 264
    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    .line 265
    .line 266
    .line 267
    move-result-object v2

    .line 268
    check-cast v2, Landroid/widget/TextView;

    .line 269
    .line 270
    iget-object p0, p0, Ldms;->a:Ljava/lang/Object;

    .line 271
    .line 272
    check-cast p0, Ldnn;

    .line 273
    .line 274
    invoke-virtual {p0}, Ldnn;->H()Landroid/content/Context;

    .line 275
    .line 276
    .line 277
    move-result-object p0

    .line 278
    const v3, 0x7f13017e

    .line 279
    .line 280
    .line 281
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object p0

    .line 285
    invoke-virtual {v2, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 286
    .line 287
    .line 288
    iget-object p0, v0, Ldnl;->a:Landroid/view/ViewGroup;

    .line 289
    .line 290
    const v2, 0x7f0a0116

    .line 291
    .line 292
    .line 293
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    .line 294
    .line 295
    .line 296
    move-result-object p0

    .line 297
    invoke-virtual {p0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 298
    .line 299
    .line 300
    iget-object p0, v0, Ldnl;->a:Landroid/view/ViewGroup;

    .line 301
    .line 302
    const v0, 0x7f0a0111

    .line 303
    .line 304
    .line 305
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    .line 306
    .line 307
    .line 308
    move-result-object p0

    .line 309
    invoke-virtual {p0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 310
    .line 311
    .line 312
    return-void

    .line 313
    :pswitch_6
    iget-object v0, p0, Ldms;->b:Ljava/lang/Object;

    .line 314
    .line 315
    iget-object p0, p0, Ldms;->a:Ljava/lang/Object;

    .line 316
    .line 317
    new-instance v1, Ldms;

    .line 318
    .line 319
    check-cast p0, Ldnn;

    .line 320
    .line 321
    const/4 v2, 0x7

    .line 322
    invoke-direct {v1, p0, v0, v2}, Ldms;-><init>(Ldnn;Ljava/lang/Object;I)V

    .line 323
    .line 324
    .line 325
    invoke-static {v1}, Ldor;->a(Ljava/lang/Runnable;)V

    .line 326
    .line 327
    .line 328
    return-void

    .line 329
    :pswitch_7
    iget-object v0, p0, Ldms;->b:Ljava/lang/Object;

    .line 330
    .line 331
    iget-object p0, p0, Ldms;->a:Ljava/lang/Object;

    .line 332
    .line 333
    check-cast p0, Ldnn;

    .line 334
    .line 335
    check-cast v0, Ldnl;

    .line 336
    .line 337
    invoke-virtual {p0, v0}, Ldnn;->U(Ldnl;)V

    .line 338
    .line 339
    .line 340
    return-void

    .line 341
    :pswitch_8
    iget-object v0, p0, Ldms;->a:Ljava/lang/Object;

    .line 342
    .line 343
    check-cast v0, Ldnn;

    .line 344
    .line 345
    iget-object v1, v0, Ldnn;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 346
    .line 347
    iget-object p0, p0, Ldms;->b:Ljava/lang/Object;

    .line 348
    .line 349
    check-cast p0, Landroid/view/ViewGroup;

    .line 350
    .line 351
    const v2, 0x7f0a006d

    .line 352
    .line 353
    .line 354
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    .line 355
    .line 356
    .line 357
    move-result-object v2

    .line 358
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 359
    .line 360
    .line 361
    move-result v1

    .line 362
    invoke-virtual {v2, v1}, Landroid/view/View;->setClickable(Z)V

    .line 363
    .line 364
    .line 365
    iget-object v0, v0, Ldnn;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 366
    .line 367
    const v1, 0x7f0a0217

    .line 368
    .line 369
    .line 370
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    .line 371
    .line 372
    .line 373
    move-result-object p0

    .line 374
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 375
    .line 376
    .line 377
    move-result v0

    .line 378
    invoke-virtual {p0, v0}, Landroid/view/View;->setClickable(Z)V

    .line 379
    .line 380
    .line 381
    return-void

    .line 382
    :pswitch_9
    iget-object v0, p0, Ldms;->b:Ljava/lang/Object;

    .line 383
    .line 384
    iget-object p0, p0, Ldms;->a:Ljava/lang/Object;

    .line 385
    .line 386
    new-instance v1, Ldms;

    .line 387
    .line 388
    check-cast p0, Ldnn;

    .line 389
    .line 390
    invoke-direct {v1, p0, v0, v2}, Ldms;-><init>(Ldnn;Ljava/lang/Object;I)V

    .line 391
    .line 392
    .line 393
    invoke-static {v1}, Ldor;->a(Ljava/lang/Runnable;)V

    .line 394
    .line 395
    .line 396
    check-cast v0, Ldnl;

    .line 397
    .line 398
    invoke-virtual {p0, v0}, Ldnn;->M(Ldnl;)V

    .line 399
    .line 400
    .line 401
    return-void

    .line 402
    :pswitch_a
    iget-object v0, p0, Ldms;->b:Ljava/lang/Object;

    .line 403
    .line 404
    iget-object p0, p0, Ldms;->a:Ljava/lang/Object;

    .line 405
    .line 406
    check-cast p0, Ldnn;

    .line 407
    .line 408
    check-cast v0, Ldnl;

    .line 409
    .line 410
    invoke-virtual {p0, v0}, Ldnn;->W(Ldnl;)V

    .line 411
    .line 412
    .line 413
    return-void

    .line 414
    nop

    .line 415
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
