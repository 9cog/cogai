.class public final synthetic Lccm;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/captions/CaptionsOnboardingService;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/captions/CaptionsOnboardingService;I)V
    .locals 0

    .line 1
    iput p2, p0, Lccm;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lccm;->a:Lcom/google/android/apps/miphone/aiai/captions/CaptionsOnboardingService;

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
    iget v0, p0, Lccm;->b:I

    .line 2
    .line 3
    const-string v1, "com/google/android/apps/miphone/aiai/captions/CaptionsOnboardingService"

    .line 4
    .line 5
    const-string v2, "CaptionsOnboardingService.java"

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsOnboardingService;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Llpe;

    .line 16
    .line 17
    const-string v3, "onCreate"

    .line 18
    .line 19
    const/16 v4, 0x73

    .line 20
    .line 21
    invoke-interface {v0, v1, v3, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Llpe;

    .line 26
    .line 27
    const-string v1, "onCreate(): Starting CaptionsOnboardingService"

    .line 28
    .line 29
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    sget v0, Lus;->a:I

    .line 33
    .line 34
    iget-object p0, p0, Lccm;->a:Lcom/google/android/apps/miphone/aiai/captions/CaptionsOnboardingService;

    .line 35
    .line 36
    const-class v0, Landroid/app/NotificationManager;

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Lcom/google/android/apps/miphone/aiai/captions/CaptionsOnboardingService;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Landroid/app/NotificationManager;

    .line 43
    .line 44
    new-instance v1, Landroid/app/NotificationChannel;

    .line 45
    .line 46
    const v2, 0x7f1300a1

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v2}, Lcom/google/android/apps/miphone/aiai/captions/CaptionsOnboardingService;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    const/4 v4, 0x2

    .line 54
    const-string v5, "Captions"

    .line 55
    .line 56
    invoke-direct {v1, v5, v3, v4}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v1}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    .line 60
    .line 61
    .line 62
    new-instance v0, Landroid/content/Intent;

    .line 63
    .line 64
    const-string v1, "com.android.settings.action.live_caption_from_notification"

    .line 65
    .line 66
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    const-string v1, "com.google.android.as"

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const v1, 0x10008000

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 79
    .line 80
    .line 81
    const/high16 v1, 0x4000000

    .line 82
    .line 83
    const/16 v3, 0x1cb5

    .line 84
    .line 85
    invoke-static {p0, v3, v0, v1}, Ljkf;->a(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const v1, 0x7f1300a6

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v1}, Lcom/google/android/apps/miphone/aiai/captions/CaptionsOnboardingService;->getString(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    new-instance v3, Landroid/app/Notification$Builder;

    .line 97
    .line 98
    invoke-direct {v3, p0, v5}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0, v2}, Lcom/google/android/apps/miphone/aiai/captions/CaptionsOnboardingService;->getString(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-virtual {v3, v2}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {v2, v1}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    const v3, 0x7f08012e

    .line 114
    .line 115
    .line 116
    invoke-virtual {v2, v3}, Landroid/app/Notification$Builder;->setSmallIcon(I)Landroid/app/Notification$Builder;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    new-instance v3, Landroid/app/Notification$BigTextStyle;

    .line 121
    .line 122
    invoke-direct {v3}, Landroid/app/Notification$BigTextStyle;-><init>()V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v3, v1}, Landroid/app/Notification$BigTextStyle;->bigText(Ljava/lang/CharSequence;)Landroid/app/Notification$BigTextStyle;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v2, v1}, Landroid/app/Notification$Builder;->setStyle(Landroid/app/Notification$Style;)Landroid/app/Notification$Builder;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {v1, v0}, Landroid/app/Notification$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    new-instance v2, Landroid/app/Notification$Action$Builder;

    .line 138
    .line 139
    const v3, 0x7f0801cf

    .line 140
    .line 141
    .line 142
    invoke-static {p0, v3}, Landroid/graphics/drawable/Icon;->createWithResource(Landroid/content/Context;I)Landroid/graphics/drawable/Icon;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    const v4, 0x7f13009f

    .line 147
    .line 148
    .line 149
    invoke-virtual {p0, v4}, Lcom/google/android/apps/miphone/aiai/captions/CaptionsOnboardingService;->getString(I)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v4

    .line 153
    invoke-direct {v2, v3, v4, v0}, Landroid/app/Notification$Action$Builder;-><init>(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v2}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-virtual {v1, v0}, Landroid/app/Notification$Builder;->addAction(Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    invoke-virtual {v0}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    const/16 v1, 0x800

    .line 169
    .line 170
    const/16 v2, 0x22f

    .line 171
    .line 172
    invoke-virtual {p0, v2, v0, v1}, Lcom/google/android/apps/miphone/aiai/captions/CaptionsOnboardingService;->startForeground(ILandroid/app/Notification;I)V

    .line 173
    .line 174
    .line 175
    invoke-static {p0}, Ladg;->a(Landroid/content/Context;)Ladg;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    new-instance v1, Lcco;

    .line 180
    .line 181
    invoke-direct {v1, p0}, Lcco;-><init>(Lcom/google/android/apps/miphone/aiai/captions/CaptionsOnboardingService;)V

    .line 182
    .line 183
    .line 184
    new-instance v2, Landroid/content/IntentFilter;

    .line 185
    .line 186
    const-string v3, "com.google.android.apps.miphone.aiai.captions.DISMISS_ONBOARDING"

    .line 187
    .line 188
    invoke-direct {v2, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0, v1, v2}, Ladg;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 192
    .line 193
    .line 194
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsOnboardingService;->c:Lcot;

    .line 195
    .line 196
    invoke-interface {v0, p0}, Lcot;->a(Lcos;)V

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :cond_0
    sget-object v0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsOnboardingService;->a:Llph;

    .line 201
    .line 202
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    check-cast v0, Llpe;

    .line 207
    .line 208
    const-string v3, "onDestroy"

    .line 209
    .line 210
    const/16 v4, 0xa5

    .line 211
    .line 212
    invoke-interface {v0, v1, v3, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    check-cast v0, Llpe;

    .line 217
    .line 218
    const-string v1, "onDestroy()"

    .line 219
    .line 220
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    iget-object p0, p0, Lccm;->a:Lcom/google/android/apps/miphone/aiai/captions/CaptionsOnboardingService;

    .line 224
    .line 225
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsOnboardingService;->c:Lcot;

    .line 226
    .line 227
    invoke-interface {v0, p0}, Lcot;->c(Lcos;)V

    .line 228
    .line 229
    .line 230
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsOnboardingService;->d:Ldla;

    .line 231
    .line 232
    iget-object p0, p0, Ldla;->d:Lndp;

    .line 233
    .line 234
    const/4 v0, 0x1

    .line 235
    invoke-virtual {p0, v0}, Lndp;->c(I)V

    .line 236
    .line 237
    .line 238
    return-void
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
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
