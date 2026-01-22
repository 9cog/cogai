.class public final synthetic Lcck;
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
    iput p2, p0, Lcck;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcck;->a:Ljava/lang/Object;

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
    iget v0, p0, Lcck;->b:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const-string v2, "com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService"

    .line 5
    .line 6
    const-string v3, "CaptionsForegroundService.java"

    .line 7
    .line 8
    if-eqz v0, :cond_4

    .line 9
    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lcck;->a:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Lccl;

    .line 15
    .line 16
    iget-object p0, p0, Lccl;->a:Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->d()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    sget-object v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->a:Llph;

    .line 23
    .line 24
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Llpe;

    .line 29
    .line 30
    const-string v1, "onDestroy"

    .line 31
    .line 32
    const/16 v4, 0x114

    .line 33
    .line 34
    invoke-interface {v0, v2, v1, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Llpe;

    .line 39
    .line 40
    const-string v1, "onDestroy(): Cleaning up resources in CaptionsForegroundService"

    .line 41
    .line 42
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, Lcck;->a:Ljava/lang/Object;

    .line 46
    .line 47
    move-object v0, p0

    .line 48
    check-cast v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;

    .line 49
    .line 50
    iget-object v1, v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->k:Lcji;

    .line 51
    .line 52
    invoke-interface {v1}, Lcji;->ah()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_1

    .line 57
    .line 58
    iget-object v1, v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->m:Lcpc;

    .line 59
    .line 60
    invoke-interface {v1, p0}, Lcpc;->x(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 61
    .line 62
    .line 63
    :cond_1
    iget-object v1, v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->h:Lcot;

    .line 64
    .line 65
    iget-object v4, v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->y:Lpac;

    .line 66
    .line 67
    invoke-interface {v1, v4}, Lcot;->n(Lpac;)V

    .line 68
    .line 69
    .line 70
    iget-object v1, v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->d:Lcrk;

    .line 71
    .line 72
    invoke-interface {v1}, Lcrk;->g()V

    .line 73
    .line 74
    .line 75
    iget-object v1, v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->t:Landroid/content/BroadcastReceiver;

    .line 76
    .line 77
    const-string v4, "pauseCaptions"

    .line 78
    .line 79
    if-eqz v1, :cond_2

    .line 80
    .line 81
    sget-object v1, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->a:Llph;

    .line 82
    .line 83
    invoke-virtual {v1}, Llns;->e()Lloq;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    check-cast v1, Llpe;

    .line 88
    .line 89
    const/16 v5, 0x143

    .line 90
    .line 91
    invoke-interface {v1, v2, v4, v5, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    check-cast v1, Llpe;

    .line 96
    .line 97
    const-string v5, "pauseCaptions(): Stop listening for user action events"

    .line 98
    .line 99
    invoke-interface {v1, v5}, Llpe;->s(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    check-cast p0, Landroid/content/Context;

    .line 103
    .line 104
    invoke-static {p0}, Ladg;->a(Landroid/content/Context;)Ladg;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    iget-object v1, v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->t:Landroid/content/BroadcastReceiver;

    .line 109
    .line 110
    invoke-virtual {p0, v1}, Ladg;->e(Landroid/content/BroadcastReceiver;)V

    .line 111
    .line 112
    .line 113
    :cond_2
    iget-object p0, v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->q:Lcxm;

    .line 114
    .line 115
    invoke-interface {p0}, Lcxm;->c()V

    .line 116
    .line 117
    .line 118
    iget-object p0, v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->r:Landroid/view/accessibility/CaptioningManager;

    .line 119
    .line 120
    iget-object v1, v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->s:Landroid/view/accessibility/CaptioningManager$CaptioningChangeListener;

    .line 121
    .line 122
    if-eqz v1, :cond_3

    .line 123
    .line 124
    if-eqz p0, :cond_3

    .line 125
    .line 126
    sget-object v1, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->a:Llph;

    .line 127
    .line 128
    invoke-virtual {v1}, Llns;->e()Lloq;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    check-cast v1, Llpe;

    .line 133
    .line 134
    const/16 v5, 0x14c

    .line 135
    .line 136
    invoke-interface {v1, v2, v4, v5, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    check-cast v1, Llpe;

    .line 141
    .line 142
    const-string v2, "onDestroy(): Removing captioning change listener"

    .line 143
    .line 144
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    iget-object v1, v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->s:Landroid/view/accessibility/CaptioningManager$CaptioningChangeListener;

    .line 148
    .line 149
    invoke-virtual {p0, v1}, Landroid/view/accessibility/CaptioningManager;->removeCaptioningChangeListener(Landroid/view/accessibility/CaptioningManager$CaptioningChangeListener;)V

    .line 150
    .line 151
    .line 152
    :cond_3
    iget-object p0, v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->e:Lcfb;

    .line 153
    .line 154
    invoke-interface {p0}, Lcfb;->f()V

    .line 155
    .line 156
    .line 157
    iget-object p0, v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->c:Ldhw;

    .line 158
    .line 159
    invoke-interface {p0}, Ldhw;->a()V

    .line 160
    .line 161
    .line 162
    iget-object p0, v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->f:Ldca;

    .line 163
    .line 164
    invoke-interface {p0}, Ldca;->a()V

    .line 165
    .line 166
    .line 167
    return-void

    .line 168
    :cond_4
    iget-object p0, p0, Lcck;->a:Ljava/lang/Object;

    .line 169
    .line 170
    check-cast p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;

    .line 171
    .line 172
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->p:Lcxn;

    .line 173
    .line 174
    check-cast v0, Lcxv;

    .line 175
    .line 176
    iget-object v0, v0, Lcxv;->i:Lcxl;

    .line 177
    .line 178
    const-string v4, "maybeStartSessionAfterConfirmation"

    .line 179
    .line 180
    if-eqz v0, :cond_6

    .line 181
    .line 182
    new-instance v5, Lcxk;

    .line 183
    .line 184
    invoke-direct {v5, v0}, Lcxk;-><init>(Lcxl;)V

    .line 185
    .line 186
    .line 187
    iput-boolean v1, v5, Lcxk;->f:Z

    .line 188
    .line 189
    new-instance v0, Lcxl;

    .line 190
    .line 191
    invoke-direct {v0, v5}, Lcxl;-><init>(Lcxk;)V

    .line 192
    .line 193
    .line 194
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->q:Lcxm;

    .line 195
    .line 196
    invoke-interface {v1, v0}, Lcxm;->a(Lcxl;)Ljava/lang/Integer;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    if-nez v1, :cond_5

    .line 201
    .line 202
    sget-object v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->a:Llph;

    .line 203
    .line 204
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    check-cast v0, Llpe;

    .line 209
    .line 210
    const-string v1, "initializeUserInterfaceManager"

    .line 211
    .line 212
    const/16 v5, 0x238

    .line 213
    .line 214
    invoke-interface {v0, v2, v1, v5, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    check-cast v0, Llpe;

    .line 219
    .line 220
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->u:Lchv;

    .line 221
    .line 222
    const-string v1, "CaptionsForegroundService::initializeUserInterfaceManager(): Can\'t initialize for source %s - overlay type is undefined."

    .line 223
    .line 224
    invoke-interface {v0, v1, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->a:Llph;

    .line 228
    .line 229
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    check-cast p0, Llpe;

    .line 234
    .line 235
    const/16 v0, 0x251

    .line 236
    .line 237
    invoke-interface {p0, v2, v4, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    check-cast p0, Llpe;

    .line 242
    .line 243
    const-string v0, "CaptionsForegroundService::maybeStartSessionAfterConfirmation(): Error starting overlay after confirmation dialog"

    .line 244
    .line 245
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    return-void

    .line 249
    :cond_5
    iget-object v2, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->c:Ldhw;

    .line 250
    .line 251
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 252
    .line 253
    .line 254
    move-result v1

    .line 255
    iget-object v3, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->q:Lcxm;

    .line 256
    .line 257
    check-cast v3, Lcyh;

    .line 258
    .line 259
    iget-object v3, v3, Lcyh;->c:Ljava/util/function/Supplier;

    .line 260
    .line 261
    invoke-interface {v2, v1, v3}, Ldhw;->f(ILjava/util/function/Supplier;)V

    .line 262
    .line 263
    .line 264
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->q:Lcxm;

    .line 265
    .line 266
    invoke-interface {p0, v0}, Lcxm;->b(Lcxl;)V

    .line 267
    .line 268
    .line 269
    return-void

    .line 270
    :cond_6
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->a:Llph;

    .line 271
    .line 272
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 273
    .line 274
    .line 275
    move-result-object p0

    .line 276
    check-cast p0, Llpe;

    .line 277
    .line 278
    const/16 v0, 0x256

    .line 279
    .line 280
    invoke-interface {p0, v2, v4, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 281
    .line 282
    .line 283
    move-result-object p0

    .line 284
    check-cast p0, Llpe;

    .line 285
    .line 286
    const-string v0, "CaptionsForegroundService::maybeStartSessionAfterConfirmation(): Current session is already closed - cannot start."

    .line 287
    .line 288
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    return-void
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
