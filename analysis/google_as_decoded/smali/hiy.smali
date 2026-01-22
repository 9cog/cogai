.class public final Lhiy;
.super Lhiz;
.source "PG"


# static fields
.field public static final a:Lhiy;

.field private static final c:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lhiy;->c:Ljava/lang/Object;

    .line 7
    .line 8
    new-instance v0, Lhiy;

    .line 9
    .line 10
    invoke-direct {v0}, Lhiy;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lhiy;->a:Lhiy;

    .line 14
    .line 15
    return-void
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lhiz;-><init>()V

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
.method public final a(Landroid/content/Context;ILandroid/app/PendingIntent;)V
    .locals 15

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v3, 0x0

    .line 12
    filled-new-array {v2, v3}, [Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const-string v5, "GMS core API Availability. ConnectionResult=%s, tag=%s"

    .line 17
    .line 18
    invoke-static {v5, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    new-instance v5, Ljava/lang/IllegalArgumentException;

    .line 23
    .line 24
    invoke-direct {v5}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v6, "GoogleApiAvailability"

    .line 28
    .line 29
    invoke-static {v6, v2, v5}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 30
    .line 31
    .line 32
    const/16 v2, 0x12

    .line 33
    .line 34
    const/4 v7, 0x1

    .line 35
    if-ne v1, v2, :cond_0

    .line 36
    .line 37
    new-instance v1, Lhix;

    .line 38
    .line 39
    move-object v2, p0

    .line 40
    invoke-direct {v1, p0, v0}, Lhix;-><init>(Lhiy;Landroid/content/Context;)V

    .line 41
    .line 42
    .line 43
    const-wide/32 v2, 0x1d4c0

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v7, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_0
    const/4 v2, 0x6

    .line 51
    if-nez v4, :cond_2

    .line 52
    .line 53
    if-ne v1, v2, :cond_1

    .line 54
    .line 55
    const-string v0, "GoogleApiAvailability"

    .line 56
    .line 57
    const-string v1, "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead."

    .line 58
    .line 59
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    :cond_1
    return-void

    .line 63
    :cond_2
    if-ne v1, v2, :cond_3

    .line 64
    .line 65
    const-string v1, "common_google_play_services_resolution_required_title"

    .line 66
    .line 67
    invoke-static {v0, v1}, Lhlr;->e(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    move v8, v2

    .line 72
    goto :goto_0

    .line 73
    :cond_3
    invoke-static/range {p1 .. p2}, Lhlr;->c(Landroid/content/Context;I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    move v8, v1

    .line 78
    move-object v1, v5

    .line 79
    :goto_0
    const v5, 0x7f130142

    .line 80
    .line 81
    .line 82
    if-nez v1, :cond_4

    .line 83
    .line 84
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-virtual {v1, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    :cond_4
    if-eq v8, v2, :cond_6

    .line 93
    .line 94
    const/16 v2, 0x13

    .line 95
    .line 96
    if-ne v8, v2, :cond_5

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_5
    invoke-static {v0, v8}, Lhlr;->b(Landroid/content/Context;I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    goto :goto_2

    .line 104
    :cond_6
    :goto_1
    invoke-static/range {p1 .. p1}, Lhlr;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    const-string v6, "common_google_play_services_resolution_required_text"

    .line 109
    .line 110
    invoke-static {v0, v6, v2}, Lhlr;->d(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    :goto_2
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 115
    .line 116
    .line 117
    move-result-object v6

    .line 118
    const-string v9, "notification"

    .line 119
    .line 120
    invoke-virtual {v0, v9}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v9

    .line 124
    invoke-static {v9}, Lgrx;->n(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    check-cast v9, Landroid/app/NotificationManager;

    .line 128
    .line 129
    new-instance v10, Lto;

    .line 130
    .line 131
    invoke-direct {v10, v0, v3}, Lto;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    iput-boolean v7, v10, Lto;->m:Z

    .line 135
    .line 136
    const/16 v11, 0x10

    .line 137
    .line 138
    invoke-virtual {v10, v11, v7}, Lto;->d(IZ)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v10, v1}, Lto;->f(Ljava/lang/CharSequence;)V

    .line 142
    .line 143
    .line 144
    new-instance v1, Ltn;

    .line 145
    .line 146
    invoke-direct {v1}, Ltn;-><init>()V

    .line 147
    .line 148
    .line 149
    invoke-static {v2}, Lto;->c(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 150
    .line 151
    .line 152
    move-result-object v11

    .line 153
    iput-object v11, v1, Ltn;->a:Ljava/lang/CharSequence;

    .line 154
    .line 155
    invoke-virtual {v10, v1}, Lto;->j(Ltp;)V

    .line 156
    .line 157
    .line 158
    invoke-static/range {p1 .. p1}, Lhnb;->a(Landroid/content/Context;)Z

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    const/4 v11, 0x2

    .line 163
    const v12, 0x108008a

    .line 164
    .line 165
    .line 166
    if-eqz v1, :cond_9

    .line 167
    .line 168
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    iget v1, v1, Landroid/content/pm/ApplicationInfo;->icon:I

    .line 173
    .line 174
    if-nez v1, :cond_7

    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_7
    move v12, v1

    .line 178
    :goto_3
    invoke-virtual {v10, v12}, Lto;->i(I)V

    .line 179
    .line 180
    .line 181
    iput v11, v10, Lto;->h:I

    .line 182
    .line 183
    invoke-static/range {p1 .. p1}, Lhnb;->c(Landroid/content/Context;)Z

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    if-eqz v1, :cond_8

    .line 188
    .line 189
    const v1, 0x7f13014a

    .line 190
    .line 191
    .line 192
    invoke-virtual {v6, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v5

    .line 196
    iget-object v12, v10, Lto;->b:Ljava/util/ArrayList;

    .line 197
    .line 198
    const-string v1, ""

    .line 199
    .line 200
    new-instance v13, Ltm;

    .line 201
    .line 202
    const v2, 0x7f0800bf

    .line 203
    .line 204
    .line 205
    invoke-static {v3, v1, v2}, Landroidx/core/graphics/drawable/IconCompat;->f(Landroid/content/res/Resources;Ljava/lang/String;I)Landroidx/core/graphics/drawable/IconCompat;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    new-instance v6, Landroid/os/Bundle;

    .line 210
    .line 211
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 212
    .line 213
    .line 214
    const/4 v14, 0x0

    .line 215
    move-object v1, v13

    .line 216
    move-object v3, v5

    .line 217
    move-object/from16 v4, p3

    .line 218
    .line 219
    move-object v5, v6

    .line 220
    move-object v6, v14

    .line 221
    invoke-direct/range {v1 .. v6}, Ltm;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Lta;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v12, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    goto :goto_4

    .line 228
    :cond_8
    iput-object v4, v10, Lto;->g:Landroid/app/PendingIntent;

    .line 229
    .line 230
    goto :goto_4

    .line 231
    :cond_9
    invoke-virtual {v10, v12}, Lto;->i(I)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v6, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    iget-object v3, v10, Lto;->q:Landroid/app/Notification;

    .line 239
    .line 240
    invoke-static {v1}, Lto;->c(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    iput-object v1, v3, Landroid/app/Notification;->tickerText:Ljava/lang/CharSequence;

    .line 245
    .line 246
    iget-object v1, v10, Lto;->q:Landroid/app/Notification;

    .line 247
    .line 248
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 249
    .line 250
    .line 251
    move-result-wide v5

    .line 252
    iput-wide v5, v1, Landroid/app/Notification;->when:J

    .line 253
    .line 254
    iput-object v4, v10, Lto;->g:Landroid/app/PendingIntent;

    .line 255
    .line 256
    invoke-virtual {v10, v2}, Lto;->e(Ljava/lang/CharSequence;)V

    .line 257
    .line 258
    .line 259
    :goto_4
    sget-object v1, Lhiy;->c:Ljava/lang/Object;

    .line 260
    .line 261
    monitor-enter v1

    .line 262
    :try_start_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 263
    const-string v1, "com.google.android.gms.availability"

    .line 264
    .line 265
    invoke-virtual {v9, v1}, Landroid/app/NotificationManager;->getNotificationChannel(Ljava/lang/String;)Landroid/app/NotificationChannel;

    .line 266
    .line 267
    .line 268
    move-result-object v2

    .line 269
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    const v3, 0x7f130141

    .line 274
    .line 275
    .line 276
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    if-nez v2, :cond_a

    .line 281
    .line 282
    new-instance v2, Landroid/app/NotificationChannel;

    .line 283
    .line 284
    const/4 v3, 0x4

    .line 285
    invoke-direct {v2, v1, v0, v3}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v9, v2}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    .line 289
    .line 290
    .line 291
    goto :goto_5

    .line 292
    :cond_a
    invoke-virtual {v2}, Landroid/app/NotificationChannel;->getName()Ljava/lang/CharSequence;

    .line 293
    .line 294
    .line 295
    move-result-object v3

    .line 296
    invoke-virtual {v0, v3}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    .line 297
    .line 298
    .line 299
    move-result v3

    .line 300
    if-nez v3, :cond_b

    .line 301
    .line 302
    invoke-virtual {v2, v0}, Landroid/app/NotificationChannel;->setName(Ljava/lang/CharSequence;)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v9, v2}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    .line 306
    .line 307
    .line 308
    :cond_b
    :goto_5
    iput-object v1, v10, Lto;->p:Ljava/lang/String;

    .line 309
    .line 310
    invoke-virtual {v10}, Lto;->a()Landroid/app/Notification;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    if-eq v8, v7, :cond_c

    .line 315
    .line 316
    if-eq v8, v11, :cond_c

    .line 317
    .line 318
    const/4 v1, 0x3

    .line 319
    if-eq v8, v1, :cond_c

    .line 320
    .line 321
    const v1, 0x9b6d

    .line 322
    .line 323
    .line 324
    goto :goto_6

    .line 325
    :cond_c
    sget-object v1, Lhjk;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 326
    .line 327
    const/4 v2, 0x0

    .line 328
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 329
    .line 330
    .line 331
    const/16 v1, 0x28c4

    .line 332
    .line 333
    :goto_6
    invoke-virtual {v9, v1, v0}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 334
    .line 335
    .line 336
    return-void

    .line 337
    :catchall_0
    move-exception v0

    .line 338
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 339
    throw v0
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
.end method
